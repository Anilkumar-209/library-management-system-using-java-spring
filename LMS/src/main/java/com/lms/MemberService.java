package com.lms;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MemberService {

    private final MemberRepository repository;
    public MemberService(MemberRepository repository) { this.repository = repository; }

    public List<Member> getAllMembers() { return repository.getAllMembers(); }
    public int addMember(Member member) { return repository.addMember(member); }
    public int updateMember(Member member) { return repository.updateMember(member); }
    public int deleteMember(int id) { return repository.deleteMember(id); }
}
