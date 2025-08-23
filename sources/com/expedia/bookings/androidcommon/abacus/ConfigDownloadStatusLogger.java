package com.expedia.bookings.androidcommon.abacus;

import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.androidcommon.data.C10185Db;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.tracking.AbacusEvent;
import com.expedia.bookings.androidcommon.tracking.SatelliteEvent;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.data.abacus.AbacusResponse;
import com.expedia.bookings.platformfeatures.pos.PointOfSaleId;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.NonFatalLogger;
import java.util.List;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConfigDownloadStatusLogger.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bJ\u0014\u0010\u001c\u001a\u00020\u00162\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\u000e\u0010 \u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/abacus/ConfigDownloadStatusLogger;", "", "configLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "exceptionLoggingProvider", "Lcom/expedia/bookings/services/NonFatalLogger;", "networkConnectivity", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;", "nonFatalLogger", "db", "Lcom/expedia/bookings/androidcommon/data/Db;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/services/NonFatalLogger;Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;Lcom/expedia/bookings/services/NonFatalLogger;Lcom/expedia/bookings/androidcommon/data/Db;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "pointOfSaleId", "Lcom/expedia/bookings/platformfeatures/pos/PointOfSaleId;", "kotlin.jvm.PlatformType", "getPointOfSaleId", "()Lcom/expedia/bookings/platformfeatures/pos/PointOfSaleId;", "Lcom/expedia/bookings/platformfeatures/pos/PointOfSaleId;", "logAbacusResult", "", "abacusResponse", "Lcom/expedia/bookings/data/abacus/AbacusResponse;", "logAbacusError", "e", "", "logSatelliteResult", "featureConfigResponse", "", "", "logSatelliteError", "logCacheHitAndMissForAbacus", "cacheHit", "", "logAbacusToCrashlytics", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ConfigDownloadStatusLogger {
    public static final int $stable = 8;

    @NotNull
    private final SystemEventLogger configLogger;

    @NotNull
    private final C10185Db db;

    @NotNull
    private final NonFatalLogger exceptionLoggingProvider;

    @NotNull
    private final NetworkConnectivity networkConnectivity;

    @NotNull
    private final NonFatalLogger nonFatalLogger;
    private final PointOfSaleId pointOfSaleId;

    public ConfigDownloadStatusLogger(@NotNull SystemEventLogger configLogger, @NotNull NonFatalLogger exceptionLoggingProvider, @NotNull NetworkConnectivity networkConnectivity, @NotNull NonFatalLogger nonFatalLogger, @NotNull C10185Db db4, @NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(configLogger, "configLogger");
        Intrinsics.checkNotNullParameter(exceptionLoggingProvider, "exceptionLoggingProvider");
        Intrinsics.checkNotNullParameter(networkConnectivity, "networkConnectivity");
        Intrinsics.checkNotNullParameter(nonFatalLogger, "nonFatalLogger");
        Intrinsics.checkNotNullParameter(db4, "db");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        this.configLogger = configLogger;
        this.exceptionLoggingProvider = exceptionLoggingProvider;
        this.networkConnectivity = networkConnectivity;
        this.nonFatalLogger = nonFatalLogger;
        this.db = db4;
        this.pointOfSaleId = pointOfSaleSource.getPointOfSale().getPointOfSaleId();
    }

    public final PointOfSaleId getPointOfSaleId() {
        return this.pointOfSaleId;
    }

    public final void logAbacusError(@NotNull Throwable e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
        if (!this.networkConnectivity.hasInternetCapability()) {
            this.exceptionLoggingProvider.logException(new Throwable("Abacus error because device offline"));
        } else if (Intrinsics.m123810e(e14.getClass(), TimeoutException.class)) {
            SystemEventLogger.DefaultImpls.log$default(this.configLogger, new AbacusEvent(), C41077t.m123594n(TuplesKt.m122991a("status", "TimeOut"), TuplesKt.m122991a("device", "android"), TuplesKt.m122991a("siteId", this.pointOfSaleId.toString())), null, 4, null);
        } else {
            SystemEventLogger.DefaultImpls.log$default(this.configLogger, new AbacusEvent(), C41077t.m123594n(TuplesKt.m122991a("status", e14.toString()), TuplesKt.m122991a("device", "android"), TuplesKt.m122991a("siteId", this.pointOfSaleId.toString())), null, 4, null);
        }
    }

    public final void logAbacusResult(@NotNull AbacusResponse abacusResponse) {
        Intrinsics.checkNotNullParameter(abacusResponse, "abacusResponse");
        if (abacusResponse.getIsError().booleanValue()) {
            SystemEventLogger.DefaultImpls.log$default(this.configLogger, new AbacusEvent(), C41077t.m123594n(TuplesKt.m122991a("status", "error"), TuplesKt.m122991a("device", "android"), TuplesKt.m122991a("siteId", this.pointOfSaleId.toString())), null, 4, null);
        } else if (abacusResponse.numberOfTests() == 0) {
            SystemEventLogger.DefaultImpls.log$default(this.configLogger, new AbacusEvent(), C41077t.m123594n(TuplesKt.m122991a("status", "no_test"), TuplesKt.m122991a("device", "android"), TuplesKt.m122991a("siteId", this.pointOfSaleId.toString())), null, 4, null);
        }
    }

    public final void logAbacusToCrashlytics() {
        Log.m40565v("AbacusData", this.db.getAbacusResponse().toString());
        NonFatalLogger nonFatalLogger = this.nonFatalLogger;
        String string = this.db.getAbacusResponse().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        nonFatalLogger.log(string);
    }

    public final void logCacheHitAndMissForAbacus(boolean cacheHit) {
        SystemEventLogger.DefaultImpls.log$default(this.configLogger, new AbacusEvent(), C41077t.m123594n(TuplesKt.m122991a("cache", String.valueOf(cacheHit)), TuplesKt.m122991a("device", "android"), TuplesKt.m122991a("siteId", this.pointOfSaleId.toString())), null, 4, null);
    }

    public final void logSatelliteError(@NotNull Throwable e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
        if (this.networkConnectivity.hasInternetCapability()) {
            SystemEventLogger.DefaultImpls.log$default(this.configLogger, new SatelliteEvent(), C41077t.m123594n(TuplesKt.m122991a("status", e14.toString()), TuplesKt.m122991a("device", "android"), TuplesKt.m122991a("siteId", this.pointOfSaleId.toString())), null, 4, null);
        } else {
            this.exceptionLoggingProvider.logException(new Throwable("Satellite error because device offline"));
        }
    }

    public final void logSatelliteResult(@NotNull List<String> featureConfigResponse) {
        Intrinsics.checkNotNullParameter(featureConfigResponse, "featureConfigResponse");
        if (featureConfigResponse.isEmpty()) {
            SystemEventLogger.DefaultImpls.log$default(this.configLogger, new SatelliteEvent(), C41077t.m123594n(TuplesKt.m122991a("status", "no_feature"), TuplesKt.m122991a("device", "android"), TuplesKt.m122991a("siteId", this.pointOfSaleId.toString())), null, 4, null);
        }
    }
}
