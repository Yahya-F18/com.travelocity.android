package com.expedia.profile.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Constants.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/profile/utils/Constants;", "", "<init>", "()V", "PROFILE_TOOLBAR_HIDE_JS", "", "RATE_THE_APP", "CHAT_NOW", Constants.BRAND_CALL, "HELP_CENTER_VRBO", "HELP_CENTER_EXPEDIA", "TITLE_ARGUMENT", "HELP_AND_FEEDBACK", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class Constants {
    public static final int $stable = 0;

    @NotNull
    public static final String BRAND_CALL = "BRAND_CALL";

    @NotNull
    public static final String CHAT_NOW = "/chat-now";

    @NotNull
    public static final String HELP_AND_FEEDBACK = "Help and Feedback";

    @NotNull
    public static final String HELP_CENTER_EXPEDIA = "/helpcenter";

    @NotNull
    public static final String HELP_CENTER_VRBO = "/account/help/helpcenter";

    @NotNull
    public static final Constants INSTANCE = new Constants();

    @NotNull
    public static final String PROFILE_TOOLBAR_HIDE_JS = "function hideUitkHeader() {\n    var header = document.getElementsByClassName('uitk-layout-flex uitk-layout-flex-align-items-center uitk-toolbar universal-profile-toolbar');\n    if(header.length > 0) { header[0].style.display='none' }\n    var header = document.getElementsByClassName('uitk-breadcrumbs uitk-type-200 uitk-layout-grid-item');\n    if(header.length > 0) { header[0].style.display='none' }\n}\nhideUitkHeader();";

    @NotNull
    public static final String RATE_THE_APP = "/ratetheapp";

    @NotNull
    public static final String TITLE_ARGUMENT = "argument_title";

    private Constants() {
    }
}
