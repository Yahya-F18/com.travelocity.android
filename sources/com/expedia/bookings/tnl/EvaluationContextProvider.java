package com.expedia.bookings.tnl;

import android.os.Build;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.utils.Constants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EvaluationContextProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/tnl/EvaluationContextProvider;", "", "posSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", Constants.APP_VERSION_COOKIE, "", "deviceTypeProvider", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;)V", "build", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class EvaluationContextProvider {
    public static final int $stable = 8;

    @NotNull
    private final String appVersion;

    @NotNull
    private final DeviceTypeProvider deviceTypeProvider;

    @NotNull
    private final PointOfSaleSource posSource;

    public EvaluationContextProvider(@NotNull PointOfSaleSource posSource, @NotNull String appVersion, @NotNull DeviceTypeProvider deviceTypeProvider) {
        Intrinsics.checkNotNullParameter(posSource, "posSource");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(deviceTypeProvider, "deviceTypeProvider");
        this.posSource = posSource;
        this.appVersion = appVersion;
        this.deviceTypeProvider = deviceTypeProvider;
    }

    @NotNull
    public final Map<String, String> build() {
        IPointOfSale pointOfSale = this.posSource.getPointOfSale();
        Pair pairM122991a = TuplesKt.m122991a("partnerAccountId", pointOfSale.getPartnerAccountId());
        Pair pairM122991a2 = TuplesKt.m122991a("pos", pointOfSale.getTpid() + AgentHeaderCreator.AGENT_DIVIDER + pointOfSale.getEAPID());
        Pair pairM122991a3 = TuplesKt.m122991a(C20314k.a.f69545q, this.appVersion);
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String upperCase = "Android".toUpperCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, TuplesKt.m122991a("DEVICE_OS", upperCase), TuplesKt.m122991a("DEVICE_OS_VERSION", Build.VERSION.RELEASE), TuplesKt.m122991a("DEVICE_TYPE", this.deviceTypeProvider.getBexApiDeviceType().getRawValue()), TuplesKt.m122991a("LOCALE", pointOfSale.getLocaleIdentifier()));
    }
}
