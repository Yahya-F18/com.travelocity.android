package iu2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import x60.ImageGalleryErrorResponse;

/* compiled from: ImageGalleryViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m122960d2 = {"Liu2/m;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "b", "Liu2/m$a;", "Liu2/m$b;", "Liu2/m$c;", "Liu2/m$d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iu2.m */
/* loaded from: classes2.dex */
public interface InterfaceC35613m {

    /* compiled from: ImageGalleryViewModel.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Liu2/m$a;", "Liu2/m;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iu2.m$a */
    public static final /* data */ class a implements InterfaceC35613m {

        /* renamed from: a */
        @NotNull
        public static final a f136153a = new a();

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return 738540873;
        }

        @NotNull
        public String toString() {
            return "Empty";
        }
    }

    /* compiled from: ImageGalleryViewModel.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b\u0019\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010%\u001a\u0004\b\u001f\u0010&¨\u0006'"}, m122960d2 = {"Liu2/m$b;", "Liu2/m;", "", "title", "", "Liu2/c;", "data", "Lk50/c;", "impressionAnalytics", "Liu2/i;", "carouselSheet", "Liu2/l;", "floatingButton", "<init>", "(Ljava/lang/String;Ljava/util/List;Lk50/c;Liu2/i;Liu2/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lk50/c;", "d", "()Lk50/c;", "Liu2/i;", "()Liu2/i;", "Liu2/l;", "()Liu2/l;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iu2.m$b, reason: from toString */
    public static final /* data */ class Gallery implements InterfaceC35613m {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<GalleryMedia> data;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIClickstreamAnalytics impressionAnalytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ImageCarouselSheet carouselSheet;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final ImageGalleryFloatingButton floatingButton;

        public Gallery(@NotNull String title, @NotNull List<GalleryMedia> data, @NotNull TripsUIClickstreamAnalytics impressionAnalytics, @NotNull ImageCarouselSheet carouselSheet, ImageGalleryFloatingButton imageGalleryFloatingButton) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
            Intrinsics.checkNotNullParameter(carouselSheet, "carouselSheet");
            this.title = title;
            this.data = data;
            this.impressionAnalytics = impressionAnalytics;
            this.carouselSheet = carouselSheet;
            this.floatingButton = imageGalleryFloatingButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ImageCarouselSheet getCarouselSheet() {
            return this.carouselSheet;
        }

        @NotNull
        /* renamed from: b */
        public final List<GalleryMedia> m106337b() {
            return this.data;
        }

        /* renamed from: c, reason: from getter */
        public final ImageGalleryFloatingButton getFloatingButton() {
            return this.floatingButton;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final TripsUIClickstreamAnalytics getImpressionAnalytics() {
            return this.impressionAnalytics;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Gallery)) {
                return false;
            }
            Gallery gallery = (Gallery) other;
            return Intrinsics.m123810e(this.title, gallery.title) && Intrinsics.m123810e(this.data, gallery.data) && Intrinsics.m123810e(this.impressionAnalytics, gallery.impressionAnalytics) && Intrinsics.m123810e(this.carouselSheet, gallery.carouselSheet) && Intrinsics.m123810e(this.floatingButton, gallery.floatingButton);
        }

        public int hashCode() {
            int iHashCode = ((((((this.title.hashCode() * 31) + this.data.hashCode()) * 31) + this.impressionAnalytics.hashCode()) * 31) + this.carouselSheet.hashCode()) * 31;
            ImageGalleryFloatingButton imageGalleryFloatingButton = this.floatingButton;
            return iHashCode + (imageGalleryFloatingButton == null ? 0 : imageGalleryFloatingButton.hashCode());
        }

        @NotNull
        public String toString() {
            return "Gallery(title=" + this.title + ", data=" + this.data + ", impressionAnalytics=" + this.impressionAnalytics + ", carouselSheet=" + this.carouselSheet + ", floatingButton=" + this.floatingButton + ")";
        }
    }

    /* compiled from: ImageGalleryViewModel.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Liu2/m$c;", "Liu2/m;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iu2.m$c */
    public static final /* data */ class c implements InterfaceC35613m {

        /* renamed from: a */
        @NotNull
        public static final c f136159a = new c();

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return -1266316744;
        }

        @NotNull
        public String toString() {
            return "Loading";
        }
    }

    /* compiled from: ImageGalleryViewModel.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Liu2/m$d;", "Liu2/m;", "Lx60/g;", "data", "<init>", "(Lx60/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx60/g;", "()Lx60/g;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iu2.m$d, reason: from toString */
    public static final /* data */ class Retry implements InterfaceC35613m {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ImageGalleryErrorResponse data;

        public Retry(@NotNull ImageGalleryErrorResponse data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ImageGalleryErrorResponse getData() {
            return this.data;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Retry) && Intrinsics.m123810e(this.data, ((Retry) other).data);
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "Retry(data=" + this.data + ")";
        }
    }
}
