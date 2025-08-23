package wb3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18516a;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21585p;
import db3.EGDSColorTheme;
import jb3.C36377f;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSBannerTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\n8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\u00020\n8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u0011\u001a\u00020\n8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u001a\u0010\u0013\u001a\u00020\n8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u001a\u0010\u0015\u001a\u00020\n8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0014\u0010\fj\u0002\b\u0016j\u0002\b\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, m122960d2 = {"Lwb3/d;", "", "", "background", "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "Landroidx/compose/ui/graphics/Color;", "m", "(Landroidx/compose/runtime/a;I)J", "headingColor", "l", "descriptionColor", "p", OTUXParamsKeys.OT_UX_ICON_COLOR, "q", OTUXParamsKeys.OT_UX_LINK_COLOR, "i", "backgroundColor", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wb3.d */
/* loaded from: classes7.dex */
public final class EnumC79141d {

    /* renamed from: e */
    public static final EnumC79141d f325972e = new EnumC79141d("CRITICAL", 0, C18376R.color.banner__critical__background_color);

    /* renamed from: f */
    public static final EnumC79141d f325973f = new EnumC79141d("ERROR", 1, C18376R.color.banner__error__background_color);

    /* renamed from: g */
    public static final /* synthetic */ EnumC79141d[] f325974g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f325975h;

    /* renamed from: d, reason: from kotlin metadata */
    public final int background;

    static {
        EnumC79141d[] enumC79141dArrM249512a = m249512a();
        f325974g = enumC79141dArrM249512a;
        f325975h = EnumEntriesKt.m123683a(enumC79141dArrM249512a);
    }

    public EnumC79141d(String str, int i14, int i15) {
        this.background = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC79141d[] m249512a() {
        return new EnumC79141d[]{f325972e, f325973f};
    }

    public static EnumC79141d valueOf(String str) {
        return (EnumC79141d) Enum.valueOf(EnumC79141d.class, str);
    }

    public static EnumC79141d[] values() {
        return (EnumC79141d[]) f325974g.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getBackground() {
        return this.background;
    }

    @JvmName
    /* renamed from: i */
    public final long m249514i(InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        interfaceC3048a.mo12271u(1840611101);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1840611101, i14, -1, "com.expediagroup.egds.components.core.model.banner.EGDSBannerTheme.<get-backgroundColor> (EGDSBannerTheme.kt:48)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (eGDSColorTheme != null) {
            colorM13116j = Color.m13116j(this == f325973f ? eGDSColorTheme.getCritical() : eGDSColorTheme.getInverseSurface());
        } else {
            colorM13116j = null;
        }
        long jM108770a = colorM13116j == null ? C36377f.m108770a(this.background, interfaceC3048a, 0) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    @JvmName
    /* renamed from: l */
    public final long m249515l(InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        interfaceC3048a.mo12271u(1701003579);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1701003579, i14, -1, "com.expediagroup.egds.components.core.model.banner.EGDSBannerTheme.<get-descriptionColor> (EGDSBannerTheme.kt:24)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (eGDSColorTheme != null) {
            colorM13116j = Color.m13116j(this == f325973f ? eGDSColorTheme.getOnCritical() : eGDSColorTheme.getInverseOnSurface());
        } else {
            colorM13116j = null;
        }
        long jM47151Q0 = colorM13116j == null ? C18516a.f60310a.m47151Q0(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47151Q0;
    }

    @JvmName
    /* renamed from: m */
    public final long m249516m(InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        interfaceC3048a.mo12271u(-2139446149);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2139446149, i14, -1, "com.expediagroup.egds.components.core.model.banner.EGDSBannerTheme.<get-headingColor> (EGDSBannerTheme.kt:16)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (eGDSColorTheme != null) {
            colorM13116j = Color.m13116j(this == f325973f ? eGDSColorTheme.getOnCritical() : eGDSColorTheme.getInverseOnSurface());
        } else {
            colorM13116j = null;
        }
        long jM47177R0 = colorM13116j == null ? C18516a.f60310a.m47177R0(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47177R0;
    }

    @JvmName
    /* renamed from: p */
    public final long m249517p(InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        interfaceC3048a.mo12271u(959797939);
        if (C3049b.m12463J()) {
            C3049b.m12472S(959797939, i14, -1, "com.expediagroup.egds.components.core.model.banner.EGDSBannerTheme.<get-iconColor> (EGDSBannerTheme.kt:32)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (eGDSColorTheme != null) {
            colorM13116j = Color.m13116j(this == f325973f ? eGDSColorTheme.getOnCritical() : eGDSColorTheme.getInverseOnSurface());
        } else {
            colorM13116j = null;
        }
        long jM47203S0 = colorM13116j == null ? C18516a.f60310a.m47203S0(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47203S0;
    }

    @JvmName
    /* renamed from: q */
    public final long m249518q(InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        interfaceC3048a.mo12271u(-361361419);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-361361419, i14, -1, "com.expediagroup.egds.components.core.model.banner.EGDSBannerTheme.<get-linkColor> (EGDSBannerTheme.kt:40)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (eGDSColorTheme != null) {
            colorM13116j = Color.m13116j(this == f325973f ? eGDSColorTheme.getOnCritical() : eGDSColorTheme.getInverseOnSurface());
        } else {
            colorM13116j = null;
        }
        long jM47229T0 = colorM13116j == null ? C18516a.f60310a.m47229T0(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47229T0;
    }
}
