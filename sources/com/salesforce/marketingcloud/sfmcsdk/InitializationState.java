package com.salesforce.marketingcloud.sfmcsdk;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SFMCSdk.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/salesforce/marketingcloud/sfmcsdk/InitializationState;", "", "(Ljava/lang/String;I)V", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "INITIALIZING", "READY", "ERROR", "sfmcsdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class InitializationState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InitializationState[] $VALUES;
    public static final InitializationState NONE = new InitializationState(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);
    public static final InitializationState INITIALIZING = new InitializationState("INITIALIZING", 1);
    public static final InitializationState READY = new InitializationState("READY", 2);
    public static final InitializationState ERROR = new InitializationState("ERROR", 3);

    private static final /* synthetic */ InitializationState[] $values() {
        return new InitializationState[]{NONE, INITIALIZING, READY, ERROR};
    }

    static {
        InitializationState[] initializationStateArr$values = $values();
        $VALUES = initializationStateArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(initializationStateArr$values);
    }

    private InitializationState(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<InitializationState> getEntries() {
        return $ENTRIES;
    }

    public static InitializationState valueOf(String str) {
        return (InitializationState) Enum.valueOf(InitializationState.class, str);
    }

    public static InitializationState[] values() {
        return (InitializationState[]) $VALUES.clone();
    }
}
