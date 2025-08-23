package com.expedia.hotels.searchresults;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.hotels.searchresults.LodgingSearchFormPlaybackKt;
import com.expedia.search.utils.SearchFormParamsManagerKt;
import com.expedia.search.utils.SearchToolsLogger;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.searchtools.forms.lodging.p066v2.state.LodgingPlaybackMode;
import hq2.InterfaceC32732k;
import hq2.LodgingSupportFallbackConfig;
import iq2.C35367n1;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.PropertySearchCriteriaInput;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: LodgingSearchFormPlayback.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n²\u0006\u000e\u0010\t\u001a\u0004\u0018\u00010\b8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/HotelResultsViewModel;", "viewModel", "Lkotlin/Function1;", "Lhq2/k;", "", "onPlaybackAction", "PlaybackComponent", "(Lcom/expedia/hotels/searchresults/HotelResultsViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "lodgingSearchParams", "hotels_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LodgingSearchFormPlaybackKt {

    /* compiled from: LodgingSearchFormPlayback.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.hotels.searchresults.LodgingSearchFormPlaybackKt$PlaybackComponent$1 */
    public static final class C156431 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<InterfaceC32732k, Unit> $onPlaybackAction;
        final /* synthetic */ HotelResultsViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        public C156431(HotelResultsViewModel hotelResultsViewModel, Function1<? super InterfaceC32732k, Unit> function1) {
            this.$viewModel = hotelResultsViewModel;
            this.$onPlaybackAction = function1;
        }

        private static final HotelSearchParams invoke$lambda$3$lambda$0(InterfaceC53426d3<? extends HotelSearchParams> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(Function1 function1, InterfaceC32732k it) {
            Intrinsics.checkNotNullParameter(it, "it");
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
                C3049b.m12472S(1681325812, i14, -1, "com.expedia.hotels.searchresults.PlaybackComponent.<anonymous> (LodgingSearchFormPlayback.kt:26)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(C1882e.m6778d(C2043r1.m7561E(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), C18516a.f60310a.m46865F0(interfaceC3048a, C18516a.f60311b), null, 2, null), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
            HotelResultsViewModel hotelResultsViewModel = this.$viewModel;
            final Function1<InterfaceC32732k, Unit> function1 = this.$onPlaybackAction;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            List listM123533t = C41063f.m123533t("PREFILL_PROPERTY_NAME");
            if (hotelResultsViewModel.isFlexDateWithOneMonthDurationEnabled()) {
                listM123533t.add("ADDITIONAL_FLEX_NIGHTS_OPTIONS");
            }
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(hotelResultsViewModel.getSearchFormParamsManager().getSrpPlaybackHotelSearchParams(), null, interfaceC3048a, 0, 1);
            SearchToolsLogger logger = hotelResultsViewModel.getSearchFormLogHelper().getLogger();
            PropertySearchCriteriaInput propertyCriteriaInput = SearchFormParamsManagerKt.toPropertyCriteriaInput(invoke$lambda$3$lambda$0(interfaceC53426d3M167615b));
            LodgingSupportFallbackConfig lodgingSupportFallbackConfig = new LodgingSupportFallbackConfig(hotelResultsViewModel.isVrBrand(), !hotelResultsViewModel.isVrBrand(), false, 4, null);
            LodgingPlaybackMode value = hotelResultsViewModel.getLodgingPlaybackMode().getValue();
            boolean zShouldHotelsResultsUseAutoCompletion = hotelResultsViewModel.shouldHotelsResultsUseAutoCompletion();
            boolean zIsRecentSearchesWithNightsEnabled = hotelResultsViewModel.isRecentSearchesWithNightsEnabled();
            zl2 zl2Var = zl2.f207722r;
            interfaceC3048a.mo12271u(211972784);
            boolean zMo12268t = interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.m2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LodgingSearchFormPlaybackKt.C156431.invoke$lambda$3$lambda$2$lambda$1(function1, (InterfaceC32732k) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C35367n1.m105659t(null, propertyCriteriaInput, listM123533t, null, false, true, value, false, true, lodgingSupportFallbackConfig, true, logger, null, zShouldHotelsResultsUseAutoCompletion, false, zIsRecentSearchesWithNightsEnabled, null, (Function1) objMo12199O, 0, zl2Var, null, interfaceC3048a, (LodgingSupportFallbackConfig.f123196d << 27) | 100884480, (SearchToolsLogger.$stable << 3) | 805306374, 0, 1396873);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void PlaybackComponent(@NotNull final HotelResultsViewModel viewModel, @NotNull final Function1<? super InterfaceC32732k, Unit> onPlaybackAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onPlaybackAction, "onPlaybackAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-70879014);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onPlaybackAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-70879014, i15, -1, "com.expedia.hotels.searchresults.PlaybackComponent (LodgingSearchFormPlayback.kt:24)");
            }
            kotlin.Function0.m31516e(C76975c.m241308e(1681325812, true, new C156431(viewModel, onPlaybackAction), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.searchresults.l2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LodgingSearchFormPlaybackKt.PlaybackComponent$lambda$0(viewModel, onPlaybackAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlaybackComponent$lambda$0(HotelResultsViewModel hotelResultsViewModel, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PlaybackComponent(hotelResultsViewModel, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
