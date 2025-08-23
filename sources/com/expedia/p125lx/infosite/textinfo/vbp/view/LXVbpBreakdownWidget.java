package com.expedia.p125lx.infosite.textinfo.vbp.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.textinfo.vbp.VbpPriceBreakdownInfo;
import com.expedia.p125lx.infosite.textinfo.vbp.viewmodel.LXVbpBreakdownViewModel;
import com.expedia.util.NotNullObservableProperty;
import java.util.Iterator;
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
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: LXVbpBreakdownWidget.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0012\u0010\u0013R+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00168F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\""}, m122960d2 = {"Lcom/expedia/lx/infosite/textinfo/vbp/view/LXVbpBreakdownWidget;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "title", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "title$delegate", "Lkotlin/properties/ReadOnlyProperty;", "date", "getDate", "date$delegate", "priceContainer", "getPriceContainer", "()Landroid/widget/LinearLayout;", "priceContainer$delegate", "<set-?>", "Lcom/expedia/lx/infosite/textinfo/vbp/viewmodel/LXVbpBreakdownViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/lx/infosite/textinfo/vbp/viewmodel/LXVbpBreakdownViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/textinfo/vbp/viewmodel/LXVbpBreakdownViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getPriceRowView", "Landroid/view/View;", "priceInfo", "Lcom/expedia/lx/infosite/textinfo/vbp/VbpPriceBreakdownInfo;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXVbpBreakdownWidget extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXVbpBreakdownWidget.class, "title", "getTitle()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXVbpBreakdownWidget.class, "date", "getDate()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXVbpBreakdownWidget.class, "priceContainer", "getPriceContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXVbpBreakdownWidget.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/textinfo/vbp/viewmodel/LXVbpBreakdownViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: date$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty date;

    /* renamed from: priceContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceContainer;

    /* renamed from: title$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty title;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXVbpBreakdownWidget(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.title = KotterKnifeKt.bindView(this, C16007R.id.vbp_breakdown_title);
        this.date = KotterKnifeKt.bindView(this, C16007R.id.vbp_breakdown_date);
        this.priceContainer = KotterKnifeKt.bindView(this, C16007R.id.vbp_breakdown_container);
        this.viewModel = new NotNullObservableProperty<LXVbpBreakdownViewModel>() { // from class: com.expedia.lx.infosite.textinfo.vbp.view.LXVbpBreakdownWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXVbpBreakdownViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                LXVbpBreakdownViewModel lXVbpBreakdownViewModel = newValue;
                ObservableViewExtensionsKt.subscribeTextAndVisibility(lXVbpBreakdownViewModel.getTitleStream(), this.this$0.getTitle());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(lXVbpBreakdownViewModel.getDateStream(), this.this$0.getDate());
                C78332b<List<VbpPriceBreakdownInfo>> priceBreakdownStream = lXVbpBreakdownViewModel.getPriceBreakdownStream();
                final LXVbpBreakdownWidget lXVbpBreakdownWidget = this.this$0;
                priceBreakdownStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.textinfo.vbp.view.LXVbpBreakdownWidget$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<VbpPriceBreakdownInfo> list) {
                        lXVbpBreakdownWidget.getPriceContainer().removeAllViews();
                        Intrinsics.m123812g(list);
                        LXVbpBreakdownWidget lXVbpBreakdownWidget2 = lXVbpBreakdownWidget;
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            lXVbpBreakdownWidget2.getPriceContainer().addView(lXVbpBreakdownWidget2.getPriceRowView((VbpPriceBreakdownInfo) it.next()));
                        }
                    }
                });
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getDate() {
        return (TextView) this.date.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout getPriceContainer() {
        return (LinearLayout) this.priceContainer.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getPriceRowView(VbpPriceBreakdownInfo priceInfo) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C16007R.layout.vbp_breakdown_row, (ViewGroup) getPriceContainer(), false);
        TextView textView = (TextView) viewInflate.findViewById(C16007R.id.vbp_ticket_count);
        TextView textView2 = (TextView) viewInflate.findViewById(C16007R.id.vbp_ticket_price);
        String formattedTicketCount = getViewModel().getFormattedTicketCount(priceInfo.getTicketCount());
        textView.setText(formattedTicketCount);
        textView2.setText(priceInfo.getPerTicketPrice());
        viewInflate.setContentDescription(getViewModel().getPriceRowContDesc(priceInfo.getPerTicketPrice(), formattedTicketCount));
        Intrinsics.m123812g(viewInflate);
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getTitle() {
        return (TextView) this.title.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final LXVbpBreakdownViewModel getViewModel() {
        return (LXVbpBreakdownViewModel) this.viewModel.getValue(this, $$delegatedProperties[3]);
    }

    public final void setViewModel(@NotNull LXVbpBreakdownViewModel lXVbpBreakdownViewModel) {
        Intrinsics.checkNotNullParameter(lXVbpBreakdownViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[3], lXVbpBreakdownViewModel);
    }
}
