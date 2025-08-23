package jl2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightItem.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u0013\u0010\r¨\u0006\u001c"}, m122960d2 = {"Ljl2/p;", "Ljava/io/Serializable;", "", "id", "description", "", "size", "theme", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jl2.p, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PriceInsightIcon implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int size;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int theme;

    public PriceInsightIcon(@NotNull String id4, @NotNull String description, int i14, int i15) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(description, "description");
        this.id = id4;
        this.description = description;
        this.size = i14;
        this.theme = i15;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: c, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    /* renamed from: d, reason: from getter */
    public final int getTheme() {
        return this.theme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceInsightIcon)) {
            return false;
        }
        PriceInsightIcon priceInsightIcon = (PriceInsightIcon) other;
        return Intrinsics.m123810e(this.id, priceInsightIcon.id) && Intrinsics.m123810e(this.description, priceInsightIcon.description) && this.size == priceInsightIcon.size && this.theme == priceInsightIcon.theme;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.size)) * 31) + Integer.hashCode(this.theme);
    }

    @NotNull
    public String toString() {
        return "PriceInsightIcon(id=" + this.id + ", description=" + this.description + ", size=" + this.size + ", theme=" + this.theme + ")";
    }
}
