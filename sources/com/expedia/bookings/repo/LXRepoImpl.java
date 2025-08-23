package com.expedia.bookings.repo;

import androidx.collection.C1738a0;
import com.expedia.bookings.cache.RateLimiter;
import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.repo.LXRepoImpl;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.p125lx.common.LXRemoteDataSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ActivityDateRangeInput;
import md0.ActivityDestinationInput;
import md0.EnumC50008q4;
import md0.EnumC50603t1;
import md0.EnumC51026v4;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p431mf.AndroidActivityResultsActivitySearchQuery;
import p475of.Activity;
import ws3.AbstractC80849q;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: LXRepo.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B;\u0012\"\u0010\u0007\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00060\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014JI\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a0\u00192\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR0\u0010\u0007\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R<\u0010#\u001a*\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/repo/LXRepoImpl;", "Lcom/expedia/bookings/repo/LXRepo;", "Lcom/expedia/bookings/cache/RateLimiter;", "Lkotlin/Triple;", "", "", "Lcom/expedia/bookings/repo/LXSearchId;", "rateLimiter", "Lcom/expedia/lx/common/LXRemoteDataSource;", "remoteDataSource", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/bookings/cache/RateLimiter;Lcom/expedia/lx/common/LXRemoteDataSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "gaiaId", "Lorg/joda/time/LocalDate;", "startDate", "endDate", "Lmf/d;", "buildQuery", "(Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)Lmf/d;", "", "maxActivities", "", "forceFetch", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "Lof/a;", "activitySearch", "(Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;IZ)Lws3/q;", "Lcom/expedia/bookings/cache/RateLimiter;", "Lcom/expedia/lx/common/LXRemoteDataSource;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Landroidx/collection/a0;", "cache", "Landroidx/collection/a0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LXRepoImpl implements LXRepo {
    public static final int $stable = 8;

    @NotNull
    private final C1738a0<Triple<String, Long, Long>, List<Activity>> cache;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final RateLimiter<Triple<String, Long, Long>> rateLimiter;

    @NotNull
    private final LXRemoteDataSource remoteDataSource;

    /* compiled from: LXRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.repo.LXRepoImpl$activitySearch$1 */
    public static final class C121271<T, R> implements InterfaceC88525o {
        final /* synthetic */ Triple<String, Long, Long> $key;
        final /* synthetic */ int $maxActivities;
        final /* synthetic */ LXRepoImpl this$0;

        public C121271(int i14, LXRepoImpl lXRepoImpl, Triple<String, Long, Long> triple) {
            this.$maxActivities = i14;
            this.this$0 = lXRepoImpl;
            this.$key = triple;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Sequence apply$lambda$0(AndroidActivityResultsActivitySearchQuery.ActivityGroup it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return CollectionsKt.m123333h0(it.m164094b());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Activity apply$lambda$1(AndroidActivityResultsActivitySearchQuery.ActivityTile it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getActivity();
        }

        @Override // zs3.InterfaceC88525o
        public final EGResult<List<Activity>> apply(AndroidActivityResultsActivitySearchQuery.ActivitySearch result) {
            Intrinsics.checkNotNullParameter(result, "result");
            List listM130130J = SequencesKt___SequencesKt.m130130J(SequencesKt___SequencesKt.m130127G(SequencesKt___SequencesKt.m130140t(SequencesKt___SequencesKt.m130121A(SequencesKt___SequencesKt.m130142v(CollectionsKt.m123333h0(result.m164097a()), new Function1() { // from class: com.expedia.bookings.repo.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LXRepoImpl.C121271.apply$lambda$0((AndroidActivityResultsActivitySearchQuery.ActivityGroup) obj);
                }
            }), new Function1() { // from class: com.expedia.bookings.repo.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LXRepoImpl.C121271.apply$lambda$1((AndroidActivityResultsActivitySearchQuery.ActivityTile) obj);
                }
            })), this.$maxActivities));
            LXRepoImpl lXRepoImpl = this.this$0;
            lXRepoImpl.cache.put(this.$key, listM130130J);
            return new EGResult.Success(listM130130J);
        }
    }

    public LXRepoImpl(@NotNull RateLimiter<Triple<String, Long, Long>> rateLimiter, @NotNull LXRemoteDataSource remoteDataSource, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(rateLimiter, "rateLimiter");
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.rateLimiter = rateLimiter;
        this.remoteDataSource = remoteDataSource;
        this.contextInputProvider = contextInputProvider;
        this.cache = new C1738a0<>(5);
    }

    private final AndroidActivityResultsActivitySearchQuery buildQuery(String gaiaId, LocalDate startDate, LocalDate endDate) {
        ActivityDateRangeInput activityDateRangeInput = new ActivityDateRangeInput(LocalDateGraphQLExtensionKt.toBexDateInput(endDate), LocalDateGraphQLExtensionKt.toBexDateInput(startDate));
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        ActivityDestinationInput activityDestinationInput = new ActivityDestinationInput(null, null, null, companion.m146519c(gaiaId), null, null, 55, null);
        return new AndroidActivityResultsActivitySearchQuery(this.contextInputProvider.getContextInput(), activityDateRangeInput, null, null, companion.m146519c(activityDestinationInput), companion.m146519c(EnumC51026v4.f204540l), null, companion.m146519c(C41062e.m123518e(EnumC50603t1.f201210x)), companion.m146519c(C41062e.m123518e(EnumC50008q4.f198168l)), companion.m146519c(Boolean.TRUE), null, 1100, null);
    }

    @Override // com.expedia.bookings.repo.LXRepo
    @NotNull
    public AbstractC80849q<EGResult<List<Activity>>> activitySearch(@NotNull String gaiaId, @NotNull LocalDate startDate, @NotNull LocalDate endDate, int maxActivities, boolean forceFetch) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        if (StringsKt.m130339n0(gaiaId)) {
            AbstractC80849q<EGResult<List<Activity>>> abstractC80849qJust = AbstractC80849q.just(new EGResult.Error(C41063f.m123527n(), new IllegalStateException("Region ID cannot be blank")));
            Intrinsics.checkNotNullExpressionValue(abstractC80849qJust, "just(...)");
            return abstractC80849qJust;
        }
        final Triple<String, Long, Long> triple = new Triple<>(gaiaId, Long.valueOf(startDate.toDate().getTime()), Long.valueOf(endDate.toDate().getTime()));
        final List<Activity> listM123527n = this.cache.get(triple);
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        if (forceFetch) {
            this.rateLimiter.reset(triple);
        }
        if (this.rateLimiter.shouldFetch(triple) || listM123527n.isEmpty()) {
            AbstractC80849q<EGResult<List<Activity>>> abstractC80849qStartWithItem = this.remoteDataSource.activitySearch(buildQuery(gaiaId, startDate, endDate)).map(new C121271(maxActivities, this, triple)).doOnError(new InterfaceC88517g() { // from class: com.expedia.bookings.repo.LXRepoImpl.activitySearch.2
                @Override // zs3.InterfaceC88517g
                public final void accept(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    LXRepoImpl.this.rateLimiter.reset(triple);
                }
            }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.bookings.repo.LXRepoImpl.activitySearch.3
                @Override // zs3.InterfaceC88525o
                public final EGResult<List<Activity>> apply(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new EGResult.Error(listM123527n, it);
                }
            }).startWithItem(new EGResult.Loading(listM123527n));
            Intrinsics.m123812g(abstractC80849qStartWithItem);
            return abstractC80849qStartWithItem;
        }
        AbstractC80849q<EGResult<List<Activity>>> abstractC80849qJust2 = AbstractC80849q.just(new EGResult.Success(listM123527n));
        Intrinsics.m123812g(abstractC80849qJust2);
        return abstractC80849qJust2;
    }
}
