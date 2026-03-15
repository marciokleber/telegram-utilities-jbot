package com.github.marciokleber;

import com.github.marciokleber.bot.Bot;
import com.github.marciokleber.config.ConfigurationProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;

public class Main {

    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args){

        try(TelegramBotsLongPollingApplication botsApplication = new TelegramBotsLongPollingApplication()){
            botsApplication.registerBot(ConfigurationProperties.get("telegram.token"), new Bot());
            logger.info("Bot successfully started!");
            Thread.currentThread().join();
        } catch (Exception e) {
            logger.error("Bot failed to start", e);
        }
    }

}