package qq1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsIconText;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p607t1.C71326e;
import qr1.C62963h;
import s72.C68031g;
import s72.C68032h;

/* compiled from: EGDSIconText.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lge/l4;", "data", "Ll2/h;", "spacing", "Lmd3/a;", "egdsTextStyle", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lge/l4;FLmd3/a;Landroidx/compose/runtime/a;II)V", "Lqq1/j0;", "e", "(Landroidx/compose/ui/Modifier;Lqq1/j0;FLandroidx/compose/runtime/a;I)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qq1.o */
/* loaded from: classes18.dex */
public final class C62934o {
    /* renamed from: c */
    public static final void m195910c(Modifier modifier, @NotNull final EgdsIconText data, float f14, AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        float f15;
        Modifier modifier3;
        float fM48112A5;
        final Modifier modifier4;
        final AbstractC52073a abstractC52073a2;
        InterfaceC3048a interfaceC3048a2;
        final float f16;
        AbstractC52073a abstractC52073a3 = abstractC52073a;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(967970603);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            if ((i15 & 4) == 0) {
                f15 = f14;
                int i18 = interfaceC3048aMo12172C.mo12277w(f15) ? 256 : 128;
                i16 |= i18;
            } else {
                f15 = f14;
            }
            i16 |= i18;
        } else {
            f15 = f14;
        }
        int i19 = i15 & 8;
        if (i19 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a3) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a3) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            abstractC52073a2 = abstractC52073a3;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier4 = modifier2;
            f16 = f15;
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i15 & 4) != 0) {
                    fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
                    i16 &= -897;
                } else {
                    fM48112A5 = f15;
                }
                if (i19 != 0) {
                    abstractC52073a3 = null;
                }
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 4) != 0) {
                    i16 &= -897;
                }
                modifier3 = modifier2;
                fM48112A5 = f15;
            }
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(967970603, i16, -1, "com.eg.shareduicomponents.common.composable.egds.text.EGDSIconText (EGDSIconText.kt:41)");
            }
            Integer numM195972m = C62963h.m195972m(data.getIcon().getIcon().getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
            if (numM195972m != null) {
                m195912e(C3519q2.m15206a(modifier3, "EGDSIconText"), new IconTextData(data.getText(), numM195972m.intValue(), C68031g.m213507b(data.getIcon().getIcon().getSize()), abstractC52073a3 == null ? C62921f0.m195868b(null, null, null, 0, null, 31, null) : abstractC52073a3, data.getIcon().getIcon().getDescription(), C68032h.m213511b(data.getIcon().getIcon().getTheme())), fM48112A5, interfaceC3048aMo12172C, (i16 & 896) | (AbstractC52073a.f208120e << 3));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier3;
            abstractC52073a2 = abstractC52073a3;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            f16 = fM48112A5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qq1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62934o.m195911d(modifier4, data, f16, abstractC52073a2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m195911d(Modifier modifier, EgdsIconText egdsIconText, float f14, AbstractC52073a abstractC52073a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m195910c(modifier, egdsIconText, f14, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m195912e(final Modifier modifier, final IconTextData iconTextData, final float f14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1298433212);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(iconTextData) : interfaceC3048aMo12172C.mo12203Q(iconTextData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1298433212, i15, -1, "com.eg.shareduicomponents.common.composable.egds.text.IconText (EGDSIconText.kt:72)");
            }
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18470y.m46501b(C71326e.m223049c(iconTextData.getResourceId(), interfaceC3048aMo12172C, 0), iconTextData.getIconSize(), C3519q2.m15206a(companion2, "IconTextIcon"), iconTextData.getContentDescription(), iconTextData.getIconTheme(), interfaceC3048aMo12172C, 384, 0);
            C2049t1.m7612a(C2043r1.m7557A(companion2, f14), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(iconTextData.getText(), iconTextData.getTextStyle(), C3519q2.m15206a(companion2, "IconTextText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 384, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qq1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62934o.m195913f(modifier, iconTextData, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m195913f(Modifier modifier, IconTextData iconTextData, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m195912e(modifier, iconTextData, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
