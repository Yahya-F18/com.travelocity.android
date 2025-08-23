package uk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityCardSectionContentFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0016\u0019\u001cB#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u0015\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001d"}, m122960d2 = {"Luk/s;", "Lma/m0;", "", "Luk/s$a;", LayoutGridElement.JSON_PROPERTY_COLUMNS, "Luk/s$b;", LayoutGridElement.JSON_PROPERTY_ROWS, "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "b", "getRows$annotations", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uk.s, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ActivityCardSectionContentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Column> columns;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Row1> rows;

    /* compiled from: ActivityCardSectionContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Luk/s$a;", "", "", "Luk/s$c;", LayoutGridElement.JSON_PROPERTY_ROWS, "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uk.s$a, reason: from toString */
    public static final /* data */ class Column {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Row> rows;

        public Column(@NotNull List<Row> rows) {
            Intrinsics.checkNotNullParameter(rows, "rows");
            this.rows = rows;
        }

        @NotNull
        /* renamed from: a */
        public final List<Row> m237626a() {
            return this.rows;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Column) && Intrinsics.m123810e(this.rows, ((Column) other).rows);
        }

        public int hashCode() {
            return this.rows.hashCode();
        }

        @NotNull
        public String toString() {
            return "Column(rows=" + this.rows + ")";
        }
    }

    /* compiled from: ActivityCardSectionContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luk/s$b;", "", "", "__typename", "Luk/n0;", "activityRowsFragment", "<init>", "(Ljava/lang/String;Luk/n0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luk/n0;", "()Luk/n0;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uk.s$b, reason: from toString */
    public static final /* data */ class Row1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityRowsFragment activityRowsFragment;

        public Row1(@NotNull String __typename, @NotNull ActivityRowsFragment activityRowsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityRowsFragment, "activityRowsFragment");
            this.__typename = __typename;
            this.activityRowsFragment = activityRowsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityRowsFragment getActivityRowsFragment() {
            return this.activityRowsFragment;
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
            if (!(other instanceof Row1)) {
                return false;
            }
            Row1 row1 = (Row1) other;
            return Intrinsics.m123810e(this.__typename, row1.__typename) && Intrinsics.m123810e(this.activityRowsFragment, row1.activityRowsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityRowsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Row1(__typename=" + this.__typename + ", activityRowsFragment=" + this.activityRowsFragment + ")";
        }
    }

    /* compiled from: ActivityCardSectionContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b\u001d\u0010,R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b%\u0010-\u001a\u0004\b'\u0010.R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u001f\u00102\u001a\u0004\b#\u00103¨\u00064"}, m122960d2 = {"Luk/s$c;", "", "", "__typename", "Luk/d;", "activityCardHtmlContentFragment", "Luk/c0;", "activityCardTextListContentFragment", "Luk/x;", "activityCardTextContentFragment", "Luk/a;", "activityCardHeadingContentFragment", "Luk/l;", "activityCardReviewsRatingContentFragment", "Luk/i0;", "activityPriceDisplayFragment", "Luk/h;", "activityCardLinkListContentFragment", "<init>", "(Ljava/lang/String;Luk/d;Luk/c0;Luk/x;Luk/a;Luk/l;Luk/i0;Luk/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "h", "b", "Luk/d;", "()Luk/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Luk/c0;", PhoneLaunchActivity.TAG, "()Luk/c0;", "d", "Luk/x;", "e", "()Luk/x;", "Luk/a;", "()Luk/a;", "Luk/l;", "()Luk/l;", "g", "Luk/i0;", "()Luk/i0;", "Luk/h;", "()Luk/h;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uk.s$c, reason: from toString */
    public static final /* data */ class Row {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ActivityCardHtmlContentFragment activityCardHtmlContentFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ActivityCardTextListContentFragment activityCardTextListContentFragment;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ActivityCardTextContentFragment activityCardTextContentFragment;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final ActivityCardHeadingContentFragment activityCardHeadingContentFragment;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final ActivityCardReviewsRatingContentFragment activityCardReviewsRatingContentFragment;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final ActivityPriceDisplayFragment activityPriceDisplayFragment;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final ActivityCardLinkListContentFragment activityCardLinkListContentFragment;

        public Row(@NotNull String __typename, ActivityCardHtmlContentFragment activityCardHtmlContentFragment, ActivityCardTextListContentFragment activityCardTextListContentFragment, ActivityCardTextContentFragment activityCardTextContentFragment, ActivityCardHeadingContentFragment activityCardHeadingContentFragment, ActivityCardReviewsRatingContentFragment activityCardReviewsRatingContentFragment, ActivityPriceDisplayFragment activityPriceDisplayFragment, ActivityCardLinkListContentFragment activityCardLinkListContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.activityCardHtmlContentFragment = activityCardHtmlContentFragment;
            this.activityCardTextListContentFragment = activityCardTextListContentFragment;
            this.activityCardTextContentFragment = activityCardTextContentFragment;
            this.activityCardHeadingContentFragment = activityCardHeadingContentFragment;
            this.activityCardReviewsRatingContentFragment = activityCardReviewsRatingContentFragment;
            this.activityPriceDisplayFragment = activityPriceDisplayFragment;
            this.activityCardLinkListContentFragment = activityCardLinkListContentFragment;
        }

        /* renamed from: a, reason: from getter */
        public final ActivityCardHeadingContentFragment getActivityCardHeadingContentFragment() {
            return this.activityCardHeadingContentFragment;
        }

        /* renamed from: b, reason: from getter */
        public final ActivityCardHtmlContentFragment getActivityCardHtmlContentFragment() {
            return this.activityCardHtmlContentFragment;
        }

        /* renamed from: c, reason: from getter */
        public final ActivityCardLinkListContentFragment getActivityCardLinkListContentFragment() {
            return this.activityCardLinkListContentFragment;
        }

        /* renamed from: d, reason: from getter */
        public final ActivityCardReviewsRatingContentFragment getActivityCardReviewsRatingContentFragment() {
            return this.activityCardReviewsRatingContentFragment;
        }

        /* renamed from: e, reason: from getter */
        public final ActivityCardTextContentFragment getActivityCardTextContentFragment() {
            return this.activityCardTextContentFragment;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Row)) {
                return false;
            }
            Row row = (Row) other;
            return Intrinsics.m123810e(this.__typename, row.__typename) && Intrinsics.m123810e(this.activityCardHtmlContentFragment, row.activityCardHtmlContentFragment) && Intrinsics.m123810e(this.activityCardTextListContentFragment, row.activityCardTextListContentFragment) && Intrinsics.m123810e(this.activityCardTextContentFragment, row.activityCardTextContentFragment) && Intrinsics.m123810e(this.activityCardHeadingContentFragment, row.activityCardHeadingContentFragment) && Intrinsics.m123810e(this.activityCardReviewsRatingContentFragment, row.activityCardReviewsRatingContentFragment) && Intrinsics.m123810e(this.activityPriceDisplayFragment, row.activityPriceDisplayFragment) && Intrinsics.m123810e(this.activityCardLinkListContentFragment, row.activityCardLinkListContentFragment);
        }

        /* renamed from: f, reason: from getter */
        public final ActivityCardTextListContentFragment getActivityCardTextListContentFragment() {
            return this.activityCardTextListContentFragment;
        }

        /* renamed from: g, reason: from getter */
        public final ActivityPriceDisplayFragment getActivityPriceDisplayFragment() {
            return this.activityPriceDisplayFragment;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ActivityCardHtmlContentFragment activityCardHtmlContentFragment = this.activityCardHtmlContentFragment;
            int iHashCode2 = (iHashCode + (activityCardHtmlContentFragment == null ? 0 : activityCardHtmlContentFragment.hashCode())) * 31;
            ActivityCardTextListContentFragment activityCardTextListContentFragment = this.activityCardTextListContentFragment;
            int iHashCode3 = (iHashCode2 + (activityCardTextListContentFragment == null ? 0 : activityCardTextListContentFragment.hashCode())) * 31;
            ActivityCardTextContentFragment activityCardTextContentFragment = this.activityCardTextContentFragment;
            int iHashCode4 = (iHashCode3 + (activityCardTextContentFragment == null ? 0 : activityCardTextContentFragment.hashCode())) * 31;
            ActivityCardHeadingContentFragment activityCardHeadingContentFragment = this.activityCardHeadingContentFragment;
            int iHashCode5 = (iHashCode4 + (activityCardHeadingContentFragment == null ? 0 : activityCardHeadingContentFragment.hashCode())) * 31;
            ActivityCardReviewsRatingContentFragment activityCardReviewsRatingContentFragment = this.activityCardReviewsRatingContentFragment;
            int iHashCode6 = (iHashCode5 + (activityCardReviewsRatingContentFragment == null ? 0 : activityCardReviewsRatingContentFragment.hashCode())) * 31;
            ActivityPriceDisplayFragment activityPriceDisplayFragment = this.activityPriceDisplayFragment;
            int iHashCode7 = (iHashCode6 + (activityPriceDisplayFragment == null ? 0 : activityPriceDisplayFragment.hashCode())) * 31;
            ActivityCardLinkListContentFragment activityCardLinkListContentFragment = this.activityCardLinkListContentFragment;
            return iHashCode7 + (activityCardLinkListContentFragment != null ? activityCardLinkListContentFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Row(__typename=" + this.__typename + ", activityCardHtmlContentFragment=" + this.activityCardHtmlContentFragment + ", activityCardTextListContentFragment=" + this.activityCardTextListContentFragment + ", activityCardTextContentFragment=" + this.activityCardTextContentFragment + ", activityCardHeadingContentFragment=" + this.activityCardHeadingContentFragment + ", activityCardReviewsRatingContentFragment=" + this.activityCardReviewsRatingContentFragment + ", activityPriceDisplayFragment=" + this.activityPriceDisplayFragment + ", activityCardLinkListContentFragment=" + this.activityCardLinkListContentFragment + ")";
        }
    }

    public ActivityCardSectionContentFragment(@NotNull List<Column> columns, @NotNull List<Row1> rows) {
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(rows, "rows");
        this.columns = columns;
        this.rows = rows;
    }

    @NotNull
    /* renamed from: a */
    public final List<Column> m237624a() {
        return this.columns;
    }

    @NotNull
    /* renamed from: b */
    public final List<Row1> m237625b() {
        return this.rows;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityCardSectionContentFragment)) {
            return false;
        }
        ActivityCardSectionContentFragment activityCardSectionContentFragment = (ActivityCardSectionContentFragment) other;
        return Intrinsics.m123810e(this.columns, activityCardSectionContentFragment.columns) && Intrinsics.m123810e(this.rows, activityCardSectionContentFragment.rows);
    }

    public int hashCode() {
        return (this.columns.hashCode() * 31) + this.rows.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityCardSectionContentFragment(columns=" + this.columns + ", rows=" + this.rows + ")";
    }
}
