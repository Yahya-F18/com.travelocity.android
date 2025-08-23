package com.expedia.bookings.sdui.dialog;

import com.expedia.bookings.data.sdui.SDUILineOfBusinessDomain;
import com.expedia.bookings.data.sdui.trips.SDUITripsEmitSignal;
import com.expedia.cars.utils.CarConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.cr3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDialogButtonAction.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018JT\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0012J\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b(\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b)\u0010\u0012R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010\u0016R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010\u0018¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/UnsaveTripItemAction;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;", "Lcom/expedia/bookings/data/sdui/SDUILineOfBusinessDomain;", CarConstants.KEY_LINE_OF_BUSINESS, "", "tripViewId", "tripItemId", "filter", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignal;", "emitSignals", "Lmd0/cr3;", "tripEntity", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUILineOfBusinessDomain;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lmd0/cr3;)V", "component1", "()Lcom/expedia/bookings/data/sdui/SDUILineOfBusinessDomain;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Ljava/util/List;", "component6", "()Lmd0/cr3;", "copy", "(Lcom/expedia/bookings/data/sdui/SDUILineOfBusinessDomain;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lmd0/cr3;)Lcom/expedia/bookings/sdui/dialog/UnsaveTripItemAction;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUILineOfBusinessDomain;", "getLineOfBusiness", "Ljava/lang/String;", "getTripViewId", "getTripItemId", "getFilter", "Ljava/util/List;", "getEmitSignals", "Lmd0/cr3;", "getTripEntity", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UnsaveTripItemAction extends TripsDialogButtonAction {
    public static final int $stable = 8;

    @NotNull
    private final List<SDUITripsEmitSignal> emitSignals;
    private final String filter;

    @NotNull
    private final SDUILineOfBusinessDomain lineOfBusiness;

    @NotNull
    private final cr3 tripEntity;

    @NotNull
    private final String tripItemId;

    @NotNull
    private final String tripViewId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnsaveTripItemAction(@NotNull SDUILineOfBusinessDomain lineOfBusiness, @NotNull String tripViewId, @NotNull String tripItemId, String str, @NotNull List<SDUITripsEmitSignal> emitSignals, @NotNull cr3 tripEntity) {
        super(null);
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(emitSignals, "emitSignals");
        Intrinsics.checkNotNullParameter(tripEntity, "tripEntity");
        this.lineOfBusiness = lineOfBusiness;
        this.tripViewId = tripViewId;
        this.tripItemId = tripItemId;
        this.filter = str;
        this.emitSignals = emitSignals;
        this.tripEntity = tripEntity;
    }

    public static /* synthetic */ UnsaveTripItemAction copy$default(UnsaveTripItemAction unsaveTripItemAction, SDUILineOfBusinessDomain sDUILineOfBusinessDomain, String str, String str2, String str3, List list, cr3 cr3Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUILineOfBusinessDomain = unsaveTripItemAction.lineOfBusiness;
        }
        if ((i14 & 2) != 0) {
            str = unsaveTripItemAction.tripViewId;
        }
        if ((i14 & 4) != 0) {
            str2 = unsaveTripItemAction.tripItemId;
        }
        if ((i14 & 8) != 0) {
            str3 = unsaveTripItemAction.filter;
        }
        if ((i14 & 16) != 0) {
            list = unsaveTripItemAction.emitSignals;
        }
        if ((i14 & 32) != 0) {
            cr3Var = unsaveTripItemAction.tripEntity;
        }
        List list2 = list;
        cr3 cr3Var2 = cr3Var;
        return unsaveTripItemAction.copy(sDUILineOfBusinessDomain, str, str2, str3, list2, cr3Var2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUILineOfBusinessDomain getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getFilter() {
        return this.filter;
    }

    @NotNull
    public final List<SDUITripsEmitSignal> component5() {
        return this.emitSignals;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final cr3 getTripEntity() {
        return this.tripEntity;
    }

    @NotNull
    public final UnsaveTripItemAction copy(@NotNull SDUILineOfBusinessDomain lineOfBusiness, @NotNull String tripViewId, @NotNull String tripItemId, String filter, @NotNull List<SDUITripsEmitSignal> emitSignals, @NotNull cr3 tripEntity) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(emitSignals, "emitSignals");
        Intrinsics.checkNotNullParameter(tripEntity, "tripEntity");
        return new UnsaveTripItemAction(lineOfBusiness, tripViewId, tripItemId, filter, emitSignals, tripEntity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnsaveTripItemAction)) {
            return false;
        }
        UnsaveTripItemAction unsaveTripItemAction = (UnsaveTripItemAction) other;
        return this.lineOfBusiness == unsaveTripItemAction.lineOfBusiness && Intrinsics.m123810e(this.tripViewId, unsaveTripItemAction.tripViewId) && Intrinsics.m123810e(this.tripItemId, unsaveTripItemAction.tripItemId) && Intrinsics.m123810e(this.filter, unsaveTripItemAction.filter) && Intrinsics.m123810e(this.emitSignals, unsaveTripItemAction.emitSignals) && this.tripEntity == unsaveTripItemAction.tripEntity;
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

    @NotNull
    public final String getTripItemId() {
        return this.tripItemId;
    }

    @NotNull
    public final String getTripViewId() {
        return this.tripViewId;
    }

    public int hashCode() {
        int iHashCode = ((((this.lineOfBusiness.hashCode() * 31) + this.tripViewId.hashCode()) * 31) + this.tripItemId.hashCode()) * 31;
        String str = this.filter;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.emitSignals.hashCode()) * 31) + this.tripEntity.hashCode();
    }

    @NotNull
    public String toString() {
        return "UnsaveTripItemAction(lineOfBusiness=" + this.lineOfBusiness + ", tripViewId=" + this.tripViewId + ", tripItemId=" + this.tripItemId + ", filter=" + this.filter + ", emitSignals=" + this.emitSignals + ", tripEntity=" + this.tripEntity + ")";
    }
}
