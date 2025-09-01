package io.adad.schedulerModule.UnitTest.commands;

public class ScheduledJobsUnitTests {
    /*private ScheduledJobsRepositoryPort scheduledJobsRepository;
    private JobSchedulerPort jobScheduler;
    private ScheduleJobCommandHandler scheduleJobCommandHandler;

    @BeforeEach
    void setUp() {
       this.scheduledJobsRepository = new ScheduledJobsInMemoryRepository();
       this.jobScheduler = new JobSchedulerInMemoryImpl();
       this.scheduleJobCommandHandler = new ScheduleJobCommandHandler(scheduledJobsRepository, jobScheduler);
    }

    @Test
    void shouldReturnFirstJobWhenNotExists() {
        //given
        final var firstJob = new JobDTO("firstJob", "* 5 * * *", "test");
        final var command = new ScheduleJobCommand(firstJob.getJobName(), firstJob.getCronExpression(), firstJob.getUrl());
        //when
        this.scheduleJobCommandHandler.handle(command);
        //then
        var receivedJobJobMetada = scheduledJobsRepository.findByName(firstJob.getJobName());
        // a completer var receivedJobrun = jobScheduler.findByName(firstJob.getJobName());
        Assertions.assertTrue(receivedJobJobMetada.isPresent());
        Assertions.assertTrue(receivedJobrun.isPresent());
        //comparer receivedJobrun and receivedJobJobMetada





    } */

}
