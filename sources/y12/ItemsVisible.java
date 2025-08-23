package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarouselConfig.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\r¨\u0006\u001b"}, m122960d2 = {"Ly12/f0;", "", "", "sm", "md", "lg", "xl", "<init>", "(IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getSm", "b", "getMd", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getLg", "d", "getXl", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.f0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ItemsVisible {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int sm;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int md;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int lg;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int xl;

    public ItemsVisible() {
        this(0, 0, 0, 0, 15, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemsVisible)) {
            return false;
        }
        ItemsVisible itemsVisible = (ItemsVisible) other;
        return this.sm == itemsVisible.sm && this.md == itemsVisible.md && this.lg == itemsVisible.lg && this.xl == itemsVisible.xl;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.sm) * 31) + Integer.hashCode(this.md)) * 31) + Integer.hashCode(this.lg)) * 31) + Integer.hashCode(this.xl);
    }

    @NotNull
    public String toString() {
        return "ItemsVisible(sm=" + this.sm + ", md=" + this.md + ", lg=" + this.lg + ", xl=" + this.xl + ")";
    }

    public ItemsVisible(int i14, int i15, int i16, int i17) {
        this.sm = i14;
        this.md = i15;
        this.lg = i16;
        this.xl = i17;
    }

    public /* synthetic */ ItemsVisible(int i14, int i15, int i16, int i17, int i18, DefaultConstructorMarker defaultConstructorMarker) {
        this((i18 & 1) != 0 ? 0 : i14, (i18 & 2) != 0 ? 0 : i15, (i18 & 4) != 0 ? 0 : i16, (i18 & 8) != 0 ? 0 : i17);
    }
}
