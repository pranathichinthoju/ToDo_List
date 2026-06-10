package com.Servlet.servlet;

import com.Servlet.Entity.ToDo;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@WebServlet(urlPatterns = {"/todos", "/todo/*"})
public class TodoServlet extends HttpServlet {

    private static final String TODOS_ATTR = "todos";
    private static final String ID_GEN_ATTR = "idGenerator";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        
        List<ToDo> todos = getTodos();
        
        System.out.println("=== doGet called | Todos count: " + todos.size() + " ===");

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Todo App</title>");
        out.println("<style>");

        out.println("*{margin:0;padding:0;box-sizing:border-box;}");

        out.println("body{");
        out.println("font-family:'Segoe UI',sans-serif;");
        out.println("background:linear-gradient(135deg,#8e2de2,#4a00e0);");
        out.println("min-height:100vh;");
        out.println("padding:40px;");
        out.println("color:#fff;");
        out.println("overflow-x:hidden;");
        out.println("}");

        out.println(".container{");
        out.println("max-width:900px;");
        out.println("margin:auto;");
        out.println("background:rgba(255,255,255,0.12);");
        out.println("backdrop-filter:blur(12px);");
        out.println("padding:35px;");
        out.println("border-radius:25px;");
        out.println("box-shadow:0 8px 30px rgba(0,0,0,0.35);");
        out.println("animation:fadeIn 1s ease;");
        out.println("border:1px solid rgba(255,255,255,0.2);");
        out.println("}");

        out.println("h1{");
        out.println("text-align:center;");
        out.println("margin-bottom:20px;");
        out.println("font-size:42px;");
        out.println("text-shadow:0 2px 10px rgba(0,0,0,0.3);");
        out.println("animation:glow 2s infinite alternate;");
        out.println("}");

        out.println("h2{");
        out.println("margin-bottom:15px;");
        out.println("font-size:28px;");
        out.println("}");

        out.println("a{");
        out.println("text-decoration:none;");
        out.println("color:#ffeb3b;");
        out.println("font-weight:bold;");
        out.println("margin-right:10px;");
        out.println("transition:0.3s;");
        out.println("}");

        out.println("a:hover{");
        out.println("color:#fff;");
        out.println("text-shadow:0 0 10px white;");
        out.println("}");

        out.println("input, textarea{");
        out.println("width:100%;");
        out.println("padding:14px;");
        out.println("border:none;");
        out.println("border-radius:14px;");
        out.println("margin-top:5px;");
        out.println("margin-bottom:15px;");
        out.println("font-size:15px;");
        out.println("background:rgba(255,255,255,0.85);");
        out.println("}");

        out.println("input:focus, textarea:focus{");
        out.println("outline:none;");
        out.println("box-shadow:0 0 10px #fff;");
        out.println("transform:scale(1.01);");
        out.println("transition:0.3s;");
        out.println("}");

        out.println("button{");
        out.println("padding:12px 20px;");
        out.println("border:none;");
        out.println("border-radius:12px;");
        out.println("cursor:pointer;");
        out.println("font-weight:bold;");
        out.println("font-size:15px;");
        out.println("transition:0.3s;");
        out.println("}");

        out.println("button:hover{");
        out.println("transform:scale(1.08) rotate(-1deg);");
        out.println("opacity:0.92;");
        out.println("box-shadow:0 4px 15px rgba(0,0,0,0.3);");
        out.println("}");

        out.println(".add-btn{");
        out.println("background:linear-gradient(45deg,#00e676,#00c853);");
        out.println("color:black;");
        out.println("}");

        out.println(".toggle-btn{");
        out.println("background:linear-gradient(45deg,#29b6f6,#0288d1);");
        out.println("color:white;");
        out.println("}");

        out.println(".delete-btn{");
        out.println("background:linear-gradient(45deg,#ff5252,#d50000);");
        out.println("color:white;");
        out.println("}");

        out.println(".todo{");
        out.println("background:white;");
        out.println("color:#333;");
        out.println("padding:22px;");
        out.println("margin:18px 0;");
        out.println("border-radius:18px;");
        out.println("box-shadow:0 5px 18px rgba(0,0,0,0.2);");
        out.println("transition:0.4s;");
        out.println("animation:slideUp 0.6s ease;");
        out.println("position:relative;");
        out.println("overflow:hidden;");
        out.println("}");

        out.println(".todo::before{");
        out.println("content:'✨';");
        out.println("position:absolute;");
        out.println("top:10px;");
        out.println("right:15px;");
        out.println("font-size:22px;");
        out.println("opacity:0.6;");
        out.println("}");

        out.println(".todo:hover{");
        out.println("transform:translateY(-6px) scale(1.01);");
        out.println("box-shadow:0 10px 25px rgba(0,0,0,0.3);");
        out.println("}");

        out.println(".todo h3{");
        out.println("margin-bottom:10px;");
        out.println("font-size:24px;");
        out.println("}");

        out.println(".completed{");
        out.println("text-decoration:line-through;");
        out.println("color:green;");
        out.println("opacity:0.8;");
        out.println("}");

        out.println(".badge{");
        out.println("display:inline-block;");
        out.println("padding:4px 10px;");
        out.println("border-radius:20px;");
        out.println("font-size:12px;");
        out.println("background:#4caf50;");
        out.println("color:white;");
        out.println("margin-left:8px;");
        out.println("}");

        out.println(".floating{");
        out.println("position:fixed;");
        out.println("bottom:25px;");
        out.println("right:25px;");
        out.println("background:#ffeb3b;");
        out.println("color:black;");
        out.println("width:60px;");
        out.println("height:60px;");
        out.println("border-radius:50%;");
        out.println("display:flex;");
        out.println("align-items:center;");
        out.println("justify-content:center;");
        out.println("font-size:28px;");
        out.println("box-shadow:0 5px 15px rgba(0,0,0,0.3);");
        out.println("animation:bounce 2s infinite;");
        out.println("}");

        out.println("@keyframes fadeIn{");
        out.println("from{opacity:0;transform:translateY(-20px);}");
        out.println("to{opacity:1;transform:translateY(0);}");
        out.println("}");

        out.println("@keyframes slideUp{");
        out.println("from{opacity:0;transform:translateY(40px);}");
        out.println("to{opacity:1;transform:translateY(0);}");
        out.println("}");

        out.println("@keyframes glow{");
        out.println("from{text-shadow:0 0 10px #fff;}");
        out.println("to{text-shadow:0 0 20px #ffeb3b,0 0 30px #fff;}");
        out.println("}");

        out.println("@keyframes bounce{");
        out.println("0%,100%{transform:translateY(0);}");
        out.println("50%{transform:translateY(-10px);}");
        out.println("}");

        out.println("</style>");
        out.println("</head><body>");
        
        out.println("<h1>📋 My Todos</h1>");
        out.println("<p><a href='todos'>🏠 Home</a> | <a href='todos?action=addForm'>➕ Add New Todo</a></p><hr>");

        if ("addForm".equals(req.getParameter("action"))) {
            showAddForm(out);
        } else {
            showTodoList(out, todos);
        }
        
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String action = req.getParameter("action");
        System.out.println("=== doPost called with action: " + action + " ===");

        if ("add".equals(action)) {
            String title = req.getParameter("title");
            String desc = req.getParameter("description");
            
            System.out.println("Title received: '" + title + "'");
            System.out.println("Description received: '" + desc + "'");

            if (title != null && !title.trim().isEmpty()) {
                int newId = getNextId();
                ToDo todo = new ToDo(newId, title.trim(), desc);
                getTodos().add(todo);
                
                System.out.println("✅ SUCCESS: Todo added with ID " + newId + " | Total todos: " + getTodos().size());
            } else {
                System.out.println("❌ FAILED: Title is empty");
            }
        } 
        else if ("toggle".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            for (ToDo t : getTodos()) {
                if (t.getId() == id) {
                    t.setCompleted(!t.isCompleted());
                    System.out.println("Toggled todo ID: " + id);
                    break;
                }
            }
        } 
        else if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            getTodos().removeIf(t -> t.getId() == id);
            System.out.println("Deleted todo ID: " + id);
        }

        // === Critical Fix: Use full URL for redirect ===
        String redirectURL = req.getContextPath() + "/todos";
        System.out.println("Redirecting to: " + redirectURL);
        resp.sendRedirect(redirectURL);
    }

    private List<ToDo> getTodos() {
        ServletContext context = getServletContext();
        List<ToDo> todos = (List<ToDo>) context.getAttribute(TODOS_ATTR);
        if (todos == null) {
            todos = new ArrayList<>();
            context.setAttribute(TODOS_ATTR, todos);
            System.out.println("Created new todos list in ServletContext");
        }
        return todos;
    }

    private int getNextId() {
        ServletContext context = getServletContext();
        AtomicInteger idGen = (AtomicInteger) context.getAttribute(ID_GEN_ATTR);
        if (idGen == null) {
            idGen = new AtomicInteger(1);
            context.setAttribute(ID_GEN_ATTR, idGen);
        }
        return idGen.getAndIncrement();
    }

    private void showTodoList(PrintWriter out, List<ToDo> todos) {
        out.println("<h2>All Todos (" + todos.size() + ")</h2>");
        
        if (todos.isEmpty()) {
            out.println("<p><i>No todos yet. Add some above!</i></p>");
            return;
        }
        
        for (ToDo todo : todos) {
            out.println("<div class='todo'>");
            out.println("<h3>" + todo.getTitle() + 
                       (todo.isCompleted() ? " <span style='color:green'>(✓ Completed)</span>" : "") + "</h3>");
            
            if (todo.getDescription() != null && !todo.getDescription().isEmpty()) {
                out.println("<p>" + todo.getDescription() + "</p>");
            }

            out.println("<form style='display:inline;' method='post'>");
            out.println("<input type='hidden' name='id' value='" + todo.getId() + "'>");
            out.println("<input type='hidden' name='action' value='toggle'>");
            out.println("<button type='submit'>" + 
                       (todo.isCompleted() ? "Mark Incomplete" : "Mark Complete") + "</button>");
            out.println("</form> ");

            out.println("<form style='display:inline;' method='post'>");
            out.println("<input type='hidden' name='id' value='" + todo.getId() + "'>");
            out.println("<input type='hidden' name='action' value='delete'>");
            out.println("<button type='submit' style='color:red'>🗑 Delete</button>");
            out.println("</form>");
            out.println("</div>");
        }
    }

    private void showAddForm(PrintWriter out) {
        out.println("<h2>➕ Add New Todo</h2>");
        out.println("<form method='post' action='todos'>");   // Explicit action added
        out.println("Title: <br><input type='text' name='title' required style='width:400px'><br><br>");
        out.println("Description: <br><textarea name='description' rows='4' cols='50'></textarea><br><br>");
        out.println("<input type='hidden' name='action' value='add'>");
        out.println("<button type='submit' style='padding:10px 20px'>Add Todo</button>");
        out.println("</form>");
        out.println("<br><a href='todos'>← Back to List</a>");
    }
}