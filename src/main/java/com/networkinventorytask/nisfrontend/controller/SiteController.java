package com.networkinventorytask.nisfrontend.controller;

import com.networkinventorytask.nisfrontend.Service.BackEndApi;
import com.networkinventorytask.nisfrontend.dto.RouterResponse;
import com.networkinventorytask.nisfrontend.dto.SitePageResponse;
import com.networkinventorytask.nisfrontend.dto.SiteResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClientException;

import java.util.List;

@Controller
public class SiteController {

    private final BackEndApi backendApi;

    public SiteController(BackEndApi backendApi) {
        this.backendApi = backendApi;
    }

    @GetMapping("/sites")
    public String getSites(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            HttpSession session,
            Model model) {

        String username =
                (String) session.getAttribute("BACKEND_USERNAME");

        String password =
                (String) session.getAttribute("BACKEND_PASSWORD");

        try {
            SitePageResponse sitePage =
                    backendApi.getSites(username, password, page, size);

            model.addAttribute("sitePage", sitePage);
            model.addAttribute("sites", sitePage.content());

            return "sites";

        } catch (RestClientException ex) {

            model.addAttribute(
                    "error",
                    "Unable to retrieve Network Sites from the backend."
            );

            return "sites";
        }
    }


    @GetMapping("/sites/{id}")
    public String getSiteDashboard(
            @PathVariable Long id,
            HttpSession session,
            Model model) {

        String username =
                (String) session.getAttribute("BACKEND_USERNAME");

        String password =
                (String) session.getAttribute("BACKEND_PASSWORD");

        try {
            SiteResponse site =
                    backendApi.getSite(username, password, id);

            List<RouterResponse> routers =
                    backendApi.getRouters(username, password, id);

            model.addAttribute("site", site);
            model.addAttribute("routers", routers);

            return "dashboard";

        } catch (RestClientException ex) {

            model.addAttribute(
                    "error",
                    "Unable to retrieve site information from the backend."
            );

            return "sites";
        }
    }

}
