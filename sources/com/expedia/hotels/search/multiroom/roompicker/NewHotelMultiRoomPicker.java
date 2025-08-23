package com.expedia.hotels.search.multiroom.roompicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget;
import com.expedia.hotels.search.travelerpicker.TravelerPickerViewModel;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewHotelMultiRoomPicker.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0019\u001a\u00020\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u001aH\u0014J\u000e\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u00158VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/hotels/search/multiroom/roompicker/NewHotelMultiRoomPicker;", "Lcom/expedia/hotels/search/multiroom/roompicker/BaseMultiRoomPicker;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "hotelTracking", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "travelerPicker", "Lcom/expedia/hotels/search/travelerpicker/NewHotelTravelerPickerWidget;", "getTravelerPicker", "()Lcom/expedia/hotels/search/travelerpicker/NewHotelTravelerPickerWidget;", "roomCountLabel", "Lcom/eg/android/ui/components/TextView;", "getRoomCountLabel", "()Lcom/eg/android/ui/components/TextView;", "roomCountLabel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "removeRoomLabel", "Lcom/expedia/android/design/component/UDSButton;", "getRemoveRoomLabel", "()Lcom/expedia/android/design/component/UDSButton;", "removeRoomLabel$delegate", "setTravelerPickerViewModel", "", "omnitureTrackingRemoveRoom", "initDependencies", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NewHotelMultiRoomPicker extends BaseMultiRoomPicker {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(NewHotelMultiRoomPicker.class, "roomCountLabel", "getRoomCountLabel()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(NewHotelMultiRoomPicker.class, "removeRoomLabel", "getRemoveRoomLabel()Lcom/expedia/android/design/component/UDSButton;", 0))};
    public static final int $stable = 8;
    private IHotelTracking hotelTracking;

    /* renamed from: removeRoomLabel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty removeRoomLabel;

    /* renamed from: roomCountLabel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomCountLabel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewHotelMultiRoomPicker(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.roomCountLabel = KotterKnifeKt.bindView(this, C15181R.id.room_count_label);
        this.removeRoomLabel = KotterKnifeKt.bindView(this, C15181R.id.room_remove_label);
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

    public final void initDependencies(@NotNull IHotelTracking hotelTracking) {
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        this.hotelTracking = hotelTracking;
    }

    @Override // com.expedia.hotels.search.multiroom.roompicker.BaseMultiRoomPicker
    public void omnitureTrackingRemoveRoom() {
        IHotelTracking iHotelTracking = this.hotelTracking;
        if (iHotelTracking == null) {
            Intrinsics.m123828w("hotelTracking");
            iHotelTracking = null;
        }
        iHotelTracking.trackHotelRoomAddOrRemove(false);
    }

    @Override // com.expedia.hotels.search.multiroom.roompicker.BaseMultiRoomPicker
    public void setTravelerPickerViewModel() {
        NewHotelTravelerPickerWidget travelerPicker = getTravelerPicker();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        travelerPicker.setViewmodel(new TravelerPickerViewModel(new StringProvider(context)));
    }

    @Override // com.expedia.hotels.search.multiroom.roompicker.BaseMultiRoomPicker
    @NotNull
    public NewHotelTravelerPickerWidget getTravelerPicker() {
        View viewFindViewById = findViewById(C15181R.id.guest_picker_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (NewHotelTravelerPickerWidget) viewFindViewById;
    }
}
