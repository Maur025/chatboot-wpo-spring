package com.kernotec.chatbootwp.rest;

public class ApiSpec {

  private static final String ROOT_PATH = "/api";

  public static final class WhatsappWebhookSpec {

    public static final String BASE_PATH = ROOT_PATH + "/whatsapp-webhook";
    public static final String TAG_NAME = "WHATSAPP WEBHOOK";
    public static final String TAG_DESCRIPTION = "Whatsapp Webhook management";

    private WhatsappWebhookSpec() {
    }
  }

  public static final class ChatbotModelTestSpec {

    public static final String BASE_PATH = ROOT_PATH + "/chatbot-model-test";
    public static final String TAG_NAME = "CHATBOT MODEL TEST";
    public static final String TAG_DESCRIPTION = "Chatbot Model Test management";

    private ChatbotModelTestSpec() {
    }
  }

  public static final class RabbitQueueTestSpec {

    public static final String BASE_PATH = ROOT_PATH + "/rabbit-queue-test";
    public static final String TAG_NAME = "RABBIT QUEUE TEST";
    public static final String TAG_DESCRIPTION = "Rabbit Queue Test management";

    private RabbitQueueTestSpec() {
    }
  }

  public static final class CompanySpec {

    public static final String BASE_PATH = ROOT_PATH + "/company";
    public static final String TAG_NAME = "COMPANY";
    public static final String TAG_DESCRIPTION = "Company management";

    private CompanySpec() {
    }
  }
}
