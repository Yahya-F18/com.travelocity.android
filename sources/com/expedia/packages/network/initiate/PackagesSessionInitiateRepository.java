package com.expedia.packages.network.initiate;

import com.expedia.bookings.data.packages.MultiItemSessionData;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: PackagesSessionInitiateRepository.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/packages/network/initiate/PackagesSessionInitiateRepository;", "", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, "Lws3/q;", "Lcom/expedia/bookings/data/packages/MultiItemSessionData;", "initiateSession", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)Lws3/q;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesSessionInitiateRepository {
    @NotNull
    AbstractC80849q<MultiItemSessionData> initiateSession(@NotNull PackageSearchParams packageSearchParams);
}
