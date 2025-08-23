package com.expedia.hotels.infosite.pricebreakdown;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.data.hotels.HotelRate;
import com.expedia.bookings.data.hotels.PriceDetailItem;
import com.expedia.bookings.data.hotels.PriceDetailSection;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.details.viewModel.PriceDetailViewModel;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.android.p064ui.components.TextView;
import dl2.PriceDetailsData;
import gk0.C30306b;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import vt3.C78332b;
import xs3.C83961b;

/* compiled from: PriceDetailView.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010!\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010%\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010$R\u001b\u0010(\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010$R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b+\u0010,R\u001b\u00100\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u001e\u001a\u0004\b/\u0010,R\u001b\u00103\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u001e\u001a\u0004\b2\u0010,R\u001c\u00106\u001a\n 5*\u0004\u0018\u000104048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00068"}, m122960d2 = {"Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/expedia/hotels/infosite/details/viewModel/PriceDetailViewModel;", "viewModel", "", "footer", "", "addFooter", "(Lcom/expedia/hotels/infosite/details/viewModel/PriceDetailViewModel;Ljava/lang/String;)V", "Landroid/widget/LinearLayout;", "container", "", "Lcom/expedia/bookings/data/hotels/PriceDetailSection;", "priceDetails", "addSectionViews", "(Landroid/widget/LinearLayout;Ljava/util/List;)V", "bindViewModel", "(Lcom/expedia/hotels/infosite/details/viewModel/PriceDetailViewModel;)V", "onDetachedFromWindow", "()V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "rootView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getRootView", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "rootView", "pricePresentationDetailItemContainer$delegate", "getPricePresentationDetailItemContainer", "()Landroid/widget/LinearLayout;", "pricePresentationDetailItemContainer", "priceDetailItemContainer$delegate", "getPriceDetailItemContainer", "priceDetailItemContainer", "Lcom/eg/android/ui/components/TextView;", "roomHeading$delegate", "getRoomHeading", "()Lcom/eg/android/ui/components/TextView;", "roomHeading", "freeCancellation$delegate", "getFreeCancellation", "freeCancellation", "disclaimerTextView$delegate", "getDisclaimerTextView", "disclaimerTextView", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "inflater", "Landroid/view/LayoutInflater;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PriceDetailView extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(PriceDetailView.class, "rootView", "getRootView()Landroidx/constraintlayout/widget/ConstraintLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(PriceDetailView.class, "pricePresentationDetailItemContainer", "getPricePresentationDetailItemContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(PriceDetailView.class, "priceDetailItemContainer", "getPriceDetailItemContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(PriceDetailView.class, "roomHeading", "getRoomHeading()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PriceDetailView.class, "freeCancellation", "getFreeCancellation()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PriceDetailView.class, "disclaimerTextView", "getDisclaimerTextView()Lcom/eg/android/ui/components/TextView;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: disclaimerTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty disclaimerTextView;

    /* renamed from: freeCancellation$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty freeCancellation;
    private final LayoutInflater inflater;

    /* renamed from: priceDetailItemContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceDetailItemContainer;

    /* renamed from: pricePresentationDetailItemContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty pricePresentationDetailItemContainer;

    /* renamed from: roomHeading$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomHeading;

    /* renamed from: rootView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rootView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceDetailView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.compositeDisposable = new C83961b();
        this.rootView = KotterKnifeKt.bindView(this, C15181R.id.rootView);
        this.pricePresentationDetailItemContainer = KotterKnifeKt.bindView(this, C15181R.id.price_presentation_section);
        this.priceDetailItemContainer = KotterKnifeKt.bindView(this, C15181R.id.price_section);
        this.roomHeading = KotterKnifeKt.bindView(this, C15181R.id.room_heading);
        this.freeCancellation = KotterKnifeKt.bindView(this, C15181R.id.free_cancellation_text_view);
        this.disclaimerTextView = KotterKnifeKt.bindView(this, C15181R.id.disclaimer_text);
        this.inflater = LayoutInflater.from(context);
        View.inflate(context, C15181R.layout.price_detail_container, this);
    }

    private final void addFooter(PriceDetailViewModel viewModel, String footer) {
        if (!viewModel.shouldShowFreeCancellationAsSeparateFooter() || footer == null) {
            getFreeCancellation().setVisibility(8);
            return;
        }
        getPriceDetailItemContainer().addView(this.inflater.inflate(C15181R.layout.price_detail_container_divider, (ViewGroup) getPriceDetailItemContainer(), false));
        C30306b.m90561a(getFreeCancellation(), footer);
        getFreeCancellation().setTextColor(C0149a.getColor(getContext(), C18515R.color.typography__heading_300__text_color));
        getFreeCancellation().setTextAppearance(C18515R.style.TextTypographyHeading7);
    }

    @SuppressLint({"InflateParams"})
    private final void addSectionViews(LinearLayout container, List<PriceDetailSection> priceDetails) {
        container.removeAllViews();
        if (priceDetails != null) {
            int i14 = 0;
            for (Object obj : priceDetails) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                PriceDetailSection priceDetailSection = (PriceDetailSection) obj;
                View viewInflate = this.inflater.inflate(C15181R.layout.price_detail_section, (ViewGroup) null);
                View viewFindViewById = viewInflate.findViewById(C15181R.id.section_heading);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                C30306b.m90561a((TextView) viewFindViewById, priceDetailSection.getHeading());
                LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C15181R.id.section_items);
                List<PriceDetailItem> items = priceDetailSection.getItems();
                if (items != null) {
                    for (PriceDetailItem priceDetailItem : items) {
                        View viewInflate2 = this.inflater.inflate(C15181R.layout.price_detail_container_item, (ViewGroup) null);
                        View viewFindViewById2 = viewInflate2.findViewById(C15181R.id.price_item_title);
                        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                        C30306b.m90561a((TextView) viewFindViewById2, priceDetailItem.getTitle());
                        View viewFindViewById3 = viewInflate2.findViewById(C15181R.id.price_item_subtitle);
                        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                        TextView textView = (TextView) viewFindViewById3;
                        List<String> subTitle = priceDetailItem.getSubTitle();
                        C30306b.m90561a(textView, subTitle != null ? (String) CollectionsKt.firstOrNull(subTitle) : null);
                        View viewFindViewById4 = viewInflate2.findViewById(C15181R.id.price_item_price);
                        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                        C30306b.m90561a((TextView) viewFindViewById4, priceDetailItem.getPrice());
                        linearLayout.addView(viewInflate2);
                    }
                }
                PriceDetailItem footer = priceDetailSection.getFooter();
                if ((footer != null ? footer.getTitle() : null) != null) {
                    View viewInflate3 = this.inflater.inflate(C15181R.layout.price_detail_container_item_footer, (ViewGroup) null);
                    View viewFindViewById5 = viewInflate3.findViewById(C15181R.id.price_item_title);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                    TextView textView2 = (TextView) viewFindViewById5;
                    PriceDetailItem footer2 = priceDetailSection.getFooter();
                    C30306b.m90561a(textView2, footer2 != null ? footer2.getTitle() : null);
                    View viewFindViewById6 = viewInflate3.findViewById(C15181R.id.price_item_price);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                    TextView textView3 = (TextView) viewFindViewById6;
                    PriceDetailItem footer3 = priceDetailSection.getFooter();
                    C30306b.m90561a(textView3, footer3 != null ? footer3.getPrice() : null);
                    linearLayout.addView(viewInflate3);
                }
                if (i14 != priceDetails.size() - 1) {
                    linearLayout.addView(this.inflater.inflate(C15181R.layout.price_detail_container_divider, (ViewGroup) null));
                }
                container.addView(viewInflate);
                i14 = i15;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindViewModel$lambda$3$lambda$1$lambda$0(PriceDetailViewModel priceDetailViewModel) {
        C78332b<Unit> bookButtonClicked = priceDetailViewModel.getBookButtonClicked();
        Unit unit = Unit.f159932a;
        bookButtonClicked.onNext(unit);
        return unit;
    }

    private final TextView getDisclaimerTextView() {
        return (TextView) this.disclaimerTextView.getValue(this, $$delegatedProperties[5]);
    }

    private final TextView getFreeCancellation() {
        return (TextView) this.freeCancellation.getValue(this, $$delegatedProperties[4]);
    }

    private final LinearLayout getPriceDetailItemContainer() {
        return (LinearLayout) this.priceDetailItemContainer.getValue(this, $$delegatedProperties[2]);
    }

    private final LinearLayout getPricePresentationDetailItemContainer() {
        return (LinearLayout) this.pricePresentationDetailItemContainer.getValue(this, $$delegatedProperties[1]);
    }

    private final TextView getRoomHeading() {
        return (TextView) this.roomHeading.getValue(this, $$delegatedProperties[3]);
    }

    private final ConstraintLayout getRootView() {
        return (ConstraintLayout) this.rootView.getValue(this, $$delegatedProperties[0]);
    }

    public final void bindViewModel(@NotNull final PriceDetailViewModel viewModel) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        PriceDetailsData priceDetailsData = viewModel.getPriceDetailsData();
        if (priceDetailsData != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            PriceDetailsLineItemCard priceDetailsLineItemCard = new PriceDetailsLineItemCard(context);
            priceDetailsLineItemCard.setContent(priceDetailsData, new Function0() { // from class: com.expedia.hotels.infosite.pricebreakdown.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PriceDetailView.bindViewModel$lambda$3$lambda$1$lambda$0(viewModel);
                }
            });
            getRootView().setPadding(0, 0, 0, 0);
            getPricePresentationDetailItemContainer().addView(priceDetailsLineItemCard);
            return;
        }
        HotelRate.HotelPriceBreakDown hotelPriceBreakDown = viewModel.getHotelPriceBreakDown();
        if (hotelPriceBreakDown != null) {
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(C18515R.dimen.spacing__4x);
            getRootView().setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, dimensionPixelOffset);
            C30306b.m90561a(getRoomHeading(), hotelPriceBreakDown.roomHeading);
            addSectionViews(getPriceDetailItemContainer(), hotelPriceBreakDown.sections);
            C30306b.m90561a(getDisclaimerTextView(), hotelPriceBreakDown.disclaimerMessage);
            addFooter(viewModel, hotelPriceBreakDown.footer);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.compositeDisposable.m264282e();
    }
}
