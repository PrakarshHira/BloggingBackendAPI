package com.example.blog_app_apis;

import com.example.blog_app_apis.Entity.Role;
import com.example.blog_app_apis.Repository.RoleRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.stream.Collectors;

@SpringBootApplication
public class BlogAppApisApplication implements CommandLineRunner {
	@Autowired
	private RoleRepo roleRepo;

	public static void main(String[] args) {
		SpringApplication.run(BlogAppApisApplication.class, args);
	}
	@Bean
	public ModelMapper modelMapper(){
		return new ModelMapper();
	}

	@Override
	public void run(String... args) throws Exception {
		try{
			Role role=new Role();
			role.setId(501);
			role.setName("ADMIN_USER");
			Role role1=new Role();
			role1.setId(502);
			role1.setName("NORMAL_USER");
			List<Role> roles= List.of(role,role1);
			roleRepo.saveAll(roles);
		}
		catch (Exception e){
			e.printStackTrace();
		}


	}
}
