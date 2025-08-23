package com.expedia.bookings.itin.confirmation.earnedmessaging;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.imageloader.SVGImageLoader;
import com.expedia.bookings.utils.EGImageLoader;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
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

/* compiled from: ItinConfirmationEarnedMessagingView.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/earnedmessaging/ItinConfirmationEarnedMessagingView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "earnedMessagingTextView", "Landroid/widget/TextView;", "getEarnedMessagingTextView", "()Landroid/widget/TextView;", "earnedMessagingTextView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "earnedMessagingLogoView", "Landroid/widget/ImageView;", "getEarnedMessagingLogoView", "()Landroid/widget/ImageView;", "earnedMessagingLogoView$delegate", "<set-?>", "Lcom/expedia/bookings/itin/confirmation/earnedmessaging/ItinConfirmationEarnedMessagingViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/confirmation/earnedmessaging/ItinConfirmationEarnedMessagingViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/confirmation/earnedmessaging/ItinConfirmationEarnedMessagingViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinConfirmationEarnedMessagingView extends FrameLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ItinConfirmationEarnedMessagingView.class, "earnedMessagingTextView", "getEarnedMessagingTextView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ItinConfirmationEarnedMessagingView.class, "earnedMessagingLogoView", "getEarnedMessagingLogoView()Landroid/widget/ImageView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(ItinConfirmationEarnedMessagingView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/confirmation/earnedmessaging/ItinConfirmationEarnedMessagingViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: earnedMessagingLogoView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty earnedMessagingLogoView;

    /* renamed from: earnedMessagingTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty earnedMessagingTextView;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItinConfirmationEarnedMessagingView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.earnedMessagingTextView = KotterKnifeKt.bindView(this, C9867R.id.earnedMessagingText);
        this.earnedMessagingLogoView = KotterKnifeKt.bindView(this, C9867R.id.earnedMessagingLogo);
        this.viewModel = new NotNullObservableProperty<ItinConfirmationEarnedMessagingViewModel>() { // from class: com.expedia.bookings.itin.confirmation.earnedmessaging.ItinConfirmationEarnedMessagingView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(ItinConfirmationEarnedMessagingViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                ItinConfirmationEarnedMessagingViewModel itinConfirmationEarnedMessagingViewModel = newValue;
                this.this$0.getEarnedMessagingTextView().setText(itinConfirmationEarnedMessagingViewModel.getEarnedMessagingText());
                EGImageLoader.DefaultImpls.load$default(SVGImageLoader.INSTANCE, this.this$0.getEarnedMessagingLogoView(), itinConfirmationEarnedMessagingViewModel.getEarnedMessagingLogo(), null, null, 12, null);
                itinConfirmationEarnedMessagingViewModel.trackEarnedMessagingImpression();
            }
        };
    }

    @NotNull
    public final ImageView getEarnedMessagingLogoView() {
        return (ImageView) this.earnedMessagingLogoView.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getEarnedMessagingTextView() {
        return (TextView) this.earnedMessagingTextView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final ItinConfirmationEarnedMessagingViewModel getViewModel() {
        return (ItinConfirmationEarnedMessagingViewModel) this.viewModel.getValue(this, $$delegatedProperties[2]);
    }

    public final void setViewModel(@NotNull ItinConfirmationEarnedMessagingViewModel itinConfirmationEarnedMessagingViewModel) {
        Intrinsics.checkNotNullParameter(itinConfirmationEarnedMessagingViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[2], itinConfirmationEarnedMessagingViewModel);
    }
}
