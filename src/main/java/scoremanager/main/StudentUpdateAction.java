package scoremanager.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentUpdateAction extends Action {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
        HttpSession session = req.getSession();
        Teacher teacher = (Teacher)session.getAttribute("user");
        
        // 1. パラメータ（学籍番号）の取得
        String studentNo = req.getParameter("no");
        
        // 2. DBから現在の学生情報を取得
        StudentDao sDao = new StudentDao();
        Student student = sDao.get(studentNo);
        
        // 3. クラス一覧と年度リストの準備（Createと同じ）
        ClassNumDao cDao = new ClassNumDao();
        List<String> classList = cDao.filter(teacher.getSchool());
        
        int year = LocalDate.now().getYear();
        List<Integer> entYearSet = new ArrayList<>();
        for (int i = year - 10; i < year + 11; i++) {
            entYearSet.add(i);
        }

        // 4. JSPへ値をセット
        req.setAttribute("student", student); // 取得した学生情報
        req.setAttribute("class_num_set", classList);
        req.setAttribute("ent_year_set", entYearSet);

        req.getRequestDispatcher("student_update.jsp").forward(req, res);
    }
    }
