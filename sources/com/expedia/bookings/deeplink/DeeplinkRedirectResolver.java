package com.expedia.bookings.deeplink;

import com.expedia.bookings.deeplink.DeepLinkLogger;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.services.deeplinks.DeeplinkRedirectService;
import com.expedia.util.SystemTimeSource;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: DeeplinkRedirectResolver.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u0012J)\u0010!\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\"J\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R$\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\u00130,j\b\u0012\u0004\u0012\u00020\u0013`-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/DeeplinkRedirectResolver;", "", "Lcom/expedia/bookings/services/deeplinks/DeeplinkRedirectService;", "deeplinkRedirectService", "Lcom/expedia/util/SystemTimeSource;", "systemTimeSource", "Lcom/expedia/bookings/deeplink/ShortlyHostnameSource;", "shortlyHostnameSource", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "Lcom/expedia/bookings/deeplink/DeepLinkLogger;", "deepLinkLogger", "<init>", "(Lcom/expedia/bookings/services/deeplinks/DeeplinkRedirectService;Lcom/expedia/util/SystemTimeSource;Lcom/expedia/bookings/deeplink/ShortlyHostnameSource;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/deeplink/DeepLinkLogger;)V", "Lokhttp3/HttpUrl;", "originalUrl", "", "isRedirectUrl", "(Lokhttp3/HttpUrl;)Z", "", "urlHost", "isShortUrl", "(Ljava/lang/String;)Z", "", "startTime", "endTime", "", "getTimeDuration", "(JJ)D", "url", "isValidEmailDeeplinkTrackingDomain", "redirectPath", "isShortLink", "getRedirectedHttpUrl", "(Lokhttp3/HttpUrl;Ljava/lang/String;Z)Lokhttp3/HttpUrl;", "Lws3/q;", "Lcom/expedia/bookings/deeplink/DeepLinkRedirectResolveData;", "resolve", "(Lokhttp3/HttpUrl;)Lws3/q;", "Lcom/expedia/bookings/services/deeplinks/DeeplinkRedirectService;", "Lcom/expedia/util/SystemTimeSource;", "Lcom/expedia/bookings/deeplink/ShortlyHostnameSource;", "Lcom/expedia/bookings/features/FeatureSource;", "Lcom/expedia/bookings/deeplink/DeepLinkLogger;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "emailDeeplinkTrackingDomainList", "Ljava/util/ArrayList;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DeeplinkRedirectResolver {

    @NotNull
    private final DeepLinkLogger deepLinkLogger;

    @NotNull
    private final DeeplinkRedirectService deeplinkRedirectService;

    @NotNull
    private final ArrayList<String> emailDeeplinkTrackingDomainList;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final ShortlyHostnameSource shortlyHostnameSource;

    @NotNull
    private final SystemTimeSource systemTimeSource;

    public DeeplinkRedirectResolver(@NotNull DeeplinkRedirectService deeplinkRedirectService, @NotNull SystemTimeSource systemTimeSource, @NotNull ShortlyHostnameSource shortlyHostnameSource, @NotNull FeatureSource featureSource, @NotNull DeepLinkLogger deepLinkLogger) {
        Intrinsics.checkNotNullParameter(deeplinkRedirectService, "deeplinkRedirectService");
        Intrinsics.checkNotNullParameter(systemTimeSource, "systemTimeSource");
        Intrinsics.checkNotNullParameter(shortlyHostnameSource, "shortlyHostnameSource");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(deepLinkLogger, "deepLinkLogger");
        this.deeplinkRedirectService = deeplinkRedirectService;
        this.systemTimeSource = systemTimeSource;
        this.shortlyHostnameSource = shortlyHostnameSource;
        this.featureSource = featureSource;
        this.deepLinkLogger = deepLinkLogger;
        this.emailDeeplinkTrackingDomainList = C41063f.m123521h("click.eg.expedia.com", "click.eg.hotels.com", "click.eg.vrbo.com", "click.eg.cheaptickets.com", "click.eg.orbitz.com", "click.eg.wotif.com", "click.eg.lastminute.com.au", "click.eg.ebookers.com", "click.eg.mrjet.se", "click.eg.travelocity.com", "click.eg.carrentals.com");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HttpUrl getRedirectedHttpUrl(HttpUrl originalUrl, String redirectPath, boolean isShortLink) {
        if (StringsKt.m130339n0(redirectPath)) {
            return null;
        }
        if (this.deeplinkRedirectService.getFollowRedirects()) {
            return HttpUrl.INSTANCE.parse(redirectPath);
        }
        if (!isShortLink) {
            redirectPath = originalUrl.scheme() + "://" + originalUrl.host() + redirectPath;
        }
        return HttpUrl.INSTANCE.parse(redirectPath);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final double getTimeDuration(long startTime, long endTime) {
        return (endTime - startTime) / 1000.0d;
    }

    private final boolean isRedirectUrl(HttpUrl originalUrl) {
        String strEncodedPath = originalUrl.encodedPath();
        String str = (String) CollectionsKt.firstOrNull(originalUrl.pathSegments());
        return C41405k.m130398A(str, "go", true) || C41405k.m130411N(strEncodedPath, "/legacyGOTO", true) || C41405k.m130411N(strEncodedPath, "/pubspec/scripts/eap.asp", true) || C41405k.m130398A(str, "emailclick", true) || isValidEmailDeeplinkTrackingDomain(originalUrl);
    }

    private final boolean isShortUrl(String urlHost) {
        return Intrinsics.m123810e(urlHost, this.shortlyHostnameSource.shortlyHostname()) || C41405k.m130398A(urlHost, "click.mail.hotels.com", true);
    }

    private final boolean isValidEmailDeeplinkTrackingDomain(HttpUrl url) {
        return this.featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getValidateEmailDeeplinkTrackingDomain()) && this.emailDeeplinkTrackingDomainList.contains(url.host());
    }

    @NotNull
    public final AbstractC80849q<DeepLinkRedirectResolveData> resolve(@NotNull final HttpUrl originalUrl) {
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        final Ref.DoubleRef doubleRef = new Ref.DoubleRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final boolean zIsShortUrl = isShortUrl(originalUrl.host());
        if (!isRedirectUrl(originalUrl) && !zIsShortUrl) {
            AbstractC80849q<DeepLinkRedirectResolveData> abstractC80849qJust = AbstractC80849q.just(new DeepLinkRedirectResolveData(originalUrl, null, originalUrl, doubleRef.f160324d, booleanRef.f160321d, false));
            Intrinsics.m123812g(abstractC80849qJust);
            return abstractC80849qJust;
        }
        final long jCurrentTimeMillis = this.systemTimeSource.currentTimeMillis();
        AbstractC80849q<DeepLinkRedirectResolveData> abstractC80849qOnErrorReturn = this.deeplinkRedirectService.resolve(originalUrl.getUrl()).doOnNext(new InterfaceC88517g() { // from class: com.expedia.bookings.deeplink.DeeplinkRedirectResolver.resolve.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                long jCurrentTimeMillis2 = DeeplinkRedirectResolver.this.systemTimeSource.currentTimeMillis();
                doubleRef.f160324d = DeeplinkRedirectResolver.this.getTimeDuration(jCurrentTimeMillis, jCurrentTimeMillis2);
            }
        }).doOnError(new InterfaceC88517g() { // from class: com.expedia.bookings.deeplink.DeeplinkRedirectResolver.resolve.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                doubleRef.f160324d = DeeplinkRedirectResolver.this.getTimeDuration(jCurrentTimeMillis, DeeplinkRedirectResolver.this.systemTimeSource.currentTimeMillis());
                booleanRef.f160321d = (throwable instanceof TimeoutException) || (throwable instanceof SocketTimeoutException);
                DeepLinkLogger.DefaultImpls.logDeepLinkFailure$default(DeeplinkRedirectResolver.this.deepLinkLogger, originalUrl.getUrl(), null, "Exception : " + throwable, 2, null);
            }
        }).map(new InterfaceC88525o() { // from class: com.expedia.bookings.deeplink.DeeplinkRedirectResolver.resolve.3
            @Override // zs3.InterfaceC88525o
            public final DeepLinkRedirectResolveData apply(String redirectPath) {
                Intrinsics.checkNotNullParameter(redirectPath, "redirectPath");
                HttpUrl redirectedHttpUrl = DeeplinkRedirectResolver.this.getRedirectedHttpUrl(originalUrl, redirectPath, zIsShortUrl);
                if (redirectedHttpUrl != null) {
                    return new DeepLinkRedirectResolveData(originalUrl, redirectedHttpUrl, redirectedHttpUrl, doubleRef.f160324d, booleanRef.f160321d, true);
                }
                HttpUrl httpUrl = originalUrl;
                return new DeepLinkRedirectResolveData(httpUrl, null, httpUrl, doubleRef.f160324d, booleanRef.f160321d, true);
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.bookings.deeplink.DeeplinkRedirectResolver.resolve.4
            @Override // zs3.InterfaceC88525o
            public final DeepLinkRedirectResolveData apply(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                HttpUrl httpUrl = originalUrl;
                return new DeepLinkRedirectResolveData(httpUrl, null, httpUrl, doubleRef.f160324d, booleanRef.f160321d, true);
            }
        });
        Intrinsics.m123812g(abstractC80849qOnErrorReturn);
        return abstractC80849qOnErrorReturn;
    }
}
