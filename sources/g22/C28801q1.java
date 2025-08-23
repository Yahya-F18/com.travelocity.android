package g22;

import androidx.compose.foundation.layout.C1998d1;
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
import c22.C7433c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import e22.C23881b;
import f22.InterfaceC26297a;
import java.util.Iterator;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.Deprecated;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import y12.SpacingConfig;
import y12.TemplateComponent;
import z12.C86512i;

/* compiled from: Spacing.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ly12/u0;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lf22/a;", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ly12/u0;Lf22/a;Landroidx/compose/runtime/a;II)V", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g22.q1 */
/* loaded from: classes19.dex */
public final class C28801q1 {
    @Deprecated
    /* renamed from: c */
    public static final void m85799c(Modifier modifier, @NotNull final TemplateComponent element, @NotNull final InterfaceC26297a viewModel, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        TemplateComponent templateComponent;
        InterfaceC26297a interfaceC26297a;
        int i17;
        int i18;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-44422660);
        int i19 = i15 & 1;
        if (i19 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(element) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            templateComponent = element;
            interfaceC26297a = viewModel;
            i17 = i14;
            i18 = i15;
        } else {
            if (i19 != 0) {
                modifier = Modifier.INSTANCE;
            }
            final Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-44422660, i16, -1, "com.eg.shareduicomponents.fastTrack.ui.views.Spacing (Spacing.kt:23)");
            }
            SpacingConfig spacing = element.getElement().getConfig().getSpacing();
            if (spacing == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.o1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C28801q1.m85800d(modifier2, element, viewModel, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            templateComponent = element;
            interfaceC26297a = viewModel;
            i17 = i14;
            i18 = i15;
            String marginSpace = spacing.getMarginSpace();
            interfaceC3048aMo12172C.mo12271u(-1198322017);
            C42759h c42759hM134760k = marginSpace == null ? null : C42759h.m134760k(C86512i.m271482a(marginSpace, interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1198322613);
            float fM48461s5 = c42759hM134760k == null ? C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b) : c42759hM134760k.m134769v();
            interfaceC3048aMo12172C.mo12262r();
            if (templateComponent.m266413c().isEmpty()) {
                interfaceC3048aMo12172C.mo12271u(1506814744);
                C2049t1.m7612a(C3519q2.m15206a(C2043r1.m7574i(modifier2, fM48461s5), "SPACING"), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1506995164);
                Modifier modifierM31224c = C7433c.m31224c(C3519q2.m15206a(C1998d1.m7350m(modifier2, 0.0f, fM48461s5, 1, null), "SPACING"), templateComponent.getElement().getMetadata().getAccessibilityNode());
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM31224c);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048aMo12172C.mo12271u(-1898402132);
                Iterator<T> it = templateComponent.m266413c().iterator();
                while (it.hasNext()) {
                    TemplateComponent templateComponentResolve = interfaceC26297a.resolve((String) it.next());
                    interfaceC3048aMo12172C.mo12271u(-1898400627);
                    if (templateComponentResolve != null) {
                        C23881b.m70231b(templateComponentResolve, interfaceC26297a, null, interfaceC3048aMo12172C, (i16 >> 3) & 112, 4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final TemplateComponent templateComponent2 = templateComponent;
            final int i24 = i18;
            final Modifier modifier3 = modifier;
            final int i25 = i17;
            final InterfaceC26297a interfaceC26297a2 = interfaceC26297a;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: g22.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28801q1.m85801e(modifier3, templateComponent2, interfaceC26297a2, i25, i24, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m85800d(Modifier modifier, TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85799c(modifier, templateComponent, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m85801e(Modifier modifier, TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85799c(modifier, templateComponent, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
