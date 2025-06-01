package io.adad.schedulerModule.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

public class JobDisplay {
    @Setter
    @Getter
    private JobDTO jobDTO;
    @Setter
    @Getter
    private String zoneId;
    @Setter
    @Getter
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ssXXX")
    private ZonedDateTime nextRun;

    public JobDisplay(JobDTO jobDTO, String zoneId,ZonedDateTime nextRun){
        this.jobDTO = jobDTO;
        this.zoneId=zoneId;
        this.nextRun=nextRun;
    }


}
