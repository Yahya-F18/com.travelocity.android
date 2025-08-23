package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.androidcommon.action.LobAction;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigateToFlightsSearchFormAction.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/NavigateToFlightsSearchFormAction;", "Lcom/expedia/bookings/androidcommon/action/LobAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "arrivalAirportCode", "", "destinationAirportCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getArrivalAirportCode", "()Ljava/lang/String;", "getDestinationAirportCode", "lob", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "getLob", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class NavigateToFlightsSearchFormAction implements LobAction, NavigateFromStorefrontAction {
    public static final int $stable = 0;
    private final String arrivalAirportCode;
    private final String destinationAirportCode;

    @NotNull
    private final LineOfBusiness lob;

    /* JADX WARN: Multi-variable type inference failed */
    public NavigateToFlightsSearchFormAction() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ NavigateToFlightsSearchFormAction copy$default(NavigateToFlightsSearchFormAction navigateToFlightsSearchFormAction, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = navigateToFlightsSearchFormAction.arrivalAirportCode;
        }
        if ((i14 & 2) != 0) {
            str2 = navigateToFlightsSearchFormAction.destinationAirportCode;
        }
        return navigateToFlightsSearchFormAction.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getArrivalAirportCode() {
        return this.arrivalAirportCode;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDestinationAirportCode() {
        return this.destinationAirportCode;
    }

    @NotNull
    public final NavigateToFlightsSearchFormAction copy(String arrivalAirportCode, String destinationAirportCode) {
        return new NavigateToFlightsSearchFormAction(arrivalAirportCode, destinationAirportCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigateToFlightsSearchFormAction)) {
            return false;
        }
        NavigateToFlightsSearchFormAction navigateToFlightsSearchFormAction = (NavigateToFlightsSearchFormAction) other;
        return Intrinsics.m123810e(this.arrivalAirportCode, navigateToFlightsSearchFormAction.arrivalAirportCode) && Intrinsics.m123810e(this.destinationAirportCode, navigateToFlightsSearchFormAction.destinationAirportCode);
    }

    @Override // com.expedia.bookings.androidcommon.action.LobAction, com.expedia.bookings.androidcommon.action.EGAction
    @NotNull
    public String getActionTypeId() {
        return LobAction.DefaultImpls.getActionTypeId(this);
    }

    public final String getArrivalAirportCode() {
        return this.arrivalAirportCode;
    }

    public final String getDestinationAirportCode() {
        return this.destinationAirportCode;
    }

    @Override // com.expedia.bookings.androidcommon.action.LobAction
    @NotNull
    public LineOfBusiness getLob() {
        return this.lob;
    }

    public int hashCode() {
        String str = this.arrivalAirportCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.destinationAirportCode;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NavigateToFlightsSearchFormAction(arrivalAirportCode=" + this.arrivalAirportCode + ", destinationAirportCode=" + this.destinationAirportCode + ")";
    }

    public NavigateToFlightsSearchFormAction(String str, String str2) {
        this.arrivalAirportCode = str;
        this.destinationAirportCode = str2;
        this.lob = LineOfBusiness.FLIGHTS;
    }

    public /* synthetic */ NavigateToFlightsSearchFormAction(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2);
    }
}
