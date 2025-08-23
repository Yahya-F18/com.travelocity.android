package com.expedia.bookings.notification;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import or3.C58287c;
import or3.InterfaceC58286b;
import org.jetbrains.annotations.NotNull;

/* compiled from: FCMListenerService.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/notification/FCMListenerService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "onMessageReceived", "", GrowthMobileProviderImpl.MESSAGE, "Lcom/google/firebase/messaging/RemoteMessage;", "onNewToken", "newToken", "", "getService", "Lcom/expedia/bookings/notification/FCMListenerService$FirebaseMessagingServiceInterface;", "FirebaseMessagingServiceInterface", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FCMListenerService extends FirebaseMessagingService {
    public static final int $stable = 0;

    /* compiled from: FCMListenerService.kt */
    @InterfaceC58286b
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/notification/FCMListenerService$FirebaseMessagingServiceInterface;", "", "messageHandler", "Lcom/expedia/bookings/notification/NotificationMessageReceiveHandler;", "getMessageHandler", "()Lcom/expedia/bookings/notification/NotificationMessageReceiveHandler;", "tokenChangeHandler", "Lcom/expedia/bookings/notification/NotificationTokenChangeHandler;", "getTokenChangeHandler", "()Lcom/expedia/bookings/notification/NotificationTokenChangeHandler;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface FirebaseMessagingServiceInterface {
        @NotNull
        NotificationMessageReceiveHandler getMessageHandler();

        @NotNull
        NotificationTokenChangeHandler getTokenChangeHandler();
    }

    private final FirebaseMessagingServiceInterface getService() {
        Object objM182402a = C58287c.m182402a(getApplicationContext(), FirebaseMessagingServiceInterface.class);
        Intrinsics.checkNotNullExpressionValue(objM182402a, "get(...)");
        return (FirebaseMessagingServiceInterface) objM182402a;
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(@NotNull RemoteMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        getService().getMessageHandler().handleMessageReceived(message);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(@NotNull String newToken) {
        Intrinsics.checkNotNullParameter(newToken, "newToken");
        getService().getTokenChangeHandler().handleTokenChange(newToken);
    }
}
