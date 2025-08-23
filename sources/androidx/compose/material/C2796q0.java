package androidx.compose.material;

import androidx.compose.animation.C1835r0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C53493s2;
import kotlin.C76914j;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.C0009e;
import p002a0.InterfaceC0014j;

/* compiled from: TextFieldDefaults.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0003\u0018\u00002\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b\"\u0010#J%\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0017¢\u0006\u0004\b$\u0010\u001fJ-\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b%\u0010#J-\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b&\u0010#J\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b)\u0010(J-\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b+\u0010#J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b,\u0010(J\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001aH\u0017¢\u0006\u0004\b-\u0010(J\u001a\u00100\u001a\u00020\u001a2\b\u0010/\u001a\u0004\u0018\u00010.H\u0096\u0002¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104R\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b'\u00105R\u001a\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001e\u00105R\u001a\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b&\u00105R\u001a\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b%\u00105R\u001a\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b+\u00105R\u001a\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b$\u00105R\u001a\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b)\u00105R\u001a\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b,\u00105R\u001a\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\"\u00105R\u001a\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b-\u00105R\u001a\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b6\u00105R\u001a\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b7\u00105R\u001a\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b8\u00105R\u001a\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b9\u00105R\u001a\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b:\u00105R\u001a\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b;\u00105R\u001a\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b<\u00105R\u001a\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b=\u00105R\u001a\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b>\u00105R\u001a\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b?\u00105R\u001a\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b@\u00105\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006B²\u0006\f\u0010A\u001a\u00020\u001a8\nX\u008a\u0084\u0002²\u0006\f\u0010A\u001a\u00020\u001a8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/material/q0;", "Landroidx/compose/material/t3;", "Landroidx/compose/ui/graphics/Color;", OTUXParamsKeys.OT_UX_TEXT_COLOR, "disabledTextColor", "cursorColor", "errorCursorColor", "focusedIndicatorColor", "unfocusedIndicatorColor", "errorIndicatorColor", "disabledIndicatorColor", "leadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "trailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "backgroundColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "placeholderColor", "disabledPlaceholderColor", "<init>", "(JJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "isError", "Ln0/d3;", "b", "(ZZLandroidx/compose/runtime/a;I)Ln0/d3;", "La0/j;", "interactionSource", "i", "(ZZLa0/j;Landroidx/compose/runtime/a;I)Ln0/d3;", PhoneLaunchActivity.TAG, "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLandroidx/compose/runtime/a;I)Ln0/d3;", "g", "error", "e", "h", "j", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "focused", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.q0 */
/* loaded from: classes.dex */
public final class C2796q0 implements InterfaceC2817t3 {

    /* renamed from: a, reason: from kotlin metadata */
    public final long textColor;

    /* renamed from: b, reason: from kotlin metadata */
    public final long disabledTextColor;

    /* renamed from: c, reason: from kotlin metadata */
    public final long cursorColor;

    /* renamed from: d, reason: from kotlin metadata */
    public final long errorCursorColor;

    /* renamed from: e, reason: from kotlin metadata */
    public final long focusedIndicatorColor;

    /* renamed from: f, reason: from kotlin metadata */
    public final long unfocusedIndicatorColor;

    /* renamed from: g, reason: from kotlin metadata */
    public final long errorIndicatorColor;

    /* renamed from: h, reason: from kotlin metadata */
    public final long disabledIndicatorColor;

    /* renamed from: i, reason: from kotlin metadata */
    public final long leadingIconColor;

    /* renamed from: j, reason: from kotlin metadata */
    public final long disabledLeadingIconColor;

    /* renamed from: k, reason: from kotlin metadata */
    public final long errorLeadingIconColor;

    /* renamed from: l, reason: from kotlin metadata */
    public final long trailingIconColor;

    /* renamed from: m, reason: from kotlin metadata */
    public final long disabledTrailingIconColor;

    /* renamed from: n, reason: from kotlin metadata */
    public final long errorTrailingIconColor;

    /* renamed from: o, reason: from kotlin metadata */
    public final long backgroundColor;

    /* renamed from: p, reason: from kotlin metadata */
    public final long focusedLabelColor;

    /* renamed from: q, reason: from kotlin metadata */
    public final long unfocusedLabelColor;

    /* renamed from: r, reason: from kotlin metadata */
    public final long disabledLabelColor;

    /* renamed from: s, reason: from kotlin metadata */
    public final long errorLabelColor;

    /* renamed from: t, reason: from kotlin metadata */
    public final long placeholderColor;

    /* renamed from: u, reason: from kotlin metadata */
    public final long disabledPlaceholderColor;

    public /* synthetic */ C2796q0(long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, long j27, long j28, long j29, long j34, long j35, long j36, long j37, long j38, long j39, long j44, long j45, long j46, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, j16, j17, j18, j19, j24, j25, j26, j27, j28, j29, j34, j35, j36, j37, j38, j39, j44, j45, j46);
    }

    /* renamed from: k */
    public static final boolean m11106k(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: l */
    public static final boolean m11107l(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    @Override // androidx.compose.material.InterfaceC2817t3
    @NotNull
    /* renamed from: a */
    public InterfaceC53426d3<Color> mo11108a(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1423938813);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1423938813, i14, -1, "androidx.compose.material.DefaultTextFieldColors.backgroundColor (TextFieldDefaults.kt:881)");
        }
        InterfaceC53426d3<Color> interfaceC53426d3M167631r = C53493s2.m167631r(Color.m13116j(this.backgroundColor), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M167631r;
    }

    @Override // androidx.compose.material.InterfaceC2817t3
    @NotNull
    /* renamed from: b */
    public InterfaceC53426d3<Color> mo11109b(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1016171324);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1016171324, i14, -1, "androidx.compose.material.DefaultTextFieldColors.leadingIconColor (TextFieldDefaults.kt:807)");
        }
        InterfaceC53426d3<Color> interfaceC53426d3M167631r = C53493s2.m167631r(Color.m13116j(!z14 ? this.disabledLeadingIconColor : z15 ? this.errorLeadingIconColor : this.leadingIconColor), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M167631r;
    }

    @Override // androidx.compose.material.InterfaceC2817t3
    @NotNull
    /* renamed from: c */
    public InterfaceC53426d3<Color> mo11110c(boolean z14, boolean z15, @NotNull InterfaceC0014j interfaceC0014j, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC53426d3<Color> interfaceC53426d3M167631r;
        interfaceC3048a.mo12271u(998675979);
        if (C3049b.m12463J()) {
            C3049b.m12472S(998675979, i14, -1, "androidx.compose.material.DefaultTextFieldColors.indicatorColor (TextFieldDefaults.kt:864)");
        }
        long j14 = !z14 ? this.disabledIndicatorColor : z15 ? this.errorIndicatorColor : m11106k(C0009e.m10a(interfaceC0014j, interfaceC3048a, (i14 >> 6) & 14)) ? this.focusedIndicatorColor : this.unfocusedIndicatorColor;
        if (z14) {
            interfaceC3048a.mo12271u(1613846559);
            interfaceC3048a2 = interfaceC3048a;
            interfaceC53426d3M167631r = C1835r0.m6486b(j14, C76914j.m240974n(150, 0, null, 6, null), null, null, interfaceC3048a2, 48, 12);
            interfaceC3048a2.mo12262r();
        } else {
            interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12271u(1613949417);
            interfaceC53426d3M167631r = C53493s2.m167631r(Color.m13116j(j14), interfaceC3048a2, 0);
            interfaceC3048a2.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return interfaceC53426d3M167631r;
    }

    @Override // androidx.compose.material.InterfaceC2817t3
    @NotNull
    /* renamed from: d */
    public InterfaceC53426d3<Color> mo11111d(boolean z14, boolean z15, @NotNull InterfaceC0014j interfaceC0014j, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1383318157);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1383318157, i14, -1, "androidx.compose.material.DefaultTextFieldColors.trailingIconColor (TextFieldDefaults.kt:849)");
        }
        InterfaceC53426d3<Color> interfaceC53426d3M167631r = C53493s2.m167631r(Color.m13116j(!z14 ? this.disabledTrailingIconColor : z15 ? this.errorTrailingIconColor : this.trailingIconColor), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M167631r;
    }

    @Override // androidx.compose.material.InterfaceC2817t3
    @NotNull
    /* renamed from: e */
    public InterfaceC53426d3<Color> mo11112e(boolean z14, boolean z15, @NotNull InterfaceC0014j interfaceC0014j, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(727091888);
        if (C3049b.m12463J()) {
            C3049b.m12472S(727091888, i14, -1, "androidx.compose.material.DefaultTextFieldColors.labelColor (TextFieldDefaults.kt:895)");
        }
        InterfaceC53426d3<Color> interfaceC53426d3M167631r = C53493s2.m167631r(Color.m13116j(!z14 ? this.disabledLabelColor : z15 ? this.errorLabelColor : m11107l(C0009e.m10a(interfaceC0014j, interfaceC3048a, (i14 >> 6) & 14)) ? this.focusedLabelColor : this.unfocusedLabelColor), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M167631r;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || C2796q0.class != other.getClass()) {
            return false;
        }
        C2796q0 c2796q0 = (C2796q0) other;
        return Color.m13122p(this.textColor, c2796q0.textColor) && Color.m13122p(this.disabledTextColor, c2796q0.disabledTextColor) && Color.m13122p(this.cursorColor, c2796q0.cursorColor) && Color.m13122p(this.errorCursorColor, c2796q0.errorCursorColor) && Color.m13122p(this.focusedIndicatorColor, c2796q0.focusedIndicatorColor) && Color.m13122p(this.unfocusedIndicatorColor, c2796q0.unfocusedIndicatorColor) && Color.m13122p(this.errorIndicatorColor, c2796q0.errorIndicatorColor) && Color.m13122p(this.disabledIndicatorColor, c2796q0.disabledIndicatorColor) && Color.m13122p(this.leadingIconColor, c2796q0.leadingIconColor) && Color.m13122p(this.disabledLeadingIconColor, c2796q0.disabledLeadingIconColor) && Color.m13122p(this.errorLeadingIconColor, c2796q0.errorLeadingIconColor) && Color.m13122p(this.trailingIconColor, c2796q0.trailingIconColor) && Color.m13122p(this.disabledTrailingIconColor, c2796q0.disabledTrailingIconColor) && Color.m13122p(this.errorTrailingIconColor, c2796q0.errorTrailingIconColor) && Color.m13122p(this.backgroundColor, c2796q0.backgroundColor) && Color.m13122p(this.focusedLabelColor, c2796q0.focusedLabelColor) && Color.m13122p(this.unfocusedLabelColor, c2796q0.unfocusedLabelColor) && Color.m13122p(this.disabledLabelColor, c2796q0.disabledLabelColor) && Color.m13122p(this.errorLabelColor, c2796q0.errorLabelColor) && Color.m13122p(this.placeholderColor, c2796q0.placeholderColor) && Color.m13122p(this.disabledPlaceholderColor, c2796q0.disabledPlaceholderColor);
    }

    @Override // androidx.compose.material.InterfaceC2817t3
    @NotNull
    /* renamed from: f */
    public InterfaceC53426d3<Color> mo11113f(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(225259054);
        if (C3049b.m12463J()) {
            C3049b.m12472S(225259054, i14, -1, "androidx.compose.material.DefaultTextFieldColors.trailingIconColor (TextFieldDefaults.kt:834)");
        }
        InterfaceC53426d3<Color> interfaceC53426d3M167631r = C53493s2.m167631r(Color.m13116j(!z14 ? this.disabledTrailingIconColor : z15 ? this.errorTrailingIconColor : this.trailingIconColor), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M167631r;
    }

    @Override // androidx.compose.material.InterfaceC2817t3
    @NotNull
    /* renamed from: g */
    public InterfaceC53426d3<Color> mo11114g(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(264799724);
        if (C3049b.m12463J()) {
            C3049b.m12472S(264799724, i14, -1, "androidx.compose.material.DefaultTextFieldColors.placeholderColor (TextFieldDefaults.kt:886)");
        }
        InterfaceC53426d3<Color> interfaceC53426d3M167631r = C53493s2.m167631r(Color.m13116j(z14 ? this.placeholderColor : this.disabledPlaceholderColor), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M167631r;
    }

    @Override // androidx.compose.material.InterfaceC2817t3
    @NotNull
    /* renamed from: h */
    public InterfaceC53426d3<Color> mo11115h(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(9804418);
        if (C3049b.m12463J()) {
            C3049b.m12472S(9804418, i14, -1, "androidx.compose.material.DefaultTextFieldColors.textColor (TextFieldDefaults.kt:908)");
        }
        InterfaceC53426d3<Color> interfaceC53426d3M167631r = C53493s2.m167631r(Color.m13116j(z14 ? this.textColor : this.disabledTextColor), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M167631r;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((Color.m13128v(this.textColor) * 31) + Color.m13128v(this.disabledTextColor)) * 31) + Color.m13128v(this.cursorColor)) * 31) + Color.m13128v(this.errorCursorColor)) * 31) + Color.m13128v(this.focusedIndicatorColor)) * 31) + Color.m13128v(this.unfocusedIndicatorColor)) * 31) + Color.m13128v(this.errorIndicatorColor)) * 31) + Color.m13128v(this.disabledIndicatorColor)) * 31) + Color.m13128v(this.leadingIconColor)) * 31) + Color.m13128v(this.disabledLeadingIconColor)) * 31) + Color.m13128v(this.errorLeadingIconColor)) * 31) + Color.m13128v(this.trailingIconColor)) * 31) + Color.m13128v(this.disabledTrailingIconColor)) * 31) + Color.m13128v(this.errorTrailingIconColor)) * 31) + Color.m13128v(this.backgroundColor)) * 31) + Color.m13128v(this.focusedLabelColor)) * 31) + Color.m13128v(this.unfocusedLabelColor)) * 31) + Color.m13128v(this.disabledLabelColor)) * 31) + Color.m13128v(this.errorLabelColor)) * 31) + Color.m13128v(this.placeholderColor)) * 31) + Color.m13128v(this.disabledPlaceholderColor);
    }

    @Override // androidx.compose.material.InterfaceC2817t3
    @NotNull
    /* renamed from: i */
    public InterfaceC53426d3<Color> mo11116i(boolean z14, boolean z15, @NotNull InterfaceC0014j interfaceC0014j, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1519634405);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1519634405, i14, -1, "androidx.compose.material.DefaultTextFieldColors.leadingIconColor (TextFieldDefaults.kt:822)");
        }
        InterfaceC53426d3<Color> interfaceC53426d3M167631r = C53493s2.m167631r(Color.m13116j(!z14 ? this.disabledLeadingIconColor : z15 ? this.errorLeadingIconColor : this.leadingIconColor), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M167631r;
    }

    @Override // androidx.compose.material.InterfaceC2817t3
    @NotNull
    /* renamed from: j */
    public InterfaceC53426d3<Color> mo11117j(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1446422485);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1446422485, i14, -1, "androidx.compose.material.DefaultTextFieldColors.cursorColor (TextFieldDefaults.kt:913)");
        }
        InterfaceC53426d3<Color> interfaceC53426d3M167631r = C53493s2.m167631r(Color.m13116j(z14 ? this.errorCursorColor : this.cursorColor), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M167631r;
    }

    public C2796q0(long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, long j27, long j28, long j29, long j34, long j35, long j36, long j37, long j38, long j39, long j44, long j45, long j46) {
        this.textColor = j14;
        this.disabledTextColor = j15;
        this.cursorColor = j16;
        this.errorCursorColor = j17;
        this.focusedIndicatorColor = j18;
        this.unfocusedIndicatorColor = j19;
        this.errorIndicatorColor = j24;
        this.disabledIndicatorColor = j25;
        this.leadingIconColor = j26;
        this.disabledLeadingIconColor = j27;
        this.errorLeadingIconColor = j28;
        this.trailingIconColor = j29;
        this.disabledTrailingIconColor = j34;
        this.errorTrailingIconColor = j35;
        this.backgroundColor = j36;
        this.focusedLabelColor = j37;
        this.unfocusedLabelColor = j38;
        this.disabledLabelColor = j39;
        this.errorLabelColor = j44;
        this.placeholderColor = j45;
        this.disabledPlaceholderColor = j46;
    }
}
