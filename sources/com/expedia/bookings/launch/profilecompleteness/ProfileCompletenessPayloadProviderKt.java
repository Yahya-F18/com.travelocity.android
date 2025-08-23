package com.expedia.bookings.launch.profilecompleteness;

import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileCompletenessPayloadProvider.kt */
@kotlin.Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"IMPRESSION_EVENT", "", "DISMISS_EVENT", "PRIMARY_BUTTON_CLICKED", "POSTPONED_EVENT", "MUTATION_SUCCEEDED_EVENT", "MUTATION_FAILED_EVENT", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileCompletenessPayloadProviderKt {

    @NotNull
    public static final String DISMISS_EVENT = "user_account_communications_module_closed";

    @NotNull
    public static final String IMPRESSION_EVENT = "user_account_communications_presented";

    @NotNull
    public static final String MUTATION_FAILED_EVENT = "user_account_communications_failed";

    @NotNull
    public static final String MUTATION_SUCCEEDED_EVENT = "user_account_communications_succeeded";

    @NotNull
    public static final String POSTPONED_EVENT = "user_account_communications_closed";

    @NotNull
    public static final String PRIMARY_BUTTON_CLICKED = "user_account_communications_selected";
}
