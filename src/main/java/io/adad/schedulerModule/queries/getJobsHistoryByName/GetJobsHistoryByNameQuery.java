package io.adad.schedulerModule.queries.getJobsHistoryByName;


public class GetJobsHistoryByNameQuery {

    private final String name;

    public GetJobsHistoryByNameQuery(String name) {
        this.name = name;
    }


    public String getName() {
        return name;
    }
}
