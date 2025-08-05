package com.tatyanajacques.Desafio01;

import com.tatyanajacques.Desafio01.entities.Order;
import com.tatyanajacques.Desafio01.services.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Locale;


@SpringBootApplication
public class Desafio01Application implements CommandLineRunner {

	@Autowired
	private OrderService orderService;

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);

		SpringApplication.run(Desafio01Application.class, args);
	}


	@Override
	public void run(String... args) throws Exception {
		Order order01 = new Order(1034, 150.0,20.0);
		Order order02 = new Order(2282, 800.0,10.0);
		Order order03 = new Order(1309, 95.90,0.0);

		System.out.println("Pedido código " + order03.getCode());
		System.out.printf("Valor total: R$ %.2f", orderService.total(order03));

		System.out.println("Pedido código " + order02.getCode());
		System.out.printf("Valor total: R$ %.2f", orderService.total(order02));

		System.out.println("Pedido código " + order03.getCode());
		System.out.printf("Valor total: R$ %.2f", orderService.total(order03));

	}
}
