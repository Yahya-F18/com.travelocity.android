package com.expedia.p125lx.searchresults.header;

import bg.InlineNotification;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetWithChromeTabsSupportViewModel;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.p075lx.SearchType;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.searchresults.LXAdapterItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: HeaderViewHolderViewModel.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R%\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001b0\u001b0\u001a8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R%\u0010!\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\n0\n0\u001a8\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R%\u0010#\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\n0\n0\u001a8\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 R%\u0010%\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\n0\n0\u001a8\u0006¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010 R%\u0010'\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u00140\u00140\u001a8\u0006¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b(\u0010 R%\u0010*\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010)0)0\u001a8\u0006¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b+\u0010 R%\u0010-\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010,0,0\u001a8\u0006¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b.\u0010 R%\u00100\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010/0/0\u001a8\u0006¢\u0006\f\n\u0004\b0\u0010\u001e\u001a\u0004\b1\u0010 R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00067"}, m122960d2 = {"Lcom/expedia/lx/searchresults/header/HeaderViewHolderViewModel;", "", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;)V", "Lcom/expedia/bookings/data/lx/SearchType;", "searchType", "", "activitiesCount", "", "getActivityCountText", "(Lcom/expedia/bookings/data/lx/SearchType;Ljava/lang/Integer;)Ljava/lang/String;", "totalActivityCount", "getActivityCountHeaderText", "(I)Ljava/lang/String;", "activityCount", "getActivityHeaderTextForCurrentLocation", "Lcom/expedia/lx/searchresults/header/SortDisclaimerClickAction;", "clickAction", "", "trackSortOrderClickEvent", "(Lcom/expedia/lx/searchresults/header/SortDisclaimerClickAction;)V", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lvt3/b;", "Lbg/a;", "kotlin.jvm.PlatformType", "prohibitionMessagingStream", "Lvt3/b;", "getProhibitionMessagingStream", "()Lvt3/b;", "headerTextStream", "getHeaderTextStream", "swpHeaderTextStream", "getSwpHeaderTextStream", "swpHeaderToggleTextStream", "getSwpHeaderToggleTextStream", "swpToggleStream", "getSwpToggleStream", "Lcom/expedia/lx/searchresults/LXAdapterItem$Header;", "headerInfo", "getHeaderInfo", "Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;", "bannerViewModelStream", "getBannerViewModelStream", "Lcom/expedia/lx/searchresults/header/SortDisclaimer;", "sortDisclaimerStream", "getSortDisclaimerStream", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "headerBannerViewModel", "Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class HeaderViewHolderViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<UDSBannerWidgetViewModel> bannerViewModelStream;

    @NotNull
    private UDSBannerWidgetViewModel headerBannerViewModel;

    @NotNull
    private final C78332b<LXAdapterItem.Header> headerInfo;

    @NotNull
    private final C78332b<String> headerTextStream;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final C78332b<InlineNotification> prohibitionMessagingStream;

    @NotNull
    private final C78332b<SortDisclaimer> sortDisclaimerStream;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78332b<String> swpHeaderTextStream;

    @NotNull
    private final C78332b<String> swpHeaderToggleTextStream;

    @NotNull
    private final C78332b<Unit> swpToggleStream;

    public HeaderViewHolderViewModel(@NotNull LXDependencySource lxDependencySource) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        this.lxDependencySource = lxDependencySource;
        C78332b<InlineNotification> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.prohibitionMessagingStream = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.headerTextStream = c78332bM246056c2;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.swpHeaderTextStream = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.swpHeaderToggleTextStream = c78332bM246056c4;
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.swpToggleStream = c78332bM246056c5;
        C78332b<LXAdapterItem.Header> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.headerInfo = c78332bM246056c6;
        C78332b<UDSBannerWidgetViewModel> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.bannerViewModelStream = c78332bM246056c7;
        C78332b<SortDisclaimer> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.sortDisclaimerStream = c78332bM246056c8;
        this.stringSource = lxDependencySource.getStringSource();
        this.headerBannerViewModel = new UDSBannerWidgetWithChromeTabsSupportViewModel();
        c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.header.HeaderViewHolderViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(InlineNotification inlineNotification) {
                HeaderViewHolderViewModel headerViewHolderViewModel = HeaderViewHolderViewModel.this;
                Function1<InlineNotification, UDSBannerWidgetViewModel> udsBannerWidgetViewModelFactory = headerViewHolderViewModel.getLxDependencySource().getUdsBannerWidgetViewModelFactory();
                Intrinsics.m123812g(inlineNotification);
                UDSBannerWidgetViewModel uDSBannerWidgetViewModelInvoke = udsBannerWidgetViewModelFactory.invoke(inlineNotification);
                uDSBannerWidgetViewModelInvoke.setLOB(xx1.f206403g);
                headerViewHolderViewModel.headerBannerViewModel = uDSBannerWidgetViewModelInvoke;
            }
        });
        c78332bM246056c6.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.header.HeaderViewHolderViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(LXAdapterItem.Header header) {
                HeaderViewHolderViewModel.this.getHeaderTextStream().onNext(HeaderViewHolderViewModel.this.getActivityCountText(header.getSearchType(), header.getActivitiesCount()));
                C78332b<String> swpHeaderTextStream = HeaderViewHolderViewModel.this.getSwpHeaderTextStream();
                String swpPrimaryText = header.getSwpPrimaryText();
                if (swpPrimaryText == null) {
                    swpPrimaryText = "";
                }
                swpHeaderTextStream.onNext(swpPrimaryText);
                C78332b<String> swpHeaderToggleTextStream = HeaderViewHolderViewModel.this.getSwpHeaderToggleTextStream();
                String swpSecondaryText = header.getSwpSecondaryText();
                swpHeaderToggleTextStream.onNext(swpSecondaryText != null ? swpSecondaryText : "");
                if (header.getHasResultsLoaded()) {
                    HeaderViewHolderViewModel.this.getBannerViewModelStream().onNext(HeaderViewHolderViewModel.this.headerBannerViewModel);
                }
                SortDisclaimer sortDisclaimer = header.getSortDisclaimer();
                if (sortDisclaimer != null) {
                    HeaderViewHolderViewModel.this.getSortDisclaimerStream().onNext(sortDisclaimer);
                }
            }
        });
    }

    private final String getActivityCountHeaderText(int totalActivityCount) {
        return this.stringSource.template(C16007R.plurals.lx_activity_count_header_TEMPLATE, totalActivityCount).put("activity_count", totalActivityCount).format().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getActivityCountText(SearchType searchType, Integer activitiesCount) {
        return activitiesCount == null ? this.stringSource.fetch(C16007R.string.lx_searching_things_to_do) : searchType == SearchType.DEFAULT_SEARCH ? getActivityHeaderTextForCurrentLocation(activitiesCount.intValue()) : getActivityCountHeaderText(activitiesCount.intValue());
    }

    private final String getActivityHeaderTextForCurrentLocation(int activityCount) {
        return this.stringSource.template(C16007R.plurals.lx_activity_count_header_current_location_TEMPLATE, activityCount).put("activity_count", activityCount).format().toString();
    }

    @NotNull
    public final C78332b<UDSBannerWidgetViewModel> getBannerViewModelStream() {
        return this.bannerViewModelStream;
    }

    @NotNull
    public final C78332b<LXAdapterItem.Header> getHeaderInfo() {
        return this.headerInfo;
    }

    @NotNull
    public final C78332b<String> getHeaderTextStream() {
        return this.headerTextStream;
    }

    @NotNull
    public final LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    @NotNull
    public final C78332b<InlineNotification> getProhibitionMessagingStream() {
        return this.prohibitionMessagingStream;
    }

    @NotNull
    public final C78332b<SortDisclaimer> getSortDisclaimerStream() {
        return this.sortDisclaimerStream;
    }

    @NotNull
    public final C78332b<String> getSwpHeaderTextStream() {
        return this.swpHeaderTextStream;
    }

    @NotNull
    public final C78332b<String> getSwpHeaderToggleTextStream() {
        return this.swpHeaderToggleTextStream;
    }

    @NotNull
    public final C78332b<Unit> getSwpToggleStream() {
        return this.swpToggleStream;
    }

    public final void trackSortOrderClickEvent(@NotNull SortDisclaimerClickAction clickAction) {
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        this.lxDependencySource.getLxResultsTracking().trackSortDisclaimerClick(clickAction.getAnalytics().getReferrerId(), clickAction.getAnalytics().getLinkName());
    }
}
