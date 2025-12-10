package br.com.appponttacodetest;

import org.springframework.boot.SpringApplication;

public class TestPonttaCodeTestApplication {

    public static void main(String[] args) {
        SpringApplication.from(PonttaCodeTestApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
