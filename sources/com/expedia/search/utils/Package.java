package com.expedia.search.utils;

import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementEvent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormLogHelper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/search/utils/Package;", "", "<init>", "()V", CookieManagementEvent.KEY_EVENT, "", "OUTPUT", "INPUT", "TRY_GET_PARAM_FROM_DEEPLINK", "TRY_GET_PARAM_FROM_HISTORY", "SYSTEM_EVENT_NAME", "ERROR_NAME_PREFIX", "SESSION_ID_KEY", "INIT_SESSION_PREFIX", "RUM_NEW_PARAMS_ACTION_NAME", "PARAM_FROM_DEEPLINK_KEY", "PARAM_FROM_HISTORY_KEY", "IS_SOFT_PACKAGE_KEY", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
final class Package {

    @NotNull
    public static final String ERROR_NAME_PREFIX = "PackagesSearchFormToolsErrorEvent::";

    @NotNull
    public static final String EVENT = "logPackageEvent";

    @NotNull
    public static final String INIT_SESSION_PREFIX = "INIT::PRVM|";

    @NotNull
    public static final String INPUT = "logPackageInput";

    @NotNull
    public static final Package INSTANCE = new Package();

    @NotNull
    public static final String IS_SOFT_PACKAGE_KEY = "IsSoftPackage";

    @NotNull
    public static final String OUTPUT = "logPackageOutput";

    @NotNull
    public static final String PARAM_FROM_DEEPLINK_KEY = "DeeplinkParam";

    @NotNull
    public static final String PARAM_FROM_HISTORY_KEY = "HistoryParam";

    @NotNull
    public static final String RUM_NEW_PARAMS_ACTION_NAME = "NewPackageSearchParams";

    @NotNull
    public static final String SESSION_ID_KEY = "PackagesResultVMSessionId";

    @NotNull
    public static final String SYSTEM_EVENT_NAME = "PackagesSearchFormToolsEvent";

    @NotNull
    public static final String TRY_GET_PARAM_FROM_DEEPLINK = "TryGetParamFromDeeplink";

    @NotNull
    public static final String TRY_GET_PARAM_FROM_HISTORY = "TryGetParamFromHistory";

    private Package() {
    }
}
