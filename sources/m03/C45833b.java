package m03;

import android.content.Context;
import bb.InterfaceC6282a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j03.C35907f;
import j03.InterfaceC35906e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l03.C42627b;
import l03.InterfaceC42626a;
import la.C43325c;
import n03.InterfaceC53527a;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import p206eb.C24402d;
import p616ta.AbstractC71951p;
import p616ta.C71949n;
import p698wa.C79037c;
import q03.C61751b;
import q03.InterfaceC61750a;
import s03.C67009a;
import s03.C67011c;
import sa.C68114o;
import t03.C71305g;
import t03.InterfaceC71304f;
import t03.InterfaceC71307i;
import v03.C77000f;
import v03.C77002h;
import v03.InterfaceC76995a;
import v03.InterfaceC76999e;
import v03.InterfaceC77001g;
import v03.InterfaceC77008n;
import v03.InterfaceC77010p;

/* compiled from: DINetworkingModule.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\"\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0001\u0010 \u001a\u00020\u0017H\u0007¢\u0006\u0004\b\"\u0010#J!\u0010&\u001a\u00020\u001a2\b\b\u0001\u0010\u001b\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u0002032\b\b\u0001\u00102\u001a\u00020!H\u0007¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00042\u0006\u00106\u001a\u000203H\u0007¢\u0006\u0004\b7\u00108¨\u00069"}, m122960d2 = {"Lm03/b;", "", "<init>", "()V", "Ll03/a;", "dataSource", "Lv03/g;", "contextInputProvider", "Lv03/e;", "clientInfoInputProvider", "Lt03/f;", "cachePolicy", "Ln03/a;", "networkingEmitter", "Lv03/a;", "analyticsProvider", "Lv03/p;", "pageLocationProvider", "Lj03/e;", PhoneLaunchActivity.TAG, "(Ll03/a;Lv03/g;Lv03/e;Lt03/f;Ln03/a;Lv03/a;Lv03/p;)Lj03/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lt03/f;", "Lbb/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbb/a;", "Lokhttp3/OkHttpClient;", "okHttpClient", "Lv03/n;", "experienceAPIConfig", "Lta/p;", "normalizedCacheFactory", "apollo4OperationHeaderInterceptor", "Lla/c;", "b", "(Lokhttp3/OkHttpClient;Lv03/n;Lta/p;Lbb/a;)Lla/c;", "Ls03/c;", "ulCookieInterceptor", "g", "(Lokhttp3/OkHttpClient;Ls03/c;)Lokhttp3/OkHttpClient;", "Landroid/content/Context;", "applicationContext", "j", "(Landroid/content/Context;Lv03/n;)Lta/p;", "Lt03/i;", "configuration", "h", "(Lt03/i;)Lv03/g;", "i", "(Lt03/i;)Lv03/e;", "apolloClient", "Lq03/a;", "e", "(Lla/c;)Lq03/a;", "graphQLClient", "d", "(Lq03/a;)Ll03/a;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: m03.b */
/* loaded from: classes3.dex */
public final class C45833b {
    @NotNull
    /* renamed from: a */
    public final InterfaceC6282a m144353a() {
        return new C67009a();
    }

    @NotNull
    /* renamed from: b */
    public final C43325c m144354b(@NotNull OkHttpClient okHttpClient, @NotNull InterfaceC77008n experienceAPIConfig, @NotNull AbstractC71951p normalizedCacheFactory, @NotNull InterfaceC6282a apollo4OperationHeaderInterceptor) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(experienceAPIConfig, "experienceAPIConfig");
        Intrinsics.checkNotNullParameter(normalizedCacheFactory, "normalizedCacheFactory");
        Intrinsics.checkNotNullParameter(apollo4OperationHeaderInterceptor, "apollo4OperationHeaderInterceptor");
        return C68114o.m213791d(C24402d.m72140d(new C43325c.a().m136693e(apollo4OperationHeaderInterceptor).m136696f0(experienceAPIConfig.getUrl()), okHttpClient), normalizedCacheFactory, null, null, false, 14, null).m136701j();
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC71304f m144355c() {
        return new C71305g();
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC42626a m144356d(@NotNull InterfaceC61750a graphQLClient) {
        Intrinsics.checkNotNullParameter(graphQLClient, "graphQLClient");
        return new C42627b(graphQLClient);
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC61750a m144357e(@NotNull C43325c apolloClient) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        return new C61751b(apolloClient);
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC35906e m144358f(@NotNull InterfaceC42626a dataSource, @NotNull InterfaceC77001g contextInputProvider, @NotNull InterfaceC76999e clientInfoInputProvider, @NotNull InterfaceC71304f cachePolicy, @NotNull InterfaceC53527a networkingEmitter, InterfaceC76995a analyticsProvider, InterfaceC77010p pageLocationProvider) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(clientInfoInputProvider, "clientInfoInputProvider");
        Intrinsics.checkNotNullParameter(cachePolicy, "cachePolicy");
        Intrinsics.checkNotNullParameter(networkingEmitter, "networkingEmitter");
        return new C35907f(dataSource, contextInputProvider, clientInfoInputProvider, cachePolicy, networkingEmitter, analyticsProvider, pageLocationProvider);
    }

    @NotNull
    /* renamed from: g */
    public final OkHttpClient m144359g(@NotNull OkHttpClient okHttpClient, @NotNull C67011c ulCookieInterceptor) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(ulCookieInterceptor, "ulCookieInterceptor");
        return okHttpClient.newBuilder().addInterceptor(ulCookieInterceptor).build();
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC77001g m144360h(@NotNull InterfaceC71307i configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new C77002h(configuration);
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC76999e m144361i(@NotNull InterfaceC71307i configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new C77000f(configuration);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: j */
    public final AbstractC71951p m144362j(@NotNull Context applicationContext, @NotNull InterfaceC77008n experienceAPIConfig) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(experienceAPIConfig, "experienceAPIConfig");
        boolean z14 = false;
        Long l14 = null;
        return new C71949n((int) experienceAPIConfig.getInMemoryCacheMaxSizeBytes(), 0L, 2, null).m224562a(new C79037c(applicationContext, experienceAPIConfig.getDiskCacheFileName(), null, 0 == true ? 1 : 0, z14, l14, 60, null));
    }
}
