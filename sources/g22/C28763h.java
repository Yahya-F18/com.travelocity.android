package g22;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c22.C7433c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import f22.InterfaceC26297a;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import y12.CarouselConfig;
import y12.ImagesList;
import y12.TemplateComponent;

/* compiled from: Carousel.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ly12/u0;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lf22/a;", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ly12/u0;Lf22/a;Landroidx/compose/runtime/a;II)V", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g22.h */
/* loaded from: classes19.dex */
public final class C28763h {
    /* renamed from: c */
    public static final void m85711c(Modifier modifier, @NotNull final TemplateComponent element, @NotNull final InterfaceC26297a viewModel, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC26297a interfaceC26297a;
        int i17;
        int i18;
        TemplateComponent templateComponent;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(24081110);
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
            modifier2 = modifier;
            interfaceC26297a = viewModel;
            i17 = i14;
            i18 = i15;
            templateComponent = element;
        } else {
            if (i19 != 0) {
                modifier = Modifier.INSTANCE;
            }
            final Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(24081110, i16, -1, "com.eg.shareduicomponents.fastTrack.ui.views.Carousel (Carousel.kt:15)");
            }
            CarouselConfig carousel = element.getElement().getConfig().getCarousel();
            if (carousel == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C28763h.m85712d(modifier3, element, viewModel, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC26297a = viewModel;
            i17 = i14;
            i18 = i15;
            templateComponent = element;
            interfaceC3048aMo12172C.mo12271u(-626839466);
            if (!templateComponent.m266413c().isEmpty()) {
                C28750d2.m85692o(interfaceC26297a, C3519q2.m15206a(C7433c.m31224c(modifier3, templateComponent.getElement().getMetadata().getAccessibilityNode()), "CAROUSEL"), templateComponent, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | ((i16 << 3) & 896), 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            List<ImagesList> listM266301a = carousel.m266301a();
            if (listM266301a == null || listM266301a.isEmpty()) {
                listM266301a = null;
            }
            if (listM266301a != null) {
                C28736a0.m85674c(C3519q2.m15206a(C7433c.m31224c(modifier3, templateComponent.getElement().getMetadata().getAccessibilityNode()), "CAROUSEL"), listM266301a, interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final TemplateComponent templateComponent2 = templateComponent;
            final int i24 = i18;
            final int i25 = i17;
            final InterfaceC26297a interfaceC26297a2 = interfaceC26297a;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: g22.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28763h.m85713e(modifier2, templateComponent2, interfaceC26297a2, i25, i24, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m85712d(Modifier modifier, TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85711c(modifier, templateComponent, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m85713e(Modifier modifier, TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85711c(modifier, templateComponent, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
