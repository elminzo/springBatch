package com.mickym.batch_processing_demo.listener;

import com.mickym.batch_processing_demo.entity.Customer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.listener.SkipListener;
import org.springframework.batch.core.step.StepExecution;
import tools.jackson.databind.ObjectMapper;


public class StepSkipListener implements SkipListener<Customer, Number> {

    Logger logger = LoggerFactory.getLogger(StepSkipListener.class);

    StepExecution stepExecution;

    @Override
    public void onSkipInRead(Throwable t) {
        logger.info("A failure on read {}",t.getMessage());
    }

    @Override
    public void onSkipInWrite(Number item, Throwable t) {
        logger.info("A failure on write {},  {}",t.getMessage(), item);
    }

    @Override
    public void onSkipInProcess(Customer item, Throwable t) {
        logger.info("Item {}", new ObjectMapper()
                .writeValueAsString(item)+" was skipped due to exception {}",
                t.getMessage());
    }
}
