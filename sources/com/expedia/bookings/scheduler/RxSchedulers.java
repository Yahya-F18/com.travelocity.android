package com.expedia.bookings.scheduler;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RxScheduler.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/scheduler/RxSchedulers;", "", "<init>", "(Ljava/lang/String;I)V", "IO", "MAIN", "SINGLE", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class RxSchedulers {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RxSchedulers[] $VALUES;

    /* renamed from: IO */
    public static final RxSchedulers f48984IO = new RxSchedulers("IO", 0);
    public static final RxSchedulers MAIN = new RxSchedulers("MAIN", 1);
    public static final RxSchedulers SINGLE = new RxSchedulers("SINGLE", 2);

    private static final /* synthetic */ RxSchedulers[] $values() {
        return new RxSchedulers[]{f48984IO, MAIN, SINGLE};
    }

    static {
        RxSchedulers[] rxSchedulersArr$values = $values();
        $VALUES = rxSchedulersArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(rxSchedulersArr$values);
    }

    private RxSchedulers(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<RxSchedulers> getEntries() {
        return $ENTRIES;
    }

    public static RxSchedulers valueOf(String str) {
        return (RxSchedulers) Enum.valueOf(RxSchedulers.class, str);
    }

    public static RxSchedulers[] values() {
        return (RxSchedulers[]) $VALUES.clone();
    }
}
