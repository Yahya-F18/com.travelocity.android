package com.expedia.bookings.tripplanning.domain;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.shared.data.DrawableProvider;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.repo.TravelGuideRepo;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.bookings.shared.data.LaunchTextDataItem;
import com.expedia.bookings.tripplanning.explore.TravelGuideViewModel;
import com.expedia.bookings.tripplanning.explore.TravelGuideViewModelImpl;
import com.expedia.bookings.tripplanning.explore.TripPlanningExploreDataItem;
import com.expedia.bookings.utils.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88525o;

/* compiled from: TravelGuideUseCase.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u000fJ\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ:\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0018\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a0\u0019H\u0086\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/domain/TravelGuideUseCase;", "", "Lcom/expedia/bookings/repo/TravelGuideRepo;", "travelGuideRepo", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "deepLinkIntentFactory", "Lws3/y;", "mainThread", "<init>", "(Lcom/expedia/bookings/repo/TravelGuideRepo;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;Lws3/y;)V", "", "tripName", "getHeaderText", "(Ljava/lang/String;)Ljava/lang/String;", "url", "gaiaId", "Lcom/expedia/bookings/tripplanning/explore/TravelGuideViewModel;", "getViewModel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/tripplanning/explore/TravelGuideViewModel;", "getTitle", "getSubTitle", "getImageUrl", "getContentDescription", "Lws3/x;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "observer", "", "invoke", "(Ljava/lang/String;Ljava/lang/String;Lws3/x;)V", "Lcom/expedia/bookings/repo/TravelGuideRepo;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "Lws3/y;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TravelGuideUseCase {
    public static final int $stable = 8;

    @NotNull
    private final DeepLinkIntentFactory deepLinkIntentFactory;

    @NotNull
    private final AbstractC80857y mainThread;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TravelGuideRepo travelGuideRepo;

    public TravelGuideUseCase(@NotNull TravelGuideRepo travelGuideRepo, @NotNull StringSource stringSource, @NotNull DeepLinkIntentFactory deepLinkIntentFactory, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y mainThread) {
        Intrinsics.checkNotNullParameter(travelGuideRepo, "travelGuideRepo");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(deepLinkIntentFactory, "deepLinkIntentFactory");
        Intrinsics.checkNotNullParameter(mainThread, "mainThread");
        this.travelGuideRepo = travelGuideRepo;
        this.stringSource = stringSource;
        this.deepLinkIntentFactory = deepLinkIntentFactory;
        this.mainThread = mainThread;
    }

    private final String getContentDescription(String tripName) {
        return getTitle(tripName) + ". " + getSubTitle(tripName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getHeaderText(String tripName) {
        return this.stringSource.fetchWithPhrase(C9869R.string.trip_planning_travel_guide_section_header_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("destination", tripName)));
    }

    private final String getImageUrl(String gaiaId) {
        return C41405k.m130407J(Constants.DESTINATION_IMAGE_URL_TEMPLATE, "{regionId}", gaiaId, false, 4, null);
    }

    private final String getSubTitle(String tripName) {
        return this.stringSource.fetchWithPhrase(C9869R.string.trip_planning_folder_explore_subtitle_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("destination", tripName)));
    }

    private final String getTitle(String tripName) {
        return this.stringSource.fetchWithPhrase(C9869R.string.trip_planning_folder_explore_title_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("destination", tripName)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TravelGuideViewModel getViewModel(String url, String gaiaId, String tripName) {
        if (url == null || StringsKt.m130339n0(url)) {
            return null;
        }
        return new TravelGuideViewModelImpl(getTitle(tripName), getSubTitle(tripName), new DrawableProvider.URLHolder(getImageUrl(gaiaId), null, false, 6, null), getContentDescription(tripName), url, this.deepLinkIntentFactory);
    }

    public final void invoke(@NotNull final String gaiaId, @NotNull final String tripName, @NotNull InterfaceC80856x<EGResult<List<LaunchDataItem>>> observer) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(tripName, "tripName");
        Intrinsics.checkNotNullParameter(observer, "observer");
        TravelGuideRepo.DefaultImpls.travelGuideUrl$default(this.travelGuideRepo, gaiaId, false, 2, null).map(new InterfaceC88525o() { // from class: com.expedia.bookings.tripplanning.domain.TravelGuideUseCase.invoke.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<List<LaunchDataItem>> apply(EGResult<String> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                TravelGuideViewModel viewModel = TravelGuideUseCase.this.getViewModel(it.getData(), gaiaId, tripName);
                List listM123530q = viewModel != null ? C41063f.m123530q(new LaunchTextDataItem(TravelGuideUseCase.this.getHeaderText(tripName), 0, 2, null), new TripPlanningExploreDataItem(viewModel)) : C41063f.m123527n();
                if (it instanceof EGResult.Loading) {
                    return new EGResult.Loading(listM123530q);
                }
                if (it instanceof EGResult.Success) {
                    return new EGResult.Success(listM123530q);
                }
                if (it instanceof EGResult.Error) {
                    return new EGResult.Error(listM123530q, ((EGResult.Error) it).getThrowable());
                }
                throw new NoWhenBranchMatchedException();
            }
        }).observeOn(this.mainThread).subscribeOn(this.mainThread).subscribe(observer);
    }
}
