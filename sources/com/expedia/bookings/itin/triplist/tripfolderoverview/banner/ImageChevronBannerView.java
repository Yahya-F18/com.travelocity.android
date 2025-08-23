package com.expedia.bookings.itin.triplist.tripfolderoverview.banner;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.expedia.android.design.component.UDSCardView;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.android.trips.C9867R;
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

/* compiled from: ImageChevronBannerView.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0002R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\r\u001a\u0004\b\u001c\u0010\u0019R+\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/itin/triplist/tripfolderoverview/banner/ImageChevronBannerView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bannerTitle", "Lcom/eg/android/ui/components/TextView;", "getBannerTitle", "()Lcom/eg/android/ui/components/TextView;", "bannerTitle$delegate", "Lkotlin/properties/ReadOnlyProperty;", "bannerSubtitle", "getBannerSubtitle", "bannerSubtitle$delegate", "cardView", "Lcom/expedia/android/design/component/UDSCardView;", "getCardView", "()Lcom/expedia/android/design/component/UDSCardView;", "cardView$delegate", "leftImageView", "Landroid/widget/ImageView;", "getLeftImageView", "()Landroid/widget/ImageView;", "leftImageView$delegate", "fallBackImageView", "getFallBackImageView", "fallBackImageView$delegate", "<set-?>", "Lcom/expedia/bookings/itin/triplist/tripfolderoverview/banner/ImageChevronBannerViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/triplist/tripfolderoverview/banner/ImageChevronBannerViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/triplist/tripfolderoverview/banner/ImageChevronBannerViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "updateFallbackImageView", "", "fallbackDrawable", "Landroid/graphics/drawable/Drawable;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ImageChevronBannerView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ImageChevronBannerView.class, "bannerTitle", "getBannerTitle()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ImageChevronBannerView.class, "bannerSubtitle", "getBannerSubtitle()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ImageChevronBannerView.class, "cardView", "getCardView()Lcom/expedia/android/design/component/UDSCardView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ImageChevronBannerView.class, "leftImageView", "getLeftImageView()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ImageChevronBannerView.class, "fallBackImageView", "getFallBackImageView()Landroid/widget/ImageView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(ImageChevronBannerView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/triplist/tripfolderoverview/banner/ImageChevronBannerViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: bannerSubtitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bannerSubtitle;

    /* renamed from: bannerTitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bannerTitle;

    /* renamed from: cardView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty cardView;

    /* renamed from: fallBackImageView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty fallBackImageView;

    /* renamed from: leftImageView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty leftImageView;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageChevronBannerView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.bannerTitle = KotterKnifeKt.bindView(this, C9867R.id.image_chevron_banner_title);
        this.bannerSubtitle = KotterKnifeKt.bindView(this, C9867R.id.image_chevron_banner_subtitle);
        this.cardView = KotterKnifeKt.bindView(this, C9867R.id.image_chevron_card_view);
        this.leftImageView = KotterKnifeKt.bindView(this, C9867R.id.image_chevron_banner_left_image);
        this.fallBackImageView = KotterKnifeKt.bindView(this, C9867R.id.image_chevron_banner_fallback_image);
        this.viewModel = new NotNullObservableProperty<ImageChevronBannerViewModel>() { // from class: com.expedia.bookings.itin.triplist.tripfolderoverview.banner.ImageChevronBannerView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(ImageChevronBannerViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final ImageChevronBannerViewModel imageChevronBannerViewModel = newValue;
                TextViewExtensionsKt.setTextAndVisibility(this.this$0.getBannerTitle(), imageChevronBannerViewModel.getAttachCardContent().getTitle());
                this.this$0.getBannerSubtitle().setText(imageChevronBannerViewModel.getAttachCardContent().getText());
                if (imageChevronBannerViewModel.getShouldUseFallbackImage()) {
                    this.this$0.updateFallbackImageView(imageChevronBannerViewModel.getFallbackDrawable());
                } else {
                    this.this$0.getLeftImageView().setImageDrawable(imageChevronBannerViewModel.getLeftIconDrawable());
                }
                this.this$0.getCardView().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.itin.triplist.tripfolderoverview.banner.ImageChevronBannerView$viewModel$2$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        imageChevronBannerViewModel.handleClick();
                    }
                });
                this.this$0.getCardView().setContentDescription(imageChevronBannerViewModel.getContentDescription());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getBannerSubtitle() {
        return (TextView) this.bannerSubtitle.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getBannerTitle() {
        return (TextView) this.bannerTitle.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSCardView getCardView() {
        return (UDSCardView) this.cardView.getValue(this, $$delegatedProperties[2]);
    }

    private final ImageView getFallBackImageView() {
        return (ImageView) this.fallBackImageView.getValue(this, $$delegatedProperties[4]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getLeftImageView() {
        return (ImageView) this.leftImageView.getValue(this, $$delegatedProperties[3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateFallbackImageView(Drawable fallbackDrawable) {
        getLeftImageView().setVisibility(8);
        getFallBackImageView().setVisibility(0);
        getFallBackImageView().setImageDrawable(fallbackDrawable);
    }

    @NotNull
    public final ImageChevronBannerViewModel getViewModel() {
        return (ImageChevronBannerViewModel) this.viewModel.getValue(this, $$delegatedProperties[5]);
    }

    public final void setViewModel(@NotNull ImageChevronBannerViewModel imageChevronBannerViewModel) {
        Intrinsics.checkNotNullParameter(imageChevronBannerViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[5], imageChevronBannerViewModel);
    }
}
