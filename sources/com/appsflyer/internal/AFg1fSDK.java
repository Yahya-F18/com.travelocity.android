package com.appsflyer.internal;

import android.util.Log;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJG\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\fJ1\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\fJ'\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\fR\u0014\u0010 \u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f"}, m122960d2 = {"Lcom/appsflyer/internal/AFg1fSDK;", "Lcom/appsflyer/internal/AFg1gSDK;", "<init>", "()V", "Lcom/appsflyer/internal/AFg1cSDK;", "p0", "", "p1", "", "p2", "", "d", "(Lcom/appsflyer/internal/AFg1cSDK;Ljava/lang/String;Z)V", "", "p3", "p4", "p5", "p6", "e", "(Lcom/appsflyer/internal/AFg1cSDK;Ljava/lang/String;Ljava/lang/Throwable;ZZZZ)V", "force", "(Lcom/appsflyer/internal/AFg1cSDK;Ljava/lang/String;)V", "i", "Lcom/appsflyer/AFLogger$LogLevel;", "getCurrencyIso4217Code", "(Lcom/appsflyer/AFLogger$LogLevel;Lcom/appsflyer/internal/AFg1cSDK;Ljava/lang/String;Ljava/lang/Throwable;)V", "AFAdRevenueData", "(Lcom/appsflyer/AFLogger$LogLevel;)Z", Defaults.ABLY_VERSION_PARAM, "w", "getShouldExtendMsg", "()Z", "getRevenue", "AFa1zSDK"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class AFg1fSDK extends AFg1gSDK {

    public /* synthetic */ class AFa1tSDK {
        public static final /* synthetic */ int[] getRevenue;

        static {
            int[] iArr = new int[AFLogger.LogLevel.values().length];
            try {
                iArr[AFLogger.LogLevel.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AFLogger.LogLevel.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AFLogger.LogLevel.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AFLogger.LogLevel.VERBOSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AFLogger.LogLevel.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AFLogger.LogLevel.NONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            getRevenue = iArr;
        }
    }

    private static boolean AFAdRevenueData(AFLogger.LogLevel p04) {
        return p04.getLevel() <= AppsFlyerProperties.getInstance().getLogLevel();
    }

    private final void getCurrencyIso4217Code(AFLogger.LogLevel p04, AFg1cSDK p14, String p24, Throwable p34) {
        if (AFAdRevenueData(p04)) {
            String revenue = getRevenue(p24, p14);
            int i14 = AFa1tSDK.getRevenue[p04.ordinal()];
            if (i14 == 1) {
                Log.d("AppsFlyer_6.17.0", revenue);
                return;
            }
            if (i14 == 2) {
                Log.i("AppsFlyer_6.17.0", revenue);
                return;
            }
            if (i14 == 3) {
                Log.w("AppsFlyer_6.17.0", revenue);
            } else if (i14 == 4) {
                Log.v("AppsFlyer_6.17.0", revenue);
            } else {
                if (i14 != 5) {
                    return;
                }
                Log.e("AppsFlyer_6.17.0", revenue, p34);
            }
        }
    }

    @Override // com.appsflyer.internal.AFg1gSDK
    /* renamed from: d */
    public final void mo35006d(@NotNull AFg1cSDK p04, @NotNull String p14, boolean p24) {
        Intrinsics.checkNotNullParameter(p04, "");
        Intrinsics.checkNotNullParameter(p14, "");
        getCurrencyIso4217Code(AFLogger.LogLevel.DEBUG, p04, p14, null);
    }

    @Override // com.appsflyer.internal.AFg1gSDK
    /* renamed from: e */
    public final void mo35007e(@NotNull AFg1cSDK p04, @NotNull String p14, @NotNull Throwable p24, boolean p34, boolean p44, boolean p54, boolean p64) {
        Intrinsics.checkNotNullParameter(p04, "");
        Intrinsics.checkNotNullParameter(p14, "");
        Intrinsics.checkNotNullParameter(p24, "");
        if (p44) {
            getCurrencyIso4217Code(AFLogger.LogLevel.ERROR, p04, p14, p24);
        } else if (p34) {
            getCurrencyIso4217Code(AFLogger.LogLevel.DEBUG, p04, p14, null);
        }
    }

    @Override // com.appsflyer.internal.AFg1gSDK
    public final void force(@NotNull AFg1cSDK p04, @NotNull String p14) {
        Intrinsics.checkNotNullParameter(p04, "");
        Intrinsics.checkNotNullParameter(p14, "");
        if (AppsFlyerProperties.getInstance().isLogsDisabledCompletely()) {
            return;
        }
        Log.d("AppsFlyer_6.17.0", withTag$SDK_prodRelease(p14, p04));
    }

    @Override // com.appsflyer.internal.AFg1gSDK
    @JvmName
    public final boolean getShouldExtendMsg() {
        return AFLogger.LogLevel.VERBOSE.getLevel() <= AppsFlyerProperties.getInstance().getLogLevel();
    }

    @Override // com.appsflyer.internal.AFg1gSDK
    /* renamed from: i */
    public final void mo35008i(@NotNull AFg1cSDK p04, @NotNull String p14, boolean p24) {
        Intrinsics.checkNotNullParameter(p04, "");
        Intrinsics.checkNotNullParameter(p14, "");
        getCurrencyIso4217Code(AFLogger.LogLevel.INFO, p04, p14, null);
    }

    @Override // com.appsflyer.internal.AFg1gSDK
    /* renamed from: v */
    public final void mo35009v(@NotNull AFg1cSDK p04, @NotNull String p14, boolean p24) {
        Intrinsics.checkNotNullParameter(p04, "");
        Intrinsics.checkNotNullParameter(p14, "");
        getCurrencyIso4217Code(AFLogger.LogLevel.VERBOSE, p04, p14, null);
    }

    @Override // com.appsflyer.internal.AFg1gSDK
    /* renamed from: w */
    public final void mo35010w(@NotNull AFg1cSDK p04, @NotNull String p14, boolean p24) {
        Intrinsics.checkNotNullParameter(p04, "");
        Intrinsics.checkNotNullParameter(p14, "");
        getCurrencyIso4217Code(AFLogger.LogLevel.WARNING, p04, p14, null);
    }
}
