package z22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatMapData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R'\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0015\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lz22/r0;", "", "", "totalCanvasWidth", "totalCanvasHeight", "Ljava/util/ArrayList;", "Lz22/s0;", "Lkotlin/collections/ArrayList;", "points", "<init>", "(FFLjava/util/ArrayList;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "b", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z22.r0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SeatMapOutlineData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float totalCanvasWidth;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float totalCanvasHeight;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ArrayList<SeatMapPoints> points;

    public SeatMapOutlineData(float f14, float f15, @NotNull ArrayList<SeatMapPoints> points) {
        Intrinsics.checkNotNullParameter(points, "points");
        this.totalCanvasWidth = f14;
        this.totalCanvasHeight = f15;
        this.points = points;
    }

    @NotNull
    /* renamed from: a */
    public final ArrayList<SeatMapPoints> m272143a() {
        return this.points;
    }

    /* renamed from: b, reason: from getter */
    public final float getTotalCanvasHeight() {
        return this.totalCanvasHeight;
    }

    /* renamed from: c, reason: from getter */
    public final float getTotalCanvasWidth() {
        return this.totalCanvasWidth;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeatMapOutlineData)) {
            return false;
        }
        SeatMapOutlineData seatMapOutlineData = (SeatMapOutlineData) other;
        return Float.compare(this.totalCanvasWidth, seatMapOutlineData.totalCanvasWidth) == 0 && Float.compare(this.totalCanvasHeight, seatMapOutlineData.totalCanvasHeight) == 0 && Intrinsics.m123810e(this.points, seatMapOutlineData.points);
    }

    public int hashCode() {
        return (((Float.hashCode(this.totalCanvasWidth) * 31) + Float.hashCode(this.totalCanvasHeight)) * 31) + this.points.hashCode();
    }

    @NotNull
    public String toString() {
        return "SeatMapOutlineData(totalCanvasWidth=" + this.totalCanvasWidth + ", totalCanvasHeight=" + this.totalCanvasHeight + ", points=" + this.points + ")";
    }
}
