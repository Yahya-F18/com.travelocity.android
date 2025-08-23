package com.expedia.bookings.launch;

import com.expedia.analytics.tracking.data.UISPrimePageDataProvider;
import com.expedia.analytics.tracking.uisPrime.UUIDProvider;
import com.expedia.bookings.analytics.PageData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchUISPrimePageDataProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/launch/LaunchUISPrimePageDataProviderImpl;", "Lcom/expedia/analytics/tracking/data/UISPrimePageDataProvider;", "uuidProvider", "Lcom/expedia/analytics/tracking/uisPrime/UUIDProvider;", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UUIDProvider;)V", "traceIdOfTheView", "", "getPageData", "Lcom/expedia/bookings/analytics/PageData;", "resetTraceId", "", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LaunchUISPrimePageDataProviderImpl implements UISPrimePageDataProvider {

    @NotNull
    private String traceIdOfTheView;

    @NotNull
    private final UUIDProvider uuidProvider;

    public LaunchUISPrimePageDataProviderImpl(@NotNull UUIDProvider uuidProvider) {
        Intrinsics.checkNotNullParameter(uuidProvider, "uuidProvider");
        this.uuidProvider = uuidProvider;
        this.traceIdOfTheView = uuidProvider.getUUID();
    }

    @Override // com.expedia.analytics.tracking.data.UISPrimePageDataProvider
    @NotNull
    public PageData getPageData() {
        return new PageData(10, "U", "app.LaunchScreen", this.traceIdOfTheView);
    }

    @Override // com.expedia.analytics.tracking.data.UISPrimePageDataProvider
    public void resetTraceId() {
        this.traceIdOfTheView = this.uuidProvider.getUUID();
    }
}
