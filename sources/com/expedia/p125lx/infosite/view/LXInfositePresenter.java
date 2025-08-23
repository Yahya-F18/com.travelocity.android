package com.expedia.p125lx.infosite.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.view.AbstractC4088e0;
import androidx.view.ComponentActivity;
import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4149x;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutView;
import com.expedia.bookings.androidcommon.dialog.DialogFactory;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.loading.LoadingOverlayWidget;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.presenter.Presenter;
import com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition;
import com.expedia.bookings.androidcommon.presenter.transition.VisibilityTransition;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareButton;
import com.expedia.bookings.androidcommon.trips.TripsFavouriteIcon;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import com.expedia.p125lx.infosite.expandableinfo.LXExpandableInfoWidget;
import com.expedia.p125lx.infosite.gallery.FullScreenGalleryWidget;
import com.expedia.p125lx.infosite.map.view.LXMapView;
import com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18515R;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: LXInfositePresenter.kt */
@Metadata(m122959d1 = {"\u0000¿\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0006*\u0003vy|\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001a\u0010\nJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\nR\u001b\u0010$\u001a\u00020\u001f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010!\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010!\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b:\u0010!\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b?\u0010!\u001a\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bD\u0010!\u001a\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010!\u001a\u0004\bJ\u0010KR+\u0010U\u001a\u00020M2\u0006\u0010N\u001a\u00020M8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR+\u0010\\\u001a\u00020V2\u0006\u0010N\u001a\u00020V8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bW\u0010P\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u001b\u0010a\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u001b\u0010d\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010^\u001a\u0004\bc\u0010`R\"\u0010f\u001a\u00020e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR+\u0010r\u001a\u00020l2\u0006\u0010N\u001a\u00020l8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bm\u0010P\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\u0016\u0010t\u001a\u00020s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010w\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010z\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u0010}\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0015\u0010\u0080\u0001\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010`¨\u0006\u0081\u0001"}, m122960d2 = {"Lcom/expedia/lx/infosite/view/LXInfositePresenter;", "Lcom/expedia/bookings/androidcommon/presenter/Presenter;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "setupToolbar", "()V", "addShareButtonToToolbar", "prepareInfositeContent", "setExpandableViewExpandStateListener", "Lcom/expedia/lx/infosite/expandableinfo/LXExpandableInfoWidget;", "expandableView", "scrollToExpandableViewBottom", "(Lcom/expedia/lx/infosite/expandableinfo/LXExpandableInfoWidget;)V", "", "screenBottomY", "setStickySelectTicketVisibility", "(I)V", "Lkotlin/Function0;", "retryFunction", "()Lkotlin/jvm/functions/Function0;", "cancelFunction", "onFinishInflate", "", PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK, "()Z", "cleanUp", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "Landroid/widget/LinearLayout;", "loadingView$delegate", "getLoadingView", "()Landroid/widget/LinearLayout;", "loadingView", "Lcom/expedia/lx/infosite/view/LXInfositeContentWidget;", "infositeContentWidget$delegate", "getInfositeContentWidget", "()Lcom/expedia/lx/infosite/view/LXInfositeContentWidget;", "infositeContentWidget", "Lcom/expedia/android/design/component/UDSButton;", "stickySelectTicketButton$delegate", "getStickySelectTicketButton", "()Lcom/expedia/android/design/component/UDSButton;", "stickySelectTicketButton", "Lcom/expedia/lx/infosite/gallery/FullScreenGalleryWidget;", "fullScreenGalleryWidget$delegate", "getFullScreenGalleryWidget", "()Lcom/expedia/lx/infosite/gallery/FullScreenGalleryWidget;", "fullScreenGalleryWidget", "Lcom/expedia/lx/infosite/map/view/LXMapView;", "fullScreenMap$delegate", "getFullScreenMap", "()Lcom/expedia/lx/infosite/map/view/LXMapView;", "fullScreenMap", "Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", "loadingOverlay$delegate", "getLoadingOverlay", "()Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", "loadingOverlay", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutView;", "webCheckoutView$delegate", "getWebCheckoutView", "()Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutView;", "webCheckoutView", "Lcom/expedia/android/design/component/UDSFloatingLoader;", "activityLoader$delegate", "getActivityLoader", "()Lcom/expedia/android/design/component/UDSFloatingLoader;", "activityLoader", "Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;", "<set-?>", "tripsFavouriteIcon$delegate", "Lkotlin/properties/ReadWriteProperty;", "getTripsFavouriteIcon", "()Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;", "setTripsFavouriteIcon", "(Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;)V", "tripsFavouriteIcon", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;", "shareButton$delegate", "getShareButton", "()Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;", "setShareButton", "(Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;)V", "shareButton", "screenSizeY$delegate", "Lkotlin/Lazy;", "getScreenSizeY", "()I", "screenSizeY", "selectButtonBottomPaddingPx$delegate", "getSelectButtonBottomPaddingPx", "selectButtonBottomPaddingPx", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "setCompositeDisposable", "(Lxs3/b;)V", "Lcom/expedia/lx/infosite/viewmodel/LXInfositePresenterViewModel;", "viewModel$delegate", "getViewModel", "()Lcom/expedia/lx/infosite/viewmodel/LXInfositePresenterViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/viewmodel/LXInfositePresenterViewModel;)V", "viewModel", "Landroidx/core/widget/NestedScrollView$d;", "infositeScrollListener", "Landroidx/core/widget/NestedScrollView$d;", "com/expedia/lx/infosite/view/LXInfositePresenter$infositeToFullScreenGallery$1", "infositeToFullScreenGallery", "Lcom/expedia/lx/infosite/view/LXInfositePresenter$infositeToFullScreenGallery$1;", "com/expedia/lx/infosite/view/LXInfositePresenter$infositeToFullScreenMap$1", "infositeToFullScreenMap", "Lcom/expedia/lx/infosite/view/LXInfositePresenter$infositeToFullScreenMap$1;", "com/expedia/lx/infosite/view/LXInfositePresenter$infositeToWebCheckout$1", "infositeToWebCheckout", "Lcom/expedia/lx/infosite/view/LXInfositePresenter$infositeToWebCheckout$1;", "getScreenBottomYPosition", "screenBottomYPosition", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXInfositePresenter extends Presenter {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXInfositePresenter.class, "toolbar", "getToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositePresenter.class, "loadingView", "getLoadingView()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositePresenter.class, "infositeContentWidget", "getInfositeContentWidget()Lcom/expedia/lx/infosite/view/LXInfositeContentWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositePresenter.class, "stickySelectTicketButton", "getStickySelectTicketButton()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositePresenter.class, "fullScreenGalleryWidget", "getFullScreenGalleryWidget()Lcom/expedia/lx/infosite/gallery/FullScreenGalleryWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositePresenter.class, "fullScreenMap", "getFullScreenMap()Lcom/expedia/lx/infosite/map/view/LXMapView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositePresenter.class, "loadingOverlay", "getLoadingOverlay()Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositePresenter.class, "webCheckoutView", "getWebCheckoutView()Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXInfositePresenter.class, "activityLoader", "getActivityLoader()Lcom/expedia/android/design/component/UDSFloatingLoader;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXInfositePresenter.class, "tripsFavouriteIcon", "getTripsFavouriteIcon()Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXInfositePresenter.class, "shareButton", "getShareButton()Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXInfositePresenter.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/viewmodel/LXInfositePresenterViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: activityLoader$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty activityLoader;

    @NotNull
    private C83961b compositeDisposable;

    /* renamed from: fullScreenGalleryWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty fullScreenGalleryWidget;

    /* renamed from: fullScreenMap$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty fullScreenMap;

    /* renamed from: infositeContentWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infositeContentWidget;

    @NotNull
    private NestedScrollView.InterfaceC3769d infositeScrollListener;

    @NotNull
    private final LXInfositePresenter$infositeToFullScreenGallery$1 infositeToFullScreenGallery;

    @NotNull
    private final LXInfositePresenter$infositeToFullScreenMap$1 infositeToFullScreenMap;

    @NotNull
    private final LXInfositePresenter$infositeToWebCheckout$1 infositeToWebCheckout;

    /* renamed from: loadingOverlay$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loadingOverlay;

    /* renamed from: loadingView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loadingView;

    /* renamed from: screenSizeY$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy screenSizeY;

    /* renamed from: selectButtonBottomPaddingPx$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy selectButtonBottomPaddingPx;

    /* renamed from: shareButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty shareButton;

    /* renamed from: stickySelectTicketButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty stickySelectTicketButton;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar;

    /* renamed from: tripsFavouriteIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty tripsFavouriteIcon;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* renamed from: webCheckoutView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty webCheckoutView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.expedia.lx.infosite.view.LXInfositePresenter$infositeToFullScreenGallery$1] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.expedia.lx.infosite.view.LXInfositePresenter$infositeToFullScreenMap$1] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.expedia.lx.infosite.view.LXInfositePresenter$infositeToWebCheckout$1] */
    public LXInfositePresenter(@NotNull final Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.toolbar = KotterKnifeKt.bindView(this, C16007R.id.lx_infosite_toolbar);
        this.loadingView = KotterKnifeKt.bindView(this, C16007R.id.infosite_loading_view);
        this.infositeContentWidget = KotterKnifeKt.bindView(this, C16007R.id.infosite_content_widget);
        this.stickySelectTicketButton = KotterKnifeKt.bindView(this, C16007R.id.infosite_select_ticket_button);
        this.fullScreenGalleryWidget = KotterKnifeKt.bindView(this, C16007R.id.full_screen_gallery_widget);
        this.fullScreenMap = KotterKnifeKt.bindView(this, C16007R.id.infosite_map_view);
        this.loadingOverlay = KotterKnifeKt.bindView(this, C16007R.id.infosite_loading_overlay);
        this.webCheckoutView = KotterKnifeKt.bindView(this, C16007R.id.infosite_web_checkout_view);
        this.activityLoader = KotterKnifeKt.bindView(this, C16007R.id.activity_details_progress_view);
        Delegates delegates = Delegates.f160366a;
        this.tripsFavouriteIcon = delegates.m123904a();
        this.shareButton = delegates.m123904a();
        this.screenSizeY = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.view.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(LXInfositePresenter.screenSizeY_delegate$lambda$0(context));
            }
        });
        this.selectButtonBottomPaddingPx = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.view.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(LXInfositePresenter.selectButtonBottomPaddingPx_delegate$lambda$1(this.f53239d));
            }
        });
        this.compositeDisposable = new C83961b();
        this.viewModel = new NotNullObservableProperty<LXInfositePresenterViewModel>() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$special$$inlined$notNullAndObservable$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXInfositePresenterViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final LXInfositePresenterViewModel lXInfositePresenterViewModel = newValue;
                lXInfositePresenterViewModel.getDependencySource().getAnimationAnimatorSource().setupLoadingAnimation(this.this$0.getLoadingView(), true);
                this.this$0.getInfositeContentWidget().setViewModel(lXInfositePresenterViewModel.getInfositeContentViewModel());
                this.this$0.getFullScreenGalleryWidget().setViewModel(lXInfositePresenterViewModel.getFullScreenGalleryViewModel());
                this.this$0.getFullScreenMap().setViewModel(lXInfositePresenterViewModel.getFullScreenMapViewModel());
                this.this$0.getWebCheckoutView().setViewModel(lXInfositePresenterViewModel.getWebCheckoutViewModel());
                C78332b<String> activityTitleStream = lXInfositePresenterViewModel.getActivityTitleStream();
                final LXInfositePresenter lXInfositePresenter = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = activityTitleStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        lXInfositePresenter.getToolbar().setToolbarTitle(str);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.getCompositeDisposable());
                C78332b<Unit> showInfositeContentStream = lXInfositePresenterViewModel.getShowInfositeContentStream();
                final LXInfositePresenter lXInfositePresenter2 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe2 = showInfositeContentStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXInfositePresenter2.prepareInfositeContent();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.this$0.getCompositeDisposable());
                C78332b<Unit> checkSelectTicketVisibilityStream = lXInfositePresenterViewModel.getCheckSelectTicketVisibilityStream();
                final LXInfositePresenter lXInfositePresenter3 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe3 = checkSelectTicketVisibilityStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        LXInfositePresenter lXInfositePresenter4 = lXInfositePresenter3;
                        lXInfositePresenter4.setStickySelectTicketVisibility(lXInfositePresenter4.getScreenBottomYPosition());
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.this$0.getCompositeDisposable());
                lXInfositePresenterViewModel.getShareViewModel().setupSubscribe();
                C78332b<TripsSaveItemVM> tripsFavoriteIconVisibilityObserver = lXInfositePresenterViewModel.getTripsFavoriteIconVisibilityObserver();
                final LXInfositePresenter lXInfositePresenter4 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe4 = tripsFavoriteIconVisibilityObserver.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(TripsSaveItemVM tripsSaveItemVM) {
                        lXInfositePresenter4.getTripsFavouriteIcon().setSaveItem(tripsSaveItemVM);
                        lXInfositePresenter4.getTripsFavouriteIcon().setVisibility(0);
                        TripsFavouriteIcon tripsFavouriteIcon = lXInfositePresenter4.getTripsFavouriteIcon();
                        final LXInfositePresenterViewModel lXInfositePresenterViewModel2 = lXInfositePresenterViewModel;
                        final LXInfositePresenter lXInfositePresenter5 = lXInfositePresenter4;
                        tripsFavouriteIcon.setShowSnackBar(new Function1<TripsViewData, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$4.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TripsViewData tripsViewData) {
                                invoke2(tripsViewData);
                                return Unit.f159932a;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TripsViewData tripsViewData) {
                                Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
                                lXInfositePresenterViewModel2.getTripsViewDataHandler().handle(lXInfositePresenter5, null, tripsViewData);
                            }
                        });
                        TripsFavouriteIcon tripsFavouriteIcon2 = lXInfositePresenter4.getTripsFavouriteIcon();
                        final LXInfositePresenter lXInfositePresenter6 = lXInfositePresenter4;
                        tripsFavouriteIcon2.setShowLoader(new Function1<Boolean, Unit>() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$4.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                invoke(bool.booleanValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(boolean z14) {
                                lXInfositePresenter6.getActivityLoader().setTranslationY(-lXInfositePresenter6.getStickySelectTicketButton().getHeight());
                                lXInfositePresenter6.getActivityLoader().setVisibility(z14 ? 0 : 8);
                            }
                        });
                        lXInfositePresenter4.getShareButton().setVisibility(0);
                        lXInfositePresenter4.getToolbar().getRightActionMenu().setVisibility(0);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, this.this$0.getCompositeDisposable());
                C78332b<Boolean> lxToolbarCloseBtn = lXInfositePresenterViewModel.getLxToolbarCloseBtn();
                final LXInfositePresenter lXInfositePresenter5 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe5 = lxToolbarCloseBtn.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$5
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        LXUtils lXUtils = LXUtils.INSTANCE;
                        UDSToolbar toolbar = lXInfositePresenter5.getToolbar();
                        Intrinsics.m123812g(bool);
                        lXUtils.showLXToolbarBtn(toolbar, bool.booleanValue());
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, this.this$0.getCompositeDisposable());
                if (lXInfositePresenterViewModel.shouldShowSeeTicketsCTAVariantEGTnL()) {
                    this.this$0.getStickySelectTicketButton().setTextFromStringResource(C10001R.string.lx_find_ticket);
                }
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeVisibility(lXInfositePresenterViewModel.getStickySelectTicketVisibilityStream(), this.this$0.getStickySelectTicketButton()), this.this$0.getCompositeDisposable());
                ViewOnClickExtensionsKt.subscribeOnClick(this.this$0.getStickySelectTicketButton(), lXInfositePresenterViewModel.getStickySelectTicketClickStream());
                C78332b<Unit> showFullScreenGalleryStream = lXInfositePresenterViewModel.getShowFullScreenGalleryStream();
                final LXInfositePresenter lXInfositePresenter6 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe6 = showFullScreenGalleryStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$6
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        LXInfositePresenter lXInfositePresenter7 = lXInfositePresenter6;
                        lXInfositePresenter7.show(lXInfositePresenter7.getFullScreenGalleryWidget());
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe6, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe6, this.this$0.getCompositeDisposable());
                C78332b<Unit> showFullScreenMapStream = lXInfositePresenterViewModel.getShowFullScreenMapStream();
                final LXInfositePresenter lXInfositePresenter7 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe7 = showFullScreenMapStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$7
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        LXInfositePresenter lXInfositePresenter8 = lXInfositePresenter7;
                        lXInfositePresenter8.show(lXInfositePresenter8.getFullScreenMap());
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe7, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe7, this.this$0.getCompositeDisposable());
                C78332b<String> showBexApiReviews = this.this$0.getInfositeContentWidget().getReviewWidget().getViewModel().getShowBexApiReviews();
                final Context context2 = context;
                InterfaceC83962c interfaceC83962cSubscribe8 = showBexApiReviews.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$8
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        LXNavigator navigator = lXInfositePresenterViewModel.getDependencySource().getNavigator();
                        Context context3 = context2;
                        Intrinsics.m123812g(str);
                        navigator.goToReviewsActivity(context3, str, "0");
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe8, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe8, this.this$0.getCompositeDisposable());
                this.this$0.setExpandableViewExpandStateListener();
                lXInfositePresenterViewModel.getInfositeContentViewModel().getStickySelectTicketVisibilityStream().subscribe(lXInfositePresenterViewModel.getStickySelectTicketVisibilityStream());
                C78332b<Unit> hideLoadingStream = lXInfositePresenterViewModel.getInfositeContentViewModel().getHideLoadingStream();
                final LXInfositePresenter lXInfositePresenter8 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe9 = hideLoadingStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$9
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXInfositePresenter8.getLoadingView().setVisibility(8);
                        lXInfositePresenter8.addShareButtonToToolbar();
                        lXInfositePresenter8.getToolbar().setDefaultStyle();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe9, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe9, this.this$0.getCompositeDisposable());
                C78332b<Unit> showNoInternetRetryDialogStream = lXInfositePresenterViewModel.getShowNoInternetRetryDialogStream();
                final Context context3 = context;
                final LXInfositePresenter lXInfositePresenter9 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe10 = showNoInternetRetryDialogStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$10
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) throws Resources.NotFoundException {
                        DialogFactory.INSTANCE.showNoInternetRetryDialog(context3, lXInfositePresenter9.retryFunction(), lXInfositePresenter9.cancelFunction());
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe10, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe10, this.this$0.getCompositeDisposable());
                C78332b<Unit> closeWebCheckoutViewStream = lXInfositePresenterViewModel.getCloseWebCheckoutViewStream();
                final LXInfositePresenter lXInfositePresenter10 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe11 = closeWebCheckoutViewStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$11
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXInfositePresenter10.getWebCheckoutView().clearHistory();
                        lXInfositePresenter10.getWebCheckoutView().getViewModel().postUrl(lXInfositePresenterViewModel.getClearWebUrl());
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe11, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe11, this.this$0.getCompositeDisposable());
                C78332b<Unit> backClickStream = lXInfositePresenterViewModel.getBackClickStream();
                final LXInfositePresenter lXInfositePresenter11 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe12 = backClickStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$12
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXInfositePresenter11.back();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe12, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe12, this.this$0.getCompositeDisposable());
                C78332b<Unit> blankViewStream = lXInfositePresenterViewModel.getBlankViewStream();
                final LXInfositePresenter lXInfositePresenter12 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe13 = blankViewStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$13
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        if (ViewExtensionsKt.isVisible(lXInfositePresenter12.getWebCheckoutView())) {
                            super/*com.expedia.bookings.androidcommon.presenter.Presenter*/.back();
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe13, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe13, this.this$0.getCompositeDisposable());
                this.this$0.getLoadingOverlay().setProgressBarBackground(lXInfositePresenterViewModel.getLoadingOverlayBackgroundColor());
                this.this$0.getLoadingOverlay().getProgressIndicatorLayout().setVisibility(0);
                C78332b<Boolean> createTripLoadingVisibilityStream = lXInfositePresenterViewModel.getInfositeContentViewModel().getLxDetailsManager().getCreateTripLoadingVisibilityStream();
                final LXInfositePresenter lXInfositePresenter13 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe14 = createTripLoadingVisibilityStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$14
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        lXInfositePresenter13.getLoadingOverlay().setVisibility(bool.booleanValue() ? 0 : 8);
                        lXInfositePresenter13.getToolbar().setVisibility(bool.booleanValue() ? 8 : 0);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe14, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe14, this.this$0.getCompositeDisposable());
                C78332b<Pair<ApiError, String>> displayErrorAlertDialog = lXInfositePresenterViewModel.getInfositeContentViewModel().getLxDetailsManager().getDisplayErrorAlertDialog();
                final Context context4 = context;
                InterfaceC83962c interfaceC83962cSubscribe15 = displayErrorAlertDialog.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$15

                    /* compiled from: LXInfositePresenter.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[ApiError.Code.values().length];
                            try {
                                iArr[ApiError.Code.PRICE_CHANGE.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[ApiError.Code.UNKNOWN_ERROR.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[ApiError.Code.LIMITED_INVENTORY.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // zs3.InterfaceC88517g
                    public final void accept(Pair<? extends ApiError, String> pair) {
                        ApiError apiErrorM122967a = pair.m122967a();
                        String strM122968b = pair.m122968b();
                        ApiError.Code errorCode = apiErrorM122967a.getErrorCode();
                        int i14 = errorCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[errorCode.ordinal()];
                        Function0<Unit> function0HideCreateTripLoading = i14 != 1 ? (i14 == 2 || i14 == 3) ? lXInfositePresenterViewModel.getInfositeContentViewModel().getLxDetailsManager().hideCreateTripLoading() : null : lXInfositePresenterViewModel.getInfositeContentViewModel().getLxDetailsManager().continueToCheckout();
                        if (function0HideCreateTripLoading != null) {
                            DialogFactory.INSTANCE.createErrorDialog(context4, function0HideCreateTripLoading, strM122968b).show();
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe15, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe15, this.this$0.getCompositeDisposable());
                C78332b<Unit> prepareWebCKOLoadingOverlayStream = lXInfositePresenterViewModel.getPrepareWebCKOLoadingOverlayStream();
                final LXInfositePresenter lXInfositePresenter14 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe16 = prepareWebCKOLoadingOverlayStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$16
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXInfositePresenter14.getWebCheckoutView().getLoadingOverlay().getLoadingText().setText(lXInfositePresenterViewModel.getLoadingCheckoutString());
                        lXInfositePresenter14.getWebCheckoutView().getLoadingOverlay().getLoadingText().setContentDescription(lXInfositePresenterViewModel.getLoadingCheckoutString());
                        lXInfositePresenter14.getWebCheckoutView().getLoadingOverlay().setLoadingOverlayBackground(lXInfositePresenterViewModel.getWebCKOLoadingOverlayBackgroundColor());
                        lXInfositePresenterViewModel.getInfositeContentViewModel().getLxDetailsManager().getCreateTripLoadingVisibilityStream().onNext(Boolean.TRUE);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe16, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe16, this.this$0.getCompositeDisposable());
                C78332b<Unit> showWebCheckoutView = lXInfositePresenterViewModel.getInfositeContentViewModel().getLxDetailsManager().getShowWebCheckoutView();
                final LXInfositePresenter lXInfositePresenter15 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe17 = showWebCheckoutView.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$17
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        LXInfositePresenter lXInfositePresenter16 = lXInfositePresenter15;
                        lXInfositePresenter16.show(lXInfositePresenter16.getWebCheckoutView());
                        final LXInfositePresenter lXInfositePresenter17 = lXInfositePresenter15;
                        lXInfositePresenter17.postDelayed(new Runnable() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$17.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                AccessibilityUtil.INSTANCE.setFocusForView(lXInfositePresenter17.getWebCheckoutView().getLoadingOverlay().getLoadingText());
                            }
                        }, 500L);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe17, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe17, this.this$0.getCompositeDisposable());
                C78332b<String> confirmationTripIdObservable = lXInfositePresenterViewModel.getWebCheckoutViewModel().getConfirmationTripIdObservable();
                final Context context5 = context;
                InterfaceC83962c interfaceC83962cSubscribe18 = confirmationTripIdObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$18
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        LXNavigator navigator = lXInfositePresenterViewModel.getDependencySource().getNavigator();
                        Context context6 = context5;
                        Intrinsics.m123812g(str);
                        LXNavigator.DefaultImpls.goToLXConfirmation$default(navigator, context6, str, null, 0, 12, null);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe18, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe18, this.this$0.getCompositeDisposable());
                C78332b<LXInfositeParcelableParams> searchParamStream = lXInfositePresenterViewModel.getSearchParamStream();
                final LXInfositePresenter lXInfositePresenter16 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe19 = searchParamStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel$2$19
                    @Override // zs3.InterfaceC88517g
                    public final void accept(LXInfositeParcelableParams lXInfositeParcelableParams) {
                        lXInfositePresenter16.getInfositeContentWidget().getViewModel().getSearchParamStream().onNext(lXInfositeParcelableParams);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe19, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe19, this.this$0.getCompositeDisposable());
                if (context instanceof InterfaceC4149x) {
                    AbstractC4088e0<Event<TripsAction>> navigateToTrips = lXInfositePresenterViewModel.getNavigateToTrips();
                    final Context context6 = context;
                    navigateToTrips.m18669j((InterfaceC4149x) context6, new InterfaceC4106k0() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$viewModel_delegate$lambda$3$$inlined$observeEvent$1
                        @Override // androidx.view.InterfaceC4106k0
                        public final void onChanged(Event<? extends T> event) {
                            Intrinsics.checkNotNullParameter(event, "event");
                            T contentIfNotHandled = event.getContentIfNotHandled();
                            if (contentIfNotHandled != null) {
                                TripsAction tripsAction = (TripsAction) contentIfNotHandled;
                                if (context6 instanceof Activity) {
                                    lXInfositePresenterViewModel.getTripsNavUtils().launchTripsInModalScreen((Activity) context6, tripsAction);
                                }
                            }
                        }
                    });
                }
            }
        };
        this.infositeScrollListener = new NestedScrollView.InterfaceC3769d() { // from class: com.expedia.lx.infosite.view.l
            @Override // androidx.core.widget.NestedScrollView.InterfaceC3769d
            /* renamed from: a */
            public final void mo15991a(NestedScrollView nestedScrollView, int i14, int i15, int i16, int i17) {
                LXInfositePresenter.infositeScrollListener$lambda$5(this.f53240a, nestedScrollView, i14, i15, i16, i17);
            }
        };
        final Class<LXInfositeContentWidget> cls = LXInfositeContentWidget.class;
        final Class<FullScreenGalleryWidget> cls2 = FullScreenGalleryWidget.class;
        this.infositeToFullScreenGallery = new ScaleTransition(cls, cls2) { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$infositeToFullScreenGallery$1
            @Override // com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition, com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                if (forward) {
                    this.this$0.getToolbar().setVisibility(8);
                    this.this$0.getStickySelectTicketButton().setVisibility(8);
                }
            }

            @Override // com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition, com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void startTransition(boolean forward) {
                super.startTransition(forward);
                if (forward) {
                    return;
                }
                this.this$0.getToolbar().setVisibility(0);
                this.this$0.getStickySelectTicketButton().setVisibility(0);
                ViewExtensionsKt.setFocusForView(this.this$0.getInfositeContentWidget().getInfositeGalleryContainer());
            }

            @Override // com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition, com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void updateTransition(float f14, boolean forward) {
                super.updateTransition(f14, forward);
                float f15 = 1 - f14;
                if (forward) {
                    this.this$0.getToolbar().setAlpha(f15);
                    this.this$0.getStickySelectTicketButton().setAlpha(f15);
                } else {
                    this.this$0.getToolbar().setAlpha(f14);
                    this.this$0.getStickySelectTicketButton().setAlpha(f14);
                }
            }
        };
        final Class<LXMapView> cls3 = LXMapView.class;
        this.infositeToFullScreenMap = new ScaleTransition(cls, cls3) { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$infositeToFullScreenMap$1
            @Override // com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition, com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                if (forward) {
                    this.this$0.getToolbar().setVisibility(8);
                    this.this$0.getStickySelectTicketButton().setVisibility(8);
                    this.this$0.getViewModel().trackLXFullScreenMapDisplayed();
                }
            }

            @Override // com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition, com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void startTransition(boolean forward) {
                super.startTransition(forward);
                if (forward) {
                    return;
                }
                this.this$0.getToolbar().setVisibility(0);
                this.this$0.getViewModel().getCheckSelectTicketVisibilityStream().onNext(Unit.f159932a);
            }

            @Override // com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition, com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void updateTransition(float f14, boolean forward) {
                super.updateTransition(f14, forward);
                float f15 = 1 - f14;
                if (forward) {
                    this.this$0.getToolbar().setAlpha(f15);
                    this.this$0.getStickySelectTicketButton().setAlpha(f15);
                } else {
                    this.this$0.getToolbar().setAlpha(f14);
                    this.this$0.getStickySelectTicketButton().setAlpha(f14);
                }
            }
        };
        final Class<WebCheckoutView> cls4 = WebCheckoutView.class;
        this.infositeToWebCheckout = new VisibilityTransition(cls, cls4) { // from class: com.expedia.lx.infosite.view.LXInfositePresenter$infositeToWebCheckout$1
            @Override // com.expedia.bookings.androidcommon.presenter.transition.VisibilityTransition, com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                this.this$0.getToolbar().setVisibility(forward ? 8 : 0);
                this.this$0.getInfositeContentWidget().setVisibility(forward ? 8 : 0);
                this.this$0.getWebCheckoutView().setVisibility(forward ? 0 : 8);
                if (forward) {
                    return;
                }
                this.this$0.getViewModel().trackAppLXAATestInfosite();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addShareButtonToToolbar() {
        getShareButton().setViewModel(getViewModel().getShareViewModel());
        getShareButton().subscribeShareButtonDescription(getViewModel().getShareViewModel().getShareButtonDescriptionObservable());
        getShareButton().setColorFilter(getToolbar().getIconColorFilter());
        getToolbar().getRightActionMenu().addView(getShareButton());
        getToolbar().getRightActionMenu().addView(getTripsFavouriteIcon());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Function0<Unit> cancelFunction() {
        return new Function0() { // from class: com.expedia.lx.infosite.view.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositePresenter.cancelFunction$lambda$7(this.f53237d);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit cancelFunction$lambda$7(LXInfositePresenter lXInfositePresenter) {
        lXInfositePresenter.back();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getScreenBottomYPosition() {
        return getInfositeContentWidget().getScrollY() + getScreenSizeY();
    }

    private final int getScreenSizeY() {
        return ((Number) this.screenSizeY.getValue()).intValue();
    }

    private final int getSelectButtonBottomPaddingPx() {
        return ((Number) this.selectButtonBottomPaddingPx.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GrowthShareButton getShareButton() {
        return (GrowthShareButton) this.shareButton.getValue(this, $$delegatedProperties[10]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TripsFavouriteIcon getTripsFavouriteIcon() {
        return (TripsFavouriteIcon) this.tripsFavouriteIcon.getValue(this, $$delegatedProperties[9]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void infositeScrollListener$lambda$5(LXInfositePresenter lXInfositePresenter, NestedScrollView nestedScrollView, int i14, int i15, int i16, int i17) {
        Intrinsics.checkNotNullParameter(nestedScrollView, "<unused var>");
        lXInfositePresenter.setStickySelectTicketVisibility(i15 + lXInfositePresenter.getScreenSizeY());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareInfositeContent() {
        getInfositeContentWidget().setVisibility(0);
        AccessibilityUtil.setFocusToToolbarNavigationIcon(getToolbar());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Function0<Unit> retryFunction() {
        return new Function0() { // from class: com.expedia.lx.infosite.view.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositePresenter.retryFunction$lambda$6(this.f53241d);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit retryFunction$lambda$6(LXInfositePresenter lXInfositePresenter) {
        C78332b<Unit> performCreateTrip = lXInfositePresenter.getViewModel().getWebCheckoutViewModel().getLxCreateTripViewModel().getPerformCreateTrip();
        Unit unit = Unit.f159932a;
        performCreateTrip.onNext(unit);
        lXInfositePresenter.getViewModel().getWebCheckoutViewModel().getLxCreateTripViewModel().getPerformCreateTripV1().onNext(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int screenSizeY_delegate$lambda$0(Context context) {
        return DeviceUtils.getScreenSize(context).y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scrollToExpandableViewBottom(LXExpandableInfoWidget expandableView) {
        if (getScreenBottomYPosition() < expandableView.getBottom()) {
            int bottom = expandableView.getBottom() - getScreenBottomYPosition();
            if (getStickySelectTicketButton().getVisibility() == 0) {
                bottom += getStickySelectTicketButton().getHeight() + getSelectButtonBottomPaddingPx();
            }
            getInfositeContentWidget().smoothScrollBy(0, bottom);
        }
        setStickySelectTicketVisibility(getScreenBottomYPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int selectButtonBottomPaddingPx_delegate$lambda$1(LXInfositePresenter lXInfositePresenter) {
        return lXInfositePresenter.getResources().getDimensionPixelSize(C18515R.dimen.sizing__3x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setExpandableViewExpandStateListener() {
        InterfaceC83962c interfaceC83962cSubscribe = getViewModel().getInfositeContentViewModel().getInclusionsWidgetViewModel().getExpandViewClickStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter.setExpandableViewExpandStateListener.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXInfositePresenter lXInfositePresenter = LXInfositePresenter.this;
                lXInfositePresenter.scrollToExpandableViewBottom(lXInfositePresenter.getInfositeContentWidget().getInclusionsWidget());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = getViewModel().getInfositeContentViewModel().getExclusionsWidgetViewModel().getExpandViewClickStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter.setExpandableViewExpandStateListener.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXInfositePresenter lXInfositePresenter = LXInfositePresenter.this;
                lXInfositePresenter.scrollToExpandableViewBottom(lXInfositePresenter.getInfositeContentWidget().getExclusionsWidget());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe3 = getViewModel().getInfositeContentViewModel().getKnowBeforeBookWidgetViewModel().getExpandViewClickStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositePresenter.setExpandableViewExpandStateListener.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXInfositePresenter lXInfositePresenter = LXInfositePresenter.this;
                lXInfositePresenter.scrollToExpandableViewBottom(lXInfositePresenter.getInfositeContentWidget().getKnowBeforeBookWidget());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.compositeDisposable);
    }

    private final void setShareButton(GrowthShareButton growthShareButton) {
        this.shareButton.setValue(this, $$delegatedProperties[10], growthShareButton);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStickySelectTicketVisibility(int screenBottomY) {
        if (!getViewModel().getHasActivityOffers() || getViewModel().getShouldShowDateRange()) {
            return;
        }
        getInfositeContentWidget().isDateRangeWidgetInitialized();
        getViewModel().getStickySelectTicketVisibilityStream().onNext(Boolean.valueOf(screenBottomY < getInfositeContentWidget().getDateRangeWidget().getTop()));
    }

    private final void setTripsFavouriteIcon(TripsFavouriteIcon tripsFavouriteIcon) {
        this.tripsFavouriteIcon.setValue(this, $$delegatedProperties[9], tripsFavouriteIcon);
    }

    private final void setupToolbar() {
        View viewInflate = View.inflate(getContext(), C10001R.layout.trips_favourite_icon, null);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.trips.TripsFavouriteIcon");
        setTripsFavouriteIcon((TripsFavouriteIcon) viewInflate);
        View viewInflate2 = View.inflate(getContext(), C10001R.layout.growth_share_button, null);
        Intrinsics.m123813h(viewInflate2, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.socialshare.GrowthShareButton");
        setShareButton((GrowthShareButton) viewInflate2);
        getToolbar().setDefaultStyle();
        addView(C10637Ui.setUpStatusBar(getContext(), getToolbar(), null));
        getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.lx.infosite.view.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LXInfositePresenter.setupToolbar$lambda$4(this.f53236d, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupToolbar$lambda$4(LXInfositePresenter lXInfositePresenter, View view) {
        Context context = lXInfositePresenter.getContext();
        ComponentActivity componentActivity = context instanceof ComponentActivity ? (ComponentActivity) context : null;
        if (componentActivity != null) {
            componentActivity.onBackPressed();
        }
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter
    public boolean back() {
        String currentState = getCurrentState();
        if (Intrinsics.m123810e(currentState, WebCheckoutView.class.getName())) {
            getWebCheckoutView().back();
            return true;
        }
        if (Intrinsics.m123810e(currentState, LXMapView.class.getName())) {
            getViewModel().trackLinkLXMapClose();
            return super.back();
        }
        if (Intrinsics.m123810e(currentState, FullScreenGalleryWidget.class.getName())) {
            getFullScreenGalleryWidget().getRecyclerGallery().scrollToPosition(0);
            return super.back();
        }
        if (getLoadingOverlay().getVisibility() != 0) {
            return super.back();
        }
        getViewModel().getWebCheckoutViewModel().getLxCreateTripViewModel().cancelCreateTripCall();
        getLoadingOverlay().setVisibility(8);
        return true;
    }

    public final void cleanUp() {
        getInfositeContentWidget().cleanUp();
        getWebCheckoutView().onDestroy();
        this.compositeDisposable.m264282e();
    }

    @NotNull
    public final UDSFloatingLoader getActivityLoader() {
        return (UDSFloatingLoader) this.activityLoader.getValue(this, $$delegatedProperties[8]);
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final FullScreenGalleryWidget getFullScreenGalleryWidget() {
        return (FullScreenGalleryWidget) this.fullScreenGalleryWidget.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final LXMapView getFullScreenMap() {
        return (LXMapView) this.fullScreenMap.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final LXInfositeContentWidget getInfositeContentWidget() {
        return (LXInfositeContentWidget) this.infositeContentWidget.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final LoadingOverlayWidget getLoadingOverlay() {
        return (LoadingOverlayWidget) this.loadingOverlay.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final LinearLayout getLoadingView() {
        return (LinearLayout) this.loadingView.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final UDSButton getStickySelectTicketButton() {
        return (UDSButton) this.stickySelectTicketButton.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final UDSToolbar getToolbar() {
        return (UDSToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final LXInfositePresenterViewModel getViewModel() {
        return (LXInfositePresenterViewModel) this.viewModel.getValue(this, $$delegatedProperties[11]);
    }

    @NotNull
    public final WebCheckoutView getWebCheckoutView() {
        return (WebCheckoutView) this.webCheckoutView.getValue(this, $$delegatedProperties[7]);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        show(getInfositeContentWidget());
        addTransition(this.infositeToFullScreenGallery);
        addTransition(this.infositeToFullScreenMap);
        addTransition(this.infositeToWebCheckout);
        setupToolbar();
        getFullScreenGalleryWidget().getRecyclerGallery().setCanA11yScroll(true);
        getInfositeContentWidget().setOnScrollChangeListener(this.infositeScrollListener);
    }

    public final void setCompositeDisposable(@NotNull C83961b c83961b) {
        Intrinsics.checkNotNullParameter(c83961b, "<set-?>");
        this.compositeDisposable = c83961b;
    }

    public final void setViewModel(@NotNull LXInfositePresenterViewModel lXInfositePresenterViewModel) {
        Intrinsics.checkNotNullParameter(lXInfositePresenterViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[11], lXInfositePresenterViewModel);
    }
}
