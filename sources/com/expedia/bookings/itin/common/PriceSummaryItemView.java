package com.expedia.bookings.itin.common;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsPriceLineItem;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: PriceSummaryItemView.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "labelTextView", "Lcom/eg/android/ui/components/TextView;", "getLabelTextView", "()Lcom/eg/android/ui/components/TextView;", "labelTextView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "priceTextView", "getPriceTextView", "priceTextView$delegate", "setupPriceLineItem", "", "item", "Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsPriceLineItem;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PriceSummaryItemView extends RelativeLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(PriceSummaryItemView.class, "labelTextView", "getLabelTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PriceSummaryItemView.class, "priceTextView", "getPriceTextView()Lcom/eg/android/ui/components/TextView;", 0))};
    public static final int $stable = 8;

    /* renamed from: labelTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty labelTextView;

    /* renamed from: priceTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceTextView;

    public PriceSummaryItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.labelTextView = KotterKnifeKt.bindView(this, C9867R.id.itin_line_item_view_label_text);
        this.priceTextView = KotterKnifeKt.bindView(this, C9867R.id.itin_line_item_view_price_text);
    }

    @NotNull
    public final TextView getLabelTextView() {
        return (TextView) this.labelTextView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final TextView getPriceTextView() {
        return (TextView) this.priceTextView.getValue(this, $$delegatedProperties[1]);
    }

    public final void setupPriceLineItem(@NotNull ItinPricingRewardsPriceLineItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        setVisibility(0);
        int color = C0149a.getColor(getContext(), item.getColorRes());
        TextView labelTextView = getLabelTextView();
        labelTextView.setText(item.getLabelString());
        labelTextView.setTextColor(color);
        labelTextView.setTextSize(item.getTextSize());
        labelTextView.setTypeface(item.getFont().getTypeface());
        TextView priceTextView = getPriceTextView();
        priceTextView.setText(item.getPriceString());
        priceTextView.setTextColor(color);
        priceTextView.setTextSize(item.getTextSize());
        priceTextView.setTypeface(item.getFont().getTypeface());
    }
}
