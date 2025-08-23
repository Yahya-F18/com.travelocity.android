package com.expedia.bookings.itin.utils.navigation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ItinActivityLauncher.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/navigation/AnimationDirection;", "", "<init>", "(Ljava/lang/String;I)V", "SLIDE_UP", "SLIDE_RIGHT", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AnimationDirection {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AnimationDirection[] $VALUES;
    public static final AnimationDirection SLIDE_UP = new AnimationDirection("SLIDE_UP", 0);
    public static final AnimationDirection SLIDE_RIGHT = new AnimationDirection("SLIDE_RIGHT", 1);

    private static final /* synthetic */ AnimationDirection[] $values() {
        return new AnimationDirection[]{SLIDE_UP, SLIDE_RIGHT};
    }

    static {
        AnimationDirection[] animationDirectionArr$values = $values();
        $VALUES = animationDirectionArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(animationDirectionArr$values);
    }

    private AnimationDirection(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<AnimationDirection> getEntries() {
        return $ENTRIES;
    }

    public static AnimationDirection valueOf(String str) {
        return (AnimationDirection) Enum.valueOf(AnimationDirection.class, str);
    }

    public static AnimationDirection[] values() {
        return (AnimationDirection[]) $VALUES.clone();
    }
}
