package hu2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.text.C2644v;
import androidx.compose.foundation.text.InterfaceC2642u;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3107c;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import cu2.C20689a;
import ge.EgdsTextInputFieldFragment;
import gu2.AISearchData;
import gu2.C30706f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75356c;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n60.SharedUIAndroid_ExternalAISearchQuery;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p166d2.C21173r;
import p60.TripsUIPill;
import p60.TripsUIRestaurantRecommendationsPrimer;
import p60.TripsUITextInputField;
import p60.TripsUITripAISearchBar;
import p60.TripsUITripAISearchResponse;
import qr1.C62963h;
import rz2.C66903q;
import sb3.IconData;
import t50.TripsUIButton;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: ExternalRecommendationAISearch.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u001a7\u0010\b\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\f\u0010\r\u001aU\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a3\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010 \u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000e2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!\u001a\u001f\u0010&\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010(\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b(\u0010'\u001a\u001f\u0010)\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b)\u0010'¨\u0006-²\u0006\u000e\u0010\u000f\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010+\u001a\u0004\u0018\u00010*8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010,\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ln60/a$b;", "state", "Lkotlin/Function1;", "Lgu2/a;", "", "onSearch", "D", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lp60/z3;", "searchBarData", "u", "(Lp60/z3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "searchText", "onSearchTextChange", "Lkotlin/Function0;", "onSearchButtonClicked", "m", "(Lp60/z3;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lp60/z3$c;", "data", "onClick", "", "isSelected", "F", "(Lp60/z3$c;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;I)V", "input", "", "Lge/ca$c;", "validations", "L", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "Ltz2/v;", "tracking", "Lk50/c;", "clickstreamAnalytics", "J", "(Ltz2/v;Lk50/c;)V", "I", "K", "", "selectedPillIndex", "validationErrorMessage", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hu2.p */
/* loaded from: classes2.dex */
public final class C33098p {
    /* renamed from: A */
    public static final void m98158A(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: B */
    public static final Integer m98159B(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: C */
    public static final void m98160C(InterfaceC53449i1<Integer> interfaceC53449i1, Integer num) {
        interfaceC53449i1.setValue(num);
    }

    /* renamed from: D */
    public static final void m98161D(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_ExternalAISearchQuery.Data>> state, @NotNull final Function1<? super AISearchData, Unit> onSearch, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        SharedUIAndroid_ExternalAISearchQuery.TripsExternalRecommendations tripsExternalRecommendations;
        SharedUIAndroid_ExternalAISearchQuery.ExternalAISearch externalAISearch;
        TripsUITripAISearchResponse tripsUITripAISearchResponse;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onSearch, "onSearch");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1637605959);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSearch) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1637605959, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.ExternalRecommendationAISearch (ExternalRecommendationAISearch.kt:57)");
            }
            SharedUIAndroid_ExternalAISearchQuery.Data dataMo240752a = state.getValue().mo240752a();
            TripsUITripAISearchBar tripsUITripAISearchBar = (dataMo240752a == null || (tripsExternalRecommendations = dataMo240752a.getTripsExternalRecommendations()) == null || (externalAISearch = tripsExternalRecommendations.getExternalAISearch()) == null || (tripsUITripAISearchResponse = externalAISearch.getTripsUITripAISearchResponse()) == null) ? null : tripsUITripAISearchResponse.getTripsUITripAISearchBar();
            if (tripsUITripAISearchBar != null) {
                m98190u(tripsUITripAISearchBar, onSearch, interfaceC3048aMo12172C, i15 & 112);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33098p.m98162E(state, onSearch, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m98162E(InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98161D(interfaceC53426d3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m98163F(@NotNull final TripsUITripAISearchBar.SuggestionPill data, @NotNull final Function1<? super String, Unit> onClick, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Icon icon;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1740307083);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1740307083, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.SuggestionPills (ExternalRecommendationAISearch.kt:182)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            String primary = data.getTripsUIPill().getPrimary();
            if (primary == null) {
                primary = "";
            }
            TripsUIPill.Icon icon2 = data.getTripsUIPill().getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(-30905533);
            Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1) : null;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null);
            interfaceC3048aMo12172C.mo12271u(-30904168);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hu2.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33098p.m98164G(onClick, data, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18439k0.m46044c(primary, z14, modifierM7352o, numM195972m, null, false, null, false, null, (Function0) objMo12199O, interfaceC3048aMo12172C, (i15 >> 3) & 112, 496);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33098p.m98165H(data, onClick, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m98164G(Function1 function1, TripsUITripAISearchBar.SuggestionPill suggestionPill, InterfaceC74590v interfaceC74590v) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        String primary = suggestionPill.getTripsUIPill().getPrimary();
        if (primary == null) {
            primary = "";
        }
        function1.invoke(primary);
        TripsUIPill.SelectAnalytics selectAnalytics = suggestionPill.getTripsUIPill().getSelectAnalytics();
        if (selectAnalytics != null && (tripsUIClickstreamAnalytics = selectAnalytics.getTripsUIClickstreamAnalytics()) != null) {
            m98167J(interfaceC74590v, tripsUIClickstreamAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m98165H(TripsUITripAISearchBar.SuggestionPill suggestionPill, Function1 function1, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98163F(suggestionPill, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m98166I(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C30706f.m91661n(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: J */
    public static final void m98167J(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C30706f.m91662o(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: K */
    public static final void m98168K(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C30706f.m91663p(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: L */
    public static final String m98169L(String str, List<EgdsTextInputFieldFragment.Validation> list) {
        Object next;
        if (list == null) {
            list = C41063f.m123527n();
        }
        List<EgdsTextInputFieldFragment.Validation> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(C20689a.m60623c((EgdsTextInputFieldFragment.Validation) it.next(), str));
        }
        Iterator it4 = arrayList.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
            if (!StringsKt.m130339n0((String) next)) {
                break;
            }
        }
        String str2 = (String) next;
        return str2 == null ? "" : str2;
    }

    /* renamed from: m */
    public static final void m98182m(@NotNull final TripsUITripAISearchBar searchBarData, @NotNull final Function1<? super AISearchData, Unit> onSearch, @NotNull final String searchText, @NotNull final Function1<? super String, Unit> onSearchTextChange, @NotNull final Function0<Unit> onSearchButtonClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(searchBarData, "searchBarData");
        Intrinsics.checkNotNullParameter(onSearch, "onSearch");
        Intrinsics.checkNotNullParameter(searchText, "searchText");
        Intrinsics.checkNotNullParameter(onSearchTextChange, "onSearchTextChange");
        Intrinsics.checkNotNullParameter(onSearchButtonClicked, "onSearchButtonClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-980946953);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(searchBarData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSearch) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(searchText) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSearchTextChange) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSearchButtonClicked) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-980946953, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.AISearchBar (ExternalRecommendationAISearch.kt:118)");
            }
            final EgdsTextInputFieldFragment egdsTextInputFieldFragment = searchBarData.getSearchInput().getTripsUITextInputField().getTextInputField().getEgdsTextInputFieldFragment();
            EgdsTextInputFieldFragment.LeftIcon leftIcon = egdsTextInputFieldFragment.getLeftIcon();
            String token = (leftIcon == null || (icon2 = leftIcon.getIcon()) == null) ? null : icon2.getToken();
            interfaceC3048aMo12172C.mo12271u(245055760);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(245057345);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(245059167);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            C3143y c3143y = (C3143y) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048aMo12172C.mo12231e(C3448c1.m14927h());
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            TripsUIRestaurantRecommendationsPrimer tripsUIRestaurantRecommendationsPrimer = searchBarData.getSearchButton().getTripsUITripAISearchBarButton().getPrimer().getTripsUIRestaurantRecommendationsPrimer();
            String tripId = tripsUIRestaurantRecommendationsPrimer != null ? tripsUIRestaurantRecommendationsPrimer.getTripId() : null;
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            Integer num = numM195972m;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String label = egdsTextInputFieldFragment.getLabel();
            String placeholder = egdsTextInputFieldFragment.getPlaceholder();
            IconData iconData = num == null ? null : new IconData(num.intValue(), null, null, 6, null);
            String strM98183n = m98183n(interfaceC53449i1);
            Modifier modifierM13102a = C3144z.m13102a(InterfaceC2035o1.m7538e(c2038p1, companion2, 1.0f, false, 2, null), c3143y);
            interfaceC3048aMo12172C.mo12271u(-1527513312);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(searchBarData) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: hu2.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33098p.m98185p(searchBarData, tracking, (InterfaceC3114f0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM12936a = C3107c.m12936a(modifierM13102a, (Function1) objMo12199O3);
            interfaceC3048aMo12172C.mo12271u(-1527499522);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC3127m);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: hu2.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33098p.m98186q(interfaceC3127m, (InterfaceC2642u) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2644v c2644v = new C2644v(null, null, null, null, (Function1) objMo12199O4, null, 47, null);
            int iM62158g = C21173r.INSTANCE.m62158g();
            interfaceC3048aMo12172C.mo12271u(-1527521350);
            boolean zMo12203Q3 = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(egdsTextInputFieldFragment);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: hu2.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33098p.m98187r(onSearchTextChange, egdsTextInputFieldFragment, interfaceC53449i1, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = i15;
            boolean z14 = false;
            C75356c.m236281d(label, modifierM12936a, null, searchText, placeholder, strM98183n, null, iconData, null, false, false, false, iM62158g, c2644v, null, null, null, (Function1) objMo12199O5, interfaceC3048aMo12172C, ((i15 << 3) & 7168) | (IconData.f272847d << 21), 384, 118596);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2049t1.m7612a(C2043r1.m7557A(companion2, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
            interfaceC3048a2.mo12271u(-1527489975);
            final TripsUIButton tripsUIButton = searchBarData.getSearchButton().getTripsUITripAISearchBarButton().getButton().getTripsUIPrimaryButton().getTripsUIButton();
            TripsUIButton.Icon icon3 = tripsUIButton.getIcon();
            String token2 = (icon3 == null || (icon = icon3.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048a2.mo12271u(-1527488721);
            Integer numM195972m2 = token2 == null ? null : C62963h.m195972m(token2, null, interfaceC3048a2, 0, 1);
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-1527487261);
            if (numM195972m2 != null) {
                int iIntValue = numM195972m2.intValue();
                AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340253g);
                AbstractC82436f.IconOnly iconOnly = new AbstractC82436f.IconOnly(iIntValue, null, 2, null);
                boolean z15 = StringsKt.m130352t1(searchText).toString().length() > 0 && StringsKt.m130352t1(m98183n(interfaceC53449i1)).toString().length() == 0;
                Modifier modifierM15206a = C3519q2.m15206a(companion2, "AI Search Button");
                interfaceC3048a2.mo12271u(880687623);
                final String str = tripId;
                boolean zMo12268t = ((57344 & i16) == 16384) | interfaceC3048a2.mo12268t(str) | ((i16 & 112) == 32);
                if ((i16 & 896) == 256) {
                    z14 = true;
                }
                boolean zMo12203Q4 = z14 | zMo12268t | interfaceC3048a2.mo12203Q(tripsUIButton) | interfaceC3048a2.mo12203Q(tracking);
                Object objMo12199O6 = interfaceC3048a2.mo12199O();
                if (zMo12203Q4 || objMo12199O6 == companion.m12453a()) {
                    Function0 function0 = new Function0() { // from class: hu2.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33098p.m98188s(onSearchButtonClicked, str, tripsUIButton, onSearch, searchText, tracking);
                        }
                    };
                    interfaceC3048a2.mo12187I(function0);
                    objMo12199O6 = function0;
                }
                interfaceC3048a2.mo12262r();
                EGDSButtonKt.m45618g(primary, (Function0) objMo12199O6, modifierM15206a, iconOnly, null, null, false, z15, false, null, interfaceC3048a2, 390, 880);
                interfaceC3048a2 = interfaceC3048a2;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            Unit unit2 = Unit.f159932a;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33098p.m98189t(searchBarData, onSearch, searchText, onSearchTextChange, onSearchButtonClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final String m98183n(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: o */
    public static final void m98184o(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: p */
    public static final Unit m98185p(TripsUITripAISearchBar tripsUITripAISearchBar, InterfaceC74590v interfaceC74590v, InterfaceC3114f0 focusState) {
        TripsUITextInputField.ClickstreamAnalytics clickstreamAnalytics;
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        Intrinsics.checkNotNullParameter(focusState, "focusState");
        if (focusState.mo12972a() && (clickstreamAnalytics = tripsUITripAISearchBar.getSearchInput().getTripsUITextInputField().getClickstreamAnalytics()) != null && (tripsUIClickstreamAnalytics = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) != null) {
            m98166I(interfaceC74590v, tripsUIClickstreamAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m98186q(InterfaceC3127m interfaceC3127m, InterfaceC2642u KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        InterfaceC3127m.m13023e(interfaceC3127m, false, 1, null);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m98187r(Function1 function1, EgdsTextInputFieldFragment egdsTextInputFieldFragment, InterfaceC53449i1 interfaceC53449i1, String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        function1.invoke(input);
        m98184o(interfaceC53449i1, m98169L(input, egdsTextInputFieldFragment.m87447k()));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m98188s(Function0 function0, String str, TripsUIButton tripsUIButton, Function1 function1, String str2, InterfaceC74590v interfaceC74590v) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        function0.invoke();
        if (str != null) {
            function1.invoke(new AISearchData(C41063f.m123521h(str2), str));
        }
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics = tripsUIButton.getClickstreamAnalytics();
        if (clickstreamAnalytics != null && (tripsUIClickstreamAnalytics = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) != null) {
            m98168K(interfaceC74590v, tripsUIClickstreamAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m98189t(TripsUITripAISearchBar tripsUITripAISearchBar, Function1 function1, String str, Function1 function12, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98182m(tripsUITripAISearchBar, function1, str, function12, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x02b6  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98190u(@org.jetbrains.annotations.NotNull p60.TripsUITripAISearchBar r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super gu2.AISearchData, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hu2.C33098p.m98190u(p60.z3, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: v */
    public static final Unit m98191v(InterfaceC53449i1 interfaceC53449i1) {
        m98160C(interfaceC53449i1, -1);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m98192w(int i14, String str, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Function1 function1, String selectedPill) {
        Intrinsics.checkNotNullParameter(selectedPill, "selectedPill");
        m98160C(interfaceC53449i1, Integer.valueOf(i14));
        m98158A(interfaceC53449i12, "");
        if (str != null) {
            function1.invoke(new AISearchData(C41063f.m123521h(selectedPill), str));
        }
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m98193x(InterfaceC53449i1 interfaceC53449i1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m98158A(interfaceC53449i1, it);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m98194y(TripsUITripAISearchBar tripsUITripAISearchBar, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98190u(tripsUITripAISearchBar, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final String m98195z(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }
}
