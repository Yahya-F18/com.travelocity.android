package androidx.compose.material;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: Slider.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0017\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0012\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b \u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u001a\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\"\u0010\u001fR\u001a\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u001a\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u001a\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b&\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006'"}, m122960d2 = {"Landroidx/compose/material/p0;", "Landroidx/compose/material/a3;", "Landroidx/compose/ui/graphics/Color;", "thumbColor", "disabledThumbColor", "activeTrackColor", "inactiveTrackColor", "disabledActiveTrackColor", "disabledInactiveTrackColor", "activeTickColor", "inactiveTickColor", "disabledActiveTickColor", "disabledInactiveTickColor", "<init>", "(JJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Ln0/d3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZLandroidx/compose/runtime/a;I)Ln0/d3;", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZLandroidx/compose/runtime/a;I)Ln0/d3;", "b", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.p0 */
/* loaded from: classes.dex */
public final class C2791p0 implements InterfaceC2710a3 {

    /* renamed from: a, reason: from kotlin metadata */
    public final long thumbColor;

    /* renamed from: b, reason: from kotlin metadata */
    public final long disabledThumbColor;

    /* renamed from: c, reason: from kotlin metadata */
    public final long activeTrackColor;

    /* renamed from: d, reason: from kotlin metadata */
    public final long inactiveTrackColor;

    /* renamed from: e, reason: from kotlin metadata */
    public final long disabledActiveTrackColor;

    /* renamed from: f, reason: from kotlin metadata */
    public final long disabledInactiveTrackColor;

    /* renamed from: g, reason: from kotlin metadata */
    public final long activeTickColor;

    /* renamed from: h, reason: from kotlin metadata */
    public final long inactiveTickColor;

    /* renamed from: i, reason: from kotlin metadata */
    public final long disabledActiveTickColor;

    /* renamed from: j, reason: from kotlin metadata */
    public final long disabledInactiveTickColor;

    public /* synthetic */ C2791p0(long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, long j27, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, j16, j17, j18, j19, j24, j25, j26, j27);
    }

    @Override // androidx.compose.material.InterfaceC2710a3
    @NotNull
    /* renamed from: a */
    public InterfaceC53426d3<Color> mo10599a(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1575395620);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1575395620, i14, -1, "androidx.compose.material.DefaultSliderColors.trackColor (Slider.kt:1100)");
        }
        InterfaceC53426d3<Color> interfaceC53426d3M167631r = C53493s2.m167631r(Color.m13116j(z14 ? z15 ? this.activeTrackColor : this.inactiveTrackColor : z15 ? this.disabledActiveTrackColor : this.disabledInactiveTrackColor), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M167631r;
    }

    @Override // androidx.compose.material.InterfaceC2710a3
    @NotNull
    /* renamed from: b */
    public InterfaceC53426d3<Color> mo10600b(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1491563694);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1491563694, i14, -1, "androidx.compose.material.DefaultSliderColors.tickColor (Slider.kt:1111)");
        }
        InterfaceC53426d3<Color> interfaceC53426d3M167631r = C53493s2.m167631r(Color.m13116j(z14 ? z15 ? this.activeTickColor : this.inactiveTickColor : z15 ? this.disabledActiveTickColor : this.disabledInactiveTickColor), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M167631r;
    }

    @Override // androidx.compose.material.InterfaceC2710a3
    @NotNull
    /* renamed from: c */
    public InterfaceC53426d3<Color> mo10601c(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1733795637);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1733795637, i14, -1, "androidx.compose.material.DefaultSliderColors.thumbColor (Slider.kt:1095)");
        }
        InterfaceC53426d3<Color> interfaceC53426d3M167631r = C53493s2.m167631r(Color.m13116j(z14 ? this.thumbColor : this.disabledThumbColor), interfaceC3048a, 0);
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
        if (other == null || C2791p0.class != other.getClass()) {
            return false;
        }
        C2791p0 c2791p0 = (C2791p0) other;
        return Color.m13122p(this.thumbColor, c2791p0.thumbColor) && Color.m13122p(this.disabledThumbColor, c2791p0.disabledThumbColor) && Color.m13122p(this.activeTrackColor, c2791p0.activeTrackColor) && Color.m13122p(this.inactiveTrackColor, c2791p0.inactiveTrackColor) && Color.m13122p(this.disabledActiveTrackColor, c2791p0.disabledActiveTrackColor) && Color.m13122p(this.disabledInactiveTrackColor, c2791p0.disabledInactiveTrackColor) && Color.m13122p(this.activeTickColor, c2791p0.activeTickColor) && Color.m13122p(this.inactiveTickColor, c2791p0.inactiveTickColor) && Color.m13122p(this.disabledActiveTickColor, c2791p0.disabledActiveTickColor) && Color.m13122p(this.disabledInactiveTickColor, c2791p0.disabledInactiveTickColor);
    }

    public int hashCode() {
        return (((((((((((((((((Color.m13128v(this.thumbColor) * 31) + Color.m13128v(this.disabledThumbColor)) * 31) + Color.m13128v(this.activeTrackColor)) * 31) + Color.m13128v(this.inactiveTrackColor)) * 31) + Color.m13128v(this.disabledActiveTrackColor)) * 31) + Color.m13128v(this.disabledInactiveTrackColor)) * 31) + Color.m13128v(this.activeTickColor)) * 31) + Color.m13128v(this.inactiveTickColor)) * 31) + Color.m13128v(this.disabledActiveTickColor)) * 31) + Color.m13128v(this.disabledInactiveTickColor);
    }

    public C2791p0(long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, long j27) {
        this.thumbColor = j14;
        this.disabledThumbColor = j15;
        this.activeTrackColor = j16;
        this.inactiveTrackColor = j17;
        this.disabledActiveTrackColor = j18;
        this.disabledInactiveTrackColor = j19;
        this.activeTickColor = j24;
        this.inactiveTickColor = j25;
        this.disabledActiveTickColor = j26;
        this.disabledInactiveTickColor = j27;
    }
}
