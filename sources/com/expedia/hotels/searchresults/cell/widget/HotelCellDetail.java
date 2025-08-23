package com.expedia.hotels.searchresults.cell.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.searchresults.cell.HotelViewModel;
import com.p063eg.android.p064ui.components.TextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelCellDetail.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0012\u0010\u000bR\u001b\u0010\u0014\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0015\u0010\u000bR\u001b\u0010\u0017\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u0018\u0010\u0019¨\u0006 "}, m122960d2 = {"Lcom/expedia/hotels/searchresults/cell/widget/HotelCellDetail;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "soldOutTextView", "Lcom/eg/android/ui/components/TextView;", "getSoldOutTextView", "()Lcom/eg/android/ui/components/TextView;", "soldOutTextView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "checkInOutDateTextView", "getCheckInOutDateTextView", "checkInOutDateTextView$delegate", "totalPriceMessageTextView", "getTotalPriceMessageTextView", "totalPriceMessageTextView$delegate", "topAmenityTextView", "getTopAmenityTextView", "topAmenityTextView$delegate", "supportingMessageContainer", "getSupportingMessageContainer", "()Landroid/widget/LinearLayout;", "supportingMessageContainer$delegate", "update", "", "viewModel", "Lcom/expedia/hotels/searchresults/cell/HotelViewModel;", "addSupportingMessages", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelCellDetail extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelCellDetail.class, "soldOutTextView", "getSoldOutTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelCellDetail.class, "checkInOutDateTextView", "getCheckInOutDateTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelCellDetail.class, "totalPriceMessageTextView", "getTotalPriceMessageTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelCellDetail.class, "topAmenityTextView", "getTopAmenityTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelCellDetail.class, "supportingMessageContainer", "getSupportingMessageContainer()Landroid/widget/LinearLayout;", 0))};
    public static final int $stable = 8;

    /* renamed from: checkInOutDateTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty checkInOutDateTextView;

    /* renamed from: soldOutTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty soldOutTextView;

    /* renamed from: supportingMessageContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty supportingMessageContainer;

    /* renamed from: topAmenityTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty topAmenityTextView;

    /* renamed from: totalPriceMessageTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty totalPriceMessageTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelCellDetail(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.soldOutTextView = KotterKnifeKt.bindView(this, C15181R.id.sold_out_text);
        this.checkInOutDateTextView = KotterKnifeKt.bindView(this, C15181R.id.check_in_out_dates);
        this.totalPriceMessageTextView = KotterKnifeKt.bindView(this, C15181R.id.total_price_message);
        this.topAmenityTextView = KotterKnifeKt.bindView(this, C15181R.id.top_amenity);
        this.supportingMessageContainer = KotterKnifeKt.bindView(this, C15181R.id.supporting_message_container);
        View.inflate(context, C15181R.layout.hotel_cell_detail, this);
    }

    private final void addSupportingMessages(HotelViewModel viewModel) {
        ViewExtensionsKt.setVisibility(getSupportingMessageContainer(), viewModel.shouldShowSupportingMessageContainer());
        getSupportingMessageContainer().removeAllViews();
        List<String> supportingMessages = viewModel.getSupportingMessages();
        if (supportingMessages != null) {
            for (String str : supportingMessages) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(C15181R.layout.price_message_row, (ViewGroup) getSupportingMessageContainer(), false);
                Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.eg.android.ui.components.TextView");
                TextView textView = (TextView) viewInflate;
                textView.setText(str);
                getSupportingMessageContainer().addView(textView);
            }
        }
    }

    private final LinearLayout getSupportingMessageContainer() {
        return (LinearLayout) this.supportingMessageContainer.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final TextView getCheckInOutDateTextView() {
        return (TextView) this.checkInOutDateTextView.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getSoldOutTextView() {
        return (TextView) this.soldOutTextView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final TextView getTopAmenityTextView() {
        return (TextView) this.topAmenityTextView.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final TextView getTotalPriceMessageTextView() {
        return (TextView) this.totalPriceMessageTextView.getValue(this, $$delegatedProperties[2]);
    }

    public final void update(@NotNull HotelViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ViewExtensionsKt.setVisibility(getSoldOutTextView(), viewModel.getIsHotelSoldOut() && viewModel.canShowSoldOutLabel());
        addSupportingMessages(viewModel);
    }
}
