/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.listener;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import in.gadgethub1.utility.DBUtil;

/**
 *
 * @author DELL
 */
public class DBConnectionListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {

        ServletContext ctxt = sce.getServletContext();
        String connurl = ctxt.getInitParameter("connurl");
        String username = ctxt.getInitParameter("username");
        String password = ctxt.getInitParameter("password");
        DBUtil.openConnection(connurl, username, password);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        DBUtil.closeConnection();
    }

}
