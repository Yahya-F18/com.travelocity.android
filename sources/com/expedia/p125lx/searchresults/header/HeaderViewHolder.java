package com.expedia.p125lx.searchresults.header;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSLink;
import com.expedia.android.design.component.UDSMoreInfoTrigger;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetWithChromeTabsSupport;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.common.LXNavigator;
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
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: HeaderViewHolder.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010 \u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0010\u001a\u0004\b\u001f\u0010\u0012R\u001b\u0010%\u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0010\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0010\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0010\u001a\u0004\b-\u0010.R+\u00108\u001a\u0002002\u0006\u00101\u001a\u0002008F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00069"}, m122960d2 = {"Lcom/expedia/lx/searchresults/header/HeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", "link", "", "navigateToDeepLink$lx_release", "(Ljava/lang/String;)V", "navigateToDeepLink", "resetView", "()V", "Lcom/eg/android/ui/components/TextView;", "activityCountText$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getActivityCountText", "()Lcom/eg/android/ui/components/TextView;", "activityCountText", "Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", "sortOrderDisclaimerText$delegate", "getSortOrderDisclaimerText", "()Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", "sortOrderDisclaimerText", "Landroid/widget/LinearLayout;", "swpHeaderContainer$delegate", "getSwpHeaderContainer", "()Landroid/widget/LinearLayout;", "swpHeaderContainer", "swpText$delegate", "getSwpText", "swpText", "Lcom/expedia/android/design/component/UDSLink;", "swpToggle$delegate", "getSwpToggle", "()Lcom/expedia/android/design/component/UDSLink;", "swpToggle", "Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetWithChromeTabsSupport;", "headerBanner$delegate", "getHeaderBanner", "()Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetWithChromeTabsSupport;", "headerBanner", "Landroidx/compose/ui/platform/ComposeView;", "oneKeyComposeView$delegate", "getOneKeyComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "oneKeyComposeView", "Lcom/expedia/lx/searchresults/header/HeaderViewHolderViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/lx/searchresults/header/HeaderViewHolderViewModel;", "setViewModel", "(Lcom/expedia/lx/searchresults/header/HeaderViewHolderViewModel;)V", "viewModel", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class HeaderViewHolder extends RecyclerView.AbstractC4667e0 {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HeaderViewHolder.class, "activityCountText", "getActivityCountText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HeaderViewHolder.class, "sortOrderDisclaimerText", "getSortOrderDisclaimerText()Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", 0)), Reflection.m123848l(new PropertyReference1Impl(HeaderViewHolder.class, "swpHeaderContainer", "getSwpHeaderContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HeaderViewHolder.class, "swpText", "getSwpText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HeaderViewHolder.class, "swpToggle", "getSwpToggle()Lcom/expedia/android/design/component/UDSLink;", 0)), Reflection.m123848l(new PropertyReference1Impl(HeaderViewHolder.class, "headerBanner", "getHeaderBanner()Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetWithChromeTabsSupport;", 0)), Reflection.m123848l(new PropertyReference1Impl(HeaderViewHolder.class, "oneKeyComposeView", "getOneKeyComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(HeaderViewHolder.class, "viewModel", "getViewModel()Lcom/expedia/lx/searchresults/header/HeaderViewHolderViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: activityCountText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty activityCountText;

    /* renamed from: headerBanner$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty headerBanner;

    /* renamed from: oneKeyComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty oneKeyComposeView;

    /* renamed from: sortOrderDisclaimerText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty sortOrderDisclaimerText;

    /* renamed from: swpHeaderContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty swpHeaderContainer;

    /* renamed from: swpText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty swpText;

    /* renamed from: swpToggle$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty swpToggle;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderViewHolder(@NotNull final View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.activityCountText = KotterKnifeKt.bindView(this, C16007R.id.lx_activity_count_header);
        this.sortOrderDisclaimerText = KotterKnifeKt.bindView(this, C16007R.id.sort_order_disclaimer);
        this.swpHeaderContainer = KotterKnifeKt.bindView(this, C16007R.id.swp_header_container);
        this.swpText = KotterKnifeKt.bindView(this, C16007R.id.lx_activity_swp_header);
        this.swpToggle = KotterKnifeKt.bindView(this, C16007R.id.lx_activity_swp_pts_toggle);
        this.headerBanner = KotterKnifeKt.bindView(this, C16007R.id.travel_advisory_banner);
        this.oneKeyComposeView = KotterKnifeKt.bindView(this, C16007R.id.oneKeyComposeView);
        this.viewModel = new NotNullObservableProperty<HeaderViewHolderViewModel>() { // from class: com.expedia.lx.searchresults.header.HeaderViewHolder$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(HeaderViewHolderViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final HeaderViewHolderViewModel headerViewHolderViewModel = newValue;
                ObservableViewExtensionsKt.subscribeTextAndVisibility(headerViewHolderViewModel.getHeaderTextStream(), this.this$0.getActivityCountText());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(headerViewHolderViewModel.getSwpHeaderTextStream(), this.this$0.getSwpText());
                C78332b<String> swpHeaderToggleTextStream = headerViewHolderViewModel.getSwpHeaderToggleTextStream();
                final HeaderViewHolder headerViewHolder = this.this$0;
                swpHeaderToggleTextStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.header.HeaderViewHolder$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        headerViewHolder.getSwpToggle().setText(str);
                        UDSLink swpToggle = headerViewHolder.getSwpToggle();
                        Intrinsics.m123812g(str);
                        ViewExtensionsKt.setVisibility(swpToggle, str.length() > 0);
                        ViewExtensionsKt.setVisibility(headerViewHolder.getSwpHeaderContainer(), str.length() > 0);
                    }
                });
                ViewOnClickExtensionsKt.subscribeOnClick(this.this$0.getSwpToggle(), headerViewHolderViewModel.getSwpToggleStream());
                C78332b<SortDisclaimer> sortDisclaimerStream = headerViewHolderViewModel.getSortDisclaimerStream();
                final HeaderViewHolder headerViewHolder2 = this.this$0;
                final View view2 = view;
                sortDisclaimerStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.header.HeaderViewHolder$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(final SortDisclaimer sortDisclaimer) {
                        String text = sortDisclaimer.getText();
                        if (text != null) {
                            HeaderViewHolder headerViewHolder3 = headerViewHolder2;
                            final View view3 = view2;
                            final HeaderViewHolderViewModel headerViewHolderViewModel2 = headerViewHolderViewModel;
                            headerViewHolder3.getSortOrderDisclaimerText().setVisibility(0);
                            headerViewHolder3.getSortOrderDisclaimerText().setText(text);
                            headerViewHolder3.getSortOrderDisclaimerText().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.lx.searchresults.header.HeaderViewHolder$viewModel$2$2$1$1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    String linkUrl = sortDisclaimer.getClickAction().getLinkUrl();
                                    if (linkUrl == null) {
                                        linkUrl = "";
                                    }
                                    ChromeTabsHelper chromeTabsHelper = new ChromeTabsHelper(linkUrl);
                                    Context context = view3.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    chromeTabsHelper.showInfoInChromeTab(context);
                                    headerViewHolderViewModel2.trackSortOrderClickEvent(sortDisclaimer.getClickAction());
                                }
                            });
                        }
                    }
                });
                C78332b<UDSBannerWidgetViewModel> bannerViewModelStream = headerViewHolderViewModel.getBannerViewModelStream();
                final HeaderViewHolder headerViewHolder3 = this.this$0;
                bannerViewModelStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.header.HeaderViewHolder$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(UDSBannerWidgetViewModel uDSBannerWidgetViewModel) {
                        headerViewHolder3.getHeaderBanner().setViewModel(uDSBannerWidgetViewModel);
                    }
                });
            }
        };
    }

    @NotNull
    public final TextView getActivityCountText() {
        return (TextView) this.activityCountText.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final UDSBannerWidgetWithChromeTabsSupport getHeaderBanner() {
        return (UDSBannerWidgetWithChromeTabsSupport) this.headerBanner.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final ComposeView getOneKeyComposeView() {
        return (ComposeView) this.oneKeyComposeView.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final UDSMoreInfoTrigger getSortOrderDisclaimerText() {
        return (UDSMoreInfoTrigger) this.sortOrderDisclaimerText.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final LinearLayout getSwpHeaderContainer() {
        return (LinearLayout) this.swpHeaderContainer.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final TextView getSwpText() {
        return (TextView) this.swpText.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final UDSLink getSwpToggle() {
        return (UDSLink) this.swpToggle.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final HeaderViewHolderViewModel getViewModel() {
        return (HeaderViewHolderViewModel) this.viewModel.getValue(this, $$delegatedProperties[7]);
    }

    public final void navigateToDeepLink$lx_release(@NotNull String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        LXNavigator navigator = getViewModel().getLxDependencySource().getNavigator();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        navigator.startActivityFromDeepLink(context, link);
    }

    public final void resetView() {
        getSwpHeaderContainer().setVisibility(8);
        getSwpText().setVisibility(8);
        getSwpToggle().setVisibility(8);
        getHeaderBanner().setVisibility(8);
        getSortOrderDisclaimerText().setVisibility(8);
        getOneKeyComposeView().setVisibility(8);
    }

    public final void setViewModel(@NotNull HeaderViewHolderViewModel headerViewHolderViewModel) {
        Intrinsics.checkNotNullParameter(headerViewHolderViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[7], headerViewHolderViewModel);
    }
}
