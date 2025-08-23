package com.expedia.bookings.sdui;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import y33.InterfaceViewOnClickListenerC84765c;

/* compiled from: TripsEGBottomSheetMenuListItemViewModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÂ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ<\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010$\u001a\u00020#2\u000e\u0010\"\u001a\n !*\u0004\u0018\u00010 0 H\u0096\u0001¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b'\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b*\u0010\u000fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010+¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsEGBottomSheetMenuListItemViewModel;", "Ly33/c;", "Landroid/view/View$OnClickListener;", "", "primary", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, Constants.HOTEL_FILTER_ACCESSIBILITY, "Lcom/expedia/bookings/sdui/EGClickListener;", "clickListener", "<init>", "(Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Ljava/lang/CharSequence;Lcom/expedia/bookings/sdui/EGClickListener;)V", "component4", "()Lcom/expedia/bookings/sdui/EGClickListener;", "component1", "()Ljava/lang/CharSequence;", "component2", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "component3", "copy", "(Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Ljava/lang/CharSequence;Lcom/expedia/bookings/sdui/EGClickListener;)Lcom/expedia/bookings/sdui/TripsEGBottomSheetMenuListItemViewModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/view/View;", "kotlin.jvm.PlatformType", "p0", "", "onClick", "(Landroid/view/View;)V", "Ljava/lang/CharSequence;", "getPrimary", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getIcon", "getAccessibility", "Lcom/expedia/bookings/sdui/EGClickListener;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsEGBottomSheetMenuListItemViewModel implements InterfaceViewOnClickListenerC84765c, View.OnClickListener {
    public static final int $stable = 8;
    private final CharSequence accessibility;

    @NotNull
    private final EGClickListener clickListener;
    private final DrawableResource.ResIdHolder icon;

    @NotNull
    private final CharSequence primary;

    public TripsEGBottomSheetMenuListItemViewModel(@NotNull CharSequence primary, DrawableResource.ResIdHolder resIdHolder, CharSequence charSequence, @NotNull EGClickListener clickListener) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.primary = primary;
        this.icon = resIdHolder;
        this.accessibility = charSequence;
        this.clickListener = clickListener;
    }

    /* renamed from: component4, reason: from getter */
    private final EGClickListener getClickListener() {
        return this.clickListener;
    }

    public static /* synthetic */ TripsEGBottomSheetMenuListItemViewModel copy$default(TripsEGBottomSheetMenuListItemViewModel tripsEGBottomSheetMenuListItemViewModel, CharSequence charSequence, DrawableResource.ResIdHolder resIdHolder, CharSequence charSequence2, EGClickListener eGClickListener, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            charSequence = tripsEGBottomSheetMenuListItemViewModel.primary;
        }
        if ((i14 & 2) != 0) {
            resIdHolder = tripsEGBottomSheetMenuListItemViewModel.icon;
        }
        if ((i14 & 4) != 0) {
            charSequence2 = tripsEGBottomSheetMenuListItemViewModel.accessibility;
        }
        if ((i14 & 8) != 0) {
            eGClickListener = tripsEGBottomSheetMenuListItemViewModel.clickListener;
        }
        return tripsEGBottomSheetMenuListItemViewModel.copy(charSequence, resIdHolder, charSequence2, eGClickListener);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CharSequence getPrimary() {
        return this.primary;
    }

    /* renamed from: component2, reason: from getter */
    public final DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    /* renamed from: component3, reason: from getter */
    public final CharSequence getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final TripsEGBottomSheetMenuListItemViewModel copy(@NotNull CharSequence primary, DrawableResource.ResIdHolder icon, CharSequence accessibility, @NotNull EGClickListener clickListener) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        return new TripsEGBottomSheetMenuListItemViewModel(primary, icon, accessibility, clickListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsEGBottomSheetMenuListItemViewModel)) {
            return false;
        }
        TripsEGBottomSheetMenuListItemViewModel tripsEGBottomSheetMenuListItemViewModel = (TripsEGBottomSheetMenuListItemViewModel) other;
        return Intrinsics.m123810e(this.primary, tripsEGBottomSheetMenuListItemViewModel.primary) && Intrinsics.m123810e(this.icon, tripsEGBottomSheetMenuListItemViewModel.icon) && Intrinsics.m123810e(this.accessibility, tripsEGBottomSheetMenuListItemViewModel.accessibility) && Intrinsics.m123810e(this.clickListener, tripsEGBottomSheetMenuListItemViewModel.clickListener);
    }

    @Override // y33.InterfaceViewOnClickListenerC84765c
    public CharSequence getAccessibility() {
        return this.accessibility;
    }

    @Override // y33.InterfaceViewOnClickListenerC84765c
    public DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    @Override // y33.InterfaceViewOnClickListenerC84765c
    @NotNull
    public CharSequence getPrimary() {
        return this.primary;
    }

    public int hashCode() {
        int iHashCode = this.primary.hashCode() * 31;
        DrawableResource.ResIdHolder resIdHolder = this.icon;
        int iHashCode2 = (iHashCode + (resIdHolder == null ? 0 : resIdHolder.hashCode())) * 31;
        CharSequence charSequence = this.accessibility;
        return ((iHashCode2 + (charSequence != null ? charSequence.hashCode() : 0)) * 31) + this.clickListener.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p04) {
        this.clickListener.onClick(p04);
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.primary;
        DrawableResource.ResIdHolder resIdHolder = this.icon;
        CharSequence charSequence2 = this.accessibility;
        return "TripsEGBottomSheetMenuListItemViewModel(primary=" + ((Object) charSequence) + ", icon=" + resIdHolder + ", accessibility=" + ((Object) charSequence2) + ", clickListener=" + this.clickListener + ")";
    }

    public /* synthetic */ TripsEGBottomSheetMenuListItemViewModel(CharSequence charSequence, DrawableResource.ResIdHolder resIdHolder, CharSequence charSequence2, EGClickListener eGClickListener, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, resIdHolder, (i14 & 4) != 0 ? null : charSequence2, eGClickListener);
    }
}
