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
import com.expedia.hotels.searchresults.LodgingSearchResultsToolbarKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import hq2.InterfaceC32732k;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90445k;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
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
import nd3.EGDSToolBarActionElement;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: LodgingSearchResultsToolbar.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aO\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u0011²\u0006\u000e\u0010\u000e\u001a\u00020\r8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/HotelResultsViewModel;", "viewModel", "Lnd3/a;", "tripsActionElement", "Lkotlin/Function0;", "", "onTripsButtonClicked", "onBackButtonClicked", "Lkotlin/Function1;", "Lhq2/k;", "onPlaybackAction", "LodgingSearchResultsToolbarComponent", "(Lcom/expedia/hotels/searchresults/HotelResultsViewModel;Lnd3/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "isVisible", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "lodgingSearchParams", "hotels_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LodgingSearchResultsToolbarKt {

    /* compiled from: LodgingSearchResultsToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.hotels.searchresults.LodgingSearchResultsToolbarKt$LodgingSearchResultsToolbarComponent$1 */
    public static final class C156441 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $onBackButtonClicked;
        final /* synthetic */ Function1<InterfaceC32732k, Unit> $onPlaybackAction;
        final /* synthetic */ Function0<Unit> $onTripsButtonClicked;
        final /* synthetic */ EGDSToolBarActionElement $tripsActionElement;
        final /* synthetic */ HotelResultsViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        public C156441(HotelResultsViewModel hotelResultsViewModel, Function0<Unit> function0, EGDSToolBarActionElement eGDSToolBarActionElement, Function0<Unit> function02, Function1<? super InterfaceC32732k, Unit> function1) {
            this.$viewModel = hotelResultsViewModel;
            this.$onBackButtonClicked = function0;
            this.$tripsActionElement = eGDSToolBarActionElement;
            this.$onTripsButtonClicked = function02;
            this.$onPlaybackAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$1(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final HotelSearchParams invoke$lambda$3(InterfaceC53426d3<? extends HotelSearchParams> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4(InterfaceC74590v interfaceC74590v, Function0 function0, EGDSToolBarActionElement it) {
            Intrinsics.checkNotNullParameter(it, "it");
            InterfaceC74590v.a.m234672f(interfaceC74590v, "App.Hotel.Search.TripsIcon.Selected", "TripsIcon.Selected", null, null, 12, null);
            function0.invoke();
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
                C3049b.m12472S(1671723140, i14, -1, "com.expedia.hotels.searchresults.LodgingSearchResultsToolbarComponent.<anonymous> (LodgingSearchResultsToolbar.kt:39)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U()));
            interfaceC3048a.mo12271u(-1090188803);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(this.$viewModel.getSearchFormParamsManager().getSrpPlaybackHotelSearchParams(), null, interfaceC3048a, 0, 1);
            List listM123533t = C41063f.m123533t("PREFILL_PROPERTY_NAME");
            if (this.$viewModel.isFlexDateWithOneMonthDurationEnabled()) {
                listM123533t.add("ADDITIONAL_FLEX_NIGHTS_OPTIONS");
            }
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7561E(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), C18516a.f60310a.m46865F0(interfaceC3048a, C18516a.f60311b), null, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM6778d, 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 5, null);
            Function0<Unit> function0 = this.$onBackButtonClicked;
            EGDSToolBarActionElement eGDSToolBarActionElement = this.$tripsActionElement;
            final Function0<Unit> function02 = this.$onTripsButtonClicked;
            HotelResultsViewModel hotelResultsViewModel = this.$viewModel;
            Function1<InterfaceC32732k, Unit> function1 = this.$onPlaybackAction;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
            interfaceC3048a.mo12271u(887323901);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590vM234673a) | interfaceC3048a.mo12268t(function02);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.hotels.searchresults.o2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LodgingSearchResultsToolbarKt.C156441.invoke$lambda$6$lambda$5$lambda$4(interfaceC74590vM234673a, function02, (EGDSToolBarActionElement) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C90445k.m228685d(function0, eGDSToolBarActionElement, (Function1) objMo12199O2, C76975c.m241308e(-734120771, true, new C15645x9e700dee(hotelResultsViewModel, interfaceC53449i1, interfaceC53426d3M167615b, listM123533t, function1), interfaceC3048a, 54), interfaceC3048a, 3072);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void LodgingSearchResultsToolbarComponent(@NotNull final HotelResultsViewModel viewModel, @NotNull final EGDSToolBarActionElement tripsActionElement, @NotNull final Function0<Unit> onTripsButtonClicked, @NotNull final Function0<Unit> onBackButtonClicked, @NotNull final Function1<? super InterfaceC32732k, Unit> onPlaybackAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(tripsActionElement, "tripsActionElement");
        Intrinsics.checkNotNullParameter(onTripsButtonClicked, "onTripsButtonClicked");
        Intrinsics.checkNotNullParameter(onBackButtonClicked, "onBackButtonClicked");
        Intrinsics.checkNotNullParameter(onPlaybackAction, "onPlaybackAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1053221098);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tripsActionElement) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onTripsButtonClicked) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBackButtonClicked) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onPlaybackAction) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1053221098, i15, -1, "com.expedia.hotels.searchresults.LodgingSearchResultsToolbarComponent (LodgingSearchResultsToolbar.kt:37)");
            }
            kotlin.Function0.m31516e(C76975c.m241308e(1671723140, true, new C156441(viewModel, onBackButtonClicked, tripsActionElement, onTripsButtonClicked, onPlaybackAction), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.searchresults.n2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LodgingSearchResultsToolbarKt.LodgingSearchResultsToolbarComponent$lambda$0(viewModel, tripsActionElement, onTripsButtonClicked, onBackButtonClicked, onPlaybackAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LodgingSearchResultsToolbarComponent$lambda$0(HotelResultsViewModel hotelResultsViewModel, EGDSToolBarActionElement eGDSToolBarActionElement, Function0 function0, Function0 function02, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        LodgingSearchResultsToolbarComponent(hotelResultsViewModel, eGDSToolBarActionElement, function0, function02, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
