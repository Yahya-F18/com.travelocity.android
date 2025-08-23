package com.expedia.bookings.data.hotels;

import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MarketingChannelTypeCode.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/MarketingChannelTypeCode;", "", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "", "<init>", "(Ljava/lang/String;II)V", "getCode", "()I", "TRIVAGO", "TRIPADVISOR", "GOOGLE_HA", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MarketingChannelTypeCode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MarketingChannelTypeCode[] $VALUES;
    private final int code;
    public static final MarketingChannelTypeCode TRIVAGO = new MarketingChannelTypeCode("TRIVAGO", 0, 5);
    public static final MarketingChannelTypeCode TRIPADVISOR = new MarketingChannelTypeCode("TRIPADVISOR", 1, 9);
    public static final MarketingChannelTypeCode GOOGLE_HA = new MarketingChannelTypeCode("GOOGLE_HA", 2, 10);

    private static final /* synthetic */ MarketingChannelTypeCode[] $values() {
        return new MarketingChannelTypeCode[]{TRIVAGO, TRIPADVISOR, GOOGLE_HA};
    }

    static {
        MarketingChannelTypeCode[] marketingChannelTypeCodeArr$values = $values();
        $VALUES = marketingChannelTypeCodeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(marketingChannelTypeCodeArr$values);
    }

    private MarketingChannelTypeCode(String str, int i14, int i15) {
        this.code = i15;
    }

    @NotNull
    public static EnumEntries<MarketingChannelTypeCode> getEntries() {
        return $ENTRIES;
    }

    public static MarketingChannelTypeCode valueOf(String str) {
        return (MarketingChannelTypeCode) Enum.valueOf(MarketingChannelTypeCode.class, str);
    }

    public static MarketingChannelTypeCode[] values() {
        return (MarketingChannelTypeCode[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }
}
