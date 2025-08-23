package p340j9;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import au3.C5427b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.FileSystem;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29139e;
import p283h9.AbstractC31567r;
import p283h9.C31568s;
import p283h9.EnumC31553d;
import p314i9.InterfaceC33914a;
import p340j9.InterfaceC36277h;
import p444n9.C53864a;
import p444n9.C53865b;
import p469o9.C57182m;
import p615t9.C71915m;

/* compiled from: HttpUriFetcher.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 &2\u00020\u0001:\u00025$B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u000fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010 \u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010$\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0082@ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u0004\u0018\u00010\u001e*\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010)J\u0013\u0010+\u001a\u00020**\u00020\u0016H\u0002¢\u0006\u0004\b+\u0010,J\u0013\u0010.\u001a\u00020**\u00020-H\u0002¢\u0006\u0004\b.\u0010/J\u0013\u00101\u001a\u000200*\u00020\u001cH\u0002¢\u0006\u0004\b1\u00102J\u0013\u00103\u001a\u00020-*\u00020\u001cH\u0002¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00107R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00109R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010;R\u0014\u0010=\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u0010<R\u0014\u0010@\u001a\u00020>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010?\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006A"}, m122960d2 = {"Lj9/j;", "Lj9/h;", "", "url", "Lo9/m;", UrlParamsAndKeys.optionsParam, "Lkotlin/Lazy;", "Lokhttp3/Call$Factory;", "callFactory", "Li9/a;", "diskCache", "", "respectCacheHeaders", "<init>", "(Ljava/lang/String;Lo9/m;Lkotlin/Lazy;Lkotlin/Lazy;Z)V", "Lj9/g;", "fetch", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokhttp3/MediaType;", "contentType", "e", "(Ljava/lang/String;Lokhttp3/MediaType;)Ljava/lang/String;", "Li9/a$c;", "h", "()Li9/a$c;", "snapshot", "Lokhttp3/Request;", ReqResponseLog.KEY_REQUEST, "Lokhttp3/Response;", ReqResponseLog.KEY_RESPONSE, "Ln9/a;", "cacheResponse", "n", "(Li9/a$c;Lokhttp3/Request;Lokhttp3/Response;Ln9/a;)Li9/a$c;", "g", "()Lokhttp3/Request;", "b", "(Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PhoneLaunchActivity.TAG, "(Lokhttp3/Request;Lokhttp3/Response;)Z", "j", "(Li9/a$c;)Ln9/a;", "Lh9/r;", "l", "(Li9/a$c;)Lh9/r;", "Lokhttp3/ResponseBody;", "m", "(Lokhttp3/ResponseBody;)Lh9/r;", "Lh9/d;", "k", "(Lokhttp3/Response;)Lh9/d;", "i", "(Lokhttp3/Response;)Lokhttp3/ResponseBody;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "Lo9/m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/Lazy;", "d", "Z", "()Ljava/lang/String;", "diskCacheKey", "Lokio/FileSystem;", "()Lokio/FileSystem;", "fileSystem", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j9.j */
/* loaded from: classes12.dex */
public final class C36279j implements InterfaceC36277h {

    /* renamed from: g */
    @NotNull
    public static final CacheControl f139217g = new CacheControl.Builder().noCache().noStore().build();

    /* renamed from: h */
    @NotNull
    public static final CacheControl f139218h = new CacheControl.Builder().noCache().onlyIfCached().build();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String url;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C57182m options;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy<Call.Factory> callFactory;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy<InterfaceC33914a> diskCache;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean respectCacheHeaders;

    /* compiled from: HttpUriFetcher.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lj9/j$b;", "Lj9/h$a;", "Landroid/net/Uri;", "Lkotlin/Lazy;", "Lokhttp3/Call$Factory;", "callFactory", "Li9/a;", "diskCache", "", "respectCacheHeaders", "<init>", "(Lkotlin/Lazy;Lkotlin/Lazy;Z)V", "data", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/net/Uri;)Z", "Lo9/m;", UrlParamsAndKeys.optionsParam, "Lg9/e;", "imageLoader", "Lj9/h;", "b", "(Landroid/net/Uri;Lo9/m;Lg9/e;)Lj9/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Lazy;", "Z", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: j9.j$b */
    public static final class b implements InterfaceC36277h.a<Uri> {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Lazy<Call.Factory> callFactory;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Lazy<InterfaceC33914a> diskCache;

        /* renamed from: c, reason: from kotlin metadata */
        public final boolean respectCacheHeaders;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull Lazy<? extends Call.Factory> lazy, @NotNull Lazy<? extends InterfaceC33914a> lazy2, boolean z14) {
            this.callFactory = lazy;
            this.diskCache = lazy2;
            this.respectCacheHeaders = z14;
        }

        /* renamed from: c */
        private final boolean m108494c(Uri data) {
            return Intrinsics.m123810e(data.getScheme(), "http") || Intrinsics.m123810e(data.getScheme(), CarSearchUrlQueryParams.SCHEME_HTTPS);
        }

        @Override // p340j9.InterfaceC36277h.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC36277h mo108466a(@NotNull Uri data, @NotNull C57182m options, @NotNull InterfaceC29139e imageLoader) {
            if (m108494c(data)) {
                return new C36279j(data.toString(), options, this.callFactory, this.diskCache, this.respectCacheHeaders);
            }
            return null;
        }
    }

    /* compiled from: HttpUriFetcher.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "coil.fetch.HttpUriFetcher", m123675f = "HttpUriFetcher.kt", m123676l = {223}, m123677m = "executeNetworkRequest")
    /* renamed from: j9.j$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f139227d;

        /* renamed from: f */
        public int f139229f;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f139227d = obj;
            this.f139229f |= Integer.MIN_VALUE;
            return C36279j.this.m108481b(null, this);
        }
    }

    /* compiled from: HttpUriFetcher.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "coil.fetch.HttpUriFetcher", m123675f = "HttpUriFetcher.kt", m123676l = {76, 105}, m123677m = "fetch")
    /* renamed from: j9.j$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f139230d;

        /* renamed from: e */
        public Object f139231e;

        /* renamed from: f */
        public Object f139232f;

        /* renamed from: g */
        public /* synthetic */ Object f139233g;

        /* renamed from: i */
        public int f139235i;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f139233g = obj;
            this.f139235i |= Integer.MIN_VALUE;
            return C36279j.this.fetch(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36279j(@NotNull String str, @NotNull C57182m c57182m, @NotNull Lazy<? extends Call.Factory> lazy, @NotNull Lazy<? extends InterfaceC33914a> lazy2, boolean z14) {
        this.url = str;
        this.options = c57182m;
        this.callFactory = lazy;
        this.diskCache = lazy2;
        this.respectCacheHeaders = z14;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m108481b(okhttp3.Request r5, kotlin.coroutines.Continuation<? super okhttp3.Response> r6) throws java.io.IOException {
        /*
            r4 = this;
            boolean r0 = r6 instanceof p340j9.C36279j.c
            if (r0 == 0) goto L13
            r0 = r6
            j9.j$c r0 = (p340j9.C36279j.c) r0
            int r1 = r0.f139229f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f139229f = r1
            goto L18
        L13:
            j9.j$c r0 = new j9.j$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f139227d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f139229f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r6)
            goto L72
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r6)
            boolean r6 = p615t9.C71915m.m224476r()
            if (r6 == 0) goto L5d
            o9.m r6 = r4.options
            o9.b r6 = r6.getNetworkCachePolicy()
            boolean r6 = r6.getReadEnabled()
            if (r6 != 0) goto L57
            kotlin.Lazy<okhttp3.Call$Factory> r4 = r4.callFactory
            java.lang.Object r4 = r4.getValue()
            okhttp3.Call$Factory r4 = (okhttp3.Call.Factory) r4
            okhttp3.Call r4 = r4.newCall(r5)
            okhttp3.Response r4 = com.google.firebase.perf.network.FirebasePerfOkHttpClient.execute(r4)
            goto L75
        L57:
            android.os.NetworkOnMainThreadException r4 = new android.os.NetworkOnMainThreadException
            r4.<init>()
            throw r4
        L5d:
            kotlin.Lazy<okhttp3.Call$Factory> r4 = r4.callFactory
            java.lang.Object r4 = r4.getValue()
            okhttp3.Call$Factory r4 = (okhttp3.Call.Factory) r4
            okhttp3.Call r4 = r4.newCall(r5)
            r0.f139229f = r3
            java.lang.Object r6 = p615t9.C71904b.m224431a(r4, r0)
            if (r6 != r1) goto L72
            return r1
        L72:
            r4 = r6
            okhttp3.Response r4 = (okhttp3.Response) r4
        L75:
            boolean r5 = r4.isSuccessful()
            if (r5 != 0) goto L92
            int r5 = r4.code()
            r6 = 304(0x130, float:4.26E-43)
            if (r5 == r6) goto L92
            okhttp3.ResponseBody r5 = r4.body()
            if (r5 == 0) goto L8c
            p615t9.C71915m.m224462d(r5)
        L8c:
            coil.network.HttpException r5 = new coil.network.HttpException
            r5.<init>(r4)
            throw r5
        L92:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p340j9.C36279j.m108481b(okhttp3.Request, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: c */
    public final String m108482c() {
        String diskCacheKey = this.options.getDiskCacheKey();
        return diskCacheKey == null ? this.url : diskCacheKey;
    }

    /* renamed from: d */
    public final FileSystem m108483d() {
        InterfaceC33914a value = this.diskCache.getValue();
        Intrinsics.m123812g(value);
        return value.getFileSystem();
    }

    /* renamed from: e */
    public final String m108484e(@NotNull String url, MediaType contentType) {
        String strM224468j;
        String mediaType = contentType != null ? contentType.getMediaType() : null;
        if ((mediaType == null || C41405k.m130413P(mediaType, "text/plain", false, 2, null)) && (strM224468j = C71915m.m224468j(MimeTypeMap.getSingleton(), url)) != null) {
            return strM224468j;
        }
        if (mediaType != null) {
            return StringsKt.m130336l1(mediaType, ';', null, 2, null);
        }
        return null;
    }

    /* renamed from: f */
    public final boolean m108485f(Request request, Response response) {
        if (this.options.getDiskCachePolicy().getWriteEnabled()) {
            return !this.respectCacheHeaders || C53865b.INSTANCE.m168786c(request, response);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v10 */
    @Override // p340j9.InterfaceC36277h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object fetch(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p340j9.AbstractC36276g> r13) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p340j9.C36279j.fetch(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: g */
    public final Request m108486g() {
        Request.Builder builderHeaders = new Request.Builder().url(this.url).headers(this.options.getHeaders());
        for (Map.Entry<Class<?>, Object> entry : this.options.getCom.salesforce.marketingcloud.storage.db.k.a.g java.lang.String().m178310a().entrySet()) {
            Class<?> key = entry.getKey();
            Intrinsics.m123813h(key, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            builderHeaders.tag(key, entry.getValue());
        }
        boolean readEnabled = this.options.getDiskCachePolicy().getReadEnabled();
        boolean readEnabled2 = this.options.getNetworkCachePolicy().getReadEnabled();
        if (!readEnabled2 && readEnabled) {
            builderHeaders.cacheControl(CacheControl.FORCE_CACHE);
        } else if (!readEnabled2 || readEnabled) {
            if (!readEnabled2 && !readEnabled) {
                builderHeaders.cacheControl(f139218h);
            }
        } else if (this.options.getDiskCachePolicy().getWriteEnabled()) {
            builderHeaders.cacheControl(CacheControl.FORCE_NETWORK);
        } else {
            builderHeaders.cacheControl(f139217g);
        }
        return builderHeaders.build();
    }

    /* renamed from: h */
    public final InterfaceC33914a.c m108487h() {
        InterfaceC33914a value;
        if (!this.options.getDiskCachePolicy().getReadEnabled() || (value = this.diskCache.getValue()) == null) {
            return null;
        }
        return value.get(m108482c());
    }

    /* renamed from: i */
    public final ResponseBody m108488i(Response response) {
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody != null) {
            return responseBodyBody;
        }
        throw new IllegalStateException("response body == null");
    }

    /* renamed from: j */
    public final C53864a m108489j(InterfaceC33914a.c cVar) throws Throwable {
        Throwable th4;
        C53864a c53864a;
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(m108483d().source(cVar.getMetadata()));
            try {
                c53864a = new C53864a(bufferedSourceBuffer);
                if (bufferedSourceBuffer != null) {
                    try {
                        bufferedSourceBuffer.close();
                        th4 = null;
                    } catch (Throwable th5) {
                        th4 = th5;
                    }
                } else {
                    th4 = null;
                }
            } catch (Throwable th6) {
                if (bufferedSourceBuffer != null) {
                    try {
                        bufferedSourceBuffer.close();
                    } catch (Throwable th7) {
                        C5427b.m25156a(th6, th7);
                    }
                }
                th4 = th6;
                c53864a = null;
            }
            if (th4 != null) {
                throw th4;
            }
            Intrinsics.m123812g(c53864a);
            return c53864a;
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: k */
    public final EnumC31553d m108490k(Response response) {
        return response.networkResponse() != null ? EnumC31553d.NETWORK : EnumC31553d.DISK;
    }

    /* renamed from: l */
    public final AbstractC31567r m108491l(InterfaceC33914a.c cVar) {
        return C31568s.m93789c(cVar.getData(), m108483d(), m108482c(), cVar);
    }

    /* renamed from: m */
    public final AbstractC31567r m108492m(ResponseBody responseBody) {
        return C31568s.m93787a(responseBody.getSource(), this.options.getContext());
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00c2 A[Catch: all -> 0x007e, Exception -> 0x0081, TRY_LEAVE, TryCatch #10 {Exception -> 0x0081, blocks: (B:15:0x002b, B:18:0x0036, B:37:0x0089, B:71:0x0103, B:38:0x008e, B:30:0x007a, B:39:0x008f, B:55:0x00c2, B:70:0x0100, B:74:0x010b, B:67:0x00f8, B:75:0x010c, B:52:0x00bb), top: B:99:0x002b, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010c A[Catch: all -> 0x007e, Exception -> 0x0081, TRY_LEAVE, TryCatch #10 {Exception -> 0x0081, blocks: (B:15:0x002b, B:18:0x0036, B:37:0x0089, B:71:0x0103, B:38:0x008e, B:30:0x007a, B:39:0x008f, B:55:0x00c2, B:70:0x0100, B:74:0x010b, B:67:0x00f8, B:75:0x010c, B:52:0x00bb), top: B:99:0x002b, outer: #8 }] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p314i9.InterfaceC33914a.c m108493n(p314i9.InterfaceC33914a.c r6, okhttp3.Request r7, okhttp3.Response r8, p444n9.C53864a r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p340j9.C36279j.m108493n(i9.a$c, okhttp3.Request, okhttp3.Response, n9.a):i9.a$c");
    }
}
