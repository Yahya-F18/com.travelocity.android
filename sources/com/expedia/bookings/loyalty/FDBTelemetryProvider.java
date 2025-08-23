package com.expedia.bookings.loyalty;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.google.gson.C19427e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import tz2.InterfaceC74589u;
import yz2.SystemEvent;

/* compiled from: FDBTelemetryProvider.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J=\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/FDBTelemetryProvider;", "Ltz2/u;", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "<init>", "(Lcom/expedia/android/foundation/remotelogger/RemoteLogger;)V", "Lyz2/a;", "event", "", "", "data", GrowthMobileProviderImpl.MESSAGE, "", "throwable", "", "log", "(Lyz2/a;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Throwable;)V", "", "(Lyz2/a;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Throwable;)V", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FDBTelemetryProvider implements InterfaceC74589u {
    public static final int $stable = 8;

    @NotNull
    private final RemoteLogger remoteLogger;

    public FDBTelemetryProvider(@NotNull RemoteLogger remoteLogger) {
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        this.remoteLogger = remoteLogger;
    }

    @Override // tz2.InterfaceC74589u
    public void log(@NotNull SystemEvent event, @NotNull Map<String, String> data, @NotNull String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC74589u.a.m234664a(this, event, data, message, throwable);
    }

    @Override // tz2.InterfaceC74589u
    public void log(@NotNull SystemEvent event, Object data, @NotNull String message, Throwable throwable) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            jSONObject = new JSONObject(new C19427e().m53917x(data));
        } catch (Exception unused) {
            jSONObject = new JSONObject("{\"data\":\"" + data + "\"}");
        }
        RemoteLogger remoteLogger = this.remoteLogger;
        Log.Level remoteLoggerLogLevel = FDBTelemetryProviderKt.toRemoteLoggerLogLevel(event.getLevel());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("event", jSONObject);
        Unit unit = Unit.f159932a;
        remoteLogger.log(remoteLoggerLogLevel, message, jSONObject2);
    }
}
