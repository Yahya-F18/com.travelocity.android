package wg3;

import com.expedia.bookings.services.collections.PackagesCollectionsQueryParams;
import com.expedia.bookings.services.collections.PackagesCollectionsRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import p046bu.DiscoveryPackageCollectionQuery;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: MerchandisingRepoModule_ProvidesPackagesCollectionsRepoFactory.java */
/* renamed from: wg3.d */
/* loaded from: classes6.dex */
public final class C79460d implements InterfaceC86007c<RefreshableEGResultRepo<PackagesCollectionsQueryParams, DiscoveryPackageCollectionQuery.Data>> {
    /* renamed from: a */
    public static RefreshableEGResultRepo<PackagesCollectionsQueryParams, DiscoveryPackageCollectionQuery.Data> m250588a(PackagesCollectionsRemoteDataSource packagesCollectionsRemoteDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(C79457a.f327695a.m250584c(packagesCollectionsRemoteDataSource));
    }
}
