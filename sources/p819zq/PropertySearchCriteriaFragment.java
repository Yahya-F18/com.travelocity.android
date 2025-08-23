package p819zq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.ShoppingSearchCriteriaFragment;
import ma.InterfaceC46486m0;
import md0.jc0;
import md0.k10;
import org.jetbrains.annotations.NotNull;
import p364jz.PrimaryPropertyCriteria;
import s30.DateRange;

/* compiled from: PropertySearchCriteriaFragment.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0007\u0017\u001b\u0015\u0013\u0019\u001c\u001dB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, m122960d2 = {"Lzq/d2;", "Lma/m0;", "Lzq/d2$e;", "primary", "Lzq/d2$g;", "secondary", "<init>", "(Lzq/d2$e;Lzq/d2$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lzq/d2$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lzq/d2$e;", "e", "Lzq/d2$g;", "b", "()Lzq/d2$g;", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zq.d2, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class PropertySearchCriteriaFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Primary primary;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Secondary secondary;

    /* compiled from: PropertySearchCriteriaFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzq/d2$a;", "", "", "__typename", "Lzq/d2$d;", "onFlexibleSearchCriteria", "<init>", "(Ljava/lang/String;Lzq/d2$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzq/d2$d;", "()Lzq/d2$d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq.d2$a, reason: from toString */
    public static final /* data */ class FlexSearchCriteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnFlexibleSearchCriteria onFlexibleSearchCriteria;

        public FlexSearchCriteria(@NotNull String __typename, @NotNull OnFlexibleSearchCriteria onFlexibleSearchCriteria) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onFlexibleSearchCriteria, "onFlexibleSearchCriteria");
            this.__typename = __typename;
            this.onFlexibleSearchCriteria = onFlexibleSearchCriteria;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnFlexibleSearchCriteria getOnFlexibleSearchCriteria() {
            return this.onFlexibleSearchCriteria;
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
            if (!(other instanceof FlexSearchCriteria)) {
                return false;
            }
            FlexSearchCriteria flexSearchCriteria = (FlexSearchCriteria) other;
            return Intrinsics.m123810e(this.__typename, flexSearchCriteria.__typename) && Intrinsics.m123810e(this.onFlexibleSearchCriteria, flexSearchCriteria.onFlexibleSearchCriteria);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onFlexibleSearchCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlexSearchCriteria(__typename=" + this.__typename + ", onFlexibleSearchCriteria=" + this.onFlexibleSearchCriteria + ")";
        }
    }

    /* compiled from: PropertySearchCriteriaFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzq/d2$b;", "", "", "__typename", "Lzq/d2$c;", "onDatePeriod", "<init>", "(Ljava/lang/String;Lzq/d2$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzq/d2$c;", "()Lzq/d2$c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq.d2$b, reason: from toString */
    public static final /* data */ class Flexibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnDatePeriod onDatePeriod;

        public Flexibility(@NotNull String __typename, @NotNull OnDatePeriod onDatePeriod) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onDatePeriod, "onDatePeriod");
            this.__typename = __typename;
            this.onDatePeriod = onDatePeriod;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnDatePeriod getOnDatePeriod() {
            return this.onDatePeriod;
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
            if (!(other instanceof Flexibility)) {
                return false;
            }
            Flexibility flexibility = (Flexibility) other;
            return Intrinsics.m123810e(this.__typename, flexibility.__typename) && Intrinsics.m123810e(this.onDatePeriod, flexibility.onDatePeriod);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onDatePeriod.hashCode();
        }

        @NotNull
        public String toString() {
            return "Flexibility(__typename=" + this.__typename + ", onDatePeriod=" + this.onDatePeriod + ")";
        }
    }

    /* compiled from: PropertySearchCriteriaFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzq/d2$c;", "", "Lmd0/k10;", "bound", "", "length", "Lmd0/jc0;", "unit", "<init>", "(Lmd0/k10;ILmd0/jc0;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/k10;", "()Lmd0/k10;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/jc0;", "()Lmd0/jc0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq.d2$c, reason: from toString */
    public static final /* data */ class OnDatePeriod {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final k10 bound;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int length;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final jc0 unit;

        public OnDatePeriod(k10 k10Var, int i14, @NotNull jc0 unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            this.bound = k10Var;
            this.length = i14;
            this.unit = unit;
        }

        /* renamed from: a, reason: from getter */
        public final k10 getBound() {
            return this.bound;
        }

        /* renamed from: b, reason: from getter */
        public final int getLength() {
            return this.length;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final jc0 getUnit() {
            return this.unit;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnDatePeriod)) {
                return false;
            }
            OnDatePeriod onDatePeriod = (OnDatePeriod) other;
            return this.bound == onDatePeriod.bound && this.length == onDatePeriod.length && this.unit == onDatePeriod.unit;
        }

        public int hashCode() {
            k10 k10Var = this.bound;
            return ((((k10Var == null ? 0 : k10Var.hashCode()) * 31) + Integer.hashCode(this.length)) * 31) + this.unit.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnDatePeriod(bound=" + this.bound + ", length=" + this.length + ", unit=" + this.unit + ")";
        }
    }

    /* compiled from: PropertySearchCriteriaFragment.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Lzq/d2$d;", "", "", "Lzq/d2$b;", ShoppingDeeplinkValues.PARAMS_FLEXIBILITY, "", ShoppingDeeplinkValues.PARAMS_FLEXIBLE_SEARCH_REQUIREMENT, "Lzq/d2$f;", ShoppingDeeplinkValues.PARAMS_FLEXIBLE_SEARCH_RANGES, "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq.d2$d, reason: from toString */
    public static final /* data */ class OnFlexibleSearchCriteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Flexibility> flexibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<String> flexibleSearchRequirement;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<SearchRange> searchRange;

        public OnFlexibleSearchCriteria(List<Flexibility> list, List<String> list2, List<SearchRange> list3) {
            this.flexibility = list;
            this.flexibleSearchRequirement = list2;
            this.searchRange = list3;
        }

        /* renamed from: a */
        public final List<Flexibility> m277502a() {
            return this.flexibility;
        }

        /* renamed from: b */
        public final List<String> m277503b() {
            return this.flexibleSearchRequirement;
        }

        /* renamed from: c */
        public final List<SearchRange> m277504c() {
            return this.searchRange;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlexibleSearchCriteria)) {
                return false;
            }
            OnFlexibleSearchCriteria onFlexibleSearchCriteria = (OnFlexibleSearchCriteria) other;
            return Intrinsics.m123810e(this.flexibility, onFlexibleSearchCriteria.flexibility) && Intrinsics.m123810e(this.flexibleSearchRequirement, onFlexibleSearchCriteria.flexibleSearchRequirement) && Intrinsics.m123810e(this.searchRange, onFlexibleSearchCriteria.searchRange);
        }

        public int hashCode() {
            List<Flexibility> list = this.flexibility;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<String> list2 = this.flexibleSearchRequirement;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<SearchRange> list3 = this.searchRange;
            return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnFlexibleSearchCriteria(flexibility=" + this.flexibility + ", flexibleSearchRequirement=" + this.flexibleSearchRequirement + ", searchRange=" + this.searchRange + ")";
        }
    }

    /* compiled from: PropertySearchCriteriaFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzq/d2$e;", "", "", "__typename", "Lzq/d2$a;", "flexSearchCriteria", "Ljz/a;", "primaryPropertyCriteria", "<init>", "(Ljava/lang/String;Lzq/d2$a;Ljz/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lzq/d2$a;", "()Lzq/d2$a;", "Ljz/a;", "()Ljz/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq.d2$e, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlexSearchCriteria flexSearchCriteria;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PrimaryPropertyCriteria primaryPropertyCriteria;

        public Primary(@NotNull String __typename, FlexSearchCriteria flexSearchCriteria, @NotNull PrimaryPropertyCriteria primaryPropertyCriteria) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(primaryPropertyCriteria, "primaryPropertyCriteria");
            this.__typename = __typename;
            this.flexSearchCriteria = flexSearchCriteria;
            this.primaryPropertyCriteria = primaryPropertyCriteria;
        }

        /* renamed from: a, reason: from getter */
        public final FlexSearchCriteria getFlexSearchCriteria() {
            return this.flexSearchCriteria;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PrimaryPropertyCriteria getPrimaryPropertyCriteria() {
            return this.primaryPropertyCriteria;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Primary)) {
                return false;
            }
            Primary primary = (Primary) other;
            return Intrinsics.m123810e(this.__typename, primary.__typename) && Intrinsics.m123810e(this.flexSearchCriteria, primary.flexSearchCriteria) && Intrinsics.m123810e(this.primaryPropertyCriteria, primary.primaryPropertyCriteria);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlexSearchCriteria flexSearchCriteria = this.flexSearchCriteria;
            return ((iHashCode + (flexSearchCriteria == null ? 0 : flexSearchCriteria.hashCode())) * 31) + this.primaryPropertyCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary(__typename=" + this.__typename + ", flexSearchCriteria=" + this.flexSearchCriteria + ", primaryPropertyCriteria=" + this.primaryPropertyCriteria + ")";
        }
    }

    /* compiled from: PropertySearchCriteriaFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzq/d2$f;", "", "", "__typename", "Ls30/o;", "dateRange", "<init>", "(Ljava/lang/String;Ls30/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/o;", "()Ls30/o;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq.d2$f, reason: from toString */
    public static final /* data */ class SearchRange {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DateRange dateRange;

        public SearchRange(@NotNull String __typename, @NotNull DateRange dateRange) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dateRange, "dateRange");
            this.__typename = __typename;
            this.dateRange = dateRange;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DateRange getDateRange() {
            return this.dateRange;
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
            if (!(other instanceof SearchRange)) {
                return false;
            }
            SearchRange searchRange = (SearchRange) other;
            return Intrinsics.m123810e(this.__typename, searchRange.__typename) && Intrinsics.m123810e(this.dateRange, searchRange.dateRange);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dateRange.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchRange(__typename=" + this.__typename + ", dateRange=" + this.dateRange + ")";
        }
    }

    /* compiled from: PropertySearchCriteriaFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzq/d2$g;", "", "", "__typename", "Ll10/j2;", "shoppingSearchCriteriaFragment", "<init>", "(Ljava/lang/String;Ll10/j2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/j2;", "()Ll10/j2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq.d2$g, reason: from toString */
    public static final /* data */ class Secondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment;

        public Secondary(@NotNull String __typename, @NotNull ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingSearchCriteriaFragment, "shoppingSearchCriteriaFragment");
            this.__typename = __typename;
            this.shoppingSearchCriteriaFragment = shoppingSearchCriteriaFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingSearchCriteriaFragment getShoppingSearchCriteriaFragment() {
            return this.shoppingSearchCriteriaFragment;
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
            if (!(other instanceof Secondary)) {
                return false;
            }
            Secondary secondary = (Secondary) other;
            return Intrinsics.m123810e(this.__typename, secondary.__typename) && Intrinsics.m123810e(this.shoppingSearchCriteriaFragment, secondary.shoppingSearchCriteriaFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingSearchCriteriaFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary(__typename=" + this.__typename + ", shoppingSearchCriteriaFragment=" + this.shoppingSearchCriteriaFragment + ")";
        }
    }

    public PropertySearchCriteriaFragment(@NotNull Primary primary, Secondary secondary) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        this.primary = primary;
        this.secondary = secondary;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Primary getPrimary() {
        return this.primary;
    }

    /* renamed from: b, reason: from getter */
    public final Secondary getSecondary() {
        return this.secondary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertySearchCriteriaFragment)) {
            return false;
        }
        PropertySearchCriteriaFragment propertySearchCriteriaFragment = (PropertySearchCriteriaFragment) other;
        return Intrinsics.m123810e(this.primary, propertySearchCriteriaFragment.primary) && Intrinsics.m123810e(this.secondary, propertySearchCriteriaFragment.secondary);
    }

    public int hashCode() {
        int iHashCode = this.primary.hashCode() * 31;
        Secondary secondary = this.secondary;
        return iHashCode + (secondary == null ? 0 : secondary.hashCode());
    }

    @NotNull
    public String toString() {
        return "PropertySearchCriteriaFragment(primary=" + this.primary + ", secondary=" + this.secondary + ")";
    }
}
