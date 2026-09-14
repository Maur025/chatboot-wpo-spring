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
}
