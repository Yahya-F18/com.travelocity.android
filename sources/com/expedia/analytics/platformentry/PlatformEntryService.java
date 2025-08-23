package com.expedia.analytics.platformentry;

import android.annotation.SuppressLint;
import com.expedia.analytics.platformentry.PlatformEntryApi;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;
import ws3.AbstractC80857y;
import ws3.AbstractC80858z;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;

/* compiled from: PlatformEntryService.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\u000f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010\u001eJ\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b \u0010\u001eJ'\u0010#\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u00142\b\u0010\"\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/analytics/platformentry/PlatformEntryService;", "", "Lcom/expedia/analytics/platformentry/PlatformEntryApi;", "platformEntryApi", "Lcom/expedia/analytics/platformentry/PlatformEntryGlobalValuesProvider;", "platformEntryGlobalValuesProvider", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "logger", "<init>", "(Lcom/expedia/analytics/platformentry/PlatformEntryApi;Lcom/expedia/analytics/platformentry/PlatformEntryGlobalValuesProvider;Lws3/y;Lws3/y;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "Lws3/z;", "single", "", "executeApiCall", "(Lws3/z;)V", "appOpensViaLauncherIcon", "()V", "", PlatformEntrySystemEvent.DATA_INCOMING_URL, PlatformEntrySystemEvent.DATA_TARGET_URL, "resolvedUrl", "referer", "appOpensViaDeeplink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/analytics/platformentry/PlatformEntryDeeplinkData;", "platformEntryDeeplinkData", "appOpensViaBranchDeeplink", "(Lcom/expedia/analytics/platformentry/PlatformEntryDeeplinkData;)V", "appOpensViaButtonDeeplink", "appOpensViaFacebookDeeplink", "mktCode", "mktCodeDetail", "appOpensViaNotification", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/analytics/platformentry/PlatformEntryApi;", "Lcom/expedia/analytics/platformentry/PlatformEntryGlobalValuesProvider;", "Lws3/y;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SuppressLint({"CheckResult"})
/* loaded from: classes3.dex */
public final class PlatformEntryService {

    @NotNull
    private final SystemEventLogger logger;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final PlatformEntryApi platformEntryApi;

    @NotNull
    private final PlatformEntryGlobalValuesProvider platformEntryGlobalValuesProvider;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public PlatformEntryService(@NotNull PlatformEntryApi platformEntryApi, @NotNull PlatformEntryGlobalValuesProvider platformEntryGlobalValuesProvider, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn, @NotNull SystemEventLogger logger) {
        Intrinsics.checkNotNullParameter(platformEntryApi, "platformEntryApi");
        Intrinsics.checkNotNullParameter(platformEntryGlobalValuesProvider, "platformEntryGlobalValuesProvider");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.platformEntryApi = platformEntryApi;
        this.platformEntryGlobalValuesProvider = platformEntryGlobalValuesProvider;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.logger = logger;
    }

    private final void executeApiCall(AbstractC80858z<?> single) {
        single.m255844n(this.observeOn).m255848s(this.subscribeOn).m255838d(new InterfaceC88511a() { // from class: com.expedia.analytics.platformentry.a
            @Override // zs3.InterfaceC88511a
            public final void run() {
                PlatformEntryService.executeApiCall$lambda$0(this.f46674d);
            }
        }).m255847q(new InterfaceC88517g() { // from class: com.expedia.analytics.platformentry.PlatformEntryService.executeApiCall.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Object it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        }, new InterfaceC88517g() { // from class: com.expedia.analytics.platformentry.PlatformEntryService.executeApiCall.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                C78546a.INSTANCE.mo246637b(throwable);
                PlatformEntryService.this.logger.log(new PlatformEntrySystemEvent(null, 1, null), C41076s.m123584f(TuplesKt.m122991a(PlatformEntrySystemEvent.STEP_IN_USER_JOURNEY, PlatformEntrySystemEvent.STEP_API_CALL_FAILED)), throwable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeApiCall$lambda$0(PlatformEntryService platformEntryService) {
        platformEntryService.platformEntryGlobalValuesProvider.setAppOpened();
    }

    public final void appOpensViaBranchDeeplink(@NotNull PlatformEntryDeeplinkData platformEntryDeeplinkData) {
        Intrinsics.checkNotNullParameter(platformEntryDeeplinkData, "platformEntryDeeplinkData");
        PlatformEntryApi platformEntryApi = this.platformEntryApi;
        String targetUrl = platformEntryDeeplinkData.getTargetUrl();
        String incomingUrl = platformEntryDeeplinkData.getIncomingUrl();
        long branchClickTimestamp = platformEntryDeeplinkData.getBranchClickTimestamp();
        String branchReferrer = platformEntryDeeplinkData.getBranchReferrer();
        executeApiCall(PlatformEntryApi.DefaultImpls.appOpensViaBranchDeeplink$default(platformEntryApi, null, null, incomingUrl, targetUrl, platformEntryDeeplinkData.getBranchFirstLaunch(), branchClickTimestamp, platformEntryDeeplinkData.getBranchPosbackUrl(), branchReferrer, platformEntryDeeplinkData.getReferer(), this.platformEntryGlobalValuesProvider.isBringToFocusEvent(), this.platformEntryGlobalValuesProvider.isFirstAppOpen(), 3, null));
    }

    public final void appOpensViaButtonDeeplink(@NotNull PlatformEntryDeeplinkData platformEntryDeeplinkData) {
        Intrinsics.checkNotNullParameter(platformEntryDeeplinkData, "platformEntryDeeplinkData");
        executeApiCall(PlatformEntryApi.DefaultImpls.appOpensViaButtonDeeplink$default(this.platformEntryApi, null, null, platformEntryDeeplinkData.getIncomingUrl(), platformEntryDeeplinkData.getTargetUrl(), platformEntryDeeplinkData.getReferer(), this.platformEntryGlobalValuesProvider.isBringToFocusEvent(), this.platformEntryGlobalValuesProvider.isFirstAppOpen(), 3, null));
    }

    public final void appOpensViaDeeplink(@NotNull String incomingUrl, String targetUrl, String resolvedUrl, @NotNull String referer) {
        Intrinsics.checkNotNullParameter(incomingUrl, "incomingUrl");
        Intrinsics.checkNotNullParameter(referer, "referer");
        executeApiCall(PlatformEntryApi.DefaultImpls.appOpensViaDeeplink$default(this.platformEntryApi, null, null, incomingUrl, targetUrl, resolvedUrl, referer, this.platformEntryGlobalValuesProvider.isBringToFocusEvent(), this.platformEntryGlobalValuesProvider.isFirstAppOpen(), 3, null));
    }

    public final void appOpensViaFacebookDeeplink(@NotNull PlatformEntryDeeplinkData platformEntryDeeplinkData) {
        Intrinsics.checkNotNullParameter(platformEntryDeeplinkData, "platformEntryDeeplinkData");
        executeApiCall(PlatformEntryApi.DefaultImpls.appOpensViaFacebookDeeplink$default(this.platformEntryApi, null, null, platformEntryDeeplinkData.getIncomingUrl(), platformEntryDeeplinkData.getTargetUrl(), platformEntryDeeplinkData.getReferer(), this.platformEntryGlobalValuesProvider.isBringToFocusEvent(), this.platformEntryGlobalValuesProvider.isFirstAppOpen(), 3, null));
    }

    public final void appOpensViaLauncherIcon() {
        executeApiCall(PlatformEntryApi.DefaultImpls.appOpensViaLauncherIcon$default(this.platformEntryApi, null, this.platformEntryGlobalValuesProvider.isBringToFocusEvent(), this.platformEntryGlobalValuesProvider.isFirstAppOpen(), 1, null));
    }

    public final void appOpensViaNotification(@NotNull String mktCode, String mktCodeDetail, @NotNull String incomingUrl) {
        Intrinsics.checkNotNullParameter(mktCode, "mktCode");
        Intrinsics.checkNotNullParameter(incomingUrl, "incomingUrl");
        executeApiCall(PlatformEntryApi.DefaultImpls.appOpensViaNotification$default(this.platformEntryApi, null, mktCode, mktCodeDetail, incomingUrl, this.platformEntryGlobalValuesProvider.isBringToFocusEvent(), this.platformEntryGlobalValuesProvider.isFirstAppOpen(), 1, null));
    }
}
