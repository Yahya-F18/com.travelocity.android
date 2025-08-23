package g22;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c22.C7433c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import e22.C23881b;
import f22.InterfaceC26297a;
import i22.C33536c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ou0;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import y12.ContainerConfig;
import y12.ExperimentalPadding;
import y12.FlexContainer;
import y12.TemplateComponent;
import z12.C86512i;

/* compiled from: Container.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\u001a)\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a5\u0010\r\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a5\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ly12/u0;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lf22/a;", "viewModel", "", "g", "(Landroidx/compose/ui/Modifier;Ly12/u0;Lf22/a;Landroidx/compose/runtime/a;II)V", "Ly12/i;", "config", "", "content", "m", "(Landroidx/compose/ui/Modifier;Ly12/i;Ljava/util/List;Lf22/a;Landroidx/compose/runtime/a;I)V", "j", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g22.s */
/* loaded from: classes19.dex */
public final class C28807s {

    /* compiled from: Container.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: g22.s$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f106888a;

        static {
            int[] iArr = new int[ou0.values().length];
            try {
                iArr[ou0.f197274h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f106888a = iArr;
        }
    }

    /* renamed from: g */
    public static final void m85847g(Modifier modifier, @NotNull final TemplateComponent element, @NotNull final InterfaceC26297a viewModel, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        TemplateComponent templateComponent;
        int i17;
        int i18;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC26297a interfaceC26297a;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-891336260);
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
            i17 = i14;
            i18 = i15;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC26297a = viewModel;
        } else {
            if (i19 != 0) {
                modifier = Modifier.INSTANCE;
            }
            final Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-891336260, i16, -1, "com.eg.shareduicomponents.fastTrack.ui.views.Container (Container.kt:33)");
            }
            ContainerConfig container = element.getElement().getConfig().getContainer();
            if (container == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.m
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C28807s.m85848h(modifier2, element, viewModel, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            templateComponent = element;
            i17 = i14;
            i18 = i15;
            List<String> listM266413c = templateComponent.m266413c();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listM266413c.iterator();
            while (it.hasNext()) {
                TemplateComponent templateComponentResolve = viewModel.resolve((String) it.next());
                if (templateComponentResolve != null) {
                    arrayList.add(templateComponentResolve);
                }
            }
            FlexContainer flex = container.getFlex();
            ExperimentalPadding padding = flex != null ? flex.getPadding() : null;
            interfaceC3048aMo12172C.mo12271u(1501690743);
            InterfaceC2006f1 interfaceC2006f1M271486e = padding == null ? null : C86512i.m271486e(padding, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12262r();
            if (interfaceC2006f1M271486e == null) {
                interfaceC2006f1M271486e = C1998d1.m7340c(0.0f, 0.0f, 3, null);
            }
            Modifier modifierM31224c = C7433c.m31224c(C1998d1.m7347j(modifier2, interfaceC2006f1M271486e), templateComponent.getElement().getMetadata().getAccessibilityNode());
            FlexContainer flex2 = container.getFlex();
            ou0 direction = flex2 != null ? flex2.getDirection() : null;
            if ((direction != null ? a.f106888a[direction.ordinal()] : -1) == 1) {
                interfaceC3048aMo12172C.mo12271u(-691928908);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC26297a = viewModel;
                m85853m(modifierM31224c, container, arrayList, interfaceC26297a, interfaceC3048a2, (i16 << 3) & 7168);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC26297a = viewModel;
                interfaceC3048a2.mo12271u(-691745791);
                m85850j(modifierM31224c, container, arrayList, interfaceC26297a, interfaceC3048a2, (i16 << 3) & 7168);
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final TemplateComponent templateComponent2 = templateComponent;
            final int i24 = i18;
            final Modifier modifier3 = modifier;
            final int i25 = i17;
            final InterfaceC26297a interfaceC26297a2 = interfaceC26297a;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: g22.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28807s.m85849i(modifier3, templateComponent2, interfaceC26297a2, i25, i24, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m85848h(Modifier modifier, TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85847g(modifier, templateComponent, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m85849i(Modifier modifier, TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85847g(modifier, templateComponent, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m85850j(final Modifier modifier, final ContainerConfig containerConfig, final List<TemplateComponent> list, final InterfaceC26297a interfaceC26297a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC26297a interfaceC26297a2 = interfaceC26297a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1573045222);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(containerConfig) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC26297a2) : interfaceC3048aMo12172C.mo12203Q(interfaceC26297a2) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1573045222, i15, -1, "com.eg.shareduicomponents.fastTrack.ui.views.ExperimentalFlexColumn (Container.kt:101)");
            }
            interfaceC3048aMo12172C.mo12271u(-571671853);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-571670093);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "CONTAINER_COLUMN");
            interfaceC3048aMo12172C.mo12271u(-571663927);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: g22.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28807s.m85851k(interfaceC53434f1, interfaceC53434f12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM99618c = C33536c.m99618c(C33536c.m99619d(C3343t0.m14150a(modifierM15206a, (Function1) objMo12199O3), interfaceC53434f12.getIntValue(), interfaceC53434f1.getIntValue(), containerConfig.getImpression(), interfaceC26297a2), containerConfig.getAction(), interfaceC26297a2);
            C2008g.m mVarM99629n = C33536c.m99629n(containerConfig.getFlex(), interfaceC3048aMo12172C, 0);
            FlexContainer flex = containerConfig.getFlex();
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM99629n, C33536c.m99626k(flex != null ? flex.getHorizontal() : null), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM99618c);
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
            interfaceC3048aMo12172C.mo12271u(-717023961);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C23881b.m70231b((TemplateComponent) it.next(), interfaceC26297a2, null, interfaceC3048aMo12172C, (i15 >> 6) & 112, 4);
                interfaceC26297a2 = interfaceC26297a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28807s.m85852l(modifier, containerConfig, list, interfaceC26297a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m85851k(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53434f1.setIntValue(C42769r.m134846g(it.mo14052b()));
        interfaceC53434f12.setIntValue(C42769r.m134845f(it.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m85852l(Modifier modifier, ContainerConfig containerConfig, List list, InterfaceC26297a interfaceC26297a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85850j(modifier, containerConfig, list, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m85853m(final Modifier modifier, final ContainerConfig containerConfig, final List<TemplateComponent> list, final InterfaceC26297a interfaceC26297a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC26297a interfaceC26297a2 = interfaceC26297a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(808907616);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(containerConfig) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC26297a2) : interfaceC3048aMo12172C.mo12203Q(interfaceC26297a2) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(808907616, i16, -1, "com.eg.shareduicomponents.fastTrack.ui.views.ExperimentalFlexRow (Container.kt:67)");
            }
            interfaceC3048aMo12172C.mo12271u(1912358335);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1912360095);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(modifier, "CONTAINER_ROW"), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(1912366069);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: g22.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28807s.m85854n(interfaceC53434f1, interfaceC53434f12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM99618c = C33536c.m99618c(C33536c.m99619d(C3343t0.m14150a(modifierM7573h, (Function1) objMo12199O3), interfaceC53434f12.getIntValue(), interfaceC53434f12.getIntValue(), containerConfig.getImpression(), interfaceC26297a2), containerConfig.getAction(), interfaceC26297a2);
            FlexContainer flex = containerConfig.getFlex();
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C33536c.m99628m(containerConfig.getFlex(), interfaceC3048aMo12172C, 0), C33536c.m99627l(flex != null ? flex.getVertical() : null), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM99618c);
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
            interfaceC3048aMo12172C.mo12271u(-1244730061);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C23881b.m70231b((TemplateComponent) it.next(), interfaceC26297a2, null, interfaceC3048aMo12172C, (i16 >> 6) & 112, 4);
                interfaceC26297a2 = interfaceC26297a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28807s.m85855o(modifier, containerConfig, list, interfaceC26297a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m85854n(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53434f1.setIntValue(C42769r.m134846g(it.mo14052b()));
        interfaceC53434f12.setIntValue(C42769r.m134845f(it.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m85855o(Modifier modifier, ContainerConfig containerConfig, List list, InterfaceC26297a interfaceC26297a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85853m(modifier, containerConfig, list, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
