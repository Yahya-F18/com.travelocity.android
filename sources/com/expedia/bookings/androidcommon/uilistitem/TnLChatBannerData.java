package com.expedia.bookings.androidcommon.uilistitem;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: AIAgentEntryItem.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J1\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/TnLChatBannerData;", "", "isChatGptBannerVariantControl", "", "isRomieVariant1", "isRomieVariant2", "isRomieVariant3", "<init>", "(ZZZZ)V", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TnLChatBannerData {
    public static final int $stable = 0;
    private final boolean isChatGptBannerVariantControl;
    private final boolean isRomieVariant1;
    private final boolean isRomieVariant2;
    private final boolean isRomieVariant3;

    public TnLChatBannerData() {
        this(false, false, false, false, 15, null);
    }

    public static /* synthetic */ TnLChatBannerData copy$default(TnLChatBannerData tnLChatBannerData, boolean z14, boolean z15, boolean z16, boolean z17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = tnLChatBannerData.isChatGptBannerVariantControl;
        }
        if ((i14 & 2) != 0) {
            z15 = tnLChatBannerData.isRomieVariant1;
        }
        if ((i14 & 4) != 0) {
            z16 = tnLChatBannerData.isRomieVariant2;
        }
        if ((i14 & 8) != 0) {
            z17 = tnLChatBannerData.isRomieVariant3;
        }
        return tnLChatBannerData.copy(z14, z15, z16, z17);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsChatGptBannerVariantControl() {
        return this.isChatGptBannerVariantControl;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsRomieVariant1() {
        return this.isRomieVariant1;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsRomieVariant2() {
        return this.isRomieVariant2;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsRomieVariant3() {
        return this.isRomieVariant3;
    }

    @NotNull
    public final TnLChatBannerData copy(boolean isChatGptBannerVariantControl, boolean isRomieVariant1, boolean isRomieVariant2, boolean isRomieVariant3) {
        return new TnLChatBannerData(isChatGptBannerVariantControl, isRomieVariant1, isRomieVariant2, isRomieVariant3);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TnLChatBannerData)) {
            return false;
        }
        TnLChatBannerData tnLChatBannerData = (TnLChatBannerData) other;
        return this.isChatGptBannerVariantControl == tnLChatBannerData.isChatGptBannerVariantControl && this.isRomieVariant1 == tnLChatBannerData.isRomieVariant1 && this.isRomieVariant2 == tnLChatBannerData.isRomieVariant2 && this.isRomieVariant3 == tnLChatBannerData.isRomieVariant3;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.isChatGptBannerVariantControl) * 31) + Boolean.hashCode(this.isRomieVariant1)) * 31) + Boolean.hashCode(this.isRomieVariant2)) * 31) + Boolean.hashCode(this.isRomieVariant3);
    }

    public final boolean isChatGptBannerVariantControl() {
        return this.isChatGptBannerVariantControl;
    }

    public final boolean isRomieVariant1() {
        return this.isRomieVariant1;
    }

    public final boolean isRomieVariant2() {
        return this.isRomieVariant2;
    }

    public final boolean isRomieVariant3() {
        return this.isRomieVariant3;
    }

    @NotNull
    public String toString() {
        return "TnLChatBannerData(isChatGptBannerVariantControl=" + this.isChatGptBannerVariantControl + ", isRomieVariant1=" + this.isRomieVariant1 + ", isRomieVariant2=" + this.isRomieVariant2 + ", isRomieVariant3=" + this.isRomieVariant3 + ")";
    }

    public TnLChatBannerData(boolean z14, boolean z15, boolean z16, boolean z17) {
        this.isChatGptBannerVariantControl = z14;
        this.isRomieVariant1 = z15;
        this.isRomieVariant2 = z16;
        this.isRomieVariant3 = z17;
    }

    public /* synthetic */ TnLChatBannerData(boolean z14, boolean z15, boolean z16, boolean z17, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? false : z16, (i14 & 8) != 0 ? false : z17);
    }
}
