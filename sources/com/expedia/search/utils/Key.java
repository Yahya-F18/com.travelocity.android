package com.expedia.search.utils;

import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementEvent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormLogHelper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/search/utils/Key;", "", "<init>", "()V", "SEARCH_INPUT", "", "SEARCH_OUTPUT", CookieManagementEvent.KEY_EVENT, "SEARCH_ID", "EVENT_WITH_DATA", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
final class Key {

    @NotNull
    public static final String EVENT = "event";

    @NotNull
    public static final String EVENT_WITH_DATA = "eventWithData";

    @NotNull
    public static final Key INSTANCE = new Key();

    @NotNull
    public static final String SEARCH_ID = "searchId";

    @NotNull
    public static final String SEARCH_INPUT = "searchInput";

    @NotNull
    public static final String SEARCH_OUTPUT = "searchOutput";

    private Key() {
    }
}
