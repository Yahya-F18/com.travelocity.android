package xy2;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.p482ws.WebSocketProtocol;
import p396l2.C42759h;

/* compiled from: StepIndicator.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a¸\u0001\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u000528\b\u0002\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00072M\b\u0002\u0010\u0010\u001aG\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\f0\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0013\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0017\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Lxy2/b;", "steps", "", "activeStep", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "totalSteps", "", "indicator", "Lkotlin/Function3;", "step", "stepContent", "k", "(Landroidx/compose/ui/Modifier;Ljava/util/List;ILkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/a;II)V", "e", "(IIILandroidx/compose/runtime/a;I)V", "g", "(IILandroidx/compose/runtime/a;I)V", "i", "(IILxy2/b;Landroidx/compose/runtime/a;I)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xy2.g */
/* loaded from: classes2.dex */
public final class C84413g {

    /* compiled from: StepIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xy2.g$a */
    public static final class a implements Function4<Integer, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f347847d;

        public a(int i14) {
            this.f347847d = i14;
        }

        /* renamed from: a */
        public final void m265616a(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
            int i17;
            if ((i16 & 6) == 0) {
                i17 = (interfaceC3048a.mo12283y(i14) ? 4 : 2) | i16;
            } else {
                i17 = i16;
            }
            if ((i16 & 48) == 0) {
                i17 |= interfaceC3048a.mo12283y(i15) ? 32 : 16;
            }
            if ((i17 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-993335154, i17, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.indicator.StepIndicator.<anonymous> (StepIndicator.kt:33)");
            }
            C84413g.m265606e(i14, i15, this.f347847d, interfaceC3048a, i17 & WebSocketProtocol.PAYLOAD_SHORT);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, InterfaceC3048a interfaceC3048a, Integer num3) {
            m265616a(num.intValue(), num2.intValue(), interfaceC3048a, num3.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m265606e(final int i14, final int i15, final int i16, InterfaceC3048a interfaceC3048a, final int i17) {
        int i18;
        long jM47435ao;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1406935027);
        if ((i17 & 6) == 0) {
            i18 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i17;
        } else {
            i18 = i17;
        }
        if ((i17 & 48) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12283y(i15) ? 32 : 16;
        }
        if ((i17 & 384) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12283y(i16) ? 256 : 128;
        }
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1406935027, i18, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.indicator.Indicator (StepIndicator.kt:56)");
            }
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7569d = C2043r1.m7569d(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7569d);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m265608g(i14, i16, interfaceC3048aMo12172C, (i18 & 14) | ((i18 >> 3) & 112));
            interfaceC3048aMo12172C.mo12271u(782514615);
            if (i14 < i15 - 1) {
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7569d(C2043r1.m7557A(companion, C18518c.f60317a.m48388j4(interfaceC3048aMo12172C, C18518c.f60318b)), 0.0f, 1, null), "stepIndicatorLine-" + i14);
                if (i14 < i16) {
                    interfaceC3048aMo12172C.mo12271u(782525538);
                    jM47435ao = C18516a.f60310a.m47408Zn(interfaceC3048aMo12172C, C18516a.f60311b);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(782528704);
                    jM47435ao = C18516a.f60310a.m47435ao(interfaceC3048aMo12172C, C18516a.f60311b);
                    interfaceC3048aMo12172C.mo12262r();
                }
                BoxKt.m7200a(C1882e.m6778d(modifierM15206a, jM47435ao, null, 2, null), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xy2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84413g.m265607f(i14, i15, i16, i17, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m265607f(int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m265606e(i14, i15, i16, interfaceC3048a, C53512x1.m167679a(i17 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m265608g(final int i14, final int i15, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        long jM47435ao;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2122960480);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 32 : 16;
        }
        if ((i17 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2122960480, i17, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.indicator.IndicatorCircle (StepIndicator.kt:80)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7587v = C2043r1.m7587v(companion, c18518c.m48215N4(interfaceC3048aMo12172C, i18));
            interfaceC3048aMo12172C.mo12271u(1811193202);
            long jM13137g = i14 >= i15 ? Color.INSTANCE.m13137g() : C18516a.f60310a.m47408Zn(interfaceC3048aMo12172C, C18516a.f60311b);
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6777c = C1882e.m6777c(modifierM7587v, jM13137g, C2329e.m8723g());
            float fM48272U5 = c18518c.m48272U5(interfaceC3048aMo12172C, i18);
            if (i14 <= i15) {
                interfaceC3048aMo12172C.mo12271u(1811205267);
                jM47435ao = C18516a.f60310a.m47408Zn(interfaceC3048aMo12172C, C18516a.f60311b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1811208177);
                jM47435ao = C18516a.f60310a.m47435ao(interfaceC3048aMo12172C, C18516a.f60311b);
                interfaceC3048aMo12172C.mo12262r();
            }
            BoxKt.m7200a(BorderKt.m6645g(modifierM6777c, fM48272U5, jM47435ao, C2329e.m8723g()), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xy2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84413g.m265609h(i14, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m265609h(int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m265608g(i14, i15, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m265610i(final int i14, final int i15, final Step step, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        float fM48128C5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1021647444);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(step) ? 256 : 128;
        }
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1021647444, i17, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.indicator.StepContent (StepIndicator.kt:101)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            if (i14 == i15 - 1) {
                interfaceC3048aMo12172C.mo12271u(-857851696);
                fM48128C5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-857849968);
                fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, fM48128C5, 7, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7644e = C2066z0.m7644e(companion, 0.0f, C42759h.m134762p(C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b) * (-1)), 1, null);
            String primary = step.getPrimary();
            EnumC52076d enumC52076d = EnumC52076d.f208148e;
            AbstractC52073a.c cVar = new AbstractC52073a.c(enumC52076d, null, 0, null, 14, null);
            int i18 = AbstractC52073a.c.f208127f;
            C18465v0.m46468a(primary, cVar, modifierM7644e, 0, 0, null, interfaceC3048aMo12172C, i18 << 3, 56);
            String secondary = step.getSecondary();
            interfaceC3048aMo12172C.mo12271u(-1726982750);
            if (secondary != null) {
                C18465v0.m46468a(step.getSecondary(), new AbstractC52073a.c(enumC52076d, null, 0, null, 14, null), companion, 0, 0, null, interfaceC3048aMo12172C, (i18 << 3) | 384, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xy2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84413g.m265611j(i14, i15, step, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m265611j(int i14, int i15, Step step, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m265610i(i14, i15, step, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x016b  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m265612k(androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final java.util.List<xy2.Step> r19, final int r20, kotlin.jvm.functions.Function4<? super java.lang.Integer, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, kotlin.jvm.functions.Function5<? super java.lang.Integer, ? super java.lang.Integer, ? super xy2.Step, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xy2.C84413g.m265612k(androidx.compose.ui.Modifier, java.util.List, int, kotlin.jvm.functions.Function4, kotlin.jvm.functions.Function5, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m265613l(Modifier modifier, List list, int i14, Function4 function4, Function5 function5, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m265612k(modifier, list, i14, function4, function5, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
