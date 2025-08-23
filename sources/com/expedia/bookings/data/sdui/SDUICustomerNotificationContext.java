package com.expedia.bookings.data.sdui;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUICustomerNotificationContext.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000254BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\u000b\u0010\fBc\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001cJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010\u001fJ`\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0005HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u001cJ\u0010\u0010&\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010,\u001a\u0004\b.\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b1\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b2\u0010\u001cR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b3\u0010\u001f¨\u00066"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;", "", "", "itinNumber", "regionId", "", "regionIds", "tripId", "tripItemId", "Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteria;", "journeyCriteria", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getItinNumber", "getRegionId", "Ljava/util/List;", "getRegionIds", "getTripId", "getTripItemId", "getJourneyCriteria", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUICustomerNotificationContext {
    private final String itinNumber;

    @NotNull
    private final List<SDUIJourneyCriteria> journeyCriteria;
    private final String regionId;

    @NotNull
    private final List<String> regionIds;
    private final String tripId;
    private final String tripItemId;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, new C66213f(C66302x2.f265857a), null, null, new C66213f(SDUIJourneyCriteria$$serializer.INSTANCE)};

    /* compiled from: SDUICustomerNotificationContext.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUICustomerNotificationContext> serializer() {
            return SDUICustomerNotificationContext$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUICustomerNotificationContext(int i14, String str, String str2, List list, String str3, String str4, List list2, C66281s2 c66281s2) {
        if (63 != (i14 & 63)) {
            C66206d2.m207664a(i14, 63, SDUICustomerNotificationContext$$serializer.INSTANCE.getDescriptor());
        }
        this.itinNumber = str;
        this.regionId = str2;
        this.regionIds = list;
        this.tripId = str3;
        this.tripItemId = str4;
        this.journeyCriteria = list2;
    }

    public static /* synthetic */ SDUICustomerNotificationContext copy$default(SDUICustomerNotificationContext sDUICustomerNotificationContext, String str, String str2, List list, String str3, String str4, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUICustomerNotificationContext.itinNumber;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUICustomerNotificationContext.regionId;
        }
        if ((i14 & 4) != 0) {
            list = sDUICustomerNotificationContext.regionIds;
        }
        if ((i14 & 8) != 0) {
            str3 = sDUICustomerNotificationContext.tripId;
        }
        if ((i14 & 16) != 0) {
            str4 = sDUICustomerNotificationContext.tripItemId;
        }
        if ((i14 & 32) != 0) {
            list2 = sDUICustomerNotificationContext.journeyCriteria;
        }
        String str5 = str4;
        List list3 = list2;
        return sDUICustomerNotificationContext.copy(str, str2, list, str3, str5, list3);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUICustomerNotificationContext self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 0, c66302x2, self.itinNumber);
        output.mo196987z(serialDesc, 1, c66302x2, self.regionId);
        output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.regionIds);
        output.mo196987z(serialDesc, 3, c66302x2, self.tripId);
        output.mo196987z(serialDesc, 4, c66302x2, self.tripItemId);
        output.mo196976o(serialDesc, 5, interfaceC56343dArr[5], self.journeyCriteria);
    }

    /* renamed from: component1, reason: from getter */
    public final String getItinNumber() {
        return this.itinNumber;
    }

    /* renamed from: component2, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final List<String> component3() {
        return this.regionIds;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    @NotNull
    public final List<SDUIJourneyCriteria> component6() {
        return this.journeyCriteria;
    }

    @NotNull
    public final SDUICustomerNotificationContext copy(String itinNumber, String regionId, @NotNull List<String> regionIds, String tripId, String tripItemId, @NotNull List<SDUIJourneyCriteria> journeyCriteria) {
        Intrinsics.checkNotNullParameter(regionIds, "regionIds");
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        return new SDUICustomerNotificationContext(itinNumber, regionId, regionIds, tripId, tripItemId, journeyCriteria);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUICustomerNotificationContext)) {
            return false;
        }
        SDUICustomerNotificationContext sDUICustomerNotificationContext = (SDUICustomerNotificationContext) other;
        return Intrinsics.m123810e(this.itinNumber, sDUICustomerNotificationContext.itinNumber) && Intrinsics.m123810e(this.regionId, sDUICustomerNotificationContext.regionId) && Intrinsics.m123810e(this.regionIds, sDUICustomerNotificationContext.regionIds) && Intrinsics.m123810e(this.tripId, sDUICustomerNotificationContext.tripId) && Intrinsics.m123810e(this.tripItemId, sDUICustomerNotificationContext.tripItemId) && Intrinsics.m123810e(this.journeyCriteria, sDUICustomerNotificationContext.journeyCriteria);
    }

    public final String getItinNumber() {
        return this.itinNumber;
    }

    @NotNull
    public final List<SDUIJourneyCriteria> getJourneyCriteria() {
        return this.journeyCriteria;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final List<String> getRegionIds() {
        return this.regionIds;
    }

    public final String getTripId() {
        return this.tripId;
    }

    public final String getTripItemId() {
        return this.tripItemId;
    }

    public int hashCode() {
        String str = this.itinNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.regionId;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.regionIds.hashCode()) * 31;
        String str3 = this.tripId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tripItemId;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.journeyCriteria.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUICustomerNotificationContext(itinNumber=" + this.itinNumber + ", regionId=" + this.regionId + ", regionIds=" + this.regionIds + ", tripId=" + this.tripId + ", tripItemId=" + this.tripItemId + ", journeyCriteria=" + this.journeyCriteria + ")";
    }

    public SDUICustomerNotificationContext(String str, String str2, @NotNull List<String> regionIds, String str3, String str4, @NotNull List<SDUIJourneyCriteria> journeyCriteria) {
        Intrinsics.checkNotNullParameter(regionIds, "regionIds");
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        this.itinNumber = str;
        this.regionId = str2;
        this.regionIds = regionIds;
        this.tripId = str3;
        this.tripItemId = str4;
        this.journeyCriteria = journeyCriteria;
    }
}
