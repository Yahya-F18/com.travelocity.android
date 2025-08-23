package com.expedia.hotels.searchresults.cell.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.expedia.bookings.androidcommon.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.pricebreakdown.PriceSummaryWrapper;
import com.expedia.hotels.searchresults.cell.HotelViewModel;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelCellPrice.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0011J%\u0010\u0017\u001a\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001d\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!R\u001b\u0010%\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b$\u0010!R\u001b\u0010(\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b'\u0010\u001cR\u001b\u0010-\u001a\u00020)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u001a\u001a\u0004\b+\u0010,R\u001b\u00100\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u001a\u001a\u0004\b/\u0010\u001cR\u001b\u00105\u001a\u0002018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\u001a\u001a\u0004\b3\u00104¨\u00066"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/cell/widget/HotelCellPrice;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "priceInfo", "", "initPriceInfoClickListener", "(Ljava/lang/String;)V", "showStpInfoAlertDialog", "Lcom/expedia/hotels/searchresults/cell/HotelViewModel;", "viewModel", "update", "(Lcom/expedia/hotels/searchresults/cell/HotelViewModel;)V", "setDefaultPriceSize", "Lvt3/b;", "priceSizeScaleSubject", "", "tabletFeatureOn", "scalePriceSize", "(Lvt3/b;Z)V", "priceContainer$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getPriceContainer", "()Landroid/widget/LinearLayout;", "priceContainer", "Lcom/eg/android/ui/components/TextView;", "strikeThroughPriceTextView$delegate", "getStrikeThroughPriceTextView", "()Lcom/eg/android/ui/components/TextView;", "strikeThroughPriceTextView", "pricePerNightTextView$delegate", "getPricePerNightTextView", "pricePerNightTextView", "priceMessagesContainer$delegate", "getPriceMessagesContainer", "priceMessagesContainer", "Landroid/widget/ImageView;", "priceInfoIcon$delegate", "getPriceInfoIcon", "()Landroid/widget/ImageView;", "priceInfoIcon", "priceInfoIconContainer$delegate", "getPriceInfoIconContainer", "priceInfoIconContainer", "Lcom/expedia/hotels/infosite/pricebreakdown/PriceSummaryWrapper;", "priceSummary$delegate", "getPriceSummary", "()Lcom/expedia/hotels/infosite/pricebreakdown/PriceSummaryWrapper;", "priceSummary", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelCellPrice extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelCellPrice.class, "priceContainer", "getPriceContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelCellPrice.class, "strikeThroughPriceTextView", "getStrikeThroughPriceTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelCellPrice.class, "pricePerNightTextView", "getPricePerNightTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelCellPrice.class, "priceMessagesContainer", "getPriceMessagesContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelCellPrice.class, "priceInfoIcon", "getPriceInfoIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelCellPrice.class, "priceInfoIconContainer", "getPriceInfoIconContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelCellPrice.class, "priceSummary", "getPriceSummary()Lcom/expedia/hotels/infosite/pricebreakdown/PriceSummaryWrapper;", 0))};
    public static final int $stable = 8;

    /* renamed from: priceContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceContainer;

    /* renamed from: priceInfoIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceInfoIcon;

    /* renamed from: priceInfoIconContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceInfoIconContainer;

    /* renamed from: priceMessagesContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceMessagesContainer;

    /* renamed from: pricePerNightTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty pricePerNightTextView;

    /* renamed from: priceSummary$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceSummary;

    /* renamed from: strikeThroughPriceTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty strikeThroughPriceTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelCellPrice(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.priceContainer = KotterKnifeKt.bindView(this, C15181R.id.price_container);
        this.strikeThroughPriceTextView = KotterKnifeKt.bindView(this, C15181R.id.strike_through_price);
        this.pricePerNightTextView = KotterKnifeKt.bindView(this, C15181R.id.price_per_night);
        this.priceMessagesContainer = KotterKnifeKt.bindView(this, C15181R.id.price_messages);
        this.priceInfoIcon = KotterKnifeKt.bindView(this, C15181R.id.price_info_icon);
        this.priceInfoIconContainer = KotterKnifeKt.bindView(this, C15181R.id.price_info_icon_container);
        this.priceSummary = KotterKnifeKt.bindView(this, C15181R.id.price_summary);
        View.inflate(context, C15181R.layout.hotel_cell_price_top_amenity, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C15181R.styleable.HotelCellPrice, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        getPriceContainer().setOrientation(typedArrayObtainStyledAttributes.getInt(C15181R.styleable.HotelCellPrice_strike_through_price_orientation, 1));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void update$lambda$3(HotelCellPrice hotelCellPrice, HotelViewModel hotelViewModel) {
        hotelCellPrice.scalePriceSize(hotelViewModel.getPriceSizeScaleSubject(), hotelViewModel.shouldShowtabletLayout());
    }

    @NotNull
    public final LinearLayout getPriceContainer() {
        return (LinearLayout) this.priceContainer.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final ImageView getPriceInfoIcon() {
        return (ImageView) this.priceInfoIcon.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final LinearLayout getPriceInfoIconContainer() {
        return (LinearLayout) this.priceInfoIconContainer.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final LinearLayout getPriceMessagesContainer() {
        return (LinearLayout) this.priceMessagesContainer.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final TextView getPricePerNightTextView() {
        return (TextView) this.pricePerNightTextView.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final PriceSummaryWrapper getPriceSummary() {
        return (PriceSummaryWrapper) this.priceSummary.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final TextView getStrikeThroughPriceTextView() {
        return (TextView) this.strikeThroughPriceTextView.getValue(this, $$delegatedProperties[1]);
    }

    public final void initPriceInfoClickListener(@NotNull final String priceInfo) {
        Intrinsics.checkNotNullParameter(priceInfo, "priceInfo");
        getPriceInfoIconContainer().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.searchresults.cell.widget.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52748d.showStpInfoAlertDialog(priceInfo);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void scalePriceSize(@org.jetbrains.annotations.NotNull vt3.C78332b<kotlin.Unit> r4, boolean r5) {
        /*
            r3 = this;
            java.lang.String r0 = "priceSizeScaleSubject"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.eg.android.ui.components.TextView r0 = r3.getPricePerNightTextView()
            com.eg.android.ui.components.TextView[] r0 = new com.p063eg.android.p064ui.components.TextView[]{r0}
            java.util.List r0 = kotlin.collections.C41063f.m123533t(r0)
            if (r5 != 0) goto L53
            android.widget.LinearLayout r5 = r3.getPriceContainer()
            android.view.ViewParent r5 = r5.getParent()
            java.lang.String r1 = "null cannot be cast to non-null type android.view.View"
            kotlin.jvm.internal.Intrinsics.m123813h(r5, r1)
            android.view.View r5 = (android.view.View) r5
            int r5 = r5.getMeasuredWidth()
            android.widget.LinearLayout r1 = r3.getPriceInfoIconContainer()
            int r1 = r1.getWidth()
            int r5 = r5 - r1
            android.content.Context r1 = r3.getContext()
            r2 = 4
            int r1 = com.expedia.bookings.androidcommon.utils.DeviceUtils.dpToPx(r1, r2)
            int r5 = r5 - r1
            float r5 = (float) r5
            r1 = 1045220557(0x3e4ccccd, float:0.2)
            boolean r5 = com.expedia.bookings.androidcommon.extensions.TextViewExtensionsKt.setTextSizeToMatchWidth(r0, r5, r1)
            if (r5 != 0) goto L53
            android.widget.LinearLayout r5 = r3.getPriceContainer()
            r0 = 1
            r5.setOrientation(r0)
            android.widget.LinearLayout r3 = r3.getPriceInfoIconContainer()
            r3.getLayoutParams()
            goto L5b
        L53:
            android.widget.LinearLayout r3 = r3.getPriceContainer()
            r5 = 0
            r3.setOrientation(r5)
        L5b:
            kotlin.Unit r3 = kotlin.Unit.f159932a
            r4.onNext(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.cell.widget.HotelCellPrice.scalePriceSize(vt3.b, boolean):void");
    }

    public final void setDefaultPriceSize(@NotNull HotelViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        getPricePerNightTextView().setTextSize(0, viewModel.getFetchResources().dimenPixelSize(C18515R.dimen.font__size__600));
        getStrikeThroughPriceTextView().setTextSize(0, viewModel.getFetchResources().dimenPixelSize(C18515R.dimen.font__size__300));
    }

    public final void showStpInfoAlertDialog(@NotNull String priceInfo) {
        Intrinsics.checkNotNullParameter(priceInfo, "priceInfo");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
        uDSAlertDialogBuilder.setMessage((CharSequence) priceInfo);
        uDSAlertDialogBuilder.setCancelable(true);
        uDSAlertDialogBuilder.setNegativeButton(C15181R.string.f52444OK, new DialogInterface.OnClickListener() { // from class: com.expedia.hotels.searchresults.cell.widget.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        });
        uDSAlertDialogBuilder.create().show();
    }

    public final void update(@NotNull final HotelViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (viewModel.shouldShowPriceSummary()) {
            getPriceSummary().setVisibility(0);
            getPriceContainer().setVisibility(8);
            getPricePerNightTextView().setVisibility(8);
            getPriceMessagesContainer().setVisibility(8);
            PriceSummaryData priceSummary = viewModel.getPriceSummary();
            if (priceSummary != null) {
                PriceSummaryWrapper.setContent$default(getPriceSummary(), priceSummary, 0, false, 4, null);
                return;
            }
            return;
        }
        getPriceSummary().setVisibility(8);
        getPriceContainer().setVisibility(0);
        getPricePerNightTextView().setVisibility(0);
        getPriceMessagesContainer().setVisibility(0);
        getPriceInfoIcon().setLayoutParams(new LinearLayout.LayoutParams(viewModel.getInfoIconWidthHeight(), viewModel.getInfoIconWidthHeight()));
        setDefaultPriceSize(viewModel);
        ViewExtensionsKt.setInverseVisibility(getPriceContainer(), viewModel.getIsHotelSoldOut());
        if (!viewModel.getIsHotelSoldOut()) {
            TextViewExtensionsKt.setTextAndVisibility(getStrikeThroughPriceTextView(), viewModel.getHotelStrikeThroughPriceFormatted());
            ViewExtensionsKt.setVisibility(getPriceInfoIcon(), viewModel.canShowHotelPriceInfo());
            getPricePerNightTextView().setText(viewModel.getPricePerNight());
            getPricePerNightTextView().setTextColor(viewModel.getPricePerNightColor());
        }
        if (viewModel.canShowHotelPriceInfo()) {
            getPriceInfoIconContainer().setVisibility(0);
            initPriceInfoClickListener(viewModel.getPriceInfo());
        } else {
            getPriceInfoIconContainer().setVisibility(8);
        }
        getPriceContainer().post(new Runnable() { // from class: com.expedia.hotels.searchresults.cell.widget.a
            @Override // java.lang.Runnable
            public final void run() {
                HotelCellPrice.update$lambda$3(this.f52746d, viewModel);
            }
        });
    }
}
