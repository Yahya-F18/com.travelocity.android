package com.expedia.packages.psr.common;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PSRConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/packages/psr/common/ReqResponseLog;", "", "<init>", "()V", "KEY_REQUEST_PARAM", "", "KEY_REQUEST_MI_SEARCH_PARAM", "KEY_REQUEST_MI_SEARCH_FLIGHTS", "KEY_REQUEST_MI_SEARCH_PROPERTIES", "KEY_REQUEST_MI_SEARCH_CARS", "KEY_ERROR", "DETAILS_PAGE_KEY_REQUEST_PARAM", "DETAILS_PAGE_KEY_ERROR", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ReqResponseLog {
    public static final int $stable = 0;

    @NotNull
    public static final String DETAILS_PAGE_KEY_ERROR = "PackageDetailsError";

    @NotNull
    public static final String DETAILS_PAGE_KEY_REQUEST_PARAM = "PackageDetailsRequest";

    @NotNull
    public static final ReqResponseLog INSTANCE = new ReqResponseLog();

    @NotNull
    public static final String KEY_ERROR = "PSRSearchError";

    @NotNull
    public static final String KEY_REQUEST_MI_SEARCH_CARS = "PSRMIParamsCarsData";

    @NotNull
    public static final String KEY_REQUEST_MI_SEARCH_FLIGHTS = "PSRMIParamsFlightsData";

    @NotNull
    public static final String KEY_REQUEST_MI_SEARCH_PARAM = "PSRMIParamsData";

    @NotNull
    public static final String KEY_REQUEST_MI_SEARCH_PROPERTIES = "PSRMIParamsPropertiesData";

    @NotNull
    public static final String KEY_REQUEST_PARAM = "PSRSearchRequest";

    private ReqResponseLog() {
    }
}
