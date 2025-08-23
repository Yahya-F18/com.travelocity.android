package l02;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ge.EgdsGalleryCarousel;
import ge.IncentivesMediaItemFragment;
import java.util.Iterator;
import java.util.List;
import jo.DiscoveryCard;
import jo.DiscoveryCollectionTripsSaveItemFragment;
import jo.DiscoveryIncentivesMediaFragment;
import jo.DiscoveryIncentivesMediaTileFragment;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n02.InterfaceC53526a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62203e;
import r02.C63526g;
import s30.TripsSaveItem;
import x02.C81263e;
import yz1.C86394b;
import yz1.EnumC86395c;

/* compiled from: DiscoveryMediaSection.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aO\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a3\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002"}, m122960d2 = {"", "pageIndex", "", "singleCardIdentifier", "Ljo/l5;", "discoveryIncentivesMediaTileFragment", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "Ln02/a;", "onClickStreamEvent", "g", "(ILjava/lang/String;Ljo/l5;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ljo/f3;", "tripsSaveItemFragment", "p", "(Ljo/f3;Lkotlin/jvm/functions/Function1;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "o", "(Ljo/l5;ILkotlin/jvm/functions/Function1;)V", "Ljo/b2;", "discoveryCardData", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l02.r0 */
/* loaded from: classes19.dex */
public final class C42612r0 {
    /* renamed from: g */
    public static final void m134243g(final int i14, @NotNull final String singleCardIdentifier, @NotNull final DiscoveryIncentivesMediaTileFragment discoveryIncentivesMediaTileFragment, @NotNull final Function1<? super AbstractC7318s, Unit> interaction, @NotNull final Function1<? super InterfaceC53526a, Unit> onClickStreamEvent, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Modifier.Companion companion;
        int i17;
        int i18;
        DiscoveryCollectionTripsSaveItemFragment.SavedTrips savedTrips;
        Intrinsics.checkNotNullParameter(singleCardIdentifier, "singleCardIdentifier");
        Intrinsics.checkNotNullParameter(discoveryIncentivesMediaTileFragment, "discoveryIncentivesMediaTileFragment");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(onClickStreamEvent, "onClickStreamEvent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(392142433);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(singleCardIdentifier) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(discoveryIncentivesMediaTileFragment) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClickStreamEvent) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(392142433, i16, -1, "com.eg.shareduicomponents.discovery.mediaItem.DiscoveryMediaSection (DiscoveryMediaSection.kt:34)");
            }
            interfaceC3048aMo12172C.mo12271u(1185892267);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(discoveryIncentivesMediaTileFragment);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53493s2.m167617d(new Function0() { // from class: l02.l0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C42612r0.m134244h(discoveryIncentivesMediaTileFragment);
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "Discovery Card Media Container " + singleCardIdentifier);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            DiscoveryCard discoveryCardM134250n = m134250n(interfaceC53426d3);
            EnumC62199a enumC62199a = EnumC62199a.f247569f;
            Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "Discovery Card Image Image " + singleCardIdentifier);
            EGDSImageRoundCorner eGDSImageRoundCorner = new EGDSImageRoundCorner(EnumC62203e.f247604e, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-660062531);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion5 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion5.m12453a()) {
                objMo12199O2 = new Function0() { // from class: l02.m0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C42612r0.m134246j();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-660063555);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion5.m12453a()) {
                objMo12199O3 = new Function0() { // from class: l02.n0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C42612r0.m134247k();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function0 function02 = (Function0) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-660060297);
            int i19 = i16 & 57344;
            boolean zMo12203Q = (i19 == 16384) | interfaceC3048aMo12172C.mo12203Q(discoveryIncentivesMediaTileFragment);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion5.m12453a()) {
                objMo12199O4 = new Function1() { // from class: l02.o0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42612r0.m134248l(discoveryIncentivesMediaTileFragment, onClickStreamEvent, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C42587f.m134182e(discoveryCardM134250n, eGDSImageRoundCorner, modifierM15206a2, null, enumC62199a, i14, function0, function02, (Function1) objMo12199O4, false, interfaceC3048aMo12172C, ((i16 << 15) & 458752) | 14180400, 520);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12271u(-660050534);
            DiscoveryIncentivesMediaFragment.SaveTripItem saveTripItem = discoveryIncentivesMediaTileFragment.getMedia().getDiscoveryIncentivesMediaFragment().getSaveTripItem();
            final DiscoveryCollectionTripsSaveItemFragment discoveryCollectionTripsSaveItemFragment = saveTripItem != null ? saveTripItem.getDiscoveryCollectionTripsSaveItemFragment() : null;
            TripsSaveItem tripsSaveItem = (discoveryCollectionTripsSaveItemFragment == null || (savedTrips = discoveryCollectionTripsSaveItemFragment.getSavedTrips()) == null) ? null : savedTrips.getTripsSaveItem();
            interfaceC3048aMo12172C.mo12271u(-660047541);
            if (tripsSaveItem == null) {
                companion = companion2;
                i18 = 0;
                i17 = i16;
            } else {
                Modifier modifierM7348k = C1998d1.m7348k(c2024l.mo7508d(companion2, companion3.m12811n()), C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
                interfaceC3048aMo12172C.mo12271u(-1666012594);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(discoveryCollectionTripsSaveItemFragment) | (i19 == 16384);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O5 == companion5.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: l02.p0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C42612r0.m134245i(discoveryCollectionTripsSaveItemFragment, onClickStreamEvent);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                companion = companion2;
                TripsSaveItem tripsSaveItem2 = tripsSaveItem;
                i17 = i16;
                i18 = 0;
                C81263e.m256927c(tripsSaveItem2, modifierM7348k, interaction, (Function0) objMo12199O5, singleCardIdentifier, interfaceC3048aMo12172C, ((i16 >> 3) & 896) | ((i16 << 9) & 57344), 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-660025200);
            List<DiscoveryIncentivesMediaFragment.Badge> listM111907a = discoveryIncentivesMediaTileFragment.getMedia().getDiscoveryIncentivesMediaFragment().m111907a();
            Modifier modifierM7348k2 = C1998d1.m7348k(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), companion3.m12809l(), interfaceC3048aMo12172C, i18);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i18);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k2);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-1666000591);
            Iterator<T> it = listM111907a.iterator();
            while (true) {
                int i24 = i18;
                if (!it.hasNext()) {
                    break;
                }
                i18 = i24 + 1;
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C86394b.m271118b(((DiscoveryIncentivesMediaFragment.Badge) it.next()).getEgdsBadge(), EnumC86395c.f356559d, singleCardIdentifier, i24, null, C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), interfaceC3048a2, ((i17 << 3) & 896) | 24624, 0);
                interfaceC3048aMo12172C = interfaceC3048a2;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            Unit unit2 = Unit.f159932a;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l02.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42612r0.m134249m(i14, singleCardIdentifier, discoveryIncentivesMediaTileFragment, interaction, onClickStreamEvent, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final DiscoveryCard m134244h(DiscoveryIncentivesMediaTileFragment discoveryIncentivesMediaTileFragment) {
        return C63526g.m197802q(discoveryIncentivesMediaTileFragment, null, 1, null);
    }

    /* renamed from: i */
    public static final Unit m134245i(DiscoveryCollectionTripsSaveItemFragment discoveryCollectionTripsSaveItemFragment, Function1 function1) {
        m134252p(discoveryCollectionTripsSaveItemFragment, function1);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m134246j() {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m134247k() {
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m134248l(DiscoveryIncentivesMediaTileFragment discoveryIncentivesMediaTileFragment, Function1 function1, int i14) {
        m134251o(discoveryIncentivesMediaTileFragment, i14, function1);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m134249m(int i14, String str, DiscoveryIncentivesMediaTileFragment discoveryIncentivesMediaTileFragment, Function1 function1, Function1 function12, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m134243g(i14, str, discoveryIncentivesMediaTileFragment, function1, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final DiscoveryCard m134250n(InterfaceC53426d3<DiscoveryCard> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: o */
    public static final void m134251o(DiscoveryIncentivesMediaTileFragment discoveryIncentivesMediaTileFragment, int i14, Function1<? super InterfaceC53526a, Unit> function1) {
        IncentivesMediaItemFragment incentivesMediaItemFragment;
        IncentivesMediaItemFragment.PresentedAnalytics presentedAnalytics;
        EgdsGalleryCarousel.Medium medium = (EgdsGalleryCarousel.Medium) CollectionsKt.m123365x0(discoveryIncentivesMediaTileFragment.getMedia().getDiscoveryIncentivesMediaFragment().getGallery().getEgdsGalleryCarousel().m88563b(), i14);
        function1.invoke(new InterfaceC53526a.i((medium == null || (incentivesMediaItemFragment = medium.getIncentivesMediaItemFragment()) == null || (presentedAnalytics = incentivesMediaItemFragment.getPresentedAnalytics()) == null) ? null : presentedAnalytics.getCollectionClickstreamAnalytics()));
    }

    /* renamed from: p */
    public static final void m134252p(DiscoveryCollectionTripsSaveItemFragment discoveryCollectionTripsSaveItemFragment, Function1<? super InterfaceC53526a, Unit> function1) {
        DiscoveryCollectionTripsSaveItemFragment.SelectedAnalytics selectedAnalytics = discoveryCollectionTripsSaveItemFragment.getSelectedAnalytics();
        function1.invoke(new InterfaceC53526a.n(selectedAnalytics != null ? selectedAnalytics.getCollectionClickstreamAnalytics() : null));
    }
}
