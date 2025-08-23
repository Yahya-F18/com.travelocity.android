package com.expedia.bookings.sdui.triplist;

import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.socialshare.StateShareParams;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.ViewTagLogger;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import com.expedia.bookings.data.sdui.SDUIPageInfo;
import com.expedia.bookings.data.sdui.trips.SDUITripsAddToCalendarEventAttributes;
import com.expedia.bookings.platformfeatures.result.DisplayError;
import com.expedia.bookings.sdui.TripsFabViewModel;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC7554s;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import x43.InterfaceViewOnClickListenerC81572k;

/* compiled from: TripsFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH&¢\u0006\u0004\b\u0017\u0010\u0006J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u000eH&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH&¢\u0006\u0004\b\u001b\u0010\u0006J\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH&¢\u0006\u0004\b \u0010\u0006J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u000eH&¢\u0006\u0004\b\"\u0010\u001aJ\u000f\u0010#\u001a\u00020\nH&¢\u0006\u0004\b#\u0010\u0006J7\u0010)\u001a\u00020\n2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u00072\u0006\u0010(\u001a\u00020\u000eH&¢\u0006\u0004\b)\u0010*R$\u0010,\u001a\u0004\u0018\u00010+8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u000e028&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u001c\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u000105028&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00104R\u001c\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u000108028&X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u00104R$\u0010=\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030;0\u0007028&X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u00104R\"\u0010@\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010>0\u0007028&X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u00104R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000e028&X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u00104R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000e028&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u00104R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u000e028&X¦\u0004¢\u0006\u0006\u001a\u0004\bE\u00104R\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020G028&X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u00104R\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00120J8&X¦\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u0002080J8&X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010LR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020P028&X¦\u0004¢\u0006\u0006\u001a\u0004\bQ\u00104R \u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0S028&X¦\u0004¢\u0006\u0006\u001a\u0004\bU\u00104R \u0010X\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0S028&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u00104R\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u000e028&X¦\u0004¢\u0006\u0006\u001a\u0004\bY\u00104R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u000e0J8&X¦\u0004¢\u0006\u0006\u001a\u0004\b[\u0010LR\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u000e0]8&X¦\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020a0J8&X¦\u0004¢\u0006\u0006\u001a\u0004\bb\u0010LR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\u000e0d8&X¦\u0004¢\u0006\u0006\u001a\u0004\be\u0010fR\u0016\u0010j\u001a\u0004\u0018\u00010$8&X¦\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0014\u0010l\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\bk\u0010iR\u0014\u0010m\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\bm\u0010nR \u0010p\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0S028&X¦\u0004¢\u0006\u0006\u001a\u0004\bo\u00104R \u0010r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120S028&X¦\u0004¢\u0006\u0006\u001a\u0004\bq\u00104R \u0010t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0S028&X¦\u0004¢\u0006\u0006\u001a\u0004\bs\u00104R \u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0S028&X¦\u0004¢\u0006\u0006\u001a\u0004\bu\u00104R \u0010x\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120S028&X¦\u0004¢\u0006\u0006\u001a\u0004\bw\u00104R\u001c\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010y028&X¦\u0004¢\u0006\u0006\u001a\u0004\bz\u00104R\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020$028&X¦\u0004¢\u0006\u0006\u001a\u0004\b|\u00104R\u001b\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020~0J8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010LR\u001c\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u000e028&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u00104¨\u0006\u0083\u0001"}, m122960d2 = {"Lcom/expedia/bookings/sdui/triplist/TripsFragmentViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "Lc53/s;", "Lcom/expedia/bookings/androidcommon/utils/ViewTagLogger;", "<init>", "()V", "", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "stack", "", "handleDeepLinkStack", "(Ljava/util/List;)V", "args", "", "fromSwipeUp", "refresh", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Z)V", "", "scrollY", "oldScrollY", "onScrollChanged", "(II)V", "onViewCreated", "inAModalActivity", "setIsInAModalActivity", "(Z)V", "onDestroyView", "", "exception", "logNonFatalError", "(Ljava/lang/Throwable;)V", "inAppReviewTrackingTripBoardCreationImpression", "status", "setToolbarTitleState", "trackInviteToYourTripError", "", "tripViewId", "tripItemId", "segments", "isItemDetailsAndExperimentIsEnable", "consultBookingStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "Lcom/expedia/bookings/sdui/triplist/SDUIRequestNotificationPermissionViewModel;", "requestPermissionVM", "Lcom/expedia/bookings/sdui/triplist/SDUIRequestNotificationPermissionViewModel;", "getRequestPermissionVM$trips_release", "()Lcom/expedia/bookings/sdui/triplist/SDUIRequestNotificationPermissionViewModel;", "setRequestPermissionVM$trips_release", "(Lcom/expedia/bookings/sdui/triplist/SDUIRequestNotificationPermissionViewModel;)V", "Landroidx/lifecycle/e0;", "isInAModalActivity", "()Landroidx/lifecycle/e0;", "Lx43/k;", "getToolbar", "toolbar", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "getToast", "toast", "Lj23/d;", "getListItems", "listItems", "Lcom/expedia/bookings/sdui/TripsFabViewModel;", "getFab", "fab", "getDisplayLoading", "displayLoading", "getDisplayMutationLoading", "displayMutationLoading", "getDisplaySwipeUpLoading", "displaySwipeUpLoading", "Lcom/expedia/bookings/platformfeatures/result/DisplayError;", "getDisplayError", "displayError", "Law3/i0;", "getDisplaySnackbar", "()Law3/i0;", "displaySnackbar", "getDisplaySnackbarMessage", "displaySnackbarMessage", "", "getTimeStamp", "timeStamp", "Lcom/expedia/bookings/androidcommon/utils/Event;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "getNavigate", "navigate", "getLaunchDeeplink", "launchDeeplink", "getDisplayFullScreenLoading", "displayFullScreenLoading", "getDisplayAppReviewPrompt", "displayAppReviewPrompt", "Ln0/d3;", "getShowToolbarTitleState", "()Ln0/d3;", "showToolbarTitleState", "Lcom/expedia/bookings/androidcommon/socialshare/StateShareParams;", "getInviteToTrip", "inviteToTrip", "Law3/s0;", "getShouldDetectScreenshot", "()Law3/s0;", "shouldDetectScreenshot", "getTripShareLobInfo", "()Ljava/lang/String;", "tripShareLobInfo", "getTripShareRefIdInfo", "tripShareRefIdInfo", "isAdaptiveLayoutExperimentVariant", "()Z", "getLoginStateChanged", "loginStateChanged", "getCollectViewTagAtPositionIfVisible", "collectViewTagAtPositionIfVisible", "getCollectFirstVisibleViewTag", "collectFirstVisibleViewTag", "getCollectLastVisibleViewTag", "collectLastVisibleViewTag", "getSmoothScrollToPosition", "smoothScrollToPosition", "Lcom/expedia/bookings/data/sdui/SDUIPageInfo;", "getInvokeQualtrics", "invokeQualtrics", "getOpenWalletApp", "openWalletApp", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAddToCalendarEventAttributes;", "getAddToCalendar", "addToCalendar", "getRequestCalendarPermission", "requestCalendarPermission", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class TripsFragmentViewModel extends AbstractC4086d1 implements EGNetworkStatusProvider, InterfaceC7554s, ViewTagLogger {
    public static final int $stable = 8;
    private SDUIRequestNotificationPermissionViewModel requestPermissionVM;

    public static /* synthetic */ void refresh$default(TripsFragmentViewModel tripsFragmentViewModel, TripsViewArgs tripsViewArgs, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refresh");
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        tripsFragmentViewModel.refresh(tripsViewArgs, z14);
    }

    public abstract void consultBookingStatus(@NotNull String tripViewId, @NotNull String tripItemId, List<String> segments, boolean isItemDetailsAndExperimentIsEnable);

    @NotNull
    public abstract InterfaceC5605i0<SDUITripsAddToCalendarEventAttributes> getAddToCalendar();

    @NotNull
    public abstract AbstractC4088e0<Event<Unit>> getCollectFirstVisibleViewTag();

    @NotNull
    public abstract AbstractC4088e0<Event<Unit>> getCollectLastVisibleViewTag();

    @NotNull
    public abstract AbstractC4088e0<Event<Integer>> getCollectViewTagAtPositionIfVisible();

    @NotNull
    public abstract InterfaceC5605i0<Boolean> getDisplayAppReviewPrompt();

    @NotNull
    public abstract AbstractC4088e0<DisplayError> getDisplayError();

    @NotNull
    public abstract AbstractC4088e0<Boolean> getDisplayFullScreenLoading();

    @NotNull
    public abstract AbstractC4088e0<Boolean> getDisplayLoading();

    @NotNull
    public abstract AbstractC4088e0<Boolean> getDisplayMutationLoading();

    @NotNull
    public abstract InterfaceC5605i0<Integer> getDisplaySnackbar();

    @NotNull
    public abstract InterfaceC5605i0<SnackbarViewModel> getDisplaySnackbarMessage();

    @NotNull
    public abstract AbstractC4088e0<Boolean> getDisplaySwipeUpLoading();

    @NotNull
    public abstract AbstractC4088e0<List<TripsFabViewModel>> getFab();

    @NotNull
    public abstract InterfaceC5605i0<StateShareParams> getInviteToTrip();

    @NotNull
    public abstract AbstractC4088e0<SDUIPageInfo> getInvokeQualtrics();

    @NotNull
    public abstract AbstractC4088e0<Event<TripsAction>> getLaunchDeeplink();

    @NotNull
    public abstract AbstractC4088e0<List<AbstractC36062d<?>>> getListItems();

    @NotNull
    public abstract AbstractC4088e0<Event<Boolean>> getLoginStateChanged();

    @NotNull
    public abstract AbstractC4088e0<Event<TripsAction>> getNavigate();

    @NotNull
    public abstract AbstractC4088e0<String> getOpenWalletApp();

    @NotNull
    public abstract AbstractC4088e0<Boolean> getRequestCalendarPermission();

    /* renamed from: getRequestPermissionVM$trips_release, reason: from getter */
    public final SDUIRequestNotificationPermissionViewModel getRequestPermissionVM() {
        return this.requestPermissionVM;
    }

    @NotNull
    public abstract InterfaceC5625s0<Boolean> getShouldDetectScreenshot();

    @NotNull
    public abstract InterfaceC53426d3<Boolean> getShowToolbarTitleState();

    @NotNull
    public abstract AbstractC4088e0<Event<Integer>> getSmoothScrollToPosition();

    @NotNull
    public abstract AbstractC4088e0<Long> getTimeStamp();

    @NotNull
    public abstract AbstractC4088e0<SnackbarViewModel> getToast();

    @NotNull
    public abstract AbstractC4088e0<InterfaceViewOnClickListenerC81572k> getToolbar();

    public abstract String getTripShareLobInfo();

    @NotNull
    public abstract String getTripShareRefIdInfo();

    public abstract void handleDeepLinkStack(@NotNull List<? extends TripsViewArgs> stack);

    public abstract void inAppReviewTrackingTripBoardCreationImpression();

    /* renamed from: isAdaptiveLayoutExperimentVariant */
    public abstract boolean getIsAdaptiveLayoutExperimentVariant();

    @NotNull
    public abstract AbstractC4088e0<Boolean> isInAModalActivity();

    public abstract void logNonFatalError(@NotNull Throwable exception);

    @Override // kotlin.InterfaceC7554s
    public abstract /* synthetic */ void onBind(@NotNull AbstractC36062d abstractC36062d, int i14);

    public abstract void onDestroyView();

    public abstract void onScrollChanged(int scrollY, int oldScrollY);

    public abstract void onViewCreated();

    public abstract void refresh(@NotNull TripsViewArgs args, boolean fromSwipeUp);

    public abstract void setIsInAModalActivity(boolean inAModalActivity);

    public final void setRequestPermissionVM$trips_release(SDUIRequestNotificationPermissionViewModel sDUIRequestNotificationPermissionViewModel) {
        this.requestPermissionVM = sDUIRequestNotificationPermissionViewModel;
    }

    public abstract void setToolbarTitleState(boolean status);

    public abstract void trackInviteToYourTripError();
}
