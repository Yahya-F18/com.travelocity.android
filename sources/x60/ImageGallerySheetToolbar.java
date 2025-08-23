package x60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import k50.TripsUIClickstreamAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUITertiaryButton;

/* compiled from: ImageGallerySheetToolbar.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001d \u001cB=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001d\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0018\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001b\u0010'¨\u0006("}, m122960d2 = {"Lx60/y;", "Lma/m0;", "", "title", "closeText", "closeAccessibility", "Lx60/y$a;", "closeClickstreamAnalytics", "Lx60/y$b;", "gridViewButton", "Lx60/y$c;", "listViewButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lx60/y$a;Lx60/y$b;Lx60/y$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "Lx60/y$a;", "b", "()Lx60/y$a;", "h", "Lx60/y$b;", "()Lx60/y$b;", "i", "Lx60/y$c;", "()Lx60/y$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x60.y, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ImageGallerySheetToolbar implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String closeText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String closeAccessibility;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final CloseClickstreamAnalytics closeClickstreamAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final GridViewButton gridViewButton;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final ListViewButton listViewButton;

    /* compiled from: ImageGallerySheetToolbar.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx60/y$a;", "", "", "__typename", "Lk50/c;", "tripsUIClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lk50/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk50/c;", "()Lk50/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x60.y$a, reason: from toString */
    public static final /* data */ class CloseClickstreamAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;

        public CloseClickstreamAnalytics(@NotNull String __typename, @NotNull TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIClickstreamAnalytics, "tripsUIClickstreamAnalytics");
            this.__typename = __typename;
            this.tripsUIClickstreamAnalytics = tripsUIClickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIClickstreamAnalytics getTripsUIClickstreamAnalytics() {
            return this.tripsUIClickstreamAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CloseClickstreamAnalytics)) {
                return false;
            }
            CloseClickstreamAnalytics closeClickstreamAnalytics = (CloseClickstreamAnalytics) other;
            return Intrinsics.m123810e(this.__typename, closeClickstreamAnalytics.__typename) && Intrinsics.m123810e(this.tripsUIClickstreamAnalytics, closeClickstreamAnalytics.tripsUIClickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIClickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseClickstreamAnalytics(__typename=" + this.__typename + ", tripsUIClickstreamAnalytics=" + this.tripsUIClickstreamAnalytics + ")";
        }
    }

    /* compiled from: ImageGallerySheetToolbar.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx60/y$b;", "", "", "__typename", "Lt50/p4;", "tripsUITertiaryButton", "<init>", "(Ljava/lang/String;Lt50/p4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/p4;", "()Lt50/p4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x60.y$b, reason: from toString */
    public static final /* data */ class GridViewButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUITertiaryButton tripsUITertiaryButton;

        public GridViewButton(@NotNull String __typename, @NotNull TripsUITertiaryButton tripsUITertiaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUITertiaryButton, "tripsUITertiaryButton");
            this.__typename = __typename;
            this.tripsUITertiaryButton = tripsUITertiaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUITertiaryButton getTripsUITertiaryButton() {
            return this.tripsUITertiaryButton;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GridViewButton)) {
                return false;
            }
            GridViewButton gridViewButton = (GridViewButton) other;
            return Intrinsics.m123810e(this.__typename, gridViewButton.__typename) && Intrinsics.m123810e(this.tripsUITertiaryButton, gridViewButton.tripsUITertiaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUITertiaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "GridViewButton(__typename=" + this.__typename + ", tripsUITertiaryButton=" + this.tripsUITertiaryButton + ")";
        }
    }

    /* compiled from: ImageGallerySheetToolbar.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx60/y$c;", "", "", "__typename", "Lt50/p4;", "tripsUITertiaryButton", "<init>", "(Ljava/lang/String;Lt50/p4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/p4;", "()Lt50/p4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x60.y$c, reason: from toString */
    public static final /* data */ class ListViewButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUITertiaryButton tripsUITertiaryButton;

        public ListViewButton(@NotNull String __typename, @NotNull TripsUITertiaryButton tripsUITertiaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUITertiaryButton, "tripsUITertiaryButton");
            this.__typename = __typename;
            this.tripsUITertiaryButton = tripsUITertiaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUITertiaryButton getTripsUITertiaryButton() {
            return this.tripsUITertiaryButton;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListViewButton)) {
                return false;
            }
            ListViewButton listViewButton = (ListViewButton) other;
            return Intrinsics.m123810e(this.__typename, listViewButton.__typename) && Intrinsics.m123810e(this.tripsUITertiaryButton, listViewButton.tripsUITertiaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUITertiaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ListViewButton(__typename=" + this.__typename + ", tripsUITertiaryButton=" + this.tripsUITertiaryButton + ")";
        }
    }

    public ImageGallerySheetToolbar(String str, String str2, @NotNull String closeAccessibility, CloseClickstreamAnalytics closeClickstreamAnalytics, @NotNull GridViewButton gridViewButton, @NotNull ListViewButton listViewButton) {
        Intrinsics.checkNotNullParameter(closeAccessibility, "closeAccessibility");
        Intrinsics.checkNotNullParameter(gridViewButton, "gridViewButton");
        Intrinsics.checkNotNullParameter(listViewButton, "listViewButton");
        this.title = str;
        this.closeText = str2;
        this.closeAccessibility = closeAccessibility;
        this.closeClickstreamAnalytics = closeClickstreamAnalytics;
        this.gridViewButton = gridViewButton;
        this.listViewButton = listViewButton;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCloseAccessibility() {
        return this.closeAccessibility;
    }

    /* renamed from: b, reason: from getter */
    public final CloseClickstreamAnalytics getCloseClickstreamAnalytics() {
        return this.closeClickstreamAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final String getCloseText() {
        return this.closeText;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final GridViewButton getGridViewButton() {
        return this.gridViewButton;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final ListViewButton getListViewButton() {
        return this.listViewButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageGallerySheetToolbar)) {
            return false;
        }
        ImageGallerySheetToolbar imageGallerySheetToolbar = (ImageGallerySheetToolbar) other;
        return Intrinsics.m123810e(this.title, imageGallerySheetToolbar.title) && Intrinsics.m123810e(this.closeText, imageGallerySheetToolbar.closeText) && Intrinsics.m123810e(this.closeAccessibility, imageGallerySheetToolbar.closeAccessibility) && Intrinsics.m123810e(this.closeClickstreamAnalytics, imageGallerySheetToolbar.closeClickstreamAnalytics) && Intrinsics.m123810e(this.gridViewButton, imageGallerySheetToolbar.gridViewButton) && Intrinsics.m123810e(this.listViewButton, imageGallerySheetToolbar.listViewButton);
    }

    /* renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.closeText;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.closeAccessibility.hashCode()) * 31;
        CloseClickstreamAnalytics closeClickstreamAnalytics = this.closeClickstreamAnalytics;
        return ((((iHashCode2 + (closeClickstreamAnalytics != null ? closeClickstreamAnalytics.hashCode() : 0)) * 31) + this.gridViewButton.hashCode()) * 31) + this.listViewButton.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImageGallerySheetToolbar(title=" + this.title + ", closeText=" + this.closeText + ", closeAccessibility=" + this.closeAccessibility + ", closeClickstreamAnalytics=" + this.closeClickstreamAnalytics + ", gridViewButton=" + this.gridViewButton + ", listViewButton=" + this.listViewButton + ")";
    }
}
