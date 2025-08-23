package com.expedia.bookings.itin.triplist;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.imageloader.PicassoTransformation;
import com.expedia.bookings.itin.common.TripProductItemViewModel;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: TripProductItemView.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0014\u0010\u0011R\u001b\u0010\u0016\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0017\u0010\u0011R\u001b\u0010\u0019\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\r\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001e\u001a\u00020\u001f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\r\u001a\u0004\b \u0010!R\u001b\u0010#\u001a\u00020$8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\r\u001a\u0004\b%\u0010&R+\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020)8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/itin/triplist/TripProductItemView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "productIcon", "Landroid/widget/ImageView;", "getProductIcon", "()Landroid/widget/ImageView;", "productIcon$delegate", "Lkotlin/properties/ReadOnlyProperty;", "productTitle", "Lcom/eg/android/ui/components/TextView;", "getProductTitle", "()Lcom/eg/android/ui/components/TextView;", "productTitle$delegate", "productSubtitle", "getProductSubtitle", "productSubtitle$delegate", "bannerText", "getBannerText", "bannerText$delegate", "tripProductOptions", "Lcom/expedia/bookings/itin/triplist/TripProductOptionsView;", "getTripProductOptions", "()Lcom/expedia/bookings/itin/triplist/TripProductOptionsView;", "tripProductOptions$delegate", "productDescriptionDivider", "Landroid/view/View;", "getProductDescriptionDivider", "()Landroid/view/View;", "productDescriptionDivider$delegate", "productDescriptionContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getProductDescriptionContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "productDescriptionContainer$delegate", "<set-?>", "Lcom/expedia/bookings/itin/common/TripProductItemViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/common/TripProductItemViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/common/TripProductItemViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TripProductItemView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(TripProductItemView.class, "productIcon", "getProductIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(TripProductItemView.class, "productTitle", "getProductTitle()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(TripProductItemView.class, "productSubtitle", "getProductSubtitle()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(TripProductItemView.class, "bannerText", "getBannerText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(TripProductItemView.class, "tripProductOptions", "getTripProductOptions()Lcom/expedia/bookings/itin/triplist/TripProductOptionsView;", 0)), Reflection.m123848l(new PropertyReference1Impl(TripProductItemView.class, "productDescriptionDivider", "getProductDescriptionDivider()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(TripProductItemView.class, "productDescriptionContainer", "getProductDescriptionContainer()Landroidx/constraintlayout/widget/ConstraintLayout;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(TripProductItemView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/common/TripProductItemViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: bannerText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bannerText;

    /* renamed from: productDescriptionContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty productDescriptionContainer;

    /* renamed from: productDescriptionDivider$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty productDescriptionDivider;

    /* renamed from: productIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty productIcon;

    /* renamed from: productSubtitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty productSubtitle;

    /* renamed from: productTitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty productTitle;

    /* renamed from: tripProductOptions$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tripProductOptions;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripProductItemView(@NotNull final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.productIcon = KotterKnifeKt.bindView(this, C9867R.id.trip_product_item_icon);
        this.productTitle = KotterKnifeKt.bindView(this, C9867R.id.trip_product_item_title);
        this.productSubtitle = KotterKnifeKt.bindView(this, C9867R.id.trip_product_item_subtitle);
        this.bannerText = KotterKnifeKt.bindView(this, C9867R.id.past_trip_title);
        this.tripProductOptions = KotterKnifeKt.bindView(this, C9867R.id.trip_product_options);
        this.productDescriptionDivider = KotterKnifeKt.bindView(this, C9867R.id.trip_product_description_divider);
        this.productDescriptionContainer = KotterKnifeKt.bindView(this, C9867R.id.trip_product_description_container);
        this.viewModel = new NotNullObservableProperty<TripProductItemViewModel>() { // from class: com.expedia.bookings.itin.triplist.TripProductItemView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(TripProductItemViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final TripProductItemViewModel tripProductItemViewModel = newValue;
                final TripProductItemView tripProductItemView = this.this$0;
                tripProductItemViewModel.setWidgetVisibilityCompletion(new Function1<Boolean, Unit>() { // from class: com.expedia.bookings.itin.triplist.TripProductItemView$viewModel$2$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(boolean z14) {
                        ViewExtensionsKt.setVisibility(tripProductItemView, z14);
                    }
                });
                final TripProductItemView tripProductItemView2 = this.this$0;
                tripProductItemViewModel.setProductDescriptionVisibilityCompletion(new Function1<Boolean, Unit>() { // from class: com.expedia.bookings.itin.triplist.TripProductItemView$viewModel$2$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(boolean z14) {
                        ViewExtensionsKt.setVisibility(tripProductItemView2.getProductDescriptionDivider(), z14);
                        ViewExtensionsKt.setVisibility(tripProductItemView2.getProductDescriptionContainer(), z14);
                    }
                });
                final TripProductItemView tripProductItemView3 = this.this$0;
                tripProductItemViewModel.setProductContentDescriptionCompletion(new Function1<String, Unit>() { // from class: com.expedia.bookings.itin.triplist.TripProductItemView$viewModel$2$3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String contentDescription) {
                        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
                        com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt.appendRoleContDesc(tripProductItemView3.getProductDescriptionContainer(), contentDescription, C10001R.string.accessibility_cont_desc_role_button);
                    }
                });
                final TripProductItemView tripProductItemView4 = this.this$0;
                tripProductItemViewModel.setTitleCompletion(new Function1<String, Unit>() { // from class: com.expedia.bookings.itin.triplist.TripProductItemView$viewModel$2$4
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String title) {
                        Intrinsics.checkNotNullParameter(title, "title");
                        tripProductItemView4.getProductTitle().setText(title);
                    }
                });
                final TripProductItemView tripProductItemView5 = this.this$0;
                tripProductItemViewModel.setSubtitleCompletion(new Function1<String, Unit>() { // from class: com.expedia.bookings.itin.triplist.TripProductItemView$viewModel$2$5
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String subtitle) {
                        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                        tripProductItemView5.getProductSubtitle().setText(subtitle);
                    }
                });
                final TripProductItemView tripProductItemView6 = this.this$0;
                tripProductItemViewModel.setBannerTextCompletion(new Function1<String, Unit>() { // from class: com.expedia.bookings.itin.triplist.TripProductItemView$viewModel$2$6
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String bannerString) {
                        Intrinsics.checkNotNullParameter(bannerString, "bannerString");
                        TextViewExtensionsKt.setTextAndVisibility(tripProductItemView6.getBannerText(), bannerString);
                        if (StringsKt.m130339n0(bannerString)) {
                            return;
                        }
                        ViewExtensionsKt.setVisibility(tripProductItemView6.getProductDescriptionDivider(), true);
                    }
                });
                final TripProductItemView tripProductItemView7 = this.this$0;
                tripProductItemViewModel.setIconVisibilityCompletion(new Function1<Boolean, Unit>() { // from class: com.expedia.bookings.itin.triplist.TripProductItemView$viewModel$2$7
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(boolean z14) {
                        ViewExtensionsKt.setVisibility(tripProductItemView7.getProductIcon(), z14);
                    }
                });
                final Context context2 = context;
                final TripProductItemView tripProductItemView8 = this.this$0;
                tripProductItemViewModel.setIconCompletion(new Function1<Triple<? extends String, ? extends Integer, ? extends String>, Unit>() { // from class: com.expedia.bookings.itin.triplist.TripProductItemView$viewModel$2$8
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Triple<? extends String, ? extends Integer, ? extends String> triple) {
                        invoke2((Triple<String, Integer, String>) triple);
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Triple<String, Integer, String> triple) {
                        Intrinsics.checkNotNullParameter(triple, "<destruct>");
                        String strM122985a = triple.m122985a();
                        int iIntValue = triple.m122986b().intValue();
                        String strM122987c = triple.m122987c();
                        Drawable drawable = C0149a.getDrawable(context2, iIntValue);
                        int color = C0149a.getColor(context2, C18515R.color.card__icon__fill_color);
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                        }
                        if (strM122985a != null) {
                            tripProductItemViewModel.setImageFromUrlCenterInside(tripProductItemView8.getProductIcon(), strM122985a, drawable, null, (Intrinsics.m123810e(strM122987c, "HOTEL") || Intrinsics.m123810e(strM122987c, "ACTIVITY")) ? PicassoTransformation.ROUNDEDCORNER : null);
                        } else {
                            tripProductItemView8.getProductIcon().setImageDrawable(drawable);
                        }
                    }
                });
                this.this$0.getProductDescriptionContainer().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.itin.triplist.TripProductItemView$viewModel$2$9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        tripProductItemViewModel.onTripFolderProductClick();
                    }
                });
                this.this$0.getTripProductOptions().setViewModel(tripProductItemViewModel.getTripProductOptionsViewModel());
            }
        };
    }

    @NotNull
    public final TextView getBannerText() {
        return (TextView) this.bannerText.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final ConstraintLayout getProductDescriptionContainer() {
        return (ConstraintLayout) this.productDescriptionContainer.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final View getProductDescriptionDivider() {
        return (View) this.productDescriptionDivider.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final ImageView getProductIcon() {
        return (ImageView) this.productIcon.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final TextView getProductSubtitle() {
        return (TextView) this.productSubtitle.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final TextView getProductTitle() {
        return (TextView) this.productTitle.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TripProductOptionsView getTripProductOptions() {
        return (TripProductOptionsView) this.tripProductOptions.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final TripProductItemViewModel getViewModel() {
        return (TripProductItemViewModel) this.viewModel.getValue(this, $$delegatedProperties[7]);
    }

    public final void setViewModel(@NotNull TripProductItemViewModel tripProductItemViewModel) {
        Intrinsics.checkNotNullParameter(tripProductItemViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[7], tripProductItemViewModel);
    }
}
