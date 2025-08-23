package com.expedia.hotels.infosite.details.roomoffers;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.C15181R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelRoomCardView.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/roomoffers/HotelRoomCardView;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "hotelRoomInfoContainer", "Landroid/widget/LinearLayout;", "getHotelRoomInfoContainer", "()Landroid/widget/LinearLayout;", "hotelRoomInfoContainer$delegate", "Lkotlin/properties/ReadOnlyProperty;", "tabletHotelRoomInfoContainer", "getTabletHotelRoomInfoContainer", "tabletHotelRoomInfoContainer$delegate", "addViewToContainer", "", "view", "Landroid/view/View;", "addTabletViewToContainer", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelRoomCardView extends CardView {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelRoomCardView.class, "hotelRoomInfoContainer", "getHotelRoomInfoContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomCardView.class, "tabletHotelRoomInfoContainer", "getTabletHotelRoomInfoContainer()Landroid/widget/LinearLayout;", 0))};
    public static final int $stable = 8;

    /* renamed from: hotelRoomInfoContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelRoomInfoContainer;

    /* renamed from: tabletHotelRoomInfoContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tabletHotelRoomInfoContainer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelRoomCardView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.hotelRoomInfoContainer = KotterKnifeKt.bindView(this, C15181R.id.hotel_room_info_container);
        this.tabletHotelRoomInfoContainer = KotterKnifeKt.bindView(this, C15181R.id.tablet_hotel_room_detail_container);
    }

    public final void addTabletViewToContainer(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        getTabletHotelRoomInfoContainer().addView(view);
    }

    public final void addViewToContainer(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        getHotelRoomInfoContainer().addView(view);
    }

    @NotNull
    public final LinearLayout getHotelRoomInfoContainer() {
        return (LinearLayout) this.hotelRoomInfoContainer.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final LinearLayout getTabletHotelRoomInfoContainer() {
        return (LinearLayout) this.tabletHotelRoomInfoContainer.getValue(this, $$delegatedProperties[1]);
    }
}
