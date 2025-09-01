package com.lms;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class MemberRepository {

    private final JdbcTemplate jdbcTemplate;
    public MemberRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    public List<Member> getAllMembers() {
        return jdbcTemplate.query("SELECT * FROM members",
                (rs, rowNum) -> new Member(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("contact")
                ));
    }

    public int addMember(Member member) {
        return jdbcTemplate.update("INSERT INTO members (name, contact) VALUES (?,?)",
                member.getName(), member.getContact());
    }

    public int updateMember(Member member) {
        return jdbcTemplate.update("UPDATE members SET name=?, contact=? WHERE id=?",
                member.getName(), member.getContact(), member.getId());
    }

    public int deleteMember(int id) {
        return jdbcTemplate.update("DELETE FROM members WHERE id=?", id);
    }
}
