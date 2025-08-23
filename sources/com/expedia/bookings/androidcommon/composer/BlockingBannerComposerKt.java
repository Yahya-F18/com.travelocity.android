package com.expedia.bookings.androidcommon.composer;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import com.expedia.bookings.androidcommon.C10001R;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: BlockingBannerComposer.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aC\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"", "buttonLabel", "linkLabel", "paragraph", "Lkotlin/Function0;", "", "onButtonClick", "onLinkClick", "BlockingBannerComponent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class BlockingBannerComposerKt {
    public static final void BlockingBannerComponent(@NotNull final String buttonLabel, @NotNull final String linkLabel, @NotNull final String paragraph, @NotNull final Function0<Unit> onButtonClick, @NotNull final Function0<Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(buttonLabel, "buttonLabel");
        Intrinsics.checkNotNullParameter(linkLabel, "linkLabel");
        Intrinsics.checkNotNullParameter(paragraph, "paragraph");
        Intrinsics.checkNotNullParameter(onButtonClick, "onButtonClick");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-926083111);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(buttonLabel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(linkLabel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(paragraph) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onButtonClick) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-926083111, i15, -1, "com.expedia.bookings.androidcommon.composer.BlockingBannerComponent (BlockingBannerComposer.kt:43)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            AbstractC3154b0.Companion companion = AbstractC3154b0.INSTANCE;
            C18516a c18516a = C18516a.f60310a;
            int i16 = C18516a.f60311b;
            Modifier modifierM6776b = C1882e.m6776b(modifierM7571f, AbstractC3154b0.Companion.m13221m(companion, C41063f.m123530q(Color.m13116j(c18516a.m47296Vf(interfaceC3048aMo12172C, i16)), Color.m13116j(c18516a.m47270Uf(interfaceC3048aMo12172C, i16))), 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null);
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            final C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            InterfaceC3321k0 interfaceC3321k0M122967a = pairM15574j.m122967a();
            final Function0<Unit> function0M122968b = pairM15574j.m122968b();
            final int i17 = 0;
            C3297c0.m13978a(C77028m.m241498f(modifierM6776b, false, new Function1<InterfaceC77038w, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.BlockingBannerComposerKt$BlockingBannerComponent$$inlined$ConstraintLayout$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                    invoke2(interfaceC77038w);
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC77038w semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    C3679o0.m15752a(semantics, c3673l0);
                }
            }, 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.BlockingBannerComposerKt$BlockingBannerComponent$$inlined$ConstraintLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i18) {
                    if (((i18 & 11) ^ 2) == 0 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.mo15579m();
                    ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                    interfaceC3048a2.mo12271u(-1685253450);
                    C3662g c3662gM15583a = constraintLayoutScope2.m15582q().m15583a();
                    AbstractC62206h.Local local = new AbstractC62206h.Local(C10001R.drawable.vrbo_banner_phone_bg, false, 2, null);
                    EnumC62199a enumC62199a = EnumC62199a.f247572i;
                    EGDSImageRoundCorner eGDSImageRoundCorner = new EGDSImageRoundCorner(EnumC62203e.f247605f, C41062e.m123518e(EnumC62202d.f247593d));
                    EnumC62201c enumC62201c = EnumC62201c.f247586d;
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i19 = C18518c.f60318b;
                    C18399a0.m45666b(local, C1998d1.m7349l(companion3, c18518c.m48477u5(interfaceC3048a2, i19), c18518c.m48477u5(interfaceC3048a2, i19)), null, null, enumC62199a, eGDSImageRoundCorner, enumC62201c, 0, false, null, null, null, null, interfaceC3048a2, 1794048, 0, 8076);
                    Modifier modifierM7573h = C2043r1.m7573h(companion3, 0.0f, 1, null);
                    C18516a c18516a2 = C18516a.f60310a;
                    int i24 = C18516a.f60311b;
                    Modifier modifierM6778d = C1882e.m6778d(modifierM7573h, c18516a2.m47625i(interfaceC3048a2, i24), null, 2, null);
                    interfaceC3048a2.mo12271u(-469981806);
                    Object objMo12199O4 = interfaceC3048a2.mo12199O();
                    if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = new Function1<C3660f, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.BlockingBannerComposerKt$BlockingBannerComponent$1$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                                invoke2(c3660f);
                                return Unit.f159932a;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(C3660f constrainAs) {
                                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O4);
                    }
                    interfaceC3048a2.mo12262r();
                    Modifier modifierM15580o = constraintLayoutScope2.m15580o(modifierM6778d, c3662gM15583a, (Function1) objMo12199O4);
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048a2, 48);
                    int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM15580o);
                    InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, buttonLabel, true, false, false, null, 114, null), onButtonClick, C1998d1.m7352o(companion3, 0.0f, c18518c.m48144E5(interfaceC3048a2, i19), 0.0f, 0.0f, 13, null), null, interfaceC3048a2, 0, 8);
                    Modifier modifierM7352o = C1998d1.m7352o(companion3, c18518c.m48144E5(interfaceC3048a2, i19), c18518c.m48144E5(interfaceC3048a2, i19), c18518c.m48144E5(interfaceC3048a2, i19), 0.0f, 8, null);
                    C18465v0.m46468a(paragraph, new AbstractC52073a.d(EnumC52076d.f208148e, EnumC52075c.f208140k, 0, null, 12, null), modifierM7352o, 0, 0, null, interfaceC3048a2, AbstractC52073a.d.f208128f << 3, 56);
                    C18409b0.m45711a(new AbstractC72106j.c(linkLabel, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null), C1998d1.m7352o(companion3, 0.0f, c18518c.m48509y5(interfaceC3048a2, i19), 0.0f, 0.0f, 13, null), onLinkClick, false, interfaceC3048a2, AbstractC72106j.c.f289105k, 8);
                    C2809s0.m11172a(C2043r1.m7557A(C1998d1.m7350m(companion3, 0.0f, c18518c.m48128C5(interfaceC3048a2, i19), 1, null), c18518c.m48493w5(interfaceC3048a2, i19)), c18516a2.m47678k(interfaceC3048a2, i24), c18518c.m48516z4(interfaceC3048a2, i19), 0.0f, interfaceC3048a2, 0, 8);
                    interfaceC3048a2.mo12244l();
                    interfaceC3048a2.mo12262r();
                    if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                        function0M122968b.invoke();
                    }
                }
            }), interfaceC3321k0M122967a, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.composer.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BlockingBannerComposerKt.BlockingBannerComponent$lambda$3(buttonLabel, linkLabel, paragraph, onButtonClick, onLinkClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BlockingBannerComponent$lambda$3(String str, String str2, String str3, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        BlockingBannerComponent(str, str2, str3, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
