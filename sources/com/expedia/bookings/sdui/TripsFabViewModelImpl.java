package com.expedia.bookings.sdui;

import android.view.View;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.data.DrawableResource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.yd1;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFabViewModel.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018JH\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0014J\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#J \u0010(\u001a\u00020'2\u000e\u0010&\u001a\n %*\u0004\u0018\u00010$0$H\u0096\u0001¢\u0006\u0004\b(\u0010)R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b+\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010,R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b2\u0010\u0018¨\u00063"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsFabViewModelImpl;", "Lcom/expedia/bookings/sdui/TripsFabViewModel;", "Landroid/view/View$OnClickListener;", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/sdui/EGClickListener;", "clickListener", "", "primary", "Lmd0/yd1;", "floatingButtonType", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "tripsAction", "<init>", "(Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/sdui/EGClickListener;Ljava/lang/String;Lmd0/yd1;Lcom/expedia/bookings/androidcommon/navigation/TripsAction;)V", "component2", "()Lcom/expedia/bookings/sdui/EGClickListener;", "component1", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "component3", "()Ljava/lang/String;", "component4", "()Lmd0/yd1;", "component5", "()Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "copy", "(Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/sdui/EGClickListener;Ljava/lang/String;Lmd0/yd1;Lcom/expedia/bookings/androidcommon/navigation/TripsAction;)Lcom/expedia/bookings/sdui/TripsFabViewModelImpl;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/view/View;", "kotlin.jvm.PlatformType", "p0", "", "onClick", "(Landroid/view/View;)V", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getIcon", "Lcom/expedia/bookings/sdui/EGClickListener;", "Ljava/lang/String;", "getPrimary", "Lmd0/yd1;", "getFloatingButtonType", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "getTripsAction", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsFabViewModelImpl implements TripsFabViewModel, View.OnClickListener {
    public static final int $stable = 8;

    @NotNull
    private final EGClickListener clickListener;
    private final yd1 floatingButtonType;
    private final DrawableResource.ResIdHolder icon;

    @NotNull
    private final String primary;
    private final TripsAction tripsAction;

    public TripsFabViewModelImpl(DrawableResource.ResIdHolder resIdHolder, @NotNull EGClickListener clickListener, @NotNull String primary, yd1 yd1Var, TripsAction tripsAction) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(primary, "primary");
        this.icon = resIdHolder;
        this.clickListener = clickListener;
        this.primary = primary;
        this.floatingButtonType = yd1Var;
        this.tripsAction = tripsAction;
    }

    /* renamed from: component2, reason: from getter */
    private final EGClickListener getClickListener() {
        return this.clickListener;
    }

    public static /* synthetic */ TripsFabViewModelImpl copy$default(TripsFabViewModelImpl tripsFabViewModelImpl, DrawableResource.ResIdHolder resIdHolder, EGClickListener eGClickListener, String str, yd1 yd1Var, TripsAction tripsAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            resIdHolder = tripsFabViewModelImpl.icon;
        }
        if ((i14 & 2) != 0) {
            eGClickListener = tripsFabViewModelImpl.clickListener;
        }
        if ((i14 & 4) != 0) {
            str = tripsFabViewModelImpl.primary;
        }
        if ((i14 & 8) != 0) {
            yd1Var = tripsFabViewModelImpl.floatingButtonType;
        }
        if ((i14 & 16) != 0) {
            tripsAction = tripsFabViewModelImpl.tripsAction;
        }
        TripsAction tripsAction2 = tripsAction;
        String str2 = str;
        return tripsFabViewModelImpl.copy(resIdHolder, eGClickListener, str2, yd1Var, tripsAction2);
    }

    /* renamed from: component1, reason: from getter */
    public final DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: component4, reason: from getter */
    public final yd1 getFloatingButtonType() {
        return this.floatingButtonType;
    }

    /* renamed from: component5, reason: from getter */
    public final TripsAction getTripsAction() {
        return this.tripsAction;
    }

    @NotNull
    public final TripsFabViewModelImpl copy(DrawableResource.ResIdHolder icon, @NotNull EGClickListener clickListener, @NotNull String primary, yd1 floatingButtonType, TripsAction tripsAction) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(primary, "primary");
        return new TripsFabViewModelImpl(icon, clickListener, primary, floatingButtonType, tripsAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsFabViewModelImpl)) {
            return false;
        }
        TripsFabViewModelImpl tripsFabViewModelImpl = (TripsFabViewModelImpl) other;
        return Intrinsics.m123810e(this.icon, tripsFabViewModelImpl.icon) && Intrinsics.m123810e(this.clickListener, tripsFabViewModelImpl.clickListener) && Intrinsics.m123810e(this.primary, tripsFabViewModelImpl.primary) && this.floatingButtonType == tripsFabViewModelImpl.floatingButtonType && Intrinsics.m123810e(this.tripsAction, tripsFabViewModelImpl.tripsAction);
    }

    @Override // com.expedia.bookings.sdui.TripsFabViewModel
    public yd1 getFloatingButtonType() {
        return this.floatingButtonType;
    }

    @Override // com.expedia.bookings.sdui.TripsFabViewModel
    public DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    @Override // com.expedia.bookings.sdui.TripsFabViewModel
    @NotNull
    public String getPrimary() {
        return this.primary;
    }

    @Override // com.expedia.bookings.sdui.TripsFabViewModel
    public TripsAction getTripsAction() {
        return this.tripsAction;
    }

    public int hashCode() {
        DrawableResource.ResIdHolder resIdHolder = this.icon;
        int iHashCode = (((((resIdHolder == null ? 0 : resIdHolder.hashCode()) * 31) + this.clickListener.hashCode()) * 31) + this.primary.hashCode()) * 31;
        yd1 yd1Var = this.floatingButtonType;
        int iHashCode2 = (iHashCode + (yd1Var == null ? 0 : yd1Var.hashCode())) * 31;
        TripsAction tripsAction = this.tripsAction;
        return iHashCode2 + (tripsAction != null ? tripsAction.hashCode() : 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p04) {
        this.clickListener.onClick(p04);
    }

    @NotNull
    public String toString() {
        return "TripsFabViewModelImpl(icon=" + this.icon + ", clickListener=" + this.clickListener + ", primary=" + this.primary + ", floatingButtonType=" + this.floatingButtonType + ", tripsAction=" + this.tripsAction + ")";
    }
}
