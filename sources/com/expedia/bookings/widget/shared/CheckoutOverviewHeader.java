package com.expedia.bookings.widget.shared;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.bitmaps.PicassoHelper;
import com.expedia.bookings.androidcommon.bitmaps.PicassoTarget;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.graphics.HeaderBitmapDrawable;
import com.expedia.bookings.utils.ColorBuilder;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.p148vm.BaseCheckoutOverviewViewModel;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18515R;
import com.squareup.picasso.C20383s;
import java.util.List;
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
import p005a3.C0149a;
import vt3.C78331a;
import zs3.InterfaceC88517g;

/* compiled from: CheckoutOverviewHeader.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0002R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0018\u0010\u0011R+\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0011\u0010#\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/widget/shared/CheckoutOverviewHeader;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "checkoutHeaderImage", "Landroid/widget/ImageView;", "getCheckoutHeaderImage", "()Landroid/widget/ImageView;", "setCheckoutHeaderImage", "(Landroid/widget/ImageView;)V", "destinationText", "Landroid/widget/TextView;", "getDestinationText", "()Landroid/widget/TextView;", "destinationText$delegate", "Lkotlin/properties/ReadOnlyProperty;", "checkInOutDates", "getCheckInOutDates", "checkInOutDates$delegate", "travelers", "getTravelers", "travelers$delegate", "<set-?>", "Lcom/expedia/vm/BaseCheckoutOverviewViewModel;", "viewmodel", "getViewmodel", "()Lcom/expedia/vm/BaseCheckoutOverviewViewModel;", "setViewmodel", "(Lcom/expedia/vm/BaseCheckoutOverviewViewModel;)V", "viewmodel$delegate", "Lkotlin/properties/ReadWriteProperty;", "picassoTarget", "Lcom/expedia/bookings/androidcommon/bitmaps/PicassoTarget;", "getPicassoTarget", "()Lcom/expedia/bookings/androidcommon/bitmaps/PicassoTarget;", "applyGradient", "", CarConstants.KEY_DRAWABLE, "Lcom/expedia/bookings/graphics/HeaderBitmapDrawable;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CheckoutOverviewHeader extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(CheckoutOverviewHeader.class, "destinationText", "getDestinationText()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CheckoutOverviewHeader.class, "checkInOutDates", "getCheckInOutDates()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CheckoutOverviewHeader.class, "travelers", "getTravelers()Landroid/widget/TextView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(CheckoutOverviewHeader.class, "viewmodel", "getViewmodel()Lcom/expedia/vm/BaseCheckoutOverviewViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: checkInOutDates$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty checkInOutDates;
    private ImageView checkoutHeaderImage;

    /* renamed from: destinationText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty destinationText;

    @NotNull
    private final PicassoTarget picassoTarget;

    /* renamed from: travelers$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty travelers;

    /* renamed from: viewmodel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewmodel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckoutOverviewHeader(@NotNull final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.destinationText = KotterKnifeKt.bindView(this, C9869R.id.destination);
        this.checkInOutDates = KotterKnifeKt.bindView(this, C9869R.id.check_in_out_dates);
        this.travelers = KotterKnifeKt.bindView(this, C9869R.id.travelers);
        View.inflate(context, C9869R.layout.checkout_overview_header, this);
        setOrientation(1);
        this.viewmodel = new NotNullObservableProperty<BaseCheckoutOverviewViewModel>() { // from class: com.expedia.bookings.widget.shared.CheckoutOverviewHeader$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(BaseCheckoutOverviewViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                BaseCheckoutOverviewViewModel baseCheckoutOverviewViewModel = newValue;
                ObservableViewExtensionsKt.subscribeText(baseCheckoutOverviewViewModel.getCityTitle(), this.this$0.getDestinationText());
                ObservableViewExtensionsKt.subscribeText(baseCheckoutOverviewViewModel.getDatesTitle(), this.this$0.getCheckInOutDates());
                ObservableViewExtensionsKt.subscribeContentDescription(baseCheckoutOverviewViewModel.getDatesTitleContDesc(), this.this$0.getCheckInOutDates());
                ObservableViewExtensionsKt.subscribeText(baseCheckoutOverviewViewModel.getTravelersTitle(), this.this$0.getTravelers());
                C78331a<List<String>> url = baseCheckoutOverviewViewModel.getUrl();
                final Context context2 = context;
                final CheckoutOverviewHeader checkoutOverviewHeader = this.this$0;
                url.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.widget.shared.CheckoutOverviewHeader$viewmodel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<String> list) {
                        new PicassoHelper.Builder(context2).setPlaceholder(C9869R.drawable.confirmation_background).setError(C9869R.drawable.confirmation_background).setTarget(checkoutOverviewHeader.getPicassoTarget()).build().load(list);
                    }
                });
                C78331a<Integer> placeHolderDrawable = baseCheckoutOverviewViewModel.getPlaceHolderDrawable();
                final Context context3 = context;
                final CheckoutOverviewHeader checkoutOverviewHeader2 = this.this$0;
                placeHolderDrawable.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.widget.shared.CheckoutOverviewHeader$viewmodel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Integer num) {
                        HeaderBitmapDrawable headerBitmapDrawable = new HeaderBitmapDrawable();
                        Context context4 = context3;
                        Intrinsics.m123812g(num);
                        Drawable drawable = C0149a.getDrawable(context4, num.intValue());
                        Intrinsics.m123813h(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                        headerBitmapDrawable.setBitmap(((BitmapDrawable) drawable).getBitmap());
                        checkoutOverviewHeader2.applyGradient(headerBitmapDrawable);
                        ImageView checkoutHeaderImage = checkoutOverviewHeader2.getCheckoutHeaderImage();
                        if (checkoutHeaderImage != null) {
                            checkoutHeaderImage.setImageDrawable(headerBitmapDrawable);
                        }
                    }
                });
            }
        };
        this.picassoTarget = new PicassoTarget() { // from class: com.expedia.bookings.widget.shared.CheckoutOverviewHeader$picassoTarget$1
            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onBitmapFailed(Drawable errorDrawable) {
                super.onBitmapFailed(errorDrawable);
            }

            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onBitmapLoaded(Bitmap bitmap, C20383s.e from) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Intrinsics.checkNotNullParameter(from, "from");
                super.onBitmapLoaded(bitmap, from);
                HeaderBitmapDrawable headerBitmapDrawable = new HeaderBitmapDrawable();
                headerBitmapDrawable.setBitmap(bitmap);
                this.this$0.applyGradient(headerBitmapDrawable);
                ImageView checkoutHeaderImage = this.this$0.getCheckoutHeaderImage();
                if (checkoutHeaderImage != null) {
                    checkoutHeaderImage.setImageDrawable(headerBitmapDrawable);
                }
            }

            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onPrepareLoad(Drawable placeHolderDrawable) {
                super.onPrepareLoad(placeHolderDrawable);
                HeaderBitmapDrawable headerBitmapDrawable = new HeaderBitmapDrawable();
                Intrinsics.m123813h(placeHolderDrawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                headerBitmapDrawable.setBitmap(((BitmapDrawable) placeHolderDrawable).getBitmap());
                this.this$0.applyGradient(headerBitmapDrawable);
                ImageView checkoutHeaderImage = this.this$0.getCheckoutHeaderImage();
                if (checkoutHeaderImage != null) {
                    checkoutHeaderImage.setImageDrawable(headerBitmapDrawable);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyGradient(HeaderBitmapDrawable drawable) {
        int color = C0149a.getColor(getContext(), C18515R.color.text_inverse);
        int iBuild = new ColorBuilder(C0149a.getColor(getContext(), C9869R.color.checkout_overview_overlay_background_color)).setAlpha(230).build();
        drawable.setGradient(new int[]{iBuild, iBuild}, new float[]{0.0f, 1.0f});
        getDestinationText().setTextColor(color);
        getCheckInOutDates().setTextColor(color);
    }

    @NotNull
    public final TextView getCheckInOutDates() {
        return (TextView) this.checkInOutDates.getValue(this, $$delegatedProperties[1]);
    }

    public final ImageView getCheckoutHeaderImage() {
        return this.checkoutHeaderImage;
    }

    @NotNull
    public final TextView getDestinationText() {
        return (TextView) this.destinationText.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final PicassoTarget getPicassoTarget() {
        return this.picassoTarget;
    }

    @NotNull
    public final TextView getTravelers() {
        return (TextView) this.travelers.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final BaseCheckoutOverviewViewModel getViewmodel() {
        return (BaseCheckoutOverviewViewModel) this.viewmodel.getValue(this, $$delegatedProperties[3]);
    }

    public final void setCheckoutHeaderImage(ImageView imageView) {
        this.checkoutHeaderImage = imageView;
    }

    public final void setViewmodel(@NotNull BaseCheckoutOverviewViewModel baseCheckoutOverviewViewModel) {
        Intrinsics.checkNotNullParameter(baseCheckoutOverviewViewModel, "<set-?>");
        this.viewmodel.setValue(this, $$delegatedProperties[3], baseCheckoutOverviewViewModel);
    }
}
