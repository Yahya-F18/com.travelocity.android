package com.expedia.bookings.launch.referral.landing;

import android.content.Context;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LandingFriendViewModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0006J%\u0010\f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0006R\u001c\u0010\u0014\u001a\u00020\u000f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0017\u001a\u00020\u000f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001c\u0010\u001a\u001a\u00020\u000f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R&\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020!0\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001f¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/landing/LandingFriendViewModel;", "", "Landroid/content/Context;", "context", "", "goToHomeScreen", "(Landroid/content/Context;)V", "getReferralConfig", "()V", "signInLauncher", "Lkotlin/Function0;", "onError", "openTnCInBrowser", "(Lkotlin/jvm/functions/Function0;Landroid/content/Context;)V", "onClickReferAFriend", "", "getTermsAndConditionUrl", "()Ljava/lang/String;", "setTermsAndConditionUrl", "(Ljava/lang/String;)V", "termsAndConditionUrl", "getCouponDiscount", "setCouponDiscount", "couponDiscount", "getMinimumSpent", "setMinimumSpent", "minimumSpent", "Law3/s0;", "", "", "getStringsPage", "()Law3/s0;", "stringsPage", "Lcom/expedia/bookings/launch/referral/landing/Page;", "getPage", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface LandingFriendViewModel {
    @NotNull
    String getCouponDiscount();

    @NotNull
    String getMinimumSpent();

    @NotNull
    InterfaceC5625s0<Page> getPage();

    void getReferralConfig();

    @NotNull
    InterfaceC5625s0<Map<String, Integer>> getStringsPage();

    @NotNull
    String getTermsAndConditionUrl();

    void goToHomeScreen(@NotNull Context context);

    void onClickReferAFriend(@NotNull Context context);

    void openTnCInBrowser(@NotNull Function0<Unit> onError, @NotNull Context context);

    void setCouponDiscount(@NotNull String str);

    void setMinimumSpent(@NotNull String str);

    void setTermsAndConditionUrl(@NotNull String str);

    void signInLauncher(@NotNull Context context);
}
