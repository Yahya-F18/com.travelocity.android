package va2;

import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21573d;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;
import p197e2.LocaleList;
import p226f1.AbstractC26245g;
import p307i2.C33510a;
import p307i2.C33520k;
import p307i2.C33528s;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p607t1.C71323b;
import p607t1.C71327f;
import p724x1.PlatformTextStyle;
import p724x1.TextStyle;
import r72.C63815d;

/* compiled from: ScrimTextStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lva2/a;", "style", "Lx1/v0;", "b", "(Lva2/a;Landroidx/compose/runtime/a;I)Lx1/v0;", "", OTUXParamsKeys.OT_UX_FONT_SIZE, "fontWeight", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILandroidx/compose/runtime/a;I)Lx1/v0;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: va2.b */
/* loaded from: classes19.dex */
public final class C77515b {
    /* renamed from: a */
    public static final TextStyle m243242a(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        interfaceC3048a.mo12271u(-183140315);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-183140315, i16, -1, "com.eg.shareduicomponents.internal.composables.scrim.internalStyle (ScrimTextStyle.kt:39)");
        }
        TextStyle textStyle = new TextStyle(C71323b.m223039a(C18515R.color.scrim__bottom__title__text_color, interfaceC3048a, 0), C63815d.m198564a(i14, interfaceC3048a, i16 & 14), new FontWeight(C71327f.m223052c(i15, interfaceC3048a, (i16 >> 3) & 14)), (C7423y) null, (C7424z) null, C21573d.m63398a(), (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, new Shadow(C71323b.m223039a(C18515R.color.shadow__1_color, interfaceC3048a, 0), C21062h.m61909a(0.0f, 1.0f), 2.0f, null), (AbstractC26245g) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (C33528s) null, 16768984, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyle;
    }

    @NotNull
    /* renamed from: b */
    public static final TextStyle m243243b(@NotNull EnumC77514a style, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(style, "style");
        interfaceC3048a.mo12271u(1783017455);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1783017455, i14, -1, "com.eg.shareduicomponents.internal.composables.scrim.scrimTextStyle (ScrimTextStyle.kt:31)");
        }
        TextStyle textStyleM243242a = m243242a(style.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_FONT_SIZE java.lang.String(), style.getFontWeight(), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM243242a;
    }
}
