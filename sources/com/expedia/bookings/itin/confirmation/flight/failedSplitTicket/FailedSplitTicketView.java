package com.expedia.bookings.itin.confirmation.flight.failedSplitTicket;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.android.design.component.UDSBanner;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.components.core.views.EGDSLink;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: FailedSplitTicketView.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/flight/failedSplitTicket/FailedSplitTicketView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "failureBanner", "Lcom/expedia/android/design/component/UDSBanner;", "getFailureBanner", "()Lcom/expedia/android/design/component/UDSBanner;", "failureBanner$delegate", "Lkotlin/properties/ReadOnlyProperty;", "retryLink", "Lcom/expediagroup/egds/components/core/views/EGDSLink;", "getRetryLink", "()Lcom/expediagroup/egds/components/core/views/EGDSLink;", "retryLink$delegate", "<set-?>", "Lcom/expedia/bookings/itin/confirmation/flight/failedSplitTicket/FailedSplitTicketViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/confirmation/flight/failedSplitTicket/FailedSplitTicketViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/confirmation/flight/failedSplitTicket/FailedSplitTicketViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FailedSplitTicketView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(FailedSplitTicketView.class, "failureBanner", "getFailureBanner()Lcom/expedia/android/design/component/UDSBanner;", 0)), Reflection.m123848l(new PropertyReference1Impl(FailedSplitTicketView.class, "retryLink", "getRetryLink()Lcom/expediagroup/egds/components/core/views/EGDSLink;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(FailedSplitTicketView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/confirmation/flight/failedSplitTicket/FailedSplitTicketViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: failureBanner$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty failureBanner;

    /* renamed from: retryLink$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty retryLink;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FailedSplitTicketView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.failureBanner = KotterKnifeKt.bindView(this, C9867R.id.failed_split_ticket_banner);
        this.retryLink = KotterKnifeKt.bindView(this, C9867R.id.failed_split_ticket_retry_link);
        this.viewModel = new NotNullObservableProperty<FailedSplitTicketViewModel>() { // from class: com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.FailedSplitTicketView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(FailedSplitTicketViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final FailedSplitTicketViewModel failedSplitTicketViewModel = newValue;
                final FailedSplitTicketView failedSplitTicketView = this.this$0;
                failedSplitTicketViewModel.setSetBannerText(new Function1<CharSequence, Unit>() { // from class: com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.FailedSplitTicketView$viewModel$2$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(CharSequence charSequence) {
                        invoke2(charSequence);
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(CharSequence it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        failedSplitTicketView.getFailureBanner().setBody(it);
                    }
                });
                this.this$0.getRetryLink().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.FailedSplitTicketView$viewModel$2$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        failedSplitTicketViewModel.onRebookLinkClicked();
                    }
                });
                final FailedSplitTicketView failedSplitTicketView2 = this.this$0;
                failedSplitTicketViewModel.setShowRebookLink(new Function0<Unit>() { // from class: com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.FailedSplitTicketView$viewModel$2$3
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        failedSplitTicketView2.getRetryLink().setVisibility(0);
                    }
                });
            }
        };
    }

    @NotNull
    public final UDSBanner getFailureBanner() {
        return (UDSBanner) this.failureBanner.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final EGDSLink getRetryLink() {
        return (EGDSLink) this.retryLink.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final FailedSplitTicketViewModel getViewModel() {
        return (FailedSplitTicketViewModel) this.viewModel.getValue(this, $$delegatedProperties[2]);
    }

    public final void setViewModel(@NotNull FailedSplitTicketViewModel failedSplitTicketViewModel) {
        Intrinsics.checkNotNullParameter(failedSplitTicketViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[2], failedSplitTicketViewModel);
    }
}
