package com.expedia.bookings.apollographql.fragment;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PricePresentationLineItem.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001d\u001eB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItem;", "Lma/m0;", "Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItem$Name;", "name", "Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItem$EnrichedValue;", "enrichedValue", "<init>", "(Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItem$Name;Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItem$EnrichedValue;)V", "component1", "()Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItem$Name;", "component2", "()Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItem$EnrichedValue;", "copy", "(Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItem$Name;Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItem$EnrichedValue;)Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItem$Name;", "getName", "Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItem$EnrichedValue;", "getEnrichedValue", "Name", "EnrichedValue", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PricePresentationLineItem implements InterfaceC46486m0 {
    private final EnrichedValue enrichedValue;

    @NotNull
    private final Name name;

    /* compiled from: PricePresentationLineItem.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItem$EnrichedValue;", "", "__typename", "", "pricePresentationLineItemEntry", "Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry;)V", "get__typename", "()Ljava/lang/String;", "getPricePresentationLineItemEntry", "()Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class EnrichedValue {

        @NotNull
        private final String __typename;

        @NotNull
        private final PricePresentationLineItemEntry pricePresentationLineItemEntry;

        public EnrichedValue(@NotNull String __typename, @NotNull PricePresentationLineItemEntry pricePresentationLineItemEntry) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(pricePresentationLineItemEntry, "pricePresentationLineItemEntry");
            this.__typename = __typename;
            this.pricePresentationLineItemEntry = pricePresentationLineItemEntry;
        }

        public static /* synthetic */ EnrichedValue copy$default(EnrichedValue enrichedValue, String str, PricePresentationLineItemEntry pricePresentationLineItemEntry, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = enrichedValue.__typename;
            }
            if ((i14 & 2) != 0) {
                pricePresentationLineItemEntry = enrichedValue.pricePresentationLineItemEntry;
            }
            return enrichedValue.copy(str, pricePresentationLineItemEntry);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final PricePresentationLineItemEntry getPricePresentationLineItemEntry() {
            return this.pricePresentationLineItemEntry;
        }

        @NotNull
        public final EnrichedValue copy(@NotNull String __typename, @NotNull PricePresentationLineItemEntry pricePresentationLineItemEntry) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(pricePresentationLineItemEntry, "pricePresentationLineItemEntry");
            return new EnrichedValue(__typename, pricePresentationLineItemEntry);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EnrichedValue)) {
                return false;
            }
            EnrichedValue enrichedValue = (EnrichedValue) other;
            return Intrinsics.m123810e(this.__typename, enrichedValue.__typename) && Intrinsics.m123810e(this.pricePresentationLineItemEntry, enrichedValue.pricePresentationLineItemEntry);
        }

        @NotNull
        public final PricePresentationLineItemEntry getPricePresentationLineItemEntry() {
            return this.pricePresentationLineItemEntry;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.pricePresentationLineItemEntry.hashCode();
        }

        @NotNull
        public String toString() {
            return "EnrichedValue(__typename=" + this.__typename + ", pricePresentationLineItemEntry=" + this.pricePresentationLineItemEntry + ")";
        }
    }

    /* compiled from: PricePresentationLineItem.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItem$Name;", "", "__typename", "", "pricePresentationLineItemEntry", "Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry;)V", "get__typename", "()Ljava/lang/String;", "getPricePresentationLineItemEntry", "()Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Name {

        @NotNull
        private final String __typename;

        @NotNull
        private final PricePresentationLineItemEntry pricePresentationLineItemEntry;

        public Name(@NotNull String __typename, @NotNull PricePresentationLineItemEntry pricePresentationLineItemEntry) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(pricePresentationLineItemEntry, "pricePresentationLineItemEntry");
            this.__typename = __typename;
            this.pricePresentationLineItemEntry = pricePresentationLineItemEntry;
        }

        public static /* synthetic */ Name copy$default(Name name, String str, PricePresentationLineItemEntry pricePresentationLineItemEntry, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = name.__typename;
            }
            if ((i14 & 2) != 0) {
                pricePresentationLineItemEntry = name.pricePresentationLineItemEntry;
            }
            return name.copy(str, pricePresentationLineItemEntry);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final PricePresentationLineItemEntry getPricePresentationLineItemEntry() {
            return this.pricePresentationLineItemEntry;
        }

        @NotNull
        public final Name copy(@NotNull String __typename, @NotNull PricePresentationLineItemEntry pricePresentationLineItemEntry) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(pricePresentationLineItemEntry, "pricePresentationLineItemEntry");
            return new Name(__typename, pricePresentationLineItemEntry);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Name)) {
                return false;
            }
            Name name = (Name) other;
            return Intrinsics.m123810e(this.__typename, name.__typename) && Intrinsics.m123810e(this.pricePresentationLineItemEntry, name.pricePresentationLineItemEntry);
        }

        @NotNull
        public final PricePresentationLineItemEntry getPricePresentationLineItemEntry() {
            return this.pricePresentationLineItemEntry;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.pricePresentationLineItemEntry.hashCode();
        }

        @NotNull
        public String toString() {
            return "Name(__typename=" + this.__typename + ", pricePresentationLineItemEntry=" + this.pricePresentationLineItemEntry + ")";
        }
    }

    public PricePresentationLineItem(@NotNull Name name, EnrichedValue enrichedValue) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.enrichedValue = enrichedValue;
    }

    public static /* synthetic */ PricePresentationLineItem copy$default(PricePresentationLineItem pricePresentationLineItem, Name name, EnrichedValue enrichedValue, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            name = pricePresentationLineItem.name;
        }
        if ((i14 & 2) != 0) {
            enrichedValue = pricePresentationLineItem.enrichedValue;
        }
        return pricePresentationLineItem.copy(name, enrichedValue);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Name getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final EnrichedValue getEnrichedValue() {
        return this.enrichedValue;
    }

    @NotNull
    public final PricePresentationLineItem copy(@NotNull Name name, EnrichedValue enrichedValue) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new PricePresentationLineItem(name, enrichedValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricePresentationLineItem)) {
            return false;
        }
        PricePresentationLineItem pricePresentationLineItem = (PricePresentationLineItem) other;
        return Intrinsics.m123810e(this.name, pricePresentationLineItem.name) && Intrinsics.m123810e(this.enrichedValue, pricePresentationLineItem.enrichedValue);
    }

    public final EnrichedValue getEnrichedValue() {
        return this.enrichedValue;
    }

    @NotNull
    public final Name getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        EnrichedValue enrichedValue = this.enrichedValue;
        return iHashCode + (enrichedValue == null ? 0 : enrichedValue.hashCode());
    }

    @NotNull
    public String toString() {
        return "PricePresentationLineItem(name=" + this.name + ", enrichedValue=" + this.enrichedValue + ")";
    }
}
