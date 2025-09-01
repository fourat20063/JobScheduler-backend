package io.adad.schedulerModule.domain;

import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Getter
@Setter
public class RecurringJobDTO {

    private  String id;
    private Integer version;
    private String jobasjson;
    private ZonedDateTime createdAt;

    public RecurringJobDTO(String id, Integer version, String jobasjson, ZonedDateTime createdAt) {
        this.id = id;
        this.version = version;
        this.jobasjson = jobasjson;
        this.createdAt = createdAt;
    }




}
