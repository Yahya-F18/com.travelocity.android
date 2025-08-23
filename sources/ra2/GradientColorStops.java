package ra2;

import androidx.compose.p019ui.graphics.Color;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GradientColorStops.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lra2/a;", "", "", "", "stops", "Landroidx/compose/ui/graphics/Color;", "colors", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ra2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class GradientColorStops {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Float> stops;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Color> colors;

    public GradientColorStops(@NotNull List<Float> stops, @NotNull List<Color> colors) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.stops = stops;
        this.colors = colors;
    }

    @NotNull
    /* renamed from: a */
    public final List<Color> m198788a() {
        return this.colors;
    }

    @NotNull
    /* renamed from: b */
    public final List<Float> m198789b() {
        return this.stops;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GradientColorStops)) {
            return false;
        }
        GradientColorStops gradientColorStops = (GradientColorStops) other;
        return Intrinsics.m123810e(this.stops, gradientColorStops.stops) && Intrinsics.m123810e(this.colors, gradientColorStops.colors);
    }

    public int hashCode() {
        return (this.stops.hashCode() * 31) + this.colors.hashCode();
    }

    @NotNull
    public String toString() {
        return "GradientColorStops(stops=" + this.stops + ", colors=" + this.colors + ")";
    }
}
