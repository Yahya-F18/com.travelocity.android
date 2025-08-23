package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.androidcommon.action.LobAction;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.Room;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: NavigateToPackagesSearchFormAction.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/NavigateToPackagesSearchFormAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "Lcom/expedia/bookings/androidcommon/action/LobAction;", "checkIn", "Lorg/joda/time/LocalDate;", "checkOut", ShareLogConstants.ROOMS, "", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/Room;", "<init>", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/util/List;)V", "getCheckIn", "()Lorg/joda/time/LocalDate;", "getCheckOut", "getRooms", "()Ljava/util/List;", "lob", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "getLob", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class NavigateToPackagesSearchFormAction implements NavigateFromStorefrontAction, LobAction {
    public static final int $stable = 8;
    private final LocalDate checkIn;
    private final LocalDate checkOut;

    @NotNull
    private final LineOfBusiness lob;

    @NotNull
    private final List<Room> rooms;

    public NavigateToPackagesSearchFormAction() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NavigateToPackagesSearchFormAction copy$default(NavigateToPackagesSearchFormAction navigateToPackagesSearchFormAction, LocalDate localDate, LocalDate localDate2, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            localDate = navigateToPackagesSearchFormAction.checkIn;
        }
        if ((i14 & 2) != 0) {
            localDate2 = navigateToPackagesSearchFormAction.checkOut;
        }
        if ((i14 & 4) != 0) {
            list = navigateToPackagesSearchFormAction.rooms;
        }
        return navigateToPackagesSearchFormAction.copy(localDate, localDate2, list);
    }

    /* renamed from: component1, reason: from getter */
    public final LocalDate getCheckIn() {
        return this.checkIn;
    }

    /* renamed from: component2, reason: from getter */
    public final LocalDate getCheckOut() {
        return this.checkOut;
    }

    @NotNull
    public final List<Room> component3() {
        return this.rooms;
    }

    @NotNull
    public final NavigateToPackagesSearchFormAction copy(LocalDate checkIn, LocalDate checkOut, @NotNull List<Room> rooms) {
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        return new NavigateToPackagesSearchFormAction(checkIn, checkOut, rooms);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigateToPackagesSearchFormAction)) {
            return false;
        }
        NavigateToPackagesSearchFormAction navigateToPackagesSearchFormAction = (NavigateToPackagesSearchFormAction) other;
        return Intrinsics.m123810e(this.checkIn, navigateToPackagesSearchFormAction.checkIn) && Intrinsics.m123810e(this.checkOut, navigateToPackagesSearchFormAction.checkOut) && Intrinsics.m123810e(this.rooms, navigateToPackagesSearchFormAction.rooms);
    }

    @Override // com.expedia.bookings.androidcommon.action.LobAction, com.expedia.bookings.androidcommon.action.EGAction
    @NotNull
    public String getActionTypeId() {
        return LobAction.DefaultImpls.getActionTypeId(this);
    }

    public final LocalDate getCheckIn() {
        return this.checkIn;
    }

    public final LocalDate getCheckOut() {
        return this.checkOut;
    }

    @Override // com.expedia.bookings.androidcommon.action.LobAction
    @NotNull
    public LineOfBusiness getLob() {
        return this.lob;
    }

    @NotNull
    public final List<Room> getRooms() {
        return this.rooms;
    }

    public int hashCode() {
        LocalDate localDate = this.checkIn;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        LocalDate localDate2 = this.checkOut;
        return ((iHashCode + (localDate2 != null ? localDate2.hashCode() : 0)) * 31) + this.rooms.hashCode();
    }

    @NotNull
    public String toString() {
        return "NavigateToPackagesSearchFormAction(checkIn=" + this.checkIn + ", checkOut=" + this.checkOut + ", rooms=" + this.rooms + ")";
    }

    public NavigateToPackagesSearchFormAction(LocalDate localDate, LocalDate localDate2, @NotNull List<Room> rooms) {
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        this.checkIn = localDate;
        this.checkOut = localDate2;
        this.rooms = rooms;
        this.lob = LineOfBusiness.PACKAGES;
    }

    public /* synthetic */ NavigateToPackagesSearchFormAction(LocalDate localDate, LocalDate localDate2, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : localDate, (i14 & 2) != 0 ? null : localDate2, (i14 & 4) != 0 ? C41063f.m123527n() : list);
    }
}
