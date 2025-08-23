package com.expedia.bookings.itin.triplist;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.itin.common.ITripProductOptionsViewModel;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripProductOptionsView.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0012\u0010\u000bR\u001b\u0010\u0014\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0019\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b\u001e\u0010\u0017R\u001b\u0010 \u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\r\u001a\u0004\b!\u0010\u001bR\u001b\u0010#\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\r\u001a\u0004\b$\u0010\u0017R\u001b\u0010&\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\r\u001a\u0004\b'\u0010\u001bR+\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020*8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/itin/triplist/TripProductOptionsView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "rateHotelDivider", "Landroid/view/View;", "getRateHotelDivider", "()Landroid/view/View;", "rateHotelDivider$delegate", "Lkotlin/properties/ReadOnlyProperty;", "viewReceiptDivider", "getViewReceiptDivider", "viewReceiptDivider$delegate", "bookAgainDivider", "getBookAgainDivider", "bookAgainDivider$delegate", "rateYourHotelTextView", "Lcom/eg/android/ui/components/TextView;", "getRateYourHotelTextView", "()Lcom/eg/android/ui/components/TextView;", "rateYourHotelTextView$delegate", "rateYourHotelButton", "getRateYourHotelButton", "()Landroid/widget/LinearLayout;", "rateYourHotelButton$delegate", "viewReceiptTextView", "getViewReceiptTextView", "viewReceiptTextView$delegate", "viewReceiptButton", "getViewReceiptButton", "viewReceiptButton$delegate", "bookAgainTextView", "getBookAgainTextView", "bookAgainTextView$delegate", "bookAgainButton", "getBookAgainButton", "bookAgainButton$delegate", "<set-?>", "Lcom/expedia/bookings/itin/common/ITripProductOptionsViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/common/ITripProductOptionsViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/common/ITripProductOptionsViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TripProductOptionsView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(TripProductOptionsView.class, "rateHotelDivider", "getRateHotelDivider()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(TripProductOptionsView.class, "viewReceiptDivider", "getViewReceiptDivider()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(TripProductOptionsView.class, "bookAgainDivider", "getBookAgainDivider()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(TripProductOptionsView.class, "rateYourHotelTextView", "getRateYourHotelTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(TripProductOptionsView.class, "rateYourHotelButton", "getRateYourHotelButton()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(TripProductOptionsView.class, "viewReceiptTextView", "getViewReceiptTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(TripProductOptionsView.class, "viewReceiptButton", "getViewReceiptButton()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(TripProductOptionsView.class, "bookAgainTextView", "getBookAgainTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(TripProductOptionsView.class, "bookAgainButton", "getBookAgainButton()Landroid/widget/LinearLayout;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(TripProductOptionsView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/common/ITripProductOptionsViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: bookAgainButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bookAgainButton;

    /* renamed from: bookAgainDivider$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bookAgainDivider;

    /* renamed from: bookAgainTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bookAgainTextView;

    /* renamed from: rateHotelDivider$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rateHotelDivider;

    /* renamed from: rateYourHotelButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rateYourHotelButton;

    /* renamed from: rateYourHotelTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rateYourHotelTextView;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* renamed from: viewReceiptButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty viewReceiptButton;

    /* renamed from: viewReceiptDivider$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty viewReceiptDivider;

    /* renamed from: viewReceiptTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty viewReceiptTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripProductOptionsView(@NotNull Context context, @NotNull AttributeSet attr) {
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.rateHotelDivider = KotterKnifeKt.bindView(this, C9867R.id.trip_folder_overview_rate_hotel_divider);
        this.viewReceiptDivider = KotterKnifeKt.bindView(this, C9867R.id.trip_folder_overview_view_receipt_divider);
        this.bookAgainDivider = KotterKnifeKt.bindView(this, C9867R.id.trip_folder_overview_book_again_divider);
        this.rateYourHotelTextView = KotterKnifeKt.bindView(this, C9867R.id.rate_your_hotel_past_trips);
        this.rateYourHotelButton = KotterKnifeKt.bindView(this, C9867R.id.rate_your_hotel_past_trips_button);
        this.viewReceiptTextView = KotterKnifeKt.bindView(this, C9867R.id.view_receipt_past_trips);
        this.viewReceiptButton = KotterKnifeKt.bindView(this, C9867R.id.view_receipt_past_trips_button);
        this.bookAgainTextView = KotterKnifeKt.bindView(this, C9867R.id.book_again_hotel_past_trips);
        this.bookAgainButton = KotterKnifeKt.bindView(this, C9867R.id.book_again_hotel_past_trips_button);
        this.viewModel = new NotNullObservableProperty<ITripProductOptionsViewModel>() { // from class: com.expedia.bookings.itin.triplist.TripProductOptionsView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(ITripProductOptionsViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                ITripProductOptionsViewModel iTripProductOptionsViewModel = newValue;
                ObservableViewExtensionsKt.subscribeVisibility(iTripProductOptionsViewModel.getRateYourHotelVisibilitySubject(), this.this$0.getRateYourHotelButton());
                ObservableViewExtensionsKt.subscribeVisibility(iTripProductOptionsViewModel.getRateYourHotelVisibilitySubject(), this.this$0.getRateHotelDivider());
                ObservableViewExtensionsKt.subscribeVisibility(iTripProductOptionsViewModel.getViewReceiptVisibilitySubject(), this.this$0.getViewReceiptButton());
                ObservableViewExtensionsKt.subscribeVisibility(iTripProductOptionsViewModel.getViewReceiptVisibilitySubject(), this.this$0.getViewReceiptDivider());
                ObservableViewExtensionsKt.subscribeVisibility(iTripProductOptionsViewModel.getBookAgainVisibilitySubject(), this.this$0.getBookAgainButton());
                ObservableViewExtensionsKt.subscribeVisibility(iTripProductOptionsViewModel.getBookAgainVisibilitySubject(), this.this$0.getBookAgainDivider());
                ViewExtensionsKt.appendRoleContDesc(this.this$0.getRateYourHotelTextView(), this.this$0.getRateYourHotelTextView().getText().toString(), C10001R.string.accessibility_cont_desc_role_button);
                ViewExtensionsKt.appendRoleContDesc(this.this$0.getViewReceiptTextView(), this.this$0.getViewReceiptTextView().getText().toString(), C10001R.string.accessibility_cont_desc_role_button);
                ViewExtensionsKt.appendRoleContDesc(this.this$0.getBookAgainTextView(), this.this$0.getBookAgainTextView().getText().toString(), C10001R.string.accessibility_cont_desc_role_button);
                ViewOnClickExtensionsKt.subscribeOnClick(this.this$0.getRateYourHotelButton(), iTripProductOptionsViewModel.getReviewSubmissionClickSubject());
                ViewOnClickExtensionsKt.subscribeOnClick(this.this$0.getViewReceiptButton(), iTripProductOptionsViewModel.getViewReceiptClickSubject());
                ViewOnClickExtensionsKt.subscribeOnClick(this.this$0.getBookAgainButton(), iTripProductOptionsViewModel.getBookAgainClickSubject());
            }
        };
        View.inflate(context, C9867R.layout.trip_product_overview_items, this);
    }

    @NotNull
    public final LinearLayout getBookAgainButton() {
        return (LinearLayout) this.bookAgainButton.getValue(this, $$delegatedProperties[8]);
    }

    @NotNull
    public final View getBookAgainDivider() {
        return (View) this.bookAgainDivider.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final TextView getBookAgainTextView() {
        return (TextView) this.bookAgainTextView.getValue(this, $$delegatedProperties[7]);
    }

    @NotNull
    public final View getRateHotelDivider() {
        return (View) this.rateHotelDivider.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final LinearLayout getRateYourHotelButton() {
        return (LinearLayout) this.rateYourHotelButton.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final TextView getRateYourHotelTextView() {
        return (TextView) this.rateYourHotelTextView.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final ITripProductOptionsViewModel getViewModel() {
        return (ITripProductOptionsViewModel) this.viewModel.getValue(this, $$delegatedProperties[9]);
    }

    @NotNull
    public final LinearLayout getViewReceiptButton() {
        return (LinearLayout) this.viewReceiptButton.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final View getViewReceiptDivider() {
        return (View) this.viewReceiptDivider.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getViewReceiptTextView() {
        return (TextView) this.viewReceiptTextView.getValue(this, $$delegatedProperties[5]);
    }

    public final void setViewModel(@NotNull ITripProductOptionsViewModel iTripProductOptionsViewModel) {
        Intrinsics.checkNotNullParameter(iTripProductOptionsViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[9], iTripProductOptionsViewModel);
    }
}
