package yk0;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19427e;
import du3.C23268a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import tz2.InterfaceC74589u;
import vx3.C78546a;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;
import yz2.SystemEvent;

/* compiled from: CheckoutTelemetryProvider.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J=\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0016J \u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lyk0/f;", "Ltz2/u;", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfig", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "<init>", "(Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "Lyz2/a;", "event", "", "data", "", GrowthMobileProviderImpl.MESSAGE, "", "throwable", "", "log", "(Lyz2/a;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Throwable;)V", "", "(Lyz2/a;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Throwable;)V", "Lcom/expedia/android/foundation/remotelogger/model/Log$Level;", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/androidcommon/checkout/CheckoutLoggingEvent;", "e", "(Lcom/expedia/android/foundation/remotelogger/model/Log$Level;Lcom/expedia/bookings/androidcommon/checkout/CheckoutLoggingEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Lcom/expedia/android/foundation/remotelogger/model/Log$Level;Lcom/expedia/bookings/androidcommon/checkout/CheckoutLoggingEvent;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "b", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcom/expedia/bookings/platformfeatures/user/UserState;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yk0.f */
/* loaded from: classes17.dex */
public final class C85666f implements InterfaceC74589u {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RemoteLogger remoteLogger;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final BuildConfigProvider buildConfig;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final UserState userState;

    /* compiled from: CheckoutTelemetryProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.util.CheckoutTelemetryProvider$logger$2", m123675f = "CheckoutTelemetryProvider.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yk0.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f353406d;

        /* renamed from: f */
        public final /* synthetic */ CheckoutLoggingEvent f353408f;

        /* renamed from: g */
        public final /* synthetic */ Log.Level f353409g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CheckoutLoggingEvent checkoutLoggingEvent, Log.Level level, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f353408f = checkoutLoggingEvent;
            this.f353409g = level;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C85666f.this.new a(this.f353408f, this.f353409g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            JSONObject jSONObject;
            C23268a.m68194g();
            if (this.f353406d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (C85666f.this.buildConfig.getIsDebug()) {
                C78546a.INSTANCE.mo246636a("CheckoutLogger : " + this.f353408f, new Object[0]);
            }
            try {
                jSONObject = new JSONObject(new C19427e().m53917x(this.f353408f));
            } catch (Exception unused) {
                jSONObject = new JSONObject("{\"checkoutSessionId\":\"" + this.f353408f.getCheckoutSessionId() + "\"}");
            }
            jSONObject.put("isUserAuthenticated", C85666f.this.userState.isUserAuthenticated());
            RemoteLogger remoteLogger = C85666f.this.remoteLogger;
            Log.Level level = this.f353409g;
            String simpleName = this.f353408f.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("event", jSONObject);
            Unit unit = Unit.f159932a;
            remoteLogger.log(level, simpleName, jSONObject2);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C85666f(@NotNull RemoteLogger remoteLogger, @NotNull BuildConfigProvider buildConfig, @NotNull UserState userState) {
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(buildConfig, "buildConfig");
        Intrinsics.checkNotNullParameter(userState, "userState");
        this.remoteLogger = remoteLogger;
        this.buildConfig = buildConfig;
        this.userState = userState;
    }

    /* renamed from: d */
    public final void m269094d(@NotNull Log.Level level, @NotNull CheckoutLoggingEvent event) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.buildConfig.getIsDebug()) {
            C78546a.INSTANCE.mo246636a("CheckoutLogger : " + event, new Object[0]);
        }
        try {
            jSONObject = new JSONObject(new C19427e().m53917x(event));
        } catch (Exception unused) {
            jSONObject = new JSONObject("{\"checkoutSessionId\":\"" + event.getCheckoutSessionId() + "\"}");
        }
        jSONObject.put("isUserAuthenticated", this.userState.isUserAuthenticated());
        RemoteLogger remoteLogger = this.remoteLogger;
        String simpleName = event.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("event", jSONObject);
        Unit unit = Unit.f159932a;
        remoteLogger.log(level, simpleName, jSONObject2);
    }

    /* renamed from: e */
    public final Object m269095e(@NotNull Log.Level level, @NotNull CheckoutLoggingEvent checkoutLoggingEvent, @NotNull Continuation<? super Unit> continuation) {
        Object objM264606g = C84078i.m264606g(C84060e1.m264494a(), new a(checkoutLoggingEvent, level, null), continuation);
        return objM264606g == C23268a.m68194g() ? objM264606g : Unit.f159932a;
    }

    @Override // tz2.InterfaceC74589u
    public void log(@NotNull SystemEvent event, Object data, @NotNull String message, Throwable throwable) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.buildConfig.getIsDebug()) {
            C78546a.INSTANCE.mo246636a("CheckoutLogger : " + data, new Object[0]);
        }
        try {
            jSONObject = new JSONObject(new C19427e().m53917x(data));
        } catch (Exception unused) {
            jSONObject = new JSONObject("{\"data\":\"" + data + "\"}");
        }
        jSONObject.put("isUserAuthenticated", this.userState.isUserAuthenticated());
        RemoteLogger remoteLogger = this.remoteLogger;
        Log.Level levelM269102g = C85668h.m269102g(event.getLevel());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("event", jSONObject);
        Unit unit = Unit.f159932a;
        remoteLogger.log(levelM269102g, message, jSONObject2);
    }

    @Override // tz2.InterfaceC74589u
    public void log(@NotNull SystemEvent event, @NotNull Map<String, String> data, @NotNull String message, Throwable throwable) throws JSONException {
        Object objM122974b;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(message, "message");
        Map mapM269100e = C85668h.m269100e(data, event, this.userState.isUserAuthenticated());
        try {
            Result.Companion companion = Result.INSTANCE;
            objM122974b = Result.m122974b(new JSONObject(new C19427e().m53917x(mapM269100e)));
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        if (Result.m122977e(objM122974b) != null) {
            objM122974b = new JSONObject(data);
        }
        RemoteLogger remoteLogger = this.remoteLogger;
        Log.Level levelM269102g = C85668h.m269102g(event.getLevel());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", (JSONObject) objM122974b);
        Unit unit = Unit.f159932a;
        remoteLogger.log(levelM269102g, message, throwable, jSONObject);
    }
}
