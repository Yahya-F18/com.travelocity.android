package wg3;

import a40.TravelContentTextQuery;
import com.expedia.bookings.collections.CollectionsDataParser;
import com.expedia.bookings.collections.PackagesCollectionsDataParser;
import com.expedia.bookings.services.collections.CollectionsQueryParams;
import com.expedia.bookings.services.collections.CollectionsRemoteDataSource;
import com.expedia.bookings.services.collections.PackagesCollectionsQueryParams;
import com.expedia.bookings.services.collections.PackagesCollectionsRemoteDataSource;
import com.expedia.bookings.services.repo.EGCacheDataSource;
import com.expedia.bookings.services.repo.GraphSourceRepo;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fo.CollectionLodgingCarouselComponentLoadQuery;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p046bu.DiscoveryPackageCollectionQuery;
import ug3.C75621b;
import ug3.InterfaceC75620a;
import vg3.C77767b;
import vg3.InterfaceC77769d;
import vg3.TravelContentTextQueryParams;
import xv3.C84060e1;

/* compiled from: MerchandisingRepoModule.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u0005\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\u0005\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lwg3/a;", "", "<init>", "()V", "Lcom/expedia/bookings/services/collections/CollectionsRemoteDataSource;", "remoteDataSource", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/collections/CollectionsQueryParams;", "Lfo/b$r;", "b", "(Lcom/expedia/bookings/services/collections/CollectionsRemoteDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/collections/PackagesCollectionsRemoteDataSource;", "Lcom/expedia/bookings/services/collections/PackagesCollectionsQueryParams;", "Lbu/c$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/expedia/bookings/services/collections/PackagesCollectionsRemoteDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lvg3/d;", "Lvg3/c;", "La40/a$e;", "d", "(Lvg3/d;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lug3/b;", "impl", "Lug3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lug3/b;)Lug3/a;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wg3.a */
/* loaded from: classes6.dex */
public final class C79457a {

    /* renamed from: a */
    @NotNull
    public static final C79457a f327695a = new C79457a();

    @NotNull
    /* renamed from: a */
    public final InterfaceC75620a m250582a(@NotNull C75621b impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    /* renamed from: b */
    public final RefreshableEGResultRepo<CollectionsQueryParams, CollectionLodgingCarouselComponentLoadQuery.Data> m250583b(@NotNull CollectionsRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        return new GraphSourceRepo(C84060e1.m264495b(), new EGCacheDataSource(), remoteDataSource, new CollectionsDataParser(), null, 16, null);
    }

    @NotNull
    /* renamed from: c */
    public final RefreshableEGResultRepo<PackagesCollectionsQueryParams, DiscoveryPackageCollectionQuery.Data> m250584c(@NotNull PackagesCollectionsRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        return new GraphSourceRepo(C84060e1.m264495b(), new EGCacheDataSource(), remoteDataSource, new PackagesCollectionsDataParser(), null, 16, null);
    }

    @NotNull
    /* renamed from: d */
    public final RefreshableEGResultRepo<TravelContentTextQueryParams, TravelContentTextQuery.Data> m250585d(@NotNull InterfaceC77769d remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        return new GraphSourceRepo(C84060e1.m264495b(), new EGCacheDataSource(), remoteDataSource, new C77767b(), null, 16, null);
    }
}
