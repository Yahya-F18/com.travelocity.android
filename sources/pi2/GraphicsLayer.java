package pi2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: GraphicsLayer.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, m122960d2 = {"Lpi2/a;", "", "", "scaleX", "scaleY", "translationX", "translationY", "<init>", "(FFFF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "()F", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "multi-item_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class GraphicsLayer {

    /* renamed from: e */
    public static final int f239572e = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float scaleX;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float scaleY;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float translationX;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float translationY;

    public GraphicsLayer() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final float getScaleX() {
        return this.scaleX;
    }

    /* renamed from: b, reason: from getter */
    public final float getScaleY() {
        return this.scaleY;
    }

    /* renamed from: c, reason: from getter */
    public final float getTranslationX() {
        return this.translationX;
    }

    /* renamed from: d, reason: from getter */
    public final float getTranslationY() {
        return this.translationY;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphicsLayer)) {
            return false;
        }
        GraphicsLayer graphicsLayer = (GraphicsLayer) other;
        return Float.compare(this.scaleX, graphicsLayer.scaleX) == 0 && Float.compare(this.scaleY, graphicsLayer.scaleY) == 0 && Float.compare(this.translationX, graphicsLayer.translationX) == 0 && Float.compare(this.translationY, graphicsLayer.translationY) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.scaleX) * 31) + Float.hashCode(this.scaleY)) * 31) + Float.hashCode(this.translationX)) * 31) + Float.hashCode(this.translationY);
    }

    @NotNull
    public String toString() {
        return "GraphicsLayer(scaleX=" + this.scaleX + ", scaleY=" + this.scaleY + ", translationX=" + this.translationX + ", translationY=" + this.translationY + ")";
    }

    public GraphicsLayer(float f14, float f15, float f16, float f17) {
        this.scaleX = f14;
        this.scaleY = f15;
        this.translationX = f16;
        this.translationY = f17;
    }

    public /* synthetic */ GraphicsLayer(float f14, float f15, float f16, float f17, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 1.0f : f14, (i14 & 2) != 0 ? 1.0f : f15, (i14 & 4) != 0 ? 0.0f : f16, (i14 & 8) != 0 ? 0.0f : f17);
    }
}
