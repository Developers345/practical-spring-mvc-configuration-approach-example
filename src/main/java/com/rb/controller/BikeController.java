package com.rb.controller;

import com.rb.dto.BikeDto;
import com.rb.service.ManageBikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class BikeController {

    @Autowired
    private ManageBikeService manageBikeService;

    @RequestMapping("/search-bike.htm")
    public String showBikeSearchPage()
    {
        return "search-bike";
    }

    @RequestMapping("/dosearch-bikes.htm")
    public String doSearchBikes(@RequestParam("bikeName") String bikeName, ModelMap modelMap)
    {
        List<BikeDto> bikeDtos = manageBikeService.searchBikes(bikeName);
        modelMap.addAttribute("bikes",bikeDtos);
        return "bikes";

    }

    /*public void setManageBikeService(ManageBikeService manageBikeService) {
        this.manageBikeService = manageBikeService;
    }*/
}
