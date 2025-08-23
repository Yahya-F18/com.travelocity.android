package androidx.compose.material3;

import androidx.compose.p019ui.graphics.Color;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Slider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJt\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u001d\u0010\u0005\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u001f\u001a\u0004\b\"\u0010!R\u001d\u0010\u0006\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b$\u0010!R\u001d\u0010\u0007\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0016\u0010\u001f\u001a\u0004\b%\u0010!R\u001d\u0010\b\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!R\u001d\u0010\t\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b)\u0010!R\u001d\u0010\n\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!R\u001d\u0010\u000b\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b,\u0010\u001f\u001a\u0004\b-\u0010!R\u001d\u0010\f\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b.\u0010\u001f\u001a\u0004\b/\u0010!\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00060"}, m122960d2 = {"Landroidx/compose/material3/b1;", "", "Landroidx/compose/ui/graphics/Color;", "thumbColor", "activeTrackColor", "activeTickColor", "inactiveTrackColor", "inactiveTickColor", "disabledThumbColor", "disabledActiveTrackColor", "disabledActiveTickColor", "disabledInactiveTrackColor", "disabledInactiveTickColor", "<init>", "(JJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJJJJJJJJJ)Landroidx/compose/material3/b1;", "", "enabled", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)J", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "e", "(ZZ)J", "d", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "getThumbColor-0d7_KjU", "()J", "b", "getActiveTrackColor-0d7_KjU", "getInactiveTrackColor-0d7_KjU", "getInactiveTickColor-0d7_KjU", PhoneLaunchActivity.TAG, "getDisabledThumbColor-0d7_KjU", "g", "getDisabledActiveTrackColor-0d7_KjU", "h", "getDisabledActiveTickColor-0d7_KjU", "i", "getDisabledInactiveTrackColor-0d7_KjU", "j", "getDisabledInactiveTickColor-0d7_KjU", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.b1 */
/* loaded from: classes.dex */
public final class C2927b1 {

    /* renamed from: a, reason: from kotlin metadata */
    public final long thumbColor;

    /* renamed from: b, reason: from kotlin metadata */
    public final long activeTrackColor;

    /* renamed from: c, reason: from kotlin metadata */
    public final long activeTickColor;

    /* renamed from: d, reason: from kotlin metadata */
    public final long inactiveTrackColor;

    /* renamed from: e, reason: from kotlin metadata */
    public final long inactiveTickColor;

    /* renamed from: f, reason: from kotlin metadata */
    public final long disabledThumbColor;

    /* renamed from: g, reason: from kotlin metadata */
    public final long disabledActiveTrackColor;

    /* renamed from: h, reason: from kotlin metadata */
    public final long disabledActiveTickColor;

    /* renamed from: i, reason: from kotlin metadata */
    public final long disabledInactiveTrackColor;

    /* renamed from: j, reason: from kotlin metadata */
    public final long disabledInactiveTickColor;

    public /* synthetic */ C2927b1(long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, long j27, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, j16, j17, j18, j19, j24, j25, j26, j27);
    }

    @NotNull
    /* renamed from: a */
    public final C2927b1 m11585a(long thumbColor, long activeTrackColor, long activeTickColor, long inactiveTrackColor, long inactiveTickColor, long disabledThumbColor, long disabledActiveTrackColor, long disabledActiveTickColor, long disabledInactiveTrackColor, long disabledInactiveTickColor) {
        return new C2927b1(thumbColor != 16 ? thumbColor : this.thumbColor, activeTrackColor != 16 ? activeTrackColor : this.activeTrackColor, activeTickColor != 16 ? activeTickColor : this.activeTickColor, inactiveTrackColor != 16 ? inactiveTrackColor : this.inactiveTrackColor, inactiveTickColor != 16 ? inactiveTickColor : this.inactiveTickColor, disabledThumbColor != 16 ? disabledThumbColor : this.disabledThumbColor, disabledActiveTrackColor != 16 ? disabledActiveTrackColor : this.disabledActiveTrackColor, disabledActiveTickColor != 16 ? disabledActiveTickColor : this.disabledActiveTickColor, disabledInactiveTrackColor != 16 ? disabledInactiveTrackColor : this.disabledInactiveTrackColor, disabledInactiveTickColor != 16 ? disabledInactiveTickColor : this.disabledInactiveTickColor, null);
    }

    /* renamed from: b, reason: from getter */
    public final long getActiveTickColor() {
        return this.activeTickColor;
    }

    /* renamed from: c */
    public final long m11587c(boolean enabled) {
        return enabled ? this.thumbColor : this.disabledThumbColor;
    }

    /* renamed from: d */
    public final long m11588d(boolean enabled, boolean active) {
        return enabled ? active ? this.activeTickColor : this.inactiveTickColor : active ? this.disabledActiveTickColor : this.disabledInactiveTickColor;
    }

    /* renamed from: e */
    public final long m11589e(boolean enabled, boolean active) {
        return enabled ? active ? this.activeTrackColor : this.inactiveTrackColor : active ? this.disabledActiveTrackColor : this.disabledInactiveTrackColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof C2927b1)) {
            return false;
        }
        C2927b1 c2927b1 = (C2927b1) other;
        return Color.m13122p(this.thumbColor, c2927b1.thumbColor) && Color.m13122p(this.activeTrackColor, c2927b1.activeTrackColor) && Color.m13122p(this.activeTickColor, c2927b1.activeTickColor) && Color.m13122p(this.inactiveTrackColor, c2927b1.inactiveTrackColor) && Color.m13122p(this.inactiveTickColor, c2927b1.inactiveTickColor) && Color.m13122p(this.disabledThumbColor, c2927b1.disabledThumbColor) && Color.m13122p(this.disabledActiveTrackColor, c2927b1.disabledActiveTrackColor) && Color.m13122p(this.disabledActiveTickColor, c2927b1.disabledActiveTickColor) && Color.m13122p(this.disabledInactiveTrackColor, c2927b1.disabledInactiveTrackColor) && Color.m13122p(this.disabledInactiveTickColor, c2927b1.disabledInactiveTickColor);
    }

    public int hashCode() {
        return (((((((((((((((((Color.m13128v(this.thumbColor) * 31) + Color.m13128v(this.activeTrackColor)) * 31) + Color.m13128v(this.activeTickColor)) * 31) + Color.m13128v(this.inactiveTrackColor)) * 31) + Color.m13128v(this.inactiveTickColor)) * 31) + Color.m13128v(this.disabledThumbColor)) * 31) + Color.m13128v(this.disabledActiveTrackColor)) * 31) + Color.m13128v(this.disabledActiveTickColor)) * 31) + Color.m13128v(this.disabledInactiveTrackColor)) * 31) + Color.m13128v(this.disabledInactiveTickColor);
    }

    public C2927b1(long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, long j27) {
        this.thumbColor = j14;
        this.activeTrackColor = j15;
        this.activeTickColor = j16;
        this.inactiveTrackColor = j17;
        this.inactiveTickColor = j18;
        this.disabledThumbColor = j19;
        this.disabledActiveTrackColor = j24;
        this.disabledActiveTickColor = j25;
        this.disabledInactiveTrackColor = j26;
        this.disabledInactiveTickColor = j27;
    }
}
