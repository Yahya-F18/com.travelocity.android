package com.expedia.bookings.notification.notificationtest;

import com.google.gson.C19427e;
import com.google.gson.C19428f;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: MockNotificationSFService.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0013\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/notification/notificationtest/MockNotificationSFService;", "", "Lcom/expedia/bookings/notification/notificationtest/NotificationInterceptorSF;", "interceptor", "<init>", "(Lcom/expedia/bookings/notification/notificationtest/NotificationInterceptorSF;)V", "Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesforceBearRequest;", "notificationObject", "Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesforceBearResponse;", "getNotificationBear", "(Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesforceBearRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesForceRequest;", "", "accessToken", "", "triggerNotificationSF", "(Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesForceRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/gson/e;", "kotlin.jvm.PlatformType", "gson", "Lcom/google/gson/e;", "Lokhttp3/OkHttpClient;", "httpClient", "Lokhttp3/OkHttpClient;", "baseURL", "Ljava/lang/String;", "Lcom/expedia/bookings/notification/notificationtest/TestNotificationAPI;", "notificationApi$delegate", "Lkotlin/Lazy;", "getNotificationApi", "()Lcom/expedia/bookings/notification/notificationtest/TestNotificationAPI;", "notificationApi", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MockNotificationSFService {
    public static final int $stable = 8;

    @NotNull
    private final String baseURL;
    private final C19427e gson;

    @NotNull
    private OkHttpClient httpClient;

    /* renamed from: notificationApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy notificationApi;

    /* compiled from: MockNotificationSFService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.notification.notificationtest.MockNotificationSFService", m123675f = "MockNotificationSFService.kt", m123676l = {25}, m123677m = "getNotificationBear")
    /* renamed from: com.expedia.bookings.notification.notificationtest.MockNotificationSFService$getNotificationBear$1 */
    public static final class C120561 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C120561(Continuation<? super C120561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockNotificationSFService.this.getNotificationBear(null, this);
        }
    }

    /* compiled from: MockNotificationSFService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.notification.notificationtest.MockNotificationSFService", m123675f = "MockNotificationSFService.kt", m123676l = {30}, m123677m = "triggerNotificationSF")
    /* renamed from: com.expedia.bookings.notification.notificationtest.MockNotificationSFService$triggerNotificationSF$1 */
    public static final class C120571 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C120571(Continuation<? super C120571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockNotificationSFService.this.triggerNotificationSF(null, null, this);
        }
    }

    public MockNotificationSFService(@NotNull NotificationInterceptorSF interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.gson = new C19428f().m53935c();
        this.httpClient = new OkHttpClient.Builder().addInterceptor(interceptor).build();
        this.baseURL = "https://mcqg6fvpk71lcfdrsv1ynl007x-y.auth.marketingcloudapis.com/v2/";
        this.notificationApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.notification.notificationtest.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MockNotificationSFService.notificationApi_delegate$lambda$0(this.f48932d);
            }
        });
    }

    private final TestNotificationAPI getNotificationApi() {
        Object value = this.notificationApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TestNotificationAPI) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TestNotificationAPI notificationApi_delegate$lambda$0(MockNotificationSFService mockNotificationSFService) {
        return (TestNotificationAPI) new Retrofit.Builder().baseUrl(mockNotificationSFService.baseURL).addConverterFactory(GsonConverterFactory.create(mockNotificationSFService.gson)).client(mockNotificationSFService.httpClient).build().create(TestNotificationAPI.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getNotificationBear(@org.jetbrains.annotations.NotNull com.expedia.bookings.notification.notificationtest.TestNotificationSalesforceBearRequest r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.bookings.notification.notificationtest.TestNotificationSalesforceBearResponse> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.expedia.bookings.notification.notificationtest.MockNotificationSFService.C120561
            if (r0 == 0) goto L13
            r0 = r11
            com.expedia.bookings.notification.notificationtest.MockNotificationSFService$getNotificationBear$1 r0 = (com.expedia.bookings.notification.notificationtest.MockNotificationSFService.C120561) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.notification.notificationtest.MockNotificationSFService$getNotificationBear$1 r0 = new com.expedia.bookings.notification.notificationtest.MockNotificationSFService$getNotificationBear$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r11)
            goto L41
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L31:
            kotlin.ResultKt.m122984b(r11)
            com.expedia.bookings.notification.notificationtest.TestNotificationAPI r9 = r9.getNotificationApi()
            r0.label = r3
            java.lang.Object r11 = r9.getBearNotification(r10, r0)
            if (r11 != r1) goto L41
            return r1
        L41:
            retrofit2.Response r11 = (retrofit2.Response) r11
            java.lang.Object r9 = r11.body()
            com.expedia.bookings.notification.notificationtest.TestNotificationSalesforceBearResponse r9 = (com.expedia.bookings.notification.notificationtest.TestNotificationSalesforceBearResponse) r9
            if (r9 != 0) goto L5a
            com.expedia.bookings.notification.notificationtest.TestNotificationSalesforceBearResponse r0 = new com.expedia.bookings.notification.notificationtest.TestNotificationSalesforceBearResponse
            r7 = 63
            r8 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
        L5a:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.notification.notificationtest.MockNotificationSFService.getNotificationBear(com.expedia.bookings.notification.notificationtest.TestNotificationSalesforceBearRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object triggerNotificationSF(@org.jetbrains.annotations.NotNull com.expedia.bookings.notification.notificationtest.TestNotificationSalesForceRequest r5, @org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.expedia.bookings.notification.notificationtest.MockNotificationSFService.C120571
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.bookings.notification.notificationtest.MockNotificationSFService$triggerNotificationSF$1 r0 = (com.expedia.bookings.notification.notificationtest.MockNotificationSFService.C120571) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.notification.notificationtest.MockNotificationSFService$triggerNotificationSF$1 r0 = new com.expedia.bookings.notification.notificationtest.MockNotificationSFService$triggerNotificationSF$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r7)
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r7)
            com.expedia.bookings.notification.notificationtest.TestNotificationAPI r4 = r4.getNotificationApi()
            r0.label = r3
            java.lang.Object r7 = r4.triggerSalesforceNotification(r5, r6, r0)
            if (r7 != r1) goto L41
            return r1
        L41:
            retrofit2.Response r7 = (retrofit2.Response) r7
            boolean r4 = r7.isSuccessful()
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.notification.notificationtest.MockNotificationSFService.triggerNotificationSF(com.expedia.bookings.notification.notificationtest.TestNotificationSalesForceRequest, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
