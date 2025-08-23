package com.appsflyer.internal;

import com.expedia.flights.shared.FlightsConstants;
import java.security.SecureRandom;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\r"}, m122960d2 = {"Lcom/appsflyer/internal/AFb1iSDK;", "", "<init>", "()V", "Lcom/appsflyer/internal/AFc1qSDK;", "p0", "", "getRevenue", "(Lcom/appsflyer/internal/AFc1qSDK;)Ljava/lang/String;", "p1", "", "getCurrencyIso4217Code", "(Ljava/lang/String;Lcom/appsflyer/internal/AFc1qSDK;)V", "Ljava/lang/String;", "getMediationNetwork"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class AFb1iSDK {

    @NotNull
    public static final AFb1iSDK INSTANCE = new AFb1iSDK();

    /* renamed from: getCurrencyIso4217Code, reason: from kotlin metadata */
    private static String getMediationNetwork;

    private AFb1iSDK() {
    }

    @JvmStatic
    public static final synchronized void getCurrencyIso4217Code(@NotNull String p04, @NotNull AFc1qSDK p14) {
        Intrinsics.checkNotNullParameter(p04, "");
        Intrinsics.checkNotNullParameter(p14, "");
        getMediationNetwork = p04;
        p14.getCurrencyIso4217Code("CUSTOM_INSTALL_ID_APPLIED", true);
        p14.getMediationNetwork("AF_INSTALLATION", p04);
    }

    @JvmStatic
    @NotNull
    public static final synchronized String getRevenue(@NotNull AFc1qSDK p04) {
        String str;
        try {
            Intrinsics.checkNotNullParameter(p04, "");
            if (getMediationNetwork == null) {
                String strAFAdRevenueData = p04.AFAdRevenueData("AF_INSTALLATION", (String) null);
                if (strAFAdRevenueData == null) {
                    strAFAdRevenueData = System.currentTimeMillis() + FlightsConstants.MINUS_OPERATOR + Math.abs(new SecureRandom().nextLong());
                    p04.getMediationNetwork("AF_INSTALLATION", strAFAdRevenueData);
                }
                getMediationNetwork = strAFAdRevenueData;
            }
            str = getMediationNetwork;
            Intrinsics.m123812g(str);
        } catch (Throwable th4) {
            throw th4;
        }
        return str;
    }
}
