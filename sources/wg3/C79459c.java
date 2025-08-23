package wg3;

import com.expedia.bookings.services.collections.CollectionsQueryParams;
import com.expedia.bookings.services.collections.CollectionsRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import fo.CollectionLodgingCarouselComponentLoadQuery;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: MerchandisingRepoModule_ProvidesCollectionsRepoFactory.java */
/* renamed from: wg3.c */
/* loaded from: classes6.dex */
public final class C79459c implements InterfaceC86007c<RefreshableEGResultRepo<CollectionsQueryParams, CollectionLodgingCarouselComponentLoadQuery.Data>> {
    /* renamed from: a */
    public static RefreshableEGResultRepo<CollectionsQueryParams, CollectionLodgingCarouselComponentLoadQuery.Data> m250587a(CollectionsRemoteDataSource collectionsRemoteDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(C79457a.f327695a.m250583b(collectionsRemoteDataSource));
    }
}
