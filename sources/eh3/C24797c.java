package eh3;

import aw3.InterfaceC5604i;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.collections.PackagesCollectionsQueryParams;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fh3.CollectionCarouselConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.CollectionPaginationContextInput;
import md0.PageContextInput;
import org.jetbrains.annotations.NotNull;
import p046bu.DiscoveryPackageCollectionQuery;

/* compiled from: GetDiscoveryPackageModuleUseCase.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\"\b\u0007\u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e0\r2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0010R%\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Leh3/c;", "", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/collections/PackagesCollectionsQueryParams;", "Lbu/c$e;", "Lkotlin/jvm/JvmSuppressWildcards;", "collectionsRepo", "<init>", "(Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;)V", "", "collectionId", "Lfh3/a;", "config", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lfh3/a;)Law3/i;", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eh3.c */
/* loaded from: classes6.dex */
public final class C24797c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RefreshableEGResultRepo<PackagesCollectionsQueryParams, DiscoveryPackageCollectionQuery.Data> collectionsRepo;

    public C24797c(@NotNull RefreshableEGResultRepo<PackagesCollectionsQueryParams, DiscoveryPackageCollectionQuery.Data> collectionsRepo) {
        Intrinsics.checkNotNullParameter(collectionsRepo, "collectionsRepo");
        this.collectionsRepo = collectionsRepo;
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC5604i<EGResult<DiscoveryPackageCollectionQuery.Data>> m73588a(@NotNull String collectionId, @NotNull CollectionCarouselConfig config) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(config, "config");
        RefreshableEGResultRepo<PackagesCollectionsQueryParams, DiscoveryPackageCollectionQuery.Data> refreshableEGResultRepo = this.collectionsRepo;
        AbstractC46506w0<PageContextInput> abstractC46506w0M81154f = config.m81154f();
        CollectionPaginationContextInput collectionPaginationContextInput = new CollectionPaginationContextInput(null, null, null, 7, null);
        Boolean boolM146515a = config.m81150b().m146515a();
        return refreshableEGResultRepo.load(new PackagesCollectionsQueryParams(collectionId, abstractC46506w0M81154f, collectionPaginationContextInput, 6, 4, boolM146515a != null ? boolM146515a.booleanValue() : false));
    }
}
