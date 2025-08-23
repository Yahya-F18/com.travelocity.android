package com.expedia.flights.results.sponsoredContent;

import com.expedia.bookings.data.BaseSearchParams;
import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import md0.SponsoredContentContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: SponsoredContentContextMapper.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J3\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/results/sponsoredContent/SponsoredContentContextMapper;", "", "Lcom/expedia/bookings/data/BaseSearchParams;", "baseSearchParams", "", FlightsConstants.LEG_NUMBER, "", "pageName", "sponsoredContentId", "Lmd0/sl3;", "toSponsoredContentContext", "(Lcom/expedia/bookings/data/BaseSearchParams;ILjava/lang/String;Ljava/lang/String;)Lmd0/sl3;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface SponsoredContentContextMapper {
    SponsoredContentContextInput toSponsoredContentContext(@NotNull BaseSearchParams baseSearchParams, int legNumber, String pageName, @NotNull String sponsoredContentId);
}
