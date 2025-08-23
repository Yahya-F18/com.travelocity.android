package com.expedia.bookings.notification;

import com.expedia.bookings.BuildConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.Courier;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TnsCourierProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/notification/TnsCourierProvider;", "", "firebaseTokenKeeper", "Lcom/expedia/bookings/notification/FirebaseTokenKeeper;", "pointOfSale", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "duaidProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "<init>", "(Lcom/expedia/bookings/notification/FirebaseTokenKeeper;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;)V", "getCourier", "Lcom/expedia/bookings/data/Courier;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TnsCourierProvider {
    public static final int $stable = 8;

    @NotNull
    private final DeviceUserAgentIdProvider duaidProvider;

    @NotNull
    private final FirebaseTokenKeeper firebaseTokenKeeper;

    @NotNull
    private final PointOfSaleSource pointOfSale;

    public TnsCourierProvider(@NotNull FirebaseTokenKeeper firebaseTokenKeeper, @NotNull PointOfSaleSource pointOfSale, @NotNull DeviceUserAgentIdProvider duaidProvider) {
        Intrinsics.checkNotNullParameter(firebaseTokenKeeper, "firebaseTokenKeeper");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        this.firebaseTokenKeeper = firebaseTokenKeeper;
        this.pointOfSale = pointOfSale;
        this.duaidProvider = duaidProvider;
    }

    public final Courier getCourier() {
        String tokenValue = this.firebaseTokenKeeper.getTokenValue();
        int dualLanguageId = this.pointOfSale.getPointOfSale().getDualLanguageId();
        if (tokenValue == null || tokenValue.length() == 0) {
            return null;
        }
        return new Courier("gcm", String.valueOf(dualLanguageId), BuildConfig.APPLICATION_ID, tokenValue, this.duaidProvider.getDuaid());
    }
}
