# Testing Guide

This document provides comprehensive testing guidelines for the Blinders English Course Application.

## Testing Strategy

### Test Types

1. **Unit Tests** - Test individual components in isolation
2. **Integration Tests** - Test component interactions
3. **End-to-End Tests** - Test complete user workflows
4. **Performance Tests** - Test application performance
5. **Accessibility Tests** - Test accessibility features

## Running Tests

### All Tests

```bash
# Run all tests
make test

# Or manually
./mvnw test
```

### Specific Test Types

```bash
# Unit tests only
./mvnw test -Dtest="*UnitTest"

# Integration tests only
./mvnw test -Dtest="*IntegrationTest"

# End-to-end tests only
./mvnw test -Dtest="*E2ETest"
```

### Specific Test Classes

```bash
# Run specific test class
./mvnw test -Dtest=UserServiceTest

# Run specific test method
./mvnw test -Dtest=UserServiceTest#testCreateUser
```

### Test Coverage

```bash
# Generate test coverage report
./mvnw test jacoco:report

# View coverage report
open target/site/jacoco/index.html
```

## Unit Testing

### Test Structure

```java
@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    
    @Mock
    private UserRepository userRepository;
    
    @Mock
    private PasswordEncoder passwordEncoder;
    
    @InjectMocks
    private UserService userService;
    
    @Test
    void testCreateUser_Success() {
        // Given
        UserDto userDto = new UserDto();
        userDto.setName("John Doe");
        userDto.setEmail("john@example.com");
        userDto.setPassword("password123");
        
        User savedUser = new User();
        savedUser.setUserId(1L);
        savedUser.setName("John Doe");
        savedUser.setEmail("john@example.com");
        
        when(userRepository.save(any(User.class))).thenReturn(savedUser);
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
        
        // When
        User result = userService.createUser(userDto);
        
        // Then
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("John Doe");
        assertThat(result.getEmail()).isEqualTo("john@example.com");
        verify(userRepository).save(any(User.class));
        verify(passwordEncoder).encode("password123");
    }
    
    @Test
    void testCreateUser_EmailAlreadyExists() {
        // Given
        UserDto userDto = new UserDto();
        userDto.setEmail("existing@example.com");
        
        when(userRepository.findByEmail("existing@example.com"))
            .thenReturn(Optional.of(new User()));
        
        // When & Then
        assertThrows(EmailAlreadyExistsException.class, 
            () -> userService.createUser(userDto));
    }
}
```

### Test Data Builders

```java
public class UserTestDataBuilder {
    
    public static User.UserBuilder aUser() {
        return User.builder()
            .name("John Doe")
            .email("john@example.com")
            .password("password123")
            .accessibilityConfig("{}");
    }
    
    public static User.UserBuilder aUserWithId(Long id) {
        return aUser().userId(id);
    }
    
    public static User.UserBuilder aUserWithEmail(String email) {
        return aUser().email(email);
    }
}

// Usage in tests
@Test
void testGetUserById() {
    User user = aUserWithId(1L).build();
    when(userRepository.findById(1L)).thenReturn(Optional.of(user));
    
    User result = userService.getUserById(1L);
    
    assertThat(result).isEqualTo(user);
}
```

### Mocking Guidelines

```java
@ExtendWith(MockitoExtension.class)
class ContentServiceTest {
    
    @Mock
    private ContentRepository contentRepository;
    
    @Mock
    private AudioResourceRepository audioResourceRepository;
    
    @Mock
    private RoadmapRepository roadmapRepository;
    
    @InjectMocks
    private ContentService contentService;
    
    @Test
    void testGetContentByRoadmap() {
        // Given
        Long roadmapId = 1L;
        List<Content> contents = Arrays.asList(
            aContent().contentId(1L).title("Lesson 1").build(),
            aContent().contentId(2L).title("Lesson 2").build()
        );
        
        when(contentRepository.findByRoadmapRoadmapIdOrderByOrderIndex(roadmapId))
            .thenReturn(contents);
        
        // When
        List<Content> result = contentService.getContentByRoadmap(roadmapId);
        
        // Then
        assertThat(result).hasSize(2);
        assertThat(result.get(0).getTitle()).isEqualTo("Lesson 1");
        verify(contentRepository).findByRoadmapRoadmapIdOrderByOrderIndex(roadmapId);
    }
}
```

## Integration Testing

### Database Integration Tests

```java
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
class UserRepositoryIntegrationTest {
    
    @Autowired
    private TestEntityManager entityManager;
    
    @Autowired
    private UserRepository userRepository;
    
    @Test
    void testFindByEmail() {
        // Given
        User user = aUser().email("test@example.com").build();
        entityManager.persistAndFlush(user);
        
        // When
        Optional<User> result = userRepository.findByEmail("test@example.com");
        
        // Then
        assertThat(result).isPresent();
        assertThat(result.get().getEmail()).isEqualTo("test@example.com");
    }
    
    @Test
    void testFindByEmail_NotFound() {
        // When
        Optional<User> result = userRepository.findByEmail("nonexistent@example.com");
        
        // Then
        assertThat(result).isEmpty();
    }
}
```

### Web Layer Integration Tests

```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
class UserControllerIntegrationTest {
    
    @Autowired
    private TestRestTemplate restTemplate;
    
    @Autowired
    private UserRepository userRepository;
    
    @Test
    void testCreateUser() {
        // Given
        UserDto userDto = new UserDto();
        userDto.setName("John Doe");
        userDto.setEmail("john@example.com");
        userDto.setPassword("password123");
        
        // When
        ResponseEntity<UserDto> response = restTemplate.postForEntity(
            "/api/users/register", userDto, UserDto.class);
        
        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody().getName()).isEqualTo("John Doe");
        assertThat(response.getBody().getEmail()).isEqualTo("john@example.com");
        
        // Verify in database
        Optional<User> savedUser = userRepository.findByEmail("john@example.com");
        assertThat(savedUser).isPresent();
    }
}
```

## End-to-End Testing

### Selenium Tests

```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@ActiveProfiles("test")
class UserRegistrationE2ETest {
    
    @Autowired
    private WebDriver webDriver;
    
    @Test
    void testUserRegistration() {
        // Given
        webDriver.get("http://localhost:8080/register");
        
        // When
        webDriver.findElement(By.id("name")).sendKeys("John Doe");
        webDriver.findElement(By.id("email")).sendKeys("john@example.com");
        webDriver.findElement(By.id("password")).sendKeys("password123");
        webDriver.findElement(By.id("confirmPassword")).sendKeys("password123");
        webDriver.findElement(By.id("registerButton")).click();
        
        // Then
        WebElement successMessage = webDriver.findElement(By.id("successMessage"));
        assertThat(successMessage.getText()).contains("Registration successful");
    }
}
```

### API E2E Tests

```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class UserWorkflowE2ETest {
    
    @Autowired
    private TestRestTemplate restTemplate;
    
    @Test
    void testCompleteUserWorkflow() {
        // 1. Register user
        UserDto userDto = new UserDto();
        userDto.setName("John Doe");
        userDto.setEmail("john@example.com");
        userDto.setPassword("password123");
        
        ResponseEntity<UserDto> registerResponse = restTemplate.postForEntity(
            "/api/users/register", userDto, UserDto.class);
        assertThat(registerResponse.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        
        // 2. Login user
        LoginDto loginDto = new LoginDto();
        loginDto.setEmail("john@example.com");
        loginDto.setPassword("password123");
        
        ResponseEntity<LoginResponseDto> loginResponse = restTemplate.postForEntity(
            "/api/users/login", loginDto, LoginResponseDto.class);
        assertThat(loginResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        
        String token = loginResponse.getBody().getToken();
        
        // 3. Get user profile
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        HttpEntity<?> entity = new HttpEntity<>(headers);
        
        ResponseEntity<UserDto> profileResponse = restTemplate.exchange(
            "/api/users/profile", HttpMethod.GET, entity, UserDto.class);
        assertThat(profileResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(profileResponse.getBody().getName()).isEqualTo("John Doe");
    }
}
```

## Performance Testing

### Load Testing with JMeter

```xml
<!-- JMeter test plan -->
<?xml version="1.0" encoding="UTF-8"?>
<jmeterTestPlan version="1.2">
  <hashTree>
    <TestPlan testname="Blinders Load Test">
      <elementProp name="TestPlan.arguments" elementType="Arguments" guiclass="ArgumentsPanel">
        <collectionProp name="Arguments.arguments"/>
      </elementProp>
      <stringProp name="TestPlan.user_define_classpath"></stringProp>
      <boolProp name="TestPlan.functional_mode">false</boolProp>
      <boolProp name="TestPlan.serialize_threadgroups">false</boolProp>
      <elementProp name="TestPlan.arguments" elementType="Arguments" guiclass="ArgumentsPanel">
        <collectionProp name="Arguments.arguments"/>
      </elementProp>
      <stringProp name="TestPlan.user_define_classpath"></stringProp>
      <boolProp name="TestPlan.functional_mode">false</boolProp>
      <boolProp name="TestPlan.serialize_threadgroups">false</boolProp>
    </TestPlan>
  </hashTree>
</jmeterTestPlan>
```

### Performance Test with Spring Boot

```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class PerformanceTest {
    
    @Autowired
    private TestRestTemplate restTemplate;
    
    @Test
    void testUserRegistrationPerformance() {
        // Given
        int numberOfUsers = 100;
        List<CompletableFuture<ResponseEntity<UserDto>>> futures = new ArrayList<>();
        
        // When
        long startTime = System.currentTimeMillis();
        
        for (int i = 0; i < numberOfUsers; i++) {
            UserDto userDto = new UserDto();
            userDto.setName("User " + i);
            userDto.setEmail("user" + i + "@example.com");
            userDto.setPassword("password123");
            
            CompletableFuture<ResponseEntity<UserDto>> future = CompletableFuture.supplyAsync(() ->
                restTemplate.postForEntity("/api/users/register", userDto, UserDto.class));
            futures.add(future);
        }
        
        // Wait for all requests to complete
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
        
        long endTime = System.currentTimeMillis();
        long totalTime = endTime - startTime;
        
        // Then
        assertThat(totalTime).isLessThan(5000); // Should complete within 5 seconds
        
        // Verify all requests were successful
        for (CompletableFuture<ResponseEntity<UserDto>> future : futures) {
            assertThat(future.join().getStatusCode()).isEqualTo(HttpStatus.CREATED);
        }
    }
}
```

## Accessibility Testing

### Screen Reader Testing

```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@ActiveProfiles("test")
class AccessibilityTest {
    
    @Autowired
    private WebDriver webDriver;
    
    @Test
    void testScreenReaderCompatibility() {
        // Given
        webDriver.get("http://localhost:8080/login");
        
        // When
        WebElement emailField = webDriver.findElement(By.id("email"));
        WebElement passwordField = webDriver.findElement(By.id("password"));
        WebElement loginButton = webDriver.findElement(By.id("loginButton"));
        
        // Then
        // Check ARIA labels
        assertThat(emailField.getAttribute("aria-label")).isEqualTo("Email address");
        assertThat(passwordField.getAttribute("aria-label")).isEqualTo("Password");
        assertThat(loginButton.getAttribute("aria-label")).isEqualTo("Login to your account");
        
        // Check tab order
        emailField.sendKeys(Keys.TAB);
        WebElement focusedElement = webDriver.switchTo().activeElement();
        assertThat(focusedElement).isEqualTo(passwordField);
        
        passwordField.sendKeys(Keys.TAB);
        focusedElement = webDriver.switchTo().activeElement();
        assertThat(focusedElement).isEqualTo(loginButton);
    }
}
```

### Keyboard Navigation Testing

```java
@Test
void testKeyboardNavigation() {
    // Given
    webDriver.get("http://localhost:8080/register");
    
    // When & Then
    // Test tab navigation
    WebElement nameField = webDriver.findElement(By.id("name"));
    nameField.sendKeys("John Doe");
    nameField.sendKeys(Keys.TAB);
    
    WebElement emailField = webDriver.findElement(By.id("email"));
    assertThat(webDriver.switchTo().activeElement()).isEqualTo(emailField);
    
    emailField.sendKeys("john@example.com");
    emailField.sendKeys(Keys.TAB);
    
    WebElement passwordField = webDriver.findElement(By.id("password"));
    assertThat(webDriver.switchTo().activeElement()).isEqualTo(passwordField);
    
    // Test Enter key submission
    passwordField.sendKeys("password123");
    passwordField.sendKeys(Keys.ENTER);
    
    // Verify form submission
    WebElement successMessage = webDriver.findElement(By.id("successMessage"));
    assertThat(successMessage.isDisplayed()).isTrue();
}
```

## Test Configuration

### Test Properties

```properties
# src/test/resources/application-test.properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=false
logging.level.com.blinders.blinders=DEBUG
```

### Test Database Setup

```java
@Sql(scripts = "/test-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
@Sql(scripts = "/cleanup.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
class UserServiceTest {
    
    @Test
    void testGetUserById() {
        // Test implementation
    }
}
```

### Test Data SQL

```sql
-- test-data.sql
INSERT INTO users (user_id, name, email, password, created_at) VALUES
(1, 'Test User', 'test@example.com', 'encodedPassword', NOW()),
(2, 'Another User', 'another@example.com', 'encodedPassword', NOW());

INSERT INTO roadmaps (roadmap_id, title, description, difficulty_level, created_at) VALUES
(1, 'Test Roadmap', 'Test description', 'BEGINNER', NOW());
```

## Continuous Integration

### GitHub Actions

```yaml
# .github/workflows/test.yml
name: Tests

on:
  push:
    branches: [ main, develop ]
  pull_request:
    branches: [ main ]

jobs:
  test:
    runs-on: ubuntu-latest
    
    steps:
    - uses: actions/checkout@v3
    
    - name: Set up JDK 17
      uses: actions/setup-java@v3
      with:
        java-version: '17'
        distribution: 'temurin'
    
    - name: Cache Maven dependencies
      uses: actions/cache@v3
      with:
        path: ~/.m2
        key: ${{ runner.os }}-m2-${{ hashFiles('**/pom.xml') }}
        restore-keys: ${{ runner.os }}-m2
    
    - name: Run tests
      run: ./mvnw test
    
    - name: Generate test report
      run: ./mvnw jacoco:report
    
    - name: Upload coverage to Codecov
      uses: codecov/codecov-action@v3
```

## Test Best Practices

### 1. Test Naming

```java
// Good
@Test
void testCreateUser_WithValidData_ShouldReturnUser() { }

// Bad
@Test
void test1() { }
```

### 2. Test Structure (AAA Pattern)

```java
@Test
void testGetUserById() {
    // Arrange (Given)
    Long userId = 1L;
    User expectedUser = aUserWithId(userId).build();
    when(userRepository.findById(userId)).thenReturn(Optional.of(expectedUser));
    
    // Act (When)
    User actualUser = userService.getUserById(userId);
    
    // Assert (Then)
    assertThat(actualUser).isEqualTo(expectedUser);
    verify(userRepository).findById(userId);
}
```

### 3. Test Isolation

```java
@BeforeEach
void setUp() {
    // Reset mocks before each test
    reset(userRepository, passwordEncoder);
}
```

### 4. Meaningful Assertions

```java
// Good
assertThat(result).isNotNull();
assertThat(result.getName()).isEqualTo("John Doe");
assertThat(result.getEmail()).isEqualTo("john@example.com");

// Bad
assertThat(result).isNotNull();
```

### 5. Test Coverage

- Aim for 80%+ code coverage
- Focus on critical business logic
- Test edge cases and error conditions
- Don't test getters/setters unless they have logic

## Troubleshooting

### Common Issues

1. **Tests failing due to database state**
   - Use `@Transactional` and `@Rollback`
   - Clean up test data in `@AfterEach`

2. **Mock not working**
   - Check `@ExtendWith(MockitoExtension.class)`
   - Verify `@Mock` and `@InjectMocks` annotations

3. **Integration tests slow**
   - Use `@DataJpaTest` for repository tests
   - Use `@WebMvcTest` for controller tests
   - Use `@SpringBootTest` only when necessary

4. **Test data conflicts**
   - Use unique test data
   - Clean up after tests
   - Use `@DirtiesContext` if needed

## Contact

For questions about testing or quality assurance:

- **Project Lead**: [Your Name](mailto:your.email@example.com)
- **Issues**: [GitHub Issues](https://github.com/your-username/blinders/issues)
- **Discussions**: [GitHub Discussions](https://github.com/your-username/blinders/discussions)
- **Support**: [SUPPORT.md](SUPPORT.md) for comprehensive support information
