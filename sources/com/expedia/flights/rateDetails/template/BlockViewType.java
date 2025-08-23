package com.expedia.flights.rateDetails.template;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BlockViewType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/template/BlockViewType;", "", "<init>", "(Ljava/lang/String;I)V", "CKOREASSURANCE", "ONECLICKFAREUPGRADE", "REFUNDABILITY", "INSURETECHSHOPPING", "SPLITTICKETBANNER", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class BlockViewType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BlockViewType[] $VALUES;
    public static final BlockViewType CKOREASSURANCE = new BlockViewType("CKOREASSURANCE", 0);
    public static final BlockViewType ONECLICKFAREUPGRADE = new BlockViewType("ONECLICKFAREUPGRADE", 1);
    public static final BlockViewType REFUNDABILITY = new BlockViewType("REFUNDABILITY", 2);
    public static final BlockViewType INSURETECHSHOPPING = new BlockViewType("INSURETECHSHOPPING", 3);
    public static final BlockViewType SPLITTICKETBANNER = new BlockViewType("SPLITTICKETBANNER", 4);

    private static final /* synthetic */ BlockViewType[] $values() {
        return new BlockViewType[]{CKOREASSURANCE, ONECLICKFAREUPGRADE, REFUNDABILITY, INSURETECHSHOPPING, SPLITTICKETBANNER};
    }

    static {
        BlockViewType[] blockViewTypeArr$values = $values();
        $VALUES = blockViewTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(blockViewTypeArr$values);
    }

    private BlockViewType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<BlockViewType> getEntries() {
        return $ENTRIES;
    }

    public static BlockViewType valueOf(String str) {
        return (BlockViewType) Enum.valueOf(BlockViewType.class, str);
    }

    public static BlockViewType[] values() {
        return (BlockViewType[]) $VALUES.clone();
    }
}
