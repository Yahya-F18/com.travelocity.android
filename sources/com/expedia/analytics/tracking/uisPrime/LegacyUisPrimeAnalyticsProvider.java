package com.expedia.analytics.tracking.uisPrime;

import com.expedia.analytics.tracking.Logger;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.AnalyticsProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegacyUisPrimeAnalyticsProvider.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/analytics/tracking/uisPrime/LegacyUisPrimeAnalyticsProvider;", "Lcom/expedia/analytics/tracking/helpers/AnalyticsProvider;", "uisPrimeService", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;", "logger", "Lcom/expedia/analytics/tracking/Logger;", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;Lcom/expedia/analytics/tracking/Logger;)V", "track", "", "data", "", "", "validate", "", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class LegacyUisPrimeAnalyticsProvider implements AnalyticsProvider {

    @NotNull
    private final Logger logger;

    @NotNull
    private final UISPrimeService uisPrimeService;

    public LegacyUisPrimeAnalyticsProvider(@NotNull UISPrimeService uisPrimeService, @NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(uisPrimeService, "uisPrimeService");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.uisPrimeService = uisPrimeService;
        this.logger = logger;
    }

    @Override // com.expedia.analytics.tracking.helpers.AnalyticsProvider
    public void track(@NotNull List<? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList();
        boolean z14 = false;
        String traceIdOfTheView = "";
        boolean z15 = false;
        for (Object obj : data) {
            if (validate(obj)) {
                this.logger.debug(obj + " is compliant with UisPrimeData");
                if (obj instanceof UISPrimeData) {
                    arrayList.add(new AnalyticsMicroMessage(((UISPrimeData) obj).getSchemaName(), obj));
                }
                if (obj instanceof AnalyticsMicroMessage) {
                    arrayList.add(obj);
                }
            } else {
                this.logger.debug(obj + " is not compliant with UisPrimeData");
            }
            if (obj instanceof UISPrimeData.PageIdentity) {
                this.logger.debug("Found page identity as " + obj);
                if (z14) {
                    this.logger.error("More than one page Identity found. Please, only provide one.");
                    return;
                }
                z14 = true;
            }
            if (obj instanceof UISPrimeData.ParentView) {
                this.logger.debug("Found parentView as " + obj);
                if (z15) {
                    this.logger.error("More than one parentView found. Please, only provide one.");
                    return;
                } else {
                    traceIdOfTheView = ((UISPrimeData.ParentView) obj).getTraceIdOfTheView();
                    z15 = true;
                }
            }
        }
        if (!z14) {
            this.logger.error("Page identity not found. Please, provide one.");
            return;
        }
        if (!z15) {
            this.logger.error("ParentView not found. Please provide one.");
            return;
        }
        this.logger.debug("Logging " + arrayList.size() + " number of micro messages");
        UISPrimeService.DefaultImpls.logMicroMessages$default(this.uisPrimeService, arrayList, traceIdOfTheView, null, null, 12, null);
    }

    @Override // com.expedia.analytics.tracking.helpers.AnalyticsProvider
    public boolean validate(@NotNull Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return (data instanceof UISPrimeData) || (data instanceof AnalyticsMicroMessage);
    }
}
