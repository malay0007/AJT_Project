package com.example.sms.web;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class AuthFilter implements Filter {

    @Override public void init(FilterConfig filterConfig) {}
    @Override public void destroy() {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String path = req.getServletPath() + (req.getPathInfo() == null ? "" : req.getPathInfo());

        boolean protectedPath =
                path.startsWith("/students/new") ||
                path.startsWith("/students/edit") ||
                path.startsWith("/students/delete");

        if (protectedPath) {
            if (req.getSession().getAttribute("user") == null) {
                resp.sendRedirect(req.getContextPath() + "/auth/login");
                return;
            }
        }

        chain.doFilter(request, response);
    }
}
