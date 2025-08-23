package com.expedia.analytics.legacy.branch.data;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BranchLoggingHelperImpl.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/analytics/legacy/branch/data/BranchLoggingHelperImpl;", "Lcom/expedia/analytics/legacy/branch/data/BranchLoggingHelper;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "logBranchJson", "", "jsonString", "", "logBranchCanonicalUrl", "canonicalUrl", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class BranchLoggingHelperImpl implements BranchLoggingHelper {

    @NotNull
    public static final String BRANCH_CANONINCAL_URL = "branch_canonical_url";

    @NotNull
    public static final String BRANCH_JSON = "branch_json";

    @NotNull
    private final SystemEventLogger systemEventLogger;

    public BranchLoggingHelperImpl(@NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.systemEventLogger = systemEventLogger;
    }

    @Override // com.expedia.analytics.legacy.branch.data.BranchLoggingHelper
    public void logBranchCanonicalUrl(@NotNull String canonicalUrl) {
        Intrinsics.checkNotNullParameter(canonicalUrl, "canonicalUrl");
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new BranchLinkEvent(), C41076s.m123584f(TuplesKt.m122991a(BRANCH_CANONINCAL_URL, canonicalUrl)), null, 4, null);
    }

    @Override // com.expedia.analytics.legacy.branch.data.BranchLoggingHelper
    public void logBranchJson(@NotNull String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new BranchLinkEvent(), C41076s.m123584f(TuplesKt.m122991a(BRANCH_JSON, jsonString)), null, 4, null);
    }
}
