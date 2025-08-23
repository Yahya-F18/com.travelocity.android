package com.expedia.wallet.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: WalletType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/wallet/models/WalletType;", "", "<init>", "(Ljava/lang/String;I)V", "GOOGLEWALLET", "SAMSUNGWALLET", "MERCHANTWALLET", "wallet_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class WalletType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WalletType[] $VALUES;
    public static final WalletType GOOGLEWALLET = new WalletType("GOOGLEWALLET", 0);
    public static final WalletType SAMSUNGWALLET = new WalletType("SAMSUNGWALLET", 1);
    public static final WalletType MERCHANTWALLET = new WalletType("MERCHANTWALLET", 2);

    private static final /* synthetic */ WalletType[] $values() {
        return new WalletType[]{GOOGLEWALLET, SAMSUNGWALLET, MERCHANTWALLET};
    }

    static {
        WalletType[] walletTypeArr$values = $values();
        $VALUES = walletTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(walletTypeArr$values);
    }

    private WalletType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<WalletType> getEntries() {
        return $ENTRIES;
    }

    public static WalletType valueOf(String str) {
        return (WalletType) Enum.valueOf(WalletType.class, str);
    }

    public static WalletType[] values() {
        return (WalletType[]) $VALUES.clone();
    }
}
