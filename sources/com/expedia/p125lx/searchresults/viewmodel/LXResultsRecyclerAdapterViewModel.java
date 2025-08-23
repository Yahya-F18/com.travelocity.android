package com.expedia.p125lx.searchresults.viewmodel;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.p125lx.common.LXHelperSource;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.searchresults.LXAdapterItem;
import com.expedia.p125lx.searchresults.header.HeaderViewHolderViewModel;
import com.expedia.p125lx.searchresults.onekey.OneKeyViewHolderViewModel;
import java.util.ArrayList;
import java.util.List;
import kb2.TripsViewData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p475of.ActivityMessagingCard;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: LXResultsRecyclerAdapterViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u0014J\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010%R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b&\u0010'R%\u0010*\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010(0(0\u00048\u0006¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b+\u0010'R%\u0010,\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010(0(0\u00048\u0006¢\u0006\f\n\u0004\b,\u0010$\u001a\u0004\b-\u0010'R%\u0010.\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010(0(0\u00048\u0006¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u0010'R1\u00100\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000e )*\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\r0\u00048\u0006¢\u0006\f\n\u0004\b0\u0010$\u001a\u0004\b1\u0010'R\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020\u000e028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R(\u00109\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b8078\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020=8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR%\u0010C\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010\u00100\u00100\u00048\u0006¢\u0006\f\n\u0004\bC\u0010$\u001a\u0004\bD\u0010'R%\u0010E\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010\u001c0\u001c0\u00048\u0006¢\u0006\f\n\u0004\bE\u0010$\u001a\u0004\bF\u0010'R%\u0010H\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010G0G0\u00048\u0006¢\u0006\f\n\u0004\bH\u0010$\u001a\u0004\bI\u0010'R%\u0010J\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010\u00180\u00180\u00048\u0006¢\u0006\f\n\u0004\bJ\u0010$\u001a\u0004\bK\u0010'R\u001b\u0010P\u001a\u00020L8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bM\u0010?\u001a\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010\u001a¨\u0006S"}, m122960d2 = {"Lcom/expedia/lx/searchresults/viewmodel/LXResultsRecyclerAdapterViewModel;", "", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lvt3/b;", "", "selectedActivityIdStream", "Lcom/expedia/lx/common/LXHelperSource;", "lxHelper", "Lof/f0$d;", "primaryAction", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;Lvt3/b;Lcom/expedia/lx/common/LXHelperSource;Lvt3/b;)V", "", "Lcom/expedia/lx/searchresults/LXAdapterItem;", "items", "", "setItemsForInfiniteScroll", "(Ljava/util/List;)V", "addInfiniteLoadingCell", "()V", "Lcom/expedia/lx/searchresults/viewmodel/ActivityViewHolderViewModel;", "activityViewHolderViewModel", "()Lcom/expedia/lx/searchresults/viewmodel/ActivityViewHolderViewModel;", "", "shouldShowQualtricsSurveyEGTnL", "()Z", "removeInfiniteLoadingCell", "Lof/f0$b;", "analytics", "trackNoResultsHeadingImpressionAnalytics$lx_release", "(Lof/f0$b;)V", "trackNoResultsHeadingImpressionAnalytics", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lvt3/b;", "Lcom/expedia/lx/common/LXHelperSource;", "getPrimaryAction", "()Lvt3/b;", "", "kotlin.jvm.PlatformType", "shouldLoadNextPageStream", "getShouldLoadNextPageStream", "updateAdditionalLoadingTileCountStream", "getUpdateAdditionalLoadingTileCountStream", "loadNextPageStream", "getLoadNextPageStream", "setAdapterItemsStream", "getSetAdapterItemsStream", "", "adapterItems", "Ljava/util/List;", "getAdapterItems", "()Ljava/util/List;", "Lvt3/a;", "Lkotlin/jvm/internal/EnhancedNullability;", "adapterItemsStream", "Lvt3/a;", "getAdapterItemsStream", "()Lvt3/a;", "Lcom/expedia/lx/searchresults/header/HeaderViewHolderViewModel;", "headerViewHolderViewModel$delegate", "Lkotlin/Lazy;", "getHeaderViewHolderViewModel", "()Lcom/expedia/lx/searchresults/header/HeaderViewHolderViewModel;", "headerViewHolderViewModel", "oneKeySwpChanged", "getOneKeySwpChanged", "noResultHeadingTrackStream", "getNoResultHeadingTrackStream", "Lkb2/k2;", "showSnackbarSubject", "getShowSnackbarSubject", "showLoaderSubject", "getShowLoaderSubject", "Lcom/expedia/lx/searchresults/onekey/OneKeyViewHolderViewModel;", "oneKeyViewHolderViewModel$delegate", "getOneKeyViewHolderViewModel", "()Lcom/expedia/lx/searchresults/onekey/OneKeyViewHolderViewModel;", "oneKeyViewHolderViewModel", "getScreenHasItemsAndIsNotLoading", "screenHasItemsAndIsNotLoading", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LXResultsRecyclerAdapterViewModel {
    public static final int $stable = 8;

    @NotNull
    private final List<LXAdapterItem> adapterItems;

    @NotNull
    private final C78331a<List<LXAdapterItem>> adapterItemsStream;

    /* renamed from: headerViewHolderViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy headerViewHolderViewModel;

    @NotNull
    private final C78332b<Integer> loadNextPageStream;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final LXHelperSource lxHelper;

    @NotNull
    private final C78332b<ActivityMessagingCard.Analytics1> noResultHeadingTrackStream;

    @NotNull
    private final C78332b<Unit> oneKeySwpChanged;

    /* renamed from: oneKeyViewHolderViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy oneKeyViewHolderViewModel;

    @NotNull
    private final C78332b<ActivityMessagingCard.ClickAction> primaryAction;

    @NotNull
    private final C78332b<String> selectedActivityIdStream;

    @NotNull
    private final C78332b<List<LXAdapterItem>> setAdapterItemsStream;

    @NotNull
    private final C78332b<Integer> shouldLoadNextPageStream;

    @NotNull
    private final C78332b<Boolean> showLoaderSubject;

    @NotNull
    private final C78332b<TripsViewData> showSnackbarSubject;

    @NotNull
    private final C78332b<Integer> updateAdditionalLoadingTileCountStream;

    public LXResultsRecyclerAdapterViewModel(@NotNull LXDependencySource lxDependencySource, @NotNull C78332b<String> selectedActivityIdStream, @NotNull LXHelperSource lxHelper, @NotNull C78332b<ActivityMessagingCard.ClickAction> primaryAction) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        Intrinsics.checkNotNullParameter(selectedActivityIdStream, "selectedActivityIdStream");
        Intrinsics.checkNotNullParameter(lxHelper, "lxHelper");
        Intrinsics.checkNotNullParameter(primaryAction, "primaryAction");
        this.lxDependencySource = lxDependencySource;
        this.selectedActivityIdStream = selectedActivityIdStream;
        this.lxHelper = lxHelper;
        this.primaryAction = primaryAction;
        C78332b<Integer> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.shouldLoadNextPageStream = c78332bM246056c;
        C78332b<Integer> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.updateAdditionalLoadingTileCountStream = c78332bM246056c2;
        C78332b<Integer> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.loadNextPageStream = c78332bM246056c3;
        C78332b<List<LXAdapterItem>> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.setAdapterItemsStream = c78332bM246056c4;
        this.adapterItems = new ArrayList();
        C78331a<List<LXAdapterItem>> c78331aM246047d = C78331a.m246047d(C41063f.m123527n());
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        this.adapterItemsStream = c78331aM246047d;
        this.headerViewHolderViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.searchresults.viewmodel.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXResultsRecyclerAdapterViewModel.headerViewHolderViewModel_delegate$lambda$0(this.f53371d);
            }
        });
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.oneKeySwpChanged = c78332bM246056c5;
        C78332b<ActivityMessagingCard.Analytics1> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.noResultHeadingTrackStream = c78332bM246056c6;
        C78332b<TripsViewData> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.showSnackbarSubject = c78332bM246056c7;
        C78332b<Boolean> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.showLoaderSubject = c78332bM246056c8;
        this.oneKeyViewHolderViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.searchresults.viewmodel.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXResultsRecyclerAdapterViewModel.oneKeyViewHolderViewModel_delegate$lambda$1(this.f53372d);
            }
        });
        c78332bM246056c.filter(new InterfaceC88527q() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsRecyclerAdapterViewModel.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Integer num) {
                return LXResultsRecyclerAdapterViewModel.this.getScreenHasItemsAndIsNotLoading();
            }
        }).doOnNext(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsRecyclerAdapterViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Integer num) {
                LXResultsRecyclerAdapterViewModel.this.addInfiniteLoadingCell();
            }
        }).subscribe(c78332bM246056c3);
        c78332bM246056c4.doOnNext(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsRecyclerAdapterViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(List<? extends LXAdapterItem> list) {
                LXResultsRecyclerAdapterViewModel lXResultsRecyclerAdapterViewModel = LXResultsRecyclerAdapterViewModel.this;
                Intrinsics.m123812g(list);
                lXResultsRecyclerAdapterViewModel.setItemsForInfiniteScroll(list);
            }
        }).subscribe();
        c78332bM246056c6.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsRecyclerAdapterViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(ActivityMessagingCard.Analytics1 p04) {
                Intrinsics.checkNotNullParameter(p04, "p0");
                LXResultsRecyclerAdapterViewModel.this.trackNoResultsHeadingImpressionAnalytics$lx_release(p04);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addInfiniteLoadingCell() {
        int size = this.adapterItems.size();
        if (this.adapterItems.get(size - 1).getKey() != 3) {
            this.adapterItems.add(size, new LXAdapterItem.Loading());
            this.adapterItemsStream.onNext(CollectionsKt.m123352q1(this.adapterItems));
            this.updateAdditionalLoadingTileCountStream.onNext(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getScreenHasItemsAndIsNotLoading() {
        return (this.adapterItems.isEmpty() || this.adapterItems.get(1).getKey() == 3) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HeaderViewHolderViewModel headerViewHolderViewModel_delegate$lambda$0(LXResultsRecyclerAdapterViewModel lXResultsRecyclerAdapterViewModel) {
        return new HeaderViewHolderViewModel(lXResultsRecyclerAdapterViewModel.lxDependencySource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OneKeyViewHolderViewModel oneKeyViewHolderViewModel_delegate$lambda$1(LXResultsRecyclerAdapterViewModel lXResultsRecyclerAdapterViewModel) {
        return new OneKeyViewHolderViewModel(lXResultsRecyclerAdapterViewModel.lxDependencySource, lXResultsRecyclerAdapterViewModel.oneKeySwpChanged);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setItemsForInfiniteScroll(List<? extends LXAdapterItem> items) {
        if (getScreenHasItemsAndIsNotLoading()) {
            removeInfiniteLoadingCell();
        } else {
            this.adapterItems.clear();
        }
        this.adapterItems.addAll(items);
        this.adapterItemsStream.onNext(CollectionsKt.m123352q1(this.adapterItems));
    }

    @NotNull
    public final ActivityViewHolderViewModel activityViewHolderViewModel() {
        return new ActivityViewHolderViewModel(this.lxDependencySource, this.lxHelper, this.selectedActivityIdStream, this.showSnackbarSubject, this.showLoaderSubject, null, null, 96, null);
    }

    @NotNull
    public final List<LXAdapterItem> getAdapterItems() {
        return this.adapterItems;
    }

    @NotNull
    public final C78331a<List<LXAdapterItem>> getAdapterItemsStream() {
        return this.adapterItemsStream;
    }

    @NotNull
    public final HeaderViewHolderViewModel getHeaderViewHolderViewModel() {
        return (HeaderViewHolderViewModel) this.headerViewHolderViewModel.getValue();
    }

    @NotNull
    public final C78332b<Integer> getLoadNextPageStream() {
        return this.loadNextPageStream;
    }

    @NotNull
    public final LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    @NotNull
    public final C78332b<ActivityMessagingCard.Analytics1> getNoResultHeadingTrackStream() {
        return this.noResultHeadingTrackStream;
    }

    @NotNull
    public final C78332b<Unit> getOneKeySwpChanged() {
        return this.oneKeySwpChanged;
    }

    @NotNull
    public final OneKeyViewHolderViewModel getOneKeyViewHolderViewModel() {
        return (OneKeyViewHolderViewModel) this.oneKeyViewHolderViewModel.getValue();
    }

    @NotNull
    public final C78332b<ActivityMessagingCard.ClickAction> getPrimaryAction() {
        return this.primaryAction;
    }

    @NotNull
    public final C78332b<List<LXAdapterItem>> getSetAdapterItemsStream() {
        return this.setAdapterItemsStream;
    }

    @NotNull
    public final C78332b<Integer> getShouldLoadNextPageStream() {
        return this.shouldLoadNextPageStream;
    }

    @NotNull
    public final C78332b<Boolean> getShowLoaderSubject() {
        return this.showLoaderSubject;
    }

    @NotNull
    public final C78332b<TripsViewData> getShowSnackbarSubject() {
        return this.showSnackbarSubject;
    }

    @NotNull
    public final C78332b<Integer> getUpdateAdditionalLoadingTileCountStream() {
        return this.updateAdditionalLoadingTileCountStream;
    }

    public final void removeInfiniteLoadingCell() {
        int size = this.adapterItems.size() - 1;
        if (this.adapterItems.get(size).getKey() == 3) {
            this.adapterItems.remove(size);
            this.adapterItemsStream.onNext(CollectionsKt.m123352q1(this.adapterItems));
            this.updateAdditionalLoadingTileCountStream.onNext(0);
        }
    }

    public final boolean shouldShowQualtricsSurveyEGTnL() {
        return this.lxDependencySource.getTnLEvaluator().isVariant(TnLMVTValue.LX_SRP_DUET_INTEGRATION, true);
    }

    public final void trackNoResultsHeadingImpressionAnalytics$lx_release(@NotNull ActivityMessagingCard.Analytics1 analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.lxDependencySource.getLxResultsTracking().trackNoResultHeading(analytics.getActivityAnalytics().getReferrerId(), analytics.getActivityAnalytics().getLinkName());
    }
}
