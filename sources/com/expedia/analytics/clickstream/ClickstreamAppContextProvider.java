package com.expedia.analytics.clickstream;

import com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import com.p063eg.clickstream.ClickstreamApplicationDataProvider;
import com.p063eg.clickstream.schema_v4.android_application.AndroidApplication;
import com.p063eg.clickstream.schema_v4.android_application.Experience;
import com.p063eg.clickstream.schema_v4.android_application.Identifiers;
import com.p063eg.clickstream.schema_v4.android_application.PointOfSale;
import com.p063eg.clickstream.schema_v5.android_application.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamAppContextProvider.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010$\u001a\u00020%H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020!X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006&"}, m122960d2 = {"Lcom/expedia/analytics/clickstream/ClickstreamAppContextProvider;", "Lcom/eg/clickstream/ClickstreamApplicationDataProvider;", "brandNameSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "currencyCodeProvider", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "posSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "duaidProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;)V", "brandName", "", "getBrandName$analytics_release", "()Ljava/lang/String;", "identifiersV4", "Lcom/eg/clickstream/schema_v4/android_application/Identifiers;", "getIdentifiersV4$analytics_release", "()Lcom/eg/clickstream/schema_v4/android_application/Identifiers;", "pointOfSaleV4", "Lcom/eg/clickstream/schema_v4/android_application/PointOfSale;", "getPointOfSaleV4$analytics_release", "()Lcom/eg/clickstream/schema_v4/android_application/PointOfSale;", "getApplicationDataV4", "Lcom/eg/clickstream/schema_v4/android_application/AndroidApplication;", "identifiersV5", "Lcom/eg/clickstream/schema_v5/android_application/Identifiers;", "getIdentifiersV5$analytics_release", "()Lcom/eg/clickstream/schema_v5/android_application/Identifiers;", "pointOfSaleV5", "Lcom/eg/clickstream/schema_v5/android_application/PointOfSale;", "getPointOfSaleV5$analytics_release", "()Lcom/eg/clickstream/schema_v5/android_application/PointOfSale;", "getApplicationDataV5", "Lcom/eg/clickstream/schema_v5/android_application/AndroidApplication;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ClickstreamAppContextProvider implements ClickstreamApplicationDataProvider {

    @NotNull
    private final String brandName;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final DeviceUserAgentIdProvider duaidProvider;

    @NotNull
    private final Identifiers identifiersV4;

    @NotNull
    private final PointOfSale pointOfSaleV4;

    @NotNull
    private final com.p063eg.clickstream.schema_v5.android_application.PointOfSale pointOfSaleV5;

    public ClickstreamAppContextProvider(@NotNull BrandNameSource brandNameSource, @NotNull CurrencyCodeProvider currencyCodeProvider, @NotNull PointOfSaleSource posSource, @NotNull BuildConfigProvider buildConfigProvider, @NotNull DeviceUserAgentIdProvider duaidProvider) {
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(currencyCodeProvider, "currencyCodeProvider");
        Intrinsics.checkNotNullParameter(posSource, "posSource");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        this.buildConfigProvider = buildConfigProvider;
        this.duaidProvider = duaidProvider;
        this.brandName = brandNameSource.getBrandName();
        this.identifiersV4 = new Identifiers(duaidProvider.getDuaid());
        this.pointOfSaleV4 = new PointOfSale(posSource.getPointOfSale().getPointOfSaleId().name(), posSource.getPointOfSale().getLocaleIdentifier(), currencyCodeProvider.currencyForLocale(posSource.getPointOfSale().getThreeLetterCountryCode()), null, brandNameSource.getBrandNameInEnglish(), brandNameSource.getBrandNameInEnglish(), null, null, null, null, 968, null);
        this.pointOfSaleV5 = new com.p063eg.clickstream.schema_v5.android_application.PointOfSale(posSource.getPointOfSale().getPointOfSaleId().name(), posSource.getPointOfSale().getLocaleIdentifier(), currencyCodeProvider.currencyForLocale(posSource.getPointOfSale().getThreeLetterCountryCode()), null, brandNameSource.getBrandNameInEnglish(), brandNameSource.getBrandNameInEnglish(), null, null, null, null, 968, null);
    }

    @Override // com.p063eg.clickstream.ClickstreamApplicationDataProvider
    @NotNull
    public AndroidApplication getApplicationDataV4() {
        return new AndroidApplication(this.identifiersV4, this.pointOfSaleV4, new Experience(null, null, this.buildConfigProvider.getFlavor(), this.buildConfigProvider.getVersionName(), 3, null));
    }

    @Override // com.p063eg.clickstream.ClickstreamApplicationDataProvider
    @NotNull
    public com.p063eg.clickstream.schema_v5.android_application.AndroidApplication getApplicationDataV5() {
        Event event = new Event(null, 1, null);
        com.p063eg.clickstream.schema_v5.android_application.Experience experience = new com.p063eg.clickstream.schema_v5.android_application.Experience(null, null, this.buildConfigProvider.getFlavor(), this.buildConfigProvider.getVersionName(), 3, null);
        return new com.p063eg.clickstream.schema_v5.android_application.AndroidApplication(event, getIdentifiersV5$analytics_release(), this.pointOfSaleV5, experience, null, 16, null);
    }

    @NotNull
    /* renamed from: getBrandName$analytics_release, reason: from getter */
    public final String getBrandName() {
        return this.brandName;
    }

    @NotNull
    /* renamed from: getIdentifiersV4$analytics_release, reason: from getter */
    public final Identifiers getIdentifiersV4() {
        return this.identifiersV4;
    }

    @NotNull
    public final com.p063eg.clickstream.schema_v5.android_application.Identifiers getIdentifiersV5$analytics_release() {
        return new com.p063eg.clickstream.schema_v5.android_application.Identifiers(this.duaidProvider.getDuaid(), AdvertisingIdUtils.getIDFA(), null, 4, null);
    }

    @NotNull
    /* renamed from: getPointOfSaleV4$analytics_release, reason: from getter */
    public final PointOfSale getPointOfSaleV4() {
        return this.pointOfSaleV4;
    }

    @NotNull
    /* renamed from: getPointOfSaleV5$analytics_release, reason: from getter */
    public final com.p063eg.clickstream.schema_v5.android_application.PointOfSale getPointOfSaleV5() {
        return this.pointOfSaleV5;
    }
}
