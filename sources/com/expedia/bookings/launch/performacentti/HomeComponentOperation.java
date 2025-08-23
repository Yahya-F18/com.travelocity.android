package com.expedia.bookings.launch.performacentti;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeComponentOperation.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/launch/performacentti/HomeComponentOperation;", "", "operation", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getOperation", "()Ljava/lang/String;", "PRODUCT_SELECTOR_QUERY", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HomeComponentOperation {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HomeComponentOperation[] $VALUES;
    public static final HomeComponentOperation PRODUCT_SELECTOR_QUERY = new HomeComponentOperation("PRODUCT_SELECTOR_QUERY", 0, "ProductSelectorQuery");

    @NotNull
    private final String operation;

    private static final /* synthetic */ HomeComponentOperation[] $values() {
        return new HomeComponentOperation[]{PRODUCT_SELECTOR_QUERY};
    }

    static {
        HomeComponentOperation[] homeComponentOperationArr$values = $values();
        $VALUES = homeComponentOperationArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(homeComponentOperationArr$values);
    }

    private HomeComponentOperation(String str, int i14, String str2) {
        this.operation = str2;
    }

    @NotNull
    public static EnumEntries<HomeComponentOperation> getEntries() {
        return $ENTRIES;
    }

    public static HomeComponentOperation valueOf(String str) {
        return (HomeComponentOperation) Enum.valueOf(HomeComponentOperation.class, str);
    }

    public static HomeComponentOperation[] values() {
        return (HomeComponentOperation[]) $VALUES.clone();
    }

    @NotNull
    public final String getOperation() {
        return this.operation;
    }
}
