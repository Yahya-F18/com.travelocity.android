package g22;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c22.C7433c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import hq1.C32718a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.yt0;
import org.jetbrains.annotations.NotNull;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import y12.MediaConfig;
import y12.TemplateComponent;
import z12.C86515l;

/* compiled from: Media.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ly12/u0;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ly12/u0;Landroidx/compose/runtime/a;I)V", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g22.s0 */
/* loaded from: classes19.dex */
public final class C28808s0 {
    /* renamed from: c */
    public static final void m85858c(@NotNull final Modifier modifier, @NotNull final TemplateComponent element, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EnumC62199a enumC62199aM96931e;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(element, "element");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-72438357);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(element) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-72438357, i15, -1, "com.eg.shareduicomponents.fastTrack.ui.views.Media (Media.kt:19)");
            }
            MediaConfig media = element.getElement().getConfig().getMedia();
            if (media == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.q0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C28808s0.m85859d(modifier, element, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            AbstractC62205g.FillMaxWidth fillMaxWidth = new AbstractC62205g.FillMaxWidth(0.0f, 1, null);
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(media.getUrl(), false, null, false, 14, null);
            Modifier modifierM31224c = C7433c.m31224c(C2043r1.m7563G(modifier, null, false, 3, null), element.getElement().getMetadata().getAccessibilityNode());
            yt0 aspectRatioV2 = media.getAspectRatioV2();
            if (aspectRatioV2 == null || (enumC62199aM96931e = C86515l.m271512c(aspectRatioV2, null, 1, null)) == null) {
                enumC62199aM96931e = C32718a.m96931e(media.getAspectRatio(), null, 1, null);
            }
            EnumC62199a enumC62199a = enumC62199aM96931e;
            String description = media.getDescription();
            if (description == null) {
                description = "";
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(remote, modifierM31224c, description, fillMaxWidth, enumC62199a, C86515l.m271514e(media.getRoundedCorner()), C86515l.m271513d(media.getImageFit()), 0, false, null, null, null, null, interfaceC3048a2, 0, 0, 8064);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: g22.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28808s0.m85860e(modifier, element, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m85859d(Modifier modifier, TemplateComponent templateComponent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85858c(modifier, templateComponent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m85860e(Modifier modifier, TemplateComponent templateComponent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85858c(modifier, templateComponent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
