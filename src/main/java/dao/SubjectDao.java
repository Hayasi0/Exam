package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.Subject;

public class SubjectDao extends DAO {

    public List<Subject> filter(
        String schoolCd
    ) throws Exception {

        List<Subject> list =
            new ArrayList<>();

        Connection con =
            getConnection();

        PreparedStatement st =
            con.prepareStatement(
                "select * from subject where school_cd = ? order by cd asc"
            );

        st.setString(1, schoolCd);

        ResultSet rs =
            st.executeQuery();

        while (rs.next()) {

            Subject s =
                new Subject();

            s.setSchoolCd(
                rs.getString("SCHOOL_CD")
            );

            s.setCd(
                rs.getString("CD")
            );

            s.setName(
                rs.getString("NAME")
            );

            list.add(s);
        }

        rs.close();
        st.close();
        con.close();

        return list;
    }

    public Subject get(
        String cd,
        String schoolCd
    ) throws Exception {

        Subject s = null;

        Connection con =
            getConnection();

        PreparedStatement st =
            con.prepareStatement(
                "select * from subject where cd = ? and school_cd = ?"
            );

        st.setString(1, cd);
        st.setString(2, schoolCd);

        ResultSet rs =
            st.executeQuery();

        if (rs.next()) {

            s = new Subject();

            s.setCd(
                rs.getString("CD")
            );

            s.setName(
                rs.getString("NAME")
            );

            s.setSchoolCd(
                rs.getString("SCHOOL_CD")
            );
        }

        rs.close();
        st.close();
        con.close();

        return s;
    }

    public void save(
        Subject s
    ) throws Exception {

        Connection con =
            getConnection();

        PreparedStatement st =
            con.prepareStatement(
                "insert into subject values(?,?,?)"
            );

        st.setString(
            1,
            s.getSchoolCd()
        );

        st.setString(
            2,
            s.getCd()
        );

        st.setString(
            3,
            s.getName()
        );

        st.executeUpdate();

        st.close();
        con.close();
    }

    public void update(
        Subject s
    ) throws Exception {

        Connection con =
            getConnection();

        PreparedStatement st =
            con.prepareStatement(
                "update subject set name = ? where school_cd = ? and cd = ?"
            );

        st.setString(
            1,
            s.getName()
        );

        st.setString(
            2,
            s.getSchoolCd()
        );

        st.setString(
            3,
            s.getCd()
        );

        st.executeUpdate();

        st.close();
        con.close();
    }

    public void delete(
        Subject s
    ) throws Exception {

        Connection con =
            getConnection();

        PreparedStatement st =
            con.prepareStatement(
                "delete from subject where school_cd = ? and cd = ?"
            );

        st.setString(
            1,
            s.getSchoolCd()
        );

        st.setString(
            2,
            s.getCd()
        );

        st.executeUpdate();

        st.close();
        con.close();
    }
}