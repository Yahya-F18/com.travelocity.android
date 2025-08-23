package com.expedia.bookings.itin.flight.pricingRewards.additionalInfo;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: ItinPricingRewardsAdditionalInfoDialogFragmentViewModel.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR&\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\f0\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\bR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\bR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoDialogFragmentViewModel;", "", "", "setSubscriptions", "()V", "Lvt3/b;", "", "getBodyTextSubject", "()Lvt3/b;", "bodyTextSubject", "getDismissDialogSubject", "dismissDialogSubject", "Lkotlin/Pair;", "getCreateAdditionalFeesLinkSubject", "createAdditionalFeesLinkSubject", "getOpenAdditionalFeesLinkInBrowserSubject", "openAdditionalFeesLinkInBrowserSubject", "getClearAdditionalFeesLinksSubject", "clearAdditionalFeesLinksSubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinPricingRewardsAdditionalInfoDialogFragmentViewModel {
    @NotNull
    C78332b<String> getBodyTextSubject();

    @NotNull
    C78332b<Unit> getClearAdditionalFeesLinksSubject();

    @NotNull
    C78332b<Pair<String, String>> getCreateAdditionalFeesLinkSubject();

    @NotNull
    C78332b<Unit> getDismissDialogSubject();

    @NotNull
    C78332b<String> getOpenAdditionalFeesLinkInBrowserSubject();

    void setSubscriptions();
}
