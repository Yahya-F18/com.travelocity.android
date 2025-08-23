package com.expedia.bookings.data.pos;

import android.content.res.AssetManager;
import com.expedia.bookings.androidcommon.utils.IoUtils;
import com.expedia.bookings.apollographql.SiteConfigurationsQuery;
import com.expedia.bookings.apollographql.type.SiteConfigurationsRequestInput;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import ma.C46504v0;
import okhttp3.HttpUrl;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import qa.C62139a;

/* compiled from: SiteConfigProvider.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J\u0016\u0010\u0011\u001a\u00020\u00122\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013H\u0016J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/pos/SiteConfigProvider;", "Lcom/expedia/bookings/data/pos/SiteConfigSource;", "assetManager", "Landroid/content/res/AssetManager;", "siteConfigurationPath", "", "<init>", "(Landroid/content/res/AssetManager;Ljava/lang/String;)V", "getAssetManager", "()Landroid/content/res/AssetManager;", "getSiteConfigurationPath", "()Ljava/lang/String;", SiteConfigurationsQuery.OPERATION_NAME, "", "Lcom/expedia/bookings/apollographql/SiteConfigurationsQuery$SiteConfiguration;", "getSiteConfigList", "siteConfigData", "setDomains", "", "", "getDomains", "", "getTopPrivateDomains", "domain", "DomainList", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SiteConfigProvider implements SiteConfigSource {

    @NotNull
    private final AssetManager assetManager;

    @NotNull
    private final String siteConfigurationPath;
    public static final int $stable = 8;

    @NotNull
    private static final Set<String> domainSet = new LinkedHashSet();

    public SiteConfigProvider(@NotNull AssetManager assetManager, @NotNull String siteConfigurationPath) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(siteConfigurationPath, "siteConfigurationPath");
        this.assetManager = assetManager;
        this.siteConfigurationPath = siteConfigurationPath;
    }

    private final List<SiteConfigurationsQuery.SiteConfiguration> getSiteConfigList(String siteConfigData) {
        SiteConfigurationsQuery.Data data = (SiteConfigurationsQuery.Data) C46504v0.m146508f(new SiteConfigurationsQuery(new SiteConfigurationsRequestInput(C41063f.m123527n())), C62139a.m193571c(new Buffer().writeUtf8(siteConfigData)), null, null, 6, null).data;
        if (data != null) {
            return data.getSiteConfigurations();
        }
        throw new IllegalStateException("Could not find site configurations");
    }

    @NotNull
    public final AssetManager getAssetManager() {
        return this.assetManager;
    }

    @NotNull
    public final Set<String> getDomains() {
        return domainSet;
    }

    @NotNull
    public final String getSiteConfigurationPath() {
        return this.siteConfigurationPath;
    }

    @NotNull
    public final String getTopPrivateDomains(@NotNull String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        if (C41405k.m130413P(domain, "http", false, 2, null) && C41405k.m130413P(domain, CarSearchUrlQueryParams.SCHEME_HTTPS, false, 2, null)) {
            String str = HttpUrl.INSTANCE.get(domain).topPrivateDomain();
            return str == null ? "" : str;
        }
        String str2 = HttpUrl.INSTANCE.get(Constants.HTTPS_PREFIX + domain).topPrivateDomain();
        return str2 == null ? "" : str2;
    }

    @Override // com.expedia.bookings.data.pos.SiteConfigSource
    public void setDomains(@NotNull List<SiteConfigurationsQuery.SiteConfiguration> siteConfigurations) {
        Intrinsics.checkNotNullParameter(siteConfigurations, "siteConfigurations");
        Set<String> set = domainSet;
        List<SiteConfigurationsQuery.SiteConfiguration> list = siteConfigurations;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(getTopPrivateDomains(((SiteConfigurationsQuery.SiteConfiguration) it.next()).getDomain()));
        }
        C41068k.m123544E(set, arrayList);
    }

    @Override // com.expedia.bookings.data.pos.SiteConfigSource
    @NotNull
    public List<SiteConfigurationsQuery.SiteConfiguration> siteConfigurations() {
        String strConvertStreamToString = IoUtils.convertStreamToString(this.assetManager.open(this.siteConfigurationPath));
        Intrinsics.m123812g(strConvertStreamToString);
        return getSiteConfigList(strConvertStreamToString);
    }
}
