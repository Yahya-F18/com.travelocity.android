package com.expedia.bookings.universallogin;

import android.content.Context;
import com.expedia.bookings.BuildConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t03.InterfaceC71300b;
import t03.InterfaceC71307i;
import x03.EnumC81284e;
import x03.EnumC81319l;

/* compiled from: UniversalLoginConfigurationSource.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/UniversalLoginConfigurationProvider;", "Lcom/expedia/bookings/universallogin/UniversalLoginConfigurationSource;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "currencyCodeProvider", "Lt03/b;", "exposureInputsProvider", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "<init>", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;Lt03/b;Landroid/content/Context;Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "Lt03/i;", "get", "()Lt03/i;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "Lt03/b;", "Landroid/content/Context;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UniversalLoginConfigurationProvider implements UniversalLoginConfigurationSource {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final CurrencyCodeProvider currencyCodeProvider;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    @NotNull
    private final InterfaceC71300b exposureInputsProvider;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    public UniversalLoginConfigurationProvider(@NotNull PointOfSaleSource pointOfSaleSource, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull CurrencyCodeProvider currencyCodeProvider, @NotNull InterfaceC71300b exposureInputsProvider, @NotNull Context context, @NotNull EndpointProviderInterface endpointProvider) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(currencyCodeProvider, "currencyCodeProvider");
        Intrinsics.checkNotNullParameter(exposureInputsProvider, "exposureInputsProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        this.pointOfSaleSource = pointOfSaleSource;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.currencyCodeProvider = currencyCodeProvider;
        this.exposureInputsProvider = exposureInputsProvider;
        this.context = context;
        this.endpointProvider = endpointProvider;
    }

    @Override // com.expedia.bookings.universallogin.UniversalLoginConfigurationSource
    @NotNull
    public InterfaceC71307i get() {
        String duaid = this.deviceUserAgentIdProvider.getDuaid();
        String localeIdentifier = this.pointOfSaleSource.getPointOfSale().getLocaleIdentifier();
        Intrinsics.checkNotNullExpressionValue(localeIdentifier, "getLocaleIdentifier(...)");
        int siteId = this.pointOfSaleSource.getPointOfSale().getSiteId();
        EnumC81284e enumC81284e = EnumC81284e.f335687h;
        String strCurrencyForLocale = this.currencyCodeProvider.currencyForLocale(this.pointOfSaleSource.getPointOfSale().getThreeLetterCountryCode());
        if (strCurrencyForLocale == null) {
            strCurrencyForLocale = "";
        }
        return new UniversalLoginConfiguration("android.com.travelocity.android", BuildConfig.VERSION_NAME, duaid, localeIdentifier, siteId, enumC81284e, strCurrencyForLocale, DeviceUtils.isTablet(this.context) ? EnumC81319l.f335878h : EnumC81319l.f335881k, null, null, "-1", this.exposureInputsProvider, this.endpointProvider.getE3EndpointUrl());
    }
}
