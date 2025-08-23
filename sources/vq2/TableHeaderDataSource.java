package vq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsIconRating;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.CompareTextItemsFragment;

/* compiled from: TableHeaderDataSource.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lvq2/k;", "", "Lre/ej;", "title", "Lge/i4;", "rating", "<init>", "(Lre/ej;Lge/i4;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lre/ej;", "b", "()Lre/ej;", "Lge/i4;", "()Lge/i4;", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vq2.k, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TableHeaderDataSource {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final CompareTextItemsFragment title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsIconRating rating;

    public TableHeaderDataSource(@NotNull CompareTextItemsFragment title, @NotNull EgdsIconRating rating) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(rating, "rating");
        this.title = title;
        this.rating = rating;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EgdsIconRating getRating() {
        return this.rating;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CompareTextItemsFragment getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TableHeaderDataSource)) {
            return false;
        }
        TableHeaderDataSource tableHeaderDataSource = (TableHeaderDataSource) other;
        return Intrinsics.m123810e(this.title, tableHeaderDataSource.title) && Intrinsics.m123810e(this.rating, tableHeaderDataSource.rating);
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.rating.hashCode();
    }

    @NotNull
    public String toString() {
        return "TableHeaderDataSource(title=" + this.title + ", rating=" + this.rating + ")";
    }
}
