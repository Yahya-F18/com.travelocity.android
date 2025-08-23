package com.expedia.p125lx.infosite.viewmodel;

import bg.InlineNotification;
import com.expedia.bookings.extensions.ObserverExtensionsKt;
import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.common.SuggestionLocation;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel;
import com.expedia.p125lx.tracking.LXInfositeTrackingSource;
import com.expedia.util.Optional;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import md0.NotificationOptionalContextInput;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p431mf.AndroidActivityDetailsActivityReviewsSummaryQuery;
import p809zf.InlineNotificationQuery;
import sk.AndroidActivityDetailsActivityInfoQuery;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: LXInfositeActivityViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R4\u0010\u0018\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0016 \u0017*\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00150\u00150\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR4\u0010\u001c\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0016 \u0017*\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00150\u00150\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR(\u0010\u001e\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\b0\b0\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR(\u0010!\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010 0 0\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001bR(\u0010#\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010 0 0\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010\u001bR(\u0010&\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010%0%0\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\u001bR\u001a\u0010)\u001a\u00020(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010.\u001a\u00020-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R#\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020403028\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R#\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020903028\u0006¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u00108¨\u0006<"}, m122960d2 = {"Lcom/expedia/lx/infosite/viewmodel/LXInfositeActivityViewModelImpl;", "Lcom/expedia/lx/infosite/viewmodel/LXInfositeActivityViewModel;", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lcom/expedia/lx/infosite/viewmodel/LXInfositePresenterViewModelImpl;", "infositePresenterViewModel", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;Lcom/expedia/lx/infosite/viewmodel/LXInfositePresenterViewModelImpl;)V", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "searchParams", "Lxs3/c;", "getActivityBasicInfo", "(Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;)Lxs3/c;", "getActivityReviewsSummary", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lcom/expedia/lx/infosite/viewmodel/LXInfositePresenterViewModelImpl;", "getInfositePresenterViewModel", "()Lcom/expedia/lx/infosite/viewmodel/LXInfositePresenterViewModelImpl;", "Lvt3/b;", "Lcom/expedia/util/Optional;", "Lcom/expedia/lx/common/SuggestionLocation;", "kotlin.jvm.PlatformType", "currentLocationSuggestionStream", "Lvt3/b;", "getCurrentLocationSuggestionStream", "()Lvt3/b;", "selectedLocationSuggestionStream", "getSelectedLocationSuggestionStream", "searchParamsStream", "getSearchParamsStream", "", "fetchActivityDetailsStream", "getFetchActivityDetailsStream", "setupFullscreenMapStream", "getSetupFullscreenMapStream", "", "errorMessageStream", "getErrorMessageStream", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "infositeTracking", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "getInfositeTracking", "()Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "Lio/reactivex/rxjava3/observers/c;", "Lma/e;", "Lsk/i$i;", "infositeObserver", "Lio/reactivex/rxjava3/observers/c;", "getInfositeObserver", "()Lio/reactivex/rxjava3/observers/c;", "Lmf/c$d;", "infositeReviewsSummaryObserver", "getInfositeReviewsSummaryObserver", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXInfositeActivityViewModelImpl implements LXInfositeActivityViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<Optional<SuggestionLocation>> currentLocationSuggestionStream;

    @NotNull
    private final C78332b<Integer> errorMessageStream;

    @NotNull
    private final C78332b<Unit> fetchActivityDetailsStream;

    @NotNull
    private final AbstractC35179c<C46469e<AndroidActivityDetailsActivityInfoQuery.Data>> infositeObserver;

    @NotNull
    private final LXInfositePresenterViewModelImpl infositePresenterViewModel;

    @NotNull
    private final AbstractC35179c<C46469e<AndroidActivityDetailsActivityReviewsSummaryQuery.Data>> infositeReviewsSummaryObserver;

    @NotNull
    private final LXInfositeTrackingSource infositeTracking;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final C78332b<LXInfositeParcelableParams> searchParamsStream;

    @NotNull
    private final C78332b<Optional<SuggestionLocation>> selectedLocationSuggestionStream;

    @NotNull
    private final C78332b<Unit> setupFullscreenMapStream;

    public LXInfositeActivityViewModelImpl(@NotNull LXDependencySource lxDependencySource, @NotNull LXInfositePresenterViewModelImpl infositePresenterViewModel) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        Intrinsics.checkNotNullParameter(infositePresenterViewModel, "infositePresenterViewModel");
        this.lxDependencySource = lxDependencySource;
        this.infositePresenterViewModel = infositePresenterViewModel;
        C78332b<Optional<SuggestionLocation>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.currentLocationSuggestionStream = c78332bM246056c;
        C78332b<Optional<SuggestionLocation>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.selectedLocationSuggestionStream = c78332bM246056c2;
        C78332b<LXInfositeParcelableParams> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.searchParamsStream = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.fetchActivityDetailsStream = c78332bM246056c4;
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.setupFullscreenMapStream = c78332bM246056c5;
        C78332b<Integer> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.errorMessageStream = c78332bM246056c6;
        this.compositeDisposable = new C83961b();
        this.infositeTracking = getLxDependencySource().getLxInfositeTracking();
        this.infositeObserver = new AbstractC35179c<C46469e<AndroidActivityDetailsActivityInfoQuery.Data>>() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeActivityViewModelImpl$infositeObserver$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.this$0.handleRetrofitError(error);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(C46469e<AndroidActivityDetailsActivityInfoQuery.Data> response) {
                D d14;
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.m146408a() || (d14 = response.data) == 0) {
                    this.this$0.handleError(C16007R.string.lx_error_details, "INFO_ERROR");
                    return;
                }
                AndroidActivityDetailsActivityInfoQuery.Data data = (AndroidActivityDetailsActivityInfoQuery.Data) d14;
                if (data != null) {
                    LXInfositeActivityViewModelImpl lXInfositeActivityViewModelImpl = this.this$0;
                    lXInfositeActivityViewModelImpl.getInfositePresenterViewModel().getBexActivityDetailsStream().onNext(data.getActivityInfo());
                    lXInfositeActivityViewModelImpl.getSetupFullscreenMapStream().onNext(Unit.f159932a);
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
        this.infositeReviewsSummaryObserver = new AbstractC35179c<C46469e<AndroidActivityDetailsActivityReviewsSummaryQuery.Data>>() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeActivityViewModelImpl$infositeReviewsSummaryObserver$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.this$0.handleRetrofitError(error);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(C46469e<AndroidActivityDetailsActivityReviewsSummaryQuery.Data> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                D d14 = response.data;
                if (d14 == 0) {
                    this.this$0.handleError(C16007R.string.lx_error_details, "INFO_ERROR");
                    return;
                }
                AndroidActivityDetailsActivityReviewsSummaryQuery.Data data = (AndroidActivityDetailsActivityReviewsSummaryQuery.Data) d14;
                if (data != null) {
                    this.this$0.getInfositePresenterViewModel().getInfositeContentViewModel().getBexActivityDetailReviewsStream().onNext(data.getActivityReviews());
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
        setUpActivityInfoStreams();
        setUpDistanceStreams();
        setUpActivityReviewsSummaryStream();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    public void cleanup() {
        LXInfositeActivityViewModel.DefaultImpls.cleanup(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    @NotNull
    public InterfaceC83962c getActivityBasicInfo(@NotNull LXInfositeParcelableParams searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        NotificationOptionalContextInput optionalContextInput = getLxDependencySource().getCustomerNotificationOptionalContextUtil().getOptionalContextInput(searchParams.getRegionId(), searchParams.getStartDate(), searchParams.getEndDate());
        getLxDependencySource().getNotificationOptionalContextSubject().onNext(optionalContextInput);
        getCompositeDisposable().mo25118a(NotificationSpinnerService.DefaultImpls.inlineNotification$default(getLxDependencySource().getNotificationSpinnerService(), xx1.f206403g, zl2.f207715k, optionalContextInput, null, 8, null).subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeActivityViewModelImpl.getActivityBasicInfo.1
            @Override // zs3.InterfaceC88517g
            public final void accept(C46469e<InlineNotificationQuery.Data> it) {
                InlineNotificationQuery.Notification notification;
                InlineNotificationQuery.InlineNotification inlineNotification;
                Intrinsics.checkNotNullParameter(it, "it");
                C78332b<InlineNotification> prohibitionMessagingStream = LXInfositeActivityViewModelImpl.this.getInfositePresenterViewModel().getInfositeContentViewModel().getProhibitionMessagingStream();
                InlineNotificationQuery.Data data = (InlineNotificationQuery.Data) it.data;
                ObserverExtensionsKt.safeOnNext(prohibitionMessagingStream, (data == null || (notification = data.getNotification()) == null || (inlineNotification = notification.getInlineNotification()) == null) ? null : inlineNotification.getInlineNotification());
            }
        }, new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeActivityViewModelImpl.getActivityBasicInfo.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        }));
        return getLxDependencySource().getGraphQLLXServices().activityInfo(searchParams.getSearchParams(), this.infositeObserver, getInfositePresenterViewModel().getShouldShowDateRange());
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    @NotNull
    public InterfaceC83962c getActivityReviewsSummary(@NotNull LXInfositeParcelableParams searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        return getLxDependencySource().getGraphQLLXServices().activityReviewsSummary(searchParams.getSearchParams(), this.infositeReviewsSummaryObserver);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    @NotNull
    public C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    @NotNull
    public C78332b<Optional<SuggestionLocation>> getCurrentLocationSuggestionStream() {
        return this.currentLocationSuggestionStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    @NotNull
    public C78332b<Integer> getErrorMessageStream() {
        return this.errorMessageStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    @NotNull
    public C78332b<Unit> getFetchActivityDetailsStream() {
        return this.fetchActivityDetailsStream;
    }

    @NotNull
    public final AbstractC35179c<C46469e<AndroidActivityDetailsActivityInfoQuery.Data>> getInfositeObserver() {
        return this.infositeObserver;
    }

    @NotNull
    public final AbstractC35179c<C46469e<AndroidActivityDetailsActivityReviewsSummaryQuery.Data>> getInfositeReviewsSummaryObserver() {
        return this.infositeReviewsSummaryObserver;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    @NotNull
    public LXInfositeTrackingSource getInfositeTracking() {
        return this.infositeTracking;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    @NotNull
    public LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    @NotNull
    public C78332b<LXInfositeParcelableParams> getSearchParamsStream() {
        return this.searchParamsStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    @NotNull
    public C78332b<Optional<SuggestionLocation>> getSelectedLocationSuggestionStream() {
        return this.selectedLocationSuggestionStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    @NotNull
    public C78332b<Unit> getSetupFullscreenMapStream() {
        return this.setupFullscreenMapStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    public void handleError(int i14, @NotNull String str) {
        LXInfositeActivityViewModel.DefaultImpls.handleError(this, i14, str);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    public void handleRetrofitError(@NotNull Throwable th4) {
        LXInfositeActivityViewModel.DefaultImpls.handleRetrofitError(this, th4);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    public void setUpActivityInfoStreams() {
        LXInfositeActivityViewModel.DefaultImpls.setUpActivityInfoStreams(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    public void setUpActivityReviewsSummaryStream() {
        LXInfositeActivityViewModel.DefaultImpls.setUpActivityReviewsSummaryStream(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    public void setUpDistanceStreams() {
        LXInfositeActivityViewModel.DefaultImpls.setUpDistanceStreams(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    public boolean shouldShowLXMapBackButtonForDeeplinkOnPDPtoSRP() {
        return LXInfositeActivityViewModel.DefaultImpls.shouldShowLXMapBackButtonForDeeplinkOnPDPtoSRP(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    public void trackAppBucketing() {
        LXInfositeActivityViewModel.DefaultImpls.trackAppBucketing(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel
    @NotNull
    public LXInfositePresenterViewModelImpl getInfositePresenterViewModel() {
        return this.infositePresenterViewModel;
    }
}
