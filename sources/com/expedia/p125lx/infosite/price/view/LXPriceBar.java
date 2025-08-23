package com.expedia.p125lx.infosite.price.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.price.viewmodel.LXPriceBarViewModel;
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
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: LXPriceBar.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/lx/infosite/price/view/LXPriceBar;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "selectTicketsBarUDSButton", "Lcom/expedia/android/design/component/UDSButton;", "getSelectTicketsBarUDSButton", "()Lcom/expedia/android/design/component/UDSButton;", "selectTicketsBarUDSButton$delegate", "Lkotlin/properties/ReadOnlyProperty;", "<set-?>", "Lcom/expedia/lx/infosite/price/viewmodel/LXPriceBarViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/lx/infosite/price/viewmodel/LXPriceBarViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/price/viewmodel/LXPriceBarViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXPriceBar extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXPriceBar.class, "selectTicketsBarUDSButton", "getSelectTicketsBarUDSButton()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXPriceBar.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/price/viewmodel/LXPriceBarViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: selectTicketsBarUDSButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty selectTicketsBarUDSButton;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXPriceBar(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.selectTicketsBarUDSButton = KotterKnifeKt.bindView(this, C16007R.id.lx_select_ticket_button);
        View.inflate(context, C16007R.layout.lx_select_ticket_button, this);
        this.viewModel = new NotNullObservableProperty<LXPriceBarViewModel>() { // from class: com.expedia.lx.infosite.price.view.LXPriceBar$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXPriceBarViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                LXPriceBarViewModel lXPriceBarViewModel = newValue;
                if (lXPriceBarViewModel.shouldShowSeeTicketsCTAVariantEGTnL()) {
                    this.this$0.getSelectTicketsBarUDSButton().setTextFromStringResource(C10001R.string.lx_find_ticket);
                }
                C78332b<CharSequence> priceStringStream = lXPriceBarViewModel.getPriceStringStream();
                final LXPriceBar lXPriceBar = this.this$0;
                priceStringStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.price.view.LXPriceBar$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(CharSequence charSequence) {
                        lXPriceBar.getSelectTicketsBarUDSButton().setSubText(charSequence);
                    }
                });
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSButton getSelectTicketsBarUDSButton() {
        return (UDSButton) this.selectTicketsBarUDSButton.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final LXPriceBarViewModel getViewModel() {
        return (LXPriceBarViewModel) this.viewModel.getValue(this, $$delegatedProperties[1]);
    }

    public final void setViewModel(@NotNull LXPriceBarViewModel lXPriceBarViewModel) {
        Intrinsics.checkNotNullParameter(lXPriceBarViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[1], lXPriceBarViewModel);
    }
}
