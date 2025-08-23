package com.expedia.packages.udp.sponsoredcontent;

import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.packages.data.PackagesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.SponsoredContentContextInput;
import md0.SponsoredContentTargetingInput;
import md0.wl3;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: PackagesUDPSponsoredContentMapperImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/packages/udp/sponsoredcontent/PackagesUDPSponsoredContentMapperImpl;", "Lcom/expedia/packages/udp/sponsoredcontent/PackagesUDPSponsoredContentMapper;", "<init>", "()V", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, "Lmd0/sl3;", "toSponsoredContentContext", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)Lmd0/sl3;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesUDPSponsoredContentMapperImpl implements PackagesUDPSponsoredContentMapper {
    public static final int $stable = 0;

    @Override // com.expedia.packages.udp.sponsoredcontent.PackagesUDPSponsoredContentMapper
    @NotNull
    public SponsoredContentContextInput toSponsoredContentContext(@NotNull PackageSearchParams packageSearchParams) {
        DateInput dateInput;
        Intrinsics.checkNotNullParameter(packageSearchParams, "packageSearchParams");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(packageSearchParams.getOriginId());
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(packageSearchParams.getDestinationId());
        AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(wl3.f205495g);
        LocalDate startDate = packageSearchParams.getStartDate();
        DateInput dateInput2 = null;
        if (startDate != null) {
            dateInput = new DateInput(startDate.getDayOfMonth(), startDate.getMonthOfYear(), startDate.getYear());
        } else {
            dateInput = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(dateInput);
        LocalDate endDate = packageSearchParams.getEndDate();
        if (endDate != null) {
            dateInput2 = new DateInput(endDate.getDayOfMonth(), endDate.getMonthOfYear(), endDate.getYear());
        }
        return new SponsoredContentContextInput(PackagesConstants.PACKAGES_CHECKOUT, "INT", companion.m146518b(new SponsoredContentTargetingInput(companion.m146519c(Integer.valueOf(packageSearchParams.getAdults())), null, companion.m146519c(dateInput2), abstractC46506w0M146519c4, abstractC46506w0M146519c2, companion.m146519c(Integer.valueOf(packageSearchParams.getNumberOfSeatedChildren())), abstractC46506w0M146519c3, abstractC46506w0M146519c, 2, null)), companion.m146517a());
    }
}
