package com.expedia.bookings.data.payment;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProgramName.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/data/payment/ProgramName;", "", "<init>", "(Ljava/lang/String;I)V", "ExpediaRewards", "Orbucks", "CheapCash", "BonusPlus", "MrJetCash", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProgramName {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProgramName[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final ProgramName ExpediaRewards = new ProgramName("ExpediaRewards", 0);
    public static final ProgramName Orbucks = new ProgramName("Orbucks", 1);
    public static final ProgramName CheapCash = new ProgramName("CheapCash", 2);
    public static final ProgramName BonusPlus = new ProgramName("BonusPlus", 3);
    public static final ProgramName MrJetCash = new ProgramName("MrJetCash", 4);

    /* compiled from: ProgramName.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/payment/ProgramName$Companion;", "", "<init>", "()V", "valueOf", "Lcom/expedia/bookings/data/payment/ProgramName;", "name", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ProgramName valueOf(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            try {
                return ProgramName.valueOf(name);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ ProgramName[] $values() {
        return new ProgramName[]{ExpediaRewards, Orbucks, CheapCash, BonusPlus, MrJetCash};
    }

    static {
        ProgramName[] programNameArr$values = $values();
        $VALUES = programNameArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(programNameArr$values);
        INSTANCE = new Companion(null);
    }

    private ProgramName(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ProgramName> getEntries() {
        return $ENTRIES;
    }

    public static ProgramName valueOf(String str) {
        return (ProgramName) Enum.valueOf(ProgramName.class, str);
    }

    public static ProgramName[] values() {
        return (ProgramName[]) $VALUES.clone();
    }
}
