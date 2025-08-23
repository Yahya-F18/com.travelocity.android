package com.expedia.bookings.androidcommon.cookiemanagement;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: CookieDomainNameProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\bH\u0016J \u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u001a\u0010\r\u001a\u00020\u000e*\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieDomainNameProviderImpl;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieDomainNameProvider;", "e3EndPointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "hotelsStrings", "", "", "getCookieDomainName", "extractDomain", "domainString", UrlParamsAndKeys.optionsParam, "containsAny", "", "strings", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class CookieDomainNameProviderImpl implements CookieDomainNameProvider {

    @NotNull
    private static final String DOMAIN_HOTEIS = "hoteis.com";

    @NotNull
    private static final String DOMAIN_HOTELES = "hoteles.com";

    @NotNull
    private static final String DOMAIN_HOTELS = "hotels.com";

    @NotNull
    private static final String WWW_PREFIX = "www.";

    @NotNull
    private final EndpointProviderInterface e3EndPointProvider;

    @NotNull
    private final List<String> hotelsStrings;
    public static final int $stable = 8;

    public CookieDomainNameProviderImpl(@NotNull EndpointProviderInterface e3EndPointProvider) {
        Intrinsics.checkNotNullParameter(e3EndPointProvider, "e3EndPointProvider");
        this.e3EndPointProvider = e3EndPointProvider;
        this.hotelsStrings = C41063f.m123530q(DOMAIN_HOTELS, DOMAIN_HOTELES, DOMAIN_HOTEIS);
    }

    private final boolean containsAny(String str, List<String> list) {
        List<String> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (StringsKt.m130301U(str, (String) it.next(), false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    private final String extractDomain(String domainString, List<String> options) {
        Object obj;
        Iterator<T> it = options.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (StringsKt.m130301U(domainString, (String) next, false, 2, null)) {
                obj = next;
                break;
            }
        }
        return (String) obj;
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.CookieDomainNameProvider
    @NotNull
    public String getCookieDomainName() {
        String domainUrl = this.e3EndPointProvider.getDomainUrl();
        if (!containsAny(domainUrl, this.hotelsStrings)) {
            return C41405k.m130405H(domainUrl, WWW_PREFIX, "", true);
        }
        String strExtractDomain = extractDomain(domainUrl, this.hotelsStrings);
        return strExtractDomain == null ? DOMAIN_HOTELS : strExtractDomain;
    }
}
