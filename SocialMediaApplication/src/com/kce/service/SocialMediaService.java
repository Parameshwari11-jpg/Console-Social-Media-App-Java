package com.kce.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import com.kce.entity.Comment;
import com.kce.entity.Notification;
import com.kce.entity.Post;
import com.kce.entity.User;

public class SocialMediaService {
    private Map<Integer, User> users = new HashMap<>();
    private int userIdCounter = 1;
    private int postIdCounter = 1;
    Scanner sc = new Scanner(System.in);
    public void signup() {
        System.out.print("Enter Name: ");
        String name = sc.next();
        System.out.print("Enter DOB: ");
        String dob = sc.next();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        System.out.print("Enter Location: ");
        String location = sc.next();
        System.out.print("Enter Occupation: ");
        String occupation = sc.next();
        User user = new User(userIdCounter, name, dob, age, location, occupation);
        users.put(userIdCounter, user);
        System.out.println("User Created Successfully! ID: " + userIdCounter);
        userIdCounter++;
    }
    public User getUser(int id) {
        return users.get(id);
    }
    public void sendFriendRequest(int fromId, int toId) {
        User from = users.get(fromId);
        User to = users.get(toId);
        if (from == null || to == null) {
            System.out.println("User not found.");
            return;
        }
        if (to.getFriendRequests().contains(from)) {
            System.out.println("Request already sent.");
            return;
        }
        to.getFriendRequests().add(from);
        to.getNotification().add(
                new Notification(from.getName() + " sent you a friend request"));
        System.out.println("Friend Request Sent Successfully.");
    }
    public void viewRequests(int userId) {
        User user = users.get(userId);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        if (user.getFriendRequests().isEmpty()) {
            System.out.println("No Pending Friend Requests.");
            return;
        }
        System.out.println("\nPending Requests:");
        for (User req : user.getFriendRequests()) {
            System.out.println("UserID: " + req.getId() + " | Name: " + req.getName());
        }
    }
    public void acceptRequest(int userId, int reqId) {
        User user = users.get(userId);
        User req = users.get(reqId);
        if (user == null || req == null) {
            System.out.println("User not found.");
            return;
        }
        if (!user.getFriendRequests().contains(req)) {
            System.out.println("No such friend request.");
            return;
        }
        user.getFriends().add(req);
        req.getFriends().add(user);
        user.getFriendRequests().remove(req);
        req.getNotification().add(
                new Notification(user.getName() + " accepted your friend request"));
        System.out.println("Friend Added Successfully.");
    }
    public void viewFriends(int id) {
        User user = users.get(id);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        if (user.getFriends().isEmpty()) {
            System.out.println("No Friends Yet.");
            return;
        }
        System.out.println("\nFriends List:");
        for (User f : user.getFriends()) {
            System.out.println("Name: " + f.getName());
            System.out.println("Location: " + f.getLocation());
            System.out.println("Occupation: " + f.getOccupation());
            System.out.println("---------------------");
        }
    }
    public void createPost(int userId) {
        User user = users.get(userId);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        sc.nextLine();
        System.out.print("Enter Post Content: ");
        String content = sc.nextLine();
        Post post = new Post(postIdCounter, content, user);
        user.getPosts().add(post);
        System.out.println("Post Created Successfully. PostID: " + postIdCounter);
        postIdCounter++;
    }
    public void viewFeed(int userId) {
        User user = users.get(userId);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        if (user.getFriends().isEmpty()) {
            System.out.println("Add friends to see posts.");
            return;
        }
        System.out.println("\n========== NEWS FEED ==========");
        for (User f : user.getFriends()) {
            for (Post p : f.getPosts()) {
                System.out.println("\nPost ID: " + p.getId());
                System.out.println("Author: " + p.getAuthor().getName());
                System.out.println("Content: " + p.getContent());
                System.out.println("Likes: " + p.getLikes());
                if (p.getComments().isEmpty()) {
                    System.out.println("No comments yet.");
                } else {
                    System.out.println("Comments:");
                    for (Comment c : p.getComments()) {
                        System.out.println(c.getUser().getName() + ": " + c.getText());
                    }
                }
                System.out.println("-----------------------------");
            }
        }
    }
    public void likePost(int userId, int postId) {
        for (User u : users.values()) {
            for (Post p : u.getPosts()) {
                if (p.getId() == postId) {
                    p.likePost();
                    p.getAuthor().getNotification().add(new Notification("Your post was liked."));
                    System.out.println("Post Liked Successfully.");
                    return;
                }
            }
        }
        System.out.println("Post not found.");
    }
    public void commentPost(int userId, int postId) {
        User user = users.get(userId);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        sc.nextLine();
        System.out.print("Enter Comment: ");
        String text = sc.nextLine();
        for (User u : users.values()) {
            for (Post p : u.getPosts()) {
                if (p.getId() == postId) {
                    p.getComments().add(new Comment(text, user));
                    p.getAuthor().getNotification().add(new Notification(user.getName() + " commented on your post"));
                    System.out.println("Comment Added Successfully.");
                    return;
                }
            }
        }
        System.out.println("Post not found.");
    }
    public void viewNotifications(int id) {
        User user = users.get(id);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        if (user.getNotification().isEmpty()) {
            System.out.println("No New Notifications.");
            return;
        }
        System.out.println("\n===== NOTIFICATIONS =====");
        for (Notification n : user.getNotification()) {
            System.out.println(n.getMessage());
        }
        user.getNotification().clear();
    }
}