package com.expedia.hotels.infosite.details.resortfee;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: ResortFeeWidget.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0012\u0010\u000bR\u001b\u0010\u0014\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0015\u0010\u000bR\u001b\u0010\u0017\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/resortfee/ResortFeeWidget;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "feeDescriptionText", "Lcom/eg/android/ui/components/TextView;", "getFeeDescriptionText", "()Lcom/eg/android/ui/components/TextView;", "feeDescriptionText$delegate", "Lkotlin/properties/ReadOnlyProperty;", "feesIncludedNotIncluded", "getFeesIncludedNotIncluded", "feesIncludedNotIncluded$delegate", "resortFeeText", "getResortFeeText", "resortFeeText$delegate", "feeType", "getFeeType", "feeType$delegate", "feeIcon", "Landroid/widget/ImageView;", "getFeeIcon", "()Landroid/widget/ImageView;", "feeIcon$delegate", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ResortFeeWidget extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ResortFeeWidget.class, "feeDescriptionText", "getFeeDescriptionText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ResortFeeWidget.class, "feesIncludedNotIncluded", "getFeesIncludedNotIncluded()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ResortFeeWidget.class, "resortFeeText", "getResortFeeText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ResortFeeWidget.class, "feeType", "getFeeType()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ResortFeeWidget.class, "feeIcon", "getFeeIcon()Landroid/widget/ImageView;", 0))};
    public static final int $stable = 8;

    /* renamed from: feeDescriptionText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty feeDescriptionText;

    /* renamed from: feeIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty feeIcon;

    /* renamed from: feeType$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty feeType;

    /* renamed from: feesIncludedNotIncluded$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty feesIncludedNotIncluded;

    /* renamed from: resortFeeText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty resortFeeText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResortFeeWidget(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.feeDescriptionText = KotterKnifeKt.bindView(this, C15181R.id.fees_description);
        this.feesIncludedNotIncluded = KotterKnifeKt.bindView(this, C15181R.id.fees_included_not_included_label);
        this.resortFeeText = KotterKnifeKt.bindView(this, C15181R.id.resort_fees_text);
        this.feeType = KotterKnifeKt.bindView(this, C15181R.id.fee_type);
        this.feeIcon = KotterKnifeKt.bindView(this, C15181R.id.fees_info_icon);
        View.inflate(getContext(), C15181R.layout.resort_fee_widget, this);
    }

    @NotNull
    public final TextView getFeeDescriptionText() {
        return (TextView) this.feeDescriptionText.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final ImageView getFeeIcon() {
        return (ImageView) this.feeIcon.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final TextView getFeeType() {
        return (TextView) this.feeType.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final TextView getFeesIncludedNotIncluded() {
        return (TextView) this.feesIncludedNotIncluded.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getResortFeeText() {
        return (TextView) this.resortFeeText.getValue(this, $$delegatedProperties[2]);
    }
}
