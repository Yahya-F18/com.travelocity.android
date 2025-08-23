package com.expedia.bookings.activity;

import com.expedia.bookings.deeplink.CommunicationCenterDeepLinkParserHelper;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tracking.ChatBotTracking;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class ChatBotWebViewActivity_MembersInjector implements InterfaceC53110b<ChatBotWebViewActivity> {
    private final InterfaceC83974a<ChatBotTracking> chatBotTrackingProvider;
    private final InterfaceC83974a<CommunicationCenterDeepLinkParserHelper> communicationCenterDeepLinkParserHelperProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public ChatBotWebViewActivity_MembersInjector(InterfaceC83974a<ChatBotTracking> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<CommunicationCenterDeepLinkParserHelper> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.chatBotTrackingProvider = interfaceC83974a;
        this.systemEventLoggerProvider = interfaceC83974a2;
        this.communicationCenterDeepLinkParserHelperProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
    }

    public static InterfaceC53110b<ChatBotWebViewActivity> create(InterfaceC83974a<ChatBotTracking> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<CommunicationCenterDeepLinkParserHelper> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new ChatBotWebViewActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static void injectChatBotTracking(ChatBotWebViewActivity chatBotWebViewActivity, ChatBotTracking chatBotTracking) {
        chatBotWebViewActivity.chatBotTracking = chatBotTracking;
    }

    public static void injectCommunicationCenterDeepLinkParserHelper(ChatBotWebViewActivity chatBotWebViewActivity, CommunicationCenterDeepLinkParserHelper communicationCenterDeepLinkParserHelper) {
        chatBotWebViewActivity.communicationCenterDeepLinkParserHelper = communicationCenterDeepLinkParserHelper;
    }

    public static void injectSystemEventLogger(ChatBotWebViewActivity chatBotWebViewActivity, SystemEventLogger systemEventLogger) {
        chatBotWebViewActivity.systemEventLogger = systemEventLogger;
    }

    public static void injectTnLEvaluator(ChatBotWebViewActivity chatBotWebViewActivity, TnLEvaluator tnLEvaluator) {
        chatBotWebViewActivity.tnLEvaluator = tnLEvaluator;
    }

    public void injectMembers(ChatBotWebViewActivity chatBotWebViewActivity) {
        injectChatBotTracking(chatBotWebViewActivity, this.chatBotTrackingProvider.get());
        injectSystemEventLogger(chatBotWebViewActivity, this.systemEventLoggerProvider.get());
        injectCommunicationCenterDeepLinkParserHelper(chatBotWebViewActivity, this.communicationCenterDeepLinkParserHelperProvider.get());
        injectTnLEvaluator(chatBotWebViewActivity, this.tnLEvaluatorProvider.get());
    }
}
