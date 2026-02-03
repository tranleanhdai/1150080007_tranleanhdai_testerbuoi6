package com.lab6.ou;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class OrganizationUnitController {

    @GetMapping({"", "/"})
    public String home() {
        return "ou-add";
    }

    @GetMapping("/ou/add")
    public String addForm() {
        return "ou-add";
    }
}
