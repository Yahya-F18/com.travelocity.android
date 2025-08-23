package id3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21585p;
import db3.EGDSColorTheme;
import io.ably.lib.transport.Defaults;
import jb3.C36377f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSSwitchTheme.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0095\u0001\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\f\u001a\u00020\u0002\u0012\b\b\u0001\u0010\r\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010\u0016R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010\u0016R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0014\u001a\u0004\b$\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0014\u001a\u0004\b&\u0010\u0016R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u0014\u001a\u0004\b(\u0010\u0016R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u0014\u001a\u0004\b*\u0010\u0016R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u0014\u001a\u0004\b,\u0010\u0016R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u0014\u001a\u0004\b%\u0010\u0016R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u0014\u001a\u0004\b.\u0010\u0016R\u001a\u00102\u001a\u00020/8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b0\u00101R\u001a\u00104\u001a\u00020/8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b3\u00101R\u001a\u00106\u001a\u00020/8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b5\u00101R\u001a\u00108\u001a\u00020/8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b7\u00101R\u001a\u0010:\u001a\u00020/8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b9\u00101R\u001a\u0010<\u001a\u00020/8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b;\u00101R\u001a\u0010=\u001a\u00020/8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b-\u00101R\u001a\u0010?\u001a\u00020/8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b>\u00101R\u001a\u0010A\u001a\u00020/8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b@\u00101R\u001a\u0010C\u001a\u00020/8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bB\u00101R\u001a\u0010E\u001a\u00020/8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bD\u00101R\u001a\u0010G\u001a\u00020/8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bF\u00101R\u001a\u0010J\u001a\u00020H8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001f\u0010IR\u001a\u0010L\u001a\u00020H8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bK\u0010IR\u001a\u0010N\u001a\u00020H8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bM\u0010IR\u001a\u0010O\u001a\u00020H8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b'\u0010Ij\u0002\b5j\u0002\b9\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006P"}, m122960d2 = {"Lid3/a;", "", "", "containerSelectedBackgroundColorRes", "containerSelectedBorderColorRes", "containerUnselectedBackgroundColorRes", "containerUnselectedBorderColorRes", "handleSelectedBackgroundColorRes", "handleSelectedIconFillColorRes", "handleSelectedFocusBorderColorRes", "handleUnselectedBackgroundColorRes", "handleUnselectedIconFillColorRes", "handleUnselectedFocusBorderColorRes", "containerBorderWidthRes", "containerSpacingInnerRes", "containerSizingWidthRes", "handleSizingRes", "<init>", "(Ljava/lang/String;IIIIIIIIIIIIIII)V", "d", "I", "getContainerSelectedBackgroundColorRes", "()I", "e", "getContainerSelectedBorderColorRes", PhoneLaunchActivity.TAG, "getContainerUnselectedBackgroundColorRes", "g", "getContainerUnselectedBorderColorRes", "h", "getHandleSelectedBackgroundColorRes", "i", "getHandleSelectedIconFillColorRes", "j", "getHandleSelectedFocusBorderColorRes", "k", "getHandleUnselectedBackgroundColorRes", "l", "getHandleUnselectedIconFillColorRes", "m", "getHandleUnselectedFocusBorderColorRes", "n", "b", "o", "p", "q", "y", "Landroidx/compose/ui/graphics/Color;", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/runtime/a;I)J", "descriptionTextColor", "z", "labelTextColor", "r", "defaultBorderColor", "B", "selectedBorderColor", "s", "defaultFocusBorderColor", "C", "selectedFocusBorderColor", "defaultBackgroundColor", "A", "selectedBackgroundColor", "u", "defaultHandleIconColor", "E", "selectedHandleIconColor", "D", "selectedHandleColor", "t", "defaultHandleColor", "Ll2/h;", "(Landroidx/compose/runtime/a;I)F", "containerSizingWidth", "w", "handleFocusBorderWidth", "x", "handleSizing", "containerSpacingInner", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: id3.a */
/* loaded from: classes7.dex */
public final class EnumC34096a {

    /* renamed from: r */
    public static final EnumC34096a f129472r = new EnumC34096a("STANDARD", 0, C18376R.color.switch__container__selected__background_color, C18376R.color.switch__container__selected__border_color, C18376R.color.switch__container__unselected__background_color, C18376R.color.switch__container__unselected__border_color, C18376R.color.switch__handle__selected__background_color, C18376R.color.switch__handle__selected__icon__fill_color, C18376R.color.switch__handle__selected_focus__border_color, C18376R.color.switch__handle__unselected__background_color, C18376R.color.switch__handle__unselected__icon__fill_color, C18376R.color.switch__handle__unselected_focus__border_color, C18376R.dimen.switch__container__border_width, C18376R.dimen.switch__container__spacing_inner, C18376R.dimen.switch__container__sizing_width, C18376R.dimen.switch__handle__sizing);

    /* renamed from: s */
    public static final EnumC34096a f129473s = new EnumC34096a("ALWAYS_LIGHT", 1, C18376R.color.switch__light__container__selected__background_color, C18376R.color.switch__light__container__selected__border_color, C18376R.color.switch__light__container__unselected__background_color, C18376R.color.switch__light__container__unselected__border_color, C18376R.color.switch__light__handle__selected__background_color, C18376R.color.switch__light__handle__selected__icon__fill_color, C18376R.color.switch__light__handle__selected_focus__border_color, C18376R.color.switch__light__handle__unselected__background_color, C18376R.color.switch__light__handle__unselected__icon__fill_color, C18376R.color.switch__light__handle__unselected_focus__border_color, C18376R.dimen.switch__light__container__border_width, C18376R.dimen.switch__light__container__spacing_inner, C18376R.dimen.switch__light__container__sizing_width, C18376R.dimen.switch__light__handle__sizing);

    /* renamed from: t */
    public static final /* synthetic */ EnumC34096a[] f129474t;

    /* renamed from: u */
    public static final /* synthetic */ EnumEntries f129475u;

    /* renamed from: d, reason: from kotlin metadata */
    public final int containerSelectedBackgroundColorRes;

    /* renamed from: e, reason: from kotlin metadata */
    public final int containerSelectedBorderColorRes;

    /* renamed from: f, reason: from kotlin metadata */
    public final int containerUnselectedBackgroundColorRes;

    /* renamed from: g, reason: from kotlin metadata */
    public final int containerUnselectedBorderColorRes;

    /* renamed from: h, reason: from kotlin metadata */
    public final int handleSelectedBackgroundColorRes;

    /* renamed from: i, reason: from kotlin metadata */
    public final int handleSelectedIconFillColorRes;

    /* renamed from: j, reason: from kotlin metadata */
    public final int handleSelectedFocusBorderColorRes;

    /* renamed from: k, reason: from kotlin metadata */
    public final int handleUnselectedBackgroundColorRes;

    /* renamed from: l, reason: from kotlin metadata */
    public final int handleUnselectedIconFillColorRes;

    /* renamed from: m, reason: from kotlin metadata */
    public final int handleUnselectedFocusBorderColorRes;

    /* renamed from: n, reason: from kotlin metadata */
    public final int containerBorderWidthRes;

    /* renamed from: o, reason: from kotlin metadata */
    public final int containerSpacingInnerRes;

    /* renamed from: p, reason: from kotlin metadata */
    public final int containerSizingWidthRes;

    /* renamed from: q, reason: from kotlin metadata */
    public final int handleSizingRes;

    /* compiled from: EGDSSwitchTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: id3.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f129490a;

        static {
            int[] iArr = new int[EnumC34096a.values().length];
            try {
                iArr[EnumC34096a.f129472r.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC34096a.f129473s.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f129490a = iArr;
        }
    }

    static {
        EnumC34096a[] enumC34096aArrM101529a = m101529a();
        f129474t = enumC34096aArrM101529a;
        f129475u = EnumEntriesKt.m123683a(enumC34096aArrM101529a);
    }

    public EnumC34096a(String str, int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25, int i26, int i27, int i28, int i29, int i34, int i35, int i36) {
        this.containerSelectedBackgroundColorRes = i15;
        this.containerSelectedBorderColorRes = i16;
        this.containerUnselectedBackgroundColorRes = i17;
        this.containerUnselectedBorderColorRes = i18;
        this.handleSelectedBackgroundColorRes = i19;
        this.handleSelectedIconFillColorRes = i24;
        this.handleSelectedFocusBorderColorRes = i25;
        this.handleUnselectedBackgroundColorRes = i26;
        this.handleUnselectedIconFillColorRes = i27;
        this.handleUnselectedFocusBorderColorRes = i28;
        this.containerBorderWidthRes = i29;
        this.containerSpacingInnerRes = i34;
        this.containerSizingWidthRes = i35;
        this.handleSizingRes = i36;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC34096a[] m101529a() {
        return new EnumC34096a[]{f129472r, f129473s};
    }

    public static EnumC34096a valueOf(String str) {
        return (EnumC34096a) Enum.valueOf(EnumC34096a.class, str);
    }

    public static EnumC34096a[] values() {
        return (EnumC34096a[]) f129474t.clone();
    }

    @JvmName
    /* renamed from: A */
    public final long m101530A(InterfaceC3048a interfaceC3048a, int i14) {
        long jM108770a;
        interfaceC3048a.mo12271u(1022468011);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1022468011, i14, -1, "com.expediagroup.egds.components.core.model.switch.EGDSSwitchTheme.<get-selectedBackgroundColor> (EGDSSwitchTheme.kt:136)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f129490a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(2027018888);
            Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.containerSelectedBackgroundColorRes, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(65165942);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(65392189);
            jM108770a = C36377f.m108770a(this.containerSelectedBackgroundColorRes, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    @JvmName
    /* renamed from: B */
    public final long m101531B(InterfaceC3048a interfaceC3048a, int i14) {
        long jM108770a;
        interfaceC3048a.mo12271u(1469653415);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1469653415, i14, -1, "com.expediagroup.egds.components.core.model.switch.EGDSSwitchTheme.<get-selectedBorderColor> (EGDSSwitchTheme.kt:94)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f129490a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-1239998386);
            Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.containerSelectedBorderColorRes, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(-40171020);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(-39995717);
            jM108770a = C36377f.m108770a(this.containerSelectedBorderColorRes, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    @JvmName
    /* renamed from: C */
    public final long m101532C(InterfaceC3048a interfaceC3048a, int i14) {
        long jM108770a;
        interfaceC3048a.mo12271u(-1704987405);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1704987405, i14, -1, "com.expediagroup.egds.components.core.model.switch.EGDSSwitchTheme.<get-selectedFocusBorderColor> (EGDSSwitchTheme.kt:115)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f129490a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-1003497170);
            Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.handleSelectedFocusBorderColorRes, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(521622130);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(521822809);
            jM108770a = C36377f.m108770a(this.handleSelectedFocusBorderColorRes, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    @JvmName
    /* renamed from: D */
    public final long m101533D(InterfaceC3048a interfaceC3048a, int i14) {
        long jM108770a;
        interfaceC3048a.mo12271u(-444984929);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-444984929, i14, -1, "com.expediagroup.egds.components.core.model.switch.EGDSSwitchTheme.<get-selectedHandleColor> (EGDSSwitchTheme.kt:163)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f129490a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(1740451539);
            Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurface()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.handleSelectedBackgroundColorRes, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(1164265456);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(1164526487);
            jM108770a = C36377f.m108770a(this.handleSelectedBackgroundColorRes, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    @JvmName
    /* renamed from: E */
    public final long m101534E(InterfaceC3048a interfaceC3048a, int i14) {
        long jM108770a;
        interfaceC3048a.mo12271u(1136622673);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1136622673, i14, -1, "com.expediagroup.egds.components.core.model.switch.EGDSSwitchTheme.<get-selectedHandleIconColor> (EGDSSwitchTheme.kt:154)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f129490a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(235086234);
            Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.handleSelectedIconFillColorRes, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(1254264073);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(1254513584);
            jM108770a = C36377f.m108770a(this.handleSelectedIconFillColorRes, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    /* renamed from: b, reason: from getter */
    public final int getContainerBorderWidthRes() {
        return this.containerBorderWidthRes;
    }

    @JvmName
    /* renamed from: i */
    public final float m101536i(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48342d6;
        interfaceC3048a.mo12271u(-1755897154);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1755897154, i14, -1, "com.expediagroup.egds.components.core.model.switch.EGDSSwitchTheme.<get-containerSizingWidth> (EGDSSwitchTheme.kt:181)");
        }
        int i15 = a.f129490a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(45894943);
            fM48342d6 = C18518c.f60317a.m48342d6(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(45617413);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(45897060);
            fM48342d6 = C18518c.f60317a.m48382i6(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48342d6;
    }

    /* renamed from: l, reason: from getter */
    public final int getContainerSizingWidthRes() {
        return this.containerSizingWidthRes;
    }

    @JvmName
    /* renamed from: m */
    public final float m101538m(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48350e6;
        interfaceC3048a.mo12271u(1520969778);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1520969778, i14, -1, "com.expediagroup.egds.components.core.model.switch.EGDSSwitchTheme.<get-containerSpacingInner> (EGDSSwitchTheme.kt:199)");
        }
        int i15 = a.f129490a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(482677751);
            fM48350e6 = C18518c.f60317a.m48350e6(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(482378876);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(482679900);
            fM48350e6 = C18518c.f60317a.m48390j6(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48350e6;
    }

    /* renamed from: p, reason: from getter */
    public final int getContainerSpacingInnerRes() {
        return this.containerSpacingInnerRes;
    }

    @JvmName
    /* renamed from: q */
    public final long m101540q(InterfaceC3048a interfaceC3048a, int i14) {
        long jM108770a;
        interfaceC3048a.mo12271u(-125064781);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-125064781, i14, -1, "com.expediagroup.egds.components.core.model.switch.EGDSSwitchTheme.<get-defaultBackgroundColor> (EGDSSwitchTheme.kt:124)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f129490a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-591723643);
            Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurfaceVariant()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.containerUnselectedBackgroundColorRes, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(534892728);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(535107071);
            jM108770a = C36377f.m108770a(this.containerUnselectedBackgroundColorRes, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    @JvmName
    /* renamed from: r */
    public final long m101541r(InterfaceC3048a interfaceC3048a, int i14) {
        long jM108770a;
        interfaceC3048a.mo12271u(-1978764045);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1978764045, i14, -1, "com.expediagroup.egds.components.core.model.switch.EGDSSwitchTheme.<get-defaultBorderColor> (EGDSSwitchTheme.kt:82)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f129490a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(637871819);
            Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurfaceVariant()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.containerUnselectedBorderColorRes, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(851702070);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(851865853);
            jM108770a = C36377f.m108770a(this.containerUnselectedBorderColorRes, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    @JvmName
    /* renamed from: s */
    public final long m101542s(InterfaceC3048a interfaceC3048a, int i14) {
        long jM108770a;
        interfaceC3048a.mo12271u(-440920929);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-440920929, i14, -1, "com.expediagroup.egds.components.core.model.switch.EGDSSwitchTheme.<get-defaultFocusBorderColor> (EGDSSwitchTheme.kt:103)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f129490a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-568022641);
            Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurfaceVariant()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.handleUnselectedFocusBorderColorRes, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(-2096716688);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(-2096527817);
            jM108770a = C36377f.m108770a(this.handleUnselectedFocusBorderColorRes, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    @JvmName
    /* renamed from: t */
    public final long m101543t(InterfaceC3048a interfaceC3048a, int i14) {
        long jM108770a;
        interfaceC3048a.mo12271u(2005742451);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2005742451, i14, -1, "com.expediagroup.egds.components.core.model.switch.EGDSSwitchTheme.<get-defaultHandleColor> (EGDSSwitchTheme.kt:172)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f129490a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-675897553);
            Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurface()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.handleUnselectedBackgroundColorRes, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(2056138546);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(2056411193);
            jM108770a = C36377f.m108770a(this.handleUnselectedBackgroundColorRes, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    @JvmName
    /* renamed from: u */
    public final long m101544u(InterfaceC3048a interfaceC3048a, int i14) {
        long jM108770a;
        interfaceC3048a.mo12271u(1013420627);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1013420627, i14, -1, "com.expediagroup.egds.components.core.model.switch.EGDSSwitchTheme.<get-defaultHandleIconColor> (EGDSSwitchTheme.kt:145)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f129490a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(1911351702);
            Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM108770a = colorM13116j == null ? C36377f.m108770a(this.handleUnselectedIconFillColorRes, interfaceC3048a, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(1723990859);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(1724228786);
            jM108770a = C36377f.m108770a(this.handleUnselectedIconFillColorRes, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    @JvmName
    /* renamed from: v */
    public final long m101545v(InterfaceC3048a interfaceC3048a, int i14) {
        long jM47676jo;
        interfaceC3048a.mo12271u(-1195246605);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1195246605, i14, -1, "com.expediagroup.egds.components.core.model.switch.EGDSSwitchTheme.<get-descriptionTextColor> (EGDSSwitchTheme.kt:64)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f129490a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(1420827511);
            Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM47676jo = colorM13116j == null ? C18516a.f60310a.m47676jo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(1708265266);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(1708404337);
            jM47676jo = C18516a.f60310a.m47730lo(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47676jo;
    }

    @JvmName
    /* renamed from: w */
    public final float m101546w(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48358f6;
        interfaceC3048a.mo12271u(895184824);
        if (C3049b.m12463J()) {
            C3049b.m12472S(895184824, i14, -1, "com.expediagroup.egds.components.core.model.switch.EGDSSwitchTheme.<get-handleFocusBorderWidth> (EGDSSwitchTheme.kt:187)");
        }
        int i15 = a.f129490a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(1605216478);
            fM48358f6 = C18518c.f60317a.m48358f6(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(1604931586);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(1605218659);
            fM48358f6 = C18518c.f60317a.m48398k6(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48358f6;
    }

    @JvmName
    /* renamed from: x */
    public final float m101547x(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48366g6;
        interfaceC3048a.mo12271u(2086198784);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2086198784, i14, -1, "com.expediagroup.egds.components.core.model.switch.EGDSSwitchTheme.<get-handleSizing> (EGDSSwitchTheme.kt:193)");
        }
        int i15 = a.f129490a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-122561704);
            fM48366g6 = C18518c.f60317a.m48366g6(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(-122853754);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(-122559843);
            fM48366g6 = C18518c.f60317a.m48406l6(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48366g6;
    }

    /* renamed from: y, reason: from getter */
    public final int getHandleSizingRes() {
        return this.handleSizingRes;
    }

    @JvmName
    /* renamed from: z */
    public final long m101549z(InterfaceC3048a interfaceC3048a, int i14) {
        long jM47703ko;
        interfaceC3048a.mo12271u(229438323);
        if (C3049b.m12463J()) {
            C3049b.m12472S(229438323, i14, -1, "com.expediagroup.egds.components.core.model.switch.EGDSSwitchTheme.<get-labelTextColor> (EGDSSwitchTheme.kt:73)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        int i15 = a.f129490a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(807294213);
            Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM47703ko = colorM13116j == null ? C18516a.f60310a.m47703ko(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(302989482);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(303139427);
            jM47703ko = C18516a.f60310a.m47757mo(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47703ko;
    }
}
