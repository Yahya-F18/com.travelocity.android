package ny1;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2799q3;
import androidx.compose.material.C2803r3;
import androidx.compose.material.C2809s0;
import androidx.compose.material.TabPosition;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.eg.sharedui.NoTestCoverageGenerated;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import db3.C21573d;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import kd3.AbstractC40124b;
import kd3.EGDSTab;
import kotlin.AbstractC7402n;
import kotlin.C53512x1;
import kotlin.FontWeight;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.EnumC52076d;
import ny1.C56410h;
import ob3.C57259a;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.C42774w;
import p658v0.C76975c;

/* compiled from: DestinationExpertTipsTabComponent.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\u001aW\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aG\u0010\u0010\u001a\u00020\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000f\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001aC\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001cH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u001cH\u0003¢\u0006\u0004\b#\u0010$\u001a\u000f\u0010%\u001a\u00020\u000bH\u0003¢\u0006\u0004\b%\u0010&\u001a\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010'\u001a\u00020\u0006H\u0003¢\u0006\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lkd3/b;", "style", "", "Lkd3/a;", "tabs", "Ln0/i1;", "", "selectedTabIndex", "Landroidx/compose/ui/graphics/Color;", "customBackgroundColor", "Lkotlin/Function1;", "", "onSelectedTab", "g", "(Lkd3/b;Ljava/util/List;Ln0/i1;Landroidx/compose/ui/graphics/Color;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "backgroundColor", "j", "(Ln0/i1;JLjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/material/p3;", "tabPosition", "l", "(Landroidx/compose/material/p3;Landroidx/compose/runtime/a;I)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lkotlin/Function0;", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "selected", "n", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/runtime/a;II)V", "isEnabled", "", Defaults.ABLY_VERSION_PARAM, "(ZLandroidx/compose/runtime/a;I)F", "p", "(Landroidx/compose/runtime/a;I)V", "size", "w", "(I)Ljava/util/List;", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ny1.h */
/* loaded from: classes18.dex */
public final class C56410h {

    /* compiled from: DestinationExpertTipsTabComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ny1.h$a */
    public static final class a implements Function3<List<? extends TabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Integer> f223564d;

        public a(InterfaceC53449i1<Integer> interfaceC53449i1) {
            this.f223564d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m175723a(List<TabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-132936799, i14, -1, "com.eg.shareduicomponents.destination.expertips.tab.NaturalTabs.<anonymous> (DestinationExpertTipsTabComponent.kt:77)");
            }
            C56410h.m175711l(tabPositions.get(this.f223564d.getValue().intValue()), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m175723a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationExpertTipsTabComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ny1.h$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTab> f223565d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Integer> f223566e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f223567f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<EGDSTab> list, InterfaceC53449i1<Integer> interfaceC53449i1, Function1<? super Integer, Unit> function1) {
            this.f223565d = list;
            this.f223566e = interfaceC53449i1;
            this.f223567f = function1;
        }

        /* renamed from: h */
        public static final Unit m175725h(InterfaceC53449i1 interfaceC53449i1, int i14, Function1 function1) {
            interfaceC53449i1.setValue(Integer.valueOf(i14));
            function1.invoke(Integer.valueOf(i14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m175726g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1008834977, i14, -1, "com.eg.shareduicomponents.destination.expertips.tab.NaturalTabs.<anonymous> (DestinationExpertTipsTabComponent.kt:83)");
            }
            List<EGDSTab> list = this.f223565d;
            final InterfaceC53449i1<Integer> interfaceC53449i1 = this.f223566e;
            final Function1<Integer, Unit> function1 = this.f223567f;
            final int i15 = 0;
            for (Object obj : list) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                EGDSTab eGDSTab = (EGDSTab) obj;
                String text = eGDSTab.getText();
                interfaceC3048a.mo12271u(469938607);
                boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53449i1) | interfaceC3048a.mo12283y(i15) | interfaceC3048a.mo12268t(function1);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ny1.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C56410h.b.m175725h(interfaceC53449i1, i15, function1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                C56410h.m175713n(text, function0, null, eGDSTab.getEnabled(), interfaceC53449i1.getValue().intValue() == i15, interfaceC3048a, 0, 4);
                i15 = i16;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m175726g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationExpertTipsTabComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ny1.h$c */
    public static final class c implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f223568d;

        /* renamed from: e */
        public final /* synthetic */ boolean f223569e;

        /* renamed from: f */
        public final /* synthetic */ String f223570f;

        public c(boolean z14, boolean z15, String str) {
            this.f223568d = z14;
            this.f223569e = z15;
            this.f223570f = str;
        }

        /* renamed from: a */
        public final void m175727a(InterfaceC2039q Tab, InterfaceC3048a interfaceC3048a, int i14) {
            long jM13120n;
            Intrinsics.checkNotNullParameter(Tab, "$this$Tab");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1200233500, i14, -1, "com.eg.shareduicomponents.destination.expertips.tab.TabItem.<anonymous> (DestinationExpertTipsTabComponent.kt:127)");
            }
            AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
            if (this.f223568d) {
                interfaceC3048a.mo12271u(-1479286884);
                jM13120n = C18516a.f60310a.m48095zo(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1479212453);
                jM13120n = Color.m13120n(C18516a.f60310a.m48043xo(interfaceC3048a, C18516a.f60311b), C56410h.m175721v(this.f223569e, interfaceC3048a, 0), 0.0f, 0.0f, 0.0f, 14, null);
                interfaceC3048a.mo12262r();
            }
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            long jM134875e = C42774w.m134875e(c18518c.m48486v6(interfaceC3048a, i15));
            long jM134875e2 = C42774w.m134875e(c18518c.m48478u6(interfaceC3048a, i15));
            FontWeight fontWeight = EnumC52076d.f208149f.getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String();
            int iM99525a = C33519j.INSTANCE.m99525a();
            C2711a4.m10603b(this.f223570f, C1998d1.m7350m(Modifier.INSTANCE, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 1, null), jM13120n, jM134875e, null, fontWeight, abstractC7402nM63398a, 0L, null, C33519j.m99518h(iM99525a), jM134875e2, 0, false, 0, 0, null, null, interfaceC3048a, 0, 0, 129424);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m175727a(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016c  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m175706g(@org.jetbrains.annotations.NotNull final kd3.AbstractC40124b r14, @org.jetbrains.annotations.NotNull final java.util.List<kd3.EGDSTab> r15, kotlin.InterfaceC53449i1<java.lang.Integer> r16, androidx.compose.p019ui.graphics.Color r17, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ny1.C56410h.m175706g(kd3.b, java.util.List, n0.i1, androidx.compose.ui.graphics.Color, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m175707h(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m175708i(AbstractC40124b abstractC40124b, List list, InterfaceC53449i1 interfaceC53449i1, Color color, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m175706g(abstractC40124b, list, interfaceC53449i1, color, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    /* renamed from: j */
    public static final void m175709j(final InterfaceC53449i1<Integer> interfaceC53449i1, final long j14, final List<EGDSTab> list, final Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1602032511);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1602032511, i15, -1, "com.eg.shareduicomponents.destination.expertips.tab.NaturalTabs (DestinationExpertTipsTabComponent.kt:70)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2803r3.m11145a(interfaceC53449i1.getValue().intValue(), C2043r1.m7576k(C3519q2.m15206a(Modifier.INSTANCE, "NaturalTabs"), C18518c.f60317a.m48485v5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), j14, 0L, C42759h.m134762p(0), C76975c.m241308e(-132936799, true, new a(interfaceC53449i1), interfaceC3048aMo12172C, 54), C56403a.f223537a.m175697a(), C76975c.m241308e(1008834977, true, new b(list, interfaceC53449i1, function1), interfaceC3048aMo12172C, 54), interfaceC3048a2, ((i15 << 3) & 896) | 14376960, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ny1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56410h.m175710k(interfaceC53449i1, j14, list, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m175710k(InterfaceC53449i1 interfaceC53449i1, long j14, List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175709j(interfaceC53449i1, j14, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    /* renamed from: l */
    public static final void m175711l(final TabPosition tabPosition, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2069974807);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(tabPosition) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2069974807, i15, -1, "com.eg.shareduicomponents.destination.expertips.tab.TabIndicator (DestinationExpertTipsTabComponent.kt:99)");
            }
            Modifier modifierM11125e = C2799q3.f15321a.m11125e(Modifier.INSTANCE, tabPosition);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            BoxKt.m7200a(C1882e.m6778d(C1998d1.m7350m(C3080h.m12843a(C2043r1.m7574i(modifierM11125e, c18518c.m48518z6(interfaceC3048aMo12172C, i16)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048aMo12172C, i16))), c18518c.m48461s5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), C18516a.f60310a.m48069yo(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ny1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56410h.m175712m(tabPosition, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m175712m(TabPosition tabPosition, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175711l(tabPosition, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    @com.eg.sharedui.NoTestCoverageGenerated
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m175713n(final java.lang.String r20, final kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.p019ui.Modifier r22, boolean r23, boolean r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ny1.C56410h.m175713n(java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m175714o(String str, Function0 function0, Modifier modifier, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m175713n(str, function0, modifier, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    /* renamed from: p */
    public static final void m175715p(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-201243380);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-201243380, i14, -1, "com.eg.shareduicomponents.destination.expertips.tab.TabsDivider (DestinationExpertTipsTabComponent.kt:156)");
            }
            C2809s0.m11172a(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "hasDivider"), C18516a.f60310a.m47965uo(interfaceC3048aMo12172C, C18516a.f60311b), C18518c.f60317a.m48438p6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, interfaceC3048aMo12172C, 6, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ny1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56410h.m175716q(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m175716q(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175715p(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    /* renamed from: v */
    public static final float m175721v(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(894107510);
        if (C3049b.m12463J()) {
            C3049b.m12472S(894107510, i14, -1, "com.eg.shareduicomponents.destination.expertips.tab.colorAlpha (DestinationExpertTipsTabComponent.kt:146)");
        }
        float fM178522c = z14 ? 1.0f : C57259a.m178522c(C18376R.fraction.switch__disabled__opacity, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM178522c;
    }

    @NoTestCoverageGenerated
    /* renamed from: w */
    public static final List<EGDSTab> m175722w(int i14) {
        ArrayList arrayList = new ArrayList();
        int i15 = 0;
        while (i15 < i14) {
            i15++;
            arrayList.add(new EGDSTab("Tab label " + i15, false, 2, null));
        }
        return arrayList;
    }
}
