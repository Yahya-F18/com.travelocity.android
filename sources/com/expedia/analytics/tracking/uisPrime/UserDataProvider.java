package com.expedia.analytics.tracking.uisPrime;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingAllowedProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.tnl.TnLEvaluator;
import defpackage.C86409z;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserDataProvider.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/analytics/tracking/uisPrime/UserDataProvider;", "", "userStateManager", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "privacyTrackingAllowedProvider", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "getUserData", "Lcom/expedia/analytics/tracking/data/UISPrimeData$User;", "getUserType", "", "privacyTrackingAllowed", "", "isAuthenticated", "shouldPopulateAuthenticatedState", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UserDataProvider {

    @NotNull
    private final PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final UserState userStateManager;

    public UserDataProvider(@NotNull UserState userStateManager, @NotNull PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(privacyTrackingAllowedProvider, "privacyTrackingAllowedProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.userStateManager = userStateManager;
        this.privacyTrackingAllowedProvider = privacyTrackingAllowedProvider;
        this.tnLEvaluator = tnLEvaluator;
    }

    private final String getUserType(boolean privacyTrackingAllowed, boolean isAuthenticated) {
        return !isAuthenticated ? "ANONYMOUS" : shouldPopulateAuthenticatedState() ? "AUTHENTICATED" : privacyTrackingAllowed ? "IDENTIFIED" : "ANONYMOUS";
    }

    private final boolean shouldPopulateAuthenticatedState() {
        return TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.UISPRIME_POPULATE_AUTHENTICATED_USERTYPE, false, 2, null);
    }

    @NotNull
    public final UISPrimeData.User getUserData() {
        boolean z14;
        String tuidString = this.userStateManager.getTuidString();
        Long lQ = tuidString != null ? StringsKt.m130275q(tuidString) : null;
        String expediaUserId = this.userStateManager.getExpediaUserId();
        Long lQ2 = expediaUserId != null ? StringsKt.m130275q(expediaUserId) : null;
        String userEmail = this.userStateManager.getUserEmail();
        String strM271147c = userEmail != null ? C86409z.m271147c(userEmail) : null;
        boolean isAllowed = this.privacyTrackingAllowedProvider.getIsAllowed();
        boolean z15 = false;
        if (lQ == null || lQ2 == null || strM271147c == null) {
            z14 = false;
        } else {
            z14 = false;
            z15 = true;
        }
        long jLongValue = -1;
        long jLongValue2 = (!isAllowed || lQ == null) ? -1L : lQ.longValue();
        String userType = getUserType(isAllowed, strM271147c == null ? z14 : true);
        if (isAllowed && lQ2 != null) {
            jLongValue = lQ2.longValue();
        }
        if (!isAllowed || strM271147c == null) {
            strM271147c = "";
        }
        return new UISPrimeData.User(z15, jLongValue2, userType, jLongValue, false, strM271147c);
    }
}
