package com.expedia.bookings.p090vo;

import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearchSection.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\r\u000e\u000f\u0010B\u001f\b\u0004\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0004\u0011\u0012\u0013\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/vo/RecentSearchSection;", "", "items", "", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "lob", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "<init>", "(Ljava/util/List;Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)V", "getItems", "()Ljava/util/List;", "getLob", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "Property", "Flight", "LX", "Car", "Lcom/expedia/bookings/vo/RecentSearchSection$Car;", "Lcom/expedia/bookings/vo/RecentSearchSection$Flight;", "Lcom/expedia/bookings/vo/RecentSearchSection$LX;", "Lcom/expedia/bookings/vo/RecentSearchSection$Property;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class RecentSearchSection {
    public static final int $stable = 8;

    @NotNull
    private final List<LaunchDataItem> items;

    @NotNull
    private final LineOfBusiness lob;

    /* compiled from: RecentSearchSection.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/vo/RecentSearchSection$Car;", "Lcom/expedia/bookings/vo/RecentSearchSection;", "items", "", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final /* data */ class Car extends RecentSearchSection {
        public static final int $stable = 8;

        @NotNull
        private final List<LaunchDataItem> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Car(@NotNull List<? extends LaunchDataItem> items) {
            super(items, LineOfBusiness.CARS, null);
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
            if (getItems().isEmpty()) {
                throw new IllegalArgumentException("Car Section items must not be empty");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Car copy$default(Car car, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = car.items;
            }
            return car.copy(list);
        }

        @NotNull
        public final List<LaunchDataItem> component1() {
            return this.items;
        }

        @NotNull
        public final Car copy(@NotNull List<? extends LaunchDataItem> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new Car(items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Car) && Intrinsics.m123810e(this.items, ((Car) other).items);
        }

        @Override // com.expedia.bookings.p090vo.RecentSearchSection
        @NotNull
        public List<LaunchDataItem> getItems() {
            return this.items;
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "Car(items=" + this.items + ")";
        }
    }

    /* compiled from: RecentSearchSection.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/vo/RecentSearchSection$Flight;", "Lcom/expedia/bookings/vo/RecentSearchSection;", "items", "", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final /* data */ class Flight extends RecentSearchSection {
        public static final int $stable = 8;

        @NotNull
        private final List<LaunchDataItem> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Flight(@NotNull List<? extends LaunchDataItem> items) {
            super(items, LineOfBusiness.FLIGHTS, null);
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
            if (getItems().isEmpty()) {
                throw new IllegalArgumentException("Flight Section items must not be empty");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Flight copy$default(Flight flight, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = flight.items;
            }
            return flight.copy(list);
        }

        @NotNull
        public final List<LaunchDataItem> component1() {
            return this.items;
        }

        @NotNull
        public final Flight copy(@NotNull List<? extends LaunchDataItem> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new Flight(items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Flight) && Intrinsics.m123810e(this.items, ((Flight) other).items);
        }

        @Override // com.expedia.bookings.p090vo.RecentSearchSection
        @NotNull
        public List<LaunchDataItem> getItems() {
            return this.items;
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "Flight(items=" + this.items + ")";
        }
    }

    /* compiled from: RecentSearchSection.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/vo/RecentSearchSection$LX;", "Lcom/expedia/bookings/vo/RecentSearchSection;", "items", "", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final /* data */ class LX extends RecentSearchSection {
        public static final int $stable = 8;

        @NotNull
        private final List<LaunchDataItem> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LX(@NotNull List<? extends LaunchDataItem> items) {
            super(items, LineOfBusiness.f48938LX, null);
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
            if (getItems().isEmpty()) {
                throw new IllegalArgumentException("LX Section items must not be empty");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LX copy$default(LX lx4, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = lx4.items;
            }
            return lx4.copy(list);
        }

        @NotNull
        public final List<LaunchDataItem> component1() {
            return this.items;
        }

        @NotNull
        public final LX copy(@NotNull List<? extends LaunchDataItem> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new LX(items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LX) && Intrinsics.m123810e(this.items, ((LX) other).items);
        }

        @Override // com.expedia.bookings.p090vo.RecentSearchSection
        @NotNull
        public List<LaunchDataItem> getItems() {
            return this.items;
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "LX(items=" + this.items + ")";
        }
    }

    /* compiled from: RecentSearchSection.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/vo/RecentSearchSection$Property;", "Lcom/expedia/bookings/vo/RecentSearchSection;", "items", "", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final /* data */ class Property extends RecentSearchSection {
        public static final int $stable = 8;

        @NotNull
        private final List<LaunchDataItem> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Property(@NotNull List<? extends LaunchDataItem> items) {
            super(items, LineOfBusiness.HOTELS, null);
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
            if (getItems().isEmpty()) {
                throw new IllegalArgumentException("Property Section items must not be empty");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Property copy$default(Property property, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = property.items;
            }
            return property.copy(list);
        }

        @NotNull
        public final List<LaunchDataItem> component1() {
            return this.items;
        }

        @NotNull
        public final Property copy(@NotNull List<? extends LaunchDataItem> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new Property(items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Property) && Intrinsics.m123810e(this.items, ((Property) other).items);
        }

        @Override // com.expedia.bookings.p090vo.RecentSearchSection
        @NotNull
        public List<LaunchDataItem> getItems() {
            return this.items;
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "Property(items=" + this.items + ")";
        }
    }

    public /* synthetic */ RecentSearchSection(List list, LineOfBusiness lineOfBusiness, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, lineOfBusiness);
    }

    @NotNull
    public List<LaunchDataItem> getItems() {
        return this.items;
    }

    @NotNull
    public final LineOfBusiness getLob() {
        return this.lob;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private RecentSearchSection(List<? extends LaunchDataItem> list, LineOfBusiness lineOfBusiness) {
        this.items = list;
        this.lob = lineOfBusiness;
    }
}
