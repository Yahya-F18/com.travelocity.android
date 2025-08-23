package kotlin;

import android.content.res.Resources;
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
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.insurtech.C9323R;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: LearnMoreError.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lkotlin/Function0;", "", "onRefreshClicked", "d", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ea2.e, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C90404e {
    /* renamed from: d */
    public static final void m72057d(@NotNull Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final Function0<Unit> onRefreshClicked = function0;
        Intrinsics.checkNotNullParameter(onRefreshClicked, "onRefreshClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(9401602);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(onRefreshClicked) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(9401602, i15, -1, "com.eg.shareduicomponents.insurtech.learnmoredialog.LearnMoreError (LearnMoreError.kt:37)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(companion, 0.0f, 1, null), "errorScreen");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            interfaceC3048aMo12172C.mo12271u(-822477364);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = new Function1() { // from class: ea2.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90404e.m72058e((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46503d(C18515R.drawable.icon__error, EnumC59867a.f237977h, C77028m.m241495c(companion, (Function1) objMo12199O), null, C18516a.f60310a.m47571g(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, 48, 8);
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7350m(C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), "errorHeading");
            String strM223057b = C71330i.m223057b(C9323R.string.error_message, interfaceC3048aMo12172C, 0);
            EnumC52076d enumC52076d = EnumC52076d.f208149f;
            C33519j.Companion companion4 = C33519j.INSTANCE;
            boolean z14 = false;
            C18465v0.m46468a(strM223057b, new AbstractC52073a.e(enumC52076d, null, companion4.m99525a(), null, 10, null), modifierM15206a2, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
            C18465v0.m46468a(C71330i.m223057b(C9323R.string.error_message_description, interfaceC3048aMo12172C, 0), new AbstractC52073a.b(EnumC52076d.f208148e, null, companion4.m99525a(), null, 10, null), C3519q2.m15206a(C1998d1.m7350m(C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), "errorDescription"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            Modifier modifierM15206a3 = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), "errorRefreshButton");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), null, C71330i.m223057b(C9323R.string.error_refresh_button, interfaceC3048aMo12172C, 0), false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(-822421918);
            if ((i15 & 14) == 4) {
                z14 = true;
            }
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion3.m12453a()) {
                onRefreshClicked = function0;
                objMo12199O2 = new Function0() { // from class: ea2.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90404e.m72059f(onRefreshClicked);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            } else {
                onRefreshClicked = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM15206a3, null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ea2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90404e.m72060g(onRefreshClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m72058e(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241666u0(clearAndSetSemantics, "errorIcon");
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m72059f(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m72060g(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m72057d(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
