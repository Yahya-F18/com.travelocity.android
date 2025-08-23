package com.expedia.hotels.search.multiroom.roompicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.search.travelerpicker.BaseTravelerPickerView;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.p063eg.android.p064ui.components.TextView;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: BaseMultiRoomPicker.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH$¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\rH$¢\u0006\u0004\b\u0017\u0010\u000fR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, m122960d2 = {"Lcom/expedia/hotels/search/multiroom/roompicker/BaseMultiRoomPicker;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "roomNumber", "", "getRoomLabel", "(I)Ljava/lang/String;", "", "onFinishInflate", "()V", "setRoomNumber", "(I)V", "", "visible", "setRoomTitleVisibility", "(Z)V", "setTravelerPickerViewModel", "omnitureTrackingRemoveRoom", "I", "Lvt3/b;", "removeRoomNumber", "Lvt3/b;", "getRemoveRoomNumber", "()Lvt3/b;", "Lcom/expedia/bookings/androidcommon/search/travelerpicker/BaseTravelerPickerView;", "getTravelerPicker", "()Lcom/expedia/bookings/androidcommon/search/travelerpicker/BaseTravelerPickerView;", "travelerPicker", "Lcom/eg/android/ui/components/TextView;", "getRoomCountLabel", "()Lcom/eg/android/ui/components/TextView;", "roomCountLabel", "Lcom/expedia/android/design/component/UDSButton;", "getRemoveRoomLabel", "()Lcom/expedia/android/design/component/UDSButton;", "removeRoomLabel", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class BaseMultiRoomPicker extends LinearLayout {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Integer> removeRoomNumber;
    private int roomNumber;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMultiRoomPicker(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        C78332b<Integer> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.removeRoomNumber = c78332bM246056c;
    }

    private final String getRoomLabel(int roomNumber) {
        return C37921a.m113651c(getContext(), C10001R.string.room_number_label_TEMPLATE).m113661k("roomnumber", roomNumber).m113657b().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFinishInflate$lambda$0(BaseMultiRoomPicker baseMultiRoomPicker, View view) {
        baseMultiRoomPicker.removeRoomNumber.onNext(Integer.valueOf(baseMultiRoomPicker.roomNumber));
        baseMultiRoomPicker.omnitureTrackingRemoveRoom();
    }

    @NotNull
    public abstract UDSButton getRemoveRoomLabel();

    @NotNull
    public final C78332b<Integer> getRemoveRoomNumber() {
        return this.removeRoomNumber;
    }

    @NotNull
    public abstract TextView getRoomCountLabel();

    @NotNull
    public abstract BaseTravelerPickerView getTravelerPicker();

    public abstract void omnitureTrackingRemoveRoom();

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setTravelerPickerViewModel();
        getRemoveRoomLabel().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.search.multiroom.roompicker.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseMultiRoomPicker.onFinishInflate$lambda$0(this.f52712d, view);
            }
        });
    }

    public final void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
        getRoomCountLabel().setText(getRoomLabel(roomNumber));
        getRemoveRoomLabel().setContentDescription(C37921a.m113651c(getContext(), C10001R.string.remove_room_content_desc_TEMPLATE).m113662l(PlaceTypes.ROOM, getRoomCountLabel().getText()).m113657b().toString());
        if (roomNumber == 1) {
            getRemoveRoomLabel().setVisibility(8);
        }
    }

    public final void setRoomTitleVisibility(boolean visible) {
        ViewExtensionsKt.setVisibility(getRoomCountLabel(), visible);
    }

    public abstract void setTravelerPickerViewModel();
}
