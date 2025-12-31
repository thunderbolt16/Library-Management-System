package com.library.model;

public class Member extends User {
    public Member(int id, String name, String email, String password) {
        super(id, name, email, password, "MEMBER");
    }
}
