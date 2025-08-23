package iu2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t50.TripsUISheetToolbar;

/* compiled from: ImageGalleryViewModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Liu2/i;", "", "", "Liu2/c;", "items", "Lt50/g4;", "toolbar", "Lke/l;", "pageAnalytics", "<init>", "(Ljava/util/List;Lt50/g4;Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lt50/g4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lt50/g4;", "Lke/l;", "()Lke/l;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iu2.i, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ImageCarouselSheet {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<GalleryMedia> items;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsUISheetToolbar toolbar;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics pageAnalytics;

    public ImageCarouselSheet(@NotNull List<GalleryMedia> items, @NotNull TripsUISheetToolbar toolbar, @NotNull ClientSideAnalytics pageAnalytics) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(pageAnalytics, "pageAnalytics");
        this.items = items;
        this.toolbar = toolbar;
        this.pageAnalytics = pageAnalytics;
    }

    @NotNull
    /* renamed from: a */
    public final List<GalleryMedia> m106325a() {
        return this.items;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getPageAnalytics() {
        return this.pageAnalytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TripsUISheetToolbar getToolbar() {
        return this.toolbar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageCarouselSheet)) {
            return false;
        }
        ImageCarouselSheet imageCarouselSheet = (ImageCarouselSheet) other;
        return Intrinsics.m123810e(this.items, imageCarouselSheet.items) && Intrinsics.m123810e(this.toolbar, imageCarouselSheet.toolbar) && Intrinsics.m123810e(this.pageAnalytics, imageCarouselSheet.pageAnalytics);
    }

    public int hashCode() {
        return (((this.items.hashCode() * 31) + this.toolbar.hashCode()) * 31) + this.pageAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImageCarouselSheet(items=" + this.items + ", toolbar=" + this.toolbar + ", pageAnalytics=" + this.pageAnalytics + ")";
    }
}
