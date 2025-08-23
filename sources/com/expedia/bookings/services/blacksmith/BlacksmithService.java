package com.expedia.bookings.services.blacksmith;

import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;

/* compiled from: BlacksmithService.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/services/blacksmith/BlacksmithService;", "", "Lcom/expedia/bookings/services/blacksmith/BlacksmithApi;", "blacksmithApi", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "<init>", "(Lcom/expedia/bookings/services/blacksmith/BlacksmithApi;Lws3/y;Lws3/y;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;)V", "", "urlPath", "Lws3/q;", "Lcom/expedia/bookings/services/blacksmith/BlacksmithResponse;", "resolveUrl", "(Ljava/lang/String;)Lws3/q;", "Lcom/expedia/bookings/services/blacksmith/BlacksmithApi;", "Lws3/y;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class BlacksmithService {

    @NotNull
    private final BlacksmithApi blacksmithApi;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final IPOSInfoProvider posInfoProvider;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public BlacksmithService(@NotNull BlacksmithApi blacksmithApi, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y observeOn, @RxScheduler(RxSchedulers.f48984IO) @NotNull AbstractC80857y subscribeOn, @NotNull IPOSInfoProvider posInfoProvider) {
        Intrinsics.checkNotNullParameter(blacksmithApi, "blacksmithApi");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        this.blacksmithApi = blacksmithApi;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.posInfoProvider = posInfoProvider;
    }

    @NotNull
    public final AbstractC80849q<BlacksmithResponse> resolveUrl(@NotNull String urlPath) {
        Intrinsics.checkNotNullParameter(urlPath, "urlPath");
        AbstractC80849q<BlacksmithResponse> abstractC80849qSubscribeOn = this.blacksmithApi.resolveUrl(urlPath, String.valueOf(this.posInfoProvider.getSiteId()), this.posInfoProvider.getLocaleIdentifier()).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return abstractC80849qSubscribeOn;
    }
}
