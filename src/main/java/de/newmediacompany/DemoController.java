package de.newmediacompany;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DemoController {

    @GetMapping("/")
    public Page<String> index() {
        return new PageImpl<>(
                List.of("A", "B", "C", "D", "E", "F", "G", "H", "I", "J"),
                Pageable.ofSize(10),
                100L
        );
    }

}
