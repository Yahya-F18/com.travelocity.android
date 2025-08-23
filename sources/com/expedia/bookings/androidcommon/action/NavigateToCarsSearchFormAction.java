package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.androidcommon.action.LobAction;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: NavigateToCarsSearchFormAction.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/NavigateToCarsSearchFormAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "Lcom/expedia/bookings/androidcommon/action/LobAction;", "pickUpDate", "Lorg/joda/time/LocalDate;", "<init>", "(Lorg/joda/time/LocalDate;)V", "getPickUpDate", "()Lorg/joda/time/LocalDate;", "lob", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "getLob", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class NavigateToCarsSearchFormAction implements NavigateFromStorefrontAction, LobAction {
    public static final int $stable = 8;

    @NotNull
    private final LineOfBusiness lob;
    private final LocalDate pickUpDate;

    /* JADX WARN: Multi-variable type inference failed */
    public NavigateToCarsSearchFormAction() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ NavigateToCarsSearchFormAction copy$default(NavigateToCarsSearchFormAction navigateToCarsSearchFormAction, LocalDate localDate, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            localDate = navigateToCarsSearchFormAction.pickUpDate;
        }
        return navigateToCarsSearchFormAction.copy(localDate);
    }

    /* renamed from: component1, reason: from getter */
    public final LocalDate getPickUpDate() {
        return this.pickUpDate;
    }

    @NotNull
    public final NavigateToCarsSearchFormAction copy(LocalDate pickUpDate) {
        return new NavigateToCarsSearchFormAction(pickUpDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NavigateToCarsSearchFormAction) && Intrinsics.m123810e(this.pickUpDate, ((NavigateToCarsSearchFormAction) other).pickUpDate);
    }

    @Override // com.expedia.bookings.androidcommon.action.LobAction, com.expedia.bookings.androidcommon.action.EGAction
    @NotNull
    public String getActionTypeId() {
        return LobAction.DefaultImpls.getActionTypeId(this);
    }

    @Override // com.expedia.bookings.androidcommon.action.LobAction
    @NotNull
    public LineOfBusiness getLob() {
        return this.lob;
    }

    public final LocalDate getPickUpDate() {
        return this.pickUpDate;
    }

    public int hashCode() {
        LocalDate localDate = this.pickUpDate;
        if (localDate == null) {
            return 0;
        }
        return localDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "NavigateToCarsSearchFormAction(pickUpDate=" + this.pickUpDate + ")";
    }

    public NavigateToCarsSearchFormAction(LocalDate localDate) {
        this.pickUpDate = localDate;
        this.lob = LineOfBusiness.CARS;
    }

    public /* synthetic */ NavigateToCarsSearchFormAction(LocalDate localDate, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : localDate);
    }
}
