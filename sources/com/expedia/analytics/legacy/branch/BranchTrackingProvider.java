package com.expedia.analytics.legacy.branch;

import ds3.C23110c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BranchTrackingProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u001c\u0010\u0016\u001a\u00020\f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/analytics/legacy/branch/BranchTrackingProvider;", "", "Lds3/c;", "event", "", "trackEvent", "(Lds3/c;)V", "", "enabled", "setAdTrackingEnabled", "(Z)V", "setAdNetworkCallouts", "", "getTuid", "()Ljava/lang/String;", "tuid", "getMembershipTier", "membershipTier", "isUserLoggedInValue", "getSiteId", "setSiteId", "(Ljava/lang/String;)V", "siteId", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface BranchTrackingProvider {
    String getMembershipTier();

    @NotNull
    String getSiteId();

    @NotNull
    String getTuid();

    @NotNull
    String isUserLoggedInValue();

    void setAdNetworkCallouts(boolean enabled);

    void setAdTrackingEnabled(boolean enabled);

    void setSiteId(@NotNull String str);

    void trackEvent(@NotNull C23110c event);
}
