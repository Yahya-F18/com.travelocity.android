package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalytics$$serializer;
import com.expedia.bookings.data.sdui.SDUILineOfBusinessDomain;
import com.expedia.cars.utils.CarConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.cr3;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66234j0;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUITripsDialogButtonAction.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0002BABK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010Bg\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0015J'\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b%\u0010$J\u0012\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b&\u0010$J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b)\u0010*Jb\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b-\u0010$J\u0010\u0010.\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00103\u001a\u0002022\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b3\u00104R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00107\u001a\u0004\b8\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b:\u0010$R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b;\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u00109\u001a\u0004\b<\u0010$R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010=\u001a\u0004\b>\u0010(R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010?\u001a\u0004\b@\u0010*¨\u0006C"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIUnsaveTripItemAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "Lcom/expedia/bookings/data/sdui/SDUILineOfBusinessDomain;", CarConstants.KEY_LINE_OF_BUSINESS, "", "tripItemId", "tripViewId", "filter", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignal;", "emitSignals", "Lmd0/cr3;", "tripEntity", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/data/sdui/SDUILineOfBusinessDomain;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lmd0/cr3;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/data/sdui/SDUILineOfBusinessDomain;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lmd0/cr3;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUIUnsaveTripItemAction;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component2", "()Lcom/expedia/bookings/data/sdui/SDUILineOfBusinessDomain;", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "()Ljava/util/List;", "component7", "()Lmd0/cr3;", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/data/sdui/SDUILineOfBusinessDomain;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lmd0/cr3;)Lcom/expedia/bookings/data/sdui/trips/SDUIUnsaveTripItemAction;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getAnalytics", "Lcom/expedia/bookings/data/sdui/SDUILineOfBusinessDomain;", "getLineOfBusiness", "Ljava/lang/String;", "getTripItemId", "getTripViewId", "getFilter", "Ljava/util/List;", "getEmitSignals", "Lmd0/cr3;", "getTripEntity", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIUnsaveTripItemAction extends SDUITripsDialogButtonAction {

    @NotNull
    private final SDUIAnalytics analytics;

    @NotNull
    private final List<SDUITripsEmitSignal> emitSignals;
    private final String filter;

    @NotNull
    private final SDUILineOfBusinessDomain lineOfBusiness;

    @NotNull
    private final cr3 tripEntity;
    private final String tripItemId;
    private final String tripViewId;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, SDUILineOfBusinessDomain.INSTANCE.serializer(), null, null, null, new C66213f(SDUITripsEmitSignal$$serializer.INSTANCE), C66234j0.m207739b("com.bex.graphqlmodels.type.TripEntity", cr3.values())};

    /* compiled from: SDUITripsDialogButtonAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIUnsaveTripItemAction$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUIUnsaveTripItemAction;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIUnsaveTripItemAction> serializer() {
            return SDUIUnsaveTripItemAction$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SDUIUnsaveTripItemAction(int i14, SDUIAnalytics sDUIAnalytics, SDUILineOfBusinessDomain sDUILineOfBusinessDomain, String str, String str2, String str3, List list, cr3 cr3Var, C66281s2 c66281s2) {
        super(i14, c66281s2);
        if (127 != (i14 & 127)) {
            C66206d2.m207664a(i14, 127, SDUIUnsaveTripItemAction$$serializer.INSTANCE.getDescriptor());
        }
        this.analytics = sDUIAnalytics;
        this.lineOfBusiness = sDUILineOfBusinessDomain;
        this.tripItemId = str;
        this.tripViewId = str2;
        this.filter = str3;
        this.emitSignals = list;
        this.tripEntity = cr3Var;
    }

    public static /* synthetic */ SDUIUnsaveTripItemAction copy$default(SDUIUnsaveTripItemAction sDUIUnsaveTripItemAction, SDUIAnalytics sDUIAnalytics, SDUILineOfBusinessDomain sDUILineOfBusinessDomain, String str, String str2, String str3, List list, cr3 cr3Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIAnalytics = sDUIUnsaveTripItemAction.analytics;
        }
        if ((i14 & 2) != 0) {
            sDUILineOfBusinessDomain = sDUIUnsaveTripItemAction.lineOfBusiness;
        }
        if ((i14 & 4) != 0) {
            str = sDUIUnsaveTripItemAction.tripItemId;
        }
        if ((i14 & 8) != 0) {
            str2 = sDUIUnsaveTripItemAction.tripViewId;
        }
        if ((i14 & 16) != 0) {
            str3 = sDUIUnsaveTripItemAction.filter;
        }
        if ((i14 & 32) != 0) {
            list = sDUIUnsaveTripItemAction.emitSignals;
        }
        if ((i14 & 64) != 0) {
            cr3Var = sDUIUnsaveTripItemAction.tripEntity;
        }
        List list2 = list;
        cr3 cr3Var2 = cr3Var;
        String str4 = str3;
        String str5 = str;
        return sDUIUnsaveTripItemAction.copy(sDUIAnalytics, sDUILineOfBusinessDomain, str5, str2, str4, list2, cr3Var2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIUnsaveTripItemAction self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        SDUITripsDialogButtonAction.write$Self(self, output, serialDesc);
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196976o(serialDesc, 0, SDUIAnalytics$$serializer.INSTANCE, self.getAnalytics());
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.lineOfBusiness);
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 2, c66302x2, self.tripItemId);
        output.mo196987z(serialDesc, 3, c66302x2, self.tripViewId);
        output.mo196987z(serialDesc, 4, c66302x2, self.filter);
        output.mo196976o(serialDesc, 5, interfaceC56343dArr[5], self.emitSignals);
        output.mo196976o(serialDesc, 6, interfaceC56343dArr[6], self.tripEntity);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SDUILineOfBusinessDomain getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    /* renamed from: component5, reason: from getter */
    public final String getFilter() {
        return this.filter;
    }

    @NotNull
    public final List<SDUITripsEmitSignal> component6() {
        return this.emitSignals;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final cr3 getTripEntity() {
        return this.tripEntity;
    }

    @NotNull
    public final SDUIUnsaveTripItemAction copy(@NotNull SDUIAnalytics analytics, @NotNull SDUILineOfBusinessDomain lineOfBusiness, String tripItemId, String tripViewId, String filter, @NotNull List<SDUITripsEmitSignal> emitSignals, @NotNull cr3 tripEntity) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(emitSignals, "emitSignals");
        Intrinsics.checkNotNullParameter(tripEntity, "tripEntity");
        return new SDUIUnsaveTripItemAction(analytics, lineOfBusiness, tripItemId, tripViewId, filter, emitSignals, tripEntity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIUnsaveTripItemAction)) {
            return false;
        }
        SDUIUnsaveTripItemAction sDUIUnsaveTripItemAction = (SDUIUnsaveTripItemAction) other;
        return Intrinsics.m123810e(this.analytics, sDUIUnsaveTripItemAction.analytics) && this.lineOfBusiness == sDUIUnsaveTripItemAction.lineOfBusiness && Intrinsics.m123810e(this.tripItemId, sDUIUnsaveTripItemAction.tripItemId) && Intrinsics.m123810e(this.tripViewId, sDUIUnsaveTripItemAction.tripViewId) && Intrinsics.m123810e(this.filter, sDUIUnsaveTripItemAction.filter) && Intrinsics.m123810e(this.emitSignals, sDUIUnsaveTripItemAction.emitSignals) && this.tripEntity == sDUIUnsaveTripItemAction.tripEntity;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsDialogButtonAction
    @NotNull
    public SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<SDUITripsEmitSignal> getEmitSignals() {
        return this.emitSignals;
    }

    public final String getFilter() {
        return this.filter;
    }

    @NotNull
    public final SDUILineOfBusinessDomain getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    public final cr3 getTripEntity() {
        return this.tripEntity;
    }

    public final String getTripItemId() {
        return this.tripItemId;
    }

    public final String getTripViewId() {
        return this.tripViewId;
    }

    public int hashCode() {
        int iHashCode = ((this.analytics.hashCode() * 31) + this.lineOfBusiness.hashCode()) * 31;
        String str = this.tripItemId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tripViewId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.filter;
        return ((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.emitSignals.hashCode()) * 31) + this.tripEntity.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUIUnsaveTripItemAction(analytics=" + this.analytics + ", lineOfBusiness=" + this.lineOfBusiness + ", tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ", filter=" + this.filter + ", emitSignals=" + this.emitSignals + ", tripEntity=" + this.tripEntity + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDUIUnsaveTripItemAction(@NotNull SDUIAnalytics analytics, @NotNull SDUILineOfBusinessDomain lineOfBusiness, String str, String str2, String str3, @NotNull List<SDUITripsEmitSignal> emitSignals, @NotNull cr3 tripEntity) {
        super(null);
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(emitSignals, "emitSignals");
        Intrinsics.checkNotNullParameter(tripEntity, "tripEntity");
        this.analytics = analytics;
        this.lineOfBusiness = lineOfBusiness;
        this.tripItemId = str;
        this.tripViewId = str2;
        this.filter = str3;
        this.emitSignals = emitSignals;
        this.tripEntity = tripEntity;
    }
}
