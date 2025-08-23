package g22;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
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
import vq1.C78226i;
import y12.ClientSideAnalytics;
import y12.TemplateComponent;

/* compiled from: IntersectionComponent.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lf22/a;", "viewModel", "Ly12/u0;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "d", "(Landroidx/compose/ui/Modifier;Lf22/a;Ly12/u0;Landroidx/compose/runtime/a;II)V", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g22.m0 */
/* loaded from: classes19.dex */
public final class C28784m0 {
    @Deprecated
    /* renamed from: d */
    public static final void m85783d(Modifier modifier, @NotNull final InterfaceC26297a interfaceC26297a, @NotNull final TemplateComponent element, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final TemplateComponent templateComponent;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048a3;
        final InterfaceC26297a viewModel = interfaceC26297a;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(element, "element");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1809057174);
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
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(element) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
            templateComponent = element;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1809057174, i16, -1, "com.eg.shareduicomponents.fastTrack.ui.views.IntersectionComponent (IntersectionComponent.kt:18)");
            }
            if (element.getElement().getConfig().getIntersection() == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final Modifier modifier5 = modifier4;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.j0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C28784m0.m85784e(modifier5, viewModel, element, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            templateComponent = element;
            String id4 = templateComponent.getId();
            boolean trackOnce = templateComponent.getElement().getConfig().getIntersection().getTrackOnce();
            interfaceC3048aMo12172C.mo12271u(1546915543);
            int i18 = i16 & 112;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(templateComponent) | (i18 == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(viewModel)));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: g22.k0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28784m0.m85785f(templateComponent, viewModel);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C78226i.m245677h(modifier4, id4, trackOnce, false, (Function0) objMo12199O, 4, null), "INTERSECTION_TRACKER");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            interfaceC3048aMo12172C.mo12271u(696861377);
            Iterator<T> it = templateComponent.m266413c().iterator();
            while (it.hasNext()) {
                TemplateComponent templateComponentResolve = viewModel.resolve((String) it.next());
                interfaceC3048aMo12172C.mo12271u(696862762);
                if (templateComponentResolve == null) {
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                } else {
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                    C23881b.m70231b(templateComponentResolve, interfaceC26297a, null, interfaceC3048a3, i18, 4);
                }
                interfaceC3048a3.mo12262r();
                viewModel = interfaceC26297a;
                interfaceC3048aMo12172C = interfaceC3048a3;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final TemplateComponent templateComponent2 = templateComponent;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: g22.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28784m0.m85786g(modifier3, interfaceC26297a, templateComponent2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m85784e(Modifier modifier, InterfaceC26297a interfaceC26297a, TemplateComponent templateComponent, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85783d(modifier, interfaceC26297a, templateComponent, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m85785f(TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a) {
        ClientSideAnalytics impressionAnalytics = templateComponent.getElement().getConfig().getIntersection().getImpressionAnalytics();
        if (impressionAnalytics != null) {
            interfaceC26297a.mo78035q0(impressionAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m85786g(Modifier modifier, InterfaceC26297a interfaceC26297a, TemplateComponent templateComponent, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85783d(modifier, interfaceC26297a, templateComponent, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
