package xc3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expediagroup.egds.components.core.C18376R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21585p;
import db3.EGDSColorTheme;
import jb3.C36377f;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSMoreInfoTriggerTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\n8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\u00020\n8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0014"}, m122960d2 = {"Lxc3/d;", "", "Lxc3/a;", "colors", "<init>", "(Ljava/lang/String;ILxc3/a;)V", "d", "Lxc3/a;", "getColors", "()Lxc3/a;", "Landroidx/compose/ui/graphics/Color;", "i", "(Landroidx/compose/runtime/a;I)J", OTUXParamsKeys.OT_UX_TEXT_COLOR, "b", OTUXParamsKeys.OT_UX_ICON_COLOR, "e", PhoneLaunchActivity.TAG, "g", "h", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xc3.d */
/* loaded from: classes7.dex */
public final class EnumC82460d {

    /* renamed from: e */
    public static final EnumC82460d f340391e = new EnumC82460d(OneKeyLoyaltyFragment.DEFAULT, 0, new EGDSMoreInfoColors(C18376R.color.more_info_trigger__default__text_color, C18376R.color.more_info_trigger__default__icon__fill_color));

    /* renamed from: f */
    public static final EnumC82460d f340392f = new EnumC82460d("EMPHASIS", 1, new EGDSMoreInfoColors(C18376R.color.more_info_trigger__emphasis__text_color, C18376R.color.more_info_trigger__emphasis__icon__fill_color));

    /* renamed from: g */
    public static final EnumC82460d f340393g = new EnumC82460d("POSITIVE", 2, new EGDSMoreInfoColors(C18376R.color.more_info_trigger__positive__text_color, C18376R.color.more_info_trigger__positive__icon__fill_color));

    /* renamed from: h */
    public static final EnumC82460d f340394h = new EnumC82460d("NEGATIVE", 3, new EGDSMoreInfoColors(C18376R.color.more_info_trigger__negative__text_color, C18376R.color.more_info_trigger__negative__icon__fill_color));

    /* renamed from: i */
    public static final EnumC82460d f340395i = new EnumC82460d("INVERSE", 4, new EGDSMoreInfoColors(C18376R.color.more_info_trigger__inverse__text_color, C18376R.color.more_info_trigger__inverse__icon__fill_color));

    /* renamed from: j */
    public static final /* synthetic */ EnumC82460d[] f340396j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f340397k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGDSMoreInfoColors colors;

    /* compiled from: EGDSMoreInfoTriggerTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: xc3.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f340399a;

        static {
            int[] iArr = new int[EnumC82460d.values().length];
            try {
                iArr[EnumC82460d.f340393g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC82460d.f340394h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC82460d.f340395i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f340399a = iArr;
        }
    }

    static {
        EnumC82460d[] enumC82460dArrM260481a = m260481a();
        f340396j = enumC82460dArrM260481a;
        f340397k = EnumEntriesKt.m123683a(enumC82460dArrM260481a);
    }

    public EnumC82460d(String str, int i14, EGDSMoreInfoColors eGDSMoreInfoColors) {
        this.colors = eGDSMoreInfoColors;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC82460d[] m260481a() {
        return new EnumC82460d[]{f340391e, f340392f, f340393g, f340394h, f340395i};
    }

    public static EnumC82460d valueOf(String str) {
        return (EnumC82460d) Enum.valueOf(EnumC82460d.class, str);
    }

    public static EnumC82460d[] values() {
        return (EnumC82460d[]) f340396j.clone();
    }

    @JvmName
    /* renamed from: b */
    public final long m260482b(InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM108770a;
        interfaceC3048a.mo12271u(536195734);
        if (C3049b.m12463J()) {
            C3049b.m12472S(536195734, i14, -1, "com.expediagroup.egds.components.core.model.moreInfoTrigger.EGDSMoreInfoTriggerTheme.<get-iconColor> (EGDSMoreInfoTriggerTheme.kt:55)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f340399a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-779877191);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getPositive()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.colors.getIconFillColor(), interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(-779801799);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getCritical()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.colors.getIconFillColor(), interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 != 3) {
            interfaceC3048a.mo12271u(-779648008);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.colors.getIconFillColor(), interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-779727151);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getInverseOnSurface()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.colors.getIconFillColor(), interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    @JvmName
    /* renamed from: i */
    public final long m260483i(InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM108770a;
        interfaceC3048a.mo12271u(-685548754);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-685548754, i14, -1, "com.expediagroup.egds.components.core.model.moreInfoTrigger.EGDSMoreInfoTriggerTheme.<get-textColor> (EGDSMoreInfoTriggerTheme.kt:43)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f340399a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(373572105);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getPositive()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.colors.getTextColor(), interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(373643529);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getCritical()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.colors.getTextColor(), interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (i15 != 3) {
            interfaceC3048a.mo12271u(373789384);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.colors.getTextColor(), interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(373714209);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getInverseOnSurface()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.colors.getTextColor(), interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }
}
