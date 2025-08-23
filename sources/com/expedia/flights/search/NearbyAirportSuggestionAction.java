package com.expedia.flights.search;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: NearbyAirportSuggestionAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/flights/search/NearbyAirportSuggestionAction;", "", "<init>", "(Ljava/lang/String;I)V", "UPDATE_PARAMS", "RESET_PARAMS_TO_DEFAULT", "RESET_PARAMS_TO_PREVIOUS", "CACHE_PARAMS", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NearbyAirportSuggestionAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NearbyAirportSuggestionAction[] $VALUES;
    public static final NearbyAirportSuggestionAction UPDATE_PARAMS = new NearbyAirportSuggestionAction("UPDATE_PARAMS", 0);
    public static final NearbyAirportSuggestionAction RESET_PARAMS_TO_DEFAULT = new NearbyAirportSuggestionAction("RESET_PARAMS_TO_DEFAULT", 1);
    public static final NearbyAirportSuggestionAction RESET_PARAMS_TO_PREVIOUS = new NearbyAirportSuggestionAction("RESET_PARAMS_TO_PREVIOUS", 2);
    public static final NearbyAirportSuggestionAction CACHE_PARAMS = new NearbyAirportSuggestionAction("CACHE_PARAMS", 3);

    private static final /* synthetic */ NearbyAirportSuggestionAction[] $values() {
        return new NearbyAirportSuggestionAction[]{UPDATE_PARAMS, RESET_PARAMS_TO_DEFAULT, RESET_PARAMS_TO_PREVIOUS, CACHE_PARAMS};
    }

    static {
        NearbyAirportSuggestionAction[] nearbyAirportSuggestionActionArr$values = $values();
        $VALUES = nearbyAirportSuggestionActionArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(nearbyAirportSuggestionActionArr$values);
    }

    private NearbyAirportSuggestionAction(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<NearbyAirportSuggestionAction> getEntries() {
        return $ENTRIES;
    }

    public static NearbyAirportSuggestionAction valueOf(String str) {
        return (NearbyAirportSuggestionAction) Enum.valueOf(NearbyAirportSuggestionAction.class, str);
    }

    public static NearbyAirportSuggestionAction[] values() {
        return (NearbyAirportSuggestionAction[]) $VALUES.clone();
    }
}
