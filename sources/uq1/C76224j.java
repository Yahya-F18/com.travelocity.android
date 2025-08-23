package uq1;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3322k1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3328m1;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import p165d1.C21061g;
import p396l2.C42753b;
import p396l2.C42760i;
import p396l2.C42762k;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;

/* compiled from: ZoomLayout.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0003¢\u0006\u0004\b\b\u0010\t\u001aÃ\u0001\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\n2 \b\u0002\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u00162\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\f0\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "mainContent", "Lkotlin/Function1;", "Ll2/k;", "dependentContent", "g", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "", "clip", "", "initialZoom", "minZoom", "maxZoom", "fling", "moveToBounds", "zoomable", "pannable", "rotatable", "limitPan", "Lkotlin/Function3;", "Ld1/g;", "enabled", "Luq1/k;", "zoomOnDoubleTap", "content", "e", "(Landroidx/compose/ui/Modifier;ZFFFZZZZZZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uq1.j */
/* loaded from: classes18.dex */
public final class C76224j {

    /* compiled from: ZoomLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq1.j$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f309161d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f309161d = function2;
        }

        /* renamed from: a */
        public final void m238781a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-620229711, i14, -1, "com.eg.shareduicomponents.common.composable.image.zoom.ZoomLayout.<anonymous> (ZoomLayout.kt:113)");
            }
            this.f309161d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m238781a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ZoomLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uq1.j$b */
    public static final class b implements Function3<C42762k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f309162d;

        /* renamed from: e */
        public final /* synthetic */ float f309163e;

        /* renamed from: f */
        public final /* synthetic */ float f309164f;

        /* renamed from: g */
        public final /* synthetic */ boolean f309165g;

        /* renamed from: h */
        public final /* synthetic */ boolean f309166h;

        /* renamed from: i */
        public final /* synthetic */ boolean f309167i;

        /* renamed from: j */
        public final /* synthetic */ boolean f309168j;

        /* renamed from: k */
        public final /* synthetic */ boolean f309169k;

        /* renamed from: l */
        public final /* synthetic */ boolean f309170l;

        /* renamed from: m */
        public final /* synthetic */ boolean f309171m;

        /* renamed from: n */
        public final /* synthetic */ Function3<Float, C21061g, Float, Boolean> f309172n;

        /* renamed from: o */
        public final /* synthetic */ Function1<EnumC76225k, Float> f309173o;

        /* renamed from: p */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f309174p;

        /* JADX WARN: Multi-variable type inference failed */
        public b(float f14, float f15, float f16, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z24, Function3<? super Float, ? super C21061g, ? super Float, Boolean> function3, Function1<? super EnumC76225k, Float> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f309162d = f14;
            this.f309163e = f15;
            this.f309164f = f16;
            this.f309165g = z14;
            this.f309166h = z15;
            this.f309167i = z16;
            this.f309168j = z17;
            this.f309169k = z18;
            this.f309170l = z19;
            this.f309171m = z24;
            this.f309172n = function3;
            this.f309173o = function1;
            this.f309174p = function2;
        }

        /* renamed from: a */
        public final void m238782a(long j14, InterfaceC3048a interfaceC3048a, int i14) {
            long j15;
            int i15;
            if ((i14 & 6) == 0) {
                j15 = j14;
                i15 = i14 | (interfaceC3048a.mo12286z(j15) ? 4 : 2);
            } else {
                j15 = j14;
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1681190365, i15, -1, "com.eg.shareduicomponents.common.composable.image.zoom.ZoomLayout.<anonymous> (ZoomLayout.kt:115)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C76226l.m238786b(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), null, this.f309171m, C76235u.m238840a(j15, this.f309162d, this.f309163e, this.f309164f, this.f309165g, this.f309166h, this.f309167i, this.f309168j, this.f309169k, this.f309170l, null, interfaceC3048a, i15 & 14, 0, 1024), this.f309172n, this.f309173o, 1, null), "ZoomContainer");
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f309174p;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            function2.invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C42762k c42762k, InterfaceC3048a interfaceC3048a, Integer num) {
            m238782a(c42762k.getPackedValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ZoomLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uq1.j$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f309175d;

        /* renamed from: e */
        public final /* synthetic */ Function3<C42762k, InterfaceC3048a, Integer, Unit> f309176e;

        /* renamed from: f */
        public final /* synthetic */ Ref.IntRef f309177f;

        /* renamed from: g */
        public final /* synthetic */ Ref.IntRef f309178g;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC42755d interfaceC42755d, Function3<? super C42762k, ? super InterfaceC3048a, ? super Integer, Unit> function3, Ref.IntRef intRef, Ref.IntRef intRef2) {
            this.f309175d = interfaceC42755d;
            this.f309176e = function3;
            this.f309177f = intRef;
            this.f309178g = intRef2;
        }

        /* renamed from: a */
        public final void m238783a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-669744934, i14, -1, "com.eg.shareduicomponents.common.composable.image.zoom.ZoomSubcomposeLayout.<anonymous>.<anonymous>.<anonymous> (ZoomLayout.kt:58)");
            }
            InterfaceC42755d interfaceC42755d = this.f309175d;
            this.f309176e.invoke(C42762k.m134786c(C42760i.m134774b(interfaceC42755d.mo6764w(this.f309177f.f160326d), interfaceC42755d.mo6764w(this.f309178g.f160326d))), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m238783a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0116  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m238775e(androidx.compose.p019ui.Modifier r35, boolean r36, float r37, float r38, float r39, boolean r40, boolean r41, boolean r42, boolean r43, boolean r44, boolean r45, kotlin.jvm.functions.Function3<? super java.lang.Float, ? super p165d1.C21061g, ? super java.lang.Float, java.lang.Boolean> r46, kotlin.jvm.functions.Function1<? super uq1.EnumC76225k, java.lang.Float> r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r48, androidx.compose.runtime.InterfaceC3048a r49, final int r50, final int r51, final int r52) {
        /*
            Method dump skipped, instructions count: 808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uq1.C76224j.m238775e(androidx.compose.ui.Modifier, boolean, float, float, float, boolean, boolean, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m238776f(Modifier modifier, boolean z14, float f14, float f15, float f16, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z24, Function3 function3, Function1 function1, Function2 function2, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m238775e(modifier, z14, f14, f15, f16, z15, z16, z17, z18, z19, z24, function3, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m238777g(Modifier modifier, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, final Function3<? super C42762k, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1564787632);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1564787632, i16, -1, "com.eg.shareduicomponents.common.composable.image.zoom.ZoomSubcomposeLayout (ZoomLayout.kt:34)");
            }
            final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            interfaceC3048aMo12172C.mo12271u(-1351785292);
            boolean zMo12268t = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12268t(interfaceC42755d) | ((i16 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function2() { // from class: uq1.g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C76224j.m238778h(function2, interfaceC42755d, function3, (InterfaceC3328m1) obj, (C42753b) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C3322k1.m14099a(modifier, (Function2) objMo12199O, interfaceC3048aMo12172C, i16 & 14, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uq1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76224j.m238780j(modifier2, function2, function3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final InterfaceC3324l0 m238778h(Function2 function2, InterfaceC42755d interfaceC42755d, Function3 function3, InterfaceC3328m1 SubcomposeLayout, C42753b c42753b) {
        Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
        List<InterfaceC3318j0> listMo13950C0 = SubcomposeLayout.mo13950C0(EnumC76219e.f309131d, function2);
        ArrayList<AbstractC3298c1> arrayList = new ArrayList(C41064g.m123540y(listMo13950C0, 10));
        Iterator<T> it = listMo13950C0.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC3318j0) it.next()).mo14089Y0(C42753b.m134719d(c42753b.getValue(), 0, 0, 0, 0, 10, null)));
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        for (AbstractC3298c1 abstractC3298c1 : arrayList) {
            intRef.f160326d += abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            intRef2.f160326d = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        }
        List<InterfaceC3318j0> listMo13950C02 = SubcomposeLayout.mo13950C0(EnumC76219e.f309132e, C76975c.m241306c(-669744934, true, new c(interfaceC42755d, function3, intRef, intRef2)));
        final ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listMo13950C02, 10));
        Iterator<T> it4 = listMo13950C02.iterator();
        while (it4.hasNext()) {
            arrayList2.add(((InterfaceC3318j0) it4.next()).mo14089Y0(c42753b.getValue()));
        }
        return InterfaceC3327m0.m14130T0(SubcomposeLayout, C42753b.m134727l(c42753b.getValue()), C42753b.m134726k(c42753b.getValue()), null, new Function1() { // from class: uq1.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C76224j.m238779i(arrayList2, (AbstractC3298c1.a) obj);
            }
        }, 4, null);
    }

    /* renamed from: i */
    public static final Unit m238779i(List list, AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC3298c1.a.m14006m(layout, (AbstractC3298c1) it.next(), 0, 0, 0.0f, 4, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m238780j(Modifier modifier, Function2 function2, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m238777g(modifier, function2, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
