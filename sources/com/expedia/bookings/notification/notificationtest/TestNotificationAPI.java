package com.expedia.bookings.notification.notificationtest;

import io.ably.lib.http.HttpConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* compiled from: TestNotificationAPI.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\fH§@¢\u0006\u0002\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/notification/notificationtest/TestNotificationAPI;", "", "getBearNotification", "Lretrofit2/Response;", "Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesforceBearResponse;", "notification", "Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesforceBearRequest;", "(Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesforceBearRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "triggerSalesforceNotification", "Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesForceResponse;", "Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesForceRequest;", "authorizationHeader", "", "(Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesForceRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TestNotificationAPI {
    @POST("token")
    Object getBearNotification(@Body @NotNull TestNotificationSalesforceBearRequest testNotificationSalesforceBearRequest, @NotNull Continuation<? super Response<TestNotificationSalesforceBearResponse>> continuation);

    @POST("https://mcqg6fvpk71lcfdrsv1ynl007x-y.rest.marketingcloudapis.com/push/v1/messagecontact/MToxMTQ6MA/send")
    Object triggerSalesforceNotification(@Body @NotNull TestNotificationSalesForceRequest testNotificationSalesForceRequest, @Header(HttpConstants.Headers.AUTHORIZATION) @NotNull String str, @NotNull Continuation<? super Response<TestNotificationSalesForceResponse>> continuation);
}
