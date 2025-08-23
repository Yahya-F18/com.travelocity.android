package com.expedia.packages.udp.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: GTCarouselInput.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/packages/udp/data/GTAction;", "", "actionName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getActionName", "()Ljava/lang/String;", "AddToTrip", "RemoveFromTrip", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class GTAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GTAction[] $VALUES;
    public static final GTAction AddToTrip = new GTAction("AddToTrip", 0, "addToTrip");
    public static final GTAction RemoveFromTrip = new GTAction("RemoveFromTrip", 1, "removeFromTrip");

    @NotNull
    private final String actionName;

    private static final /* synthetic */ GTAction[] $values() {
        return new GTAction[]{AddToTrip, RemoveFromTrip};
    }

    static {
        GTAction[] gTActionArr$values = $values();
        $VALUES = gTActionArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(gTActionArr$values);
    }

    private GTAction(String str, int i14, String str2) {
        this.actionName = str2;
    }

    @NotNull
    public static EnumEntries<GTAction> getEntries() {
        return $ENTRIES;
    }

    public static GTAction valueOf(String str) {
        return (GTAction) Enum.valueOf(GTAction.class, str);
    }

    public static GTAction[] values() {
        return (GTAction[]) $VALUES.clone();
    }

    @NotNull
    public final String getActionName() {
        return this.actionName;
    }
}
