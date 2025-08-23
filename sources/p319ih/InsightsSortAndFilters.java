package p319ih;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicTriggerPill;
import ge.EgdsDialogToolbar;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsightsSortAndFilters.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u0012\u0014\u0016\u0017\u0018B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, m122960d2 = {"Lih/a2;", "Lma/m0;", "", "Lih/a2$d;", "quickFilters", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ih.a2, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class InsightsSortAndFilters implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<QuickFilter> quickFilters;

    /* compiled from: InsightsSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lih/a2$a;", "", "", "Lih/a2$b;", UrlParamsAndKeys.optionsParam, "", "primary", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ih.a2$a, reason: from toString */
    public static final /* data */ class Field {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Option> options;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String primary;

        public Field(@NotNull List<Option> options, @NotNull String primary) {
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(primary, "primary");
            this.options = options;
            this.primary = primary;
        }

        @NotNull
        /* renamed from: a */
        public final List<Option> m102806a() {
            return this.options;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Field)) {
                return false;
            }
            Field field = (Field) other;
            return Intrinsics.m123810e(this.options, field.options) && Intrinsics.m123810e(this.primary, field.primary);
        }

        public int hashCode() {
            return (this.options.hashCode() * 31) + this.primary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Field(options=" + this.options + ", primary=" + this.primary + ")";
        }
    }

    /* compiled from: InsightsSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lih/a2$b;", "", "", "__typename", "Lih/x1;", "insightsFilterStandardLinkOption", "<init>", "(Ljava/lang/String;Lih/x1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lih/x1;", "()Lih/x1;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ih.a2$b, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final InsightsFilterStandardLinkOption insightsFilterStandardLinkOption;

        public Option(@NotNull String __typename, InsightsFilterStandardLinkOption insightsFilterStandardLinkOption) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.insightsFilterStandardLinkOption = insightsFilterStandardLinkOption;
        }

        /* renamed from: a, reason: from getter */
        public final InsightsFilterStandardLinkOption getInsightsFilterStandardLinkOption() {
            return this.insightsFilterStandardLinkOption;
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
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.__typename, option.__typename) && Intrinsics.m123810e(this.insightsFilterStandardLinkOption, option.insightsFilterStandardLinkOption);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            InsightsFilterStandardLinkOption insightsFilterStandardLinkOption = this.insightsFilterStandardLinkOption;
            return iHashCode + (insightsFilterStandardLinkOption == null ? 0 : insightsFilterStandardLinkOption.hashCode());
        }

        @NotNull
        public String toString() {
            return "Option(__typename=" + this.__typename + ", insightsFilterStandardLinkOption=" + this.insightsFilterStandardLinkOption + ")";
        }
    }

    /* compiled from: InsightsSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lih/a2$c;", "", "", "__typename", "Lge/g1;", "egdsBasicTriggerPill", "<init>", "(Ljava/lang/String;Lge/g1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/g1;", "()Lge/g1;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ih.a2$c, reason: from toString */
    public static final /* data */ class Pill {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBasicTriggerPill egdsBasicTriggerPill;

        public Pill(@NotNull String __typename, @NotNull EgdsBasicTriggerPill egdsBasicTriggerPill) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBasicTriggerPill, "egdsBasicTriggerPill");
            this.__typename = __typename;
            this.egdsBasicTriggerPill = egdsBasicTriggerPill;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBasicTriggerPill getEgdsBasicTriggerPill() {
            return this.egdsBasicTriggerPill;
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
            if (!(other instanceof Pill)) {
                return false;
            }
            Pill pill = (Pill) other;
            return Intrinsics.m123810e(this.__typename, pill.__typename) && Intrinsics.m123810e(this.egdsBasicTriggerPill, pill.egdsBasicTriggerPill);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBasicTriggerPill.hashCode();
        }

        @NotNull
        public String toString() {
            return "Pill(__typename=" + this.__typename + ", egdsBasicTriggerPill=" + this.egdsBasicTriggerPill + ")";
        }
    }

    /* compiled from: InsightsSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lih/a2$d;", "", "", "Lih/a2$a;", "fields", "Lih/a2$c;", "pill", "Lih/a2$e;", "toolbar", "<init>", "(Ljava/util/List;Lih/a2$c;Lih/a2$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lih/a2$c;", "()Lih/a2$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lih/a2$e;", "()Lih/a2$e;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ih.a2$d, reason: from toString */
    public static final /* data */ class QuickFilter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Field> fields;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Pill pill;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Toolbar toolbar;

        public QuickFilter(@NotNull List<Field> fields, @NotNull Pill pill, @NotNull Toolbar toolbar) {
            Intrinsics.checkNotNullParameter(fields, "fields");
            Intrinsics.checkNotNullParameter(pill, "pill");
            Intrinsics.checkNotNullParameter(toolbar, "toolbar");
            this.fields = fields;
            this.pill = pill;
            this.toolbar = toolbar;
        }

        @NotNull
        /* renamed from: a */
        public final List<Field> m102812a() {
            return this.fields;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Pill getPill() {
            return this.pill;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Toolbar getToolbar() {
            return this.toolbar;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QuickFilter)) {
                return false;
            }
            QuickFilter quickFilter = (QuickFilter) other;
            return Intrinsics.m123810e(this.fields, quickFilter.fields) && Intrinsics.m123810e(this.pill, quickFilter.pill) && Intrinsics.m123810e(this.toolbar, quickFilter.toolbar);
        }

        public int hashCode() {
            return (((this.fields.hashCode() * 31) + this.pill.hashCode()) * 31) + this.toolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "QuickFilter(fields=" + this.fields + ", pill=" + this.pill + ", toolbar=" + this.toolbar + ")";
        }
    }

    /* compiled from: InsightsSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lih/a2$e;", "", "", "__typename", "Lge/m2;", "egdsDialogToolbar", "<init>", "(Ljava/lang/String;Lge/m2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m2;", "()Lge/m2;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ih.a2$e, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsDialogToolbar egdsDialogToolbar;

        public Toolbar(@NotNull String __typename, @NotNull EgdsDialogToolbar egdsDialogToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsDialogToolbar, "egdsDialogToolbar");
            this.__typename = __typename;
            this.egdsDialogToolbar = egdsDialogToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsDialogToolbar getEgdsDialogToolbar() {
            return this.egdsDialogToolbar;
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
            if (!(other instanceof Toolbar)) {
                return false;
            }
            Toolbar toolbar = (Toolbar) other;
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.egdsDialogToolbar, toolbar.egdsDialogToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsDialogToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", egdsDialogToolbar=" + this.egdsDialogToolbar + ")";
        }
    }

    public InsightsSortAndFilters(@NotNull List<QuickFilter> quickFilters) {
        Intrinsics.checkNotNullParameter(quickFilters, "quickFilters");
        this.quickFilters = quickFilters;
    }

    @NotNull
    /* renamed from: a */
    public final List<QuickFilter> m102805a() {
        return this.quickFilters;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InsightsSortAndFilters) && Intrinsics.m123810e(this.quickFilters, ((InsightsSortAndFilters) other).quickFilters);
    }

    public int hashCode() {
        return this.quickFilters.hashCode();
    }

    @NotNull
    public String toString() {
        return "InsightsSortAndFilters(quickFilters=" + this.quickFilters + ")";
    }
}
