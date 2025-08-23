package com.expedia.bookings.androidcommon.search;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import androidx.appcompat.C1533R;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.core.widget.NestedScrollView;
import androidx.view.C1525t;
import androidx.view.ComponentActivity;
import com.expedia.android.design.component.UDSBanner;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.animation.transition.TransitionElement;
import com.expedia.bookings.androidcommon.calendar.CalendarWidgetV2;
import com.expedia.bookings.androidcommon.presenter.Presenter;
import com.expedia.bookings.androidcommon.search.suggestion.SearchSuggestionPresenter;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.graphics.ArrowXDrawable;
import com.expedia.bookings.utils.graphics.ArrowXDrawableUtil;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: BaseSearchPresenter.kt */
@Metadata(m122959d1 = {"\u0000Ã\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001|\b'\u0018\u00002\u00020\u0001:\u0004\u0088\u0001\u0089\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u000eJ\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0012J\u001d\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u000eJ\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u0012J\u000f\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u000eJ\u000f\u0010 \u001a\u00020\nH&¢\u0006\u0004\b \u0010\u000eJ\u000f\u0010\"\u001a\u00020!H&¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u001b\u001a\u00020\u000fH&¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u000fH&¢\u0006\u0004\b'\u0010(R\u001a\u0010*\u001a\u00020)8\u0004X\u0084D¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020.8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b;\u0010<R\u001b\u0010@\u001a\u0002098FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u00100\u001a\u0004\b?\u0010<R\u001b\u0010E\u001a\u00020A8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u00100\u001a\u0004\bC\u0010DR\u001b\u0010J\u001a\u00020F8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u00100\u001a\u0004\bH\u0010IR\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001b\u0010V\u001a\u00020R8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bS\u00100\u001a\u0004\bT\u0010UR%\u0010Y\u001a\u0010\u0012\f\u0012\n X*\u0004\u0018\u00010\n0\n0W8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R=\u0010^\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f X*\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010]0]0W8\u0006¢\u0006\f\n\u0004\b^\u0010Z\u001a\u0004\b_\u0010\\R\u001b\u0010d\u001a\u00020`8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\ba\u00100\u001a\u0004\bb\u0010cR#\u0010j\u001a\n X*\u0004\u0018\u00010e0e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR#\u0010o\u001a\n X*\u0004\u0018\u00010k0k8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bl\u0010g\u001a\u0004\bm\u0010nR\u001b\u0010t\u001a\u00020p8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bq\u00100\u001a\u0004\br\u0010sR\"\u0010u\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010\u001e\"\u0004\bx\u0010\u0012R\"\u0010y\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010v\u001a\u0004\bz\u0010\u001e\"\u0004\b{\u0010\u0012R\u0014\u0010}\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u001c\u0010\u0080\u0001\u001a\u00020\u007f8\u0006¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R'\u0010\u0084\u0001\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0084\u0001\u0010+\u001a\u0005\b\u0085\u0001\u0010-\"\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u008a\u0001"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/BaseSearchPresenter;", "Lcom/expedia/bookings/androidcommon/presenter/Presenter;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", GrowthMobileProviderImpl.MESSAGE, "", "showErrorDialog", "(Ljava/lang/String;)V", "onFinishInflate", "()V", "", "selectOrigin", "showSuggestionState", "(Z)V", "showDefault", "forward", "animationStart", "", PhoneLaunchActivity.TAG, "animationUpdate", "(FZ)V", "animationFinalize", "isOrigin", "requestA11yFocus", PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK, "()Z", "setUpStatusBar", "inflate", "Lcom/expedia/bookings/androidcommon/search/BaseSearchViewModel;", "getSearchViewModel", "()Lcom/expedia/bookings/androidcommon/search/BaseSearchViewModel;", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "getSearchSuggestionAdapter", "(Z)Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "getSearchBoxLabelText", "(Z)Ljava/lang/String;", "", "suggestionTransitionDuration", "I", "getSuggestionTransitionDuration", "()I", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "Landroidx/core/widget/NestedScrollView;", "scrollView$delegate", "getScrollView", "()Landroidx/core/widget/NestedScrollView;", "scrollView", "Landroid/view/ViewGroup;", "searchContainer$delegate", "getSearchContainer", "()Landroid/view/ViewGroup;", "searchContainer", "mainContainer$delegate", "getMainContainer", "mainContainer", "Lcom/expedia/bookings/androidcommon/calendar/CalendarWidgetV2;", "calendarWidgetV2$delegate", "getCalendarWidgetV2", "()Lcom/expedia/bookings/androidcommon/calendar/CalendarWidgetV2;", "calendarWidgetV2", "Lcom/expedia/bookings/androidcommon/search/suggestion/SearchSuggestionPresenter;", "searchSuggestionPresenter$delegate", "getSearchSuggestionPresenter", "()Lcom/expedia/bookings/androidcommon/search/suggestion/SearchSuggestionPresenter;", "searchSuggestionPresenter", "Lcom/expedia/bookings/utils/graphics/ArrowXDrawable;", "navIcon", "Lcom/expedia/bookings/utils/graphics/ArrowXDrawable;", "getNavIcon", "()Lcom/expedia/bookings/utils/graphics/ArrowXDrawable;", "setNavIcon", "(Lcom/expedia/bookings/utils/graphics/ArrowXDrawable;)V", "Lcom/eg/android/ui/components/input/UDSFormField;", "destinationCardView$delegate", "getDestinationCardView", "()Lcom/eg/android/ui/components/input/UDSFormField;", "destinationCardView", "Lvt3/b;", "kotlin.jvm.PlatformType", "destinationCardClickObservable", "Lvt3/b;", "getDestinationCardClickObservable", "()Lvt3/b;", "Lkotlin/Pair;", "originDestinationFocusObservable", "getOriginDestinationFocusObservable", "Lcom/expedia/android/design/component/UDSButton;", "searchButton$delegate", "getSearchButton", "()Lcom/expedia/android/design/component/UDSButton;", "searchButton", "Landroid/view/Window;", "mRootWindow$delegate", "Lkotlin/Lazy;", "getMRootWindow", "()Landroid/view/Window;", "mRootWindow", "Landroid/view/View;", "mRootView$delegate", "getMRootView", "()Landroid/view/View;", "mRootView", "Lcom/expedia/android/design/component/UDSBanner;", "brandDeprecationBanner$delegate", "getBrandDeprecationBanner", "()Lcom/expedia/android/design/component/UDSBanner;", "brandDeprecationBanner", "firstLaunch", "Z", "getFirstLaunch", "setFirstLaunch", "transitioningFromOriginToDestination", "getTransitioningFromOriginToDestination", "setTransitioningFromOriginToDestination", "com/expedia/bookings/androidcommon/search/BaseSearchPresenter$defaultTransition$1", "defaultTransition", "Lcom/expedia/bookings/androidcommon/search/BaseSearchPresenter$defaultTransition$1;", "Lcom/expedia/bookings/androidcommon/presenter/Presenter$Transition;", "selectionToSuggestionTransition", "Lcom/expedia/bookings/androidcommon/presenter/Presenter$Transition;", "getSelectionToSuggestionTransition", "()Lcom/expedia/bookings/androidcommon/presenter/Presenter$Transition;", "toolbarTitleTop", "getToolbarTitleTop", "setToolbarTitleTop", "(I)V", "InputSelectionState", "SuggestionSelectionState", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class BaseSearchPresenter extends Presenter {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(BaseSearchPresenter.class, "toolbar", "getToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseSearchPresenter.class, "scrollView", "getScrollView()Landroidx/core/widget/NestedScrollView;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseSearchPresenter.class, "searchContainer", "getSearchContainer()Landroid/view/ViewGroup;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseSearchPresenter.class, "mainContainer", "getMainContainer()Landroid/view/ViewGroup;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseSearchPresenter.class, "calendarWidgetV2", "getCalendarWidgetV2()Lcom/expedia/bookings/androidcommon/calendar/CalendarWidgetV2;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseSearchPresenter.class, "searchSuggestionPresenter", "getSearchSuggestionPresenter()Lcom/expedia/bookings/androidcommon/search/suggestion/SearchSuggestionPresenter;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseSearchPresenter.class, "destinationCardView", "getDestinationCardView()Lcom/eg/android/ui/components/input/UDSFormField;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseSearchPresenter.class, "searchButton", "getSearchButton()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseSearchPresenter.class, "brandDeprecationBanner", "getBrandDeprecationBanner()Lcom/expedia/android/design/component/UDSBanner;", 0))};
    public static final int $stable = 8;

    /* renamed from: brandDeprecationBanner$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty brandDeprecationBanner;

    /* renamed from: calendarWidgetV2$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty calendarWidgetV2;

    @NotNull
    private final BaseSearchPresenter$defaultTransition$1 defaultTransition;

    @NotNull
    private final C78332b<Unit> destinationCardClickObservable;

    /* renamed from: destinationCardView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty destinationCardView;
    private boolean firstLaunch;

    /* renamed from: mRootView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mRootView;

    /* renamed from: mRootWindow$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mRootWindow;

    /* renamed from: mainContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty mainContainer;

    @NotNull
    private ArrowXDrawable navIcon;

    @NotNull
    private final C78332b<Pair<Boolean, Boolean>> originDestinationFocusObservable;

    /* renamed from: scrollView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty scrollView;

    /* renamed from: searchButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty searchButton;

    /* renamed from: searchContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty searchContainer;

    /* renamed from: searchSuggestionPresenter$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty searchSuggestionPresenter;

    @NotNull
    private final Presenter.Transition selectionToSuggestionTransition;
    private final int suggestionTransitionDuration;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar;
    private int toolbarTitleTop;
    private boolean transitioningFromOriginToDestination;

    /* compiled from: BaseSearchPresenter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/BaseSearchPresenter$InputSelectionState;", "", "<init>", "()V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class InputSelectionState {
        public static final int $stable = 0;
    }

    /* compiled from: BaseSearchPresenter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/BaseSearchPresenter$SuggestionSelectionState;", "", "<init>", "()V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SuggestionSelectionState {
        public static final int $stable = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r9v25, types: [com.expedia.bookings.androidcommon.search.BaseSearchPresenter$defaultTransition$1] */
    public BaseSearchPresenter(@NotNull final Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        final int i14 = 300;
        this.suggestionTransitionDuration = 300;
        this.toolbar = KotterKnifeKt.bindView(this, C10001R.id.search_toolbar);
        this.scrollView = KotterKnifeKt.bindView(this, C10001R.id.scrollView);
        this.searchContainer = KotterKnifeKt.bindView(this, C10001R.id.search_container);
        this.mainContainer = KotterKnifeKt.bindView(this, C10001R.id.main_container);
        this.calendarWidgetV2 = KotterKnifeKt.bindView(this, C10001R.id.calendar_card);
        this.searchSuggestionPresenter = KotterKnifeKt.bindView(this, C10001R.id.search_suggestion_presenter);
        this.destinationCardView = KotterKnifeKt.bindView(this, C10001R.id.destination_card);
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.destinationCardClickObservable = c78332bM246056c;
        C78332b<Pair<Boolean, Boolean>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.originDestinationFocusObservable = c78332bM246056c2;
        this.searchButton = KotterKnifeKt.bindView(this, C10001R.id.search_btn);
        this.mRootWindow = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.search.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseSearchPresenter.mRootWindow_delegate$lambda$0(context);
            }
        });
        this.mRootView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.search.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseSearchPresenter.mRootView_delegate$lambda$1(this.f47870d);
            }
        });
        this.brandDeprecationBanner = KotterKnifeKt.bindView(this, C10001R.id.brand_deprecation_banner);
        this.firstLaunch = true;
        this.transitioningFromOriginToDestination = true;
        inflate();
        setUpStatusBar();
        ArrowXDrawable navigationIconDrawable = ArrowXDrawableUtil.getNavigationIconDrawable(getContext(), ArrowXDrawableUtil.ArrowDrawableType.CLOSE);
        this.navIcon = navigationIconDrawable;
        navigationIconDrawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        getToolbar().setNavIcon(this.navIcon);
        getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.search.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseSearchPresenter._init_$lambda$6(this.f47871d, view);
            }
        });
        getToolbar().setNavigationContentDescription(C10001R.string.toolbar_close_cont_desc);
        final String name = InputSelectionState.class.getName();
        this.defaultTransition = new Presenter.DefaultTransition(name) { // from class: com.expedia.bookings.androidcommon.search.BaseSearchPresenter$defaultTransition$1
        };
        final AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        final Class<InputSelectionState> cls = InputSelectionState.class;
        final Class<SuggestionSelectionState> cls2 = SuggestionSelectionState.class;
        this.selectionToSuggestionTransition = new Presenter.Transition(cls, cls2, accelerateDecelerateInterpolator, i14) { // from class: com.expedia.bookings.androidcommon.search.BaseSearchPresenter$selectionToSuggestionTransition$1
            private final TransitionElement<Float> bgFade = new TransitionElement<>(Float.valueOf(0.0f), Float.valueOf(1.0f));

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                this.this$0.getNavIcon().setParameter(1.0f);
                this.this$0.getSearchSuggestionPresenter().getNavIcon().setParameter(0.0f);
                ViewExtensionsKt.setVisibility(this.this$0.getSearchSuggestionPresenter(), forward);
                this.this$0.getSearchSuggestionPresenter().setAlpha(1.0f);
                super.endTransition(forward);
            }

            public final TransitionElement<Float> getBgFade() {
                return this.bgFade;
            }

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void startTransition(boolean forward) {
                if (forward) {
                    this.this$0.getSearchContainer().setVisibility(8);
                    this.this$0.getSearchButton().setVisibility(8);
                    this.this$0.getSearchSuggestionPresenter().setVisibility(0);
                    this.this$0.getMainContainer().setImportantForAccessibility(4);
                } else {
                    this.this$0.getSearchContainer().setVisibility(0);
                    this.this$0.getSearchButton().setVisibility(0);
                    this.this$0.setFirstLaunch(false);
                    C10637Ui.hideKeyboard(this.this$0.getSearchSuggestionPresenter());
                    AccessibilityUtil.setDelayedFocusForView(this.this$0.getDestinationCardView(), 300L);
                    this.this$0.getMainContainer().setImportantForAccessibility(1);
                }
                super.startTransition(forward);
            }

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void updateTransition(float factor, boolean forward) {
                float f14 = forward ? 1.0f - factor : factor;
                this.this$0.getNavIcon().setParameter(f14);
                this.this$0.getSearchSuggestionPresenter().getNavIcon().setParameter(f14);
                this.this$0.getSearchSuggestionPresenter().setAlpha(TransitionElement.INSTANCE.calculateStep(this.bgFade.getEnd().floatValue(), this.bgFade.getStart().floatValue(), f14));
                super.updateTransition(factor, forward);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$6(BaseSearchPresenter baseSearchPresenter, View view) {
        C1525t onBackPressedDispatcher;
        Context context = baseSearchPresenter.getContext();
        ComponentActivity componentActivity = context instanceof ComponentActivity ? (ComponentActivity) context : null;
        if (componentActivity == null || (onBackPressedDispatcher = componentActivity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.m4808l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View mRootView_delegate$lambda$1(BaseSearchPresenter baseSearchPresenter) {
        return baseSearchPresenter.getMRootWindow().getDecorView().findViewById(R.id.content);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Window mRootWindow_delegate$lambda$0(Context context) {
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
        return ((Activity) context).getWindow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSuggestionState$lambda$4(BaseSearchPresenter baseSearchPresenter, boolean z14, View view, boolean z15) {
        baseSearchPresenter.originDestinationFocusObservable.onNext(new Pair<>(Boolean.valueOf(z15), Boolean.valueOf(z14)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSuggestionState$lambda$5(BaseSearchPresenter baseSearchPresenter, BaseSearchViewModel baseSearchViewModel, boolean z14, View view, View view2) {
        baseSearchPresenter.getSearchSuggestionPresenter().clearAllSuggestions();
        baseSearchPresenter.announceForAccessibility(baseSearchViewModel.getContentDescriptionOnClickOfClearSearchButton(z14));
        Intrinsics.m123812g(view);
        AccessibilityUtil.delayedFocusToView(view, 500L);
    }

    public final void animationFinalize() {
        this.navIcon.setParameter(ArrowXDrawableUtil.ArrowDrawableType.CLOSE.getType());
    }

    public final void animationStart(boolean forward) {
        getSearchContainer().setTranslationY(forward ? 0 : -getSearchContainer().getHeight());
        getSearchButton().setTranslationY(forward ? 0 : getSearchButton().getHeight());
        this.toolbarTitleTop = (getToolbar().getToolbarTitle().getBottom() - getToolbar().getToolbarTitle().getTop()) / 3;
    }

    public final void animationUpdate(float f14, boolean forward) {
        getSearchContainer().setTranslationY((-getSearchContainer().getHeight()) * (forward ? 1 - f14 : f14));
        UDSButton searchButton = getSearchButton();
        float height = getSearchButton().getHeight();
        searchButton.setTranslationY(forward ? height * (1 - f14) : height * f14);
        float fAbs = forward ? f14 : Math.abs(1 - f14);
        getToolbar().getToolbarTitle().setAlpha(fAbs);
        this.navIcon.setParameter(fAbs);
        setAlpha(fAbs);
        TextView toolbarTitle = getToolbar().getToolbarTitle();
        if (forward) {
            f14 = Math.abs(1 - f14);
        }
        toolbarTitle.setTranslationY(f14 * (-this.toolbarTitleTop));
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter
    public boolean back() {
        getScrollView().setImportantForAccessibility(1);
        new SuggestionSelectionState();
        if (!Intrinsics.m123810e(SuggestionSelectionState.class.getName(), getCurrentState())) {
            return false;
        }
        this.firstLaunch = false;
        return super.back();
    }

    @NotNull
    public final UDSBanner getBrandDeprecationBanner() {
        return (UDSBanner) this.brandDeprecationBanner.getValue(this, $$delegatedProperties[8]);
    }

    @NotNull
    public final CalendarWidgetV2 getCalendarWidgetV2() {
        return (CalendarWidgetV2) this.calendarWidgetV2.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final C78332b<Unit> getDestinationCardClickObservable() {
        return this.destinationCardClickObservable;
    }

    @NotNull
    public UDSFormField getDestinationCardView() {
        return (UDSFormField) this.destinationCardView.getValue(this, $$delegatedProperties[6]);
    }

    public final boolean getFirstLaunch() {
        return this.firstLaunch;
    }

    public final View getMRootView() {
        return (View) this.mRootView.getValue();
    }

    public final Window getMRootWindow() {
        return (Window) this.mRootWindow.getValue();
    }

    @NotNull
    public final ViewGroup getMainContainer() {
        return (ViewGroup) this.mainContainer.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final ArrowXDrawable getNavIcon() {
        return this.navIcon;
    }

    @NotNull
    public final C78332b<Pair<Boolean, Boolean>> getOriginDestinationFocusObservable() {
        return this.originDestinationFocusObservable;
    }

    @NotNull
    public final NestedScrollView getScrollView() {
        return (NestedScrollView) this.scrollView.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public abstract String getSearchBoxLabelText(boolean isOrigin);

    @NotNull
    public final UDSButton getSearchButton() {
        return (UDSButton) this.searchButton.getValue(this, $$delegatedProperties[7]);
    }

    @NotNull
    public final ViewGroup getSearchContainer() {
        return (ViewGroup) this.searchContainer.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public abstract BaseSuggestionAdapter getSearchSuggestionAdapter(boolean isOrigin);

    @NotNull
    public final SearchSuggestionPresenter getSearchSuggestionPresenter() {
        return (SearchSuggestionPresenter) this.searchSuggestionPresenter.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public abstract BaseSearchViewModel getSearchViewModel();

    @NotNull
    public final Presenter.Transition getSelectionToSuggestionTransition() {
        return this.selectionToSuggestionTransition;
    }

    public final int getSuggestionTransitionDuration() {
        return this.suggestionTransitionDuration;
    }

    @NotNull
    public final UDSToolbar getToolbar() {
        return (UDSToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    public final int getToolbarTitleTop() {
        return this.toolbarTitleTop;
    }

    public final boolean getTransitioningFromOriginToDestination() {
        return this.transitioningFromOriginToDestination;
    }

    public abstract void inflate();

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        addTransition(this.selectionToSuggestionTransition);
        addDefaultTransition(this.defaultTransition);
        showDefault();
        C10637Ui.hideKeyboard(this);
        getScrollView().scrollTo(0, getScrollView().getTop());
        getDestinationCardView().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.search.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f47872d.showSuggestionState(false);
            }
        });
        AccessibilityUtil.delayFocusToToolbarNavigationIcon(getToolbar(), 300L);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (AccessibilityUtil.isTalkBackEnabled(context)) {
            getSearchButton().setEnabled(false);
        }
    }

    public void requestA11yFocus(boolean isOrigin) {
        getDestinationCardView().sendAccessibilityEvent(32768);
    }

    public final void setFirstLaunch(boolean z14) {
        this.firstLaunch = z14;
    }

    public final void setNavIcon(@NotNull ArrowXDrawable arrowXDrawable) {
        Intrinsics.checkNotNullParameter(arrowXDrawable, "<set-?>");
        this.navIcon = arrowXDrawable;
    }

    public final void setToolbarTitleTop(int i14) {
        this.toolbarTitleTop = i14;
    }

    public final void setTransitioningFromOriginToDestination(boolean z14) {
        this.transitioningFromOriginToDestination = z14;
    }

    public void setUpStatusBar() {
        if (C10637Ui.getStatusBarHeight(getContext()) > 0) {
            addView(C10637Ui.setUpStatusBar(getContext(), getToolbar(), null));
        }
    }

    public final void showDefault() {
        getScrollView().setImportantForAccessibility(1);
        show(new InputSelectionState(), 32768);
    }

    public final void showErrorDialog(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
        uDSAlertDialogBuilder.setTitle(C10001R.string.search_error);
        uDSAlertDialogBuilder.setMessage((CharSequence) message);
        uDSAlertDialogBuilder.setPositiveButton((CharSequence) getContext().getString(C10001R.string.DONE), new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.androidcommon.search.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        });
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "create(...)");
        dialogInterfaceC1561cCreate.show();
    }

    public void showSuggestionState(final boolean selectOrigin) {
        getSearchSuggestionPresenter().setSuggestionAdapter(getSearchSuggestionAdapter(selectOrigin));
        getSearchSuggestionPresenter().getSearchLocationEditText().setQueryHint(getSearchBoxLabelText(selectOrigin));
        final BaseSearchViewModel searchViewModel = getSearchViewModel();
        ImageView imageView = (ImageView) getSearchSuggestionPresenter().getSearchLocationEditText().findViewById(C1533R.id.search_close_btn);
        final View viewFindViewById = getSearchSuggestionPresenter().getSearchLocationEditText().findViewById(C10001R.id.toolbar_searchView);
        getSearchSuggestionPresenter().getSearchLocationEditText().setOnQueryTextFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.expedia.bookings.androidcommon.search.f
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z14) {
                BaseSearchPresenter.showSuggestionState$lambda$4(this.f47873d, selectOrigin, view, z14);
            }
        });
        imageView.setContentDescription(searchViewModel.getClearSearchButtonContentDescription(selectOrigin));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.search.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseSearchPresenter.showSuggestionState$lambda$5(this.f47875d, searchViewModel, selectOrigin, viewFindViewById, view);
            }
        });
        if (getCurrentState() == null) {
            show(new InputSelectionState());
        }
        show(new SuggestionSelectionState());
        this.destinationCardClickObservable.onNext(Unit.f159932a);
        getScrollView().setImportantForAccessibility(4);
    }
}
