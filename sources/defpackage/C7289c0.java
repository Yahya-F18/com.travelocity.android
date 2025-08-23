package defpackage;

import androidx.compose.foundation.C2654u;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PillarPageColor.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u0014\u0010\u0003\u001a\u00020\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0005\u001a\u00020\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0002¨\u0006\u0006"}, m122960d2 = {"Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)J", "pillarPageBorderColor", "b", "pillarPageCellBackground", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c0 */
/* loaded from: classes2.dex */
public final class C7289c0 {
    @JvmName
    /* renamed from: a */
    public static final long m30707a(InterfaceC3048a interfaceC3048a, int i14) {
        long jM47120Ol;
        interfaceC3048a.mo12271u(1285752678);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1285752678, i14, -1, "<get-pillarPageBorderColor> (PillarPageColor.kt:7)");
        }
        if (C2654u.m10476a(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(308737822);
            jM47120Ol = C18516a.f60310a.m47198Rl(interfaceC3048a, C18516a.f60311b);
        } else {
            interfaceC3048a.mo12271u(308738717);
            jM47120Ol = C18516a.f60310a.m47120Ol(interfaceC3048a, C18516a.f60311b);
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47120Ol;
    }

    @JvmName
    /* renamed from: b */
    public static final long m30708b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(164969686);
        if (C3049b.m12463J()) {
            C3049b.m12472S(164969686, i14, -1, "<get-pillarPageCellBackground> (PillarPageColor.kt:11)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurface()) : null;
        long jM47913so = colorM13116j == null ? C18516a.f60310a.m47913so(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47913so;
    }
}
