package com.expedia.hotels.infosite.details.toolbar;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.view.AbstractC4088e0;
import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4149x;
import com.expedia.account.C9510R;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ToolbarExtentionsKt;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareButton;
import com.expedia.bookings.androidcommon.trips.TripsFavouriteIcon;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.graphics.ArrowXDrawable;
import com.expedia.bookings.utils.graphics.ArrowXDrawableUtil;
import com.expedia.bookings.widget.FavoriteIcon;
import com.expedia.hotels.C15181R;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18515R;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import vt3.C78331a;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: HotelDetailsToolbar.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R0\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\f0\f0\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR0\u0010\u001e\u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u001d0\u001d0\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR+\u0010)\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R$\u00108\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006A"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/toolbar/HotelDetailsToolbar;", "Lcom/expedia/android/design/component/UDSToolbar;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onDetachedFromWindow", "()V", "onDestroy", "", "isFavoriteEnabled", "addShareButtonToToolbar", "(Z)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lvt3/b;", "kotlin.jvm.PlatformType", "showLoaderSubject", "Lvt3/b;", "getShowLoaderSubject", "()Lvt3/b;", "setShowLoaderSubject", "(Lvt3/b;)V", "Lkb2/k2;", "showSnackBarSubject", "getShowSnackBarSubject", "setShowSnackBarSubject", "Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", "<set-?>", "viewmodel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewmodel", "()Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", "setViewmodel", "(Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;)V", "viewmodel", "Landroid/widget/LinearLayout;", "toolbarMenu", "Landroid/widget/LinearLayout;", "getToolbarMenu", "()Landroid/widget/LinearLayout;", "setToolbarMenu", "(Landroid/widget/LinearLayout;)V", "Lcom/expedia/bookings/widget/FavoriteIcon;", "favoriteIcon", "Lcom/expedia/bookings/widget/FavoriteIcon;", "Landroid/view/MenuItem;", "favoriteMenuItem", "Landroid/view/MenuItem;", "Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;", "tripsFavouriteIcon", "Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;", "getTripsFavouriteIcon", "()Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;", "setTripsFavouriteIcon", "(Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;)V", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;", "shareButton", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SuppressLint({"ClickableViewAccessibility"})
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelDetailsToolbar extends UDSToolbar {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(HotelDetailsToolbar.class, "viewmodel", "getViewmodel()Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;
    private FavoriteIcon favoriteIcon;
    private MenuItem favoriteMenuItem;
    private GrowthShareButton shareButton;

    @NotNull
    private C78332b<Boolean> showLoaderSubject;

    @NotNull
    private C78332b<TripsViewData> showSnackBarSubject;
    private LinearLayout toolbarMenu;
    private TripsFavouriteIcon tripsFavouriteIcon;

    /* renamed from: viewmodel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewmodel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelDetailsToolbar(@NotNull final Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.compositeDisposable = new C83961b();
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.showLoaderSubject = c78332bM246056c;
        C78332b<TripsViewData> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.showSnackBarSubject = c78332bM246056c2;
        this.viewmodel = new NotNullObservableProperty<HotelInfoToolbarViewModel>() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsToolbar$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(HotelInfoToolbarViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final HotelInfoToolbarViewModel hotelInfoToolbarViewModel = newValue;
                C78332b<String> titleObservable = hotelInfoToolbarViewModel.getTitleObservable();
                final HotelDetailsToolbar hotelDetailsToolbar = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = titleObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsToolbar$viewmodel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        hotelDetailsToolbar.setToolbarTitle(str);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.getCompositeDisposable());
                C78331a<TripsSaveItemVM> tripsFavoriteIconVisibilityObserver = hotelInfoToolbarViewModel.getTripsFavoriteIconVisibilityObserver();
                final HotelDetailsToolbar hotelDetailsToolbar2 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe2 = tripsFavoriteIconVisibilityObserver.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsToolbar$viewmodel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(TripsSaveItemVM tripsSaveItemVM) {
                        TripsFavouriteIcon tripsFavouriteIcon = hotelDetailsToolbar2.getTripsFavouriteIcon();
                        if (tripsFavouriteIcon != null) {
                            final HotelDetailsToolbar hotelDetailsToolbar3 = hotelDetailsToolbar2;
                            tripsFavouriteIcon.setPageName("LODGING_PDP");
                            tripsFavouriteIcon.setSaveItem(tripsSaveItemVM);
                            tripsFavouriteIcon.setVisibility(0);
                            tripsFavouriteIcon.setShowSnackBar(new Function1<TripsViewData, Unit>() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsToolbar$viewmodel$2$2$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(TripsViewData tripsViewData) {
                                    invoke2(tripsViewData);
                                    return Unit.f159932a;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(TripsViewData tripsViewData) {
                                    Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
                                    hotelDetailsToolbar3.getShowSnackBarSubject().onNext(tripsViewData);
                                }
                            });
                            tripsFavouriteIcon.setShowLoader(new Function1<Boolean, Unit>() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsToolbar$viewmodel$2$2$1$2
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                    invoke(bool.booleanValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(boolean z14) {
                                    hotelDetailsToolbar3.getShowLoaderSubject().onNext(Boolean.valueOf(z14));
                                }
                            });
                        }
                        GrowthShareButton growthShareButton = hotelDetailsToolbar2.shareButton;
                        if (growthShareButton != null) {
                            growthShareButton.setVisibility(0);
                        }
                        LinearLayout toolbarMenu = hotelDetailsToolbar2.getToolbarMenu();
                        if (toolbarMenu != null) {
                            toolbarMenu.setVisibility(0);
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.this$0.getCompositeDisposable());
                final FavoriteIcon favoriteIcon = this.this$0.favoriteIcon;
                if (favoriteIcon != null) {
                    C78331a<Pair<Boolean, String>> hotelFavoriteIconVisibilityObserver = hotelInfoToolbarViewModel.getHotelFavoriteIconVisibilityObserver();
                    final HotelDetailsToolbar hotelDetailsToolbar3 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe3 = hotelFavoriteIconVisibilityObserver.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsToolbar$viewmodel$2$3$1
                        @Override // zs3.InterfaceC88517g
                        public final void accept(Pair<Boolean, String> pair) {
                            MenuItem menuItem = hotelDetailsToolbar3.favoriteMenuItem;
                            if (menuItem != null) {
                                menuItem.setVisible(pair.m122970e().booleanValue());
                            }
                            favoriteIcon.setContentDescription(pair.m122971f());
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.this$0.getCompositeDisposable());
                    InterfaceC83962c interfaceC83962cSubscribe4 = hotelInfoToolbarViewModel.getHotelFavoriteStateSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsToolbar$viewmodel$2$3$2
                        @Override // zs3.InterfaceC88517g
                        public final void accept(Boolean bool) {
                            FavoriteIcon favoriteIcon2 = favoriteIcon;
                            Intrinsics.m123812g(bool);
                            favoriteIcon2.updateFavoriteBackground(bool.booleanValue());
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, this.this$0.getCompositeDisposable());
                    favoriteIcon.setOnTouchListener(new View.OnTouchListener() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsToolbar$viewmodel$2$3$3
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            if (motionEvent.getAction() != 0 || favoriteIcon.isAnimatingIcon()) {
                                return true;
                            }
                            favoriteIcon.toggleFavoriteBackground();
                            hotelInfoToolbarViewModel.getFavoriteClickObserver().onNext(Unit.f159932a);
                            return true;
                        }
                    });
                    InterfaceC83962c interfaceC83962cSubscribe5 = hotelInfoToolbarViewModel.getSaveItemToTripFavouriteToggleSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsToolbar$viewmodel$2$3$4
                        @Override // zs3.InterfaceC88517g
                        public final void accept(Boolean bool) {
                            if (bool.booleanValue()) {
                                favoriteIcon.updateFavoriteBackground(!r0.getIsFavorite());
                            }
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, this.this$0.getCompositeDisposable());
                }
                Object obj = context;
                InterfaceC4149x interfaceC4149x = obj instanceof InterfaceC4149x ? (InterfaceC4149x) obj : null;
                if (interfaceC4149x != null) {
                    AbstractC4088e0<Event<TripsAction>> navigateToTrips = hotelInfoToolbarViewModel.getNavigateToTrips();
                    final Context context2 = context;
                    navigateToTrips.m18669j(interfaceC4149x, new InterfaceC4106k0() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsToolbar$viewmodel_delegate$lambda$4$lambda$3$$inlined$observeEvent$1
                        @Override // androidx.view.InterfaceC4106k0
                        public final void onChanged(Event<? extends T> event) {
                            Intrinsics.checkNotNullParameter(event, "event");
                            T contentIfNotHandled = event.getContentIfNotHandled();
                            if (contentIfNotHandled != null) {
                                TripsAction tripsAction = (TripsAction) contentIfNotHandled;
                                Context context3 = context2;
                                Activity activity = context3 instanceof Activity ? (Activity) context3 : null;
                                if (activity == null || Intrinsics.m123810e(tripsAction, TripsAction.ReturnToTripsHomeScreenAction.INSTANCE)) {
                                    return;
                                }
                                hotelInfoToolbarViewModel.getTripsNavUtils().launchTripsInModalScreen(activity, tripsAction);
                            }
                        }
                    });
                }
            }
        };
        this.toolbarMenu = (LinearLayout) findViewById(C9671R.id.uds_toolbar_right_menu_action);
        inflateMenu(C10001R.menu.favorite_menu);
        MenuItem menuItemFindItem = getMenu().findItem(C10001R.id.menu_uds_favorite);
        View viewInflate = View.inflate(context, C15181R.layout.favorite_icon, null);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.bookings.widget.FavoriteIcon");
        menuItemFindItem.setActionView((FavoriteIcon) viewInflate);
        View actionView = menuItemFindItem.getActionView();
        Intrinsics.m123813h(actionView, "null cannot be cast to non-null type com.expedia.bookings.widget.FavoriteIcon");
        this.favoriteIcon = (FavoriteIcon) actionView;
        this.favoriteMenuItem = menuItemFindItem;
        View viewInflate2 = View.inflate(context, C10001R.layout.trips_favourite_icon, null);
        Intrinsics.m123813h(viewInflate2, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.trips.TripsFavouriteIcon");
        this.tripsFavouriteIcon = (TripsFavouriteIcon) viewInflate2;
        View viewInflate3 = View.inflate(context, C10001R.layout.growth_share_button, null);
        Intrinsics.m123813h(viewInflate3, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.socialshare.GrowthShareButton");
        this.shareButton = (GrowthShareButton) viewInflate3;
        ArrowXDrawable navigationIconDrawable = ArrowXDrawableUtil.getNavigationIconDrawable(getContext(), ArrowXDrawableUtil.ArrowDrawableType.BACK);
        navigationIconDrawable.setColorFilter(new PorterDuffColorFilter(C0149a.getColor(context, C18515R.color.field__default__label__text_color), PorterDuff.Mode.SRC_IN));
        setNavIcon(navigationIconDrawable);
        setNavIconContentDescription(context.getString(C9510R.string.acct__Toolbar_nav_back_icon_cont_desc));
    }

    @SuppressLint({"InflateParams"})
    public final void addShareButtonToToolbar(boolean isFavoriteEnabled) {
        if (isFavoriteEnabled) {
            GrowthShareButton growthShareButton = this.shareButton;
            if (growthShareButton != null) {
                growthShareButton.setViewModel(getViewmodel().getShareViewModel());
                growthShareButton.subscribeShareButtonDescription(getViewmodel().getShareViewModel().getShareButtonDescriptionObservable());
                growthShareButton.setColorFilter(getIconColorFilter());
                LinearLayout linearLayout = this.toolbarMenu;
                if (linearLayout != null) {
                    linearLayout.addView(growthShareButton);
                }
                LinearLayout linearLayout2 = this.toolbarMenu;
                if (linearLayout2 != null) {
                    linearLayout2.addView(this.tripsFavouriteIcon);
                }
            }
        } else {
            this.shareButton = ToolbarExtentionsKt.addShareButtonToMenu(this, getViewmodel().getShareViewModel());
        }
        setDefaultStyle();
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final C78332b<Boolean> getShowLoaderSubject() {
        return this.showLoaderSubject;
    }

    @NotNull
    public final C78332b<TripsViewData> getShowSnackBarSubject() {
        return this.showSnackBarSubject;
    }

    public final LinearLayout getToolbarMenu() {
        return this.toolbarMenu;
    }

    public final TripsFavouriteIcon getTripsFavouriteIcon() {
        return this.tripsFavouriteIcon;
    }

    @NotNull
    public final HotelInfoToolbarViewModel getViewmodel() {
        return (HotelInfoToolbarViewModel) this.viewmodel.getValue(this, $$delegatedProperties[0]);
    }

    public final void onDestroy() {
        this.toolbarMenu = null;
        FavoriteIcon favoriteIcon = this.favoriteIcon;
        if (favoriteIcon != null) {
            favoriteIcon.setOnTouchListener(null);
            this.favoriteIcon = null;
        }
        this.favoriteMenuItem = null;
        this.tripsFavouriteIcon = null;
        this.shareButton = null;
        this.compositeDisposable.dispose();
        getViewmodel().onDestroy();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        onDestroy();
        super.onDetachedFromWindow();
    }

    public final void setShowLoaderSubject(@NotNull C78332b<Boolean> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.showLoaderSubject = c78332b;
    }

    public final void setShowSnackBarSubject(@NotNull C78332b<TripsViewData> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.showSnackBarSubject = c78332b;
    }

    public final void setToolbarMenu(LinearLayout linearLayout) {
        this.toolbarMenu = linearLayout;
    }

    public final void setTripsFavouriteIcon(TripsFavouriteIcon tripsFavouriteIcon) {
        this.tripsFavouriteIcon = tripsFavouriteIcon;
    }

    public final void setViewmodel(@NotNull HotelInfoToolbarViewModel hotelInfoToolbarViewModel) {
        Intrinsics.checkNotNullParameter(hotelInfoToolbarViewModel, "<set-?>");
        this.viewmodel.setValue(this, $$delegatedProperties[0], hotelInfoToolbarViewModel);
    }
}
