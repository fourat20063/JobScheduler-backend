package io.adad.schedulerModule.queries.getJobsHistoryByState;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetJobsHistoryByStateQuery {

    private final String state;

    public GetJobsHistoryByStateQuery(String state){
        this.state=state;
    }
}
