package com.expedia.bookings.itin.common;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import com.p063eg.android.p064ui.components.TextView;
import java.util.List;
import kotlin.Deprecated;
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

/* compiled from: ItinPricingAdditionalInfoView.kt */
@Deprecated
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R+\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00178F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/ItinPricingAdditionalInfoView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "toolbar", "Lcom/expedia/bookings/itin/common/WebViewToolbar;", "getToolbar", "()Lcom/expedia/bookings/itin/common/WebViewToolbar;", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "container", "getContainer", "()Landroid/widget/LinearLayout;", "container$delegate", "toolbarViewModel", "Lcom/expedia/bookings/itin/common/PricingAdditionalInfoToolbarViewModel;", "getToolbarViewModel", "()Lcom/expedia/bookings/itin/common/PricingAdditionalInfoToolbarViewModel;", "<set-?>", "Lcom/expedia/bookings/itin/common/ItinPricingAdditionInfoViewModelInterface;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/common/ItinPricingAdditionInfoViewModelInterface;", "setViewModel", "(Lcom/expedia/bookings/itin/common/ItinPricingAdditionInfoViewModelInterface;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinPricingAdditionalInfoView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ItinPricingAdditionalInfoView.class, "toolbar", "getToolbar()Lcom/expedia/bookings/itin/common/WebViewToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(ItinPricingAdditionalInfoView.class, "container", "getContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(ItinPricingAdditionalInfoView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/common/ItinPricingAdditionInfoViewModelInterface;", 0))};
    public static final int $stable = 8;

    /* renamed from: container$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty container;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar;

    @NotNull
    private final PricingAdditionalInfoToolbarViewModel toolbarViewModel;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItinPricingAdditionalInfoView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.toolbar = KotterKnifeKt.bindView(this, C9869R.id.widget_itin_toolbar);
        this.container = KotterKnifeKt.bindView(this, C9869R.id.itin_additional_pricing_info_container);
        PricingAdditionalInfoToolbarViewModel pricingAdditionalInfoToolbarViewModel = new PricingAdditionalInfoToolbarViewModel();
        this.toolbarViewModel = pricingAdditionalInfoToolbarViewModel;
        View.inflate(context, C9869R.layout.itin_additional_info_view, this);
        getToolbar().setViewModel(pricingAdditionalInfoToolbarViewModel);
        this.viewModel = new NotNullObservableProperty<ItinPricingAdditionInfoViewModelInterface>() { // from class: com.expedia.bookings.itin.common.ItinPricingAdditionalInfoView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(ItinPricingAdditionInfoViewModelInterface newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                ItinPricingAdditionInfoViewModelInterface itinPricingAdditionInfoViewModelInterface = newValue;
                C78332b<String> toolbarTitleSubject = itinPricingAdditionInfoViewModelInterface.getToolbarTitleSubject();
                final ItinPricingAdditionalInfoView itinPricingAdditionalInfoView = this.this$0;
                toolbarTitleSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.ItinPricingAdditionalInfoView$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        itinPricingAdditionalInfoView.getToolbarViewModel().getToolbarTitleSubject().onNext(str);
                    }
                });
                C78332b<List<ItinAdditionalInfoItem>> additionalInfoItemSubject = itinPricingAdditionInfoViewModelInterface.getAdditionalInfoItemSubject();
                final ItinPricingAdditionalInfoView itinPricingAdditionalInfoView2 = this.this$0;
                additionalInfoItemSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.ItinPricingAdditionalInfoView$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<ItinAdditionalInfoItem> list) {
                        itinPricingAdditionalInfoView2.getContainer().removeAllViews();
                        Intrinsics.m123812g(list);
                        ItinPricingAdditionalInfoView itinPricingAdditionalInfoView3 = itinPricingAdditionalInfoView2;
                        for (ItinAdditionalInfoItem itinAdditionalInfoItem : list) {
                            View viewInflate = C10637Ui.inflate(C9869R.layout.itin_additional_info_item, itinPricingAdditionalInfoView3.getContainer(), false);
                            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                            AdditionalInfoItemView additionalInfoItemView = (AdditionalInfoItemView) viewInflate;
                            TextView heading = additionalInfoItemView.getHeading();
                            HtmlCompat htmlCompat = HtmlCompat.INSTANCE;
                            heading.setText(htmlCompat.fromHtml(itinAdditionalInfoItem.getHeading()));
                            additionalInfoItemView.getContent().setText(htmlCompat.fromHtml(itinAdditionalInfoItem.getContent()));
                            additionalInfoItemView.getContent().setMovementMethod(LinkMovementMethod.getInstance());
                            itinPricingAdditionalInfoView3.getContainer().addView(additionalInfoItemView);
                        }
                    }
                });
            }
        };
    }

    @NotNull
    public final LinearLayout getContainer() {
        return (LinearLayout) this.container.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final WebViewToolbar getToolbar() {
        return (WebViewToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final PricingAdditionalInfoToolbarViewModel getToolbarViewModel() {
        return this.toolbarViewModel;
    }

    @NotNull
    public final ItinPricingAdditionInfoViewModelInterface getViewModel() {
        return (ItinPricingAdditionInfoViewModelInterface) this.viewModel.getValue(this, $$delegatedProperties[2]);
    }

    public final void setViewModel(@NotNull ItinPricingAdditionInfoViewModelInterface itinPricingAdditionInfoViewModelInterface) {
        Intrinsics.checkNotNullParameter(itinPricingAdditionInfoViewModelInterface, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[2], itinPricingAdditionInfoViewModelInterface);
    }
}
