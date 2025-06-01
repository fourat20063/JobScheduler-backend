package io.adad.schedulerModule.domain;

import lombok.Data;

@Data
public class HistoryStatsDTO {
    private int dayNum7Failed;
    private int dayNum7Succ;
    private int dayNum6Failed;
    private int dayNum6Succ;
    private int dayNum5Failed;
    private int dayNum5Succ;
    private int dayNum4Failed;
    private int dayNum4Succ;
    private int dayNum3Failed;
    private int dayNum3Succ;
    private int dayNum2Failed;
    private int dayNum2Succ;
    private int dayNum1Failed;
    private int dayNum1Succ;


}
