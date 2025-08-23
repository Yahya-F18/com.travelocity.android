package im1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import im1.AbstractC34926b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingTile.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0012B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001d"}, m122960d2 = {"Lim1/k;", "", "Lim1/b;", "columnStyle", "", "imagePlaceholderRes", "imageFallbackRes", "<init>", "(Lim1/b;Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lim1/b;", "getColumnStyle$incentives_productionRelease", "()Lim1/b;", "b", "Ljava/lang/Integer;", "getImagePlaceholderRes$incentives_productionRelease", "()Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getImageFallbackRes$incentives_productionRelease", "d", "incentives_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: im1.k, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class MerchandisingTilesStyle {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC34926b columnStyle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer imagePlaceholderRes;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Integer imageFallbackRes;

    /* compiled from: MerchandisingTile.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lim1/k$a;", "", "<init>", "()V", "Lim1/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lim1/k;", "incentives_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: im1.k$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MerchandisingTilesStyle m104455a() {
            return new MerchandisingTilesStyle(AbstractC34926b.a.f133118a, null, null);
        }

        public Companion() {
        }
    }

    public MerchandisingTilesStyle(@NotNull AbstractC34926b columnStyle, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(columnStyle, "columnStyle");
        this.columnStyle = columnStyle;
        this.imagePlaceholderRes = num;
        this.imageFallbackRes = num2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchandisingTilesStyle)) {
            return false;
        }
        MerchandisingTilesStyle merchandisingTilesStyle = (MerchandisingTilesStyle) other;
        return Intrinsics.m123810e(this.columnStyle, merchandisingTilesStyle.columnStyle) && Intrinsics.m123810e(this.imagePlaceholderRes, merchandisingTilesStyle.imagePlaceholderRes) && Intrinsics.m123810e(this.imageFallbackRes, merchandisingTilesStyle.imageFallbackRes);
    }

    public int hashCode() {
        int iHashCode = this.columnStyle.hashCode() * 31;
        Integer num = this.imagePlaceholderRes;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.imageFallbackRes;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MerchandisingTilesStyle(columnStyle=" + this.columnStyle + ", imagePlaceholderRes=" + this.imagePlaceholderRes + ", imageFallbackRes=" + this.imageFallbackRes + ")";
    }
}
