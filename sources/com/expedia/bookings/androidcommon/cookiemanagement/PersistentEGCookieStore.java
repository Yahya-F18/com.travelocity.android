package com.expedia.bookings.androidcommon.cookiemanagement;

import android.webkit.CookieManager;
import androidx.webkit.C4870a;
import com.expedia.bookings.androidcommon.cookiemanagement.util.CookieExpiryGenerator;
import com.expedia.bookings.androidcommon.cookiemanagement.util.PlatformDeviceCookieUtil;
import com.expedia.bookings.androidcommon.cookiemanagement.vac.VirtualAgentCookieStore;
import com.expedia.bookings.androidcommon.cookiemanagement.webview.EGWebViewFeature;
import com.expedia.bookings.platformfeatures.ForEGCookieHandlerUseOnly;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.ICookieManager;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41080w;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import okhttp3.Cookie;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import xv3.C84047b3;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PersistentEGCookieStore.kt */
@ForEGCookieHandlerUseOnly
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0016\b\u0001\u0018\u0000 N2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001NB[\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u0004\u0018\u00010\u001d2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020#2\u0006\u0010'\u001a\u00020#H\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010,\u001a\u00020+2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016¢\u0006\u0004\b,\u0010-J%\u0010/\u001a\u00020+2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010.\u001a\u00020\u001aH\u0016¢\u0006\u0004\b/\u00100J\u0017\u0010,\u001a\u00020+2\u0006\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b,\u00101J\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016¢\u0006\u0004\b2\u00103J\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b2\u0010\u001fJ\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b7\u00108J\u001d\u00107\u001a\u0002062\f\u0010:\u001a\b\u0012\u0004\u0012\u00020#09H\u0016¢\u0006\u0004\b7\u0010;J%\u00107\u001a\u0002062\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020#09H\u0016¢\u0006\u0004\b7\u0010<J\r\u0010=\u001a\u00020+¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010?R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010@R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010AR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010BR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010CR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010DR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010ER\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010FR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010GR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010HR\u001b\u0010M\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L¨\u0006O"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/PersistentEGCookieStore;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieStore;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/OkHttpCookieStore;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/vac/VirtualAgentCookieStore;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieManagementLogger;", "logger", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "e3EndPointProvider", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieDomainNameProvider;", "cookieDomainNameProvider", "Lcom/expedia/bookings/utils/ICookieManager;", "cookieManager", "Lcom/expedia/bookings/androidcommon/cookiemanagement/util/CookieExpiryGenerator;", "cookieExpiryGenerator", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieFactory;", "cookieFactory", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "Lxv3/o0;", "mainScope", "Lcom/expedia/bookings/androidcommon/cookiemanagement/webview/EGWebViewFeature;", "webViewFeature", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "cookieManagementRefactorFeatureController", "<init>", "(Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieManagementLogger;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieDomainNameProvider;Lcom/expedia/bookings/utils/ICookieManager;Lcom/expedia/bookings/androidcommon/cookiemanagement/util/CookieExpiryGenerator;Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieFactory;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lxv3/o0;Lcom/expedia/bookings/androidcommon/cookiemanagement/webview/EGWebViewFeature;Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;)V", "Lokhttp3/HttpUrl;", "url", "", "Lokhttp3/Cookie;", "retrieveUsingAndroidCookieManager", "(Lokhttp3/HttpUrl;)Ljava/util/List;", "cookie", "buildExpiredCookie", "(Lokhttp3/Cookie;)Lokhttp3/Cookie;", "", CookieManagementEvent.COOKIE_KEY, "getExpiredCookieForFullyQualifiedDomain", "(Ljava/lang/String;)Lokhttp3/Cookie;", "cookieName", "getExpiredSetCookieString", "(Ljava/lang/String;)Ljava/lang/String;", "cookies", "", "save", "(Ljava/util/List;)V", "httpUrl", "saveAll", "(Ljava/util/List;Lokhttp3/HttpUrl;)V", "(Lokhttp3/Cookie;)V", "retrieveAll", "()Ljava/util/List;", "retrieve", "(Ljava/lang/String;)Ljava/util/List;", "", "delete", "(Ljava/lang/String;)Z", "", "cookieKeys", "(Ljava/util/Set;)Z", "(Lokhttp3/HttpUrl;Ljava/util/Set;)Z", "removeSessionCookies", "()V", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieManagementLogger;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieDomainNameProvider;", "Lcom/expedia/bookings/utils/ICookieManager;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/util/CookieExpiryGenerator;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieFactory;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lxv3/o0;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/webview/EGWebViewFeature;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "canResponseUpdateDuaid$delegate", "Lkotlin/Lazy;", "getCanResponseUpdateDuaid", "()Z", "canResponseUpdateDuaid", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class PersistentEGCookieStore implements EGCookieStore, OkHttpCookieStore, VirtualAgentCookieStore {

    @NotNull
    private static final String SESSION_COOKIE_REMOVAL_TIMEOUT = "SESSION_COOKIE_REMOVAL_TIMEOUT";

    @NotNull
    private static final String SET_COOKIE_EVENT_NAME = "SET_COOKIE";

    /* renamed from: canResponseUpdateDuaid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy canResponseUpdateDuaid;

    @NotNull
    private final CookieDomainNameProvider cookieDomainNameProvider;

    @NotNull
    private final CookieExpiryGenerator cookieExpiryGenerator;

    @NotNull
    private final CookieFactory cookieFactory;

    @NotNull
    private final CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController;

    @NotNull
    private final ICookieManager cookieManager;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final EndpointProviderInterface e3EndPointProvider;

    @NotNull
    private final EGCookieManagementLogger logger;

    @NotNull
    private final InterfaceC84103o0 mainScope;

    @NotNull
    private final EGWebViewFeature webViewFeature;
    public static final int $stable = 8;

    /* compiled from: PersistentEGCookieStore.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.cookiemanagement.PersistentEGCookieStore$removeSessionCookies$1", m123675f = "PersistentEGCookieStore.kt", m123676l = {134}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.cookiemanagement.PersistentEGCookieStore$removeSessionCookies$1 */
    public static final class C101671 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C101671(Continuation<? super C101671> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C101671 c101671 = PersistentEGCookieStore.this.new C101671(continuation);
            c101671.L$0 = obj;
            return c101671;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM122974b;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    PersistentEGCookieStore persistentEGCookieStore = PersistentEGCookieStore.this;
                    Result.Companion companion = Result.INSTANCE;
                    Duration.Companion companion2 = Duration.INSTANCE;
                    long jM130508s = DurationKt.m130508s(1, DurationUnit.f164534h);
                    PersistentEGCookieStore$removeSessionCookies$1$1$1 persistentEGCookieStore$removeSessionCookies$1$1$1 = new PersistentEGCookieStore$removeSessionCookies$1$1$1(persistentEGCookieStore, null);
                    this.label = 1;
                    obj = C84047b3.m264447d(jM130508s, persistentEGCookieStore$removeSessionCookies$1$1$1, this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                objM122974b = Result.m122974b(Boxing.m123669a(((Boolean) obj).booleanValue()));
            } catch (Throwable th4) {
                Result.Companion companion3 = Result.INSTANCE;
                objM122974b = Result.m122974b(ResultKt.m122983a(th4));
            }
            PersistentEGCookieStore persistentEGCookieStore2 = PersistentEGCookieStore.this;
            Throwable thM122977e = Result.m122977e(objM122974b);
            if (thM122977e != null) {
                EGCookieManagementLogger.logErrorEvent$default(persistentEGCookieStore2.logger, PersistentEGCookieStore.SESSION_COOKIE_REMOVAL_TIMEOUT, null, null, null, thM122977e, 14, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C101671) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PersistentEGCookieStore(@NotNull EGCookieManagementLogger logger, @NotNull EndpointProviderInterface e3EndPointProvider, @NotNull CookieDomainNameProvider cookieDomainNameProvider, @NotNull ICookieManager cookieManager, @NotNull CookieExpiryGenerator cookieExpiryGenerator, @NotNull CookieFactory cookieFactory, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull InterfaceC84103o0 mainScope, @NotNull EGWebViewFeature webViewFeature, @NotNull CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(e3EndPointProvider, "e3EndPointProvider");
        Intrinsics.checkNotNullParameter(cookieDomainNameProvider, "cookieDomainNameProvider");
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        Intrinsics.checkNotNullParameter(cookieExpiryGenerator, "cookieExpiryGenerator");
        Intrinsics.checkNotNullParameter(cookieFactory, "cookieFactory");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(mainScope, "mainScope");
        Intrinsics.checkNotNullParameter(webViewFeature, "webViewFeature");
        Intrinsics.checkNotNullParameter(cookieManagementRefactorFeatureController, "cookieManagementRefactorFeatureController");
        this.logger = logger;
        this.e3EndPointProvider = e3EndPointProvider;
        this.cookieDomainNameProvider = cookieDomainNameProvider;
        this.cookieManager = cookieManager;
        this.cookieExpiryGenerator = cookieExpiryGenerator;
        this.cookieFactory = cookieFactory;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.mainScope = mainScope;
        this.webViewFeature = webViewFeature;
        this.cookieManagementRefactorFeatureController = cookieManagementRefactorFeatureController;
        this.canResponseUpdateDuaid = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.cookiemanagement.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PersistentEGCookieStore.canResponseUpdateDuaid_delegate$lambda$0(this.f47584d));
            }
        });
    }

    private final Cookie buildExpiredCookie(Cookie cookie) {
        return this.cookieFactory.createCookie(cookie.name(), "", cookie.domain(), this.cookieExpiryGenerator.getExpiryInPast());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean canResponseUpdateDuaid_delegate$lambda$0(PersistentEGCookieStore persistentEGCookieStore) {
        return persistentEGCookieStore.cookieManagementRefactorFeatureController.isDuaidSetByNetworkResponseEnabled();
    }

    private final boolean getCanResponseUpdateDuaid() {
        return ((Boolean) this.canResponseUpdateDuaid.getValue()).booleanValue();
    }

    private final Cookie getExpiredCookieForFullyQualifiedDomain(String cookieKey) {
        return Cookie.INSTANCE.parse(this.e3EndPointProvider.getE3EndpointAsHttpUrl(), getExpiredSetCookieString(cookieKey));
    }

    private final String getExpiredSetCookieString(String cookieName) {
        return cookieName + "=; Expires=Fri, 01 Feb 1901 00:00:00 GMT; Path=/; Secure; SameSite=None";
    }

    private final List<Cookie> retrieveUsingAndroidCookieManager(HttpUrl url) {
        ArrayList arrayList;
        List listSplit$default;
        String cookie = this.cookieManager.getCookie(url.getUrl());
        if (cookie == null || (listSplit$default = StringsKt.split$default(cookie, new String[]{";"}, false, 0, 6, null)) == null) {
            arrayList = null;
        } else {
            List list = listSplit$default;
            ArrayList<String> arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(StringsKt.m130352t1((String) it.next()).toString());
            }
            arrayList = new ArrayList();
            for (String str : arrayList2) {
                Cookie cookie2 = Cookie.INSTANCE.parse(url, str + "; Domain=" + this.cookieDomainNameProvider.getCookieDomainName());
                if (cookie2 != null) {
                    arrayList.add(cookie2);
                }
            }
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieStore
    public boolean delete(@NotNull String cookieKey) {
        Intrinsics.checkNotNullParameter(cookieKey, "cookieKey");
        return delete(C41080w.m123628d(cookieKey));
    }

    public final void removeSessionCookies() {
        C84086k.m264625d(this.mainScope, null, null, new C101671(null), 3, null);
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieStore
    @NotNull
    public List<Cookie> retrieve(@NotNull String cookieKey) {
        Intrinsics.checkNotNullParameter(cookieKey, "cookieKey");
        List<Cookie> listRetrieveAll = retrieveAll();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listRetrieveAll) {
            if (Intrinsics.m123810e(((Cookie) obj).name(), cookieKey)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieStore
    @NotNull
    public List<Cookie> retrieveAll() {
        return retrieveAll(this.e3EndPointProvider.getE3EndpointAsHttpUrl());
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieStore
    public void save(@NotNull List<Cookie> cookies) {
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        try {
            saveAll(cookies, this.e3EndPointProvider.getE3EndpointAsHttpUrl());
        } catch (Exception e14) {
            EGCookieManagementLogger.logErrorEvent$default(this.logger, SET_COOKIE_EVENT_NAME, null, null, null, e14, 14, null);
        }
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.OkHttpCookieStore
    public void saveAll(@NotNull List<Cookie> cookies, @NotNull HttpUrl httpUrl) {
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        Intrinsics.checkNotNullParameter(httpUrl, "httpUrl");
        for (Cookie cookie : cookies) {
            this.cookieManager.setCookie(httpUrl.getUrl(), cookie.toString());
            if (Intrinsics.m123810e(cookie.name(), PlatformDeviceCookieUtil.DUAID) && getCanResponseUpdateDuaid()) {
                this.deviceUserAgentIdProvider.updateDuaidFromHttpResponse(cookie.value());
            }
        }
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieStore
    public boolean delete(@NotNull Set<String> cookieKeys) {
        Intrinsics.checkNotNullParameter(cookieKeys, "cookieKeys");
        List<Cookie> listRetrieveAll = retrieveAll();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listRetrieveAll) {
            if (cookieKeys.contains(((Cookie) obj).name())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Cookie cookieBuildExpiredCookie = buildExpiredCookie((Cookie) it.next());
            if (cookieBuildExpiredCookie != null) {
                arrayList2.add(cookieBuildExpiredCookie);
            }
        }
        List<Cookie> listT1 = CollectionsKt.m123358t1(arrayList2);
        Iterator<T> it4 = cookieKeys.iterator();
        while (it4.hasNext()) {
            Cookie expiredCookieForFullyQualifiedDomain = getExpiredCookieForFullyQualifiedDomain((String) it4.next());
            if (expiredCookieForFullyQualifiedDomain != null) {
                listT1.add(expiredCookieForFullyQualifiedDomain);
            }
        }
        save(listT1);
        return !listT1.isEmpty();
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.OkHttpCookieStore
    @NotNull
    public List<Cookie> retrieveAll(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!this.webViewFeature.isGetCookieInfoSupported()) {
            return retrieveUsingAndroidCookieManager(url);
        }
        List<String> listM23255b = C4870a.m23255b(CookieManager.getInstance(), url.getUrl());
        Intrinsics.checkNotNullExpressionValue(listM23255b, "getCookieInfo(...)");
        ArrayList arrayList = new ArrayList();
        for (String str : listM23255b) {
            Cookie.Companion companion = Cookie.INSTANCE;
            Intrinsics.m123812g(str);
            Cookie cookie = companion.parse(url, str);
            if (cookie != null) {
                arrayList.add(cookie);
            }
        }
        return arrayList;
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieStore
    public void save(@NotNull Cookie cookie) {
        Intrinsics.checkNotNullParameter(cookie, "cookie");
        save(C41062e.m123518e(cookie));
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.vac.VirtualAgentCookieStore
    public boolean delete(@NotNull HttpUrl url, @NotNull Set<String> cookies) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        List<Cookie> listRetrieveAll = retrieveAll(url);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listRetrieveAll) {
            if (cookies.contains(((Cookie) obj).name())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Cookie cookieBuildExpiredCookie = buildExpiredCookie((Cookie) it.next());
            if (cookieBuildExpiredCookie != null) {
                arrayList2.add(cookieBuildExpiredCookie);
            }
        }
        List<Cookie> listT1 = CollectionsKt.m123358t1(arrayList2);
        Iterator<T> it4 = cookies.iterator();
        while (it4.hasNext()) {
            Cookie expiredCookieForFullyQualifiedDomain = getExpiredCookieForFullyQualifiedDomain((String) it4.next());
            if (expiredCookieForFullyQualifiedDomain != null) {
                listT1.add(expiredCookieForFullyQualifiedDomain);
            }
        }
        saveAll(listT1, url);
        return !listT1.isEmpty();
    }
}
