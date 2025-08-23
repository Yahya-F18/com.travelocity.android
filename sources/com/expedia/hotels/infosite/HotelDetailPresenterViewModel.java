package com.expedia.hotels.infosite;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.GooglePlacesApiQueryParams;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.dagger.HotelScope;
import com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModelImpl;
import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.hotels.search.suggestion.HotelSuggestionAdapterViewModel;
import com.expedia.hotels.searchresults.widget.HotelMapSuggestionAdapter;
import com.expedia.hotels.utils.HotelEventsUtil;
import ge2.C29725b;
import ge2.CompareOnboardingPayload;
import hz2.C33416e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p302hy.PropertyMapQuery;
import tv2.C74239g0;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: HotelDetailPresenterViewModel.kt */
@HotelScope
@Metadata(m122959d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001BO\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010!\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010#\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\"\u0010\u001cJ\u001f\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b)\u0010*R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b6\u00107R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010B\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER%\u0010I\u001a\u0010\u0012\f\u0012\n H*\u0004\u0018\u00010G0G0F8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR%\u0010M\u001a\u0010\u0012\f\u0012\n H*\u0004\u0018\u00010\u001a0\u001a0F8\u0006¢\u0006\f\n\u0004\bM\u0010J\u001a\u0004\bN\u0010LR=\u0010P\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$ H*\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$\u0018\u00010O0O0F8\u0006¢\u0006\f\n\u0004\bP\u0010J\u001a\u0004\bQ\u0010LR%\u0010S\u001a\u0010\u0012\f\u0012\n H*\u0004\u0018\u00010R0R0F8\u0006¢\u0006\f\n\u0004\bS\u0010J\u001a\u0004\bT\u0010LRI\u0010W\u001a4\u00120\u0012.\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020V0U H*\u0016\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020V0U\u0018\u00010O0O0F8\u0006¢\u0006\f\n\u0004\bW\u0010J\u001a\u0004\bX\u0010LR%\u0010Z\u001a\u0010\u0012\f\u0012\n H*\u0004\u0018\u00010Y0Y0F8\u0006¢\u0006\f\n\u0004\bZ\u0010J\u001a\u0004\b[\u0010LR\u0016\u0010\\\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010^\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010]R\u0017\u0010_\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b¨\u0006c"}, m122960d2 = {"Lcom/expedia/hotels/infosite/HotelDetailPresenterViewModel;", "", "Lcom/expedia/hotels/searchresults/widget/HotelMapSuggestionAdapter;", "mapSuggestionAdapter", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "currencyCodeProvider", "Lcom/expedia/hotels/utils/HotelEventsUtil;", "hotelEventUtil", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "infoSiteWidgetManager", "<init>", "(Lcom/expedia/hotels/searchresults/widget/HotelMapSuggestionAdapter;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;Lcom/expedia/hotels/utils/HotelEventsUtil;Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;)V", "", "getLOBForReviewsScreenActivityCode", "()I", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;", "getGooglePlacesApiQueryParams", "()Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;", "", "onDestroy", "()V", "Landroid/content/Context;", "context", "propertyComparePrefsCheck$hotels_release", "(Landroid/content/Context;)V", "propertyComparePrefsCheck", "publishCompareOnboardingSignal$hotels_release", "publishCompareOnboardingSignal", "", "hotelId", "Landroid/view/View;", "anchorView", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "makeSaveTripSnackBar", "(Ljava/lang/String;Landroid/view/View;)Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "Lcom/expedia/hotels/searchresults/widget/HotelMapSuggestionAdapter;", "getMapSuggestionAdapter", "()Lcom/expedia/hotels/searchresults/widget/HotelMapSuggestionAdapter;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "getPointOfSaleSource", "()Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "getCurrencyCodeProvider", "()Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "Lcom/expedia/hotels/utils/HotelEventsUtil;", "getHotelEventUtil", "()Lcom/expedia/hotels/utils/HotelEventsUtil;", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "getInfoSiteWidgetManager", "()Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lvt3/b;", "", "kotlin.jvm.PlatformType", "hideScreenLoader", "Lvt3/b;", "getHideScreenLoader", "()Lvt3/b;", "showScreenLoader", "getShowScreenLoader", "Lkotlin/Pair;", "hotelRenovationObserver", "getHotelRenovationObserver", "Lhy/a$e;", "sharedUiHotelEmbeddedMapClickObserver", "getSharedUiHotelEmbeddedMapClickObserver", "", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "hotelPayLaterInfoObserver", "getHotelPayLaterInfoObserver", "Lcom/expedia/hotels/infosite/paylater/viewmodel/PayLaterInfoViewModelImpl;", "hotelPayLaterViewModelObserver", "getHotelPayLaterViewModelObserver", "compareOnboardingDisabled", "Z", "comparePeekEnabled", "getSearchLocationHint", "Ljava/lang/String;", "getGetSearchLocationHint", "()Ljava/lang/String;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class HotelDetailPresenterViewModel {
    public static final int $stable = 8;

    @NotNull
    private final BrandNameSource brandNameSource;
    private boolean compareOnboardingDisabled;
    private boolean comparePeekEnabled;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final CurrencyCodeProvider currencyCodeProvider;

    @NotNull
    private final String getSearchLocationHint;

    @NotNull
    private final C78332b<Boolean> hideScreenLoader;

    @NotNull
    private final HotelEventsUtil hotelEventUtil;

    @NotNull
    private final C78332b<Pair<String, List<HotelOffersResponse.HotelRoomResponse>>> hotelPayLaterInfoObserver;

    @NotNull
    private final C78332b<PayLaterInfoViewModelImpl> hotelPayLaterViewModelObserver;

    @NotNull
    private final C78332b<Pair<String, String>> hotelRenovationObserver;
    private final InfoSiteWidgetManager infoSiteWidgetManager;
    private final HotelMapSuggestionAdapter mapSuggestionAdapter;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final C78332b<PropertyMapQuery.Map> sharedUiHotelEmbeddedMapClickObserver;

    @NotNull
    private final C78332b<Unit> showScreenLoader;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public HotelDetailPresenterViewModel(HotelMapSuggestionAdapter hotelMapSuggestionAdapter, @NotNull StringSource stringSource, @NotNull BrandNameSource brandNameSource, @NotNull TnLEvaluator tnLEvaluator, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull CurrencyCodeProvider currencyCodeProvider, @NotNull HotelEventsUtil hotelEventUtil, InfoSiteWidgetManager infoSiteWidgetManager) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(currencyCodeProvider, "currencyCodeProvider");
        Intrinsics.checkNotNullParameter(hotelEventUtil, "hotelEventUtil");
        this.mapSuggestionAdapter = hotelMapSuggestionAdapter;
        this.stringSource = stringSource;
        this.brandNameSource = brandNameSource;
        this.tnLEvaluator = tnLEvaluator;
        this.pointOfSaleSource = pointOfSaleSource;
        this.currencyCodeProvider = currencyCodeProvider;
        this.hotelEventUtil = hotelEventUtil;
        this.infoSiteWidgetManager = infoSiteWidgetManager;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.hideScreenLoader = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.showScreenLoader = c78332bM246056c2;
        C78332b<Pair<String, String>> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.hotelRenovationObserver = c78332bM246056c3;
        C78332b<PropertyMapQuery.Map> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.sharedUiHotelEmbeddedMapClickObserver = c78332bM246056c4;
        C78332b<Pair<String, List<HotelOffersResponse.HotelRoomResponse>>> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.hotelPayLaterInfoObserver = c78332bM246056c5;
        C78332b<PayLaterInfoViewModelImpl> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.hotelPayLaterViewModelObserver = c78332bM246056c6;
        this.compareOnboardingDisabled = true;
        this.comparePeekEnabled = true;
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c5.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.HotelDetailPresenterViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<String, ? extends List<? extends HotelOffersResponse.HotelRoomResponse>> pair) {
                HotelDetailPresenterViewModel.this.getHotelPayLaterViewModelObserver().onNext(new PayLaterInfoViewModelImpl(pair.m122971f(), pair.m122970e(), HotelDetailPresenterViewModel.this.getStringSource(), HotelDetailPresenterViewModel.this.getPointOfSaleSource(), HotelDetailPresenterViewModel.this.getCurrencyCodeProvider(), HotelDetailPresenterViewModel.this.brandNameSource.getBrandName()));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
        this.getSearchLocationHint = stringSource.fetch(C15181R.string.search_landmarks);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit makeSaveTripSnackBar$lambda$0(String str, HotelDetailPresenterViewModel hotelDetailPresenterViewModel) {
        C33416e.f126056a.m99023f().publish(new C74239g0(new C74239g0.Payload(str, Constants.PDP_SUBSCRIBER_ID)));
        HotelEventsUtil.logAnalyticsEvent$hotels_release$default(hotelDetailPresenterViewModel.hotelEventUtil, "SaveTripItem-Save.ShareToast", "HOT.HIS.SaveTripItem-Save.ShareToast", new ArrayList(), null, 8, null);
        return Unit.f159932a;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final CurrencyCodeProvider getCurrencyCodeProvider() {
        return this.currencyCodeProvider;
    }

    @NotNull
    public final String getGetSearchLocationHint() {
        return this.getSearchLocationHint;
    }

    public final GooglePlacesApiQueryParams getGooglePlacesApiQueryParams() {
        HotelMapSuggestionAdapter hotelMapSuggestionAdapter = this.mapSuggestionAdapter;
        BaseSuggestionAdapterViewModel viewModel = hotelMapSuggestionAdapter != null ? hotelMapSuggestionAdapter.getViewModel() : null;
        if (viewModel instanceof HotelSuggestionAdapterViewModel) {
            return ((HotelSuggestionAdapterViewModel) viewModel).getGooglePlacesApiQueryParams();
        }
        return null;
    }

    @NotNull
    public final C78332b<Boolean> getHideScreenLoader() {
        return this.hideScreenLoader;
    }

    @NotNull
    public final HotelEventsUtil getHotelEventUtil() {
        return this.hotelEventUtil;
    }

    @NotNull
    public final C78332b<Pair<String, List<HotelOffersResponse.HotelRoomResponse>>> getHotelPayLaterInfoObserver() {
        return this.hotelPayLaterInfoObserver;
    }

    @NotNull
    public final C78332b<PayLaterInfoViewModelImpl> getHotelPayLaterViewModelObserver() {
        return this.hotelPayLaterViewModelObserver;
    }

    @NotNull
    public final C78332b<Pair<String, String>> getHotelRenovationObserver() {
        return this.hotelRenovationObserver;
    }

    public final InfoSiteWidgetManager getInfoSiteWidgetManager() {
        return this.infoSiteWidgetManager;
    }

    public final int getLOBForReviewsScreenActivityCode() {
        InfoSiteWidgetManager infoSiteWidgetManager = this.infoSiteWidgetManager;
        if (infoSiteWidgetManager != null) {
            return infoSiteWidgetManager.getLOBForReviewsScreen();
        }
        return 4;
    }

    public final HotelMapSuggestionAdapter getMapSuggestionAdapter() {
        return this.mapSuggestionAdapter;
    }

    @NotNull
    public final PointOfSaleSource getPointOfSaleSource() {
        return this.pointOfSaleSource;
    }

    @NotNull
    public final C78332b<PropertyMapQuery.Map> getSharedUiHotelEmbeddedMapClickObserver() {
        return this.sharedUiHotelEmbeddedMapClickObserver;
    }

    @NotNull
    public final C78332b<Unit> getShowScreenLoader() {
        return this.showScreenLoader;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @NotNull
    public final SnackbarViewModel makeSaveTripSnackBar(@NotNull final String hotelId, View anchorView) {
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        return new SnackbarViewModel(this.stringSource.fetch(C15181R.string.save_toast_title), null, 0, anchorView, this.stringSource.fetch(C15181R.string.save_toast_action), new Function0() { // from class: com.expedia.hotels.infosite.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelDetailPresenterViewModel.makeSaveTripSnackBar$lambda$0(hotelId, this);
            }
        }, 6, null);
    }

    public final void onDestroy() {
        this.compositeDisposable.m264282e();
    }

    public final void propertyComparePrefsCheck$hotels_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("lodgingComparePreferences", 0);
        this.compareOnboardingDisabled = sharedPreferences.getBoolean("lodgingCompareOnboardingDisabled", false);
        this.comparePeekEnabled = sharedPreferences.getBoolean("peekEnabled", true);
    }

    public final void publishCompareOnboardingSignal$hotels_release() {
        if (!this.compareOnboardingDisabled || this.comparePeekEnabled) {
            C33416e.f126056a.m99023f().publish(new C29725b(new CompareOnboardingPayload(!this.compareOnboardingDisabled, this.comparePeekEnabled)));
            this.compareOnboardingDisabled = true;
            this.comparePeekEnabled = false;
        }
    }

    public /* synthetic */ HotelDetailPresenterViewModel(HotelMapSuggestionAdapter hotelMapSuggestionAdapter, StringSource stringSource, BrandNameSource brandNameSource, TnLEvaluator tnLEvaluator, PointOfSaleSource pointOfSaleSource, CurrencyCodeProvider currencyCodeProvider, HotelEventsUtil hotelEventsUtil, InfoSiteWidgetManager infoSiteWidgetManager, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(hotelMapSuggestionAdapter, stringSource, brandNameSource, tnLEvaluator, pointOfSaleSource, currencyCodeProvider, hotelEventsUtil, (i14 & 128) != 0 ? null : infoSiteWidgetManager);
    }
}
