package scoremanager.main;

import bean.Student;
import bean.Teacher;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;

public class StudentUpdateExecuteAction extends Action {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
        // 1. パラメータ取得
        String studentNo = req.getParameter("no");
        String name = req.getParameter("name");
        int entYear = Integer.parseInt(req.getParameter("ent_year"));
        String classNum = req.getParameter("class_num");
        // チェックボックスは、チェックがない場合にnullになるので注意
        boolean isAttend = req.getParameter("is_attend") != null;

        // 2. Studentオブジェクトにセット
        Student student = new Student();
        student.setStudentNo(studentNo);
        student.setStudentName(name);
        student.setEntYear(entYear);
        student.setClassNum(classNum);
        student.setAttend(isAttend);
        // 学校コードはセッションの先生情報から取得
        Teacher teacher = (Teacher)req.getSession().getAttribute("user");
        student.setSchool(teacher.getSchool());

        // 3. 保存実行
        StudentDao sDao = new StudentDao();
        sDao.save(student);

        // 完了画面へ
        req.getRequestDispatcher("student_update_done.jsp").forward(req, res);
    }
}