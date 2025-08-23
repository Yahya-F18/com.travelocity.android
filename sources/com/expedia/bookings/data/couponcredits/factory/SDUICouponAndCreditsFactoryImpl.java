package com.expedia.bookings.data.couponcredits.factory;

import com.expedia.bookings.data.couponcredits.SDUICouponAndCredits;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import com.expedia.cars.utils.ReqResponseLog;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import md0.EnumC50802u;
import mm.CouponsAndCreditsQuery;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUICouponAndCreditsFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/couponcredits/factory/SDUICouponAndCreditsFactoryImpl;", "Lcom/expedia/bookings/data/couponcredits/factory/SDUICouponAndCreditsFactory;", "<init>", "()V", "Lmm/a$d;", ReqResponseLog.KEY_RESPONSE, "Lcom/expedia/bookings/data/couponcredits/SDUICouponAndCredits;", "createCouponAndCredits", "(Lmm/a$d;)Lcom/expedia/bookings/data/couponcredits/SDUICouponAndCredits;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUICouponAndCreditsFactoryImpl implements SDUICouponAndCreditsFactory {

    @NotNull
    public static final SDUICouponAndCreditsFactoryImpl INSTANCE = new SDUICouponAndCreditsFactoryImpl();

    private SDUICouponAndCreditsFactoryImpl() {
    }

    @Override // com.expedia.bookings.data.couponcredits.factory.SDUICouponAndCreditsFactory
    @NotNull
    public SDUICouponAndCredits createCouponAndCredits(CouponsAndCreditsQuery.Data response) {
        CouponsAndCreditsQuery.NavLink navLink;
        CouponsAndCreditsQuery.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        SDUIAnalytics sDUIAnalytics = null;
        CouponsAndCreditsQuery.CouponsAndCredits couponsAndCredits = response != null ? response.getCouponsAndCredits() : null;
        boolean z14 = (couponsAndCredits != null ? couponsAndCredits.getActiveStatus() : null) == EnumC50802u.f201873g;
        if (couponsAndCredits != null && (navLink = couponsAndCredits.getNavLink()) != null && (analytics = navLink.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            sDUIAnalytics = SDUIAnalyticsExtensionsKt.toSDUIAnalytics(clientSideAnalytics);
        }
        return new SDUICouponAndCredits(z14, sDUIAnalytics);
    }
}
