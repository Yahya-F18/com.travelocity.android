package com.expedia.bookings.dagger;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.notification.FirebaseTokenKeeper;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CrashlyticsUtils.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/dagger/CrashlyticsUtils;", "", "duaidProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "firebaseTokenKeeper", "Lcom/expedia/bookings/notification/FirebaseTokenKeeper;", "crashlyticsLogger", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "<init>", "(Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/notification/FirebaseTokenKeeper;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;)V", "setCrashlyticsMetadata", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CrashlyticsUtils {
    public static final int $stable = 8;

    @NotNull
    private final FirebaseCrashlyticsLogger crashlyticsLogger;

    @NotNull
    private final DeviceUserAgentIdProvider duaidProvider;

    @NotNull
    private final FirebaseTokenKeeper firebaseTokenKeeper;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    public CrashlyticsUtils(@NotNull DeviceUserAgentIdProvider duaidProvider, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull FirebaseTokenKeeper firebaseTokenKeeper, @NotNull FirebaseCrashlyticsLogger crashlyticsLogger) {
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(firebaseTokenKeeper, "firebaseTokenKeeper");
        Intrinsics.checkNotNullParameter(crashlyticsLogger, "crashlyticsLogger");
        this.duaidProvider = duaidProvider;
        this.pointOfSaleSource = pointOfSaleSource;
        this.firebaseTokenKeeper = firebaseTokenKeeper;
        this.crashlyticsLogger = crashlyticsLogger;
    }

    public final void setCrashlyticsMetadata() {
        String localeIdentifier = this.pointOfSaleSource.getPointOfSale().getLocaleIdentifier();
        String strName = this.pointOfSaleSource.getPointOfSale().getPointOfSaleId().name();
        String guid = this.duaidProvider.getGuid();
        String duaid = this.duaidProvider.getDuaid();
        String tokenValue = this.firebaseTokenKeeper.getTokenValue();
        this.crashlyticsLogger.setCustomKey("pos id", strName);
        FirebaseCrashlyticsLogger firebaseCrashlyticsLogger = this.crashlyticsLogger;
        Intrinsics.m123812g(localeIdentifier);
        firebaseCrashlyticsLogger.setCustomKey("locale id", localeIdentifier);
        this.crashlyticsLogger.setCustomKey("abacus guid", guid);
        this.crashlyticsLogger.setCustomKey(CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, duaid);
        if (tokenValue != null && tokenValue.length() != 0) {
            this.crashlyticsLogger.setCustomKey("firebase token", tokenValue);
        }
        this.crashlyticsLogger.setUserId(duaid);
    }
}
