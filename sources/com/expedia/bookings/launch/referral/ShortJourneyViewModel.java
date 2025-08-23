package com.expedia.bookings.launch.referral;

import android.content.Context;
import android.net.Uri;
import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShortJourneyViewModel.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H&¢\u0006\u0004\b\u0014\u0010\u0006J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\fH'¢\u0006\u0004\b\u001a\u0010\u000fJ\u000f\u0010\u001b\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H&¢\u0006\u0004\b\u001c\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\tH&¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\tH&¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\tH&¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\tH&¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\tH&¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0004H&¢\u0006\u0004\b\"\u0010\u0006J\u0019\u0010%\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010#H&¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\tH&¢\u0006\u0004\b'\u0010\u0003JE\u0010,\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010#2\u0014\u0010*\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u00020\t0)2\u0014\u0010+\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010#\u0012\u0004\u0012\u00020\t0)H&¢\u0006\u0004\b,\u0010-J=\u00100\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010#2\u0014\u0010+\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010#\u0012\u0004\u0012\u00020\t0)2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\t0.H&¢\u0006\u0004\b0\u00101JL\u00107\u001a\u00020\t2\b\u00102\u001a\u0004\u0018\u00010#2#\u00105\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010#¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\t0)2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\t0.H&¢\u0006\u0004\b7\u00101J5\u00109\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010#2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\t0.2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\t0.H&¢\u0006\u0004\b9\u0010:JL\u0010;\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010#2#\u00105\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010#¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\t0)2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\t0.H&¢\u0006\u0004\b;\u00101¨\u0006<"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/ShortJourneyViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "isPOSValid", "()Z", "", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "", "setContentBasedOnType", "(Ljava/lang/String;)V", "Law3/s0;", "Lcom/expedia/bookings/launch/referral/ShortJourneyData;", "listenContentType", "()Law3/s0;", "getScenario", "()Ljava/lang/String;", "getRafCode", "clearRAFData", "isPoSUS", "Landroid/content/Context;", "context", "signInLauncher", "(Landroid/content/Context;)V", "Lcom/expedia/bookings/launch/referral/NextPageType;", "listenNextPageType", "initNextPage", "isAuthenticated", "trackFriendLandingGetStarted", "trackFriendLandingClose", "trackConfirmationGetStarted", "trackAlreadyMemberErrorClose", "trackTechnicalErrorClose", "isBucketedToV2Onboarding", "Landroid/net/Uri;", "uri", "isTripInviteFlow", "(Landroid/net/Uri;)Z", "removeRafDataWhenUserClosesSignInFlow", "deepLinkUri", "Lkotlin/Function1;", "handleNextPageNavigation", "setDeepLinkToOnBoarding", "onLandingPageButtonClick", "(Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "startOnboarding", "onLandingPageCloseClick", "(Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "deepLinkData", "Lkotlin/ParameterName;", "name", "startNextScreenUsingDeeplink", "goToLaunchScreen", "onConfirmationPageClick", "startOnBoarding", "onInvalidPosCloseClick", "(Landroid/net/Uri;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "onExistingMemberCloseClick", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class ShortJourneyViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    public abstract void clearRAFData();

    public abstract String getRafCode();

    public abstract String getScenario();

    public abstract void initNextPage();

    public abstract boolean isAuthenticated();

    public abstract boolean isBucketedToV2Onboarding();

    public abstract boolean isPOSValid();

    public abstract boolean isPoSUS();

    public abstract boolean isTripInviteFlow(Uri uri);

    @NotNull
    public abstract InterfaceC5625s0<ShortJourneyData> listenContentType();

    @NotNull
    public abstract InterfaceC5625s0<NextPageType> listenNextPageType();

    public abstract void onConfirmationPageClick(Uri deepLinkData, @NotNull Function1<? super Uri, Unit> startNextScreenUsingDeeplink, @NotNull Function0<Unit> goToLaunchScreen);

    public abstract void onExistingMemberCloseClick(Uri deepLinkUri, @NotNull Function1<? super Uri, Unit> startNextScreenUsingDeeplink, @NotNull Function0<Unit> goToLaunchScreen);

    public abstract void onInvalidPosCloseClick(Uri deepLinkUri, @NotNull Function0<Unit> startOnBoarding, @NotNull Function0<Unit> goToLaunchScreen);

    public abstract void onLandingPageButtonClick(Uri deepLinkUri, @NotNull Function1<? super NextPageType, Unit> handleNextPageNavigation, @NotNull Function1<? super Uri, Unit> setDeepLinkToOnBoarding);

    public abstract void onLandingPageCloseClick(Uri deepLinkUri, @NotNull Function1<? super Uri, Unit> setDeepLinkToOnBoarding, @NotNull Function0<Unit> startOnboarding);

    public abstract void removeRafDataWhenUserClosesSignInFlow();

    public abstract void setContentBasedOnType(@NotNull String page);

    public abstract void signInLauncher(@NotNull Context context);

    public abstract void trackAlreadyMemberErrorClose();

    public abstract void trackConfirmationGetStarted();

    public abstract void trackFriendLandingClose();

    public abstract void trackFriendLandingGetStarted();

    public abstract void trackTechnicalErrorClose();
}
