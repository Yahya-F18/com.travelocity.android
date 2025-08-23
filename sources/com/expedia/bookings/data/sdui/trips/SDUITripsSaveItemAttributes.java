package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIDate;
import com.expedia.bookings.data.sdui.SDUIDate$$serializer;
import com.expedia.bookings.data.sdui.SDUIDateRange;
import com.expedia.bookings.data.sdui.SDUIDateRange$$serializer;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import nw3.C56352m;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUITripsSaveItemAttributes.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00112\u00020\u0001:\u0004\u0012\u0013\u0014\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0001\u0003\u0015\u0016\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", "", "<init>", "()V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;Lqw3/d;Lpw3/f;)V", "Companion", "TripsSaveActivityAttributes", "TripsSaveStayAttributes", "TripsSaveFlightSearchAttributes", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveActivityAttributes;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveFlightSearchAttributes;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveStayAttributes;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public abstract class SDUITripsSaveItemAttributes {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: com.expedia.bookings.data.sdui.trips.l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SDUITripsSaveItemAttributes._init_$_anonymous_();
        }
    });

    /* compiled from: SDUITripsSaveItemAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
            return (InterfaceC56343d) SDUITripsSaveItemAttributes.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsSaveItemAttributes> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: SDUITripsSaveItemAttributes.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0019¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveActivityAttributes;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", "", "regionId", "Lcom/expedia/bookings/data/sdui/SDUIDateRange;", "dateRange", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIDateRange;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIDateRange;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveActivityAttributes;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/data/sdui/SDUIDateRange;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIDateRange;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveActivityAttributes;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRegionId", "Lcom/expedia/bookings/data/sdui/SDUIDateRange;", "getDateRange", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class TripsSaveActivityAttributes extends SDUITripsSaveItemAttributes {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final SDUIDateRange dateRange;
        private final String regionId;

        /* compiled from: SDUITripsSaveItemAttributes.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveActivityAttributes$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveActivityAttributes;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<TripsSaveActivityAttributes> serializer() {
                return C11111xeab2b4f.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TripsSaveActivityAttributes(int i14, String str, SDUIDateRange sDUIDateRange, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (3 != (i14 & 3)) {
                C66206d2.m207664a(i14, 3, C11111xeab2b4f.INSTANCE.getDescriptor());
            }
            this.regionId = str;
            this.dateRange = sDUIDateRange;
        }

        public static /* synthetic */ TripsSaveActivityAttributes copy$default(TripsSaveActivityAttributes tripsSaveActivityAttributes, String str, SDUIDateRange sDUIDateRange, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = tripsSaveActivityAttributes.regionId;
            }
            if ((i14 & 2) != 0) {
                sDUIDateRange = tripsSaveActivityAttributes.dateRange;
            }
            return tripsSaveActivityAttributes.copy(str, sDUIDateRange);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(TripsSaveActivityAttributes self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUITripsSaveItemAttributes.write$Self(self, output, serialDesc);
            output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.regionId);
            output.mo196987z(serialDesc, 1, SDUIDateRange$$serializer.INSTANCE, self.dateRange);
        }

        /* renamed from: component1, reason: from getter */
        public final String getRegionId() {
            return this.regionId;
        }

        /* renamed from: component2, reason: from getter */
        public final SDUIDateRange getDateRange() {
            return this.dateRange;
        }

        @NotNull
        public final TripsSaveActivityAttributes copy(String regionId, SDUIDateRange dateRange) {
            return new TripsSaveActivityAttributes(regionId, dateRange);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripsSaveActivityAttributes)) {
                return false;
            }
            TripsSaveActivityAttributes tripsSaveActivityAttributes = (TripsSaveActivityAttributes) other;
            return Intrinsics.m123810e(this.regionId, tripsSaveActivityAttributes.regionId) && Intrinsics.m123810e(this.dateRange, tripsSaveActivityAttributes.dateRange);
        }

        public final SDUIDateRange getDateRange() {
            return this.dateRange;
        }

        public final String getRegionId() {
            return this.regionId;
        }

        public int hashCode() {
            String str = this.regionId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            SDUIDateRange sDUIDateRange = this.dateRange;
            return iHashCode + (sDUIDateRange != null ? sDUIDateRange.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripsSaveActivityAttributes(regionId=" + this.regionId + ", dateRange=" + this.dateRange + ")";
        }

        public TripsSaveActivityAttributes(String str, SDUIDateRange sDUIDateRange) {
            super(null);
            this.regionId = str;
            this.dateRange = sDUIDateRange;
        }
    }

    /* compiled from: SDUITripsSaveItemAttributes.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002%$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0015¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveFlightSearchAttributes;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightSearchCriteriaData;", "searchCriteria", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUIFlightSearchCriteriaData;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/trips/SDUIFlightSearchCriteriaData;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveFlightSearchAttributes;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/trips/SDUIFlightSearchCriteriaData;", "copy", "(Lcom/expedia/bookings/data/sdui/trips/SDUIFlightSearchCriteriaData;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveFlightSearchAttributes;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightSearchCriteriaData;", "getSearchCriteria", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class TripsSaveFlightSearchAttributes extends SDUITripsSaveItemAttributes {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final SDUIFlightSearchCriteriaData searchCriteria;

        /* compiled from: SDUITripsSaveItemAttributes.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveFlightSearchAttributes$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveFlightSearchAttributes;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<TripsSaveFlightSearchAttributes> serializer() {
                return C11112x7f143238.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TripsSaveFlightSearchAttributes(int i14, SDUIFlightSearchCriteriaData sDUIFlightSearchCriteriaData, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (1 != (i14 & 1)) {
                C66206d2.m207664a(i14, 1, C11112x7f143238.INSTANCE.getDescriptor());
            }
            this.searchCriteria = sDUIFlightSearchCriteriaData;
        }

        public static /* synthetic */ TripsSaveFlightSearchAttributes copy$default(TripsSaveFlightSearchAttributes tripsSaveFlightSearchAttributes, SDUIFlightSearchCriteriaData sDUIFlightSearchCriteriaData, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                sDUIFlightSearchCriteriaData = tripsSaveFlightSearchAttributes.searchCriteria;
            }
            return tripsSaveFlightSearchAttributes.copy(sDUIFlightSearchCriteriaData);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(TripsSaveFlightSearchAttributes self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUITripsSaveItemAttributes.write$Self(self, output, serialDesc);
            output.mo196976o(serialDesc, 0, SDUIFlightSearchCriteriaData$$serializer.INSTANCE, self.searchCriteria);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final SDUIFlightSearchCriteriaData getSearchCriteria() {
            return this.searchCriteria;
        }

        @NotNull
        public final TripsSaveFlightSearchAttributes copy(@NotNull SDUIFlightSearchCriteriaData searchCriteria) {
            Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
            return new TripsSaveFlightSearchAttributes(searchCriteria);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsSaveFlightSearchAttributes) && Intrinsics.m123810e(this.searchCriteria, ((TripsSaveFlightSearchAttributes) other).searchCriteria);
        }

        @NotNull
        public final SDUIFlightSearchCriteriaData getSearchCriteria() {
            return this.searchCriteria;
        }

        public int hashCode() {
            return this.searchCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsSaveFlightSearchAttributes(searchCriteria=" + this.searchCriteria + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsSaveFlightSearchAttributes(@NotNull SDUIFlightSearchCriteriaData searchCriteria) {
            super(null);
            Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
            this.searchCriteria = searchCriteria;
        }
    }

    /* compiled from: SDUITripsSaveItemAttributes.kt */
    @Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000232B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bBI\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001f\u0010 JF\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b#\u0010\u001eJ\u0010\u0010$\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u001bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b-\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b/\u0010\u001eR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b1\u0010 ¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveStayAttributes;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", "Lcom/expedia/bookings/data/sdui/SDUIDate;", "checkInDate", "checkoutDate", "", "regionId", "", "Lcom/expedia/bookings/data/sdui/trips/SDUIPropertyRoom;", "roomConfiguration", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIDate;Lcom/expedia/bookings/data/sdui/SDUIDate;Ljava/lang/String;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIDate;Lcom/expedia/bookings/data/sdui/SDUIDate;Ljava/lang/String;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveStayAttributes;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIDate;", "component2", "component3", "()Ljava/lang/String;", "component4", "()Ljava/util/List;", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIDate;Lcom/expedia/bookings/data/sdui/SDUIDate;Ljava/lang/String;Ljava/util/List;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveStayAttributes;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIDate;", "getCheckInDate", "getCheckoutDate", "Ljava/lang/String;", "getRegionId", "Ljava/util/List;", "getRoomConfiguration", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class TripsSaveStayAttributes extends SDUITripsSaveItemAttributes {
        private final SDUIDate checkInDate;
        private final SDUIDate checkoutDate;
        private final String regionId;
        private final List<SDUIPropertyRoom> roomConfiguration;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, null, new C66213f(SDUIPropertyRoom$$serializer.INSTANCE)};

        /* compiled from: SDUITripsSaveItemAttributes.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveStayAttributes$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveStayAttributes;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<TripsSaveStayAttributes> serializer() {
                return SDUITripsSaveItemAttributes$TripsSaveStayAttributes$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TripsSaveStayAttributes(int i14, SDUIDate sDUIDate, SDUIDate sDUIDate2, String str, List list, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (15 != (i14 & 15)) {
                C66206d2.m207664a(i14, 15, SDUITripsSaveItemAttributes$TripsSaveStayAttributes$$serializer.INSTANCE.getDescriptor());
            }
            this.checkInDate = sDUIDate;
            this.checkoutDate = sDUIDate2;
            this.regionId = str;
            this.roomConfiguration = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TripsSaveStayAttributes copy$default(TripsSaveStayAttributes tripsSaveStayAttributes, SDUIDate sDUIDate, SDUIDate sDUIDate2, String str, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                sDUIDate = tripsSaveStayAttributes.checkInDate;
            }
            if ((i14 & 2) != 0) {
                sDUIDate2 = tripsSaveStayAttributes.checkoutDate;
            }
            if ((i14 & 4) != 0) {
                str = tripsSaveStayAttributes.regionId;
            }
            if ((i14 & 8) != 0) {
                list = tripsSaveStayAttributes.roomConfiguration;
            }
            return tripsSaveStayAttributes.copy(sDUIDate, sDUIDate2, str, list);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(TripsSaveStayAttributes self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUITripsSaveItemAttributes.write$Self(self, output, serialDesc);
            InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
            SDUIDate$$serializer sDUIDate$$serializer = SDUIDate$$serializer.INSTANCE;
            output.mo196987z(serialDesc, 0, sDUIDate$$serializer, self.checkInDate);
            output.mo196987z(serialDesc, 1, sDUIDate$$serializer, self.checkoutDate);
            output.mo196987z(serialDesc, 2, C66302x2.f265857a, self.regionId);
            output.mo196987z(serialDesc, 3, interfaceC56343dArr[3], self.roomConfiguration);
        }

        /* renamed from: component1, reason: from getter */
        public final SDUIDate getCheckInDate() {
            return this.checkInDate;
        }

        /* renamed from: component2, reason: from getter */
        public final SDUIDate getCheckoutDate() {
            return this.checkoutDate;
        }

        /* renamed from: component3, reason: from getter */
        public final String getRegionId() {
            return this.regionId;
        }

        public final List<SDUIPropertyRoom> component4() {
            return this.roomConfiguration;
        }

        @NotNull
        public final TripsSaveStayAttributes copy(SDUIDate checkInDate, SDUIDate checkoutDate, String regionId, List<SDUIPropertyRoom> roomConfiguration) {
            return new TripsSaveStayAttributes(checkInDate, checkoutDate, regionId, roomConfiguration);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripsSaveStayAttributes)) {
                return false;
            }
            TripsSaveStayAttributes tripsSaveStayAttributes = (TripsSaveStayAttributes) other;
            return Intrinsics.m123810e(this.checkInDate, tripsSaveStayAttributes.checkInDate) && Intrinsics.m123810e(this.checkoutDate, tripsSaveStayAttributes.checkoutDate) && Intrinsics.m123810e(this.regionId, tripsSaveStayAttributes.regionId) && Intrinsics.m123810e(this.roomConfiguration, tripsSaveStayAttributes.roomConfiguration);
        }

        public final SDUIDate getCheckInDate() {
            return this.checkInDate;
        }

        public final SDUIDate getCheckoutDate() {
            return this.checkoutDate;
        }

        public final String getRegionId() {
            return this.regionId;
        }

        public final List<SDUIPropertyRoom> getRoomConfiguration() {
            return this.roomConfiguration;
        }

        public int hashCode() {
            SDUIDate sDUIDate = this.checkInDate;
            int iHashCode = (sDUIDate == null ? 0 : sDUIDate.hashCode()) * 31;
            SDUIDate sDUIDate2 = this.checkoutDate;
            int iHashCode2 = (iHashCode + (sDUIDate2 == null ? 0 : sDUIDate2.hashCode())) * 31;
            String str = this.regionId;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            List<SDUIPropertyRoom> list = this.roomConfiguration;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripsSaveStayAttributes(checkInDate=" + this.checkInDate + ", checkoutDate=" + this.checkoutDate + ", regionId=" + this.regionId + ", roomConfiguration=" + this.roomConfiguration + ")";
        }

        public TripsSaveStayAttributes(SDUIDate sDUIDate, SDUIDate sDUIDate2, String str, List<SDUIPropertyRoom> list) {
            super(null);
            this.checkInDate = sDUIDate;
            this.checkoutDate = sDUIDate2;
            this.regionId = str;
            this.roomConfiguration = list;
        }
    }

    public /* synthetic */ SDUITripsSaveItemAttributes(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
        return new C56352m("com.expedia.bookings.data.sdui.trips.SDUITripsSaveItemAttributes", Reflection.m123839c(SDUITripsSaveItemAttributes.class), new KClass[]{Reflection.m123839c(TripsSaveActivityAttributes.class), Reflection.m123839c(TripsSaveFlightSearchAttributes.class), Reflection.m123839c(TripsSaveStayAttributes.class)}, new InterfaceC56343d[]{C11111xeab2b4f.INSTANCE, C11112x7f143238.INSTANCE, SDUITripsSaveItemAttributes$TripsSaveStayAttributes$$serializer.INSTANCE}, new Annotation[0]);
    }

    private SDUITripsSaveItemAttributes() {
    }

    public /* synthetic */ SDUITripsSaveItemAttributes(int i14, C66281s2 c66281s2) {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(SDUITripsSaveItemAttributes self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
    }
}
