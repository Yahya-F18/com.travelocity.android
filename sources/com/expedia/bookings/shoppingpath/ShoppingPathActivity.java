package com.expedia.bookings.shoppingpath;

import android.os.Bundle;
import android.view.View;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.packages.deeplink.PackageDeepLinkIntentBuilder;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.shoppingpath.ShoppingPathActivity;
import com.expedia.bookings.utils.navigation.PackageNavUtils;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.legacy.utils.PackagesDataUtil;
import com.expedia.search.utils.PackagesSearchUtilsKt;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import com.expedia.search.utils.SearchFormParamsManager;
import com.expedia.search.utils.SearchFormParamsManagerKt;
import com.expedia.search.utils.SearchToolsLogger;
import defpackage.C26149f0;
import gq2.EnumC30575c;
import hq2.InterfaceC32732k;
import hq2.LodgingSupportFallbackConfig;
import hz2.C33416e;
import iq2.C35367n1;
import java.util.List;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.PropertySearchCriteriaInput;
import md0.ak2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p692w4.AbstractC78835a;

/* compiled from: ShoppingPathActivity.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER(\u0010G\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bG\u0010H\u0012\u0004\bM\u0010\u0003\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001b\u0010\n\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR*\u0010T\u001a\u00020R2\u0006\u0010S\u001a\u00020R8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020[0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006b²\u0006\u000e\u0010_\u001a\u0004\u0018\u00010^8\nX\u008a\u0084\u0002²\u0006\u0010\u0010a\u001a\u0004\u0018\u00010`8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/bookings/shoppingpath/ShoppingPathActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Landroidx/compose/ui/platform/ComposeView;", "container", "", "displayLodgingSearchForm", "(Landroidx/compose/ui/platform/ComposeView;)V", "Lcom/expedia/bookings/shoppingpath/ShoppingPathViewModel;", "viewModel", "HandleShoppingPathEventsAndPreSearch", "(Lcom/expedia/bookings/shoppingpath/ShoppingPathViewModel;Landroidx/compose/runtime/a;I)V", "Lhq2/k;", "action", "handleLodgingSearchFormPublicAction", "(Lhq2/k;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelLauncher", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "getHotelLauncher", "()Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "setHotelLauncher", "(Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;)V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "setStringSource", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormHelper;", "getSearchFormHelper", "()Lcom/expedia/search/utils/SearchFormHelper;", "setSearchFormHelper", "(Lcom/expedia/search/utils/SearchFormHelper;)V", "Lcom/expedia/search/utils/SearchFormLogHelper;", "searchFormLogHelper", "Lcom/expedia/search/utils/SearchFormLogHelper;", "getSearchFormLogHelper", "()Lcom/expedia/search/utils/SearchFormLogHelper;", "setSearchFormLogHelper", "(Lcom/expedia/search/utils/SearchFormLogHelper;)V", "Lcom/expedia/bookings/utils/navigation/PackageNavUtils;", "packageNavUtils", "Lcom/expedia/bookings/utils/navigation/PackageNavUtils;", "getPackageNavUtils", "()Lcom/expedia/bookings/utils/navigation/PackageNavUtils;", "setPackageNavUtils", "(Lcom/expedia/bookings/utils/navigation/PackageNavUtils;)V", "Lcom/expedia/search/utils/SearchFormParamsManager;", "searchFormParamsManager", "Lcom/expedia/search/utils/SearchFormParamsManager;", "getSearchFormParamsManager", "()Lcom/expedia/search/utils/SearchFormParamsManager;", "setSearchFormParamsManager", "(Lcom/expedia/search/utils/SearchFormParamsManager;)V", "Lcom/expedia/bookings/packages/deeplink/PackageDeepLinkIntentBuilder;", "packageDeepLinkIntentBuilder", "Lcom/expedia/bookings/packages/deeplink/PackageDeepLinkIntentBuilder;", "getPackageDeepLinkIntentBuilder", "()Lcom/expedia/bookings/packages/deeplink/PackageDeepLinkIntentBuilder;", "setPackageDeepLinkIntentBuilder", "(Lcom/expedia/bookings/packages/deeplink/PackageDeepLinkIntentBuilder;)V", "Landroidx/lifecycle/g1$c;", "viewModelProvider", "Landroidx/lifecycle/g1$c;", "getViewModelProvider", "()Landroidx/lifecycle/g1$c;", "setViewModelProvider", "(Landroidx/lifecycle/g1$c;)V", "getViewModelProvider$annotations", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/bookings/shoppingpath/ShoppingPathViewModel;", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "value", "logger", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "getLogger", "()Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "setLogger", "(Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;)V", "", "Lmd0/ak2;", "softPackagesSupportedTypes", "Ljava/util/List;", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "lodgingSearchParamsWithDelay", "Lmd0/w23;", "preSearchCriteriaInput", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ShoppingPathActivity extends Hilt_ShoppingPathActivity {
    public static final int $stable = 8;
    public HotelLauncher hotelLauncher;
    public FirebaseCrashlyticsLogger logger;
    public PackageDeepLinkIntentBuilder packageDeepLinkIntentBuilder;
    public PackageNavUtils packageNavUtils;
    public SearchFormHelper searchFormHelper;
    public SearchFormLogHelper searchFormLogHelper;
    public SearchFormParamsManager searchFormParamsManager;

    @NotNull
    private final List<ak2> softPackagesSupportedTypes = C41063f.m123530q(ak2.f187882k, ak2.f187879h, ak2.f187880i);
    public StringSource stringSource;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelProvider;

    /* compiled from: ShoppingPathActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.shoppingpath.ShoppingPathActivity$displayLodgingSearchForm$1 */
    public static final class C126341 implements Function2<InterfaceC3048a, Integer, Unit> {
        public C126341() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final HotelSearchParams invoke$lambda$0(InterfaceC53426d3<? extends HotelSearchParams> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(911165, i14, -1, "com.expedia.bookings.shoppingpath.ShoppingPathActivity.displayLodgingSearchForm.<anonymous> (ShoppingPathActivity.kt:91)");
            }
            final InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(ShoppingPathActivity.this.getSearchFormParamsManager().getHotelSearchParamsWithDelay(), null, interfaceC3048a, 0, 1);
            final ShoppingPathActivity shoppingPathActivity = ShoppingPathActivity.this;
            AppThemeKt.AppTheme(C76975c.m241308e(-1530910734, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.shoppingpath.ShoppingPathActivity.displayLodgingSearchForm.1.1

                /* compiled from: ShoppingPathActivity.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.bookings.shoppingpath.ShoppingPathActivity$displayLodgingSearchForm$1$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C894251 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ InterfaceC53426d3<HotelSearchParams> $lodgingSearchParamsWithDelay$delegate;
                    final /* synthetic */ ShoppingPathActivity this$0;

                    /* JADX WARN: Multi-variable type inference failed */
                    public C894251(ShoppingPathActivity shoppingPathActivity, InterfaceC53426d3<? extends HotelSearchParams> interfaceC53426d3) {
                        this.this$0 = shoppingPathActivity;
                        this.$lodgingSearchParamsWithDelay$delegate = interfaceC53426d3;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(ShoppingPathActivity shoppingPathActivity, InterfaceC32732k it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        shoppingPathActivity.handleLodgingSearchFormPublicAction(it);
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(895831370, i14, -1, "com.expedia.bookings.shoppingpath.ShoppingPathActivity.displayLodgingSearchForm.<anonymous>.<anonymous>.<anonymous> (ShoppingPathActivity.kt:94)");
                        }
                        ShoppingPathActivity shoppingPathActivity = this.this$0;
                        shoppingPathActivity.HandleShoppingPathEventsAndPreSearch(shoppingPathActivity.getViewModel(), interfaceC3048a, 0);
                        PropertySearchCriteriaInput propertyCriteriaInput = SearchFormParamsManagerKt.toPropertyCriteriaInput(C126341.invoke$lambda$0(this.$lodgingSearchParamsWithDelay$delegate));
                        List listM123518e = C41062e.m123518e("PREFILL_PROPERTY_NAME");
                        String strFetch = this.this$0.getStringSource().fetch(C10001R.string.hotel_search_toolbar_title_stays);
                        LodgingSupportFallbackConfig lodgingSupportFallbackConfig = new LodgingSupportFallbackConfig(false, false, false, 7, null);
                        SearchToolsLogger logger = this.this$0.getSearchFormLogHelper().getLogger();
                        boolean zShouldUseAutoCompletion = this.this$0.getSearchFormHelper().shouldUseAutoCompletion();
                        EnumC30575c lodgingSearchFormCalledFrom = this.this$0.getSearchFormHelper().getLodgingSearchFormCalledFrom();
                        boolean zIsRecentSearchesWithNightsEnabled = this.this$0.getSearchFormHelper().isRecentSearchesWithNightsEnabled();
                        interfaceC3048a.mo12271u(-1439122848);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                        final ShoppingPathActivity shoppingPathActivity2 = this.this$0;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: com.expedia.bookings.shoppingpath.c
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ShoppingPathActivity.C126341.AnonymousClass1.C894251.invoke$lambda$1$lambda$0(shoppingPathActivity2, (InterfaceC32732k) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        C35367n1.m105659t(null, propertyCriteriaInput, listM123518e, strFetch, true, false, null, true, true, lodgingSupportFallbackConfig, false, logger, lodgingSearchFormCalledFrom, zShouldUseAutoCompletion, false, zIsRecentSearchesWithNightsEnabled, null, (Function1) objMo12199O, 0, null, null, interfaceC3048a, (LodgingSupportFallbackConfig.f123196d << 27) | 113467776, (SearchToolsLogger.$stable << 3) | 6, 0, 1916993);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                    if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1530910734, i15, -1, "com.expedia.bookings.shoppingpath.ShoppingPathActivity.displayLodgingSearchForm.<anonymous>.<anonymous> (ShoppingPathActivity.kt:93)");
                    }
                    C33416e.f126056a.m99020b(C76975c.m241308e(895831370, true, new C894251(shoppingPathActivity, interfaceC53426d3M167615b), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public ShoppingPathActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(ShoppingPathViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.shoppingpath.ShoppingPathActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.bookings.shoppingpath.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f49250d.getViewModelProvider();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.shoppingpath.ShoppingPathActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void HandleShoppingPathEventsAndPreSearch(final ShoppingPathViewModel shoppingPathViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1061897539);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shoppingPathViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1061897539, i15, -1, "com.expedia.bookings.shoppingpath.ShoppingPathActivity.HandleShoppingPathEventsAndPreSearch (ShoppingPathActivity.kt:119)");
            }
            interfaceC3048aMo12172C.mo12271u(-1319361791);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            PropertySearchCriteriaInput propertySearchCriteriaInputHandleShoppingPathEventsAndPreSearch$lambda$2 = HandleShoppingPathEventsAndPreSearch$lambda$2(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(-1319359673);
            if (propertySearchCriteriaInputHandleShoppingPathEventsAndPreSearch$lambda$2 != null) {
                C26149f0.m77503b(propertySearchCriteriaInputHandleShoppingPathEventsAndPreSearch$lambda$2, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Unit unit2 = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1319357181);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(shoppingPathViewModel);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ShoppingPathActivity$HandleShoppingPathEventsAndPreSearch$2$1(shoppingPathViewModel, interfaceC53449i1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit2, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.shoppingpath.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShoppingPathActivity.HandleShoppingPathEventsAndPreSearch$lambda$6(this.f49247d, shoppingPathViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final PropertySearchCriteriaInput HandleShoppingPathEventsAndPreSearch$lambda$2(InterfaceC53449i1<PropertySearchCriteriaInput> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleShoppingPathEventsAndPreSearch$lambda$6(ShoppingPathActivity shoppingPathActivity, ShoppingPathViewModel shoppingPathViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        shoppingPathActivity.HandleShoppingPathEventsAndPreSearch(shoppingPathViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void displayLodgingSearchForm(ComposeView container) {
        container.setContent(C76975c.m241306c(911165, true, new C126341()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ShoppingPathViewModel getViewModel() {
        return (ShoppingPathViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLodgingSearchFormPublicAction(InterfaceC32732k action) {
        if (!(action instanceof InterfaceC32732k.OnSearch)) {
            if (action instanceof InterfaceC32732k.b) {
                finish();
                return;
            } else {
                if (action instanceof InterfaceC32732k.OnPreSearch) {
                    getViewModel().onPreSearchParamsChanged(((InterfaceC32732k.OnPreSearch) action).getSearchParams());
                    return;
                }
                return;
            }
        }
        try {
            getViewModel().clearPreSearchFlags();
            if (!CollectionsKt.m123339k0(this.softPackagesSupportedTypes, ((InterfaceC32732k.OnSearch) action).getSearchParams().getPackageType())) {
                HotelSearchParams hotelSearchParamsCreateHotelSearchParams$default = SearchFormHelper.createHotelSearchParams$default(getSearchFormHelper(), ((InterfaceC32732k.OnSearch) action).getSearchParams(), null, null, 6, null);
                getSearchFormParamsManager().updateHotelSearchParams(hotelSearchParamsCreateHotelSearchParams$default);
                getHotelLauncher().startSharedUILodgingSearchForm(this, hotelSearchParamsCreateHotelSearchParams$default);
            } else {
                getSearchFormHelper().setLodgingSoftPackagesSearch(true);
                PackageSearchParams packageSearchParamsConvertPackagesSearchParams = getSearchFormHelper().convertPackagesSearchParams(PackagesSearchUtilsKt.toPackagesSearchParams(((InterfaceC32732k.OnSearch) action).getSearchParams()));
                Bundle bundle = new Bundle();
                bundle.putString(PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, PackagesDataUtil.INSTANCE.generateGsonForDeepLink().m53917x(PackagesSearchUtilsKt.toPackageDeepLink(packageSearchParamsConvertPackagesSearchParams)));
                bundle.putBoolean(Codes.TAG_EXTERNAL_SEARCH_PARAMS, true);
                getPackageNavUtils().goToPackages(this, bundle, null, 16);
            }
        } catch (IllegalArgumentException e14) {
            getLogger().logException(e14);
        }
    }

    @NotNull
    public final HotelLauncher getHotelLauncher() {
        HotelLauncher hotelLauncher = this.hotelLauncher;
        if (hotelLauncher != null) {
            return hotelLauncher;
        }
        Intrinsics.m123828w("hotelLauncher");
        return null;
    }

    @NotNull
    public final FirebaseCrashlyticsLogger getLogger() {
        FirebaseCrashlyticsLogger firebaseCrashlyticsLogger = this.logger;
        if (firebaseCrashlyticsLogger != null) {
            return firebaseCrashlyticsLogger;
        }
        Intrinsics.m123828w("logger");
        return null;
    }

    @NotNull
    public final PackageDeepLinkIntentBuilder getPackageDeepLinkIntentBuilder() {
        PackageDeepLinkIntentBuilder packageDeepLinkIntentBuilder = this.packageDeepLinkIntentBuilder;
        if (packageDeepLinkIntentBuilder != null) {
            return packageDeepLinkIntentBuilder;
        }
        Intrinsics.m123828w("packageDeepLinkIntentBuilder");
        return null;
    }

    @NotNull
    public final PackageNavUtils getPackageNavUtils() {
        PackageNavUtils packageNavUtils = this.packageNavUtils;
        if (packageNavUtils != null) {
            return packageNavUtils;
        }
        Intrinsics.m123828w("packageNavUtils");
        return null;
    }

    @NotNull
    public final SearchFormHelper getSearchFormHelper() {
        SearchFormHelper searchFormHelper = this.searchFormHelper;
        if (searchFormHelper != null) {
            return searchFormHelper;
        }
        Intrinsics.m123828w("searchFormHelper");
        return null;
    }

    @NotNull
    public final SearchFormLogHelper getSearchFormLogHelper() {
        SearchFormLogHelper searchFormLogHelper = this.searchFormLogHelper;
        if (searchFormLogHelper != null) {
            return searchFormLogHelper;
        }
        Intrinsics.m123828w("searchFormLogHelper");
        return null;
    }

    @NotNull
    public final SearchFormParamsManager getSearchFormParamsManager() {
        SearchFormParamsManager searchFormParamsManager = this.searchFormParamsManager;
        if (searchFormParamsManager != null) {
            return searchFormParamsManager;
        }
        Intrinsics.m123828w("searchFormParamsManager");
        return null;
    }

    @NotNull
    public final StringSource getStringSource() {
        StringSource stringSource = this.stringSource;
        if (stringSource != null) {
            return stringSource;
        }
        Intrinsics.m123828w("stringSource");
        return null;
    }

    @NotNull
    public final C4095g1.c getViewModelProvider() {
        C4095g1.c cVar = this.viewModelProvider;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelProvider");
        return null;
    }

    @Override // com.expedia.bookings.shoppingpath.Hilt_ShoppingPathActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C9869R.layout.shopping_path_activity);
        getViewModel().startHotelPerformanceTracker();
        View viewFindViewById = findViewById(C9869R.id.searchform_composeview);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        displayLodgingSearchForm((ComposeView) viewFindViewById);
    }

    public final void setHotelLauncher(@NotNull HotelLauncher hotelLauncher) {
        Intrinsics.checkNotNullParameter(hotelLauncher, "<set-?>");
        this.hotelLauncher = hotelLauncher;
    }

    public final void setLogger(@NotNull FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        Intrinsics.checkNotNullParameter(firebaseCrashlyticsLogger, "<set-?>");
        this.logger = firebaseCrashlyticsLogger;
    }

    public final void setPackageDeepLinkIntentBuilder(@NotNull PackageDeepLinkIntentBuilder packageDeepLinkIntentBuilder) {
        Intrinsics.checkNotNullParameter(packageDeepLinkIntentBuilder, "<set-?>");
        this.packageDeepLinkIntentBuilder = packageDeepLinkIntentBuilder;
    }

    public final void setPackageNavUtils(@NotNull PackageNavUtils packageNavUtils) {
        Intrinsics.checkNotNullParameter(packageNavUtils, "<set-?>");
        this.packageNavUtils = packageNavUtils;
    }

    public final void setSearchFormHelper(@NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(searchFormHelper, "<set-?>");
        this.searchFormHelper = searchFormHelper;
    }

    public final void setSearchFormLogHelper(@NotNull SearchFormLogHelper searchFormLogHelper) {
        Intrinsics.checkNotNullParameter(searchFormLogHelper, "<set-?>");
        this.searchFormLogHelper = searchFormLogHelper;
    }

    public final void setSearchFormParamsManager(@NotNull SearchFormParamsManager searchFormParamsManager) {
        Intrinsics.checkNotNullParameter(searchFormParamsManager, "<set-?>");
        this.searchFormParamsManager = searchFormParamsManager;
    }

    public final void setStringSource(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "<set-?>");
        this.stringSource = stringSource;
    }

    public final void setViewModelProvider(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelProvider = cVar;
    }

    public static /* synthetic */ void getViewModelProvider$annotations() {
    }
}
