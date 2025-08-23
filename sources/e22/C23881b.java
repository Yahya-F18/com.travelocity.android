package e22;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import f22.InterfaceC26297a;
import g22.C28751e;
import g22.C28763h;
import g22.C28768i0;
import g22.C28777k1;
import g22.C28779l;
import g22.C28784m0;
import g22.C28789n1;
import g22.C28801q1;
import g22.C28806r2;
import g22.C28807s;
import g22.C28808s0;
import g22.C28816u1;
import g22.C28823x;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.lu0;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import y12.TemplateComponent;

/* compiled from: TemplateMapper.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ly12/u0;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lf22/a;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Ly12/u0;Lf22/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e22.b */
/* loaded from: classes19.dex */
public final class C23881b {

    /* compiled from: TemplateMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e22.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f83762a;

        static {
            int[] iArr = new int[lu0.values().length];
            try {
                iArr[lu0.f195254g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[lu0.f195257j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[lu0.f195260m.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[lu0.f195266s.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[lu0.f195255h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[lu0.f195259l.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[lu0.f195264q.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[lu0.f195268u.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[lu0.f195262o.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[lu0.f195263p.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[lu0.f195261n.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[lu0.f195267t.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[lu0.f195256i.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f83762a = iArr;
        }
    }

    /* renamed from: b */
    public static final void m70231b(@NotNull TemplateComponent element, @NotNull InterfaceC26297a viewModel, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC26297a interfaceC26297a;
        Modifier modifier2;
        TemplateComponent templateComponent;
        Modifier modifier3;
        final Modifier modifier4;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(434825477);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(element) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            templateComponent = element;
            interfaceC26297a = viewModel;
            modifier4 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier5 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(434825477, i16, -1, "com.eg.shareduicomponents.fastTrack.ui.templateRenderer.TemplateApiMapper (TemplateMapper.kt:27)");
            }
            switch (a.f83762a[element.getElement().getType().ordinal()]) {
                case 1:
                    interfaceC26297a = viewModel;
                    modifier2 = modifier5;
                    templateComponent = element;
                    interfaceC3048aMo12172C.mo12271u(-170543332);
                    int i18 = i16 << 3;
                    C28751e.m85701d(modifier2, templateComponent, interfaceC26297a, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | (i18 & 112) | (i18 & 896), 0);
                    interfaceC3048aMo12172C.mo12262r();
                    break;
                case 2:
                    interfaceC26297a = viewModel;
                    modifier2 = modifier5;
                    templateComponent = element;
                    interfaceC3048aMo12172C.mo12271u(-170409257);
                    int i19 = i16 << 3;
                    C28807s.m85847g(modifier2, templateComponent, interfaceC26297a, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | (i19 & 112) | (i19 & 896), 0);
                    interfaceC3048aMo12172C.mo12262r();
                    break;
                case 3:
                    interfaceC26297a = viewModel;
                    modifier2 = modifier5;
                    templateComponent = element;
                    interfaceC3048aMo12172C.mo12271u(-170268424);
                    int i24 = i16 << 3;
                    C28768i0.m85725l(modifier2, templateComponent, interfaceC26297a, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | (i24 & 112) | (i24 & 896), 0);
                    interfaceC3048aMo12172C.mo12262r();
                    break;
                case 4:
                    interfaceC26297a = viewModel;
                    modifier2 = modifier5;
                    templateComponent = element;
                    interfaceC3048aMo12172C.mo12271u(-170132551);
                    int i25 = i16 << 3;
                    C28801q1.m85799c(modifier2, templateComponent, interfaceC26297a, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | (i25 & 112) | (i25 & 896), 0);
                    interfaceC3048aMo12172C.mo12262r();
                    break;
                case 5:
                    interfaceC26297a = viewModel;
                    modifier2 = modifier5;
                    templateComponent = element;
                    interfaceC3048aMo12172C.mo12271u(-169996616);
                    int i26 = i16 << 3;
                    C28763h.m85711c(modifier2, templateComponent, interfaceC26297a, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | (i26 & 112) | (i26 & 896), 0);
                    interfaceC3048aMo12172C.mo12262r();
                    break;
                case 6:
                    interfaceC3048aMo12172C.mo12271u(-169863812);
                    C28823x.m85873c(element, viewModel, modifier5, interfaceC3048aMo12172C, i16 & 1022, 0);
                    templateComponent = element;
                    modifier2 = modifier5;
                    interfaceC26297a = viewModel;
                    interfaceC3048aMo12172C.mo12262r();
                    break;
                case 7:
                    interfaceC26297a = viewModel;
                    modifier3 = modifier5;
                    templateComponent = element;
                    interfaceC3048aMo12172C.mo12271u(-169734480);
                    C28789n1.m85789c(templateComponent, null, interfaceC3048aMo12172C, i16 & 14, 2);
                    interfaceC3048aMo12172C.mo12262r();
                    modifier2 = modifier3;
                    break;
                case 8:
                    interfaceC26297a = viewModel;
                    modifier3 = modifier5;
                    templateComponent = element;
                    interfaceC3048aMo12172C.mo12271u(-169644890);
                    C28806r2.m85829s(templateComponent, interfaceC26297a, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
                    interfaceC3048aMo12172C.mo12262r();
                    modifier2 = modifier3;
                    break;
                case 9:
                    interfaceC26297a = viewModel;
                    modifier3 = modifier5;
                    templateComponent = element;
                    interfaceC3048aMo12172C.mo12271u(-169525230);
                    C28808s0.m85858c(modifier3, templateComponent, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | ((i16 << 3) & 112));
                    interfaceC3048aMo12172C.mo12262r();
                    modifier2 = modifier3;
                    break;
                case 10:
                    interfaceC26297a = viewModel;
                    modifier2 = modifier5;
                    templateComponent = element;
                    interfaceC3048aMo12172C.mo12271u(-169416389);
                    int i27 = i16 << 3;
                    C28777k1.m85761r(modifier2, templateComponent, interfaceC26297a, null, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | (i27 & 112) | (i27 & 896), 8);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12262r();
                    break;
                case 11:
                    modifier2 = modifier5;
                    interfaceC3048aMo12172C.mo12271u(-169266690);
                    C28784m0.m85783d(modifier2, viewModel, element, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | (i16 & 112) | ((i16 << 6) & 896), 0);
                    interfaceC26297a = viewModel;
                    templateComponent = element;
                    interfaceC3048aMo12172C.mo12262r();
                    break;
                case 12:
                    interfaceC26297a = viewModel;
                    interfaceC3048aMo12172C.mo12271u(-168985892);
                    C28816u1.m85867d(element, modifier5, interfaceC26297a, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 3) & 112) | ((i16 << 3) & 896), 0);
                    templateComponent = element;
                    modifier2 = modifier5;
                    interfaceC3048aMo12172C.mo12262r();
                    break;
                case 13:
                    interfaceC3048aMo12172C.mo12271u(-168851538);
                    int i28 = (i16 >> 6) & 14;
                    int i29 = i16 << 3;
                    interfaceC26297a = viewModel;
                    modifier2 = modifier5;
                    templateComponent = element;
                    C28779l.m85776d(modifier2, templateComponent, interfaceC26297a, interfaceC3048aMo12172C, i28 | (i29 & 112) | (i29 & 896), 0);
                    interfaceC3048aMo12172C.mo12262r();
                    break;
                default:
                    interfaceC3048aMo12172C.mo12271u(-168729925);
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC26297a = viewModel;
                    modifier2 = modifier5;
                    templateComponent = element;
                    break;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final TemplateComponent templateComponent2 = templateComponent;
            final InterfaceC26297a interfaceC26297a2 = interfaceC26297a;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e22.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23881b.m70232c(templateComponent2, interfaceC26297a2, modifier4, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m70232c(TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m70231b(templateComponent, interfaceC26297a, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
