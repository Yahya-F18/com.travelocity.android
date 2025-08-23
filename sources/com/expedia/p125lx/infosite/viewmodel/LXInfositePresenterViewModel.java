package com.expedia.p125lx.infosite.viewmodel;

import androidx.view.AbstractC4088e0;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.bitmaps.IMedia;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.checkout.LXCreateTripViewModel;
import com.expedia.p125lx.checkout.LXWebCheckoutViewViewModel;
import com.expedia.p125lx.common.LXState;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import com.expedia.p125lx.infosite.gallery.FullScreenGalleryWidgetViewModel;
import com.expedia.p125lx.infosite.map.viewmodel.LXMapViewModelSource;
import com.expedia.p125lx.tracking.LXInfositeTrackingSource;
import com.expediagroup.egds.tokens.C18515R;
import java.util.List;
import kb2.TripsSaveItemVM;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;

/* compiled from: LXInfositePresenterViewModel.kt */
@Metadata(m122959d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0004R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001dR\u0014\u0010%\u001a\u00020\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R \u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u001dR\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u001dR\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u001dR\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u001dR\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u001dR\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u001dR\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\u001dR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u001dR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u001dR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u001dR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u001dR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010\u001dR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u001dR\u0014\u0010Q\u001a\u00020N8&X¦\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8&X¦\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0014\u0010Y\u001a\u00020V8&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010]\u001a\u00020Z8&X¦\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u0014\u0010a\u001a\u00020^8&X¦\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`R\u0014\u0010e\u001a\u00020b8&X¦\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR\u001c\u0010i\u001a\u00020\u00138&@&X¦\u000e¢\u0006\f\u001a\u0004\bf\u0010\u0015\"\u0004\bg\u0010hR\u0014\u0010m\u001a\u00020j8&X¦\u0004¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0014\u0010q\u001a\u00020n8&X¦\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0014\u0010u\u001a\u00020r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bs\u0010tR\u0014\u0010y\u001a\u00020v8&X¦\u0004¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0014\u0010{\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\bz\u0010\u0015R\u001a\u0010~\u001a\b\u0012\u0004\u0012\u00020|0\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b}\u0010\u001dR\u0016\u0010\u0081\u0001\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0017\u0010\u0083\u0001\u001a\u00020\t8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0080\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u0089\u0001\u001a\u00030\u0084\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0086\u0001¨\u0006\u008a\u0001"}, m122960d2 = {"Lcom/expedia/lx/infosite/viewmodel/LXInfositePresenterViewModel;", "", "", "trackLXFullScreenMapDisplayed", "()V", "trackAppLXAATestInfosite", "trackLinkLXMapClose", "handleCreateTripResponse", "handleSharedUiOfferBookAction", "", "bookedTripID", "showConfirmationScreen", "(Ljava/lang/String;)V", "handleTicketBooking", "setUpFullScreenMap", "setUp", "setUpGalleryItem", "setUpScrollToOffersOnSelectTicketClick", "setupWebCheckoutView", "", "shouldShowSeeTicketsCTAVariantEGTnL", "()Z", "cleanUp", "Lcom/expedia/lx/dependency/LXDependencySource;", "getDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "dependencySource", "Lvt3/b;", "getActivityTitleStream", "()Lvt3/b;", "activityTitleStream", "Lkb2/s1;", "getTripsFavoriteIconVisibilityObserver", "tripsFavoriteIconVisibilityObserver", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "getTripsViewDataHandler", "()Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "getNavigateToTrips", "()Landroidx/lifecycle/e0;", "navigateToTrips", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "getTripsNavUtils", "()Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "tripsNavUtils", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "getTripsNavigationEventProducer", "()Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "tripsNavigationEventProducer", "getShowFullScreenGalleryStream", "showFullScreenGalleryStream", "getShowFullScreenMapStream", "showFullScreenMapStream", "getShowInfositeContentStream", "showInfositeContentStream", "getCheckSelectTicketVisibilityStream", "checkSelectTicketVisibilityStream", "getStickySelectTicketVisibilityStream", "stickySelectTicketVisibilityStream", "getShowNoInternetRetryDialogStream", "showNoInternetRetryDialogStream", "getCloseWebCheckoutViewStream", "closeWebCheckoutViewStream", "getBackClickStream", "backClickStream", "getBlankViewStream", "blankViewStream", "getShowSearchFormStream", "showSearchFormStream", "getPrepareWebCKOLoadingOverlayStream", "prepareWebCKOLoadingOverlayStream", "getStickySelectTicketClickStream", "stickySelectTicketClickStream", "getLxToolbarCloseBtn", "lxToolbarCloseBtn", "Lcom/expedia/lx/infosite/viewmodel/LXInfositeContentWidgetViewModel;", "getInfositeContentViewModel", "()Lcom/expedia/lx/infosite/viewmodel/LXInfositeContentWidgetViewModel;", "infositeContentViewModel", "Lcom/expedia/lx/infosite/gallery/FullScreenGalleryWidgetViewModel;", "getFullScreenGalleryViewModel", "()Lcom/expedia/lx/infosite/gallery/FullScreenGalleryWidgetViewModel;", "fullScreenGalleryViewModel", "Lcom/expedia/lx/infosite/map/viewmodel/LXMapViewModelSource;", "getFullScreenMapViewModel", "()Lcom/expedia/lx/infosite/map/viewmodel/LXMapViewModelSource;", "fullScreenMapViewModel", "Lcom/expedia/lx/checkout/LXCreateTripViewModel;", "getLxCreateTripViewModel", "()Lcom/expedia/lx/checkout/LXCreateTripViewModel;", "lxCreateTripViewModel", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "getShareViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "shareViewModel", "Lcom/expedia/lx/checkout/LXWebCheckoutViewViewModel;", "getWebCheckoutViewModel", "()Lcom/expedia/lx/checkout/LXWebCheckoutViewViewModel;", "webCheckoutViewModel", "getHasActivityOffers", "setHasActivityOffers", "(Z)V", "hasActivityOffers", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "compositeDisposable", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/lx/common/LXState;", "getLxState", "()Lcom/expedia/lx/common/LXState;", "lxState", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "getInfositeTracking", "()Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "infositeTracking", "getShouldShowDateRange", "shouldShowDateRange", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "getSearchParamStream", "searchParamStream", "getClearWebUrl", "()Ljava/lang/String;", "clearWebUrl", "getLoadingCheckoutString", "loadingCheckoutString", "", "getLoadingOverlayBackgroundColor", "()I", "loadingOverlayBackgroundColor", "getWebCKOLoadingOverlayBackgroundColor", "webCKOLoadingOverlayBackgroundColor", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXInfositePresenterViewModel {

    /* compiled from: LXInfositePresenterViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static void cleanUp(@NotNull LXInfositePresenterViewModel lXInfositePresenterViewModel) {
            lXInfositePresenterViewModel.getInfositeContentViewModel().cleanUp();
            lXInfositePresenterViewModel.getCompositeDisposable().m264282e();
        }

        @NotNull
        public static String getClearWebUrl(@NotNull LXInfositePresenterViewModel lXInfositePresenterViewModel) {
            return lXInfositePresenterViewModel.getStringSource().fetch(C10001R.string.clear_webview_url);
        }

        @NotNull
        public static String getLoadingCheckoutString(@NotNull LXInfositePresenterViewModel lXInfositePresenterViewModel) {
            return lXInfositePresenterViewModel.getStringSource().fetch(C16007R.string.loading_checkout);
        }

        public static int getLoadingOverlayBackgroundColor(@NotNull LXInfositePresenterViewModel lXInfositePresenterViewModel) {
            return lXInfositePresenterViewModel.getDependencySource().getFetchResources().color(C10001R.color.white);
        }

        public static int getWebCKOLoadingOverlayBackgroundColor(@NotNull LXInfositePresenterViewModel lXInfositePresenterViewModel) {
            return lXInfositePresenterViewModel.getDependencySource().getFetchResources().color(C18515R.color.neutral__100);
        }

        public static void setUp(@NotNull LXInfositePresenterViewModel lXInfositePresenterViewModel) {
            lXInfositePresenterViewModel.setUpFullScreenMap();
            lXInfositePresenterViewModel.setUpGalleryItem();
            lXInfositePresenterViewModel.handleTicketBooking();
            lXInfositePresenterViewModel.setupWebCheckoutView();
            lXInfositePresenterViewModel.handleSharedUiOfferBookAction();
            lXInfositePresenterViewModel.setUpScrollToOffersOnSelectTicketClick();
        }

        public static void setUpGalleryItem(@NotNull final LXInfositePresenterViewModel lXInfositePresenterViewModel) {
            lXInfositePresenterViewModel.getCompositeDisposable().mo25118a(lXInfositePresenterViewModel.getInfositeContentViewModel().getCurrentGalleryItemPositionStream().withLatestFrom(lXInfositePresenterViewModel.getInfositeContentViewModel().getGalleryMediaStream(), (InterfaceC88513c<? super Integer, ? super U, ? extends R>) new InterfaceC88513c() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositePresenterViewModel.setUpGalleryItem.1

                /* compiled from: LXInfositePresenterViewModel.kt */
                @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R'\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\t\u001a\n \u0005*\u0004\u0018\u00010\n0\n¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"com/expedia/lx/infosite/viewmodel/LXInfositePresenterViewModel$setUpGalleryItem$1$1", "", "galleryMediaList", "", "Lcom/expedia/bookings/androidcommon/bitmaps/IMedia;", "kotlin.jvm.PlatformType", "getGalleryMediaList", "()Ljava/util/List;", "Ljava/util/List;", "clickedItemPosition", "", "getClickedItemPosition", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
                /* renamed from: com.expedia.lx.infosite.viewmodel.LXInfositePresenterViewModel$setUpGalleryItem$1$1, reason: invalid class name */
                public static final class AnonymousClass1 {
                    private final Integer clickedItemPosition;
                    private final List<IMedia> galleryMediaList;

                    /* JADX WARN: Multi-variable type inference failed */
                    public AnonymousClass1(List<? extends IMedia> list, Integer num) {
                        this.galleryMediaList = list;
                        this.clickedItemPosition = num;
                    }

                    public final Integer getClickedItemPosition() {
                        return this.clickedItemPosition;
                    }

                    public final List<IMedia> getGalleryMediaList() {
                        return this.galleryMediaList;
                    }
                }

                @Override // zs3.InterfaceC88513c
                public final AnonymousClass1 apply(Integer num, List<? extends IMedia> list) {
                    return new AnonymousClass1(list, num);
                }
            }).subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositePresenterViewModel.setUpGalleryItem.2
                @Override // zs3.InterfaceC88517g
                public final void accept(C161711.AnonymousClass1 it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    LXInfositePresenterViewModel.this.getFullScreenGalleryViewModel().getGalleryItemsStream().onNext(it.getGalleryMediaList());
                    LXInfositePresenterViewModel.this.getFullScreenGalleryViewModel().getGalleryItemPositionStream().onNext(it.getClickedItemPosition());
                    LXInfositePresenterViewModel.this.getShowFullScreenGalleryStream().onNext(Unit.f159932a);
                }
            }));
        }

        public static void setUpScrollToOffersOnSelectTicketClick(@NotNull final LXInfositePresenterViewModel lXInfositePresenterViewModel) {
            lXInfositePresenterViewModel.getCompositeDisposable().mo25118a(lXInfositePresenterViewModel.getStickySelectTicketClickStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositePresenterViewModel.setUpScrollToOffersOnSelectTicketClick.1
                @Override // zs3.InterfaceC88517g
                public final void accept(Unit unit) {
                    LXInfositePresenterViewModel.this.getInfositeTracking().trackStickySelectTicketClick();
                    LXInfositePresenterViewModel.this.getInfositeContentViewModel().getScrollToOffersStream().onNext(Unit.f159932a);
                }
            }));
        }

        public static void setupWebCheckoutView(@NotNull final LXInfositePresenterViewModel lXInfositePresenterViewModel) {
            lXInfositePresenterViewModel.getWebCheckoutViewModel().getLxCreateTripViewModel().getNoNetworkObservable().subscribe(lXInfositePresenterViewModel.getShowNoInternetRetryDialogStream());
            lXInfositePresenterViewModel.getWebCheckoutViewModel().getCloseView().subscribe(lXInfositePresenterViewModel.getCloseWebCheckoutViewStream());
            lXInfositePresenterViewModel.getWebCheckoutViewModel().getBackObservable().subscribe(lXInfositePresenterViewModel.getBackClickStream());
            lXInfositePresenterViewModel.getWebCheckoutViewModel().getBlankViewObservable().subscribe(lXInfositePresenterViewModel.getBlankViewStream());
            lXInfositePresenterViewModel.getWebCheckoutViewModel().getShowNativeSearchObservable().subscribe(lXInfositePresenterViewModel.getShowSearchFormStream());
            lXInfositePresenterViewModel.handleCreateTripResponse();
            lXInfositePresenterViewModel.getCompositeDisposable().mo25118a(lXInfositePresenterViewModel.getWebCheckoutViewModel().getFetchItinObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositePresenterViewModel.setupWebCheckoutView.1
                @Override // zs3.InterfaceC88517g
                public final void accept(String str) {
                    LXInfositePresenterViewModel lXInfositePresenterViewModel2 = LXInfositePresenterViewModel.this;
                    Intrinsics.m123812g(str);
                    lXInfositePresenterViewModel2.showConfirmationScreen(str);
                }
            }));
            lXInfositePresenterViewModel.getWebCheckoutViewModel().getLxCreateTripViewModel().getDisplayErrorAlert().subscribe(lXInfositePresenterViewModel.getInfositeContentViewModel().getLxDetailsManager().getDisplayErrorAlertDialog());
        }

        public static boolean shouldShowSeeTicketsCTAVariantEGTnL(@NotNull LXInfositePresenterViewModel lXInfositePresenterViewModel) {
            return lXInfositePresenterViewModel.getDependencySource().getTnLEvaluator().isVariant(TnLMVTValue.LX_SEE_TICKETS_CTA_ON_PDP, true);
        }

        public static void trackAppLXAATestInfosite(@NotNull LXInfositePresenterViewModel lXInfositePresenterViewModel) {
            lXInfositePresenterViewModel.getInfositeTracking().trackAppLXAATestInfosite();
        }

        public static void trackLXFullScreenMapDisplayed(@NotNull LXInfositePresenterViewModel lXInfositePresenterViewModel) {
            lXInfositePresenterViewModel.getInfositeTracking().trackLXFullScreenMapDisplayed();
        }

        public static void trackLinkLXMapClose(@NotNull LXInfositePresenterViewModel lXInfositePresenterViewModel) {
            lXInfositePresenterViewModel.getInfositeTracking().trackLinkLXMapClose();
        }
    }

    void cleanUp();

    @NotNull
    C78332b<String> getActivityTitleStream();

    @NotNull
    C78332b<Unit> getBackClickStream();

    @NotNull
    C78332b<Unit> getBlankViewStream();

    @NotNull
    C78332b<Unit> getCheckSelectTicketVisibilityStream();

    @NotNull
    String getClearWebUrl();

    @NotNull
    C78332b<Unit> getCloseWebCheckoutViewStream();

    @NotNull
    C83961b getCompositeDisposable();

    @NotNull
    LXDependencySource getDependencySource();

    @NotNull
    FullScreenGalleryWidgetViewModel getFullScreenGalleryViewModel();

    @NotNull
    LXMapViewModelSource getFullScreenMapViewModel();

    boolean getHasActivityOffers();

    @NotNull
    LXInfositeContentWidgetViewModel getInfositeContentViewModel();

    @NotNull
    LXInfositeTrackingSource getInfositeTracking();

    @NotNull
    String getLoadingCheckoutString();

    int getLoadingOverlayBackgroundColor();

    @NotNull
    LXCreateTripViewModel getLxCreateTripViewModel();

    @NotNull
    LXState getLxState();

    @NotNull
    C78332b<Boolean> getLxToolbarCloseBtn();

    @NotNull
    AbstractC4088e0<Event<TripsAction>> getNavigateToTrips();

    @NotNull
    C78332b<Unit> getPrepareWebCKOLoadingOverlayStream();

    @NotNull
    C78332b<LXInfositeParcelableParams> getSearchParamStream();

    @NotNull
    GrowthShareViewModel getShareViewModel();

    boolean getShouldShowDateRange();

    @NotNull
    C78332b<Unit> getShowFullScreenGalleryStream();

    @NotNull
    C78332b<Unit> getShowFullScreenMapStream();

    @NotNull
    C78332b<Unit> getShowInfositeContentStream();

    @NotNull
    C78332b<Unit> getShowNoInternetRetryDialogStream();

    @NotNull
    C78332b<Unit> getShowSearchFormStream();

    @NotNull
    C78332b<Unit> getStickySelectTicketClickStream();

    @NotNull
    C78332b<Boolean> getStickySelectTicketVisibilityStream();

    @NotNull
    StringSource getStringSource();

    @NotNull
    C78332b<TripsSaveItemVM> getTripsFavoriteIconVisibilityObserver();

    @NotNull
    TripsNavUtils getTripsNavUtils();

    @NotNull
    TripsNavigationEventProducer getTripsNavigationEventProducer();

    @NotNull
    TripsViewDataHandler getTripsViewDataHandler();

    int getWebCKOLoadingOverlayBackgroundColor();

    @NotNull
    LXWebCheckoutViewViewModel getWebCheckoutViewModel();

    void handleCreateTripResponse();

    void handleSharedUiOfferBookAction();

    void handleTicketBooking();

    void setHasActivityOffers(boolean z14);

    void setUp();

    void setUpFullScreenMap();

    void setUpGalleryItem();

    void setUpScrollToOffersOnSelectTicketClick();

    void setupWebCheckoutView();

    boolean shouldShowSeeTicketsCTAVariantEGTnL();

    void showConfirmationScreen(@NotNull String bookedTripID);

    void trackAppLXAATestInfosite();

    void trackLXFullScreenMapDisplayed();

    void trackLinkLXMapClose();
}
