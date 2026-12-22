package com.murach.controller;

import com.murach.DAO.UserDB;
import com.murach.business.User;
import com.murach.utils.MailSendException;
import com.murach.utils.MailUtilGmail;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/emailList")
public class EmailListServlet extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        String action = request.getParameter("action");
        String url = "/index.jsp";
        String message;
        if (action == null) {
            action = "join";
        }

        if (action.equals("join")) {
            url = "/index.jsp";
        } else {
            String email = request.getParameter("inputEmail");
            String lastName = request.getParameter("inputLastName");
            String firstName = request.getParameter("inputFirstName");

            if (!UserDB.checkEmail(email)) {
                User user = new User();
                user.setEmail(email);
                user.setLastName(lastName);
                user.setFirstName(firstName);

                UserDB.insert(user);
                url = "/thanks.jsp";

                String to = email;
                String from = "quangbru376@gmail.com";
                String subject = "Thank you for using this email service";
                String body = "Dear " + firstName + ",\n\n"
                        + "Thanks for joining our email list. "
                        + "We'll make sure to send "
                        + "you announcements about new products "
                        + "and promotions.\n"
                        + "Have a great day and thanks again!\n\n"
                        + "Kelly Slivkoff\n"
                        + "Mike Murach & Associates";

                boolean isBodyHTML = true;
                try {
                    System.out.println("DANG GUI MAIL toi: " + to);
                    MailUtilGmail.sendMail(to, from, subject, body, isBodyHTML);
                    System.out.println("GUI MAIL XONG");
                } catch (MailSendException e) {
                    System.out.println("LOI GUI MAIL: " + e.getMessage());
                    this.log("Loi gui mail: " + e.getMessage(), e);
                    String errorMessage
                            = "ERROR: Unable to send email. "
                            + "Check Tomcat logs for details.<br>"
                            + "NOTE: You may need to configure your system "
                            + "as described in chapter 14.<br>"
                            + "ERROR MESSAGE: " + e.getMessage();
                    request.setAttribute("errorMessage", errorMessage);
                    this.log(
                            "Unable to send email. \n"
                                    + "Here is the email you tried to send: \n"
                                    + "=====================================\n"
                                    + "TO: " + email + "\n"
                                    + "FROM: " + from + "\n"
                                    + "SUBJECT: " + subject + "\n\n"
                                    + body + "\n\n");
                }
                request.setAttribute("user", UserDB.selectUser(email));
            } else {
                message = "Email already exists";
                request.setAttribute("message", message);
            }

        }
        getServletContext().getRequestDispatcher(url)
                .forward(request, response);
    }
}
