package t22;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.FlightsAncillaryCriteriaInput;
import md0.ShoppingContextInput;
import md0.d01;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import q22.AncillaryCardActions;
import qq1.C62931l;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import s22.C67121f;
import t22.C71387g;
import uz2.AbstractC76863d;

/* compiled from: FlightsAncillaryCardLoading.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aY\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aC\u0010\u0018\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001a\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lro/b$e;", "state", "Lmd0/b01;", "ancillaryCriteria", "", "inlineErrorMessage", "Landroidx/compose/ui/Modifier;", "modifier", "Lq22/f;", "actions", "", "sendTrackerEvents", "Lmd0/db3;", "shoppingContextInput", "", "k", "(Ln0/d3;Lmd0/b01;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lq22/f;ZLmd0/db3;Landroidx/compose/runtime/a;II)V", "heading", "Ln0/i1;", "headerData", "Lkotlin/Function0;", "loadedContent", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Ln0/i1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "h", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "m", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t22.g */
/* loaded from: classes19.dex */
public final class C71387g {

    /* compiled from: FlightsAncillaryCardLoading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t22.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f286136d;

        public a(String str) {
            this.f286136d = str;
        }

        /* renamed from: a */
        public final void m223289a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-692369128, i14, -1, "com.eg.shareduicomponents.flights.ancillary.loading.AncillaryCardLoadingContent.<anonymous>.<anonymous> (FlightsAncillaryCardLoading.kt:108)");
            }
            C71387g.m223285m(this.f286136d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m223289a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsAncillaryCardLoading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: t22.g$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f286137d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f286138e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f286137d = str;
            this.f286138e = function2;
        }

        /* renamed from: a */
        public final void m223290a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-792556819, i14, -1, "com.eg.shareduicomponents.flights.ancillary.loading.AncillaryCardLoadingContent.<anonymous> (FlightsAncillaryCardLoading.kt:115)");
            }
            Modifier modifierM7561E = C2043r1.m7561E(C1998d1.m7348k(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)), null, false, 3, null);
            String str = this.f286137d;
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f286138e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7561E);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C71387g.m223280h(str, interfaceC3048a, 0);
            function2.invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m223290a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsAncillaryCardLoading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: t22.g$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AncillaryCardActions f286139d;

        /* renamed from: e */
        public final /* synthetic */ ShoppingContextInput f286140e;

        /* renamed from: f */
        public final /* synthetic */ FlightsAncillaryCriteriaInput f286141f;

        /* renamed from: g */
        public final /* synthetic */ String f286142g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<String> f286143h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AndroidFlightsAncillarySummaryLoadingQuery.Data>> f286144i;

        /* renamed from: j */
        public final /* synthetic */ boolean f286145j;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AncillaryCardActions ancillaryCardActions, ShoppingContextInput shoppingContextInput, FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, String str, InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53426d3<? extends AbstractC76863d<AndroidFlightsAncillarySummaryLoadingQuery.Data>> interfaceC53426d3, boolean z14) {
            this.f286139d = ancillaryCardActions;
            this.f286140e = shoppingContextInput;
            this.f286141f = flightsAncillaryCriteriaInput;
            this.f286142g = str;
            this.f286143h = interfaceC53449i1;
            this.f286144i = interfaceC53426d3;
            this.f286145j = z14;
        }

        /* renamed from: k */
        public static final Unit m223294k(InterfaceC53426d3 interfaceC53426d3, AncillaryCardActions ancillaryCardActions) {
            AndroidFlightsAncillarySummaryLoadingQuery.Data data = (AndroidFlightsAncillarySummaryLoadingQuery.Data) ((AbstractC76863d) interfaceC53426d3.getValue()).mo240752a();
            if (data != null) {
                ancillaryCardActions.m193010i().invoke(data);
            }
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m223295m(AncillaryCardActions ancillaryCardActions, d01 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ancillaryCardActions.m193009h().invoke(it);
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m223296n() {
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m223297i(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1162571823, i14, -1, "com.eg.shareduicomponents.flights.ancillary.loading.FlightsAncillaryCardLoading.<anonymous> (FlightsAncillaryCardLoading.kt:66)");
            }
            Function0<Unit> function0M193011j = this.f286139d.m193011j();
            AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(this.f286140e);
            FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput = this.f286141f;
            String str = this.f286142g;
            InterfaceC53449i1<String> interfaceC53449i1 = this.f286143h;
            interfaceC3048a.mo12271u(-439415664);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f286144i) | interfaceC3048a.mo12268t(this.f286139d);
            final InterfaceC53426d3<AbstractC76863d<AndroidFlightsAncillarySummaryLoadingQuery.Data>> interfaceC53426d3 = this.f286144i;
            final AncillaryCardActions ancillaryCardActions = this.f286139d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: t22.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C71387g.c.m223294k(interfaceC53426d3, ancillaryCardActions);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-439407922);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f286139d);
            final AncillaryCardActions ancillaryCardActions2 = this.f286139d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: t22.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C71387g.c.m223295m(ancillaryCardActions2, (d01) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            boolean z14 = this.f286145j;
            interfaceC3048a.mo12271u(-439402482);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: t22.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C71387g.c.m223296n();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C67121f.m210461b(null, flightsAncillaryCriteriaInput, presentM146518b, null, null, null, false, null, null, null, str, interfaceC53449i1, function0, function0M193011j, null, function1, z14, (Function0) objMo12199O3, interfaceC3048a, 0, 12607536, 1017);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m223297i(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m223278f(final java.lang.String r23, androidx.compose.p019ui.Modifier r24, kotlin.InterfaceC53449i1<java.lang.String> r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t22.C71387g.m223278f(java.lang.String, androidx.compose.ui.Modifier, n0.i1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m223279g(String str, Modifier modifier, InterfaceC53449i1 interfaceC53449i1, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m223278f(str, modifier, interfaceC53449i1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m223280h(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-419027571);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-419027571, i15, -1, "com.eg.shareduicomponents.flights.ancillary.loading.FlightsAncillaryCardHeading (FlightsAncillaryCardLoading.kt:130)");
            }
            String str2 = (str == null || str.length() <= 0) ? null : str;
            if (str2 != null) {
                EgdsHeading egdsHeading = new EgdsHeading(str2, um0.f202304k);
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(-1491476010);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: t22.e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C71387g.m223281i((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62931l.m195906b(C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "AncillaryTitle"), egdsHeading, null, null, 0, interfaceC3048aMo12172C, 0, 28);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t22.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71387g.m223282j(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m223281i(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m223282j(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223280h(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m223283k(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<ro.AndroidFlightsAncillarySummaryLoadingQuery.Data>> r15, @org.jetbrains.annotations.NotNull final md0.FlightsAncillaryCriteriaInput r16, final java.lang.String r17, androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final q22.AncillaryCardActions r19, final boolean r20, final md0.ShoppingContextInput r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t22.C71387g.m223283k(n0.d3, md0.b01, java.lang.String, androidx.compose.ui.Modifier, q22.f, boolean, md0.db3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m223284l(InterfaceC53426d3 interfaceC53426d3, FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, String str, Modifier modifier, AncillaryCardActions ancillaryCardActions, boolean z14, ShoppingContextInput shoppingContextInput, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m223283k(interfaceC53426d3, flightsAncillaryCriteriaInput, str, modifier, ancillaryCardActions, z14, shoppingContextInput, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m223285m(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1843832337);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1843832337, i15, -1, "com.eg.shareduicomponents.flights.ancillary.loading.FlightsAncillaryHighlightedMessage (FlightsAncillaryCardLoading.kt:143)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208150g, EnumC52075c.f208141l, 0, null, 12, null), null, 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t22.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71387g.m223286n(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m223286n(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223285m(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
