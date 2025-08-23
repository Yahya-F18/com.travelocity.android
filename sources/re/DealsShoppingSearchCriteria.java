package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ie.RangeValue;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealsShoppingSearchCriteria.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001c\u001f!\u001a\u001eBW\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001dR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b\u001a\u0010\u001dR\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006$"}, m122960d2 = {"Lre/lr;", "Lma/m0;", "", "Lre/lr$a;", "booleans", "Lre/lr$b;", "counts", "Lre/lr$c;", "dates", "Lre/lr$d;", "ranges", "Lre/lr$e;", "selections", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.lr, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class DealsShoppingSearchCriteria implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Boolean> booleans;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Count> counts;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Date> dates;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<Range> ranges;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<Selection> selections;

    /* compiled from: DealsShoppingSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/lr$a;", "", "", "__typename", "Lre/cr;", "dealsBooleanValue", "<init>", "(Ljava/lang/String;Lre/cr;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/cr;", "()Lre/cr;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.lr$a, reason: from toString */
    public static final /* data */ class Boolean {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealsBooleanValue dealsBooleanValue;

        public Boolean(@NotNull String __typename, @NotNull DealsBooleanValue dealsBooleanValue) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dealsBooleanValue, "dealsBooleanValue");
            this.__typename = __typename;
            this.dealsBooleanValue = dealsBooleanValue;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DealsBooleanValue getDealsBooleanValue() {
            return this.dealsBooleanValue;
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
            if (!(other instanceof Boolean)) {
                return false;
            }
            Boolean r54 = (Boolean) other;
            return Intrinsics.m123810e(this.__typename, r54.__typename) && Intrinsics.m123810e(this.dealsBooleanValue, r54.dealsBooleanValue);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dealsBooleanValue.hashCode();
        }

        @NotNull
        public String toString() {
            return "Boolean(__typename=" + this.__typename + ", dealsBooleanValue=" + this.dealsBooleanValue + ")";
        }
    }

    /* compiled from: DealsShoppingSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/lr$b;", "", "", "__typename", "Lre/hr;", "dealsNumberValue", "<init>", "(Ljava/lang/String;Lre/hr;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/hr;", "()Lre/hr;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.lr$b, reason: from toString */
    public static final /* data */ class Count {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealsNumberValue dealsNumberValue;

        public Count(@NotNull String __typename, @NotNull DealsNumberValue dealsNumberValue) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dealsNumberValue, "dealsNumberValue");
            this.__typename = __typename;
            this.dealsNumberValue = dealsNumberValue;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DealsNumberValue getDealsNumberValue() {
            return this.dealsNumberValue;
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
            if (!(other instanceof Count)) {
                return false;
            }
            Count count = (Count) other;
            return Intrinsics.m123810e(this.__typename, count.__typename) && Intrinsics.m123810e(this.dealsNumberValue, count.dealsNumberValue);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dealsNumberValue.hashCode();
        }

        @NotNull
        public String toString() {
            return "Count(__typename=" + this.__typename + ", dealsNumberValue=" + this.dealsNumberValue + ")";
        }
    }

    /* compiled from: DealsShoppingSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/lr$c;", "", "", "__typename", "Lre/er;", "dealsDateValue", "<init>", "(Ljava/lang/String;Lre/er;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/er;", "()Lre/er;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.lr$c, reason: from toString */
    public static final /* data */ class Date {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealsDateValue dealsDateValue;

        public Date(@NotNull String __typename, @NotNull DealsDateValue dealsDateValue) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dealsDateValue, "dealsDateValue");
            this.__typename = __typename;
            this.dealsDateValue = dealsDateValue;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DealsDateValue getDealsDateValue() {
            return this.dealsDateValue;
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
            if (!(other instanceof Date)) {
                return false;
            }
            Date date = (Date) other;
            return Intrinsics.m123810e(this.__typename, date.__typename) && Intrinsics.m123810e(this.dealsDateValue, date.dealsDateValue);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dealsDateValue.hashCode();
        }

        @NotNull
        public String toString() {
            return "Date(__typename=" + this.__typename + ", dealsDateValue=" + this.dealsDateValue + ")";
        }
    }

    /* compiled from: DealsShoppingSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/lr$d;", "", "", "__typename", "Lie/t0;", "rangeValue", "<init>", "(Ljava/lang/String;Lie/t0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lie/t0;", "()Lie/t0;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.lr$d, reason: from toString */
    public static final /* data */ class Range {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final RangeValue rangeValue;

        public Range(@NotNull String __typename, @NotNull RangeValue rangeValue) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(rangeValue, "rangeValue");
            this.__typename = __typename;
            this.rangeValue = rangeValue;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RangeValue getRangeValue() {
            return this.rangeValue;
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
            if (!(other instanceof Range)) {
                return false;
            }
            Range range = (Range) other;
            return Intrinsics.m123810e(this.__typename, range.__typename) && Intrinsics.m123810e(this.rangeValue, range.rangeValue);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.rangeValue.hashCode();
        }

        @NotNull
        public String toString() {
            return "Range(__typename=" + this.__typename + ", rangeValue=" + this.rangeValue + ")";
        }
    }

    /* compiled from: DealsShoppingSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/lr$e;", "", "", "__typename", "Lre/jr;", "dealsSelectedValue", "<init>", "(Ljava/lang/String;Lre/jr;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/jr;", "()Lre/jr;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.lr$e, reason: from toString */
    public static final /* data */ class Selection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealsSelectedValue dealsSelectedValue;

        public Selection(@NotNull String __typename, @NotNull DealsSelectedValue dealsSelectedValue) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dealsSelectedValue, "dealsSelectedValue");
            this.__typename = __typename;
            this.dealsSelectedValue = dealsSelectedValue;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DealsSelectedValue getDealsSelectedValue() {
            return this.dealsSelectedValue;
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
            if (!(other instanceof Selection)) {
                return false;
            }
            Selection selection = (Selection) other;
            return Intrinsics.m123810e(this.__typename, selection.__typename) && Intrinsics.m123810e(this.dealsSelectedValue, selection.dealsSelectedValue);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dealsSelectedValue.hashCode();
        }

        @NotNull
        public String toString() {
            return "Selection(__typename=" + this.__typename + ", dealsSelectedValue=" + this.dealsSelectedValue + ")";
        }
    }

    public DealsShoppingSearchCriteria(List<Boolean> list, List<Count> list2, List<Date> list3, List<Range> list4, List<Selection> list5) {
        this.booleans = list;
        this.counts = list2;
        this.dates = list3;
        this.ranges = list4;
        this.selections = list5;
    }

    /* renamed from: a */
    public final List<Boolean> m201518a() {
        return this.booleans;
    }

    /* renamed from: b */
    public final List<Count> m201519b() {
        return this.counts;
    }

    /* renamed from: c */
    public final List<Date> m201520c() {
        return this.dates;
    }

    /* renamed from: d */
    public final List<Range> m201521d() {
        return this.ranges;
    }

    /* renamed from: e */
    public final List<Selection> m201522e() {
        return this.selections;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealsShoppingSearchCriteria)) {
            return false;
        }
        DealsShoppingSearchCriteria dealsShoppingSearchCriteria = (DealsShoppingSearchCriteria) other;
        return Intrinsics.m123810e(this.booleans, dealsShoppingSearchCriteria.booleans) && Intrinsics.m123810e(this.counts, dealsShoppingSearchCriteria.counts) && Intrinsics.m123810e(this.dates, dealsShoppingSearchCriteria.dates) && Intrinsics.m123810e(this.ranges, dealsShoppingSearchCriteria.ranges) && Intrinsics.m123810e(this.selections, dealsShoppingSearchCriteria.selections);
    }

    public int hashCode() {
        List<Boolean> list = this.booleans;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Count> list2 = this.counts;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Date> list3 = this.dates;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Range> list4 = this.ranges;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<Selection> list5 = this.selections;
        return iHashCode4 + (list5 != null ? list5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DealsShoppingSearchCriteria(booleans=" + this.booleans + ", counts=" + this.counts + ", dates=" + this.dates + ", ranges=" + this.ranges + ", selections=" + this.selections + ")";
    }
}
