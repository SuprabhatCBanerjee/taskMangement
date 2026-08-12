package com.task.management.controller.unsecured;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.management.model.AuthRequest;
import com.task.management.model.TokenModel;
import com.task.management.service.UserService;
import com.task.management.service.TokenService;
import com.task.management.utility.JwtUtil;



@RestController
@RequestMapping("/public")
@CrossOrigin
public class LoginController {

    //
    @Autowired
    private UserDetailsService userDetailsService;
    
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    @Autowired
    private TokenService tokenService;

    @PostMapping("/login")  
    public ResponseEntity<TokenModel> doLogin(@RequestBody AuthRequest authRequest) {
        
        this.doAuthenticate(authRequest.getUsername(), authRequest.getPassword());

        UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getUsername());

        String token = this.jwtUtil.generateToken(userDetails); 
       
        long userBaseId = userService.getUserId(userDetails.getUsername());
        // long userBaseId = userService.getUserId(userDetails.getUsername());
        String userId = userService.getUid(userDetails.getUsername());

        TokenModel tokenModel = new TokenModel(userBaseId, userId, token, userDetails.getUsername());
        tokenService.saveToken(userBaseId, userId, token, userDetails.getUsername());

        return new ResponseEntity<>(tokenModel, HttpStatus.OK);
    }
    

    public void doAuthenticate(String username, String password){
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(username, password);

        try {
            authenticationManager.authenticate(authentication);
        } catch (Exception e) {
            throw new BadCredentialsException("Invalid Username or password");
        }
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<String> exceptionHandler(){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials");
    }

   
    
}

