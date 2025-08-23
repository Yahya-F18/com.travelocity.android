package rf3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RangeIndicatorData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lrf3/m;", "", "Lrf3/l;", "rangeIndicatorTheme", "", "emphasis", "", "Lrf3/j;", "pins", "<init>", "(Lrf3/l;ZLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrf3/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrf3/l;", "b", "Z", "()Z", "Ljava/util/List;", "()Ljava/util/List;", "lodging_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rf3.m, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class Segment {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC65393l rangeIndicatorTheme;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean emphasis;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Pin> pins;

    public Segment(@NotNull EnumC65393l rangeIndicatorTheme, boolean z14, @NotNull List<Pin> pins) {
        Intrinsics.checkNotNullParameter(rangeIndicatorTheme, "rangeIndicatorTheme");
        Intrinsics.checkNotNullParameter(pins, "pins");
        this.rangeIndicatorTheme = rangeIndicatorTheme;
        this.emphasis = z14;
        this.pins = pins;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getEmphasis() {
        return this.emphasis;
    }

    @NotNull
    /* renamed from: b */
    public final List<Pin> m204593b() {
        return this.pins;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC65393l getRangeIndicatorTheme() {
        return this.rangeIndicatorTheme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Segment)) {
            return false;
        }
        Segment segment = (Segment) other;
        return this.rangeIndicatorTheme == segment.rangeIndicatorTheme && this.emphasis == segment.emphasis && Intrinsics.m123810e(this.pins, segment.pins);
    }

    public int hashCode() {
        return (((this.rangeIndicatorTheme.hashCode() * 31) + Boolean.hashCode(this.emphasis)) * 31) + this.pins.hashCode();
    }

    @NotNull
    public String toString() {
        return "Segment(rangeIndicatorTheme=" + this.rangeIndicatorTheme + ", emphasis=" + this.emphasis + ", pins=" + this.pins + ")";
    }
}
