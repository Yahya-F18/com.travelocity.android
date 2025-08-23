package kotlin;

import androidx.compose.p019ui.graphics.Color;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: EGDSShadows.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B2\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R \u0010\u0005\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R \u0010\u0007\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0019\u0010\u001dR \u0010\b\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, m122960d2 = {"Ltf3/g;", "", "Ll2/h;", "elevation", "x", "y", "Landroidx/compose/ui/graphics/Color;", "color", "blur", "<init>", "(FFFJFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "b", "d", "e", "J", "()J", "egds-tokens-android-travelocity_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: tf3.g, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class EGDSShadow {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float elevation;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float x;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float y;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final long color;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float blur;

    public /* synthetic */ EGDSShadow(float f14, float f15, float f16, long j14, float f17, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15, f16, j14, f17);
    }

    /* renamed from: a, reason: from getter */
    public final float getBlur() {
        return this.blur;
    }

    /* renamed from: b, reason: from getter */
    public final long getColor() {
        return this.color;
    }

    /* renamed from: c, reason: from getter */
    public final float getElevation() {
        return this.elevation;
    }

    /* renamed from: d, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* renamed from: e, reason: from getter */
    public final float getY() {
        return this.y;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSShadow)) {
            return false;
        }
        EGDSShadow eGDSShadow = (EGDSShadow) other;
        return C42759h.m134764r(this.elevation, eGDSShadow.elevation) && C42759h.m134764r(this.x, eGDSShadow.x) && C42759h.m134764r(this.y, eGDSShadow.y) && Color.m13122p(this.color, eGDSShadow.color) && C42759h.m134764r(this.blur, eGDSShadow.blur);
    }

    public int hashCode() {
        return (((((((C42759h.m134765t(this.elevation) * 31) + C42759h.m134765t(this.x)) * 31) + C42759h.m134765t(this.y)) * 31) + Color.m13128v(this.color)) * 31) + C42759h.m134765t(this.blur);
    }

    @NotNull
    public String toString() {
        return "EGDSShadow(elevation=" + ((Object) C42759h.m134766u(this.elevation)) + ", x=" + ((Object) C42759h.m134766u(this.x)) + ", y=" + ((Object) C42759h.m134766u(this.y)) + ", color=" + ((Object) Color.m13129w(this.color)) + ", blur=" + ((Object) C42759h.m134766u(this.blur)) + ')';
    }

    public EGDSShadow(float f14, float f15, float f16, long j14, float f17) {
        this.elevation = f14;
        this.x = f15;
        this.y = f16;
        this.color = j14;
        this.blur = f17;
    }
}
