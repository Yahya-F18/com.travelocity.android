package p289hf;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ie.RangeValue;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingSearchCriteria.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u001c\u001f!\u001a\u001eBW\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001dR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b\u001a\u0010\u001dR\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006$"}, m122960d2 = {"Lhf/f0;", "Lma/m0;", "", "Lhf/f0$a;", "booleans", "Lhf/f0$b;", "counts", "Lhf/f0$c;", "dates", "Lhf/f0$d;", "ranges", "Lhf/f0$e;", "selections", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hf.f0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ShoppingSearchCriteria implements InterfaceC46486m0 {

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

    /* compiled from: ShoppingSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhf/f0$a;", "", "", "__typename", "Lhf/a;", "booleanValue", "<init>", "(Ljava/lang/String;Lhf/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhf/a;", "()Lhf/a;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hf.f0$a, reason: from toString */
    public static final /* data */ class Boolean {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BooleanValue booleanValue;

        public Boolean(@NotNull String __typename, @NotNull BooleanValue booleanValue) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(booleanValue, "booleanValue");
            this.__typename = __typename;
            this.booleanValue = booleanValue;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BooleanValue getBooleanValue() {
            return this.booleanValue;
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
            return Intrinsics.m123810e(this.__typename, r54.__typename) && Intrinsics.m123810e(this.booleanValue, r54.booleanValue);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.booleanValue.hashCode();
        }

        @NotNull
        public String toString() {
            return "Boolean(__typename=" + this.__typename + ", booleanValue=" + this.booleanValue + ")";
        }
    }

    /* compiled from: ShoppingSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhf/f0$b;", "", "", "__typename", "Lhf/y;", "numberValue", "<init>", "(Ljava/lang/String;Lhf/y;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhf/y;", "()Lhf/y;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hf.f0$b, reason: from toString */
    public static final /* data */ class Count {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final NumberValue numberValue;

        public Count(@NotNull String __typename, @NotNull NumberValue numberValue) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(numberValue, "numberValue");
            this.__typename = __typename;
            this.numberValue = numberValue;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final NumberValue getNumberValue() {
            return this.numberValue;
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
            return Intrinsics.m123810e(this.__typename, count.__typename) && Intrinsics.m123810e(this.numberValue, count.numberValue);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.numberValue.hashCode();
        }

        @NotNull
        public String toString() {
            return "Count(__typename=" + this.__typename + ", numberValue=" + this.numberValue + ")";
        }
    }

    /* compiled from: ShoppingSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhf/f0$c;", "", "", "__typename", "Lhf/c;", "dateValue", "<init>", "(Ljava/lang/String;Lhf/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhf/c;", "()Lhf/c;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hf.f0$c, reason: from toString */
    public static final /* data */ class Date {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DateValue dateValue;

        public Date(@NotNull String __typename, @NotNull DateValue dateValue) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dateValue, "dateValue");
            this.__typename = __typename;
            this.dateValue = dateValue;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DateValue getDateValue() {
            return this.dateValue;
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
            return Intrinsics.m123810e(this.__typename, date.__typename) && Intrinsics.m123810e(this.dateValue, date.dateValue);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dateValue.hashCode();
        }

        @NotNull
        public String toString() {
            return "Date(__typename=" + this.__typename + ", dateValue=" + this.dateValue + ")";
        }
    }

    /* compiled from: ShoppingSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhf/f0$d;", "", "", "__typename", "Lie/t0;", "rangeValue", "<init>", "(Ljava/lang/String;Lie/t0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lie/t0;", "()Lie/t0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hf.f0$d, reason: from toString */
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

    /* compiled from: ShoppingSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhf/f0$e;", "", "", "__typename", "Lhf/d0;", "selectedValue", "<init>", "(Ljava/lang/String;Lhf/d0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhf/d0;", "()Lhf/d0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hf.f0$e, reason: from toString */
    public static final /* data */ class Selection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SelectedValue selectedValue;

        public Selection(@NotNull String __typename, @NotNull SelectedValue selectedValue) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(selectedValue, "selectedValue");
            this.__typename = __typename;
            this.selectedValue = selectedValue;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SelectedValue getSelectedValue() {
            return this.selectedValue;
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
            return Intrinsics.m123810e(this.__typename, selection.__typename) && Intrinsics.m123810e(this.selectedValue, selection.selectedValue);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.selectedValue.hashCode();
        }

        @NotNull
        public String toString() {
            return "Selection(__typename=" + this.__typename + ", selectedValue=" + this.selectedValue + ")";
        }
    }

    public ShoppingSearchCriteria(List<Boolean> list, List<Count> list2, List<Date> list3, List<Range> list4, List<Selection> list5) {
        this.booleans = list;
        this.counts = list2;
        this.dates = list3;
        this.ranges = list4;
        this.selections = list5;
    }

    /* renamed from: a */
    public final List<Boolean> m94712a() {
        return this.booleans;
    }

    /* renamed from: b */
    public final List<Count> m94713b() {
        return this.counts;
    }

    /* renamed from: c */
    public final List<Date> m94714c() {
        return this.dates;
    }

    /* renamed from: d */
    public final List<Range> m94715d() {
        return this.ranges;
    }

    /* renamed from: e */
    public final List<Selection> m94716e() {
        return this.selections;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingSearchCriteria)) {
            return false;
        }
        ShoppingSearchCriteria shoppingSearchCriteria = (ShoppingSearchCriteria) other;
        return Intrinsics.m123810e(this.booleans, shoppingSearchCriteria.booleans) && Intrinsics.m123810e(this.counts, shoppingSearchCriteria.counts) && Intrinsics.m123810e(this.dates, shoppingSearchCriteria.dates) && Intrinsics.m123810e(this.ranges, shoppingSearchCriteria.ranges) && Intrinsics.m123810e(this.selections, shoppingSearchCriteria.selections);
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
        return "ShoppingSearchCriteria(booleans=" + this.booleans + ", counts=" + this.counts + ", dates=" + this.dates + ", ranges=" + this.ranges + ", selections=" + this.selections + ")";
    }
}
