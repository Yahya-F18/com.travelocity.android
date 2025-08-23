package fk1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import defpackage.C35843j;
import java.util.Iterator;
import java.util.List;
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
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliateButton;
import p378kc.AffiliatesButtonAction;
import xb3.EnumC82438h;

/* compiled from: AffiliateToolbar.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a=\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lkc/f;", "affiliateButton", "", "affiliateButtonList", "Lkotlin/Function1;", "Lkc/d3;", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkc/f;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fk1.a0 */
/* loaded from: classes18.dex */
public final class C27381a0 {
    /* renamed from: c */
    public static final void m81567c(AffiliateButton affiliateButton, @NotNull final List<AffiliateButton> affiliateButtonList, @NotNull final Function1<? super AffiliatesButtonAction, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        AffiliateButton affiliateButton2;
        int i16;
        final AffiliateButton affiliateButton3;
        Intrinsics.checkNotNullParameter(affiliateButtonList, "affiliateButtonList");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1298275304);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            affiliateButton2 = affiliateButton;
        } else if ((i14 & 6) == 0) {
            affiliateButton2 = affiliateButton;
            i16 = (interfaceC3048aMo12172C.mo12203Q(affiliateButton2) ? 4 : 2) | i14;
        } else {
            affiliateButton2 = affiliateButton;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(affiliateButtonList) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        int i18 = i16;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            affiliateButton3 = affiliateButton2;
        } else {
            if (i17 != 0) {
                affiliateButton2 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1298275304, i18, -1, "com.eg.shareduicomponents.affiliate.common.ui.AffiliateToolbar (AffiliateToolbar.kt:17)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            interfaceC3048aMo12172C.mo12271u(2044985423);
            if (affiliateButton2 != null) {
                EnumC82438h enumC82438h = EnumC82438h.f340257k;
                interfaceC3048aMo12172C.mo12271u(1848000453);
                boolean z14 = (i18 & 896) == 256;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: fk1.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C27381a0.m81568d(onClick, (AffiliatesButtonAction) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C35843j.m107161e(companion, affiliateButton2, enumC82438h, false, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 390, 24);
            }
            AffiliateButton affiliateButton4 = affiliateButton2;
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(2044997401);
            Iterator<T> it = affiliateButtonList.iterator();
            while (it.hasNext()) {
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C35843j.m107161e(Modifier.INSTANCE, (AffiliateButton) it.next(), EnumC82438h.f340254h, false, null, onClick, interfaceC3048a2, ((i18 << 9) & 458752) | 390, 24);
                interfaceC3048aMo12172C = interfaceC3048a2;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            affiliateButton3 = affiliateButton4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fk1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27381a0.m81569e(affiliateButton3, affiliateButtonList, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m81568d(Function1 function1, AffiliatesButtonAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(action);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m81569e(AffiliateButton affiliateButton, List list, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m81567c(affiliateButton, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
