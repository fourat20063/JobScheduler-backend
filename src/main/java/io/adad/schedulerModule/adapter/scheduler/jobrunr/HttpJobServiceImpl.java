package io.adad.schedulerModule.adapter.scheduler.jobrunr;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
@Service
public class HttpJobServiceImpl implements HttpJobService {

    private final RestTemplate restTemplate;

    public HttpJobServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public void makeHttpCall(String url,String jobId) {
        restTemplate.postForEntity(url, null, String.class);
        System.out.println("Triggered: " + url);

    }
}
