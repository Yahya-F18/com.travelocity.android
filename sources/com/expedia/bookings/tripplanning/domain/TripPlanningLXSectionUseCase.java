package com.expedia.bookings.tripplanning.domain;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.shared.data.DrawableProvider;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.repo.LXRepo;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.bookings.shared.data.CarouselDataItem;
import com.expedia.bookings.shared.data.LaunchTextDataItem;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expedia.bookings.tripplanning.carousel.TripPlanningCarouselViewModel;
import com.expedia.bookings.tripplanning.p089lx.TripPlanningLXCarouselViewModel;
import com.expedia.bookings.tripplanning.p089lx.TripPlanningLxSearchCardFactory;
import com.expedia.bookings.utils.GuestRatingFormatter;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;
import p475of.Activity;
import p813zj.Coordinates;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88525o;

/* compiled from: TripPlanningLXSectionUseCase.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013JA\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b0\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJC\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001c2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001c2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020 H\u0002¢\u0006\u0004\b'\u0010(J7\u0010*\u001a\u00020)2\u0006\u0010%\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b*\u0010+JJ\u0010/\u001a\u00020.2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00142\u0018\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b0,H\u0086\u0002¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00104R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00105R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00106R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00107R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082D¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006<"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/domain/TripPlanningLXSectionUseCase;", "", "Lcom/expedia/bookings/repo/LXRepo;", "lxRepo", "Lcom/expedia/lx/common/LXNavigator;", "lxNavigator", "Lcom/expedia/bookings/utils/GuestRatingFormatter;", "guestRatingFormatter", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/tripplanning/lx/TripPlanningLxSearchCardFactory;", "searchCardFactory", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "tripPlanningTracking", "Lws3/y;", "mainThread", "<init>", "(Lcom/expedia/bookings/repo/LXRepo;Lcom/expedia/lx/common/LXNavigator;Lcom/expedia/bookings/utils/GuestRatingFormatter;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/tripplanning/lx/TripPlanningLxSearchCardFactory;Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;Lws3/y;)V", "", "gaiaId", "Lorg/joda/time/LocalDate;", "startDate", "endDate", "location", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "lxSection", "(Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;)Lws3/q;", "Lof/a;", "activities", "Lcom/expedia/bookings/tripplanning/lx/TripPlanningLXCarouselViewModel;", "parseCarouselItems", "(Ljava/util/List;Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;)Ljava/util/List;", "activity", "Lcom/expedia/bookings/shared/data/CarouselDataItem;", "carouselDataItem", "(Lof/a;)Lcom/expedia/bookings/shared/data/CarouselDataItem;", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "lxInfositeParams", "(Lof/a;Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;)Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "Lws3/x;", "result", "", "invoke", "(Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;Lws3/x;)V", "Lcom/expedia/bookings/repo/LXRepo;", "Lcom/expedia/lx/common/LXNavigator;", "Lcom/expedia/bookings/utils/GuestRatingFormatter;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/tripplanning/lx/TripPlanningLxSearchCardFactory;", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "Lws3/y;", "", "maxResult", "I", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TripPlanningLXSectionUseCase {
    public static final int $stable = 8;

    @NotNull
    private final GuestRatingFormatter guestRatingFormatter;

    @NotNull
    private final LXNavigator lxNavigator;

    @NotNull
    private final LXRepo lxRepo;

    @NotNull
    private final AbstractC80857y mainThread;
    private final int maxResult;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final TripPlanningLxSearchCardFactory searchCardFactory;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TripPlanningFoldersTracking tripPlanningTracking;

    public TripPlanningLXSectionUseCase(@NotNull LXRepo lxRepo, @NotNull LXNavigator lxNavigator, @NotNull GuestRatingFormatter guestRatingFormatter, @NotNull StringSource stringSource, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull TripPlanningLxSearchCardFactory searchCardFactory, @NotNull TripPlanningFoldersTracking tripPlanningTracking, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y mainThread) {
        Intrinsics.checkNotNullParameter(lxRepo, "lxRepo");
        Intrinsics.checkNotNullParameter(lxNavigator, "lxNavigator");
        Intrinsics.checkNotNullParameter(guestRatingFormatter, "guestRatingFormatter");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(searchCardFactory, "searchCardFactory");
        Intrinsics.checkNotNullParameter(tripPlanningTracking, "tripPlanningTracking");
        Intrinsics.checkNotNullParameter(mainThread, "mainThread");
        this.lxRepo = lxRepo;
        this.lxNavigator = lxNavigator;
        this.guestRatingFormatter = guestRatingFormatter;
        this.stringSource = stringSource;
        this.pointOfSaleSource = pointOfSaleSource;
        this.searchCardFactory = searchCardFactory;
        this.tripPlanningTracking = tripPlanningTracking;
        this.mainThread = mainThread;
        this.maxResult = 12;
    }

    private final CarouselDataItem carouselDataItem(Activity activity) {
        Activity.ReviewSummary reviewSummary = activity.getReviewSummary();
        CharSequence displayRating$default = reviewSummary != null ? GuestRatingFormatter.getDisplayRating$default(this.guestRatingFormatter, Integer.parseInt(reviewSummary.getTotal()), (float) reviewSummary.getScore().getRaw(), reviewSummary.getScore().getFormatted(), 0, 8, null) : null;
        Activity.Image image = activity.getImage();
        String url = image != null ? image.getUrl() : null;
        return new CarouselDataItem(activity.getId(), activity.getName(), displayRating$default, (url == null || StringsKt.m130339n0(url)) ? null : new DrawableProvider.URLHolder(url, null, false, 6, null), null, null, false, 0L, 240, null);
    }

    private final LXInfositeParcelableParams lxInfositeParams(Activity activity, String gaiaId, LocalDate startDate, LocalDate endDate, String location) {
        Activity.Location location2 = activity.getLocation();
        Coordinates coordinates = location2 != null ? location2.getCoordinates() : null;
        return new LXInfositeParcelableParams(activity.getId(), false, gaiaId, location, coordinates != null ? Double.valueOf(coordinates.getLatitude()) : null, coordinates != null ? Double.valueOf(coordinates.getLongitude()) : null, startDate, endDate, 2, null);
    }

    private final AbstractC80849q<EGResult<List<LaunchDataItem>>> lxSection(final String gaiaId, final LocalDate startDate, final LocalDate endDate, final String location) {
        AbstractC80849q<EGResult<List<LaunchDataItem>>> abstractC80849qSubscribeOn = LXRepo.DefaultImpls.activitySearch$default(this.lxRepo, gaiaId, startDate, endDate, this.maxResult, false, 16, null).map(new InterfaceC88525o() { // from class: com.expedia.bookings.tripplanning.domain.TripPlanningLXSectionUseCase.lxSection.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<List<LaunchDataItem>> apply(EGResult<? extends List<Activity>> it) {
                Collection collectionM123527n;
                Intrinsics.checkNotNullParameter(it, "it");
                TripPlanningLXSectionUseCase tripPlanningLXSectionUseCase = TripPlanningLXSectionUseCase.this;
                List<Activity> data = it.getData();
                if (data == null) {
                    data = C41063f.m123527n();
                }
                List carouselItems = tripPlanningLXSectionUseCase.parseCarouselItems(data, gaiaId, startDate, endDate, location);
                if (carouselItems.isEmpty()) {
                    collectionM123527n = C41063f.m123527n();
                } else {
                    collectionM123527n = new ArrayList();
                    collectionM123527n.add(new LaunchTextDataItem(TripPlanningLXSectionUseCase.this.stringSource.fetch(C9869R.string.trip_planning_lx_section_header), 0, 2, null));
                    LocalDate localDate = startDate;
                    DateTimeZone dateTimeZone = DateTimeZone.UTC;
                    collectionM123527n.add(TripPlanningLXSectionUseCase.this.searchCardFactory.create(gaiaId, new LocalDate(localDate, dateTimeZone), new LocalDate(endDate, dateTimeZone), location));
                    collectionM123527n.add(new TripPlanningCarouselViewModel(4, TripPlanningLXSectionUseCase.this.stringSource.fetch(C9869R.string.trip_planning_lx_carousel_title), carouselItems));
                }
                return it.transferData(collectionM123527n);
            }
        }).observeOn(this.mainThread).subscribeOn(this.mainThread);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return abstractC80849qSubscribeOn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<TripPlanningLXCarouselViewModel> parseCarouselItems(List<Activity> activities, String gaiaId, LocalDate startDate, LocalDate endDate, String location) {
        List<Activity> list = activities;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            Activity activity = (Activity) obj;
            LXInfositeParcelableParams lXInfositeParcelableParamsLxInfositeParams = lxInfositeParams(activity, gaiaId, startDate, endDate, location);
            TripPlanningLXCarouselViewModel tripPlanningLXCarouselViewModel = new TripPlanningLXCarouselViewModel(carouselDataItem(activity), false, this.lxNavigator, this.tripPlanningTracking);
            tripPlanningLXCarouselViewModel.setPosition(i14);
            tripPlanningLXCarouselViewModel.setSearchParams(lXInfositeParcelableParamsLxInfositeParams);
            arrayList.add(tripPlanningLXCarouselViewModel);
            i14 = i15;
        }
        return arrayList;
    }

    public final void invoke(@NotNull String gaiaId, @NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull String location, @NotNull InterfaceC80856x<EGResult<List<LaunchDataItem>>> result) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.pointOfSaleSource.getPointOfSale().supports(LineOfBusiness.f48938LX)) {
            lxSection(gaiaId, startDate, endDate, location).subscribe(result);
        } else {
            result.onNext(new EGResult.Success(C41063f.m123527n()));
        }
    }
}
