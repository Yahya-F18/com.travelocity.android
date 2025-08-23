package com.expedia.bookings.p090vo;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchHistoryLobItems.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\n\u000b\f\rB\u0017\b\u0004\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\t\u001a\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0004\u000e\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/vo/SearchHistoryLobItems;", "", "items", "", "Lcom/expedia/bookings/vo/SearchHistoryItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "transferItems", "PropertyDetails", "LXDetails", "CarDetails", "FlightDetails", "Lcom/expedia/bookings/vo/SearchHistoryLobItems$CarDetails;", "Lcom/expedia/bookings/vo/SearchHistoryLobItems$FlightDetails;", "Lcom/expedia/bookings/vo/SearchHistoryLobItems$LXDetails;", "Lcom/expedia/bookings/vo/SearchHistoryLobItems$PropertyDetails;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public abstract class SearchHistoryLobItems {
    public static final int $stable = 8;

    @NotNull
    private final List<SearchHistoryItem> items;

    /* compiled from: SearchHistoryLobItems.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/vo/SearchHistoryLobItems$CarDetails;", "Lcom/expedia/bookings/vo/SearchHistoryLobItems;", "items", "", "Lcom/expedia/bookings/vo/CarSearchDetails;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CarDetails extends SearchHistoryLobItems {
        public static final int $stable = 8;

        @NotNull
        private final List<CarSearchDetails> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CarDetails(@NotNull List<CarSearchDetails> items) {
            super(items, null);
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CarDetails copy$default(CarDetails carDetails, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = carDetails.items;
            }
            return carDetails.copy(list);
        }

        @NotNull
        public final List<CarSearchDetails> component1() {
            return this.items;
        }

        @NotNull
        public final CarDetails copy(@NotNull List<CarSearchDetails> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new CarDetails(items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CarDetails) && Intrinsics.m123810e(this.items, ((CarDetails) other).items);
        }

        @Override // com.expedia.bookings.p090vo.SearchHistoryLobItems
        @NotNull
        public List<CarSearchDetails> getItems() {
            return this.items;
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarDetails(items=" + this.items + ")";
        }
    }

    /* compiled from: SearchHistoryLobItems.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/vo/SearchHistoryLobItems$FlightDetails;", "Lcom/expedia/bookings/vo/SearchHistoryLobItems;", "items", "", "Lcom/expedia/bookings/vo/FlightSearchDetails;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FlightDetails extends SearchHistoryLobItems {
        public static final int $stable = 8;

        @NotNull
        private final List<FlightSearchDetails> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlightDetails(@NotNull List<FlightSearchDetails> items) {
            super(items, null);
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FlightDetails copy$default(FlightDetails flightDetails, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = flightDetails.items;
            }
            return flightDetails.copy(list);
        }

        @NotNull
        public final List<FlightSearchDetails> component1() {
            return this.items;
        }

        @NotNull
        public final FlightDetails copy(@NotNull List<FlightSearchDetails> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new FlightDetails(items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightDetails) && Intrinsics.m123810e(this.items, ((FlightDetails) other).items);
        }

        @Override // com.expedia.bookings.p090vo.SearchHistoryLobItems
        @NotNull
        public List<FlightSearchDetails> getItems() {
            return this.items;
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightDetails(items=" + this.items + ")";
        }
    }

    /* compiled from: SearchHistoryLobItems.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/vo/SearchHistoryLobItems$LXDetails;", "Lcom/expedia/bookings/vo/SearchHistoryLobItems;", "items", "", "Lcom/expedia/bookings/vo/LXSearchDetails;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LXDetails extends SearchHistoryLobItems {
        public static final int $stable = 8;

        @NotNull
        private final List<LXSearchDetails> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LXDetails(@NotNull List<LXSearchDetails> items) {
            super(items, null);
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LXDetails copy$default(LXDetails lXDetails, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = lXDetails.items;
            }
            return lXDetails.copy(list);
        }

        @NotNull
        public final List<LXSearchDetails> component1() {
            return this.items;
        }

        @NotNull
        public final LXDetails copy(@NotNull List<LXSearchDetails> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new LXDetails(items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LXDetails) && Intrinsics.m123810e(this.items, ((LXDetails) other).items);
        }

        @Override // com.expedia.bookings.p090vo.SearchHistoryLobItems
        @NotNull
        public List<LXSearchDetails> getItems() {
            return this.items;
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "LXDetails(items=" + this.items + ")";
        }
    }

    /* compiled from: SearchHistoryLobItems.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/vo/SearchHistoryLobItems$PropertyDetails;", "Lcom/expedia/bookings/vo/SearchHistoryLobItems;", "items", "", "Lcom/expedia/bookings/vo/PropertySearchDetails;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PropertyDetails extends SearchHistoryLobItems {
        public static final int $stable = 8;

        @NotNull
        private final List<PropertySearchDetails> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PropertyDetails(@NotNull List<PropertySearchDetails> items) {
            super(items, null);
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PropertyDetails copy$default(PropertyDetails propertyDetails, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = propertyDetails.items;
            }
            return propertyDetails.copy(list);
        }

        @NotNull
        public final List<PropertySearchDetails> component1() {
            return this.items;
        }

        @NotNull
        public final PropertyDetails copy(@NotNull List<PropertySearchDetails> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new PropertyDetails(items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PropertyDetails) && Intrinsics.m123810e(this.items, ((PropertyDetails) other).items);
        }

        @Override // com.expedia.bookings.p090vo.SearchHistoryLobItems
        @NotNull
        public List<PropertySearchDetails> getItems() {
            return this.items;
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyDetails(items=" + this.items + ")";
        }
    }

    public /* synthetic */ SearchHistoryLobItems(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    @NotNull
    public List<SearchHistoryItem> getItems() {
        return this.items;
    }

    @NotNull
    public final SearchHistoryLobItems transferItems(@NotNull List<? extends SearchHistoryItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (this instanceof PropertyDetails) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                if (obj instanceof PropertySearchDetails) {
                    arrayList.add(obj);
                }
            }
            return new PropertyDetails(arrayList);
        }
        if (this instanceof LXDetails) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : items) {
                if (obj2 instanceof LXSearchDetails) {
                    arrayList2.add(obj2);
                }
            }
            return new LXDetails(arrayList2);
        }
        if (this instanceof CarDetails) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : items) {
                if (obj3 instanceof CarSearchDetails) {
                    arrayList3.add(obj3);
                }
            }
            return new CarDetails(arrayList3);
        }
        if (!(this instanceof FlightDetails)) {
            throw new NoWhenBranchMatchedException();
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : items) {
            if (obj4 instanceof FlightSearchDetails) {
                arrayList4.add(obj4);
            }
        }
        return new FlightDetails(arrayList4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private SearchHistoryLobItems(List<? extends SearchHistoryItem> list) {
        this.items = list;
    }
}
