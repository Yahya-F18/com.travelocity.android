package com.expedia.util;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Constants.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/util/Constants;", "", "<init>", "()V", "LOGIN_TOOLBAR_HIDE_JS", "", "TRIPS_CACHE_VERSION_HEADER", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class Constants {
    public static final int $stable = 0;

    @NotNull
    public static final Constants INSTANCE = new Constants();

    @NotNull
    public static final String LOGIN_TOOLBAR_HIDE_JS = "function hideUitkHeader() {\n    var header = document.getElementsByClassName('global-navigation-site-header');\n    if(header.length > 0) { header[0].style.display='none' }\n    var header = document.getElementsByClassName('header-region');\n    if(header.length > 0) { header[0].style.display='none' }\n    var header =  document.getElementById('headerContainer');\n    if(header!=null) { header.style.display='none' }\n}\nhideUitkHeader();";

    @NotNull
    public static final String TRIPS_CACHE_VERSION_HEADER = "x-cache-version";

    private Constants() {
    }
}
