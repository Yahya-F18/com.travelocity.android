package com.expedia.bookings.repo;

import androidx.collection.C1738a0;
import com.expedia.bookings.androidcommon.shared.data.DrawableProvider;
import com.expedia.bookings.apollographql.PropertySearchQuery;
import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.DestinationInput;
import com.expedia.bookings.apollographql.type.PaginationInput;
import com.expedia.bookings.apollographql.type.PropertyDateRangeInput;
import com.expedia.bookings.apollographql.type.PropertySort;
import com.expedia.bookings.cache.RateLimiter;
import com.expedia.bookings.data.Coords;
import com.expedia.bookings.datasource.PropertySearchRemoteDataSource;
import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import com.expedia.bookings.p090vo.PropertyListing;
import com.expedia.bookings.p090vo.Rating;
import com.expedia.bookings.p090vo.RegionAndDateRangeParams;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.expedia.tempGraphQLDataConverters.CommonGraphQLMapperKt;
import java.text.DecimalFormat;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import ws3.AbstractC80849q;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: PropertySearchRepo.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJI\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0#0\"2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010(R&\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/repo/PropertySearchRepoImpl;", "Lcom/expedia/bookings/repo/PropertySearchRepo;", "Lcom/expedia/bookings/datasource/PropertySearchRemoteDataSource;", "remoteDataSource", "Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/cache/RateLimiter;", "Lcom/expedia/bookings/vo/RegionAndDateRangeParams;", "rateLimiter", "<init>", "(Lcom/expedia/bookings/datasource/PropertySearchRemoteDataSource;Lcom/expedia/bookings/services/graphql/IContextInputProvider;Lcom/expedia/bookings/cache/RateLimiter;)V", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertySearch;", ReqResponseLog.KEY_RESPONSE, "", "maxResults", "", "Lcom/expedia/bookings/vo/PropertyListing;", "getPropertyListings", "(Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertySearch;I)Ljava/util/List;", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$Reviews;", ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, "Lcom/expedia/bookings/vo/Rating;", "getRating", "(Lcom/expedia/bookings/apollographql/PropertySearchQuery$Reviews;)Lcom/expedia/bookings/vo/Rating;", "", "gaiaId", "Lorg/joda/time/LocalDate;", "startDate", "endDate", "Lcom/expedia/bookings/apollographql/PropertySearchQuery;", "buildQuery", "(Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;I)Lcom/expedia/bookings/apollographql/PropertySearchQuery;", "", "forceFetch", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", PropertySearchQuery.OPERATION_NAME, "(Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;IZ)Lws3/q;", "Lcom/expedia/bookings/datasource/PropertySearchRemoteDataSource;", "Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "Lcom/expedia/bookings/cache/RateLimiter;", "Landroidx/collection/a0;", "cache", "Landroidx/collection/a0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PropertySearchRepoImpl implements PropertySearchRepo {
    public static final int $stable = 8;

    @NotNull
    private final C1738a0<RegionAndDateRangeParams, List<PropertyListing>> cache;

    @NotNull
    private final IContextInputProvider contextInputProvider;

    @NotNull
    private final RateLimiter<RegionAndDateRangeParams> rateLimiter;

    @NotNull
    private final PropertySearchRemoteDataSource remoteDataSource;

    public PropertySearchRepoImpl(@NotNull PropertySearchRemoteDataSource remoteDataSource, @NotNull IContextInputProvider contextInputProvider, @NotNull RateLimiter<RegionAndDateRangeParams> rateLimiter) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(rateLimiter, "rateLimiter");
        this.remoteDataSource = remoteDataSource;
        this.contextInputProvider = contextInputProvider;
        this.rateLimiter = rateLimiter;
        this.cache = new C1738a0<>(10);
    }

    private final PropertySearchQuery buildQuery(String gaiaId, LocalDate startDate, LocalDate endDate, int maxResults) {
        PropertyDateRangeInput propertyDateRangeInput = new PropertyDateRangeInput(CommonGraphQLMapperKt.toMapped(LocalDateGraphQLExtensionKt.toDateInput(startDate)), CommonGraphQLMapperKt.toMapped(LocalDateGraphQLExtensionKt.toDateInput(endDate)));
        ContextInput contextInput = this.contextInputProvider.getContextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new PropertySearchQuery(contextInput, companion.m146519c(propertyDateRangeInput), new DestinationInput(null, null, null, null, null, companion.m146519c(gaiaId), null, 95, null), companion.m146519c(PropertySort.RECOMMENDED), companion.m146519c(new PaginationInput(companion.m146519c(Integer.valueOf(maxResults)), null, 2, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<PropertyListing> getPropertyListings(PropertySearchQuery.PropertySearch response, int maxResults) {
        final PropertySearchQuery.Region region = response.getSummary().getRegion();
        return SequencesKt___SequencesKt.m130130J(SequencesKt___SequencesKt.m130127G(SequencesKt___SequencesKt.m130121A(SequencesKt___SequencesKt.m130138r(SequencesKt___SequencesKt.m130138r(CollectionsKt.m123333h0(response.getPropertySearchListings()), new Function1() { // from class: com.expedia.bookings.repo.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PropertySearchRepoImpl.getPropertyListings$lambda$0((PropertySearchQuery.PropertySearchListing) obj));
            }
        }), new Function1() { // from class: com.expedia.bookings.repo.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PropertySearchRepoImpl.getPropertyListings$lambda$1((PropertySearchQuery.PropertySearchListing) obj));
            }
        }), new Function1() { // from class: com.expedia.bookings.repo.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PropertySearchRepoImpl.getPropertyListings$lambda$3(this.f48955d, region, (PropertySearchQuery.PropertySearchListing) obj);
            }
        }), maxResults));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getPropertyListings$lambda$0(PropertySearchQuery.PropertySearchListing it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getOnProperty() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getPropertyListings$lambda$1(PropertySearchQuery.PropertySearchListing it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PropertySearchQuery.OnProperty onProperty = it.getOnProperty();
        Intrinsics.m123812g(onProperty);
        return onProperty.getSponsoredListing() == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PropertyListing getPropertyListings$lambda$3(PropertySearchRepoImpl propertySearchRepoImpl, PropertySearchQuery.Region region, PropertySearchQuery.PropertySearchListing it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PropertySearchQuery.OnProperty onProperty = it.getOnProperty();
        Intrinsics.m123813h(onProperty, "null cannot be cast to non-null type com.expedia.bookings.apollographql.PropertySearchQuery.OnProperty");
        PropertySearchQuery.PropertyImage propertyImage = onProperty.getPropertyImage();
        String id4 = onProperty.getId();
        String name = onProperty.getName();
        String regionId = onProperty.getRegionId();
        PropertySearchQuery.LatLong latLong = onProperty.getDestinationInfo().getLatLong();
        Coords coords = latLong != null ? new Coords(latLong.getLatitude(), latLong.getLongitude()) : null;
        Rating rating = propertySearchRepoImpl.getRating(onProperty.getReviews());
        DrawableProvider.URLHolder uRLHolder = propertyImage == null ? null : new DrawableProvider.URLHolder(propertyImage.getImage().getUrl(), null, false, 6, null);
        String name2 = region != null ? region.getName() : null;
        String shortName = region != null ? region.getShortName() : null;
        Integer total = onProperty.getReviews().getTotal();
        return new PropertyListing(id4, name, regionId, coords, rating, uRLHolder, name2, shortName, total != null ? total.intValue() : 0, onProperty.getReviews().getScoreDenominator());
    }

    private final Rating getRating(PropertySearchQuery.Reviews reviews) {
        Double score = reviews.getScore();
        if (score == null) {
            return null;
        }
        double dDoubleValue = score.doubleValue();
        String localizedScore = reviews.getLocalizedScore();
        if (localizedScore == null || StringsKt.m130339n0(localizedScore)) {
            localizedScore = new DecimalFormat("0.0").format(dDoubleValue);
        }
        Intrinsics.m123812g(localizedScore);
        return new Rating(dDoubleValue, localizedScore);
    }

    @Override // com.expedia.bookings.repo.PropertySearchRepo
    @NotNull
    public AbstractC80849q<EGResult<List<PropertyListing>>> propertySearch(@NotNull String gaiaId, @NotNull LocalDate startDate, @NotNull LocalDate endDate, final int maxResults, boolean forceFetch) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        final RegionAndDateRangeParams regionAndDateRangeParams = new RegionAndDateRangeParams(gaiaId, startDate.toDate().getTime(), endDate.toDate().getTime());
        List<PropertyListing> list = this.cache.get(regionAndDateRangeParams);
        final List listI1 = list != null ? CollectionsKt.m123336i1(list, maxResults) : null;
        if (forceFetch) {
            this.rateLimiter.reset(regionAndDateRangeParams);
        }
        if (this.rateLimiter.shouldFetch(regionAndDateRangeParams) || listI1 == null) {
            AbstractC80849q<EGResult<List<PropertyListing>>> abstractC80849qStartWithItem = this.remoteDataSource.propertySearch(buildQuery(gaiaId, startDate, endDate, maxResults + 5)).map(new InterfaceC88525o() { // from class: com.expedia.bookings.repo.PropertySearchRepoImpl.propertySearch.1
                @Override // zs3.InterfaceC88525o
                public final EGResult<List<PropertyListing>> apply(Optional<PropertySearchQuery.PropertySearch> it) {
                    List listM123527n;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (it.isPresent()) {
                        PropertySearchRepoImpl propertySearchRepoImpl = PropertySearchRepoImpl.this;
                        PropertySearchQuery.PropertySearch propertySearch = it.get();
                        Intrinsics.checkNotNullExpressionValue(propertySearch, "get(...)");
                        listM123527n = propertySearchRepoImpl.getPropertyListings(propertySearch, maxResults);
                    } else {
                        listM123527n = C41063f.m123527n();
                    }
                    return new EGResult.Success(listM123527n);
                }
            }).doOnNext(new InterfaceC88517g() { // from class: com.expedia.bookings.repo.PropertySearchRepoImpl.propertySearch.2
                @Override // zs3.InterfaceC88517g
                public final void accept(EGResult<? extends List<PropertyListing>> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (it instanceof EGResult.Success) {
                        EGResult.Success success = (EGResult.Success) it;
                        if (!((Collection) success.getData()).isEmpty()) {
                            PropertySearchRepoImpl.this.cache.put(regionAndDateRangeParams, success.getData());
                            return;
                        }
                    }
                    PropertySearchRepoImpl.this.rateLimiter.reset(regionAndDateRangeParams);
                }
            }).doOnError(new InterfaceC88517g() { // from class: com.expedia.bookings.repo.PropertySearchRepoImpl.propertySearch.3
                @Override // zs3.InterfaceC88517g
                public final void accept(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    PropertySearchRepoImpl.this.rateLimiter.reset(regionAndDateRangeParams);
                }
            }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.bookings.repo.PropertySearchRepoImpl.propertySearch.4
                @Override // zs3.InterfaceC88525o
                public final EGResult<List<PropertyListing>> apply(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new EGResult.Error(listI1, it);
                }
            }).startWithItem(new EGResult.Loading(listI1));
            Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem, "startWithItem(...)");
            return abstractC80849qStartWithItem;
        }
        AbstractC80849q<EGResult<List<PropertyListing>>> abstractC80849qJust = AbstractC80849q.just(new EGResult.Success(listI1));
        Intrinsics.checkNotNullExpressionValue(abstractC80849qJust, "just(...)");
        return abstractC80849qJust;
    }
}
