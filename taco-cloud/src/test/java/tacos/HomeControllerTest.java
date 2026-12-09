package tacos;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import tacos.data.IngredientRepository;
import tacos.data.UserRepository;
import tacos.security.SecurityConfig;

import tacos.data.IngredientRepository;
import tacos.data.OrderRepository;
<<<<<<< HEAD
import tacos.web.OrderProps;

@WebMvcTest
=======
import tacos.data.UserRepository;
import tacos.security.SecurityConfig;
import tacos.web.WebConfig;

@WebMvcTest(WebConfig.class)
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
@Import(SecurityConfig.class)
public class HomeControllerTest {

  @Autowired
  private MockMvc mockMvc;
  
  @MockitoBean
  private IngredientRepository ingredientRepository;

  @MockitoBean
  private UserRepository userRepository;

  @MockitoBean
  private OrderRepository orderRepository;

  @MockitoBean
<<<<<<< HEAD
  private OrderProps orderProps;
  
=======
  private UserRepository userRepository;

>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
  @Test
  public void testHomePage() throws Exception {
    mockMvc.perform(get("/"))
      .andExpect(status().isOk())
      .andExpect(view().name("home"))
      .andExpect(content().string(
          containsString("Welcome to...")));  
  }

}
