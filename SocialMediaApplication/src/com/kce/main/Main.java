package com.kce.main;

import java.util.Scanner;
import com.kce.service.SocialMediaService;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SocialMediaService service = new SocialMediaService();
        while (true) {
            System.out.println("\n==============================");
            System.out.println("====== SOCIAL MEDIA APP ======");
            System.out.println("==============================");
            System.out.println("1. Signup");
            System.out.println("2. Send Friend Request");
            System.out.println("3. View Friend Requests");
            System.out.println("4. Accept Friend Request");
            System.out.println("5. View Friends");
            System.out.println("6. Create Post");
            System.out.println("7. View Feed");
            System.out.println("8. Like Post");
            System.out.println("9. Comment Post");
            System.out.println("10. View Notifications");
            System.out.println("11. Exit");
            System.out.print("\nEnter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    service.signup();
                    break;
                case 2:
                    System.out.print("From User ID: ");
                    int from = sc.nextInt();
                    System.out.print("To User ID: ");
                    int to = sc.nextInt();
                    service.sendFriendRequest(from, to);
                    break;
                case 3:
                    System.out.print("Enter User ID: ");
                    int viewReq = sc.nextInt();
                    service.viewRequests(viewReq);
                    break;
                case 4:
                    System.out.print("Enter Your User ID: ");
                    int uid = sc.nextInt();
                    System.out.print("Enter Request User ID: ");
                    int rid = sc.nextInt();
                    service.acceptRequest(uid, rid);
                    break;
                case 5:
                    System.out.print("Enter User ID: ");
                    int fid = sc.nextInt();
                    service.viewFriends(fid);
                    break;
                case 6:
                    System.out.print("Enter User ID: ");
                    int postUser = sc.nextInt();
                    service.createPost(postUser);
                    break;
                case 7:
                    System.out.print("Enter User ID to View Feed: ");
                    int feedUser = sc.nextInt();
                    service.viewFeed(feedUser);
                    break;
                case 8:
                    System.out.print("Enter User ID: ");
                    int likeUser = sc.nextInt();
                    System.out.print("Enter Post ID: ");
                    int postId = sc.nextInt();
                    service.likePost(likeUser, postId);
                    break;
                case 9:
                    System.out.print("Enter User ID: ");
                    int commentUser = sc.nextInt();
                    System.out.print("Enter Post ID: ");
                    int commentPost = sc.nextInt();
                    service.commentPost(commentUser, commentPost);
                    break;
                case 10:
                    System.out.print("Enter User ID: ");
                    int notifUser = sc.nextInt();
                    service.viewNotifications(notifUser);
                    break;
                case 11:
                    System.out.println("Exiting Application...");
                    System.out.println("Thank you for using Social Media App!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice! Please try again.");
            }
        }
    }
}