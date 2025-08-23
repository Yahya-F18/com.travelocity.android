package com.expedia.packages.network.primers;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: PackagesPrimersRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/packages/network/primers/PackagesPrimersRepositoryImpl;", "Lcom/expedia/packages/network/primers/PackagesPrimersRepository;", "Lcom/expedia/packages/network/primers/PackagesPrimersNetworkDataSource;", "networkDataSource", "<init>", "(Lcom/expedia/packages/network/primers/PackagesPrimersNetworkDataSource;)V", "", "sessionId", "priceToken", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "primers", "(Ljava/lang/String;Ljava/lang/String;)Lws3/q;", "Lcom/expedia/packages/network/primers/PackagesPrimersNetworkDataSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesPrimersRepositoryImpl implements PackagesPrimersRepository {
    public static final int $stable = 8;

    @NotNull
    private final PackagesPrimersNetworkDataSource networkDataSource;

    public PackagesPrimersRepositoryImpl(@NotNull PackagesPrimersNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.networkDataSource = networkDataSource;
    }

    @Override // com.expedia.packages.network.primers.PackagesPrimersRepository
    @NotNull
    public AbstractC80849q<EGResult<ShoppingPathPrimers>> primers(@NotNull String sessionId, @NotNull String priceToken) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(priceToken, "priceToken");
        return this.networkDataSource.primers(sessionId, priceToken);
    }
}
