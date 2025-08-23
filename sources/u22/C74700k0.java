package u22;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import v22.AncillaryOptions;
import v22.AncillaryPerTravellerListData;
import v22.JourneySelection;
import v22.TravelerAncillary;

/* compiled from: FlightAncillaryPerTravellerFragment.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001aC\u0010\r\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001aE\u0010\u0013\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a?\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"", "Lv22/c;", "ancillaryPerTravellerList", "", "journeyIndex", "Lv22/n;", "journeySelection", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/i1;", "Lw1/a;", "toggleMutableState", "", PhoneLaunchActivity.TAG, "(Ljava/util/List;ILv22/n;Landroidx/compose/ui/Modifier;Ln0/i1;Landroidx/compose/runtime/a;I)V", "travelerIndex", "Lv22/q;", "travelerAncillary", "travellerSize", "h", "(Ljava/util/List;IILv22/q;ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "ancillaryPerTravellerListData", "d", "(Lv22/c;IILv22/q;ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u22.k0 */
/* loaded from: classes19.dex */
public final class C74700k0 {

    /* compiled from: FlightAncillaryPerTravellerFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u22.k0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f302039a;

        static {
            int[] iArr = new int[EnumC78664a.values().length];
            try {
                iArr[EnumC78664a.Off.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f302039a = iArr;
        }
    }

    /* renamed from: d */
    public static final void m234888d(@NotNull final AncillaryPerTravellerListData ancillaryPerTravellerListData, final int i14, final int i15, @NotNull final TravelerAncillary travelerAncillary, final int i16, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i17) throws Resources.NotFoundException {
        int i18;
        int i19;
        int i24;
        Intrinsics.checkNotNullParameter(ancillaryPerTravellerListData, "ancillaryPerTravellerListData");
        Intrinsics.checkNotNullParameter(travelerAncillary, "travelerAncillary");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1824496849);
        if ((i17 & 6) == 0) {
            i18 = (interfaceC3048aMo12172C.mo12203Q(ancillaryPerTravellerListData) ? 4 : 2) | i17;
        } else {
            i18 = i17;
        }
        if ((i17 & 48) == 0) {
            i19 = i14;
            i18 |= interfaceC3048aMo12172C.mo12283y(i19) ? 32 : 16;
        } else {
            i19 = i14;
        }
        if ((i17 & 384) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12283y(i15) ? 256 : 128;
        }
        if ((i17 & 3072) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(travelerAncillary) ? 2048 : 1024;
        }
        if ((i17 & 24576) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12283y(i16) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i17 & 196608) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 131072 : 65536;
        }
        if ((74899 & i18) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1824496849, i18, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.FlightAncillaryPerTravellerExpanded (FlightAncillaryPerTravellerFragment.kt:101)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i25 = C18518c.f60318b;
            Modifier modifierM7561E = C2043r1.m7561E(C1998d1.m7350m(modifier, c18518c.m48144E5(interfaceC3048aMo12172C, i25), 0.0f, 2, null), null, false, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String travellerIdentifier = ancillaryPerTravellerListData.getTravellerIdentifier();
            interfaceC3048aMo12172C.mo12271u(1277361190);
            if (travellerIdentifier == null) {
                i24 = 0;
            } else {
                i24 = 0;
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, c18518c.m48517z5(interfaceC3048aMo12172C, i25)), interfaceC3048aMo12172C, 0);
                C18400a1.m45686b(travellerIdentifier, AbstractC52077e.i.f208233b, null, null, false, null, null, 0, interfaceC3048aMo12172C, AbstractC52077e.i.f208242k << 3, 252);
            }
            interfaceC3048aMo12172C.mo12262r();
            String errorMessage = ancillaryPerTravellerListData.getErrorMessage();
            interfaceC3048aMo12172C.mo12271u(1277367893);
            if (errorMessage != null) {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, c18518c.m48517z5(interfaceC3048aMo12172C, i25)), interfaceC3048aMo12172C, i24);
                C18465v0.m46468a(errorMessage, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            }
            interfaceC3048aMo12172C.mo12262r();
            List<AncillaryOptions> listM242363a = ancillaryPerTravellerListData.m242363a();
            interfaceC3048aMo12172C.mo12271u(1277377469);
            if (listM242363a != null) {
                C74714r0.m234933c(ancillaryPerTravellerListData, i19, i15, travelerAncillary.m242408a(), i16, true, null, interfaceC3048aMo12172C, (i18 & 14) | 196608 | (i18 & 112) | (i18 & 896) | (57344 & i18), 64);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74700k0.m234889e(ancillaryPerTravellerListData, i14, i15, travelerAncillary, i16, modifier, i17, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m234889e(AncillaryPerTravellerListData ancillaryPerTravellerListData, int i14, int i15, TravelerAncillary travelerAncillary, int i16, Modifier modifier, int i17, InterfaceC3048a interfaceC3048a, int i18) throws Resources.NotFoundException {
        m234888d(ancillaryPerTravellerListData, i14, i15, travelerAncillary, i16, modifier, interfaceC3048a, C53512x1.m167679a(i17 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m234890f(@NotNull final List<AncillaryPerTravellerListData> ancillaryPerTravellerList, final int i14, @NotNull final JourneySelection journeySelection, @NotNull final Modifier modifier, @NotNull final InterfaceC53449i1<EnumC78664a> toggleMutableState, InterfaceC3048a interfaceC3048a, final int i15) {
        Modifier modifier2 = modifier;
        Intrinsics.checkNotNullParameter(ancillaryPerTravellerList, "ancillaryPerTravellerList");
        Intrinsics.checkNotNullParameter(journeySelection, "journeySelection");
        Intrinsics.checkNotNullParameter(modifier2, "modifier");
        Intrinsics.checkNotNullParameter(toggleMutableState, "toggleMutableState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2125378220);
        int i16 = (i15 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(ancillaryPerTravellerList) ? 4 : 2) | i15 : i15;
        int i17 = i14;
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(journeySelection) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier2) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(toggleMutableState) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2125378220, i16, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.FlightAncillaryPerTravellerFragment (FlightAncillaryPerTravellerFragment.kt:28)");
            }
            int size = ancillaryPerTravellerList.size();
            if (a.f302039a[toggleMutableState.getValue().ordinal()] == 1) {
                interfaceC3048aMo12172C.mo12271u(-316398515);
                int i18 = 0;
                for (Object obj : ancillaryPerTravellerList) {
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        C41063f.m123537x();
                    }
                    m234888d((AncillaryPerTravellerListData) obj, i17, i18, journeySelection.m242401a().get(i18), size, modifier2, interfaceC3048aMo12172C, (i16 & 112) | ((i16 << 6) & 458752));
                    i17 = i14;
                    modifier2 = modifier;
                    i18 = i19;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-315891758);
                m234892h(ancillaryPerTravellerList, i14, 0, (TravelerAncillary) CollectionsKt.m123361v0(journeySelection.m242401a()), size, modifier, interfaceC3048aMo12172C, (i16 & 14) | 384 | (i16 & 112) | ((i16 << 6) & 458752));
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C74700k0.m234891g(ancillaryPerTravellerList, i14, journeySelection, modifier, toggleMutableState, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m234891g(List list, int i14, JourneySelection journeySelection, Modifier modifier, InterfaceC53449i1 interfaceC53449i1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m234890f(list, i14, journeySelection, modifier, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m234892h(@NotNull final List<AncillaryPerTravellerListData> ancillaryPerTravellerList, final int i14, final int i15, @NotNull final TravelerAncillary travelerAncillary, final int i16, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i17) throws Resources.NotFoundException {
        int i18;
        int i19;
        Intrinsics.checkNotNullParameter(ancillaryPerTravellerList, "ancillaryPerTravellerList");
        Intrinsics.checkNotNullParameter(travelerAncillary, "travelerAncillary");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2120649317);
        if ((i17 & 6) == 0) {
            i18 = (interfaceC3048aMo12172C.mo12203Q(ancillaryPerTravellerList) ? 4 : 2) | i17;
        } else {
            i18 = i17;
        }
        if ((i17 & 48) == 0) {
            i19 = i14;
            i18 |= interfaceC3048aMo12172C.mo12283y(i19) ? 32 : 16;
        } else {
            i19 = i14;
        }
        if ((i17 & 384) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12283y(i15) ? 256 : 128;
        }
        if ((i17 & 3072) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(travelerAncillary) ? 2048 : 1024;
        }
        if ((i17 & 24576) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12283y(i16) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i17 & 196608) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 131072 : 65536;
        }
        if ((74899 & i18) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2120649317, i18, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.FlightAncillaryPerTravellerNotExpanded (FlightAncillaryPerTravellerFragment.kt:65)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            Modifier modifierM7561E = C2043r1.m7561E(C1998d1.m7350m(modifier, c18518c.m48144E5(interfaceC3048aMo12172C, i24), 0.0f, 2, null), null, false, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AncillaryPerTravellerListData ancillaryPerTravellerListData = (AncillaryPerTravellerListData) CollectionsKt.m123361v0(ancillaryPerTravellerList);
            String errorMessage = ancillaryPerTravellerListData.getErrorMessage();
            interfaceC3048aMo12172C.mo12271u(-1258790176);
            if (errorMessage != null) {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, c18518c.m48517z5(interfaceC3048aMo12172C, i24)), interfaceC3048aMo12172C, 0);
                C18465v0.m46468a(errorMessage, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            }
            interfaceC3048aMo12172C.mo12262r();
            List<AncillaryOptions> listM242363a = ancillaryPerTravellerListData.m242363a();
            interfaceC3048aMo12172C.mo12271u(-1258780863);
            if (listM242363a != null) {
                C74714r0.m234933c(ancillaryPerTravellerListData, i19, i15, travelerAncillary.m242408a(), i16, false, null, interfaceC3048aMo12172C, (i18 & 112) | 196608 | (i18 & 896) | (i18 & 57344), 64);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74700k0.m234893i(ancillaryPerTravellerList, i14, i15, travelerAncillary, i16, modifier, i17, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m234893i(List list, int i14, int i15, TravelerAncillary travelerAncillary, int i16, Modifier modifier, int i17, InterfaceC3048a interfaceC3048a, int i18) throws Resources.NotFoundException {
        m234892h(list, i14, i15, travelerAncillary, i16, modifier, interfaceC3048a, C53512x1.m167679a(i17 | 1));
        return Unit.f159932a;
    }
}
