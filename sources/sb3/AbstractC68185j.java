package sb3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21585p;
import db3.EGDSColorTheme;
import jb3.C36377f;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSLoadingSpinnerType.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u001d2\u00020\u0001:\u0006\n\u000e\f\u0011\u000f\u0014B;\b\u0004\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\n\u0010\rR\u001a\u0010\u0018\u001a\u00020\u00138\u0000X\u0080D¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u00198AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u00198AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u001a\u0082\u0001\u0005\u001e\u001f !\"\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, m122960d2 = {"Lsb3/j;", "", "", "loadingSpinner", "spinnerSize", "opacityBorderColor", OTUXParamsKeys.OT_UX_BORDER_COLOR, OTUXParamsKeys.OT_UX_BORDER_WIDTH, "<init>", "(IIIII)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "b", "e", "getOpacityBorderColor", "d", "getBorderColor", "", PhoneLaunchActivity.TAG, "F", "getSpinnerFillOpacity$core_travelocityRelease", "()F", "spinnerFillOpacity", "Landroidx/compose/ui/graphics/Color;", "(Landroidx/compose/runtime/a;I)J", "fillColor", "opacityFillColor", "g", "Lsb3/j$b;", "Lsb3/j$c;", "Lsb3/j$d;", "Lsb3/j$e;", "Lsb3/j$f;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sb3.j */
/* loaded from: classes7.dex */
public abstract class AbstractC68185j {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final int f272764h = 0;

    /* renamed from: a, reason: from kotlin metadata */
    public final int loadingSpinner;

    /* renamed from: b, reason: from kotlin metadata */
    public final int spinnerSize;

    /* renamed from: c, reason: from kotlin metadata */
    public final int opacityBorderColor;

    /* renamed from: d, reason: from kotlin metadata */
    public final int borderColor;

    /* renamed from: e, reason: from kotlin metadata */
    public final int borderWidth;

    /* renamed from: f, reason: from kotlin metadata */
    public final float spinnerFillOpacity;

    /* compiled from: EGDSLoadingSpinnerType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lsb3/j$a;", "", "<init>", "()V", "", "ordinal", "Lsb3/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Lsb3/j;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sb3.j$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC68185j m213953a(int ordinal) {
            return ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? e.f272781i : b.f272771i : d.f272779i : f.f272783i : c.f272777i;
        }

        public Companion() {
        }
    }

    /* compiled from: EGDSLoadingSpinnerType.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u0012\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u001a\u0010\u0016\u001a\u00020\u00138AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, m122960d2 = {"Lsb3/j$b;", "Lsb3/j;", "<init>", "()V", "", "j", "I", "g", "()I", "elevation", "k", "h", "spinnerBackground", "l", "getFloatingBackgroundColor", "floatingBackgroundColor", "m", "i", "spinnerFloatingSize", "Landroidx/compose/ui/graphics/Color;", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)J", "backgroundColor", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sb3.j$b */
    public static final class b extends AbstractC68185j {

        /* renamed from: i */
        @NotNull
        public static final b f272771i = new b();

        /* renamed from: j, reason: from kotlin metadata */
        public static final int elevation = C18376R.dimen.loading_spinner__large__floating__shadow_elevation;

        /* renamed from: k, reason: from kotlin metadata */
        public static final int spinnerBackground = C18376R.drawable.loading_spinner_floating_background;

        /* renamed from: l, reason: from kotlin metadata */
        public static final int floatingBackgroundColor = C18376R.color.loading_spinner__large__floating__background_color;

        /* renamed from: m, reason: from kotlin metadata */
        public static final int spinnerFloatingSize = C18376R.dimen.loading_spinner__large__floating__sizing;

        /* renamed from: n */
        public static final int f272776n = 0;

        public b() {
            super(C18376R.drawable.loading_spinner_large, C18376R.dimen.loading_spinner__large__sizing, C18376R.color.loading_spinner__opacity__border_color, C18376R.color.loading_spinner__border_color, C18376R.dimen.loading_spinner__large__border_width, null);
        }

        @JvmName
        /* renamed from: f */
        public final long m213954f(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-52306359);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-52306359, i14, -1, "com.expediagroup.egds.components.core.model.EGDSLoadingSpinnerType.Floating.<get-backgroundColor> (EGDSLoadingSpinnerType.kt:84)");
            }
            EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
            Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceHighElevation()) : null;
            long jM108770a = colorM13116j == null ? C36377f.m108770a(floatingBackgroundColor, interfaceC3048a, 0) : colorM13116j.getValue();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return jM108770a;
        }

        /* renamed from: g */
        public final int m213955g() {
            return elevation;
        }

        /* renamed from: h */
        public final int m213956h() {
            return spinnerBackground;
        }

        /* renamed from: i */
        public final int m213957i() {
            return spinnerFloatingSize;
        }
    }

    /* compiled from: EGDSLoadingSpinnerType.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lsb3/j$c;", "Lsb3/j;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sb3.j$c */
    public static final class c extends AbstractC68185j {

        /* renamed from: i */
        @NotNull
        public static final c f272777i = new c();

        /* renamed from: j */
        public static final int f272778j = 0;

        public c() {
            super(C18376R.drawable.loading_spinner_large, C18376R.dimen.loading_spinner__large__sizing, C18376R.color.loading_spinner__opacity__border_color, C18376R.color.loading_spinner__border_color, C18376R.dimen.loading_spinner__large__border_width, null);
        }
    }

    /* compiled from: EGDSLoadingSpinnerType.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lsb3/j$d;", "Lsb3/j;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sb3.j$d */
    public static final class d extends AbstractC68185j {

        /* renamed from: i */
        @NotNull
        public static final d f272779i = new d();

        /* renamed from: j */
        public static final int f272780j = 0;

        public d() {
            super(C18376R.drawable.loading_spinner_large_inverse, C18376R.dimen.loading_spinner__large__sizing, C18376R.color.loading_spinner__inverse__opacity__border_color, C18376R.color.loading_spinner__inverse__border_color, C18376R.dimen.loading_spinner__large__border_width, null);
        }
    }

    /* compiled from: EGDSLoadingSpinnerType.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lsb3/j$e;", "Lsb3/j;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sb3.j$e */
    public static final class e extends AbstractC68185j {

        /* renamed from: i */
        @NotNull
        public static final e f272781i = new e();

        /* renamed from: j */
        public static final int f272782j = 0;

        public e() {
            super(C18376R.drawable.loading_spinner_small, C18376R.dimen.loading_spinner__small__sizing, C18376R.color.loading_spinner__opacity__border_color, C18376R.color.loading_spinner__border_color, C18376R.dimen.loading_spinner__small__border_width, null);
        }
    }

    /* compiled from: EGDSLoadingSpinnerType.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lsb3/j$f;", "Lsb3/j;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sb3.j$f */
    public static final class f extends AbstractC68185j {

        /* renamed from: i */
        @NotNull
        public static final f f272783i = new f();

        /* renamed from: j */
        public static final int f272784j = 0;

        public f() {
            super(C18376R.drawable.loading_spinner_small_inverse, C18376R.dimen.loading_spinner__small__sizing, C18376R.color.loading_spinner__inverse__opacity__border_color, C18376R.color.loading_spinner__inverse__border_color, C18376R.dimen.loading_spinner__small__border_width, null);
        }
    }

    public /* synthetic */ AbstractC68185j(int i14, int i15, int i16, int i17, int i18, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, i15, i16, i17, i18);
    }

    /* renamed from: a, reason: from getter */
    public final int getBorderWidth() {
        return this.borderWidth;
    }

    @JvmName
    /* renamed from: b */
    public final long m213949b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1807165891);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1807165891, i14, -1, "com.expediagroup.egds.components.core.model.EGDSLoadingSpinnerType.<get-fillColor> (EGDSLoadingSpinnerType.kt:90)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getPrimary()) : null;
        long jM108770a = colorM13116j == null ? C36377f.m108770a(this.borderColor, interfaceC3048a, 0) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    /* renamed from: c, reason: from getter */
    public final int getLoadingSpinner() {
        return this.loadingSpinner;
    }

    @JvmName
    /* renamed from: d */
    public final long m213951d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1547803889);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1547803889, i14, -1, "com.expediagroup.egds.components.core.model.EGDSLoadingSpinnerType.<get-opacityFillColor> (EGDSLoadingSpinnerType.kt:99)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(Color.m13120n(eGDSColorTheme.getPrimary(), this.spinnerFillOpacity, 0.0f, 0.0f, 0.0f, 14, null)) : null;
        long jM108770a = colorM13116j == null ? C36377f.m108770a(this.opacityBorderColor, interfaceC3048a, 0) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    /* renamed from: e, reason: from getter */
    public final int getSpinnerSize() {
        return this.spinnerSize;
    }

    public AbstractC68185j(int i14, int i15, int i16, int i17, int i18) {
        this.loadingSpinner = i14;
        this.spinnerSize = i15;
        this.opacityBorderColor = i16;
        this.borderColor = i17;
        this.borderWidth = i18;
        this.spinnerFillOpacity = 0.28f;
    }
}
