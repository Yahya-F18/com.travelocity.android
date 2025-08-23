package hb2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.InterfaceC2265p0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2811s2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import eb2.AbstractC24458p;
import java.util.Iterator;
import java.util.List;
import kb2.EnumC39101p0;
import kb2.TripsBadgeVM;
import kb2.TripsIconVM;
import kb2.TripsImageSlimCardVM;
import kb2.TripsImageVM;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p607t1.C71327f;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageAttributes;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import qr1.C62959d;
import qr1.C62963h;
import rz2.C66903q;
import tz2.AbstractC74583o;
import w12.EnumC78671a;

/* compiled from: TripsImageSlimCard.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001aU\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a=\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00132\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a/\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0003¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lkb2/a1;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "primaryOnClick", "iconOnClick", "Lkotlin/Function1;", "Lza2/c;", "impressionAnalyticsEvent", "h", "(Lkb2/a1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lkb2/c1;", "thumbnail", "q", "(Lkb2/c1;Landroidx/compose/runtime/a;I)V", "", "primary", "", "secondaries", "Lkb2/j0;", "badges", "k", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lkb2/w0;", "cardIcon", "onClick", "", "tint", "m", "(Lkb2/w0;Lkotlin/jvm/functions/Function0;Ljava/lang/Integer;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hb2.d1 */
/* loaded from: classes19.dex */
public final class C31703d1 {

    /* compiled from: TripsImageSlimCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hb2.d1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsImageSlimCardVM f119193d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f119194e;

        /* compiled from: TripsImageSlimCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: hb2.d1$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C89749a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f119195a;

            static {
                int[] iArr = new int[EnumC39101p0.values().length];
                try {
                    iArr[EnumC39101p0.f151624d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC39101p0.f151625e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f119195a = iArr;
            }
        }

        public a(TripsImageSlimCardVM tripsImageSlimCardVM, Function0<Unit> function0) {
            this.f119193d = tripsImageSlimCardVM;
            this.f119194e = function0;
        }

        /* renamed from: a */
        public final void m94146a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1391456014, i14, -1, "com.eg.shareduicomponents.legacy.trips.composables.TripsImageSlimCard.<anonymous> (TripsImageSlimCard.kt:66)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Integer numValueOf = null;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            TripsImageSlimCardVM tripsImageSlimCardVM = this.f119193d;
            Function0<Unit> function0 = this.f119194e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a.mo12271u(-2042835566);
            if (tripsImageSlimCardVM.getThumbnail() != null) {
                C31703d1.m94141q(tripsImageSlimCardVM.getThumbnail(), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            C31703d1.m94135k(tripsImageSlimCardVM.getPrimary(), tripsImageSlimCardVM.m116591f(), tripsImageSlimCardVM.m116586a(), InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048a, 0);
            interfaceC3048a.mo12271u(-2042820624);
            if (tripsImageSlimCardVM.getCardIcon() != null) {
                EnumC39101p0 state = tripsImageSlimCardVM.getState();
                int i15 = state != null ? C89749a.f119195a[state.ordinal()] : -1;
                if (i15 == 1) {
                    numValueOf = Integer.valueOf(C18515R.color.favorite__selected__icon__fill_color);
                } else if (i15 == 2) {
                    numValueOf = Integer.valueOf(C18515R.color.neutral__1__700);
                }
                C31703d1.m94137m(tripsImageSlimCardVM.getCardIcon(), function0, numValueOf, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m94146a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94132h(@org.jetbrains.annotations.NotNull final kb2.TripsImageSlimCardVM r26, androidx.compose.p019ui.Modifier r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r29, kotlin.jvm.functions.Function1<? super za2.ClientSideImpressionAnalytics, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hb2.C31703d1.m94132h(kb2.a1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m94133i(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m94134j(TripsImageSlimCardVM tripsImageSlimCardVM, Modifier modifier, Function0 function0, Function0 function02, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m94132h(tripsImageSlimCardVM, modifier, function0, function02, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m94135k(final String str, final List<String> list, final List<TripsBadgeVM> list2, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        String str2;
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-851233828);
        if ((i14 & 6) == 0) {
            str2 = str;
            i15 = (interfaceC3048aMo12172C.mo12268t(str2) ? 4 : 2) | i14;
        } else {
            str2 = str;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-851233828, i15, -1, "com.eg.shareduicomponents.legacy.trips.composables.TripsImageSlimCardContent (TripsImageSlimCard.kt:136)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            interfaceC3048aMo12172C.mo12271u(1224800085);
            if (list2 != null) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    C31784v.m94365b((TripsBadgeVM) it.next(), C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "badge"), 0.0f, 0.0f, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__1x, interfaceC3048aMo12172C, 0), 7, null), interfaceC3048aMo12172C, 0, 0);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str2, new AbstractC52073a.d(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.d.f208128f << 3), 60);
            interfaceC3048aMo12172C.mo12271u(1224814463);
            Iterator<T> it4 = list.iterator();
            while (it4.hasNext()) {
                C18465v0.m46468a((String) it4.next(), new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__1x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31703d1.m94136l(str, list, list2, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m94136l(String str, List list, List list2, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m94135k(str, list, list2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m94137m(final TripsIconVM tripsIconVM, final Function0<Unit> function0, final Integer num, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(358362929);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsIconVM) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(num) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(358362929, i15, -1, "com.eg.shareduicomponents.legacy.trips.composables.TripsImageSlimCardIcon (TripsImageSlimCard.kt:169)");
            }
            InterfaceC3070c.c cVarM12809l = InterfaceC3070c.INSTANCE.m12809l();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1822439033);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsIconVM);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hb2.z0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31703d1.m94138n(tripsIconVM, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1822432857);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC2265p0 interfaceC2265p0M11179f = C2811s2.m11179f(false, 0.0f, 0L, 6, null);
            interfaceC3048aMo12172C.mo12271u(-1822428968);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new Function0() { // from class: hb2.a1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31703d1.m94139o(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8469b = C2258n.m8469b(modifierM241498f, interfaceC0016l, interfaceC2265p0M11179f, false, null, null, (Function0) objMo12199O3, 28, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12809l, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8469b);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C62959d icon = tripsIconVM.getIcon();
            String token = icon != null ? icon.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(1958723661);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1958724606);
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                int i16 = i15;
                EnumC59867a enumC59867a = EnumC59867a.f237976g;
                Modifier modifierM7350m = C1998d1.m7350m(C3519q2.m15206a(companion, "card icon"), C71327f.m223050a(C18515R.dimen.spacing__two, interfaceC3048aMo12172C, 0), 0.0f, 2, null);
                String contentDescription = tripsIconVM.getIcon().getContentDescription();
                if (contentDescription == null) {
                    contentDescription = "";
                }
                C18470y.m46500a(iIntValue, enumC59867a, modifierM7350m, contentDescription, num, interfaceC3048aMo12172C, ((i16 << 6) & 57344) | 48, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            String label = tripsIconVM.getLabel();
            interfaceC3048aMo12172C.mo12271u(1958739461);
            if (label != null) {
                C18465v0.m46468a(label, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "card icon label"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31703d1.m94140p(tripsIconVM, function0, num, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m94138n(TripsIconVM tripsIconVM, InterfaceC77038w semantics) {
        String accessibilityLabel;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        AbstractC24458p action = tripsIconVM.getAction();
        if (action != null && (accessibilityLabel = action.getAccessibilityLabel()) != null) {
            C77035t.m241632d0(semantics, accessibilityLabel);
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m94139o(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m94140p(TripsIconVM tripsIconVM, Function0 function0, Integer num, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m94137m(tripsIconVM, function0, num, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m94141q(final TripsImageVM tripsImageVM, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1257852719);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(tripsImageVM) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1257852719, i15, -1, "com.eg.shareduicomponents.legacy.trips.composables.TripsImageSlimCardThumbnail (TripsImageSlimCard.kt:104)");
            }
            int i16 = ((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperimentCompose(EnumC78671a.f322556p3.getId(), interfaceC3048aMo12172C, AbstractC74583o.$stable << 3).isVariant1() ? C18515R.dimen.sizing__16x : C18515R.dimen.sizing__13x;
            C18399a0.m45665a(tripsImageVM.getContentDescription(), new EGDSImageAttributes(new AbstractC62206h.Remote(tripsImageVM.getUrl(), false, null, false, 14, null), new AbstractC62205g.SizeValue(C71327f.m223050a(i16, interfaceC3048aMo12172C, 0), C71327f.m223050a(i16, interfaceC3048aMo12172C, 0), null), EnumC62199a.f247572i, new EGDSImageRoundCorner(EnumC62203e.f247605f, C41062e.m123518e(EnumC62202d.f247593d)), null, 0, 48, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__three, interfaceC3048aMo12172C, 0), 0.0f, 11, null), "slim card thumbnail"), false, null, null, null, null, interfaceC3048aMo12172C, 0, 248);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.c1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31703d1.m94142r(tripsImageVM, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m94142r(TripsImageVM tripsImageVM, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m94141q(tripsImageVM, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
