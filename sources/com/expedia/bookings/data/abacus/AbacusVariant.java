package com.expedia.bookings.data.abacus;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AbacusVariant.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/data/abacus/AbacusVariant;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "DEBUG", "NO_BUCKET", "CONTROL", "BUCKETED", "ONE", "TWO", "THREE", "FOUR", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AbacusVariant {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AbacusVariant[] $VALUES;
    private final int value;
    public static final AbacusVariant DEBUG = new AbacusVariant("DEBUG", 0, -1);
    public static final AbacusVariant NO_BUCKET = new AbacusVariant("NO_BUCKET", 1, -1);
    public static final AbacusVariant CONTROL = new AbacusVariant("CONTROL", 2, 0);
    public static final AbacusVariant BUCKETED = new AbacusVariant("BUCKETED", 3, 1);
    public static final AbacusVariant ONE = new AbacusVariant("ONE", 4, 1);
    public static final AbacusVariant TWO = new AbacusVariant("TWO", 5, 2);
    public static final AbacusVariant THREE = new AbacusVariant("THREE", 6, 3);
    public static final AbacusVariant FOUR = new AbacusVariant("FOUR", 7, 4);

    private static final /* synthetic */ AbacusVariant[] $values() {
        return new AbacusVariant[]{DEBUG, NO_BUCKET, CONTROL, BUCKETED, ONE, TWO, THREE, FOUR};
    }

    static {
        AbacusVariant[] abacusVariantArr$values = $values();
        $VALUES = abacusVariantArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(abacusVariantArr$values);
    }

    private AbacusVariant(String str, int i14, int i15) {
        this.value = i15;
    }

    @NotNull
    public static EnumEntries<AbacusVariant> getEntries() {
        return $ENTRIES;
    }

    public static AbacusVariant valueOf(String str) {
        return (AbacusVariant) Enum.valueOf(AbacusVariant.class, str);
    }

    public static AbacusVariant[] values() {
        return (AbacusVariant[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
