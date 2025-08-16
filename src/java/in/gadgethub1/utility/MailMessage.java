package in.gadgethub1.utility;

import javax.mail.MessagingException;

public class MailMessage {

    public static void registrationSuccess(String recipientMailId, String name) throws MessagingException {
        String subject = "Registration Successfull";
        String htmlTextMessage = "" + "<html>" + "<body>"
                + "<h2 style='color:green;'>Welcome to " + AppInfo.appName + "</h2>" + "" + "Hi " + name + ","
                + "<br><br>Thanks for singing up with " + AppInfo.appName + ".<br>"
                + "We are glad that you choose us. We invite you to check out our latest collection of new electonics appliances."
                + "<br>We are providing upto 60% OFF on most of the electronic gadgets. So please visit our site and explore the collections."
                + "<br><br>Our Online electronics is growing in a larger amount these days and we are in high demand so we thanks all of you for "
                + "making us up to that level. We Deliver Product to your house with no extra delivery charges and we also have collection of most of the"
                + "branded items.<br><br>As a Welcome gift for our New Customers we are providing additional 10% OFF Upto 500 Rs for the first product purchase. "
                + "<br>To avail this offer you only have "
                + "to enter the promo code given below.<br><br><br> PROMO CODE: " + "" + AppInfo.appName.toUpperCase() + "500<br><br><br>"
                + "Have a good day!<br>" + "" + "</body>" + "</html>";
        JavaMailUtil.sendMail(recipientMailId, subject, htmlTextMessage);
    }

    public static void transactionSuccess(String recipientMailId, String name) throws MessagingException {
        String subject = "Transaction Successful - Thank You for Your Purchase!";
        String htmlTextMessage = ""
                + "<html>"
                + "<body>"
                + "<h2 style='color:green;'>Order Placed Successfully!</h2>"
                + "Hi " + name + ","
                + "<br><br>Thank you for shopping with <strong>" + AppInfo.appName + "</strong>. We’re thrilled to let you know that your order has been placed successfully!"
                + "<br><br>Your transaction has been completed, and we are currently processing your order."
                + "<br>Stay tuned for updates on shipping and delivery details."
                + "<br><br>Meanwhile, we invite you to explore our latest collection of electronics, featuring discounts of up to <strong>60% OFF</strong> on selected items."
                + "<br>Don’t miss out on these amazing deals—visit our website today!"
                + "<br><br>As a special thank-you, we’re offering you an exclusive <strong>10% OFF</strong> on your next purchase. Use the promo code below at checkout to claim your reward:"
                + "<br><br><strong>PROMO CODE:</strong> " + AppInfo.appName.toUpperCase() + "500"
                + "<br><br>We appreciate your trust in us and look forward to serving you again."
                + "<br><br>Warm regards,"
                + "<br>The <strong>" + AppInfo.appName + "</strong> Team"
                + "</body>"
                + "</html>";
        JavaMailUtil.sendMail(recipientMailId, subject, htmlTextMessage);
    }

    public static void shpppedSuccess(String recipientMailId, String name) throws MessagingException {
        
        
        String subject = "Order Shipped Successfully!";
        String htmlTextMessage = ""
                + "<html>"
                + "<body>"
                + "<h2 style='color:blue;'>Your Order is On Its Way!</h2>"
                + "Hi " + name + ","
                + "<br><br>We’re excited to let you know that your order has been shipped and is on its way to you."
                + "<br>Here’s a quick summary of your order:"
                + "<ul>"
                + "   <li><strong>Order Status:</strong> Shipped</li>"
                + "   <li><strong>Estimated Delivery Date:</strong> Within 3-5 business days</li>"
                + "</ul>"
                + "<br>Track your shipment on our website for real-time updates and delivery notifications."
                + "<br><br>Thank you for choosing " + AppInfo.appName + "! We hope you enjoy your purchase."
                + "<br>As a token of appreciation, here’s a <strong>10% OFF</strong> coupon code for your next purchase!"
                + "<br><br><strong>PROMO CODE:</strong> " + AppInfo.appName.toUpperCase() + "10"
                + "<br><br>Happy Shopping!"
                + "<br><br>Best regards,"
                + "<br>The " + AppInfo.appName + " Team"
                +  "<br><img src='cid:shipped_image' alt='Thank You Banner' style='width:100%; max-width:600px; display:block; margin:20px auto;'>"
                + "</body>"
                + "</html>";
 
        JavaMailUtil.sendMail(recipientMailId, subject, htmlTextMessage);

    }
}
