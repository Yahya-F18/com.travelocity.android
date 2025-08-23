package mc3;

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
import org.jetbrains.annotations.NotNull;

/* compiled from: DialogColors.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0007\u001a\u00020\u00048AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00048AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\n"}, m122960d2 = {"Lmc3/a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)J", "dialogHeadingColor", "b", "dialogParagraphColor", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mc3.a */
/* loaded from: classes7.dex */
public final class C46641a {

    /* renamed from: a */
    @NotNull
    public static final C46641a f187438a = new C46641a();

    @JvmName
    /* renamed from: a */
    public final long m146900a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(2029528341);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2029528341, i14, -1, "com.expediagroup.egds.components.core.model.dialog.DialogColors.<get-dialogHeadingColor> (DialogColors.kt:10)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM47183R6 = colorM13116j == null ? C18516a.f60310a.m47183R6(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47183R6;
    }

    @JvmName
    /* renamed from: b */
    public final long m146901b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1772947797);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1772947797, i14, -1, "com.expediagroup.egds.components.core.model.dialog.DialogColors.<get-dialogParagraphColor> (DialogColors.kt:14)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM47209S6 = colorM13116j == null ? C18516a.f60310a.m47209S6(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47209S6;
    }
}
