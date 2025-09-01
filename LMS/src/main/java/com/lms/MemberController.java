package com.lms;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService service;
    public MemberController(MemberService service) { this.service = service; }

    @GetMapping
    public List<Member> getMembers() { return service.getAllMembers(); }

    @PostMapping
    public String addMember(@RequestBody Member member) {
        service.addMember(member);
        return "Member added successfully";
    }

    @PutMapping("/{id}")
    public String updateMember(@PathVariable int id, @RequestBody Member member) {
        member.setId(id);
        service.updateMember(member);
        return "Member updated successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteMember(@PathVariable int id) {
        service.deleteMember(id);
        return "Member deleted successfully";
    }
}
