package com.expedia.bookings.services;

import com.expedia.bookings.data.ShareConsent;
import com.expedia.bookings.data.TripAssistanceConsentBody;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80857y;
import ws3.AbstractC80858z;
import zs3.InterfaceC88525o;

/* compiled from: TripAssistanceConsentService.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/services/TripAssistanceConsentService;", "", "Lcom/expedia/bookings/services/TripAssistanceConsentServiceApi;", "api", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Lcom/expedia/bookings/services/TripAssistanceConsentServiceApi;Lws3/y;Lws3/y;)V", "Lws3/z;", "Lcom/expedia/bookings/data/ShareConsent;", "getConsent", "()Lws3/z;", "Lcom/expedia/bookings/data/TripAssistanceConsentBody;", "body", "", "putConsent", "(Lcom/expedia/bookings/data/TripAssistanceConsentBody;)V", "Lcom/expedia/bookings/services/TripAssistanceConsentServiceApi;", "Lws3/y;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripAssistanceConsentService {

    @NotNull
    private final TripAssistanceConsentServiceApi api;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public TripAssistanceConsentService(@NotNull TripAssistanceConsentServiceApi api, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y observeOn, @RxScheduler(RxSchedulers.SINGLE) @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.api = api;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
    }

    @NotNull
    public final AbstractC80858z<ShareConsent> getConsent() {
        AbstractC80858z abstractC80858zM255843m = this.api.getConsent().m255843m(new InterfaceC88525o() { // from class: com.expedia.bookings.services.TripAssistanceConsentService.getConsent.1
            @Override // zs3.InterfaceC88525o
            public final ShareConsent apply(TripAssistanceConsentBody it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getShareToSupplierConsent();
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80858zM255843m, "map(...)");
        return abstractC80858zM255843m;
    }

    public final void putConsent(@NotNull TripAssistanceConsentBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.api.postConsent(body).m255844n(this.observeOn).m255848s(this.subscribeOn).mo255791a(EmptyObserverKt.getMakeEmptyDisposableSingleObserver());
    }
}
