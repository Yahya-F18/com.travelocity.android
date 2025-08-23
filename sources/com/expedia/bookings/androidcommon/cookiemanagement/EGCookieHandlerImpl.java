package com.expedia.bookings.androidcommon.cookiemanagement;

import com.expedia.bookings.androidcommon.cookiemanagement.util.CookieExpiryGenerator;
import com.expedia.bookings.androidcommon.cookiemanagement.util.PlatformDeviceCookieUtil;
import com.expedia.bookings.androidcommon.cookiemanagement.vac.VirtualAgentCookieHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41081x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.Cookie;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGCookieHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 62\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u00016BI\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\u0018\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0016J \u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0016J\u0016\u0010'\u001a\u00020\u001f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\"0)H\u0016J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010!\u001a\u00020\"H\u0016J\u001e\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020,0+H\u0016J\u000e\u00101\u001a\b\u0012\u0004\u0012\u00020,0+H\u0016J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010.\u001a\u00020/H\u0016J\u001e\u00102\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020/2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\"0+H\u0016J\u0018\u00104\u001a\b\u0012\u0004\u0012\u00020,0+*\b\u0012\u0004\u0012\u00020,0+H\u0002J\u001e\u00105\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\"0)H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001b¨\u00067"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandlerImpl;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/OkHttpCookieHandler;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/vac/VirtualAgentCookieHandler;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/WebviewToNativeCookieHandler;", "cookieDomainNameProvider", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieDomainNameProvider;", "cookieFactory", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieFactory;", "cookieExpiryGenerator", "Lcom/expedia/bookings/androidcommon/cookiemanagement/util/CookieExpiryGenerator;", "runtimeEGCookieStore", "Lcom/expedia/bookings/androidcommon/cookiemanagement/JDKCookieManager;", "persistentEGCookieStore", "Lcom/expedia/bookings/androidcommon/cookiemanagement/PersistentEGCookieStore;", "logger", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieManagementLogger;", "cookieMismatchChecker", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieMismatchChecker;", "cookieManagementRefactorFeatureController", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "<init>", "(Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieDomainNameProvider;Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieFactory;Lcom/expedia/bookings/androidcommon/cookiemanagement/util/CookieExpiryGenerator;Lcom/expedia/bookings/androidcommon/cookiemanagement/JDKCookieManager;Lcom/expedia/bookings/androidcommon/cookiemanagement/PersistentEGCookieStore;Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieManagementLogger;Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieMismatchChecker;Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;)V", "isInitialized", "", "canResponseUpdateDuaid", "getCanResponseUpdateDuaid", "()Z", "canResponseUpdateDuaid$delegate", "Lkotlin/Lazy;", "checkAndInitialize", "", "setCookie", CookieManagementEvent.COOKIE_KEY, "", CookieManagementEvent.COOKIE_VALUE, "cookieExpiry", "", "removeCookie", "removeCookies", "cookieKeys", "", "getCookie", "", "Lokhttp3/Cookie;", "setCookies", "url", "Lokhttp3/HttpUrl;", "cookies", "getCookies", "setCookieHeaders", "cookieHeaderValues", "withoutPlatformCookies", "deleteVirtualAgentCookies", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class EGCookieHandlerImpl implements EGCookieHandler, OkHttpCookieHandler, VirtualAgentCookieHandler, WebviewToNativeCookieHandler {

    @NotNull
    private static final String EG_COOKIE_HANDLER_INIT_EVENT = "EGCookieHandlerInit";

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
    private final CookieMismatchChecker cookieMismatchChecker;
    private boolean isInitialized;

    @NotNull
    private final EGCookieManagementLogger logger;

    @NotNull
    private final PersistentEGCookieStore persistentEGCookieStore;

    @NotNull
    private final JDKCookieManager runtimeEGCookieStore;
    public static final int $stable = 8;

    public EGCookieHandlerImpl(@NotNull CookieDomainNameProvider cookieDomainNameProvider, @NotNull CookieFactory cookieFactory, @NotNull CookieExpiryGenerator cookieExpiryGenerator, @NotNull JDKCookieManager runtimeEGCookieStore, @NotNull PersistentEGCookieStore persistentEGCookieStore, @NotNull EGCookieManagementLogger logger, @NotNull CookieMismatchChecker cookieMismatchChecker, @NotNull CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController) {
        Intrinsics.checkNotNullParameter(cookieDomainNameProvider, "cookieDomainNameProvider");
        Intrinsics.checkNotNullParameter(cookieFactory, "cookieFactory");
        Intrinsics.checkNotNullParameter(cookieExpiryGenerator, "cookieExpiryGenerator");
        Intrinsics.checkNotNullParameter(runtimeEGCookieStore, "runtimeEGCookieStore");
        Intrinsics.checkNotNullParameter(persistentEGCookieStore, "persistentEGCookieStore");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(cookieMismatchChecker, "cookieMismatchChecker");
        Intrinsics.checkNotNullParameter(cookieManagementRefactorFeatureController, "cookieManagementRefactorFeatureController");
        this.cookieDomainNameProvider = cookieDomainNameProvider;
        this.cookieFactory = cookieFactory;
        this.cookieExpiryGenerator = cookieExpiryGenerator;
        this.runtimeEGCookieStore = runtimeEGCookieStore;
        this.persistentEGCookieStore = persistentEGCookieStore;
        this.logger = logger;
        this.cookieMismatchChecker = cookieMismatchChecker;
        this.cookieManagementRefactorFeatureController = cookieManagementRefactorFeatureController;
        this.canResponseUpdateDuaid = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.cookiemanagement.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(EGCookieHandlerImpl.canResponseUpdateDuaid_delegate$lambda$0(this.f47583d));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean canResponseUpdateDuaid_delegate$lambda$0(EGCookieHandlerImpl eGCookieHandlerImpl) {
        return eGCookieHandlerImpl.cookieManagementRefactorFeatureController.isDuaidSetByNetworkResponseEnabled();
    }

    private final void checkAndInitialize() {
        if (this.isInitialized) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.isInitialized) {
                    this.persistentEGCookieStore.removeSessionCookies();
                    List<Cookie> listRetrieveAll = this.persistentEGCookieStore.retrieveAll();
                    this.runtimeEGCookieStore.save(listRetrieveAll);
                    this.logger.logInfoEvent(EG_COOKIE_HANDLER_INIT_EVENT, listRetrieveAll);
                    this.isInitialized = true;
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    private final boolean getCanResponseUpdateDuaid() {
        return ((Boolean) this.canResponseUpdateDuaid.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCookies$lambda$4(EGCookieHandlerImpl eGCookieHandlerImpl, Cookie updatedCookie) {
        Intrinsics.checkNotNullParameter(updatedCookie, "updatedCookie");
        eGCookieHandlerImpl.setCookie(updatedCookie.name(), updatedCookie.value(), updatedCookie.expiresAt());
        return Unit.f159932a;
    }

    private final List<Cookie> withoutPlatformCookies(List<Cookie> list) {
        Set setM123634j = getCanResponseUpdateDuaid() ? C41081x.m123634j(PlatformDeviceCookieUtil.MC1, "guid") : C41081x.m123634j(PlatformDeviceCookieUtil.DUAID, PlatformDeviceCookieUtil.MC1, "guid");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!setM123634j.contains(((Cookie) obj).name())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.vac.VirtualAgentCookieHandler
    public void deleteVirtualAgentCookies(@NotNull HttpUrl url, @NotNull Set<String> cookies) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        checkAndInitialize();
        this.runtimeEGCookieStore.delete(url, cookies);
        this.persistentEGCookieStore.delete(url, cookies);
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler
    @NotNull
    public List<Cookie> getCookie(@NotNull String cookieKey) {
        Intrinsics.checkNotNullParameter(cookieKey, "cookieKey");
        checkAndInitialize();
        return this.runtimeEGCookieStore.retrieve(cookieKey);
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler
    @NotNull
    public List<Cookie> getCookies() {
        checkAndInitialize();
        return this.runtimeEGCookieStore.retrieveAll();
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler
    public void removeCookie(@NotNull String cookieKey) {
        Intrinsics.checkNotNullParameter(cookieKey, "cookieKey");
        checkAndInitialize();
        this.runtimeEGCookieStore.delete(cookieKey);
        this.persistentEGCookieStore.delete(cookieKey);
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler
    public void removeCookies(@NotNull Set<String> cookieKeys) {
        Intrinsics.checkNotNullParameter(cookieKeys, "cookieKeys");
        this.runtimeEGCookieStore.delete(cookieKeys);
        this.persistentEGCookieStore.delete(cookieKeys);
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler
    public boolean setCookie(@NotNull String cookieKey, @NotNull String cookieValue) {
        Intrinsics.checkNotNullParameter(cookieKey, "cookieKey");
        Intrinsics.checkNotNullParameter(cookieValue, "cookieValue");
        checkAndInitialize();
        return setCookie(cookieKey, cookieValue, this.cookieExpiryGenerator.getMaxCookieLifetime());
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.WebviewToNativeCookieHandler
    public void setCookieHeaders(@NotNull HttpUrl url, @NotNull List<String> cookieHeaderValues) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cookieHeaderValues, "cookieHeaderValues");
        checkAndInitialize();
        if (cookieHeaderValues.isEmpty()) {
            return;
        }
        Headers.Builder builder = new Headers.Builder();
        Set<String> cookies_for_retrieval_v2 = getCanResponseUpdateDuaid() ? WebviewToNativeCookieHandler.INSTANCE.getCOOKIES_FOR_RETRIEVAL_V2() : WebviewToNativeCookieHandler.INSTANCE.getCOOKIES_FOR_RETRIEVAL();
        Iterator<T> it = cookieHeaderValues.iterator();
        while (it.hasNext()) {
            builder.add("Set-Cookie", (String) it.next());
        }
        List<Cookie> all = Cookie.INSTANCE.parseAll(url, builder.build());
        ArrayList arrayList = new ArrayList();
        for (Object obj : all) {
            if (cookies_for_retrieval_v2.contains(((Cookie) obj).name())) {
                arrayList.add(obj);
            }
        }
        setCookies(url, arrayList);
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.OkHttpCookieHandler
    public void setCookies(@NotNull HttpUrl url, @NotNull List<Cookie> cookies) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        checkAndInitialize();
        List<Cookie> listWithoutPlatformCookies = withoutPlatformCookies(cookies);
        this.runtimeEGCookieStore.saveAll(listWithoutPlatformCookies, url);
        this.persistentEGCookieStore.saveAll(listWithoutPlatformCookies, url);
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.OkHttpCookieHandler, com.expedia.bookings.androidcommon.cookiemanagement.WebviewToNativeCookieHandler
    @NotNull
    public List<Cookie> getCookies(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        checkAndInitialize();
        return this.cookieMismatchChecker.performCookieMismatchChecks(this.runtimeEGCookieStore.retrieveAll(url), new Function1() { // from class: com.expedia.bookings.androidcommon.cookiemanagement.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EGCookieHandlerImpl.getCookies$lambda$4(this.f47582d, (Cookie) obj);
            }
        });
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler
    public boolean setCookie(@NotNull String cookieKey, @NotNull String cookieValue, long cookieExpiry) {
        Intrinsics.checkNotNullParameter(cookieKey, "cookieKey");
        Intrinsics.checkNotNullParameter(cookieValue, "cookieValue");
        checkAndInitialize();
        Cookie cookieCreateCookie = this.cookieFactory.createCookie(StringsKt.m130352t1(cookieKey).toString(), StringsKt.m130352t1(cookieValue).toString(), this.cookieDomainNameProvider.getCookieDomainName(), cookieExpiry);
        if (cookieCreateCookie == null) {
            return false;
        }
        this.runtimeEGCookieStore.save(cookieCreateCookie);
        this.persistentEGCookieStore.save(cookieCreateCookie);
        return true;
    }
}
