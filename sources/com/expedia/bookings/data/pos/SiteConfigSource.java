package com.expedia.bookings.data.pos;

import com.expedia.bookings.apollographql.SiteConfigurationsQuery;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SiteConfigSource.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010!\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/pos/SiteConfigSource;", "", SiteConfigurationsQuery.OPERATION_NAME, "", "Lcom/expedia/bookings/apollographql/SiteConfigurationsQuery$SiteConfiguration;", "setDomains", "", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface SiteConfigSource {
    void setDomains(@NotNull List<SiteConfigurationsQuery.SiteConfiguration> siteConfigurations);

    @NotNull
    List<SiteConfigurationsQuery.SiteConfiguration> siteConfigurations();
}
