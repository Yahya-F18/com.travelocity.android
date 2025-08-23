package com.expedia.bookings.androidcommon.uilistitem;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: AIAgentEntryItem.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/ChatGptBannerData;", "", "isHcom", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ChatGptBannerData {
    public static final int $stable = 0;
    private final boolean isHcom;

    public ChatGptBannerData() {
        this(false, 1, null);
    }

    public static /* synthetic */ ChatGptBannerData copy$default(ChatGptBannerData chatGptBannerData, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = chatGptBannerData.isHcom;
        }
        return chatGptBannerData.copy(z14);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsHcom() {
        return this.isHcom;
    }

    @NotNull
    public final ChatGptBannerData copy(boolean isHcom) {
        return new ChatGptBannerData(isHcom);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ChatGptBannerData) && this.isHcom == ((ChatGptBannerData) other).isHcom;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isHcom);
    }

    public final boolean isHcom() {
        return this.isHcom;
    }

    @NotNull
    public String toString() {
        return "ChatGptBannerData(isHcom=" + this.isHcom + ")";
    }

    public ChatGptBannerData(boolean z14) {
        this.isHcom = z14;
    }

    public /* synthetic */ ChatGptBannerData(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14);
    }
}
