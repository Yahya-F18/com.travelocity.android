package p02;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoveryHeroCarouselProperties.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lp02/b;", "", "", "scrimColor", "", "scrimAlpha", "<init>", "([FF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[F", "b", "()[F", "F", "()F", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p02.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DiscoveryHeroCarouselProperties {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final float[] scrimColor;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float scrimAlpha;

    /* JADX WARN: Multi-variable type inference failed */
    public DiscoveryHeroCarouselProperties() {
        this(null, 0.0f, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final float getScrimAlpha() {
        return this.scrimAlpha;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final float[] getScrimColor() {
        return this.scrimColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryHeroCarouselProperties)) {
            return false;
        }
        DiscoveryHeroCarouselProperties discoveryHeroCarouselProperties = (DiscoveryHeroCarouselProperties) other;
        return Intrinsics.m123810e(this.scrimColor, discoveryHeroCarouselProperties.scrimColor) && Float.compare(this.scrimAlpha, discoveryHeroCarouselProperties.scrimAlpha) == 0;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.scrimColor) * 31) + Float.hashCode(this.scrimAlpha);
    }

    @NotNull
    public String toString() {
        return "DiscoveryHeroCarouselProperties(scrimColor=" + Arrays.toString(this.scrimColor) + ", scrimAlpha=" + this.scrimAlpha + ")";
    }

    public DiscoveryHeroCarouselProperties(@NotNull float[] scrimColor, float f14) {
        Intrinsics.checkNotNullParameter(scrimColor, "scrimColor");
        this.scrimColor = scrimColor;
        this.scrimAlpha = f14;
    }

    public /* synthetic */ DiscoveryHeroCarouselProperties(float[] fArr, float f14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new float[]{212.0f, 0.37f, 0.14f} : fArr, (i14 & 2) != 0 ? 0.8f : f14);
    }
}
