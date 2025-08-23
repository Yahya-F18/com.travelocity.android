package com.expedia.bookings.activity;

import android.content.Context;
import android.content.pm.PackageManager;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.initialization.GlobalPropertiesUtil;
import com.expedia.android.foundation.remotelogger.model.Configuration;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.remotelogger.ExpediaGlobalProperties;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.server.EndPoint;
import com.expedia.bookings.server.EndpointProviderInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RemoteLoggerInitializer.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/activity/RemoteLoggerInitializer;", "", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "duaidProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "context", "Landroid/content/Context;", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Landroid/content/Context;)V", "initRemoteLogger", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "getEnvironment", "Lcom/expedia/android/foundation/remotelogger/model/Configuration$Environment;", "endPoint", "Lcom/expedia/bookings/server/EndPoint;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class RemoteLoggerInitializer {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final DeviceUserAgentIdProvider duaidProvider;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    public RemoteLoggerInitializer(@NotNull EndpointProviderInterface endpointProvider, @NotNull DeviceUserAgentIdProvider duaidProvider, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(context, "context");
        this.endpointProvider = endpointProvider;
        this.duaidProvider = duaidProvider;
        this.pointOfSaleSource = pointOfSaleSource;
        this.context = context;
    }

    private final Configuration.Environment getEnvironment(EndPoint endPoint) {
        return EndPoint.PRODUCTION == endPoint ? Configuration.Environment.PRODUCTION : Configuration.Environment.STAGE;
    }

    @NotNull
    public final RemoteLogger initRemoteLogger() throws PackageManager.NameNotFoundException {
        Configuration configuration = new Configuration(null, "EXPEDIA-APP-ANDROID", false, getEnvironment(this.endpointProvider.getEndPoint()), false, 0, ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY, null, null, null, null, 1957, null);
        IPointOfSale pointOfSale = this.pointOfSaleSource.getPointOfSale();
        int tpid = pointOfSale.getTpid();
        int eapid = pointOfSale.getEAPID();
        String threeLetterCountryCode = pointOfSale.getThreeLetterCountryCode();
        Intrinsics.checkNotNullExpressionValue(threeLetterCountryCode, "getThreeLetterCountryCode(...)");
        String url = pointOfSale.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        ExpediaGlobalProperties expediaGlobalProperties = new ExpediaGlobalProperties(this.duaidProvider.getDuaid(), new ExpediaGlobalProperties.Pos(tpid, eapid, threeLetterCountryCode, url), null, null, 12, null);
        GlobalPropertiesUtil.INSTANCE.populateGlobalProperties(this.context, expediaGlobalProperties);
        return RemoteLogger.INSTANCE.initialize(this.context, configuration, expediaGlobalProperties);
    }
}
