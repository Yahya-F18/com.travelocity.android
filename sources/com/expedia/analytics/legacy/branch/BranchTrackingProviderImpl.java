package com.expedia.analytics.legacy.branch;

import android.content.Context;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.utils.BranchConstants;
import ds3.C23110c;
import io.branch.referral.C35122c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

/* compiled from: BranchTrackingProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001eR\u0016\u0010$\u001a\u0004\u0018\u00010\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001eR\u0014\u0010%\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u001e¨\u0006&"}, m122960d2 = {"Lcom/expedia/analytics/legacy/branch/BranchTrackingProviderImpl;", "Lcom/expedia/analytics/legacy/branch/BranchTrackingProvider;", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userStateManager", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "Lio/branch/referral/c;", "branch", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lio/branch/referral/c;)V", "Lds3/c;", "event", "", "trackEvent", "(Lds3/c;)V", "", "enabled", "setAdTrackingEnabled", "(Z)V", "setAdNetworkCallouts", "Landroid/content/Context;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lio/branch/referral/c;", "", "siteId", "Ljava/lang/String;", "getSiteId", "()Ljava/lang/String;", "setSiteId", "(Ljava/lang/String;)V", "getTuid", "tuid", "getMembershipTier", "membershipTier", "isUserLoggedInValue", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class BranchTrackingProviderImpl implements BranchTrackingProvider {

    @NotNull
    private final C35122c branch;

    @NotNull
    private final Context context;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private String siteId;

    @NotNull
    private final UserState userStateManager;

    public BranchTrackingProviderImpl(@NotNull Context context, @NotNull UserState userStateManager, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull C35122c branch) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(branch, "branch");
        this.context = context;
        this.userStateManager = userStateManager;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.branch = branch;
        this.siteId = "";
    }

    @Override // com.expedia.analytics.legacy.branch.BranchTrackingProvider
    public String getMembershipTier() {
        return this.userStateManager.getLoyaltyTierApiValue();
    }

    @Override // com.expedia.analytics.legacy.branch.BranchTrackingProvider
    @NotNull
    public String getSiteId() {
        return this.siteId;
    }

    @Override // com.expedia.analytics.legacy.branch.BranchTrackingProvider
    @NotNull
    public String getTuid() {
        String tuidString = this.userStateManager.getTuidString();
        return tuidString == null ? "" : tuidString;
    }

    @Override // com.expedia.analytics.legacy.branch.BranchTrackingProvider
    @NotNull
    public String isUserLoggedInValue() {
        return this.userStateManager.isUserAuthenticated() ? "1" : "0";
    }

    @Override // com.expedia.analytics.legacy.branch.BranchTrackingProvider
    public void setAdNetworkCallouts(boolean enabled) {
        this.branch.m104950v(!enabled);
    }

    @Override // com.expedia.analytics.legacy.branch.BranchTrackingProvider
    public void setAdTrackingEnabled(boolean enabled) {
        this.branch.m104952w(!enabled);
    }

    @Override // com.expedia.analytics.legacy.branch.BranchTrackingProvider
    public void setSiteId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.siteId = str;
    }

    @Override // com.expedia.analytics.legacy.branch.BranchTrackingProvider
    public void trackEvent(@NotNull C23110c event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        event.m67657b("sub4", getSiteId());
        event.m67657b(BranchConstants.BRANCH_EVENT_ATTRIBUTE5, this.deviceUserAgentIdProvider.getGuid());
        event.m67660e(this.context);
    }
}
