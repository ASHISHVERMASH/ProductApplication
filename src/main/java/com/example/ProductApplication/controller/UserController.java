package com.example.ProductApplication.controller;

import com.example.ProductApplication.dto.UserDTO;
import com.example.ProductApplication.entity.User;
import com.example.ProductApplication.security.JwtUtil;
import com.example.ProductApplication.service.MyUserDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private MyUserDetailService myUserDetailService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
       return myUserDetailService.createUser(user);
    }

    @PostMapping("/Login")
    public String login(@RequestBody  UserDTO user) {
      Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getUsername() , user.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);

       List<String> roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority :: getAuthority)
                .toList();

      UserDetails userDetails = myUserDetailService.loadUserByUsername(user.getUsername());
       return jwtUtil.generateToken(userDetails.getUsername() , roles);
    }

}
