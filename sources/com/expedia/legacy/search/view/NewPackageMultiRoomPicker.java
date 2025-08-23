package com.expedia.legacy.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.search.multiroom.roompicker.BaseMultiRoomPicker;
import com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget;
import com.expedia.hotels.search.travelerpicker.TravelerPickerViewModel;
import com.expedia.legacy.tracking.PackagesSearchTracking;
import com.expedia.packages.C16389R;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: NewPackageMultiRoomPicker.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\nJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Lcom/expedia/legacy/search/view/NewPackageMultiRoomPicker;", "Lcom/expedia/hotels/search/multiroom/roompicker/BaseMultiRoomPicker;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "setTravelerPickerViewModel", "()V", "onAttachedToWindow", "omnitureTrackingRemoveRoom", "onDetachedFromWindow", "Lcom/expedia/legacy/tracking/PackagesSearchTracking;", "packagesTracking", "initDependencies", "(Lcom/expedia/legacy/tracking/PackagesSearchTracking;)V", "Lcom/expedia/legacy/tracking/PackagesSearchTracking;", "Lcom/eg/android/ui/components/TextView;", "roomCountLabel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getRoomCountLabel", "()Lcom/eg/android/ui/components/TextView;", "roomCountLabel", "Lcom/expedia/android/design/component/UDSButton;", "removeRoomLabel$delegate", "getRemoveRoomLabel", "()Lcom/expedia/android/design/component/UDSButton;", "removeRoomLabel", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/hotels/search/travelerpicker/NewHotelTravelerPickerWidget;", "getTravelerPicker", "()Lcom/expedia/hotels/search/travelerpicker/NewHotelTravelerPickerWidget;", "travelerPicker", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NewPackageMultiRoomPicker extends BaseMultiRoomPicker {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(NewPackageMultiRoomPicker.class, "roomCountLabel", "getRoomCountLabel()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(NewPackageMultiRoomPicker.class, "removeRoomLabel", "getRemoveRoomLabel()Lcom/expedia/android/design/component/UDSButton;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;
    private PackagesSearchTracking packagesTracking;

    /* renamed from: removeRoomLabel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty removeRoomLabel;

    /* renamed from: roomCountLabel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomCountLabel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewPackageMultiRoomPicker(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.roomCountLabel = KotterKnifeKt.bindView(this, C16389R.id.room_count_label);
        this.removeRoomLabel = KotterKnifeKt.bindView(this, C16389R.id.room_remove_label);
        this.compositeDisposable = new C83961b();
    }

    @Override // com.expedia.hotels.search.multiroom.roompicker.BaseMultiRoomPicker
    @NotNull
    public UDSButton getRemoveRoomLabel() {
        return (UDSButton) this.removeRoomLabel.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.expedia.hotels.search.multiroom.roompicker.BaseMultiRoomPicker
    @NotNull
    public TextView getRoomCountLabel() {
        return (TextView) this.roomCountLabel.getValue(this, $$delegatedProperties[0]);
    }

    public final void initDependencies(@NotNull PackagesSearchTracking packagesTracking) {
        Intrinsics.checkNotNullParameter(packagesTracking, "packagesTracking");
        this.packagesTracking = packagesTracking;
    }

    @Override // com.expedia.hotels.search.multiroom.roompicker.BaseMultiRoomPicker
    public void omnitureTrackingRemoveRoom() {
        PackagesSearchTracking packagesSearchTracking = this.packagesTracking;
        if (packagesSearchTracking == null) {
            Intrinsics.m123828w("packagesTracking");
            packagesSearchTracking = null;
        }
        packagesSearchTracking.trackRoomAddOrRemove(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC83962c interfaceC83962cSubscribe = getTravelerPicker().getViewmodel().getChangeInTravelerTrackingSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.NewPackageMultiRoomPicker.onAttachedToWindow.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                PackagesSearchTracking packagesSearchTracking = NewPackageMultiRoomPicker.this.packagesTracking;
                if (packagesSearchTracking == null) {
                    Intrinsics.m123828w("packagesTracking");
                    packagesSearchTracking = null;
                }
                Intrinsics.m123812g(str);
                packagesSearchTracking.trackSearchTravelerPickerChooserClick(str);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.compositeDisposable.m264282e();
    }

    @Override // com.expedia.hotels.search.multiroom.roompicker.BaseMultiRoomPicker
    public void setTravelerPickerViewModel() {
        NewHotelTravelerPickerWidget travelerPicker = getTravelerPicker();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        travelerPicker.setViewmodel(new TravelerPickerViewModel(new StringProvider(context)));
        getTravelerPicker().getViewmodel().setMaxAdultCount(6);
        getTravelerPicker().getViewmodel().setMaxChildrenCount(4);
    }

    @Override // com.expedia.hotels.search.multiroom.roompicker.BaseMultiRoomPicker
    @NotNull
    public NewHotelTravelerPickerWidget getTravelerPicker() {
        View viewFindViewById = findViewById(C16389R.id.new_traveler_picker_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (NewHotelTravelerPickerWidget) viewFindViewById;
    }
}
