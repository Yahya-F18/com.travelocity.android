package p444n9;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.http.HttpConstants;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import p615t9.C71915m;
import p615t9.C71924v;

/* compiled from: CacheStrategy.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0002\b\nB\u001d\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000f"}, m122960d2 = {"Ln9/b;", "", "Lokhttp3/Request;", "networkRequest", "Ln9/a;", "cacheResponse", "<init>", "(Lokhttp3/Request;Ln9/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lokhttp3/Request;", "b", "()Lokhttp3/Request;", "Ln9/a;", "()Ln9/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n9.b */
/* loaded from: classes12.dex */
public final class C53865b {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final Request networkRequest;

    /* renamed from: b, reason: from kotlin metadata */
    public final C53864a cacheResponse;

    /* compiled from: CacheStrategy.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Ln9/b$a;", "", "<init>", "()V", "Lokhttp3/Request;", ReqResponseLog.KEY_REQUEST, "Lokhttp3/Response;", ReqResponseLog.KEY_RESPONSE, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lokhttp3/Request;Lokhttp3/Response;)Z", "Ln9/a;", "b", "(Lokhttp3/Request;Ln9/a;)Z", "Lokhttp3/Headers;", "cachedHeaders", "networkHeaders", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lokhttp3/Headers;Lokhttp3/Headers;)Lokhttp3/Headers;", "", "name", "e", "(Ljava/lang/String;)Z", "d", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: n9.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Headers m168784a(@NotNull Headers cachedHeaders, @NotNull Headers networkHeaders) {
            Headers.Builder builder = new Headers.Builder();
            int size = cachedHeaders.size();
            for (int i14 = 0; i14 < size; i14++) {
                String strName = cachedHeaders.name(i14);
                String strValue = cachedHeaders.value(i14);
                if ((!C41405k.m130398A("Warning", strName, true) || !C41405k.m130413P(strValue, "1", false, 2, null)) && (m168787d(strName) || !m168788e(strName) || networkHeaders.get(strName) == null)) {
                    builder.add(strName, strValue);
                }
            }
            int size2 = networkHeaders.size();
            for (int i15 = 0; i15 < size2; i15++) {
                String strName2 = networkHeaders.name(i15);
                if (!m168787d(strName2) && m168788e(strName2)) {
                    builder.add(strName2, networkHeaders.value(i15));
                }
            }
            return builder.build();
        }

        /* renamed from: b */
        public final boolean m168785b(@NotNull Request request, @NotNull C53864a response) {
            return (request.cacheControl().noStore() || response.m168773a().noStore() || Intrinsics.m123810e(response.getResponseHeaders().get("Vary"), "*")) ? false : true;
        }

        /* renamed from: c */
        public final boolean m168786c(@NotNull Request request, @NotNull Response response) {
            return (request.cacheControl().noStore() || response.cacheControl().noStore() || Intrinsics.m123810e(response.headers().get("Vary"), "*")) ? false : true;
        }

        /* renamed from: d */
        public final boolean m168787d(String name) {
            return C41405k.m130398A(HttpConstants.Headers.CONTENT_LENGTH, name, true) || C41405k.m130398A("Content-Encoding", name, true) || C41405k.m130398A(HttpConstants.Headers.CONTENT_TYPE, name, true);
        }

        /* renamed from: e */
        public final boolean m168788e(String name) {
            return (C41405k.m130398A("Connection", name, true) || C41405k.m130398A("Keep-Alive", name, true) || C41405k.m130398A(HttpConstants.Headers.PROXY_AUTHENTICATE, name, true) || C41405k.m130398A(HttpConstants.Headers.PROXY_AUTHORIZATION, name, true) || C41405k.m130398A("TE", name, true) || C41405k.m130398A("Trailers", name, true) || C41405k.m130398A("Transfer-Encoding", name, true) || C41405k.m130398A("Upgrade", name, true)) ? false : true;
        }

        public Companion() {
        }
    }

    /* compiled from: CacheStrategy.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0015R\u0016\u0010\"\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0018R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Ln9/b$b;", "", "Lokhttp3/Request;", ReqResponseLog.KEY_REQUEST, "Ln9/a;", "cacheResponse", "<init>", "(Lokhttp3/Request;Ln9/a;)V", "Ln9/b;", "b", "()Ln9/b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "d", "(Lokhttp3/Request;)Z", "Lokhttp3/Request;", "Ln9/a;", "Ljava/util/Date;", "Ljava/util/Date;", "servedDate", "", "Ljava/lang/String;", "servedDateString", "e", "lastModified", PhoneLaunchActivity.TAG, "lastModifiedString", "g", "expires", "h", "J", "sentRequestMillis", "i", "receivedResponseMillis", "j", "etag", "", "k", "I", "ageSeconds", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: n9.b$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Request request;

        /* renamed from: b, reason: from kotlin metadata */
        public final C53864a cacheResponse;

        /* renamed from: c, reason: from kotlin metadata */
        public Date servedDate;

        /* renamed from: d, reason: from kotlin metadata */
        public String servedDateString;

        /* renamed from: e, reason: from kotlin metadata */
        public Date lastModified;

        /* renamed from: f, reason: from kotlin metadata */
        public String lastModifiedString;

        /* renamed from: g, reason: from kotlin metadata */
        public Date expires;

        /* renamed from: h, reason: from kotlin metadata */
        public long sentRequestMillis;

        /* renamed from: i, reason: from kotlin metadata */
        public long receivedResponseMillis;

        /* renamed from: j, reason: from kotlin metadata */
        public String etag;

        /* renamed from: k, reason: from kotlin metadata */
        public int ageSeconds;

        public b(@NotNull Request request, C53864a c53864a) {
            this.request = request;
            this.cacheResponse = c53864a;
            this.ageSeconds = -1;
            if (c53864a != null) {
                this.sentRequestMillis = c53864a.getSentRequestAtMillis();
                this.receivedResponseMillis = c53864a.getReceivedResponseAtMillis();
                Headers responseHeaders = c53864a.getResponseHeaders();
                int size = responseHeaders.size();
                for (int i14 = 0; i14 < size; i14++) {
                    String strName = responseHeaders.name(i14);
                    if (C41405k.m130398A(strName, "Date", true)) {
                        this.servedDate = responseHeaders.getDate("Date");
                        this.servedDateString = responseHeaders.value(i14);
                    } else if (C41405k.m130398A(strName, "Expires", true)) {
                        this.expires = responseHeaders.getDate("Expires");
                    } else if (C41405k.m130398A(strName, "Last-Modified", true)) {
                        this.lastModified = responseHeaders.getDate("Last-Modified");
                        this.lastModifiedString = responseHeaders.value(i14);
                    } else if (C41405k.m130398A(strName, "ETag", true)) {
                        this.etag = responseHeaders.value(i14);
                    } else if (C41405k.m130398A(strName, "Age", true)) {
                        this.ageSeconds = C71915m.m224483y(responseHeaders.value(i14), -1);
                    }
                }
            }
        }

        /* renamed from: a */
        public final long m168789a() {
            Date date = this.servedDate;
            long jMax = date != null ? Math.max(0L, this.receivedResponseMillis - date.getTime()) : 0L;
            int i14 = this.ageSeconds;
            if (i14 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i14));
            }
            return jMax + (this.receivedResponseMillis - this.sentRequestMillis) + (C71924v.f288342a.m224501a() - this.receivedResponseMillis);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* renamed from: b */
        public final C53865b m168790b() {
            String str;
            C53864a c53864a = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            Object[] objArr6 = 0;
            Object[] objArr7 = 0;
            Object[] objArr8 = 0;
            Object[] objArr9 = 0;
            Object[] objArr10 = 0;
            Object[] objArr11 = 0;
            Object[] objArr12 = 0;
            if (this.cacheResponse == null) {
                return new C53865b(this.request, c53864a, objArr12 == true ? 1 : 0);
            }
            if (this.request.isHttps() && !this.cacheResponse.getIsTls()) {
                return new C53865b(this.request, objArr11 == true ? 1 : 0, objArr10 == true ? 1 : 0);
            }
            CacheControl cacheControlM168773a = this.cacheResponse.m168773a();
            if (!C53865b.INSTANCE.m168785b(this.request, this.cacheResponse)) {
                return new C53865b(this.request, objArr9 == true ? 1 : 0, objArr8 == true ? 1 : 0);
            }
            CacheControl cacheControl = this.request.cacheControl();
            if (cacheControl.noCache() || m168792d(this.request)) {
                return new C53865b(this.request, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
            }
            long jM168789a = m168789a();
            long jM168791c = m168791c();
            if (cacheControl.maxAgeSeconds() != -1) {
                jM168791c = Math.min(jM168791c, TimeUnit.SECONDS.toMillis(cacheControl.maxAgeSeconds()));
            }
            long millis = 0;
            long millis2 = cacheControl.minFreshSeconds() != -1 ? TimeUnit.SECONDS.toMillis(cacheControl.minFreshSeconds()) : 0L;
            if (!cacheControlM168773a.mustRevalidate() && cacheControl.maxStaleSeconds() != -1) {
                millis = TimeUnit.SECONDS.toMillis(cacheControl.maxStaleSeconds());
            }
            if (!cacheControlM168773a.noCache() && jM168789a + millis2 < jM168791c + millis) {
                return new C53865b(objArr7 == true ? 1 : 0, this.cacheResponse, objArr6 == true ? 1 : 0);
            }
            String str2 = this.etag;
            if (str2 != null) {
                Intrinsics.m123812g(str2);
                str = "If-None-Match";
            } else {
                str = "If-Modified-Since";
                if (this.lastModified != null) {
                    str2 = this.lastModifiedString;
                    Intrinsics.m123812g(str2);
                } else {
                    if (this.servedDate == null) {
                        return new C53865b(this.request, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0);
                    }
                    str2 = this.servedDateString;
                    Intrinsics.m123812g(str2);
                }
            }
            return new C53865b(this.request.newBuilder().addHeader(str, str2).build(), this.cacheResponse, objArr5 == true ? 1 : 0);
        }

        /* renamed from: c */
        public final long m168791c() {
            C53864a c53864a = this.cacheResponse;
            Intrinsics.m123812g(c53864a);
            if (c53864a.m168773a().maxAgeSeconds() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.maxAgeSeconds());
            }
            Date date = this.expires;
            if (date != null) {
                Date date2 = this.servedDate;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.receivedResponseMillis);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.lastModified != null && this.request.url().query() == null) {
                Date date3 = this.servedDate;
                long time2 = date3 != null ? date3.getTime() : this.sentRequestMillis;
                Date date4 = this.lastModified;
                Intrinsics.m123812g(date4);
                long time3 = time2 - date4.getTime();
                if (time3 > 0) {
                    return time3 / 10;
                }
            }
            return 0L;
        }

        /* renamed from: d */
        public final boolean m168792d(Request request) {
            return (request.header("If-Modified-Since") == null && request.header("If-None-Match") == null) ? false : true;
        }
    }

    public /* synthetic */ C53865b(Request request, C53864a c53864a, DefaultConstructorMarker defaultConstructorMarker) {
        this(request, c53864a);
    }

    /* renamed from: a, reason: from getter */
    public final C53864a getCacheResponse() {
        return this.cacheResponse;
    }

    /* renamed from: b, reason: from getter */
    public final Request getNetworkRequest() {
        return this.networkRequest;
    }

    public C53865b(Request request, C53864a c53864a) {
        this.networkRequest = request;
        this.cacheResponse = c53864a;
    }
}
