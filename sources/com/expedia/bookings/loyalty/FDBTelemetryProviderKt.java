package com.expedia.bookings.loyalty;

import com.expedia.android.foundation.remotelogger.model.Log;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yz2.EnumC86408b;

/* compiled from: FDBTelemetryProvider.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lyz2/b;", "Lcom/expedia/android/foundation/remotelogger/model/Log$Level;", "toRemoteLoggerLogLevel", "(Lyz2/b;)Lcom/expedia/android/foundation/remotelogger/model/Log$Level;", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FDBTelemetryProviderKt {

    /* compiled from: FDBTelemetryProvider.kt */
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

    @NotNull
    public static final Log.Level toRemoteLoggerLogLevel(@NotNull EnumC86408b enumC86408b) {
        Intrinsics.checkNotNullParameter(enumC86408b, "<this>");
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
}
