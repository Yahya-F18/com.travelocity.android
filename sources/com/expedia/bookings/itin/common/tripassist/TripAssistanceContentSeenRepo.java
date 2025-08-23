package com.expedia.bookings.itin.common.tripassist;

import android.content.SharedPreferences;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.data.ShareConsent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.TripAssistanceConsentService;
import com.expedia.util.Optional;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut3.C76443a;
import ws3.AbstractC80858z;
import ws3.InterfaceC80834b0;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: TripAssistanceContentSeenRepo.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u0019\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/tripassist/TripAssistanceContentSeenRepo;", "", "Lcom/expedia/bookings/services/TripAssistanceConsentService;", "service", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "resources", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lcom/expedia/bookings/services/TripAssistanceConsentService;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "Lws3/z;", "Lcom/expedia/util/Optional;", "", "getConsentSeenFromCache", "()Lws3/z;", "seen", "", "saveToCache", "(Z)V", "", "result", "", "error", "logTripAssistanceConsentResult", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "isConsentSeen", "Lcom/expedia/bookings/services/TripAssistanceConsentService;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Landroid/content/SharedPreferences;", "cache", "Landroid/content/SharedPreferences;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripAssistanceContentSeenRepo {
    public static final int $stable = 8;

    @NotNull
    private final SharedPreferences cache;

    @NotNull
    private final TripAssistanceConsentService service;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    public TripAssistanceContentSeenRepo(@NotNull TripAssistanceConsentService service, @NotNull IFetchResources resources, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.service = service;
        this.systemEventLogger = systemEventLogger;
        this.cache = resources.sharedPreferences("TRIP_ASSIST", 0);
    }

    private final AbstractC80858z<Optional<Boolean>> getConsentSeenFromCache() {
        AbstractC80858z<Optional<Boolean>> abstractC80858zM255834k = AbstractC80858z.m255834k(new Callable() { // from class: com.expedia.bookings.itin.common.tripassist.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return TripAssistanceContentSeenRepo.getConsentSeenFromCache$lambda$0(this.f48473d);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80858zM255834k, "fromCallable(...)");
        return abstractC80858zM255834k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Optional getConsentSeenFromCache$lambda$0(TripAssistanceContentSeenRepo tripAssistanceContentSeenRepo) {
        return !tripAssistanceContentSeenRepo.cache.contains("TRIP_ASSIST_CONSENT_SEEN") ? new Optional(null) : new Optional(Boolean.valueOf(tripAssistanceContentSeenRepo.cache.getBoolean("TRIP_ASSIST_CONSENT_SEEN", false)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logTripAssistanceConsentResult(String result, Throwable error) {
        this.systemEventLogger.log(TripAssistanceConsentRequestedEvent.INSTANCE, C41076s.m123584f(TuplesKt.m122991a("result", result)), error);
    }

    public static /* synthetic */ void logTripAssistanceConsentResult$default(TripAssistanceContentSeenRepo tripAssistanceContentSeenRepo, String str, Throwable th4, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            th4 = null;
        }
        tripAssistanceContentSeenRepo.logTripAssistanceConsentResult(str, th4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveToCache(boolean seen) {
        this.cache.edit().putBoolean("TRIP_ASSIST_CONSENT_SEEN", seen).apply();
    }

    @NotNull
    public final AbstractC80858z<Boolean> isConsentSeen() {
        AbstractC80858z<Boolean> abstractC80858zM255839e = getConsentSeenFromCache().m255842j(new InterfaceC88525o() { // from class: com.expedia.bookings.itin.common.tripassist.TripAssistanceContentSeenRepo.isConsentSeen.1
            @Override // zs3.InterfaceC88525o
            public final InterfaceC80834b0<? extends Boolean> apply(Optional<Boolean> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Boolean value = it.getValue();
                if (value == null || !value.booleanValue()) {
                    AbstractC80858z<ShareConsent> consent = TripAssistanceContentSeenRepo.this.service.getConsent();
                    final TripAssistanceContentSeenRepo tripAssistanceContentSeenRepo = TripAssistanceContentSeenRepo.this;
                    return consent.m255841g(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.tripassist.TripAssistanceContentSeenRepo.isConsentSeen.1.1
                        @Override // zs3.InterfaceC88517g
                        public final void accept(ShareConsent it4) {
                            Intrinsics.checkNotNullParameter(it4, "it");
                            TripAssistanceContentSeenRepo.logTripAssistanceConsentResult$default(tripAssistanceContentSeenRepo, "Api call succeeded: " + it4.name(), null, 2, null);
                            tripAssistanceContentSeenRepo.saveToCache(it4.isSeen());
                        }
                    }).m255843m(new InterfaceC88525o() { // from class: com.expedia.bookings.itin.common.tripassist.TripAssistanceContentSeenRepo.isConsentSeen.1.2
                        @Override // zs3.InterfaceC88525o
                        public final Boolean apply(ShareConsent it4) {
                            Intrinsics.checkNotNullParameter(it4, "it");
                            return Boolean.valueOf(it4.isSeen());
                        }
                    });
                }
                TripAssistanceContentSeenRepo.logTripAssistanceConsentResult$default(TripAssistanceContentSeenRepo.this, "Cached value used: " + value, null, 2, null);
                return AbstractC80858z.m255835l(value);
            }
        }).m255848s(C76443a.m239500d()).m255839e(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.tripassist.TripAssistanceContentSeenRepo.isConsentSeen.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                TripAssistanceContentSeenRepo.this.logTripAssistanceConsentResult("Error during requesting consent", e14);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80858zM255839e, "doOnError(...)");
        return abstractC80858zM255839e;
    }
}
