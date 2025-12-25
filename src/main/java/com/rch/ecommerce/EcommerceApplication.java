package com.rch.ecommerce;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.gen.RSAKeyGenerator;
import com.rch.ecommerce.category.CategoryEntity;
import com.rch.ecommerce.category.CategoryRepository;
import com.rch.ecommerce.persistence.enums.ERole;
import com.rch.ecommerce.persistence.enums.EStatus;
import com.rch.ecommerce.product.ProductEntity;
import com.rch.ecommerce.product.ProductRepository;
import com.rch.ecommerce.role.RoleEntity;
import com.rch.ecommerce.role.RoleRepository;
import com.rch.ecommerce.user.UserEntity;
import com.rch.ecommerce.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.List;

@SpringBootApplication
@EnableJpaAuditing
public class EcommerceApplication {

	public static void main(String[] args)  {
		SpringApplication.run(EcommerceApplication.class, args);
		/*RSAKey rsaJWK = new RSAKeyGenerator(2048)
				.keyID("123")
				.generate();
		System.out.println(rsaJWK.toJSONString());*/
	}



   /*
	@Bean
	CommandLineRunner init(ProductRepository productRepository, CategoryRepository categoryRepository) {
		return args -> {

			CategoryEntity cat1 = CategoryEntity.builder()
					.name("Electrónica")
					.imageUrl("https://img.com/electro.png")
					.status(EStatus.PUBLISHED)
					.isUsed(true)
					.build();

			CategoryEntity cat2 = CategoryEntity.builder()
					.name("Ropa")
					.imageUrl("https://img.com/ropa.png")
					.status(EStatus.PUBLISHED)
					.isUsed(true)
					.build();

			categoryRepository.saveAll(List.of(cat1, cat2));

			ProductEntity p1 = ProductEntity.builder()
					.name("Laptop Gamer")
					.price(1200.0)
					.stock(10)
					.status(EStatus.PUBLISHED)
					.isUsed(true)
					.categories(List.of(cat1))
					.build();

			ProductEntity p2 = ProductEntity.builder()
					.name("Audífonos Bluetooth")
					.price(150.0)
					.stock(20)
					.status(EStatus.PUBLISHED)
					.isUsed(true)
					.categories(List.of(cat1))
					.build();

			ProductEntity p3 = ProductEntity.builder()
					.name("Polera Negra")
					.price(30.0)
					.stock(50)
					.status(EStatus.PUBLISHED)
					.isUsed(true)
					.categories(List.of(cat2))
					.build();

			ProductEntity p4 = ProductEntity.builder()
					.name("Zapatillas")
					.price(80.0)
					.stock(15)
					.status(EStatus.PUBLISHED)
					.isUsed(true)
					.categories(List.of(cat2))
					.build();

			productRepository.saveAll(List.of(p1, p2, p3, p4));
		};
	}*/

  /*
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Bean
	CommandLineRunner init(UserRepository userRepository, RoleRepository roleRepository) {

		RoleEntity roleAdmin = RoleEntity.builder()
				.name(ERole.ROLE_ADMIN)
				.build();

		RoleEntity roleUser = RoleEntity.builder()
				.name(ERole.ROLE_USER)
				.build();

		UserEntity userWerner = UserEntity.builder()
				.firstName("rolando")
				.lastName("casapaico")
				.email("rolando@tecsup.edu.pe")
				.password(passwordEncoder.encode("aLTEC2021"))
				.dni("12345678")
				.isGoogleAccount(false)
				.isVerifiedEmail(false)
				.phoneNumber("12345678")
				.createdAt(LocalDateTime.now())
				.updatedAt(LocalDateTime.now())
				.role(roleAdmin)

				.build();


		UserEntity userHans = UserEntity.builder()
				.firstName("Hans")
				.lastName("Hans")
				.email("hans@gmail.com")
				.password(passwordEncoder.encode("aLTEC2021"))
				.dni("62345678")
				.isGoogleAccount(false)
				.isVerifiedEmail(false)
				.phoneNumber("12345678")
				.createdAt(LocalDateTime.now())
				.updatedAt(LocalDateTime.now())
				.role(roleUser)
				.build();

		roleRepository.saveAll(List.of(roleAdmin, roleUser));
		userRepository.saveAll(List.of(userWerner, userHans));

		return (args -> {
			System.out.println("Users added");
		});

	}*/

}
