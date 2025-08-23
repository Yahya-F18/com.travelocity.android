package hj1;

import androidx.compose.foundation.C2258n;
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
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import gj1.AbstractC30192a;
import iz2.HttpURI;
import iz2.InterfaceC35840b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC48730k0;
import md0.lr2;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import mj2.C52337m;
import mj2.OneKeyBurnSwitchAction;
import mj2.OneKeyMessagingCardAction;
import org.jetbrains.annotations.NotNull;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import sb3.EnumC68178c;
import sk.ActivityNewSearchResultsQuery;
import uz2.AbstractC76863d;

/* compiled from: ActivityShopWithPoints.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aF\u0010\n\u001a\u00020\t2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lsw/a$b;", "oneKeyState", "Lkotlin/Function1;", "Lgj1/a;", "Lkotlin/ParameterName;", "name", "interaction", "", "g", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lsk/d$e;", "banner", "l", "(Lsk/d$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hj1.j0 */
/* loaded from: classes18.dex */
public final class C32212j0 {
    /* renamed from: g */
    public static final void m95405g(@NotNull InterfaceC53426d3<? extends AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> oneKeyState, @NotNull final Function1<? super AbstractC30192a, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC53426d3<? extends AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> interfaceC53426d3;
        Intrinsics.checkNotNullParameter(oneKeyState, "oneKeyState");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(635619194);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(oneKeyState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC53426d3 = oneKeyState;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(635619194, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.ActivityOneKeyLoyaltyBanner (ActivityShopWithPoints.kt:38)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "OneKeyLoyalty");
            EnumC68178c enumC68178c = EnumC68178c.f272727d;
            interfaceC3048aMo12172C.mo12271u(-1416186229);
            int i16 = i15 & 112;
            boolean z14 = i16 == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hj1.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32212j0.m95406h(interaction, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            boolean z15 = true;
            OneKeyBurnSwitchAction oneKeyBurnSwitchAction = new OneKeyBurnSwitchAction((Function1) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(-1416174300);
            boolean z16 = i16 == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: hj1.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32212j0.m95407i(interaction, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1416164820);
            if (i16 != 32) {
                z15 = false;
            }
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: hj1.f0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32212j0.m95408j(interaction, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC53426d3 = oneKeyState;
            C52337m.m164595c(modifierM15206a, interfaceC53426d3, enumC68178c, oneKeyBurnSwitchAction, new OneKeyMessagingCardAction(function1, (Function1) objMo12199O3), null, interfaceC3048aMo12172C, ((i15 << 3) & 112) | 390 | (OneKeyBurnSwitchAction.f209540b << 9) | (OneKeyMessagingCardAction.f209596c << 12), 32);
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj1.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32212j0.m95409k(interfaceC53426d3, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m95406h(Function1 function1, boolean z14) {
        if (z14) {
            function1.invoke(new AbstractC30192a.i(lr2.f195198h));
        } else {
            function1.invoke(new AbstractC30192a.i(lr2.f195197g));
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m95407i(Function1 function1, String str) {
        function1.invoke(new AbstractC30192a.a(str != null ? InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(str), null, 2, null) : null));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m95408j(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC30192a.d(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(it), null, 2, null)));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m95409k(InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95405g(interfaceC53426d3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m95410l(@NotNull final ActivityNewSearchResultsQuery.Banner banner, @NotNull final Function1<? super AbstractC30192a, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        C18518c c18518c;
        int i17;
        Intrinsics.checkNotNullParameter(banner, "banner");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-711482969);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(banner) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 32 : 16;
        }
        int i18 = i15;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-711482969, i18, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.ActivityShopWithPoints (ActivityShopWithPoints.kt:76)");
            }
            if (banner.getType() == EnumC48730k0.f194039i) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "ShopWithPoints");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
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
                String title = banner.getTitle();
                interfaceC3048aMo12172C.mo12271u(1307601669);
                if (title == null) {
                    i16 = 0;
                } else {
                    i16 = 0;
                    C18465v0.m46468a(title, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "SWPTitle"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18518c c18518c2 = C18518c.f60317a;
                int i19 = C18518c.f60318b;
                C2049t1.m7612a(C2043r1.m7557A(companion, c18518c2.m48112A5(interfaceC3048aMo12172C, i19)), interfaceC3048aMo12172C, i16);
                String subtitle = banner.getSubtitle();
                interfaceC3048aMo12172C.mo12271u(1307612379);
                if (subtitle == null) {
                    i17 = i19;
                    c18518c = c18518c2;
                } else {
                    AbstractC52073a.c cVar = new AbstractC52073a.c(null, EnumC52075c.f208138i, 0, null, 13, null);
                    Modifier modifierM15206a2 = C3519q2.m15206a(companion, "SWPSubTitle");
                    interfaceC3048aMo12172C.mo12271u(-704896185);
                    int i24 = (i18 & 112) == 32 ? 1 : i16;
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (i24 != 0 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: hj1.h0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C32212j0.m95411m(interaction);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    c18518c = c18518c2;
                    i17 = i19;
                    C18465v0.m46468a(subtitle, cVar, C2258n.m8471d(modifierM15206a2, false, null, null, (Function0) objMo12199O, 7, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                }
                interfaceC3048aMo12172C.mo12262r();
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, i16);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj1.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32212j0.m95412n(banner, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m95411m(Function1 function1) {
        function1.invoke(new AbstractC30192a.f(true));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m95412n(ActivityNewSearchResultsQuery.Banner banner, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95410l(banner, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
