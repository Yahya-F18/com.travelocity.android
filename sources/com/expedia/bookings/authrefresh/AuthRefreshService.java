package com.expedia.bookings.authrefresh;

import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.AuthRefreshStatus;
import com.expedia.bookings.platformfeatures.user.AuthRefreshStatusKt;
import com.expedia.bookings.tracking.AuthenticationTracking;
import com.expedia.cars.utils.Extensions;
import com.expedia.cars.utils.ReqResponseLog;
import com.google.android.gms.maps.model.PinConfig;
import com.google.gson.C19427e;
import du3.C23268a;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import xv3.InterfaceC84103o0;

/* compiled from: AuthRefreshService.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001f\u0010\u0016J\u0010\u0010 \u001a\u00020\u000eH\u0086@¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/authrefresh/AuthRefreshService;", "", "Lcom/expedia/bookings/authrefresh/AuthRefreshApi;", "api", "Lcom/google/gson/e;", "gson", "Lcom/expedia/bookings/tracking/AuthenticationTracking;", "authenticationTracking", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "event", "<init>", "(Lcom/expedia/bookings/authrefresh/AuthRefreshApi;Lcom/google/gson/e;Lcom/expedia/bookings/tracking/AuthenticationTracking;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;)V", "Lcom/expedia/bookings/platformfeatures/user/AuthRefreshStatus;", "status", "", "responseCode", "Lokhttp3/Headers;", "headers", "", "logAndTrackFailureIfApplicable", "(Lcom/expedia/bookings/platformfeatures/user/AuthRefreshStatus;Ljava/lang/String;Lokhttp3/Headers;)V", "Lretrofit2/Response;", "Lcom/expedia/bookings/authrefresh/AuthRefreshResponse;", ReqResponseLog.KEY_RESPONSE, "getPreconditionFailedAuthStatus", "(Lretrofit2/Response;)Lcom/expedia/bookings/platformfeatures/user/AuthRefreshStatus;", "trackRefreshFailureIfApplicable", "(Lcom/expedia/bookings/platformfeatures/user/AuthRefreshStatus;)V", "httpStatusCode", "logToTelemetryIfApplicable", "refreshAndGetStatus", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/authrefresh/AuthRefreshApi;", "Lcom/google/gson/e;", "Lcom/expedia/bookings/tracking/AuthenticationTracking;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AuthRefreshService {
    public static final int $stable = 8;

    @NotNull
    private final AuthRefreshApi api;

    @NotNull
    private final AuthenticationTracking authenticationTracking;

    @NotNull
    private final SystemEvent event;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    /* compiled from: AuthRefreshService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.authrefresh.AuthRefreshService", m123675f = "AuthRefreshService.kt", m123676l = {PinConfig.BITMAP_WIDTH_DP}, m123677m = "refreshAndGetStatus")
    /* renamed from: com.expedia.bookings.authrefresh.AuthRefreshService$refreshAndGetStatus$1 */
    public static final class C106751 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C106751(Continuation<? super C106751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthRefreshService.this.refreshAndGetStatus(this);
        }
    }

    /* compiled from: AuthRefreshService.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lcom/expedia/bookings/platformfeatures/user/AuthRefreshStatus;", "<anonymous>", "(Lxv3/o0;)Lcom/expedia/bookings/platformfeatures/user/AuthRefreshStatus;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.authrefresh.AuthRefreshService$refreshAndGetStatus$2", m123675f = "AuthRefreshService.kt", m123676l = {27}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.authrefresh.AuthRefreshService$refreshAndGetStatus$2 */
    public static final class C106762 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super AuthRefreshStatus>, Object> {
        int label;

        public C106762(Continuation<? super C106762> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AuthRefreshService.this.new C106762(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AuthRefreshApi authRefreshApi = AuthRefreshService.this.api;
                this.label = 1;
                obj = authRefreshApi.refresh(this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            Response response = (Response) obj;
            int iCode = response.code();
            AuthRefreshStatus preconditionFailedAuthStatus = (iCode == 401 || iCode == 403) ? AuthRefreshStatus.AUTH_ERROR : iCode == 412 ? AuthRefreshService.this.getPreconditionFailedAuthStatus(response) : (200 > iCode || iCode >= 300) ? AuthRefreshStatus.NON_AUTH_ERROR : AuthRefreshStatus.f48940OK;
            AuthRefreshService.this.logAndTrackFailureIfApplicable(preconditionFailedAuthStatus, String.valueOf(iCode), response.headers());
            return preconditionFailedAuthStatus;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super AuthRefreshStatus> continuation) {
            return ((C106762) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AuthRefreshService(@NotNull AuthRefreshApi api, @NotNull C19427e gson, @NotNull AuthenticationTracking authenticationTracking, @NotNull SystemEventLogger systemEventLogger, @NotNull SystemEvent event) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(authenticationTracking, "authenticationTracking");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(event, "event");
        this.api = api;
        this.gson = gson;
        this.authenticationTracking = authenticationTracking;
        this.systemEventLogger = systemEventLogger;
        this.event = event;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthRefreshStatus getPreconditionFailedAuthStatus(Response<AuthRefreshResponse> response) {
        ResponseBody responseBodyErrorBody = response.errorBody();
        String errorCode = ((AuthRefreshResponse) this.gson.m53906l(responseBodyErrorBody != null ? responseBodyErrorBody.string() : null, AuthRefreshResponse.class)).getErrorCode();
        return Intrinsics.m123810e(errorCode, "logout.passReset.user") ? AuthRefreshStatus.USER_PASSWORD_RESET : Intrinsics.m123810e(errorCode, "logout.passReset.bupu") ? AuthRefreshStatus.SYSTEM_PASSWORD_RESET : AuthRefreshStatus.NON_AUTH_ERROR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logAndTrackFailureIfApplicable(AuthRefreshStatus status, String responseCode, Headers headers) {
        Log.m40552d("AUTH_REFRESH", "Code: " + responseCode + ", Status: " + status.name());
        logToTelemetryIfApplicable(status, responseCode, headers);
        trackRefreshFailureIfApplicable(status);
    }

    public static /* synthetic */ void logAndTrackFailureIfApplicable$default(AuthRefreshService authRefreshService, AuthRefreshStatus authRefreshStatus, String str, Headers headers, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            headers = null;
        }
        authRefreshService.logAndTrackFailureIfApplicable(authRefreshStatus, str, headers);
    }

    private final void logToTelemetryIfApplicable(AuthRefreshStatus status, String httpStatusCode, Headers headers) {
        String str;
        if (status != AuthRefreshStatus.f48940OK) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("httpStatusCode", httpStatusCode);
            linkedHashMap.put("status", status.name());
            if (headers != null && (str = headers.get(Extensions.KEY_TRACE_ID)) != null) {
                linkedHashMap.put("trace-id", str);
            }
            SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, this.event, linkedHashMap, null, 4, null);
        }
    }

    private final void trackRefreshFailureIfApplicable(AuthRefreshStatus status) {
        if (AuthRefreshStatusKt.shouldSignOutUser(status)) {
            this.authenticationTracking.trackRefreshFailure();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refreshAndGetStatus(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.bookings.platformfeatures.user.AuthRefreshStatus> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.expedia.bookings.authrefresh.AuthRefreshService.C106751
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.bookings.authrefresh.AuthRefreshService$refreshAndGetStatus$1 r0 = (com.expedia.bookings.authrefresh.AuthRefreshService.C106751) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.authrefresh.AuthRefreshService$refreshAndGetStatus$1 r0 = new com.expedia.bookings.authrefresh.AuthRefreshService$refreshAndGetStatus$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.L$0
            com.expedia.bookings.authrefresh.AuthRefreshService r6 = (com.expedia.bookings.authrefresh.AuthRefreshService) r6
            kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Exception -> L2d
            goto L4f
        L2d:
            r0 = move-exception
            r7 = r0
            r0 = r6
            goto L52
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            kotlin.ResultKt.m122984b(r7)
            com.expedia.bookings.authrefresh.AuthRefreshService$refreshAndGetStatus$2 r7 = new com.expedia.bookings.authrefresh.AuthRefreshService$refreshAndGetStatus$2     // Catch: java.lang.Exception -> L2d
            r2 = 0
            r7.<init>(r2)     // Catch: java.lang.Exception -> L2d
            r0.L$0 = r6     // Catch: java.lang.Exception -> L2d
            r0.label = r3     // Catch: java.lang.Exception -> L2d
            r2 = 4000(0xfa0, double:1.9763E-320)
            java.lang.Object r7 = xv3.C84047b3.m264446c(r2, r7, r0)     // Catch: java.lang.Exception -> L2d
            if (r7 != r1) goto L4f
            return r1
        L4f:
            com.expedia.bookings.platformfeatures.user.AuthRefreshStatus r7 = (com.expedia.bookings.platformfeatures.user.AuthRefreshStatus) r7     // Catch: java.lang.Exception -> L2d
            return r7
        L52:
            com.expedia.bookings.platformfeatures.user.AuthRefreshStatus r1 = com.expedia.bookings.platformfeatures.user.AuthRefreshStatus.NON_AUTH_ERROR
            java.lang.String r6 = r7.getMessage()
            if (r6 != 0) goto L5c
            java.lang.String r6 = "Exception"
        L5c:
            r2 = r6
            r4 = 4
            r5 = 0
            r3 = 0
            logAndTrackFailureIfApplicable$default(r0, r1, r2, r3, r4, r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.authrefresh.AuthRefreshService.refreshAndGetStatus(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
