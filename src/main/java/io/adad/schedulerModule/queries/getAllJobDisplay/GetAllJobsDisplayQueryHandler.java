package io.adad.schedulerModule.queries.getAllJobDisplay;


import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.domain.JobDisplay;
import io.adad.schedulerModule.ports.JobPersistencePort;
import io.adad.schedulerModule.ports.JobSchedulerPort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetAllJobsDisplayQueryHandler {

    private final JobSchedulerPort jobSchedulerPort;

    public GetAllJobsDisplayQueryHandler ( JobSchedulerPort jobSchedulerPort ){
        this.jobSchedulerPort=jobSchedulerPort;
    }

    public List<JobDisplay> handle(GetAllJobsDisplayQuery query){
        return this.jobSchedulerPort.getAllJobDisplays();
    }
}
