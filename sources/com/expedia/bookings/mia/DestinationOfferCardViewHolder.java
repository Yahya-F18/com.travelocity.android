package com.expedia.bookings.mia;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.mia.p083vm.DestinationOfferCardViewModel;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expediagroup.egds.tokens.AbstractC18527l;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationOfferCardViewHolder.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0018\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0014R\u001b\u0010\u001e\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u0014R\u001b\u0010!\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u0014R\u001b\u0010$\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\r\u001a\u0004\b#\u0010\u0014¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/mia/DestinationOfferCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Lcom/expedia/bookings/mia/vm/DestinationOfferCardViewModel;", "viewModel", "", "bind", "(Lcom/expedia/bookings/mia/vm/DestinationOfferCardViewModel;)V", "Landroid/widget/ImageView;", "backgroundView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getBackgroundView", "()Landroid/widget/ImageView;", "backgroundView", "Lcom/eg/android/ui/components/TextView;", "titleView$delegate", "getTitleView", "()Lcom/eg/android/ui/components/TextView;", "titleView", "lobButtonTitleView$delegate", "getLobButtonTitleView", "lobButtonTitleView", "dealDateRangeView$delegate", "getDealDateRangeView", "dealDateRangeView", "strikeThroughPriceView$delegate", "getStrikeThroughPriceView", "strikeThroughPriceView", "priceQualifier$delegate", "getPriceQualifier", "priceQualifier", "newPriceView$delegate", "getNewPriceView", "newPriceView", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DestinationOfferCardViewHolder extends RecyclerView.AbstractC4667e0 {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(DestinationOfferCardViewHolder.class, "backgroundView", "getBackgroundView()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(DestinationOfferCardViewHolder.class, "titleView", "getTitleView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(DestinationOfferCardViewHolder.class, "lobButtonTitleView", "getLobButtonTitleView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(DestinationOfferCardViewHolder.class, "dealDateRangeView", "getDealDateRangeView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(DestinationOfferCardViewHolder.class, "strikeThroughPriceView", "getStrikeThroughPriceView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(DestinationOfferCardViewHolder.class, "priceQualifier", "getPriceQualifier()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(DestinationOfferCardViewHolder.class, "newPriceView", "getNewPriceView()Lcom/eg/android/ui/components/TextView;", 0))};
    public static final int $stable = 8;

    /* renamed from: backgroundView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty backgroundView;

    /* renamed from: dealDateRangeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty dealDateRangeView;

    /* renamed from: lobButtonTitleView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty lobButtonTitleView;

    /* renamed from: newPriceView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty newPriceView;

    /* renamed from: priceQualifier$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceQualifier;

    /* renamed from: strikeThroughPriceView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty strikeThroughPriceView;

    /* renamed from: titleView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty titleView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DestinationOfferCardViewHolder(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.backgroundView = KotterKnifeKt.bindView(this, C9869R.id.destination_background);
        this.titleView = KotterKnifeKt.bindView(this, C9869R.id.title);
        this.lobButtonTitleView = KotterKnifeKt.bindView(this, C9869R.id.lob_button_title);
        this.dealDateRangeView = KotterKnifeKt.bindView(this, C9869R.id.deal_date_range);
        this.strikeThroughPriceView = KotterKnifeKt.bindView(this, C9869R.id.deals_strike_through_price);
        this.priceQualifier = KotterKnifeKt.bindView(this, C9869R.id.price_qualifier);
        this.newPriceView = KotterKnifeKt.bindView(this, C9869R.id.deals_price);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(DestinationOfferCardViewModel destinationOfferCardViewModel, View view) {
        Intrinsics.m123812g(view);
        destinationOfferCardViewModel.onClick(view);
    }

    private final ImageView getBackgroundView() {
        return (ImageView) this.backgroundView.getValue(this, $$delegatedProperties[0]);
    }

    private final TextView getDealDateRangeView() {
        return (TextView) this.dealDateRangeView.getValue(this, $$delegatedProperties[3]);
    }

    private final TextView getLobButtonTitleView() {
        return (TextView) this.lobButtonTitleView.getValue(this, $$delegatedProperties[2]);
    }

    private final TextView getNewPriceView() {
        return (TextView) this.newPriceView.getValue(this, $$delegatedProperties[6]);
    }

    private final TextView getPriceQualifier() {
        return (TextView) this.priceQualifier.getValue(this, $$delegatedProperties[5]);
    }

    private final TextView getStrikeThroughPriceView() {
        return (TextView) this.strikeThroughPriceView.getValue(this, $$delegatedProperties[4]);
    }

    private final TextView getTitleView() {
        return (TextView) this.titleView.getValue(this, $$delegatedProperties[1]);
    }

    public final void bind(@NotNull final DestinationOfferCardViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        viewModel.loadImage(getBackgroundView());
        getTitleView().setText(viewModel.getDestinationName());
        getLobButtonTitleView().setText(viewModel.getLobButtonTitle());
        getDealDateRangeView().setText(viewModel.getDates());
        getStrikeThroughPriceView().setText(viewModel.getStrikeThroughPrice());
        TextViewExtensionsKt.setTextAndVisibility(getPriceQualifier(), viewModel.getPriceQualifier());
        getNewPriceView().setText(viewModel.getPrice());
        TextView newPriceView = getNewPriceView();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        newPriceView.setTypeface(new AbstractC18527l.a(context).getTypeface());
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.mia.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DestinationOfferCardViewHolder.bind$lambda$0(viewModel, view);
            }
        });
    }
}
