package com.expedia.search.utils;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.KeyValue;
import com.expedia.android.foundation.remotelogger.model.KeyValueProperties;
import com.expedia.android.foundation.remotelogger.model.KeyValuePropertiesKt;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.utils.HotelDetailConstants;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: SearchToolsLogger.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ=\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/search/utils/SearchToolsLogger;", "Ltz2/u;", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "logger", "<init>", "(Lcom/expedia/android/foundation/remotelogger/RemoteLogger;)V", "Lyz2/b;", "Lcom/expedia/android/foundation/remotelogger/model/Log$Level;", "toRemoteLoggerLogLevel", "(Lyz2/b;)Lcom/expedia/android/foundation/remotelogger/model/Log$Level;", "Lyz2/a;", "event", "", "", "data", GrowthMobileProviderImpl.MESSAGE, "", "throwable", "", "log", "(Lyz2/a;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Throwable;)V", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SearchToolsLogger implements InterfaceC74589u {
    public static final int $stable = 8;

    @NotNull
    private final RemoteLogger logger;

    /* compiled from: SearchToolsLogger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC86408b.values().length];
            try {
                iArr[EnumC86408b.f356599d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC86408b.f356600e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC86408b.f356601f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC86408b.f356602g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SearchToolsLogger(@NotNull RemoteLogger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.logger = logger;
    }

    private final Log.Level toRemoteLoggerLogLevel(EnumC86408b enumC86408b) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[enumC86408b.ordinal()];
        if (i14 == 1) {
            return Log.Level.DEBUG;
        }
        if (i14 == 2) {
            return Log.Level.INFO;
        }
        if (i14 == 3) {
            return Log.Level.WARN;
        }
        if (i14 == 4) {
            return Log.Level.ERROR;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // tz2.InterfaceC74589u
    public void log(@NotNull SystemEvent systemEvent, Object obj, @NotNull String str, Throwable th4) {
        InterfaceC74589u.a.m234664a(this, systemEvent, obj, str, th4);
    }

    @Override // tz2.InterfaceC74589u
    public void log(@NotNull SystemEvent event, @NotNull Map<String, String> data, @NotNull String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            RemoteLogger remoteLogger = this.logger;
            Log.Level remoteLoggerLogLevel = toRemoteLoggerLogLevel(event.getLevel());
            Map mapM123598r = C41077t.m123598r(data, TuplesKt.m122991a(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_TIME_EVENT_KEY, event.getName()));
            ArrayList arrayList = new ArrayList(mapM123598r.size());
            for (Map.Entry entry : mapM123598r.entrySet()) {
                arrayList.add(new KeyValue((String) entry.getKey(), entry.getValue()));
            }
            remoteLogger.log(remoteLoggerLogLevel, message, throwable, new KeyValueProperties(arrayList));
        } catch (Exception e14) {
            this.logger.log(Log.Level.ERROR, message, e14, new KeyValueProperties(C41063f.m123530q(KeyValuePropertiesKt.m37429kv("error", "RemoteLoggerTelemetryProvider failed to log event"), KeyValuePropertiesKt.m37429kv(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_TIME_EVENT_KEY, event.getName()))));
        }
    }
}
