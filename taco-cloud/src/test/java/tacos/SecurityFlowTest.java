package tacos;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import tacos.data.UserRepository;

@SpringBootTest
@AutoConfigureMockMvc
public class SecurityFlowTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private UserRepository userRepo;

  @Autowired
  private PasswordEncoder passwordEncoder;

  @Test
  public void unauthenticatedUsersRedirectedToLogin() throws Exception {
    mockMvc.perform(get("/design"))
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/login"));

    mockMvc.perform(get("/cart"))
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/login"));
  }

  @Test
  public void registerAndLoginFlowWorks() throws Exception {
    // 1. ทดสอบสมัครสมาชิก
    mockMvc.perform(post("/register")
        .with(csrf())
        .param("username", "secuser")
        .param("password", "secret123")
        .param("confirm", "secret123")
        .param("fullname", "Security User")
        .param("street", "123 Main St")
        .param("city", "Bangkok")
        .param("state", "BK")
        .param("zip", "10110")
        .param("phone", "0812345678"))
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/login"));

    User savedUser = userRepo.findByUsername("secuser");
    assertThat(savedUser).isNotNull();
    assertThat(passwordEncoder.matches("secret123", savedUser.getPassword())).isTrue();

    // 2. ทดสอบล็อกอินด้วยรหัสผ่านถูกต้อง
    mockMvc.perform(post("/login")
        .with(csrf())
        .param("username", "secuser")
        .param("password", "secret123"))
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/design"));

    // 3. ทดสอบล็อกอินด้วยรหัสผ่านผิด
    mockMvc.perform(post("/login")
        .with(csrf())
        .param("username", "secuser")
        .param("password", "wrongpassword"))
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/login?error"));
  }

}