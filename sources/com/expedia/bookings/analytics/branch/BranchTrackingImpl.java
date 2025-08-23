package com.expedia.bookings.analytics.branch;

import android.content.Context;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.branch.BranchTracking;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.flights.shared.FlightsConstants;
import ds3.C23110c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

/* compiled from: BranchTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/analytics/branch/BranchTrackingImpl;", "Lcom/expedia/analytics/legacy/branch/BranchTracking;", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "posSource", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "flavorFeatureConfiguration", "Landroid/content/Context;", "context", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;Landroid/content/Context;)V", "", "getSiteId", "()Ljava/lang/String;", "getUserLoggedInString", "Lds3/c;", "event", "", "measureEvent", "(Lds3/c;)V", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class BranchTrackingImpl implements BranchTracking {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final BaseFeatureConfiguration flavorFeatureConfiguration;

    @NotNull
    private final PointOfSaleSource posSource;

    @NotNull
    private final IUserStateManager userStateManager;

    public BranchTrackingImpl(@NotNull IUserStateManager userStateManager, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull PointOfSaleSource posSource, @NotNull BaseFeatureConfiguration flavorFeatureConfiguration, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(posSource, "posSource");
        Intrinsics.checkNotNullParameter(flavorFeatureConfiguration, "flavorFeatureConfiguration");
        Intrinsics.checkNotNullParameter(context, "context");
        this.userStateManager = userStateManager;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.posSource = posSource;
        this.flavorFeatureConfiguration = flavorFeatureConfiguration;
        this.context = context;
    }

    private final String getSiteId() {
        IPointOfSale pointOfSale = this.posSource.getPointOfSale();
        String strValueOf = String.valueOf(pointOfSale.getTpid());
        String strValueOf2 = String.valueOf(pointOfSale.getEAPID());
        if (!this.flavorFeatureConfiguration.sendEapidToBranchTracking() || !pointOfSale.shouldLogEAPId(pointOfSale.getEAPID())) {
            return strValueOf;
        }
        return strValueOf + FlightsConstants.MINUS_OPERATOR + strValueOf2;
    }

    private final String getUserLoggedInString() {
        return this.userStateManager.isUserAuthenticated() ? "1" : "0";
    }

    @Override // com.expedia.analytics.legacy.branch.BranchTracking
    public void measureEvent(@NotNull C23110c event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        event.m67657b("sub1", this.userStateManager.getTuidString()).m67657b("sub2", getUserLoggedInString()).m67657b("sub3", this.userStateManager.getLoyaltyTierApiValue()).m67657b("sub4", getSiteId()).m67657b(BranchConstants.BRANCH_EVENT_ATTRIBUTE5, this.deviceUserAgentIdProvider.getGuid());
        event.m67660e(this.context);
    }
}
