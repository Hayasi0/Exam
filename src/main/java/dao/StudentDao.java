package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.Student;

public class StudentDao extends DAO {

    public List<Student> findAll() throws Exception {

        List<Student> list = new ArrayList<>();

        Connection con = getConnection();

        PreparedStatement st =
            con.prepareStatement("select * from student");

        ResultSet rs = st.executeQuery();

        while (rs.next()) {
            Student s = createStudent(rs);
            list.add(s);
        }

        st.close();
        con.close();

        return list;
    }

    public List<Student> filter(
        String schoolCd,
        boolean isAttend
    ) throws Exception {

        List<Student> list = new ArrayList<>();

        String sql =
            "select * from student where school_cd = ? ";

        if (isAttend) {
            sql += "and is_attend = true ";
        }

        sql += "order by no asc";

        Connection con = getConnection();

        PreparedStatement st =
            con.prepareStatement(sql);

        st.setString(1, schoolCd);

        ResultSet rs = st.executeQuery();

        while (rs.next()) {
            Student s = createStudent(rs);
            list.add(s);
        }

        st.close();
        con.close();

        return list;
    }

    public List<Student> filter(
        String schoolCd,
        String entYear,
        String classNum,
        boolean isAttend
    ) throws Exception {

        List<Student> list = new ArrayList<>();

        String sql =
            "select * from student where school_cd = ? ";

        if (entYear != null && !entYear.equals("")) {
            sql += "and ent_year = ? ";
        }

        if (classNum != null && !classNum.equals("")) {
            sql += "and class_num = ? ";
        }

        if (isAttend) {
            sql += "and is_attend = true ";
        }

        sql += "order by no asc";

        Connection con = getConnection();

        PreparedStatement st =
            con.prepareStatement(sql);

        int index = 1;

        st.setString(index++, schoolCd);

        if (entYear != null && !entYear.equals("")) {
            st.setInt(index++, Integer.parseInt(entYear));
        }

        if (classNum != null && !classNum.equals("")) {
            st.setString(index++, classNum);
        }

        ResultSet rs = st.executeQuery();

        while (rs.next()) {
            Student s = createStudent(rs);
            list.add(s);
        }

        st.close();
        con.close();

        return list;
    }

    private Student createStudent(ResultSet rs) throws Exception {

        Student s = new Student();

        s.setNo(rs.getString("NO"));
        s.setName(rs.getString("NAME"));
        s.setEntYear(rs.getInt("ENT_YEAR"));
        s.setClassNum(rs.getString("CLASS_NUM"));
        s.setAttend(rs.getBoolean("IS_ATTEND"));
        s.setSchoolCd(rs.getString("SCHOOL_CD"));

        return s;
    }

    public void save(Student s) throws Exception {

        Connection con = getConnection();

        PreparedStatement st =
            con.prepareStatement(
                "insert into student values(?,?,?,?,?,?)"
            );

        st.setString(1, s.getNo());
        st.setString(2, s.getName());
        st.setInt(3, s.getEntYear());
        st.setString(4, s.getClassNum());
        st.setBoolean(5, s.isAttend());
        st.setString(6, s.getSchoolCd());

        st.executeUpdate();

        st.close();
        con.close();
    }

    public Student get(String no) throws Exception {

        Student s = null;

        Connection con = getConnection();

        PreparedStatement st =
            con.prepareStatement(
                "select * from student where no = ?"
            );

        st.setString(1, no);

        ResultSet rs = st.executeQuery();

        if (rs.next()) {
            s = createStudent(rs);
        }

        st.close();
        con.close();

        return s;
    }

    public void update(Student s) throws Exception {

        Connection con = getConnection();

        PreparedStatement st =
            con.prepareStatement(
                "update student set name=?, ent_year=?, class_num=?, is_attend=? where no=?"
            );

        st.setString(1, s.getName());
        st.setInt(2, s.getEntYear());
        st.setString(3, s.getClassNum());
        st.setBoolean(4, s.isAttend());
        st.setString(5, s.getNo());

        st.executeUpdate();

        st.close();
        con.close();
    }
}