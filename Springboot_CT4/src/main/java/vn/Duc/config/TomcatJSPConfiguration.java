package vn.Duc.config;

import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;

import org.springframework.boot.web.server.WebServerFactory;

import org.springframework.boot.web.server.WebServerFactoryCustomizer;

import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;

// Đây là annotation của Spring

//Dùng để đánh dấu class cấu hình (khai báo Bean)

//Tương đương với file XML cấu hình trong Spring cũ
@Configuration

//Đánh dấu phương thức tạo Bean
// Khi ứng dụng Spring Boot chạy, nó scan thấy @Configuration.

//Nó gọi các method có @Bean bên trong class đó.

//Kết quả trả về của method ("Hello Bean") sẽ được đưa vào Spring Container như một bean.

//Ở chỗ khác bạn có thể @Autowired hoặc inject bean này để dùng.

public class TomcatJSPConfiguration {

	@Bean

	public WebServerFactoryCustomizer<WebServerFactory> staticResourceCustomizer() {

		return factory -> {

			if (factory instanceof TomcatServletWebServerFactory tomcatFactory) {

				tomcatFactory.addContextCustomizers(
						context -> context.addLifecycleListener(new JSPStaticResourceConfigurer(context)));
			}

		};

	}

}
