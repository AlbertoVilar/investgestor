package com.investgestor.portfolio;

import com.investgestor.portfolio.service.PortfolioService;
import com.investgestor.user.repository.UserAccountRepository;
import com.investgestor.user.service.RegistrationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Testcontainers
class PortfolioOwnershipIntegrationTest {
    @Container
    static final PostgreSQLContainer<?> postgres =
            new PostgreSQLContainer<>("postgres:17-alpine")
                    .withDatabaseName("investgestor_test")
                    .withUsername("investgestor")
                    .withPassword("test-password");

    @DynamicPropertySource
    static void databaseProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired RegistrationService registrationService;
    @Autowired PortfolioService portfolioService;
    @Autowired UserAccountRepository userRepository;

    @Test
    void eachAccountSeesOnlyItsOwnPortfolios() {
        String ownerA = "owner-a-" + System.nanoTime() + "@example.test";
        String ownerB = "owner-b-" + System.nanoTime() + "@example.test";
        String password = "valid-local-password-123";

        registrationService.register(ownerA, password);
        registrationService.register(ownerB, password);
        portfolioService.create(ownerA, "Carteira A", "BRL");
        portfolioService.create(ownerB, "Carteira B", "USD");

        assertThat(portfolioService.listForOwner(ownerA))
                .extracting("name")
                .containsExactly("Carteira A");
        assertThat(portfolioService.listForOwner(ownerB))
                .extracting("name")
                .containsExactly("Carteira B");
        assertThat(userRepository.findByEmail(ownerA).orElseThrow().getPasswordHash())
                .isNotEqualTo(password);
    }
}
