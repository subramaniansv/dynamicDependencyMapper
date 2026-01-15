package com.dependencyMapper.app.OTELReciever;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import org.json.JSONObject;
import org.json.JSONException;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class OtlpCollectorServlet
 */
@WebServlet("/OtlpCollectorServlet")
public class OtlpCollectorServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (!"application/json".equalsIgnoreCase(request.getContentType())) {
            response.sendError(415, "Unsupported Media Type");
            return;
        }

        StringBuilder body = new StringBuilder();
        try (BufferedReader reader = request.getReader()) {
            String line;
            while ((line = reader.readLine()) != null) {
                body.append(line);
            }
        }

        try {
            JSONObject payload = new JSONObject(body.toString());
            OtlpRouter.route(payload);
            response.setStatus(HttpServletResponse.SC_ACCEPTED);
        } catch (Exception e) {
            response.sendError(400, "Invalid OTLP payload");
        }
    }
}
