package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.d02;
import md0.e02;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompareSectionFragment.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0006\u001f\u001d%$!)B\u007f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004\u0012\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0004\u0012\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0004\u0012\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R!\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010#R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010#R!\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b&\u0010#R!\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b$\u0010#R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b)\u0010#R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b'\u0010\u0014R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b!\u0010#¨\u0006-"}, m122960d2 = {"Lre/wi;", "Lma/m0;", "Lre/wi$c;", "featuresCard", "", "Lre/wi$d;", "mediaRow", "Lre/wi$b;", "compareRows", "Lre/wi$f;", "viewRow", "Lre/wi$e;", "removeRow", "", "accessibilityHeaderRow", "__typename", "propertyIds", "<init>", "(Lre/wi$c;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/wi$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/wi$c;", "e", "Ljava/util/List;", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "b", "g", "h", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "j", "Ljava/lang/String;", "k", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.wi, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CompareSectionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FeaturesCard featuresCard;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<MediaRow> mediaRow;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CompareRow> compareRows;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<ViewRow> viewRow;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<RemoveRow> removeRow;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> accessibilityHeaderRow;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<String> propertyIds;

    /* compiled from: CompareSectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/wi$a;", "", "", "__typename", "Lre/wh;", "compareCellFragment", "<init>", "(Ljava/lang/String;Lre/wh;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/wh;", "()Lre/wh;", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.wi$a, reason: from toString */
    public static final /* data */ class Cell {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CompareCellFragment compareCellFragment;

        public Cell(@NotNull String __typename, @NotNull CompareCellFragment compareCellFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(compareCellFragment, "compareCellFragment");
            this.__typename = __typename;
            this.compareCellFragment = compareCellFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CompareCellFragment getCompareCellFragment() {
            return this.compareCellFragment;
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
            if (!(other instanceof Cell)) {
                return false;
            }
            Cell cell = (Cell) other;
            return Intrinsics.m123810e(this.__typename, cell.__typename) && Intrinsics.m123810e(this.compareCellFragment, cell.compareCellFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.compareCellFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Cell(__typename=" + this.__typename + ", compareCellFragment=" + this.compareCellFragment + ")";
        }
    }

    /* compiled from: CompareSectionFragment.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010\u000e¨\u0006#"}, m122960d2 = {"Lre/wi$b;", "", "", "Lre/wi$a;", "cells", "Lmd0/d02;", "section", "Lmd0/e02;", "theme", "", "__typename", "<init>", "(Ljava/util/List;Lmd0/d02;Lmd0/e02;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lmd0/d02;", "()Lmd0/d02;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/e02;", "()Lmd0/e02;", "getTheme$annotations", "()V", "d", "Ljava/lang/String;", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.wi$b, reason: from toString */
    public static final /* data */ class CompareRow {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Cell> cells;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final d02 section;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final e02 theme;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public CompareRow(@NotNull List<Cell> cells, d02 d02Var, @NotNull e02 theme, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(cells, "cells");
            Intrinsics.checkNotNullParameter(theme, "theme");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.cells = cells;
            this.section = d02Var;
            this.theme = theme;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a */
        public final List<Cell> m203689a() {
            return this.cells;
        }

        /* renamed from: b, reason: from getter */
        public final d02 getSection() {
            return this.section;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final e02 getTheme() {
            return this.theme;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CompareRow)) {
                return false;
            }
            CompareRow compareRow = (CompareRow) other;
            return Intrinsics.m123810e(this.cells, compareRow.cells) && this.section == compareRow.section && this.theme == compareRow.theme && Intrinsics.m123810e(this.__typename, compareRow.__typename);
        }

        public int hashCode() {
            int iHashCode = this.cells.hashCode() * 31;
            d02 d02Var = this.section;
            return ((((iHashCode + (d02Var == null ? 0 : d02Var.hashCode())) * 31) + this.theme.hashCode()) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "CompareRow(cells=" + this.cells + ", section=" + this.section + ", theme=" + this.theme + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: CompareSectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/wi$c;", "", "", "__typename", "Lre/oy;", "lodgingCompareFeaturesCardFragment", "<init>", "(Ljava/lang/String;Lre/oy;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/oy;", "()Lre/oy;", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.wi$c, reason: from toString */
    public static final /* data */ class FeaturesCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCompareFeaturesCardFragment lodgingCompareFeaturesCardFragment;

        public FeaturesCard(@NotNull String __typename, @NotNull LodgingCompareFeaturesCardFragment lodgingCompareFeaturesCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCompareFeaturesCardFragment, "lodgingCompareFeaturesCardFragment");
            this.__typename = __typename;
            this.lodgingCompareFeaturesCardFragment = lodgingCompareFeaturesCardFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCompareFeaturesCardFragment getLodgingCompareFeaturesCardFragment() {
            return this.lodgingCompareFeaturesCardFragment;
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
            if (!(other instanceof FeaturesCard)) {
                return false;
            }
            FeaturesCard featuresCard = (FeaturesCard) other;
            return Intrinsics.m123810e(this.__typename, featuresCard.__typename) && Intrinsics.m123810e(this.lodgingCompareFeaturesCardFragment, featuresCard.lodgingCompareFeaturesCardFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCompareFeaturesCardFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FeaturesCard(__typename=" + this.__typename + ", lodgingCompareFeaturesCardFragment=" + this.lodgingCompareFeaturesCardFragment + ")";
        }
    }

    /* compiled from: CompareSectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/wi$d;", "", "", "__typename", "Lre/di;", "compareMediaRowFragment", "<init>", "(Ljava/lang/String;Lre/di;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/di;", "()Lre/di;", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.wi$d, reason: from toString */
    public static final /* data */ class MediaRow {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CompareMediaRowFragment compareMediaRowFragment;

        public MediaRow(@NotNull String __typename, @NotNull CompareMediaRowFragment compareMediaRowFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(compareMediaRowFragment, "compareMediaRowFragment");
            this.__typename = __typename;
            this.compareMediaRowFragment = compareMediaRowFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CompareMediaRowFragment getCompareMediaRowFragment() {
            return this.compareMediaRowFragment;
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
            if (!(other instanceof MediaRow)) {
                return false;
            }
            MediaRow mediaRow = (MediaRow) other;
            return Intrinsics.m123810e(this.__typename, mediaRow.__typename) && Intrinsics.m123810e(this.compareMediaRowFragment, mediaRow.compareMediaRowFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.compareMediaRowFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "MediaRow(__typename=" + this.__typename + ", compareMediaRowFragment=" + this.compareMediaRowFragment + ")";
        }
    }

    /* compiled from: CompareSectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/wi$e;", "", "", "__typename", "Lre/ti;", "compareRemoveRowFragment", "<init>", "(Ljava/lang/String;Lre/ti;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/ti;", "()Lre/ti;", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.wi$e, reason: from toString */
    public static final /* data */ class RemoveRow {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CompareRemoveRowFragment compareRemoveRowFragment;

        public RemoveRow(@NotNull String __typename, @NotNull CompareRemoveRowFragment compareRemoveRowFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(compareRemoveRowFragment, "compareRemoveRowFragment");
            this.__typename = __typename;
            this.compareRemoveRowFragment = compareRemoveRowFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CompareRemoveRowFragment getCompareRemoveRowFragment() {
            return this.compareRemoveRowFragment;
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
            if (!(other instanceof RemoveRow)) {
                return false;
            }
            RemoveRow removeRow = (RemoveRow) other;
            return Intrinsics.m123810e(this.__typename, removeRow.__typename) && Intrinsics.m123810e(this.compareRemoveRowFragment, removeRow.compareRemoveRowFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.compareRemoveRowFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "RemoveRow(__typename=" + this.__typename + ", compareRemoveRowFragment=" + this.compareRemoveRowFragment + ")";
        }
    }

    /* compiled from: CompareSectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/wi$f;", "", "", "__typename", "Lre/jj;", "compareViewRowFragment", "<init>", "(Ljava/lang/String;Lre/jj;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/jj;", "()Lre/jj;", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.wi$f, reason: from toString */
    public static final /* data */ class ViewRow {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CompareViewRowFragment compareViewRowFragment;

        public ViewRow(@NotNull String __typename, @NotNull CompareViewRowFragment compareViewRowFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(compareViewRowFragment, "compareViewRowFragment");
            this.__typename = __typename;
            this.compareViewRowFragment = compareViewRowFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CompareViewRowFragment getCompareViewRowFragment() {
            return this.compareViewRowFragment;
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
            if (!(other instanceof ViewRow)) {
                return false;
            }
            ViewRow viewRow = (ViewRow) other;
            return Intrinsics.m123810e(this.__typename, viewRow.__typename) && Intrinsics.m123810e(this.compareViewRowFragment, viewRow.compareViewRowFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.compareViewRowFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewRow(__typename=" + this.__typename + ", compareViewRowFragment=" + this.compareViewRowFragment + ")";
        }
    }

    public CompareSectionFragment(FeaturesCard featuresCard, List<MediaRow> list, @NotNull List<CompareRow> compareRows, List<ViewRow> list2, List<RemoveRow> list3, @NotNull List<String> accessibilityHeaderRow, @NotNull String __typename, List<String> list4) {
        Intrinsics.checkNotNullParameter(compareRows, "compareRows");
        Intrinsics.checkNotNullParameter(accessibilityHeaderRow, "accessibilityHeaderRow");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.featuresCard = featuresCard;
        this.mediaRow = list;
        this.compareRows = compareRows;
        this.viewRow = list2;
        this.removeRow = list3;
        this.accessibilityHeaderRow = accessibilityHeaderRow;
        this.__typename = __typename;
        this.propertyIds = list4;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m203679a() {
        return this.accessibilityHeaderRow;
    }

    @NotNull
    /* renamed from: b */
    public final List<CompareRow> m203680b() {
        return this.compareRows;
    }

    /* renamed from: c, reason: from getter */
    public final FeaturesCard getFeaturesCard() {
        return this.featuresCard;
    }

    /* renamed from: d */
    public final List<MediaRow> m203682d() {
        return this.mediaRow;
    }

    /* renamed from: e */
    public final List<String> m203683e() {
        return this.propertyIds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompareSectionFragment)) {
            return false;
        }
        CompareSectionFragment compareSectionFragment = (CompareSectionFragment) other;
        return Intrinsics.m123810e(this.featuresCard, compareSectionFragment.featuresCard) && Intrinsics.m123810e(this.mediaRow, compareSectionFragment.mediaRow) && Intrinsics.m123810e(this.compareRows, compareSectionFragment.compareRows) && Intrinsics.m123810e(this.viewRow, compareSectionFragment.viewRow) && Intrinsics.m123810e(this.removeRow, compareSectionFragment.removeRow) && Intrinsics.m123810e(this.accessibilityHeaderRow, compareSectionFragment.accessibilityHeaderRow) && Intrinsics.m123810e(this.__typename, compareSectionFragment.__typename) && Intrinsics.m123810e(this.propertyIds, compareSectionFragment.propertyIds);
    }

    /* renamed from: f */
    public final List<RemoveRow> m203684f() {
        return this.removeRow;
    }

    /* renamed from: g */
    public final List<ViewRow> m203685g() {
        return this.viewRow;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        FeaturesCard featuresCard = this.featuresCard;
        int iHashCode = (featuresCard == null ? 0 : featuresCard.hashCode()) * 31;
        List<MediaRow> list = this.mediaRow;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.compareRows.hashCode()) * 31;
        List<ViewRow> list2 = this.viewRow;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<RemoveRow> list3 = this.removeRow;
        int iHashCode4 = (((((iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31) + this.accessibilityHeaderRow.hashCode()) * 31) + this.__typename.hashCode()) * 31;
        List<String> list4 = this.propertyIds;
        return iHashCode4 + (list4 != null ? list4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CompareSectionFragment(featuresCard=" + this.featuresCard + ", mediaRow=" + this.mediaRow + ", compareRows=" + this.compareRows + ", viewRow=" + this.viewRow + ", removeRow=" + this.removeRow + ", accessibilityHeaderRow=" + this.accessibilityHeaderRow + ", __typename=" + this.__typename + ", propertyIds=" + this.propertyIds + ")";
    }
}
