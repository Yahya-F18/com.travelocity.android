package com.expedia.search.performance;

import com.expedia.bookings.androidcommon.performance.ComponentId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SearchComponentId.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/search/performance/SearchComponentId;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "LODGING_SEARCH", "LODGING_FOCUSED_SEARCH_ENTRY", "LODGING_SEARCH_PLAYBACK", "FLIGHT_SEARCH", "CAR_SEARCH", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SearchComponentId implements ComponentId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SearchComponentId[] $VALUES;

    @NotNull
    private final String id;
    public static final SearchComponentId LODGING_SEARCH = new SearchComponentId("LODGING_SEARCH", 0, "lodging_search");
    public static final SearchComponentId LODGING_FOCUSED_SEARCH_ENTRY = new SearchComponentId("LODGING_FOCUSED_SEARCH_ENTRY", 1, "lodging_focused_search_entry");
    public static final SearchComponentId LODGING_SEARCH_PLAYBACK = new SearchComponentId("LODGING_SEARCH_PLAYBACK", 2, "lodging_search_playback");
    public static final SearchComponentId FLIGHT_SEARCH = new SearchComponentId("FLIGHT_SEARCH", 3, "flight_search");
    public static final SearchComponentId CAR_SEARCH = new SearchComponentId("CAR_SEARCH", 4, "car_search");

    private static final /* synthetic */ SearchComponentId[] $values() {
        return new SearchComponentId[]{LODGING_SEARCH, LODGING_FOCUSED_SEARCH_ENTRY, LODGING_SEARCH_PLAYBACK, FLIGHT_SEARCH, CAR_SEARCH};
    }

    static {
        SearchComponentId[] searchComponentIdArr$values = $values();
        $VALUES = searchComponentIdArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(searchComponentIdArr$values);
    }

    private SearchComponentId(String str, int i14, String str2) {
        this.id = str2;
    }

    @NotNull
    public static EnumEntries<SearchComponentId> getEntries() {
        return $ENTRIES;
    }

    public static SearchComponentId valueOf(String str) {
        return (SearchComponentId) Enum.valueOf(SearchComponentId.class, str);
    }

    public static SearchComponentId[] values() {
        return (SearchComponentId[]) $VALUES.clone();
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentId
    @NotNull
    /* renamed from: id, reason: from getter */
    public String getId() {
        return this.id;
    }
}
