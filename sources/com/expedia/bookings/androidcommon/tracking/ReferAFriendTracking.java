package com.expedia.bookings.androidcommon.tracking;

import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReferAFriendTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/tracking/ReferAFriendTracking;", "", "onRafBannerLoadedTripList", "", "onClickRafBannerTripList", "onViewRafBannerTripList", "onRafBannerLoadedLaunchScreen", "onClickRafBannerLaunchScreen", "onViewRafBannerLaunchScreen", "onRafPageLoad", "onReferAFriendButtonClicked", "onClickAnyShareOption", Constants.RAF_INVITE_OPTION, "", "onInviteSuccess", "onFriendLandingGetStarted", "onFriendLandingClose", "onFriendLandingConfirmationGetStarted", "onFriendLandingAlreadyMemberErrorClose", "onFriendLandingTechnicalErrorClose", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ReferAFriendTracking {
    void onClickAnyShareOption(@NotNull String inviteOption);

    void onClickRafBannerLaunchScreen();

    void onClickRafBannerTripList();

    void onFriendLandingAlreadyMemberErrorClose();

    void onFriendLandingClose();

    void onFriendLandingConfirmationGetStarted();

    void onFriendLandingGetStarted();

    void onFriendLandingTechnicalErrorClose();

    void onInviteSuccess(@NotNull String inviteOption);

    void onRafBannerLoadedLaunchScreen();

    void onRafBannerLoadedTripList();

    void onRafPageLoad();

    void onReferAFriendButtonClicked();

    void onViewRafBannerLaunchScreen();

    void onViewRafBannerTripList();
}
