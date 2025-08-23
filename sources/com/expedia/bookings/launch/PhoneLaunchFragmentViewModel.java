package com.expedia.bookings.launch;

import android.content.Context;
import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import aw3.InterfaceC5604i;
import bb2.InterfaceC6297a;
import com.expedia.bookings.androidcommon.action.MojoAction;
import com.expedia.bookings.androidcommon.action.StorefrontAction;
import com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexAttemptAction;
import com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexSuccessAction;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.storefront.StorefrontState;
import com.expedia.bookings.storefront.effect.StorefrontEffect;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p183dn.WishlistToast;
import us.HomePrepareCheckoutAction;

/* compiled from: PhoneLaunchFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\t2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH&¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\tH&¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\tH&¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\tH&¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH&¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\tH&¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\tH&¢\u0006\u0004\b\u001d\u0010\u0004J\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\"H&¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\tH&¢\u0006\u0004\b%\u0010\u0004J\u0017\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u0005H&¢\u0006\u0004\b'\u0010\u000bJ\u000f\u0010(\u001a\u00020\u0005H&¢\u0006\u0004\b(\u0010\u0007J\u0017\u0010+\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H&¢\u0006\u0004\b+\u0010,J+\u00100\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020-2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\t0.H&¢\u0006\u0004\b0\u00101J\u0019\u00103\u001a\u00020\t2\b\u00102\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u00020\t2\b\u00105\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b6\u00104J\u0019\u00109\u001a\u00020\t2\b\u00108\u001a\u0004\u0018\u000107H&¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\tH&¢\u0006\u0004\b;\u0010\u0004J'\u0010@\u001a\u00020\t2\u0006\u0010=\u001a\u00020<2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010>H&¢\u0006\u0004\b@\u0010AR \u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0C0B8&X¦\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00050H8&X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020K0H8&X¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010JR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020N0H8&X¦\u0004¢\u0006\u0006\u001a\u0004\bO\u0010J¨\u0006Q"}, m122960d2 = {"Lcom/expedia/bookings/launch/PhoneLaunchFragmentViewModel;", "Landroidx/lifecycle/d1;", "", "<init>", "()V", "", "isFragmentInitialCreation", "()Z", "created", "", "setIsFragmentInitialCreation", "(Z)V", "", "", "impressions", "fireBeacon", "(Ljava/util/List;)V", "navigateToMarquee", "navigateToSponsoredContent", "refresh", "smoothScrollToTop", "onStart", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "storefrontAction", "addPendingAction", "(Lcom/expedia/bookings/androidcommon/action/StorefrontAction;)V", "closeAbandonedCheckoutAction", "closeReviewsSheet", "openChatbot", "stopHomePerformanceTracker", "Lcom/expedia/bookings/androidcommon/action/TemplateComponentAdaptexAttemptAction;", "action", "handleTemplateComponentAdaptexAttempt", "(Lcom/expedia/bookings/androidcommon/action/TemplateComponentAdaptexAttemptAction;)V", "Lcom/expedia/bookings/androidcommon/action/TemplateComponentAdaptexSuccessAction;", "handleTemplateComponentAdaptexSuccess", "(Lcom/expedia/bookings/androidcommon/action/TemplateComponentAdaptexSuccessAction;)V", "invalidateAdaptexAttempt", "value", "setShouldRefreshTemplate", "getShouldRefreshTemplate", "Landroid/content/Context;", "context", "handleDuetSurveyLaunch", "(Landroid/content/Context;)V", "Lcom/expedia/bookings/androidcommon/action/MojoAction;", "Lkotlin/Function1;", "handleAction", "handleMojoAction", "(Lcom/expedia/bookings/androidcommon/action/MojoAction;Lkotlin/jvm/functions/Function1;)V", "abandonedCheckoutId", "fetchFinishBookingPriceDetails", "(Ljava/lang/String;)V", "recentSearchId", "deleteRecentSearchItem", "Lus/f0;", "prepareCheckout", "prepareCheckoutAction", "(Lus/f0;)V", "resetPrepareCheckoutState", "Ldn/g9;", "toast", "Lkotlin/Function0;", "toastAction", "displayWishlistToast", "(Ldn/g9;Lkotlin/jvm/functions/Function0;)V", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "", "getSmoothScrollToPosition", "()Landroidx/lifecycle/e0;", "smoothScrollToPosition", "Law3/i;", "isFabVisible", "()Law3/i;", "Lcom/expedia/bookings/storefront/effect/StorefrontEffect;", "getEffect", "effect", "Lcom/expedia/bookings/storefront/StorefrontState;", "getState", "state", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class PhoneLaunchFragmentViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    public abstract void addPendingAction(@NotNull StorefrontAction storefrontAction);

    public abstract void closeAbandonedCheckoutAction();

    public abstract void closeReviewsSheet();

    public abstract void deleteRecentSearchItem(String recentSearchId);

    public abstract void displayWishlistToast(@NotNull WishlistToast toast, Function0<Unit> toastAction);

    public abstract void fetchFinishBookingPriceDetails(String abandonedCheckoutId);

    public abstract void fireBeacon(List<String> impressions);

    @NotNull
    public abstract InterfaceC5604i<StorefrontEffect> getEffect();

    public abstract boolean getShouldRefreshTemplate();

    @NotNull
    public abstract AbstractC4088e0<Event<Integer>> getSmoothScrollToPosition();

    @NotNull
    public abstract InterfaceC5604i<StorefrontState> getState();

    public abstract /* synthetic */ void handle(@NotNull InterfaceC6297a interfaceC6297a);

    public abstract void handleDuetSurveyLaunch(@NotNull Context context);

    public abstract void handleMojoAction(@NotNull MojoAction action, @NotNull Function1<? super StorefrontAction, Unit> handleAction);

    public abstract void handleTemplateComponentAdaptexAttempt(@NotNull TemplateComponentAdaptexAttemptAction action);

    public abstract void handleTemplateComponentAdaptexSuccess(@NotNull TemplateComponentAdaptexSuccessAction action);

    public abstract void invalidateAdaptexAttempt();

    @NotNull
    public abstract InterfaceC5604i<Boolean> isFabVisible();

    public abstract boolean isFragmentInitialCreation();

    public abstract void navigateToMarquee();

    public abstract void navigateToSponsoredContent();

    public abstract void onStart();

    public abstract void openChatbot();

    public abstract void prepareCheckoutAction(HomePrepareCheckoutAction prepareCheckout);

    public abstract void refresh();

    public abstract void resetPrepareCheckoutState();

    public abstract void setIsFragmentInitialCreation(boolean created);

    public abstract void setShouldRefreshTemplate(boolean value);

    public abstract void smoothScrollToTop();

    public abstract void stopHomePerformanceTracker();
}
