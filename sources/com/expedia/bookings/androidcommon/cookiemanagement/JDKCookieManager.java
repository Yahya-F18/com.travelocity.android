package com.expedia.bookings.androidcommon.cookiemanagement;

import com.expedia.bookings.androidcommon.cookiemanagement.vac.VirtualAgentCookieStore;
import com.expedia.bookings.platformfeatures.ForEGCookieHandlerUseOnly;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.DateTimeSource;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41080w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Cookie;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: JDKCookieManager.kt */
@ForEGCookieHandlerUseOnly
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\u001e\u0010\u001e\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001f\u001a\u00020\u0011H\u0016J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010!\u001a\u00020\u0011H\u0016J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020&2\u0006\u0010#\u001a\u00020$H\u0016J\u0016\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020$0(H\u0016J\u001e\u0010%\u001a\u00020&2\u0006\u0010!\u001a\u00020\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020$0(H\u0016J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u001b2\u0006\u0010!\u001a\u00020\u0011H\u0002J\f\u0010+\u001a\u00020**\u00020\u001cH\u0002J\f\u0010,\u001a\u00020\u001c*\u00020*H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/JDKCookieManager;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieStore;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/OkHttpCookieStore;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/vac/VirtualAgentCookieStore;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "cookieManager", "Lcom/expedia/bookings/androidcommon/cookiemanagement/JDKCookieManagerWrapper;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/androidcommon/cookiemanagement/JDKCookieManagerWrapper;Lcom/expedia/bookings/utils/DateTimeSource;)V", "cookieStore", "Ljava/net/CookieStore;", "getCookieStore", "()Ljava/net/CookieStore;", "endpointUrl", "Lokhttp3/HttpUrl;", "getEndpointUrl", "()Lokhttp3/HttpUrl;", "endpointUri", "Ljava/net/URI;", "getEndpointUri", "()Ljava/net/URI;", "save", "", "cookies", "", "Lokhttp3/Cookie;", "cookie", "saveAll", "httpUrl", "retrieveAll", "url", "retrieve", CookieManagementEvent.COOKIE_KEY, "", "delete", "", "cookieKeys", "", "getAll", "Ljava/net/HttpCookie;", "asJDKCookie", "asOkHttp3Cookie", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class JDKCookieManager implements EGCookieStore, OkHttpCookieStore, VirtualAgentCookieStore {
    public static final int $stable = 8;

    @NotNull
    private final JDKCookieManagerWrapper cookieManager;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    public JDKCookieManager(@NotNull EndpointProviderInterface endpointProvider, @NotNull JDKCookieManagerWrapper cookieManager, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        this.endpointProvider = endpointProvider;
        this.cookieManager = cookieManager;
        this.dateTimeSource = dateTimeSource;
    }

    private final HttpCookie asJDKCookie(Cookie cookie) {
        HttpCookie httpCookie = new HttpCookie(cookie.name(), cookie.value());
        httpCookie.setMaxAge(Math.max(0L, cookie.expiresAt() - this.dateTimeSource.instant().toEpochMilli()));
        httpCookie.setDomain(cookie.domain());
        httpCookie.setPath(cookie.path());
        httpCookie.setHttpOnly(cookie.httpOnly());
        httpCookie.setSecure(cookie.secure());
        return httpCookie;
    }

    private final Cookie asOkHttp3Cookie(HttpCookie httpCookie) {
        Cookie.Builder builder = new Cookie.Builder();
        String name = httpCookie.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        builder.name(name);
        String value = httpCookie.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        builder.value(value);
        if (httpCookie.getMaxAge() > 0) {
            builder.expiresAt(this.dateTimeSource.instant().toEpochMilli() + httpCookie.getMaxAge());
        } else {
            builder.expiresAt(httpCookie.getMaxAge());
        }
        String domain = httpCookie.getDomain();
        Intrinsics.checkNotNullExpressionValue(domain, "getDomain(...)");
        builder.domain(domain);
        String path = httpCookie.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        builder.path(path);
        if (httpCookie.isHttpOnly()) {
            builder.httpOnly();
        }
        if (httpCookie.getSecure()) {
            builder.secure();
        }
        return builder.build();
    }

    private final List<HttpCookie> getAll(HttpUrl url) {
        List<HttpCookie> list = getCookieStore().get(url.uri());
        return list == null ? C41063f.m123527n() : list;
    }

    private final CookieStore getCookieStore() {
        CookieStore cookieStore = this.cookieManager.getCookieStore();
        Intrinsics.checkNotNullExpressionValue(cookieStore, "getCookieStore(...)");
        return cookieStore;
    }

    private final URI getEndpointUri() {
        return getEndpointUrl().uri();
    }

    private final HttpUrl getEndpointUrl() {
        return this.endpointProvider.getE3EndpointAsHttpUrl();
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieStore
    public boolean delete(@NotNull String cookieKey) {
        Intrinsics.checkNotNullParameter(cookieKey, "cookieKey");
        return delete(C41080w.m123628d(cookieKey));
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieStore
    @NotNull
    public List<Cookie> retrieve(@NotNull String cookieKey) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(cookieKey, "cookieKey");
        synchronized (this) {
            List<Cookie> listRetrieveAll = retrieveAll();
            arrayList = new ArrayList();
            for (Object obj : listRetrieveAll) {
                if (Intrinsics.m123810e(((Cookie) obj).name(), cookieKey)) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieStore
    @NotNull
    public List<Cookie> retrieveAll() {
        return retrieveAll(getEndpointUrl());
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieStore
    public void save(@NotNull List<Cookie> cookies) {
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        saveAll(cookies, getEndpointUrl());
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.OkHttpCookieStore
    public void saveAll(@NotNull List<Cookie> cookies, @NotNull HttpUrl httpUrl) {
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        Intrinsics.checkNotNullParameter(httpUrl, "httpUrl");
        synchronized (this) {
            try {
                Iterator<T> it = cookies.iterator();
                while (it.hasNext()) {
                    getCookieStore().add(httpUrl.uri(), asJDKCookie((Cookie) it.next()));
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean delete(@org.jetbrains.annotations.NotNull java.util.Set<java.lang.String> r5) {
        /*
            r4 = this;
            java.lang.String r0 = "cookieKeys"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            monitor-enter(r4)
            okhttp3.HttpUrl r0 = r4.getEndpointUrl()     // Catch: java.lang.Throwable -> L34
            java.util.List r0 = r4.getAll(r0)     // Catch: java.lang.Throwable -> L34
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L34
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L34
            r1.<init>()     // Catch: java.lang.Throwable -> L34
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L34
        L19:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L34
            if (r2 == 0) goto L36
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L34
            r3 = r2
            java.net.HttpCookie r3 = (java.net.HttpCookie) r3     // Catch: java.lang.Throwable -> L34
            java.lang.String r3 = r3.getName()     // Catch: java.lang.Throwable -> L34
            boolean r3 = r5.contains(r3)     // Catch: java.lang.Throwable -> L34
            if (r3 == 0) goto L19
            r1.add(r2)     // Catch: java.lang.Throwable -> L34
            goto L19
        L34:
            r5 = move-exception
            goto L78
        L36:
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L34
            r0 = 10
            int r0 = kotlin.collections.C41064g.m123540y(r1, r0)     // Catch: java.lang.Throwable -> L34
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L34
            java.util.Iterator r0 = r1.iterator()     // Catch: java.lang.Throwable -> L34
        L45:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L65
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L34
            java.net.HttpCookie r1 = (java.net.HttpCookie) r1     // Catch: java.lang.Throwable -> L34
            java.net.CookieStore r2 = r4.getCookieStore()     // Catch: java.lang.Throwable -> L34
            java.net.URI r3 = r4.getEndpointUri()     // Catch: java.lang.Throwable -> L34
            boolean r1 = r2.remove(r3, r1)     // Catch: java.lang.Throwable -> L34
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L34
            r5.add(r1)     // Catch: java.lang.Throwable -> L34
            goto L45
        L65:
            boolean r0 = r5.isEmpty()     // Catch: java.lang.Throwable -> L34
            if (r0 != 0) goto L75
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L34
            boolean r5 = r5.contains(r0)     // Catch: java.lang.Throwable -> L34
            if (r5 != 0) goto L75
            r5 = 1
            goto L76
        L75:
            r5 = 0
        L76:
            monitor-exit(r4)
            return r5
        L78:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.cookiemanagement.JDKCookieManager.delete(java.util.Set):boolean");
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.OkHttpCookieStore
    @NotNull
    public List<Cookie> retrieveAll(@NotNull HttpUrl url) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(url, "url");
        synchronized (this) {
            List<HttpCookie> all = getAll(url);
            arrayList = new ArrayList(C41064g.m123540y(all, 10));
            Iterator<T> it = all.iterator();
            while (it.hasNext()) {
                arrayList.add(asOkHttp3Cookie((HttpCookie) it.next()));
            }
        }
        return arrayList;
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieStore
    public void save(@NotNull Cookie cookie) {
        Intrinsics.checkNotNullParameter(cookie, "cookie");
        synchronized (this) {
            getCookieStore().add(getEndpointUri(), asJDKCookie(cookie));
            Unit unit = Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
    @Override // com.expedia.bookings.androidcommon.cookiemanagement.vac.VirtualAgentCookieStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean delete(@org.jetbrains.annotations.NotNull okhttp3.HttpUrl r5, @org.jetbrains.annotations.NotNull java.util.Set<java.lang.String> r6) {
        /*
            r4 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "cookies"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            monitor-enter(r4)
            java.util.List r0 = r4.getAll(r5)     // Catch: java.lang.Throwable -> L36
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L36
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L36
            r1.<init>()     // Catch: java.lang.Throwable -> L36
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L36
        L1b:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L36
            if (r2 == 0) goto L38
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L36
            r3 = r2
            java.net.HttpCookie r3 = (java.net.HttpCookie) r3     // Catch: java.lang.Throwable -> L36
            java.lang.String r3 = r3.getName()     // Catch: java.lang.Throwable -> L36
            boolean r3 = r6.contains(r3)     // Catch: java.lang.Throwable -> L36
            if (r3 == 0) goto L1b
            r1.add(r2)     // Catch: java.lang.Throwable -> L36
            goto L1b
        L36:
            r5 = move-exception
            goto L7a
        L38:
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L36
            r0 = 10
            int r0 = kotlin.collections.C41064g.m123540y(r1, r0)     // Catch: java.lang.Throwable -> L36
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L36
            java.util.Iterator r0 = r1.iterator()     // Catch: java.lang.Throwable -> L36
        L47:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L36
            if (r1 == 0) goto L67
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L36
            java.net.HttpCookie r1 = (java.net.HttpCookie) r1     // Catch: java.lang.Throwable -> L36
            java.net.CookieStore r2 = r4.getCookieStore()     // Catch: java.lang.Throwable -> L36
            java.net.URI r3 = r5.uri()     // Catch: java.lang.Throwable -> L36
            boolean r1 = r2.remove(r3, r1)     // Catch: java.lang.Throwable -> L36
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L36
            r6.add(r1)     // Catch: java.lang.Throwable -> L36
            goto L47
        L67:
            boolean r5 = r6.isEmpty()     // Catch: java.lang.Throwable -> L36
            if (r5 != 0) goto L77
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L36
            boolean r5 = r6.contains(r5)     // Catch: java.lang.Throwable -> L36
            if (r5 != 0) goto L77
            r5 = 1
            goto L78
        L77:
            r5 = 0
        L78:
            monitor-exit(r4)
            return r5
        L7a:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.cookiemanagement.JDKCookieManager.delete(okhttp3.HttpUrl, java.util.Set):boolean");
    }
}
