package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITripsActionListItem.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionListItem;", "", "primary", "", "secondaries", "", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "action", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$NavigateToViewAction;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIIcon;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$NavigateToViewAction;)V", "getPrimary", "()Ljava/lang/String;", "getSecondaries", "()Ljava/util/List;", "getIcon", "()Lcom/expedia/bookings/data/sdui/SDUIIcon;", "getAction", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$NavigateToViewAction;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsActionListItem {

    @NotNull
    private final SDUITripsAction.NavigateToViewAction action;
    private final SDUIIcon icon;

    @NotNull
    private final String primary;

    @NotNull
    private final List<String> secondaries;

    public SDUITripsActionListItem(@NotNull String primary, @NotNull List<String> secondaries, SDUIIcon sDUIIcon, @NotNull SDUITripsAction.NavigateToViewAction action) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(action, "action");
        this.primary = primary;
        this.secondaries = secondaries;
        this.icon = sDUIIcon;
        this.action = action;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUITripsActionListItem copy$default(SDUITripsActionListItem sDUITripsActionListItem, String str, List list, SDUIIcon sDUIIcon, SDUITripsAction.NavigateToViewAction navigateToViewAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsActionListItem.primary;
        }
        if ((i14 & 2) != 0) {
            list = sDUITripsActionListItem.secondaries;
        }
        if ((i14 & 4) != 0) {
            sDUIIcon = sDUITripsActionListItem.icon;
        }
        if ((i14 & 8) != 0) {
            navigateToViewAction = sDUITripsActionListItem.action;
        }
        return sDUITripsActionListItem.copy(str, list, sDUIIcon, navigateToViewAction);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    public final List<String> component2() {
        return this.secondaries;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUIIcon getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final SDUITripsAction.NavigateToViewAction getAction() {
        return this.action;
    }

    @NotNull
    public final SDUITripsActionListItem copy(@NotNull String primary, @NotNull List<String> secondaries, SDUIIcon icon, @NotNull SDUITripsAction.NavigateToViewAction action) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(action, "action");
        return new SDUITripsActionListItem(primary, secondaries, icon, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsActionListItem)) {
            return false;
        }
        SDUITripsActionListItem sDUITripsActionListItem = (SDUITripsActionListItem) other;
        return Intrinsics.m123810e(this.primary, sDUITripsActionListItem.primary) && Intrinsics.m123810e(this.secondaries, sDUITripsActionListItem.secondaries) && Intrinsics.m123810e(this.icon, sDUITripsActionListItem.icon) && Intrinsics.m123810e(this.action, sDUITripsActionListItem.action);
    }

    @NotNull
    public final SDUITripsAction.NavigateToViewAction getAction() {
        return this.action;
    }

    public final SDUIIcon getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    public final List<String> getSecondaries() {
        return this.secondaries;
    }

    public int hashCode() {
        int iHashCode = ((this.primary.hashCode() * 31) + this.secondaries.hashCode()) * 31;
        SDUIIcon sDUIIcon = this.icon;
        return ((iHashCode + (sDUIIcon == null ? 0 : sDUIIcon.hashCode())) * 31) + this.action.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUITripsActionListItem(primary=" + this.primary + ", secondaries=" + this.secondaries + ", icon=" + this.icon + ", action=" + this.action + ")";
    }
}
