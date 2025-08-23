package of3;

import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.AbstractC7402n;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p197e2.LocaleList;
import p226f1.AbstractC26245g;
import p307i2.C33510a;
import p307i2.C33528s;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p724x1.C81427q0;
import p724x1.C81429r0;
import p724x1.PlatformTextStyle;
import p724x1.TextStyle;

/* compiled from: Utilities.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\"\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\"\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0007H\u0001ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0018\u0010\f\u001a\u00020\u0002*\u00020\u00078CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/v0;", "style", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lx1/v0;Landroidx/compose/runtime/a;I)F", "Lmd3/a;", "b", "(Ljava/lang/String;Lmd3/a;Landroidx/compose/runtime/a;I)F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd3/a;Landroidx/compose/runtime/a;I)Lx1/v0;", "toTextStyle", "trips_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: of3.a */
/* loaded from: classes6.dex */
public final class C57467a {
    @JvmName
    /* renamed from: a */
    public static final TextStyle m179514a(AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1075359525);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1075359525, i14, -1, "com.expediagroup.egds.components.trips.models.<get-toTextStyle> (Utilities.kt:24)");
        }
        int i15 = AbstractC52073a.f208120e;
        int i16 = i14 & 14;
        TextStyle textStyle = new TextStyle(0L, abstractC52073a.mo163777b(interfaceC3048a, i15 | i16), abstractC52073a.getTextWeight().getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String(), (C7423y) null, (C7424z) null, (AbstractC7402n) null, (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, abstractC52073a.getTextDecoration(), (Shadow) null, (AbstractC26245g) null, abstractC52073a.getAlignment(), 0, abstractC52073a.mo163778c(interfaceC3048a, i16 | i15), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (C33528s) null, 16609273, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return textStyle;
    }

    /* renamed from: b */
    public static final float m179515b(@NotNull String text, @NotNull AbstractC52073a style, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(style, "style");
        interfaceC3048a.mo12197N(-1352383048);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1352383048, i14, -1, "com.expediagroup.egds.components.trips.models.measureTextWidth (Utilities.kt:20)");
        }
        float fM179516c = m179516c(text, m179514a(style, interfaceC3048a, AbstractC52073a.f208120e | ((i14 >> 3) & 14)), interfaceC3048a, i14 & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return fM179516c;
    }

    /* renamed from: c */
    public static final float m179516c(@NotNull String text, @NotNull TextStyle style, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(style, "style");
        interfaceC3048a.mo12197N(1036545287);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1036545287, i14, -1, "com.expediagroup.egds.components.trips.models.measureTextWidth (Utilities.kt:12)");
        }
        float fMo6764w = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6764w(C42769r.m134846g(C81427q0.m257741b(C81429r0.m257750a(0, interfaceC3048a, 0, 1), text, style, 0, false, 0, 0L, null, null, null, false, 1020, null).getSize()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return fMo6764w;
    }
}
