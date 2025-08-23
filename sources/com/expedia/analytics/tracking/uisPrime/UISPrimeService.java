package com.expedia.analytics.tracking.uisPrime;

import bk0.ViewMetadata;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import ws3.AbstractC80849q;

/* compiled from: UISPrimeService.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J=\u0010\u000b\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000e0\r2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;", "", "", "Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", C20312i.f69494e, "", "traceIdOfTheView", "pageId", "Lbk0/d;", "viewMetadata", "", "logMicroMessages", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lbk0/d;)V", "Lws3/q;", "Lretrofit2/Response;", "logMicroMessagesObservable", "(Ljava/util/List;Ljava/lang/String;Lbk0/d;)Lws3/q;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UISPrimeService {

    /* compiled from: UISPrimeService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void logMicroMessages$default(UISPrimeService uISPrimeService, List list, String str, String str2, ViewMetadata viewMetadata, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logMicroMessages");
            }
            if ((i14 & 4) != 0) {
                str2 = null;
            }
            if ((i14 & 8) != 0) {
                viewMetadata = null;
            }
            uISPrimeService.logMicroMessages(list, str, str2, viewMetadata);
        }

        public static /* synthetic */ AbstractC80849q logMicroMessagesObservable$default(UISPrimeService uISPrimeService, List list, String str, ViewMetadata viewMetadata, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logMicroMessagesObservable");
            }
            if ((i14 & 4) != 0) {
                viewMetadata = null;
            }
            return uISPrimeService.logMicroMessagesObservable(list, str, viewMetadata);
        }
    }

    void logMicroMessages(@NotNull List<AnalyticsMicroMessage> messages, @NotNull String traceIdOfTheView, String pageId, ViewMetadata viewMetadata);

    @NotNull
    AbstractC80849q<Response<Object>> logMicroMessagesObservable(@NotNull List<AnalyticsMicroMessage> messages, @NotNull String traceIdOfTheView, ViewMetadata viewMetadata);
}
