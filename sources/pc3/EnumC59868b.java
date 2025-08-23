package pc3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21585p;
import db3.EGDSColorTheme;
import jb3.C36377f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSIconSpotlightTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u001a\u0010\u0010\u001a\u00020\r8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\r8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fj\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, m122960d2 = {"Lpc3/b;", "", "", "background", "tint", "<init>", "(Ljava/lang/String;III)V", "d", "I", "b", "()I", "e", "m", "Landroidx/compose/ui/graphics/Color;", "i", "(Landroidx/compose/runtime/a;I)J", "backgroundColor", "l", OTUXParamsKeys.OT_UX_ICON_COLOR, PhoneLaunchActivity.TAG, "g", "h", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pc3.b */
/* loaded from: classes7.dex */
public final class EnumC59868b {

    /* renamed from: f */
    public static final EnumC59868b f237984f = new EnumC59868b("INFO", 0, C18376R.color.icon__spotlight__info__background_color, C18376R.color.icon__spotlight__info__icon__fill_color);

    /* renamed from: g */
    public static final EnumC59868b f237985g = new EnumC59868b("POSITIVE", 1, C18376R.color.icon__spotlight__positive__background_color, C18376R.color.icon__spotlight__positive__icon__fill_color);

    /* renamed from: h */
    public static final EnumC59868b f237986h = new EnumC59868b("WARNING", 2, C18376R.color.icon__spotlight__warning__background_color, C18376R.color.icon__spotlight__warning__icon__fill_color);

    /* renamed from: i */
    public static final EnumC59868b f237987i = new EnumC59868b("STANDARD", 3, C18376R.color.icon__spotlight__standard__background_color, C18376R.color.icon__spotlight__standard__icon__fill_color);

    /* renamed from: j */
    public static final /* synthetic */ EnumC59868b[] f237988j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f237989k;

    /* renamed from: d, reason: from kotlin metadata */
    public final int background;

    /* renamed from: e, reason: from kotlin metadata */
    public final int tint;

    /* compiled from: EGDSIconSpotlightTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: pc3.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f237992a;

        static {
            int[] iArr = new int[EnumC59868b.values().length];
            try {
                iArr[EnumC59868b.f237984f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC59868b.f237985g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC59868b.f237986h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC59868b.f237987i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f237992a = iArr;
        }
    }

    static {
        EnumC59868b[] enumC59868bArrM187173a = m187173a();
        f237988j = enumC59868bArrM187173a;
        f237989k = EnumEntriesKt.m123683a(enumC59868bArrM187173a);
    }

    public EnumC59868b(String str, int i14, int i15, int i16) {
        this.background = i15;
        this.tint = i16;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC59868b[] m187173a() {
        return new EnumC59868b[]{f237984f, f237985g, f237986h, f237987i};
    }

    public static EnumC59868b valueOf(String str) {
        return (EnumC59868b) Enum.valueOf(EnumC59868b.class, str);
    }

    public static EnumC59868b[] values() {
        return (EnumC59868b[]) f237988j.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getBackground() {
        return this.background;
    }

    @JvmName
    /* renamed from: i */
    public final long m187175i(InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM108770a;
        interfaceC3048a.mo12271u(2146415110);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2146415110, i14, -1, "com.expediagroup.egds.components.core.model.icon.EGDSIconSpotlightTheme.<get-backgroundColor> (EGDSIconSpotlightTheme.kt:29)");
        }
        EGDSColorTheme c21572c = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f237992a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(545358324);
            colorM13116j = c21572c != null ? Color.m13116j(c21572c.getInfoContainer()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.background, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(545433840);
            colorM13116j = c21572c != null ? Color.m13116j(c21572c.getPositiveContainer()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.background, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 == 3) {
            interfaceC3048a.mo12271u(545512208);
            colorM13116j = c21572c != null ? Color.m13116j(c21572c.getCriticalContainer()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.background, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 4) {
                interfaceC3048a.mo12271u(-2060656865);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(545591568);
            colorM13116j = c21572c != null ? Color.m13116j(c21572c.getTertiaryContainer()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.background, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    @JvmName
    /* renamed from: l */
    public final long m187176l(InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM108770a;
        interfaceC3048a.mo12271u(-599466852);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-599466852, i14, -1, "com.expediagroup.egds.components.core.model.icon.EGDSIconSpotlightTheme.<get-iconColor> (EGDSIconSpotlightTheme.kt:41)");
        }
        EGDSColorTheme c21572c = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f237992a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(43805613);
            colorM13116j = c21572c != null ? Color.m13116j(c21572c.getOnInfoContainer()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.tint, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(43877161);
            colorM13116j = c21572c != null ? Color.m13116j(c21572c.getOnPositiveContainer()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.tint, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 == 3) {
            interfaceC3048a.mo12271u(43951561);
            colorM13116j = c21572c != null ? Color.m13116j(c21572c.getOnCriticalContainer()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.tint, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 4) {
                interfaceC3048a.mo12271u(832642026);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(44026643);
            colorM13116j = c21572c != null ? Color.m13116j(c21572c.getOnSurface()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.tint, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    /* renamed from: m, reason: from getter */
    public final int getTint() {
        return this.tint;
    }
}
