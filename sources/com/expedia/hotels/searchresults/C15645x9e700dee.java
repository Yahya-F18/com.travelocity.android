package com.expedia.hotels.searchresults;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.hotels.searchresults.C15645x9e700dee;
import com.expedia.hotels.searchresults.LodgingSearchResultsToolbarKt;
import com.expedia.search.utils.SearchFormParamsManagerKt;
import com.expedia.search.utils.SearchToolsLogger;
import com.expediagroup.egds.tokens.C18516a;
import fq2.C27879f;
import hq2.InterfaceC32732k;
import hq2.LodgingSupportFallbackConfig;
import iq2.C35367n1;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.PropertySearchCriteriaInput;
import md0.zl2;
import p658v0.C76975c;

/* compiled from: LodgingSearchResultsToolbar.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expedia.hotels.searchresults.LodgingSearchResultsToolbarKt$LodgingSearchResultsToolbarComponent$1$1$2 */
/* loaded from: classes5.dex */
public final class C15645x9e700dee implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ List<String> $features;
    final /* synthetic */ InterfaceC53449i1<Boolean> $isVisible$delegate;
    final /* synthetic */ InterfaceC53426d3<HotelSearchParams> $lodgingSearchParams$delegate;
    final /* synthetic */ Function1<InterfaceC32732k, Unit> $onPlaybackAction;
    final /* synthetic */ HotelResultsViewModel $viewModel;

    /* compiled from: LodgingSearchResultsToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.hotels.searchresults.LodgingSearchResultsToolbarKt$LodgingSearchResultsToolbarComponent$1$1$2$3, reason: invalid class name */
    public static final class AnonymousClass3 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ List<String> $features;
        final /* synthetic */ InterfaceC53449i1<Boolean> $isVisible$delegate;
        final /* synthetic */ InterfaceC53426d3<HotelSearchParams> $lodgingSearchParams$delegate;
        final /* synthetic */ Function1<InterfaceC32732k, Unit> $onPlaybackAction;
        final /* synthetic */ HotelResultsViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(HotelResultsViewModel hotelResultsViewModel, List<String> list, Function1<? super InterfaceC32732k, Unit> function1, InterfaceC53426d3<? extends HotelSearchParams> interfaceC53426d3, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.$viewModel = hotelResultsViewModel;
            this.$features = list;
            this.$onPlaybackAction = function1;
            this.$lodgingSearchParams$delegate = interfaceC53426d3;
            this.$isVisible$delegate = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC32732k it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((it instanceof InterfaceC32732k.b) || (it instanceof InterfaceC32732k.OnSearch)) {
                LodgingSearchResultsToolbarKt.C156441.invoke$lambda$2(interfaceC53449i1, false);
            }
            function1.invoke(it);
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
                C3049b.m12472S(-582597205, i14, -1, "com.expedia.hotels.searchresults.LodgingSearchResultsToolbarComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LodgingSearchResultsToolbar.kt:67)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7571f(companion, 0.0f, 1, null), C18516a.f60310a.m46865F0(interfaceC3048a, C18516a.f60311b), null, 2, null);
            HotelResultsViewModel hotelResultsViewModel = this.$viewModel;
            List<String> list = this.$features;
            final Function1<InterfaceC32732k, Unit> function1 = this.$onPlaybackAction;
            InterfaceC53426d3<HotelSearchParams> interfaceC53426d3 = this.$lodgingSearchParams$delegate;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$isVisible$delegate;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            PropertySearchCriteriaInput propertyCriteriaInput = SearchFormParamsManagerKt.toPropertyCriteriaInput(LodgingSearchResultsToolbarKt.C156441.invoke$lambda$3(interfaceC53426d3));
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            SearchToolsLogger logger = hotelResultsViewModel.getSearchFormLogHelper().getLogger();
            LodgingSupportFallbackConfig lodgingSupportFallbackConfig = new LodgingSupportFallbackConfig(hotelResultsViewModel.isVrBrand(), !hotelResultsViewModel.isVrBrand(), false, 4, null);
            String strFetch = hotelResultsViewModel.getStringSource().fetch(C10001R.string.hotel_search_toolbar_title_stays);
            boolean zShouldHotelsResultsUseAutoCompletion = hotelResultsViewModel.shouldHotelsResultsUseAutoCompletion();
            boolean zIsRecentSearchesWithNightsEnabled = hotelResultsViewModel.isRecentSearchesWithNightsEnabled();
            zl2 zl2Var = zl2.f207722r;
            interfaceC3048a.mo12271u(491650948);
            boolean zMo12268t = interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.r2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C15645x9e700dee.AnonymousClass3.invoke$lambda$2$lambda$1$lambda$0(function1, interfaceC53449i1, (InterfaceC32732k) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C35367n1.m105659t(modifierM7571f, propertyCriteriaInput, list, strFetch, false, false, null, false, true, lodgingSupportFallbackConfig, true, logger, null, zShouldHotelsResultsUseAutoCompletion, false, zIsRecentSearchesWithNightsEnabled, null, (Function1) objMo12199O, 0, zl2Var, null, interfaceC3048a, (LodgingSupportFallbackConfig.f123196d << 27) | 100663302, (SearchToolsLogger.$stable << 3) | 805306374, 0, 1396976);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C15645x9e700dee(HotelResultsViewModel hotelResultsViewModel, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53426d3<? extends HotelSearchParams> interfaceC53426d3, List<String> list, Function1<? super InterfaceC32732k, Unit> function1) {
        this.$viewModel = hotelResultsViewModel;
        this.$isVisible$delegate = interfaceC53449i1;
        this.$lodgingSearchParams$delegate = interfaceC53426d3;
        this.$features = list;
        this.$onPlaybackAction = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        LodgingSearchResultsToolbarKt.C156441.invoke$lambda$2(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
        invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC2035o1 LodgingSearchResultsToolbar, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(LodgingSearchResultsToolbar, "$this$LodgingSearchResultsToolbar");
        if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-734120771, i14, -1, "com.expedia.hotels.searchresults.LodgingSearchResultsToolbarComponent.<anonymous>.<anonymous>.<anonymous> (LodgingSearchResultsToolbar.kt:59)");
        }
        boolean zInvoke$lambda$1 = LodgingSearchResultsToolbarKt.C156441.invoke$lambda$1(this.$isVisible$delegate);
        PropertySearchCriteriaInput propertyCriteriaInput = SearchFormParamsManagerKt.toPropertyCriteriaInput(LodgingSearchResultsToolbarKt.C156441.invoke$lambda$3(this.$lodgingSearchParams$delegate));
        boolean zIsBexColors$hotels_release = this.$viewModel.isBexColors$hotels_release();
        boolean useIconsSearchResultsToolbar$hotels_release = this.$viewModel.getUseIconsSearchResultsToolbar$hotels_release();
        interfaceC3048a.mo12271u(-735022069);
        final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$isVisible$delegate;
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.p2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C15645x9e700dee.invoke$lambda$1$lambda$0(interfaceC53449i1, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-735019973);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.hotels.searchresults.q2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C27879f.m83059f(false, false, zInvoke$lambda$1, function1, null, (Function0) objMo12199O2, zIsBexColors$hotels_release, propertyCriteriaInput, null, useIconsSearchResultsToolbar$hotels_release, null, C76975c.m241308e(-582597205, true, new AnonymousClass3(this.$viewModel, this.$features, this.$onPlaybackAction, this.$lodgingSearchParams$delegate, this.$isVisible$delegate), interfaceC3048a, 54), interfaceC3048a, 199680, 48, 1299);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
