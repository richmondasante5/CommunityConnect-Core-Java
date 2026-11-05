package com.richmond.communityconnect;

import com.richmond.communityconnect.model.CommunityItem;
import com.richmond.communityconnect.repository.JsonCommunityRepository;
import com.richmond.communityconnect.service.AlertService;
import com.richmond.communityconnect.service.CommunityService;
import com.richmond.communityconnect.service.ReportService;
import com.richmond.communityconnect.ui.CommunityConsole;

import java.util.List;

public class CommunityConnectApplication {

    public static void main(String[] args) {

        JsonCommunityRepository jsonCommunityRepository = new JsonCommunityRepository();
        List<CommunityItem> communityItems = jsonCommunityRepository.loadCommunityItems();
        CommunityService communityService = new CommunityService(communityItems);
        AlertService alertService = new AlertService();
        ReportService reportService = new ReportService();

        CommunityConsole communityConsole = new CommunityConsole(communityService, alertService, jsonCommunityRepository, reportService);

        communityConsole.start();

    }
}