package com.expedia.bookings.sdui.bottomSheet;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.sdui.EGClickListener;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDrawerHeader.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÂ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u001e\u0010\u0013\u001a\u00020\u00142\u000e\u0010\u0015\u001a\n \u0017*\u0004\u0018\u00010\u00160\u0016H\u0096\u0001¢\u0006\u0002\u0010\u0018J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerToolbarAction;", "Landroid/view/View$OnClickListener;", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "clickListener", "Lcom/expedia/bookings/sdui/EGClickListener;", "<init>", "(Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/sdui/EGClickListener;)V", "getIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "onClick", "", "p0", "Landroid/view/View;", "kotlin.jvm.PlatformType", "(Landroid/view/View;)V", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsDrawerToolbarAction implements View.OnClickListener {
    public static final int $stable = 8;

    @NotNull
    private final EGClickListener clickListener;
    private final DrawableResource.ResIdHolder icon;

    public TripsDrawerToolbarAction(DrawableResource.ResIdHolder resIdHolder, @NotNull EGClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.icon = resIdHolder;
        this.clickListener = clickListener;
    }

    /* renamed from: component2, reason: from getter */
    private final EGClickListener getClickListener() {
        return this.clickListener;
    }

    public static /* synthetic */ TripsDrawerToolbarAction copy$default(TripsDrawerToolbarAction tripsDrawerToolbarAction, DrawableResource.ResIdHolder resIdHolder, EGClickListener eGClickListener, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            resIdHolder = tripsDrawerToolbarAction.icon;
        }
        if ((i14 & 2) != 0) {
            eGClickListener = tripsDrawerToolbarAction.clickListener;
        }
        return tripsDrawerToolbarAction.copy(resIdHolder, eGClickListener);
    }

    /* renamed from: component1, reason: from getter */
    public final DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    @NotNull
    public final TripsDrawerToolbarAction copy(DrawableResource.ResIdHolder icon, @NotNull EGClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        return new TripsDrawerToolbarAction(icon, clickListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsDrawerToolbarAction)) {
            return false;
        }
        TripsDrawerToolbarAction tripsDrawerToolbarAction = (TripsDrawerToolbarAction) other;
        return Intrinsics.m123810e(this.icon, tripsDrawerToolbarAction.icon) && Intrinsics.m123810e(this.clickListener, tripsDrawerToolbarAction.clickListener);
    }

    public final DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    public int hashCode() {
        DrawableResource.ResIdHolder resIdHolder = this.icon;
        return ((resIdHolder == null ? 0 : resIdHolder.hashCode()) * 31) + this.clickListener.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p04) {
        this.clickListener.onClick(p04);
    }

    @NotNull
    public String toString() {
        return "TripsDrawerToolbarAction(icon=" + this.icon + ", clickListener=" + this.clickListener + ")";
    }
}
