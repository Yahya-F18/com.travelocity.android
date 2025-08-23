package oz2;

import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import p206eb.C24402d;
import p616ta.AbstractC71951p;
import p616ta.C71949n;
import p698wa.C79037c;
import qz2.C63486a;
import sa.C68114o;
import tz2.AbstractC74583o;
import tz2.InterfaceC74570b;
import tz2.InterfaceC74582n;
import tz2.InterfaceC74584p;
import tz2.InterfaceC74589u;
import uz2.C76868i;
import uz2.InterfaceC76867h;
import vz2.BatchingConfig;
import vz2.C78630a;
import vz2.C78632c;
import vz2.C78637h;
import wz2.C81216c;
import xv3.C84060e1;

/* compiled from: SharedUIModule.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Loz2/e;", "", "<init>", "()V", "Lokhttp3/OkHttpClient;", "httpClient", "", "serverUrl", "Lvz2/f;", "batchingConfig", "", "enableAutoPersistedQueries", "Lta/p;", "normalizedCacheFactory", "Lvz2/a;", "batchRequestParser", "Lvz2/c;", "batchedResponseHandler", "Ltz2/b;", "apolloInterceptorsProvider", "Ltz2/u;", "logger", "Ltz2/o;", "experimentation", "Lla/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lokhttp3/OkHttpClient;Ljava/lang/String;Lvz2/f;ZLta/p;Lvz2/a;Lvz2/c;Ltz2/b;Ltz2/u;Ltz2/o;)Lla/c;", "client", "Ltz2/n;", "experienceApiProvider", "Luz2/h;", "b", "(Lla/c;Ltz2/n;)Luz2/h;", "Ltz2/p;", "httpClientProvider", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/p;)Lokhttp3/OkHttpClient;", "g", "(Ltz2/n;)Ljava/lang/String;", "e", "(Ltz2/n;)Lvz2/f;", "d", "(Ltz2/n;)Z", "Landroid/content/Context;", "applicationContext", PhoneLaunchActivity.TAG, "(Ltz2/n;Landroid/content/Context;)Lta/p;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oz2.e */
/* loaded from: classes2.dex */
public final class C59121e {
    @NotNull
    /* renamed from: a */
    public final C43325c m185004a(@NotNull OkHttpClient httpClient, @NotNull String serverUrl, @NotNull BatchingConfig batchingConfig, boolean enableAutoPersistedQueries, @NotNull AbstractC71951p normalizedCacheFactory, @NotNull C78630a batchRequestParser, @NotNull C78632c batchedResponseHandler, @NotNull InterfaceC74570b apolloInterceptorsProvider, @NotNull InterfaceC74589u logger, @NotNull AbstractC74583o experimentation) {
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
        Intrinsics.checkNotNullParameter(batchingConfig, "batchingConfig");
        Intrinsics.checkNotNullParameter(normalizedCacheFactory, "normalizedCacheFactory");
        Intrinsics.checkNotNullParameter(batchRequestParser, "batchRequestParser");
        Intrinsics.checkNotNullParameter(batchedResponseHandler, "batchedResponseHandler");
        Intrinsics.checkNotNullParameter(apolloInterceptorsProvider, "apolloInterceptorsProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(experimentation, "experimentation");
        return C63486a.m197653a(C24402d.m72140d(C68114o.m213791d(C78637h.m246963a(new C43325c.a().m136696f0(serverUrl).m136695f(apolloInterceptorsProvider.getInterceptors()), batchingConfig, batchRequestParser, batchedResponseHandler, C84060e1.m264495b(), logger, experimentation, false), normalizedCacheFactory, null, null, false, 14, null), httpClient), enableAutoPersistedQueries, batchingConfig.getIsEnabled()).m136701j();
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC76867h m185005b(@NotNull C43325c client, @NotNull InterfaceC74582n experienceApiProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(experienceApiProvider, "experienceApiProvider");
        return new C76868i(client, experienceApiProvider);
    }

    @NotNull
    /* renamed from: c */
    public final OkHttpClient m185006c(@NotNull InterfaceC74584p httpClientProvider) {
        Intrinsics.checkNotNullParameter(httpClientProvider, "httpClientProvider");
        return InterfaceC74584p.a.m234658a(httpClientProvider, null, 1, null);
    }

    /* renamed from: d */
    public final boolean m185007d(@NotNull InterfaceC74582n experienceApiProvider) {
        Intrinsics.checkNotNullParameter(experienceApiProvider, "experienceApiProvider");
        return experienceApiProvider.getEnableAutoPersistedQueries();
    }

    @NotNull
    /* renamed from: e */
    public final BatchingConfig m185008e(@NotNull InterfaceC74582n experienceApiProvider) {
        Intrinsics.checkNotNullParameter(experienceApiProvider, "experienceApiProvider");
        return experienceApiProvider.getBatchingConfig();
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC71951p m185009f(@NotNull InterfaceC74582n experienceApiProvider, @NotNull Context applicationContext) {
        Intrinsics.checkNotNullParameter(experienceApiProvider, "experienceApiProvider");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        return new C71949n(experienceApiProvider.getInMemoryCacheMaxSizeBytes(), -1L).m224562a(new C81216c(new C79037c(applicationContext, experienceApiProvider.getDiskCacheFileName(), null, null, false, null, 60, null)));
    }

    @NotNull
    /* renamed from: g */
    public final String m185010g(@NotNull InterfaceC74582n experienceApiProvider) {
        Intrinsics.checkNotNullParameter(experienceApiProvider, "experienceApiProvider");
        return experienceApiProvider.getUrl();
    }
}
