package ip2;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p724x1.SpanStyle;

/* compiled from: SearchLocationCustomTextInputSpanStyles.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, m122960d2 = {"Lip2/c;", "", "<init>", "()V", "Lx1/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Lx1/e0;", "customInputTextTypedSpanStyle", "b", "customSuggestionTextSpanStyle", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ip2.c */
/* loaded from: classes2.dex */
public final class C35299c {

    /* renamed from: a */
    @NotNull
    public static final C35299c f134844a = new C35299c();

    @JvmName
    @NotNull
    /* renamed from: a */
    public final SpanStyle m105536a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1832691590);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1832691590, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.utils.SearchLocationCustomTextInputSpanStyles.<get-customInputTextTypedSpanStyle> (SearchLocationCustomTextInputSpanStyles.kt:11)");
        }
        FontWeight fontWeight = new FontWeight(600);
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        SpanStyle spanStyle = new SpanStyle(colorM13116j == null ? C18516a.f60310a.m47409Zo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue(), 0L, fontWeight, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65530, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return spanStyle;
    }

    @JvmName
    @NotNull
    /* renamed from: b */
    public final SpanStyle m105537b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1733172094);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1733172094, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.utils.SearchLocationCustomTextInputSpanStyles.<get-customSuggestionTextSpanStyle> (SearchLocationCustomTextInputSpanStyles.kt:19)");
        }
        FontWeight fontWeight = new FontWeight(600);
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurfaceVariant()) : null;
        SpanStyle spanStyle = new SpanStyle(colorM13116j == null ? C18516a.f60310a.m47146Pl(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue(), 0L, fontWeight, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65530, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return spanStyle;
    }
}
