package ug2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18462u;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStandardBadge;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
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
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import oc3.ExpandoPeekLink;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qr1.C62963h;
import s72.C68039o;
import sy.LodgingCategorizedUnit;
import tc3.EnumC72105i;
import vb3.AbstractC77610d;

/* compiled from: RoomRatePerks.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a-\u0010\u0016\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u0018\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lsy/i4$b;", "expandoItemsCard", "", "maxItems", "", "l", "(Landroidx/compose/ui/Modifier;Lsy/i4$b;ILandroidx/compose/runtime/a;II)V", "Lug2/d;", "header", "q", "(Lug2/d;Landroidx/compose/runtime/a;I)V", "Lug2/a;", "data", "m", "(Lug2/a;ILandroidx/compose/runtime/a;I)V", "", "Lug2/e;", "items", "Lug2/c;", "expando", "i", "(Ljava/util/List;Lug2/c;ILandroidx/compose/runtime/a;I)V", "s", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ug2.n */
/* loaded from: classes19.dex */
public final class C75619n {

    /* compiled from: RoomRatePerks.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ug2.n$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<RoomRateItem> f306308d;

        /* renamed from: e */
        public final /* synthetic */ int f306309e;

        public a(List<RoomRateItem> list, int i14) {
            this.f306308d = list;
            this.f306309e = i14;
        }

        /* renamed from: a */
        public final void m236929a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1914892350, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.roomrateperks.RoomRateExpando.<anonymous> (RoomRatePerks.kt:121)");
            }
            C75619n.m236926s(CollectionsKt.m123336i1(this.f306308d, this.f306309e), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m236929a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RoomRatePerks.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ug2.n$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<RoomRateItem> f306310d;

        public b(List<RoomRateItem> list) {
            this.f306310d = list;
        }

        /* renamed from: a */
        public final void m236930a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-170950465, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.roomrateperks.RoomRateExpando.<anonymous> (RoomRatePerks.kt:124)");
            }
            C75619n.m236926s(this.f306310d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m236930a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RoomRatePerks.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ug2.n$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RoomRateData f306311d;

        /* renamed from: e */
        public final /* synthetic */ int f306312e;

        public c(RoomRateData roomRateData, int i14) {
            this.f306311d = roomRateData;
            this.f306312e = i14;
        }

        /* renamed from: a */
        public final void m236931a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1760981221, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.roomrateperks.RoomRatePerks.<anonymous> (RoomRatePerks.kt:49)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b));
            RoomRateData roomRateData = this.f306311d;
            int i15 = this.f306312e;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C75619n.m236924q(roomRateData.getHeader(), interfaceC3048a, 0);
            C75619n.m236920m(roomRateData, i15, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m236931a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final void m236916i(@NotNull final List<RoomRateItem> items, @NotNull final RoomRateExpando expando, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(expando, "expando");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(784884814);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(items) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(expando) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(784884814, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.roomrateperks.RoomRateExpando (RoomRatePerks.kt:110)");
            }
            interfaceC3048aMo12172C.mo12271u(798030399);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            boolean zBooleanValue = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
            ExpandoPeekLink expandoPeekLink = new ExpandoPeekLink(EnumC72105i.f289076g, expando.getExpandedLabel(), expando.getCollapsedLabel(), null, null, 24, null);
            interfaceC3048aMo12172C.mo12271u(798045864);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ug2.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C75619n.m236917j(interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18462u.m46435b(zBooleanValue, (Function1) objMo12199O2, expandoPeekLink, false, C76975c.m241308e(1914892350, true, new a(items, i14), interfaceC3048aMo12172C, 54), C76975c.m241308e(-170950465, true, new b(items), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (ExpandoPeekLink.f227343f << 6) | 221232, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ug2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75619n.m236918k(items, expando, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m236917j(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m236918k(List list, RoomRateExpando roomRateExpando, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m236916i(list, roomRateExpando, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236919l(androidx.compose.p019ui.Modifier r20, final sy.LodgingCategorizedUnit.ExpandoItemsCard r21, int r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ug2.C75619n.m236919l(androidx.compose.ui.Modifier, sy.i4$b, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final void m236920m(@NotNull final RoomRateData data, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(905706551);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(905706551, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.roomrateperks.RoomRatePerks (RoomRatePerks.kt:93)");
            }
            if (data.m236899c().size() < 3 || data.getExpando() == null) {
                interfaceC3048aMo12172C.mo12271u(325923007);
                m236926s(data.m236899c(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(325985286);
                m236916i(data.m236899c(), data.getExpando(), i14, interfaceC3048aMo12172C, (i16 << 3) & 896);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ug2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75619n.m236923p(data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m236921n(Modifier modifier, LodgingCategorizedUnit.ExpandoItemsCard expandoItemsCard, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m236919l(modifier, expandoItemsCard, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m236922o(Modifier modifier, LodgingCategorizedUnit.ExpandoItemsCard expandoItemsCard, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m236919l(modifier, expandoItemsCard, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m236923p(RoomRateData roomRateData, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m236920m(roomRateData, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m236924q(@NotNull final RoomRateHeader header, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(header, "header");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1984832854);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(header) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1984832854, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.roomrateperks.RoomRatePerksHeader (RoomRatePerks.kt:67)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            EgdsStandardBadge badge = header.getBadge();
            interfaceC3048aMo12172C.mo12271u(-1715984252);
            if (badge != null) {
                C7810a.m32195a(C68039o.m213524d(badge.getTheme(), null, 1, null), C3519q2.m15206a(companion, "roomRateHeaderBadge"), badge.getText(), null, null, interfaceC3048aMo12172C, AbstractC77610d.f316499b | 48, 24);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(header.getText(), new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(companion, "roomRateHeaderText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ug2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75619n.m236925r(header, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m236925r(RoomRateHeader roomRateHeader, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m236924q(roomRateHeader, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m236926s(@NotNull final List<RoomRateItem> items, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(items, "items");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(566844517);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(items) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(566844517, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.roomrateperks.RoomRatePerksItems (RoomRatePerks.kt:135)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(655100137);
            for (RoomRateItem roomRateItem : items) {
                InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
                C2008g.f fVarM7434o2 = C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b));
                Modifier.Companion companion3 = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o2, cVarM12806i, interfaceC3048aMo12172C, 48);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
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
                Icon icon = roomRateItem.getIcon();
                String token = icon != null ? icon.getToken() : null;
                interfaceC3048aMo12172C.mo12271u(-621835330);
                Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1) : null;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-621833948);
                if (numM195972m != null) {
                    Integer num = numM195972m;
                    EnumC59867a enumC59867a = EnumC59867a.f237977h;
                    int color = EnumC52075c.f208134e.getColor();
                    Modifier modifierM15206a = C3519q2.m15206a(companion3, "roomRateItemIcon");
                    interfaceC3048aMo12172C.mo12271u(-621822797);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: ug2.j
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C75619n.m236927t((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18470y.m46500a(num.intValue(), enumC59867a, C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), null, Integer.valueOf(color), interfaceC3048aMo12172C, 48, 8);
                }
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C18465v0.m46468a(roomRateItem.getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(companion3, "roomRateItemText"), 0, 0, null, interfaceC3048a2, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                interfaceC3048aMo12172C = interfaceC3048a2;
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ug2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75619n.m236928u(items, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m236927t(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m236928u(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m236926s(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
