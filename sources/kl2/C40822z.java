package kl2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kl2.C40822z;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.PriceInsightsSearchContextInput;
import ml2.C52570x;
import ol2.C57925l;
import vz2.AbstractC78634e;

/* compiled from: PriceInsightsTimeSeries.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aM\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\u000e\u0010\u000f\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0010\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/eu2;", "searchContext", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/u40;", "context", "Lol2/l;", "priceInsightsToggleViewModel", "", "isOptimisedPriceInsights", "Lkotlin/Function0;", "", "signInLaunch", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/eu2;Landroidx/compose/ui/Modifier;Lmd0/u40;Lol2/l;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "isCardLoaded", "isToggleLoaded", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kl2.z */
/* loaded from: classes2.dex */
public final class C40822z {

    /* compiled from: PriceInsightsTimeSeries.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kl2.z$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f158751d;

        /* renamed from: e */
        public final /* synthetic */ ContextInput f158752e;

        /* renamed from: f */
        public final /* synthetic */ PriceInsightsSearchContextInput f158753f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f158754g;

        /* renamed from: h */
        public final /* synthetic */ C57925l f158755h;

        /* renamed from: i */
        public final /* synthetic */ boolean f158756i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f158757j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f158758k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f158759l;

        public a(InterfaceC53426d3<Boolean> interfaceC53426d3, ContextInput contextInput, PriceInsightsSearchContextInput priceInsightsSearchContextInput, Modifier modifier, C57925l c57925l, boolean z14, Function0<Unit> function0, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f158751d = interfaceC53426d3;
            this.f158752e = contextInput;
            this.f158753f = priceInsightsSearchContextInput;
            this.f158754g = modifier;
            this.f158755h = c57925l;
            this.f158756i = z14;
            this.f158757j = function0;
            this.f158758k = interfaceC53449i1;
            this.f158759l = interfaceC53449i12;
        }

        /* renamed from: i */
        public static final Unit m122514i(C57925l c57925l, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
            C40822z.m122503e(interfaceC53449i1, true);
            c57925l.toggleComponentVisibility(true, C40822z.m122504f(interfaceC53449i12));
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m122515k(C57925l c57925l, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
            C40822z.m122505g(interfaceC53449i1, true);
            c57925l.toggleComponentVisibility(C40822z.m122502d(interfaceC53449i12), true);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m122516h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1213340435, i14, -1, "com.eg.shareduicomponents.priceinsights.PriceInsightsTimeSeries.<anonymous> (PriceInsightsTimeSeries.kt:48)");
            }
            InterfaceC53426d3<Boolean> interfaceC53426d3 = this.f158751d;
            ContextInput contextInput = this.f158752e;
            PriceInsightsSearchContextInput priceInsightsSearchContextInput = this.f158753f;
            Modifier modifier = this.f158754g;
            final C57925l c57925l = this.f158755h;
            boolean z14 = this.f158756i;
            Function0<Unit> function0 = this.f158757j;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f158758k;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f158759l;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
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
            boolean zBooleanValue = interfaceC53426d3.getValue().booleanValue();
            AbstractC78634e.Key key = new AbstractC78634e.Key("PriceInsightsBatchKey");
            interfaceC3048a.mo12271u(741183962);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c57925l);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: kl2.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40822z.a.m122514i(c57925l, interfaceC53449i1, interfaceC53449i12);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            int i15 = AbstractC78634e.Key.f322203c;
            C40798b0.m122450b(contextInput, null, priceInsightsSearchContextInput, null, null, key, false, null, null, null, modifier, c57925l, zBooleanValue, z14, (Function0) objMo12199O, interfaceC3048a, i15 << 15, 0, 986);
            AbstractC78634e.Key key2 = new AbstractC78634e.Key("PriceInsightsBatchKey");
            boolean zBooleanValue2 = interfaceC53426d3.getValue().booleanValue();
            interfaceC3048a.mo12271u(741205722);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(c57925l);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: kl2.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40822z.a.m122515k(c57925l, interfaceC53449i12, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C52570x.m165150p(priceInsightsSearchContextInput, contextInput, c57925l, key2, false, zBooleanValue2, function0, (Function0) objMo12199O2, interfaceC3048a, i15 << 9, 16);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m122516h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"kl2/z$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kl2.z$b */
    public static final class b implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ C57925l f158760a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC53449i1 f158761b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC53449i1 f158762c;

        public b(C57925l c57925l, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
            this.f158760a = c57925l;
            this.f158761b = interfaceC53449i1;
            this.f158762c = interfaceC53449i12;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            C40822z.m122503e(this.f158761b, false);
            C40822z.m122505g(this.f158762c, false);
            this.f158760a.resetComponentVisibility();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010d  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122501c(@org.jetbrains.annotations.NotNull final md0.PriceInsightsSearchContextInput r32, androidx.compose.p019ui.Modifier r33, md0.ContextInput r34, ol2.C57925l r35, boolean r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kl2.C40822z.m122501c(md0.eu2, androidx.compose.ui.Modifier, md0.u40, ol2.l, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final boolean m122502d(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: e */
    public static final void m122503e(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: f */
    public static final boolean m122504f(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: g */
    public static final void m122505g(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: h */
    public static final InterfaceC53418c0 m122506h(C57925l c57925l, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new b(c57925l, interfaceC53449i1, interfaceC53449i12);
    }

    /* renamed from: i */
    public static final Unit m122507i(PriceInsightsSearchContextInput priceInsightsSearchContextInput, Modifier modifier, ContextInput contextInput, C57925l c57925l, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122501c(priceInsightsSearchContextInput, modifier, contextInput, c57925l, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
