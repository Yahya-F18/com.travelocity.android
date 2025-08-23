package com.expedia.bookings.androidcommon.abacus;

import com.expedia.bookings.androidcommon.abacus.AbacusAndFeatureConfigDownloader;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.data.abacus.AbacusAndFeatureConfigResponse;
import com.expedia.bookings.data.abacus.AbacusDetails;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.services.IAbacusServices;
import com.google.gson.JsonIOException;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.AbstractC78335e;
import ws3.InterfaceC80856x;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: AbacusAndFeatureConfigDownloaderImpl.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00162\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010\u0011J-\u0010\"\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00132\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0016¢\u0006\u0004\b$\u0010\u0011J\u001d\u0010%\u001a\u00020\u000f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0016H\u0007¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010,R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00100R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/abacus/AbacusAndFeatureConfigDownloaderImpl;", "Lcom/expedia/bookings/androidcommon/abacus/AbacusAndFeatureConfigDownloader;", "Lcom/expedia/bookings/services/IAbacusServices;", "abacusServices", "Lcom/expedia/bookings/androidcommon/abacus/ConfigDownloadStatusLogger;", "downloadStatusLogger", "Lcom/expedia/bookings/androidcommon/abacus/FeatureConfigCacher;", "featureConfigCacher", "Lcom/expedia/bookings/androidcommon/abacus/AbacusCacher;", "abacusCacher", "Lvt3/e;", "", "abacusConfigDownloadedSubject", "<init>", "(Lcom/expedia/bookings/services/IAbacusServices;Lcom/expedia/bookings/androidcommon/abacus/ConfigDownloadStatusLogger;Lcom/expedia/bookings/androidcommon/abacus/FeatureConfigCacher;Lcom/expedia/bookings/androidcommon/abacus/AbacusCacher;Lvt3/e;)V", "", "retryOnceAndDispose", "()V", "disposeServiceObservable", "Lkotlin/Function0;", "completion", "Lws3/x;", "Lcom/expedia/bookings/data/abacus/AbacusAndFeatureConfigResponse;", "getAbacusUpdateSubscriber", "(Lkotlin/jvm/functions/Function0;)Lws3/x;", "abacusAndFeatureConfigResponse", "doOnDownloadSuccess", "(Lcom/expedia/bookings/data/abacus/AbacusAndFeatureConfigResponse;Lkotlin/jvm/functions/Function0;)V", "", "e", "doOnDownloadError", "(Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "reloadAbacusTestsIfAvailable", "timeoutHandler", "downloadTestBucketingWithShortTimeout", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "downloadTestBucketingWithLongTimeoutToResetDebugSettings", "doOnDownloadTimeout", "(Lkotlin/jvm/functions/Function0;)V", "doOnDownloadSuccessAfterTimeout", "(Lcom/expedia/bookings/data/abacus/AbacusAndFeatureConfigResponse;)V", "Lcom/expedia/bookings/services/IAbacusServices;", "Lcom/expedia/bookings/androidcommon/abacus/ConfigDownloadStatusLogger;", "Lcom/expedia/bookings/androidcommon/abacus/FeatureConfigCacher;", "Lcom/expedia/bookings/androidcommon/abacus/AbacusCacher;", "Lvt3/e;", "", "hasFirstAbTestDownloadTimedOut", "Z", "hasRetriedAbTestDownloadAfterTimeout", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AbacusAndFeatureConfigDownloaderImpl implements AbacusAndFeatureConfigDownloader {
    private static boolean downloadComplete;

    @NotNull
    private final AbacusCacher abacusCacher;

    @NotNull
    private final AbstractC78335e<Integer> abacusConfigDownloadedSubject;

    @NotNull
    private final IAbacusServices abacusServices;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final ConfigDownloadStatusLogger downloadStatusLogger;

    @NotNull
    private final FeatureConfigCacher featureConfigCacher;
    private boolean hasFirstAbTestDownloadTimedOut;
    private boolean hasRetriedAbTestDownloadAfterTimeout;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: AbacusAndFeatureConfigDownloaderImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/abacus/AbacusAndFeatureConfigDownloaderImpl$Companion;", "", "<init>", "()V", "downloadComplete", "", "getDownloadComplete", "()Z", "setDownloadComplete", "(Z)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean getDownloadComplete() {
            return AbacusAndFeatureConfigDownloaderImpl.downloadComplete;
        }

        public final void setDownloadComplete(boolean z14) {
            AbacusAndFeatureConfigDownloaderImpl.downloadComplete = z14;
        }

        private Companion() {
        }
    }

    public AbacusAndFeatureConfigDownloaderImpl(@NotNull IAbacusServices abacusServices, @NotNull ConfigDownloadStatusLogger downloadStatusLogger, @NotNull FeatureConfigCacher featureConfigCacher, @NotNull AbacusCacher abacusCacher, @NotNull AbstractC78335e<Integer> abacusConfigDownloadedSubject) {
        Intrinsics.checkNotNullParameter(abacusServices, "abacusServices");
        Intrinsics.checkNotNullParameter(downloadStatusLogger, "downloadStatusLogger");
        Intrinsics.checkNotNullParameter(featureConfigCacher, "featureConfigCacher");
        Intrinsics.checkNotNullParameter(abacusCacher, "abacusCacher");
        Intrinsics.checkNotNullParameter(abacusConfigDownloadedSubject, "abacusConfigDownloadedSubject");
        this.abacusServices = abacusServices;
        this.downloadStatusLogger = downloadStatusLogger;
        this.featureConfigCacher = featureConfigCacher;
        this.abacusCacher = abacusCacher;
        this.abacusConfigDownloadedSubject = abacusConfigDownloadedSubject;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        InterfaceC83962c interfaceC83962cSubscribe = abacusConfigDownloadedSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.abacus.AbacusAndFeatureConfigDownloaderImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Integer status) {
                Intrinsics.checkNotNullParameter(status, "status");
                AbacusAndFeatureConfigDownloader.Companion companion = AbacusAndFeatureConfigDownloader.INSTANCE;
                if (status.intValue() != companion.getABACUS_DOWNLOAD_TIMEOUT()) {
                    if (status.intValue() != companion.getABACUS_DOWNLOAD_ERROR()) {
                        return;
                    }
                }
                AbacusAndFeatureConfigDownloaderImpl.this.retryOnceAndDispose();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
    }

    private final void disposeServiceObservable() {
        this.abacusServices.disposeObservable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doOnDownloadError(Throwable e14, Function0<Unit> completion) throws NumberFormatException {
        Log.m40552d("ABACUS_DOWNLOAD", "AbacusAndFeatureConfigResponse - error - " + e14);
        this.downloadStatusLogger.logAbacusError(e14);
        if (!this.hasFirstAbTestDownloadTimedOut) {
            List<Map<Integer, AbacusDetails>> cachedAbacusDetails = this.abacusCacher.getCachedAbacusDetails();
            this.abacusCacher.updateAbacusInDb(cachedAbacusDetails);
            this.downloadStatusLogger.logCacheHitAndMissForAbacus(this.abacusCacher.hasAbacusDetails(cachedAbacusDetails));
            this.downloadStatusLogger.logAbacusToCrashlytics();
        }
        completion.invoke();
        this.abacusConfigDownloadedSubject.onNext(Integer.valueOf(AbacusAndFeatureConfigDownloader.INSTANCE.getABACUS_DOWNLOAD_ERROR()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doOnDownloadSuccess(AbacusAndFeatureConfigResponse abacusAndFeatureConfigResponse, Function0<Unit> completion) throws JsonIOException, NumberFormatException {
        Log.m40552d("ABACUS_DOWNLOAD", "AbacusAndFeatureConfigResponse - Success");
        if (!this.hasFirstAbTestDownloadTimedOut) {
            Log.m40552d("ABACUS_DOWNLOAD", "Caching AbacusAndFeatureConfigResponse.");
            this.featureConfigCacher.cacheFeatureConfig(abacusAndFeatureConfigResponse);
            List<HashMap<Integer, AbacusDetails>> abTest = abacusAndFeatureConfigResponse.getAbTest();
            this.abacusCacher.cacheAbacusDetails(abTest);
            this.abacusCacher.updateAbacusInDb(abTest);
            this.downloadStatusLogger.logAbacusToCrashlytics();
            completion.invoke();
        }
        this.abacusConfigDownloadedSubject.onNext(Integer.valueOf(AbacusAndFeatureConfigDownloader.INSTANCE.getABACUS_DOWNLOAD_SUCCEED()));
        downloadComplete = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: downloadTestBucketingWithLongTimeoutToResetDebugSettings$lambda$5 */
    public static final Unit m39983x55aa2af9(AbacusAndFeatureConfigDownloaderImpl abacusAndFeatureConfigDownloaderImpl) {
        abacusAndFeatureConfigDownloaderImpl.disposeServiceObservable();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: downloadTestBucketingWithLongTimeoutToResetDebugSettings$lambda$6 */
    public static final Unit m39984x55aa2afa() {
        Log.m40552d("ABACUS_DOWNLOAD", "retry - Timeout");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit downloadTestBucketingWithShortTimeout$lambda$2(Function0 function0, AbacusAndFeatureConfigDownloaderImpl abacusAndFeatureConfigDownloaderImpl) {
        function0.invoke();
        abacusAndFeatureConfigDownloaderImpl.disposeServiceObservable();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit downloadTestBucketingWithShortTimeout$lambda$3(AbacusAndFeatureConfigDownloaderImpl abacusAndFeatureConfigDownloaderImpl, Function0 function0) throws NumberFormatException {
        abacusAndFeatureConfigDownloaderImpl.doOnDownloadTimeout(function0);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit downloadTestBucketingWithShortTimeout$lambda$4(Function0 function0, AbacusAndFeatureConfigDownloaderImpl abacusAndFeatureConfigDownloaderImpl) {
        function0.invoke();
        abacusAndFeatureConfigDownloaderImpl.disposeServiceObservable();
        return Unit.f159932a;
    }

    private final InterfaceC80856x<AbacusAndFeatureConfigResponse> getAbacusUpdateSubscriber(final Function0<Unit> completion) {
        return new AbstractC35179c<AbacusAndFeatureConfigResponse>() { // from class: com.expedia.bookings.androidcommon.abacus.AbacusAndFeatureConfigDownloaderImpl.getAbacusUpdateSubscriber.1
            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                Log.m40552d("ABACUS_DOWNLOAD", "AbacusAndFeatureConfigResponse - onCompleted");
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) throws NumberFormatException {
                Intrinsics.checkNotNullParameter(e14, "e");
                if (e14 instanceof TimeoutException) {
                    completion.invoke();
                } else {
                    AbacusAndFeatureConfigDownloaderImpl.this.doOnDownloadError(e14, completion);
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(AbacusAndFeatureConfigResponse abacusAndFeatureConfigResponse) throws JsonIOException, NumberFormatException {
                Intrinsics.checkNotNullParameter(abacusAndFeatureConfigResponse, "abacusAndFeatureConfigResponse");
                if (AbacusAndFeatureConfigDownloaderImpl.this.hasFirstAbTestDownloadTimedOut) {
                    AbacusAndFeatureConfigDownloaderImpl.this.doOnDownloadSuccessAfterTimeout(abacusAndFeatureConfigResponse);
                } else {
                    AbacusAndFeatureConfigDownloaderImpl.this.doOnDownloadSuccess(abacusAndFeatureConfigResponse, completion);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryOnceAndDispose() {
        this.abacusServices.evaluateAbTestAndFeatureConfig(30L, TimeUnit.SECONDS, getAbacusUpdateSubscriber(new Function0() { // from class: com.expedia.bookings.androidcommon.abacus.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbacusAndFeatureConfigDownloaderImpl.retryOnceAndDispose$lambda$0(this.f47356d);
            }
        }), new Function0() { // from class: com.expedia.bookings.androidcommon.abacus.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbacusAndFeatureConfigDownloaderImpl.retryOnceAndDispose$lambda$1(this.f47357d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit retryOnceAndDispose$lambda$0(AbacusAndFeatureConfigDownloaderImpl abacusAndFeatureConfigDownloaderImpl) {
        abacusAndFeatureConfigDownloaderImpl.disposeServiceObservable();
        abacusAndFeatureConfigDownloaderImpl.compositeDisposable.dispose();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit retryOnceAndDispose$lambda$1(AbacusAndFeatureConfigDownloaderImpl abacusAndFeatureConfigDownloaderImpl) {
        abacusAndFeatureConfigDownloaderImpl.disposeServiceObservable();
        abacusAndFeatureConfigDownloaderImpl.compositeDisposable.dispose();
        return Unit.f159932a;
    }

    public final void doOnDownloadSuccessAfterTimeout(@NotNull AbacusAndFeatureConfigResponse abacusAndFeatureConfigResponse) throws JsonIOException {
        Intrinsics.checkNotNullParameter(abacusAndFeatureConfigResponse, "abacusAndFeatureConfigResponse");
        Log.m40552d("ABACUS_DOWNLOAD", "AbacusAndFeatureConfigResponse - Success after Timeout");
        this.featureConfigCacher.cacheFeatureConfig(abacusAndFeatureConfigResponse);
        this.abacusCacher.cacheAbacusDetails(abacusAndFeatureConfigResponse.getAbTest());
        this.hasRetriedAbTestDownloadAfterTimeout = true;
        this.abacusConfigDownloadedSubject.onNext(Integer.valueOf(AbacusAndFeatureConfigDownloader.INSTANCE.getABACUS_DOWNLOAD_SUCCEED()));
        disposeServiceObservable();
    }

    public final void doOnDownloadTimeout(@NotNull Function0<Unit> timeoutHandler) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(timeoutHandler, "timeoutHandler");
        if (!this.hasFirstAbTestDownloadTimedOut) {
            this.hasFirstAbTestDownloadTimedOut = true;
            this.downloadStatusLogger.logAbacusError(new TimeoutException());
            List<Map<Integer, AbacusDetails>> cachedAbacusDetails = this.abacusCacher.getCachedAbacusDetails();
            Map map = (Map) CollectionsKt.m123365x0(cachedAbacusDetails, 0);
            Log.m40552d("ABACUS_DOWNLOAD", "Timeout - updateAbacusInDb with cached tests: " + (map != null ? Integer.valueOf(map.size()) : null));
            this.abacusCacher.updateAbacusInDb(cachedAbacusDetails);
            this.downloadStatusLogger.logCacheHitAndMissForAbacus(this.abacusCacher.hasAbacusDetails(cachedAbacusDetails));
            this.downloadStatusLogger.logAbacusToCrashlytics();
            timeoutHandler.invoke();
        }
        this.abacusConfigDownloadedSubject.onNext(Integer.valueOf(AbacusAndFeatureConfigDownloader.INSTANCE.getABACUS_DOWNLOAD_TIMEOUT()));
    }

    @Override // com.expedia.bookings.androidcommon.abacus.AbacusAndFeatureConfigDownloader
    public void downloadTestBucketingWithLongTimeoutToResetDebugSettings() {
        Log.m40552d("ABACUS_DOWNLOAD", "downloadTestBucketingWithLongTimeoutToResetDebugSettings");
        this.abacusServices.evaluateAbTestAndFeatureConfig(30L, TimeUnit.SECONDS, getAbacusUpdateSubscriber(new Function0() { // from class: com.expedia.bookings.androidcommon.abacus.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbacusAndFeatureConfigDownloaderImpl.m39983x55aa2af9(this.f47355d);
            }
        }), new Function0() { // from class: com.expedia.bookings.androidcommon.abacus.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbacusAndFeatureConfigDownloaderImpl.m39984x55aa2afa();
            }
        });
    }

    @Override // com.expedia.bookings.androidcommon.abacus.AbacusAndFeatureConfigDownloader
    public void downloadTestBucketingWithShortTimeout(@NotNull final Function0<Unit> completion, final Function0<Unit> timeoutHandler) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        if (timeoutHandler != null) {
            this.abacusServices.evaluateAbTestAndFeatureConfig(4L, TimeUnit.SECONDS, getAbacusUpdateSubscriber(new Function0() { // from class: com.expedia.bookings.androidcommon.abacus.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AbacusAndFeatureConfigDownloaderImpl.downloadTestBucketingWithShortTimeout$lambda$2(completion, this);
                }
            }), new Function0() { // from class: com.expedia.bookings.androidcommon.abacus.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AbacusAndFeatureConfigDownloaderImpl.downloadTestBucketingWithShortTimeout$lambda$3(this.f47360d, timeoutHandler);
                }
            });
        } else {
            IAbacusServices.DefaultImpls.evaluateAbTestAndFeatureConfig$default(this.abacusServices, 4L, TimeUnit.SECONDS, getAbacusUpdateSubscriber(new Function0() { // from class: com.expedia.bookings.androidcommon.abacus.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AbacusAndFeatureConfigDownloaderImpl.downloadTestBucketingWithShortTimeout$lambda$4(completion, this);
                }
            }), null, 8, null);
        }
    }

    @Override // com.expedia.bookings.androidcommon.abacus.AbacusAndFeatureConfigDownloader
    public void reloadAbacusTestsIfAvailable() throws NumberFormatException {
        if (this.hasRetriedAbTestDownloadAfterTimeout) {
            this.abacusCacher.updateAbacusInDb(this.abacusCacher.reloadCachedAbacusTestAfterTimeout());
            this.hasRetriedAbTestDownloadAfterTimeout = false;
        }
    }
}
