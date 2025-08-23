package com.expedia.bookings.launch.template;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TemplateID.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/launch/template/TemplateID;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "BOOKED_SAVED_TRIPS", "RECENT_SEARCHES", "RECENTLY_VIEWED_PROPERTIES", "ALTERNATE_PROPERTY_RECOMMENDATIONS", "DESTINATION_RECOMMENDATIONS", "DEALS_COLLECTIONS", "PROPERTY_THEMES", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TemplateID {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TemplateID[] $VALUES;

    @NotNull
    private final String id;
    public static final TemplateID BOOKED_SAVED_TRIPS = new TemplateID("BOOKED_SAVED_TRIPS", 0, "bookedSavedTrips");
    public static final TemplateID RECENT_SEARCHES = new TemplateID("RECENT_SEARCHES", 1, "recentSearches");
    public static final TemplateID RECENTLY_VIEWED_PROPERTIES = new TemplateID("RECENTLY_VIEWED_PROPERTIES", 2, "recentlyViewedProperties");
    public static final TemplateID ALTERNATE_PROPERTY_RECOMMENDATIONS = new TemplateID("ALTERNATE_PROPERTY_RECOMMENDATIONS", 3, "alternatePropertiesRecommendations");
    public static final TemplateID DESTINATION_RECOMMENDATIONS = new TemplateID("DESTINATION_RECOMMENDATIONS", 4, "destinationRecommendations");
    public static final TemplateID DEALS_COLLECTIONS = new TemplateID("DEALS_COLLECTIONS", 5, "dealsCollection");
    public static final TemplateID PROPERTY_THEMES = new TemplateID("PROPERTY_THEMES", 6, "propertyThemes");

    private static final /* synthetic */ TemplateID[] $values() {
        return new TemplateID[]{BOOKED_SAVED_TRIPS, RECENT_SEARCHES, RECENTLY_VIEWED_PROPERTIES, ALTERNATE_PROPERTY_RECOMMENDATIONS, DESTINATION_RECOMMENDATIONS, DEALS_COLLECTIONS, PROPERTY_THEMES};
    }

    static {
        TemplateID[] templateIDArr$values = $values();
        $VALUES = templateIDArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(templateIDArr$values);
    }

    private TemplateID(String str, int i14, String str2) {
        this.id = str2;
    }

    @NotNull
    public static EnumEntries<TemplateID> getEntries() {
        return $ENTRIES;
    }

    public static TemplateID valueOf(String str) {
        return (TemplateID) Enum.valueOf(TemplateID.class, str);
    }

    public static TemplateID[] values() {
        return (TemplateID[]) $VALUES.clone();
    }

    @NotNull
    public final String getId() {
        return this.id;
    }
}
