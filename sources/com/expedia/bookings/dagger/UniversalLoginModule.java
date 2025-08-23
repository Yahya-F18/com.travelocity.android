package com.expedia.bookings.dagger;

import android.content.Context;
import b03.C5836b;
import b03.InterfaceC5835a;
import com.expedia.analytics.legacy.omnitureData.AppAnalyticsFactory;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.AppExposureInputs;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.ntti.ULPerformanceTrackerProviderImp;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.universallogin.ExperienceApiConfigurationProvider;
import com.expedia.bookings.universallogin.ExperienceApiConfigurationSource;
import com.expedia.bookings.universallogin.SharedUIProviderImpl;
import com.expedia.bookings.universallogin.ULCookiesProvider;
import com.expedia.bookings.universallogin.UniversalLoginAnalyticsProvider;
import com.expedia.bookings.universallogin.UniversalLoginClickStreamProvider;
import com.expedia.bookings.universallogin.UniversalLoginConfigurationProvider;
import com.expedia.bookings.universallogin.UniversalLoginConfigurationSource;
import com.expedia.bookings.universallogin.UniversalLoginExperimentProvider;
import com.expedia.bookings.universallogin.UniversalLoginExposureInputsProvider;
import com.expedia.bookings.universallogin.UniversalLoginSMSOTPRemoteDataSource;
import com.expedia.bookings.universallogin.UniversalLoginSMSOTPRemoteDataSourceImpl;
import com.expedia.bookings.universallogin.UniversalLoginTelemetryProvider;
import com.expedia.bookings.universallogin.UniversalLoginTrustWidgetProvider;
import com.expedia.bookings.universallogin.ulSharedUI.ULNavigationActionHandler;
import com.expedia.bookings.utils.BrandNameProvider;
import com.expedia.bookings.utils.ExposureInputs;
import com.expedia.bookings.utils.OKHttpClientFactory;
import com.expedia.risk.trustwidget.api.TrustWidgetAPI;
import com.expedia.risk.trustwidget.model.client.ClientCallback;
import com.expedia.risk.trustwidget.model.client.ClientConfig;
import com.expedia.universalloginv2.provider.NavigationProvider;
import com.expedia.universalloginv2.provider.NavigationProviderImpl;
import com.expedia.universalloginv2.provider.UserAuthenticationProvider;
import com.expedia.universalloginv2.provider.UserAuthenticationProviderImpl;
import com.expedia.util.UniversalLoginExposureTracking;
import com.expedia.util.UniversalLoginExposureTrackingImpl;
import com.expedia.util.UniversalLoginFeatureFilter;
import com.expedia.util.UniversalLoginFeatureFilterImp;
import d23.InterfaceC21200b;
import d23.InterfaceC21201c;
import d23.InterfaceC21207i;
import g82.InterfaceC29132d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;
import t03.InterfaceC71300b;
import t03.ULSocialLoginCredentials;
import t82.C71884a;
import t82.C71890g;
import tj0.InterfaceC72640c0;
import v03.C77011q;
import v03.InterfaceC77010p;
import v03.InterfaceC77012r;
import v03.InterfaceC77015u;
import xv3.AbstractC84087k0;
import xv3.C84060e1;

/* compiled from: UniversalLoginModule.kt */
@Metadata(m122959d1 = {"\u0000¦\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0083\u0001\u0010!\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0001\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b*\u0010+J/\u0010\u001f\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020&2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b\u001f\u00102J/\u00104\u001a\u0002032\u0006\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020&2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b4\u00105J?\u0010@\u001a\u00020\u001a2\u0006\u00107\u001a\u0002062\u0006\u0010\r\u001a\u00020\f2\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>H\u0007¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bB\u0010CJ\u001f\u0010F\u001a\u00020:2\u0006\u0010E\u001a\u00020D2\u0006\u00107\u001a\u000206H\u0007¢\u0006\u0004\bF\u0010GJ\u0017\u0010K\u001a\u00020J2\u0006\u0010I\u001a\u00020HH\u0007¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020N2\u0006\u0010M\u001a\u00020JH\u0007¢\u0006\u0004\bO\u0010PJ\u001d\u0010T\u001a\u00020S2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020<0QH\u0007¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0014H\u0007¢\u0006\u0004\bV\u0010WJ\u0017\u0010Z\u001a\u00020\u00162\u0006\u0010Y\u001a\u00020XH\u0007¢\u0006\u0004\bZ\u0010[J\u0017\u0010]\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\\H\u0007¢\u0006\u0004\b]\u0010^J\u0017\u0010a\u001a\u00020\f2\u0006\u0010`\u001a\u00020_H\u0007¢\u0006\u0004\ba\u0010bJ\u0017\u0010e\u001a\u00020\u000e2\u0006\u0010d\u001a\u00020cH\u0007¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\u0006H\u0007¢\u0006\u0004\bg\u0010hJ\u001f\u0010k\u001a\u00020\b2\u0006\u0010?\u001a\u00020>2\u0006\u0010j\u001a\u00020iH\u0007¢\u0006\u0004\bk\u0010lJ\u0017\u0010o\u001a\u00020n2\u0006\u0010`\u001a\u00020mH\u0007¢\u0006\u0004\bo\u0010pJ%\u0010u\u001a\u00020t2\u0006\u0010r\u001a\u00020q2\f\u0010s\u001a\b\u0012\u0004\u0012\u00020>0QH\u0007¢\u0006\u0004\bu\u0010vJ\u0017\u0010w\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bw\u0010x¨\u0006y"}, m122960d2 = {"Lcom/expedia/bookings/dagger/UniversalLoginModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/universallogin/UniversalLoginAnalyticsProvider;", "universalLoginAnalyticsProvider", "Lcom/expedia/bookings/universallogin/UniversalLoginClickStreamProvider;", "universalLoginClickStreamAnalyticsProvider", "Lcom/expedia/bookings/universallogin/UniversalLoginTelemetryProvider;", "universalLoginTelemetryProvider", "Lcom/expedia/bookings/universallogin/UniversalLoginConfigurationSource;", "ulConfigurationProvider", "Lcom/expedia/bookings/universallogin/ExperienceApiConfigurationSource;", "experienceApiConfigurationSource", "Lcom/expedia/bookings/utils/OKHttpClientFactory;", "okHttpClientFactory", "Lcom/expedia/bookings/universallogin/UniversalLoginTrustWidgetProvider;", "universalLoginTrustWidgetProvider", "Lv03/p;", "pageLocationProvider", "Ld23/i;", "ulPerformanceTrackerProvider", "Lv03/u;", "experimentProvider", "Ld23/c;", "sharedUIProvider", "Lt03/u;", "socialLoginCredentials", "Ld23/b;", "migrationProvider", "Lb03/a;", "provideUniversalLoginSDK", "(Landroid/content/Context;Lcom/expedia/bookings/universallogin/UniversalLoginAnalyticsProvider;Lcom/expedia/bookings/universallogin/UniversalLoginClickStreamProvider;Lcom/expedia/bookings/universallogin/UniversalLoginTelemetryProvider;Lcom/expedia/bookings/universallogin/UniversalLoginConfigurationSource;Lcom/expedia/bookings/universallogin/ExperienceApiConfigurationSource;Lcom/expedia/bookings/utils/OKHttpClientFactory;Lcom/expedia/bookings/universallogin/UniversalLoginTrustWidgetProvider;Lv03/p;Ld23/i;Lv03/u;Ld23/c;Lt03/u;Ld23/b;)Lb03/a;", "Lcom/expedia/universalloginv2/provider/NavigationProvider;", "provideNavigationProvider", "()Lcom/expedia/universalloginv2/provider/NavigationProvider;", "Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;", "provideUserAuthenticationProvider", "()Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;", "Lt82/g;", "provideODPSAuthProvider", "(Landroid/content/Context;)Lt82/g;", "navigationProvider", "userAuthenticationProvider", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "coroutineHelper", "Lxv3/k0;", "ioCoroutineDispatcher", "(Lcom/expedia/universalloginv2/provider/NavigationProvider;Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;Lxv3/k0;)Ld23/b;", "Lg82/d;", "provideULNavigationActionHandler", "(Lcom/expedia/universalloginv2/provider/NavigationProvider;Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;Lxv3/k0;)Lg82/d;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/universallogin/ULCookiesProvider;", "ulCookiesProvider", "Lcom/expedia/bookings/universallogin/UniversalLoginSMSOTPRemoteDataSource;", "universalLoginSMSOTPRemoteDataSource", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "provideSharedUIProvider", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/universallogin/UniversalLoginConfigurationSource;Lcom/expedia/bookings/universallogin/ULCookiesProvider;Lcom/expedia/bookings/universallogin/UniversalLoginSMSOTPRemoteDataSource;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/tnl/TnLEvaluator;)Ld23/c;", "provideSocialLoginCredentials", "(Landroid/content/Context;)Lt03/u;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "provideUniversalLoginSMSOTPRemoteDataSource", "(Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/bookings/universallogin/UniversalLoginSMSOTPRemoteDataSource;", "Lcom/expedia/bookings/androidcommon/utils/AppExposureInputs;", "appExposureInputs", "Lcom/expedia/bookings/utils/ExposureInputs;", "provideExposureInputs", "(Lcom/expedia/bookings/androidcommon/utils/AppExposureInputs;)Lcom/expedia/bookings/utils/ExposureInputs;", "exposureInputs", "Lt03/b;", "provideExposureInputsProvider", "(Lcom/expedia/bookings/utils/ExposureInputs;)Lt03/b;", "Lmr3/a;", "eventLogger", "Lv03/r;", "provideUniversalLoginTelemetryProvider", "(Lmr3/a;)Lv03/r;", "provideULPageLocationProvider", "()Lv03/p;", "Ltj0/c0;", "rumTrackerProvider", "provideULPerformanceTrackerProvider", "(Ltj0/c0;)Ld23/i;", "Lcom/expedia/bookings/universallogin/UniversalLoginExperimentProvider;", "provideULExperimentProvider", "(Lcom/expedia/bookings/universallogin/UniversalLoginExperimentProvider;)Lv03/u;", "Lcom/expedia/bookings/universallogin/UniversalLoginConfigurationProvider;", "impl", "provideUniversalLoginConfigurationProvider", "(Lcom/expedia/bookings/universallogin/UniversalLoginConfigurationProvider;)Lcom/expedia/bookings/universallogin/UniversalLoginConfigurationSource;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProviderInterface", "provideExperienceApiConfigProvider", "(Lcom/expedia/bookings/server/EndpointProviderInterface;)Lcom/expedia/bookings/universallogin/ExperienceApiConfigurationSource;", "provideULTrackingProvider", "()Lcom/expedia/bookings/universallogin/UniversalLoginAnalyticsProvider;", "Lcom/expedia/analytics/legacy/omnitureData/AppAnalyticsFactory;", "appAnalyticsFactory", "provideULClickStreamTrackingProvider", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/analytics/legacy/omnitureData/AppAnalyticsFactory;)Lcom/expedia/bookings/universallogin/UniversalLoginClickStreamProvider;", "Lcom/expedia/util/UniversalLoginExposureTrackingImpl;", "Lcom/expedia/util/UniversalLoginExposureTracking;", "provideUniversalLoginTracking", "(Lcom/expedia/util/UniversalLoginExposureTrackingImpl;)Lcom/expedia/util/UniversalLoginExposureTracking;", "Lcom/expedia/bookings/utils/BrandNameProvider;", "brandNameProvider", "tnlEvaluator", "Lcom/expedia/util/UniversalLoginFeatureFilter;", "provideUniversalLoginFeatureFilter", "(Lcom/expedia/bookings/utils/BrandNameProvider;Lmr3/a;)Lcom/expedia/util/UniversalLoginFeatureFilter;", "provideUniversalLoginTrustWidgetProvider", "(Landroid/content/Context;)Lcom/expedia/bookings/universallogin/UniversalLoginTrustWidgetProvider;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UniversalLoginModule {
    public static final int $stable = 0;

    /* compiled from: UniversalLoginModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.dagger.UniversalLoginModule$provideUniversalLoginTrustWidgetProvider$1 */
    public /* synthetic */ class C110471 extends FunctionReferenceImpl implements Function0<String> {
        public static final C110471 INSTANCE = new C110471();

        public C110471() {
            super(0, TrustWidgetAPI.class, "getCachedTrustPayload", "getCachedTrustPayload()Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return TrustWidgetAPI.getCachedTrustPayload();
        }
    }

    /* compiled from: UniversalLoginModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.dagger.UniversalLoginModule$provideUniversalLoginTrustWidgetProvider$2 */
    public /* synthetic */ class C110482 extends FunctionReferenceImpl implements Function3<ClientConfig, Context, ClientCallback<String>, Unit> {
        public static final C110482 INSTANCE = new C110482();

        public C110482() {
            super(3, TrustWidgetAPI.class, "getTrustPayloadAsync", "getTrustPayloadAsync(Lcom/expedia/risk/trustwidget/model/client/ClientConfig;Landroid/content/Context;Lcom/expedia/risk/trustwidget/model/client/ClientCallback;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ClientConfig clientConfig, Context context, ClientCallback<String> clientCallback) {
            invoke2(clientConfig, context, clientCallback);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(ClientConfig p04, Context p14, ClientCallback<String> p24) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            Intrinsics.checkNotNullParameter(p14, "p1");
            Intrinsics.checkNotNullParameter(p24, "p2");
            TrustWidgetAPI.getTrustPayloadAsync(p04, p14, p24);
        }
    }

    @NotNull
    public final InterfaceC21200b migrationProvider(@NotNull NavigationProvider navigationProvider, @NotNull UserAuthenticationProvider userAuthenticationProvider, @NotNull CoroutineHelper coroutineHelper, @NotNull AbstractC84087k0 ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(navigationProvider, "navigationProvider");
        Intrinsics.checkNotNullParameter(userAuthenticationProvider, "userAuthenticationProvider");
        Intrinsics.checkNotNullParameter(coroutineHelper, "coroutineHelper");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        return new ULNavigationActionHandler(navigationProvider, userAuthenticationProvider, coroutineHelper, ioCoroutineDispatcher);
    }

    @NotNull
    public final ExperienceApiConfigurationSource provideExperienceApiConfigProvider(@NotNull EndpointProviderInterface endpointProviderInterface) {
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        return new ExperienceApiConfigurationProvider(endpointProviderInterface);
    }

    @NotNull
    public final ExposureInputs provideExposureInputs(@NotNull AppExposureInputs appExposureInputs) {
        Intrinsics.checkNotNullParameter(appExposureInputs, "appExposureInputs");
        return appExposureInputs;
    }

    @NotNull
    public final InterfaceC71300b provideExposureInputsProvider(@NotNull ExposureInputs exposureInputs) {
        Intrinsics.checkNotNullParameter(exposureInputs, "exposureInputs");
        return new UniversalLoginExposureInputsProvider(exposureInputs);
    }

    @NotNull
    public final NavigationProvider provideNavigationProvider() {
        return new NavigationProviderImpl();
    }

    @NotNull
    public final C71890g provideODPSAuthProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(C9869R.string.google_client_id);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new C71890g(string, C71884a.INSTANCE.m224353a(null));
    }

    @NotNull
    public final InterfaceC21201c provideSharedUIProvider(@NotNull BexApiContextInputProvider contextInputProvider, @NotNull UniversalLoginConfigurationSource ulConfigurationProvider, @NotNull ULCookiesProvider ulCookiesProvider, @NotNull UniversalLoginSMSOTPRemoteDataSource universalLoginSMSOTPRemoteDataSource, @NotNull SystemEventLogger systemEventLogger, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(ulConfigurationProvider, "ulConfigurationProvider");
        Intrinsics.checkNotNullParameter(ulCookiesProvider, "ulCookiesProvider");
        Intrinsics.checkNotNullParameter(universalLoginSMSOTPRemoteDataSource, "universalLoginSMSOTPRemoteDataSource");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        return new SharedUIProviderImpl(contextInputProvider, ulConfigurationProvider, ulCookiesProvider, universalLoginSMSOTPRemoteDataSource, C84060e1.m264495b(), systemEventLogger, tnLEvaluator);
    }

    @ForUniversalLoginModuleUseOnly
    @NotNull
    public final ULSocialLoginCredentials provideSocialLoginCredentials(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ULSocialLoginCredentials(context.getString(C9869R.string.google_client_id), context.getString(C9869R.string.naver_client_id), context.getString(C9869R.string.naver_idp_id));
    }

    @NotNull
    public final UniversalLoginClickStreamProvider provideULClickStreamTrackingProvider(@NotNull TnLEvaluator tnLEvaluator, @NotNull AppAnalyticsFactory appAnalyticsFactory) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(appAnalyticsFactory, "appAnalyticsFactory");
        return new UniversalLoginClickStreamProvider(tnLEvaluator, appAnalyticsFactory);
    }

    @NotNull
    public final InterfaceC77015u provideULExperimentProvider(@NotNull UniversalLoginExperimentProvider experimentProvider) {
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        return experimentProvider;
    }

    @NotNull
    public final InterfaceC29132d provideULNavigationActionHandler(@NotNull NavigationProvider navigationProvider, @NotNull UserAuthenticationProvider userAuthenticationProvider, @NotNull CoroutineHelper coroutineHelper, @NotNull AbstractC84087k0 ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(navigationProvider, "navigationProvider");
        Intrinsics.checkNotNullParameter(userAuthenticationProvider, "userAuthenticationProvider");
        Intrinsics.checkNotNullParameter(coroutineHelper, "coroutineHelper");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        return new ULNavigationActionHandler(navigationProvider, userAuthenticationProvider, coroutineHelper, ioCoroutineDispatcher);
    }

    @NotNull
    public final InterfaceC77010p provideULPageLocationProvider() {
        return new C77011q();
    }

    @NotNull
    public final InterfaceC21207i provideULPerformanceTrackerProvider(@NotNull InterfaceC72640c0 rumTrackerProvider) {
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        return new ULPerformanceTrackerProviderImp(rumTrackerProvider);
    }

    @NotNull
    public final UniversalLoginAnalyticsProvider provideULTrackingProvider() {
        return new UniversalLoginAnalyticsProvider();
    }

    @NotNull
    public final UniversalLoginConfigurationSource provideUniversalLoginConfigurationProvider(@NotNull UniversalLoginConfigurationProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final UniversalLoginFeatureFilter provideUniversalLoginFeatureFilter(@NotNull BrandNameProvider brandNameProvider, @NotNull InterfaceC53109a<TnLEvaluator> tnlEvaluator) {
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        return new UniversalLoginFeatureFilterImp(brandNameProvider, tnlEvaluator);
    }

    @NotNull
    public final InterfaceC5835a provideUniversalLoginSDK(@NotNull Context context, @NotNull UniversalLoginAnalyticsProvider universalLoginAnalyticsProvider, @NotNull UniversalLoginClickStreamProvider universalLoginClickStreamAnalyticsProvider, @NotNull UniversalLoginTelemetryProvider universalLoginTelemetryProvider, @NotNull UniversalLoginConfigurationSource ulConfigurationProvider, @NotNull ExperienceApiConfigurationSource experienceApiConfigurationSource, @NotNull OKHttpClientFactory okHttpClientFactory, @NotNull UniversalLoginTrustWidgetProvider universalLoginTrustWidgetProvider, @NotNull InterfaceC77010p pageLocationProvider, @NotNull InterfaceC21207i ulPerformanceTrackerProvider, @NotNull InterfaceC77015u experimentProvider, @NotNull InterfaceC21201c sharedUIProvider, @ForUniversalLoginModuleUseOnly @NotNull ULSocialLoginCredentials socialLoginCredentials, @NotNull InterfaceC21200b migrationProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(universalLoginAnalyticsProvider, "universalLoginAnalyticsProvider");
        Intrinsics.checkNotNullParameter(universalLoginClickStreamAnalyticsProvider, "universalLoginClickStreamAnalyticsProvider");
        Intrinsics.checkNotNullParameter(universalLoginTelemetryProvider, "universalLoginTelemetryProvider");
        Intrinsics.checkNotNullParameter(ulConfigurationProvider, "ulConfigurationProvider");
        Intrinsics.checkNotNullParameter(experienceApiConfigurationSource, "experienceApiConfigurationSource");
        Intrinsics.checkNotNullParameter(okHttpClientFactory, "okHttpClientFactory");
        Intrinsics.checkNotNullParameter(universalLoginTrustWidgetProvider, "universalLoginTrustWidgetProvider");
        Intrinsics.checkNotNullParameter(pageLocationProvider, "pageLocationProvider");
        Intrinsics.checkNotNullParameter(ulPerformanceTrackerProvider, "ulPerformanceTrackerProvider");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(sharedUIProvider, "sharedUIProvider");
        Intrinsics.checkNotNullParameter(socialLoginCredentials, "socialLoginCredentials");
        Intrinsics.checkNotNullParameter(migrationProvider, "migrationProvider");
        return C5836b.INSTANCE.m26411a().mo26389l(context).mo26385h(okHttpClientFactory.getOkHttpClient(null)).mo26379b(universalLoginAnalyticsProvider).mo26391n(universalLoginClickStreamAnalyticsProvider).mo26383f(universalLoginTelemetryProvider).mo26381d(ulConfigurationProvider.get()).mo26390m(socialLoginCredentials).mo26384g(experienceApiConfigurationSource.get()).mo26382e(universalLoginTrustWidgetProvider).mo26378a(pageLocationProvider).mo26387j(ulPerformanceTrackerProvider).mo26380c(experimentProvider).mo26386i(sharedUIProvider).mo26388k(migrationProvider).build();
    }

    @NotNull
    public final UniversalLoginSMSOTPRemoteDataSource provideUniversalLoginSMSOTPRemoteDataSource(@NotNull GraphQLCoroutinesClient client, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        return new UniversalLoginSMSOTPRemoteDataSourceImpl(client, contextInputProvider);
    }

    @NotNull
    public final InterfaceC77012r provideUniversalLoginTelemetryProvider(@NotNull InterfaceC53109a<SystemEventLogger> eventLogger) {
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        return new UniversalLoginTelemetryProvider(eventLogger);
    }

    @NotNull
    public final UniversalLoginExposureTracking provideUniversalLoginTracking(@NotNull UniversalLoginExposureTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final UniversalLoginTrustWidgetProvider provideUniversalLoginTrustWidgetProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new UniversalLoginTrustWidgetProvider(context, C110471.INSTANCE, C110482.INSTANCE);
    }

    @NotNull
    public final UserAuthenticationProvider provideUserAuthenticationProvider() {
        return new UserAuthenticationProviderImpl();
    }
}
