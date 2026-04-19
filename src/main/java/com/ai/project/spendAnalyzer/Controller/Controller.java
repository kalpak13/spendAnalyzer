package com.ai.project.spendAnalyzer.Controller;

import com.ai.project.spendAnalyzer.response.AnalyticsResponse;
import com.ai.project.spendAnalyzer.services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/")
public class Controller {
   @Autowired
    private AnalyticsService analyticsService;
   @Autowired
   Loader loader;

 @Autowired
   AiService aiService;

 @Autowired
 QueryIntentService intentService;
@Autowired
 QueryExecutionService executionService;

//   @GetMapping("analytics/summary")
//    ResponseEntity<AnalyticsResponse> getSummary(@RequestParam(required = false,defaultValue = "",name="startDate") String startDate, @RequestParam(required = false,defaultValue = "",name="endDate") String endDate,
//                                                 @RequestParam(required=false ,defaultValue="TRX_TYPE",name="summaryType") String summaryType){
//        return ResponseEntity.ok(analyticsService.getSummary(startDate,endDate,summaryType));
//    }



    @PutMapping("/upload")
    ResponseEntity<String> uploadFile(@RequestBody MultipartFile file){

       try {
           loader.ingest(file);
       }catch (Exception e){
           e.printStackTrace();
       }

       return ResponseEntity.ok("file uploaded successfully");

    }

    @GetMapping("user/query")
    ResponseEntity<String>  resolveUserQuery(@RequestParam( name = "q" ,required= true) String query){
        return ResponseEntity.ok(intentService.handleUserQuery(query));

    }


}
