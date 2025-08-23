package com.expedia.bookings.sdui.fullscreendialog;

import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFullScreenDialogButton.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogButton;", "", "primary", "", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "action", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;)V", "getPrimary", "()Ljava/lang/String;", "getIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getAction", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsFullScreenDialogButton {
    public static final int $stable = 8;
    private final SDUITripsAction action;
    private final DrawableResource.ResIdHolder icon;
    private final String primary;

    public TripsFullScreenDialogButton(String str, DrawableResource.ResIdHolder resIdHolder, SDUITripsAction sDUITripsAction) {
        this.primary = str;
        this.icon = resIdHolder;
        this.action = sDUITripsAction;
    }

    public static /* synthetic */ TripsFullScreenDialogButton copy$default(TripsFullScreenDialogButton tripsFullScreenDialogButton, String str, DrawableResource.ResIdHolder resIdHolder, SDUITripsAction sDUITripsAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsFullScreenDialogButton.primary;
        }
        if ((i14 & 2) != 0) {
            resIdHolder = tripsFullScreenDialogButton.icon;
        }
        if ((i14 & 4) != 0) {
            sDUITripsAction = tripsFullScreenDialogButton.action;
        }
        return tripsFullScreenDialogButton.copy(str, resIdHolder, sDUITripsAction);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: component2, reason: from getter */
    public final DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUITripsAction getAction() {
        return this.action;
    }

    @NotNull
    public final TripsFullScreenDialogButton copy(String primary, DrawableResource.ResIdHolder icon, SDUITripsAction action) {
        return new TripsFullScreenDialogButton(primary, icon, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsFullScreenDialogButton)) {
            return false;
        }
        TripsFullScreenDialogButton tripsFullScreenDialogButton = (TripsFullScreenDialogButton) other;
        return Intrinsics.m123810e(this.primary, tripsFullScreenDialogButton.primary) && Intrinsics.m123810e(this.icon, tripsFullScreenDialogButton.icon) && Intrinsics.m123810e(this.action, tripsFullScreenDialogButton.action);
    }

    public final SDUITripsAction getAction() {
        return this.action;
    }

    public final DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    public final String getPrimary() {
        return this.primary;
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DrawableResource.ResIdHolder resIdHolder = this.icon;
        int iHashCode2 = (iHashCode + (resIdHolder == null ? 0 : resIdHolder.hashCode())) * 31;
        SDUITripsAction sDUITripsAction = this.action;
        return iHashCode2 + (sDUITripsAction != null ? sDUITripsAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsFullScreenDialogButton(primary=" + this.primary + ", icon=" + this.icon + ", action=" + this.action + ")";
    }
}
