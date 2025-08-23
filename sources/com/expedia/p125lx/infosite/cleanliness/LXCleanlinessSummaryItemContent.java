package com.expedia.p125lx.infosite.cleanliness;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXCleanlinessSummaryContent.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/lx/infosite/cleanliness/LXCleanlinessSummaryItemContent;", "", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "", TextNodeElement.JSON_PROPERTY_TEXT, "", "<init>", "(ILjava/lang/String;)V", "getIconId", "()I", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LXCleanlinessSummaryItemContent {
    public static final int $stable = 0;
    private final int iconId;

    @NotNull
    private final String text;

    public LXCleanlinessSummaryItemContent(int i14, @NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.iconId = i14;
        this.text = text;
    }

    public static /* synthetic */ LXCleanlinessSummaryItemContent copy$default(LXCleanlinessSummaryItemContent lXCleanlinessSummaryItemContent, int i14, String str, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = lXCleanlinessSummaryItemContent.iconId;
        }
        if ((i15 & 2) != 0) {
            str = lXCleanlinessSummaryItemContent.text;
        }
        return lXCleanlinessSummaryItemContent.copy(i14, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getIconId() {
        return this.iconId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final LXCleanlinessSummaryItemContent copy(int iconId, @NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new LXCleanlinessSummaryItemContent(iconId, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXCleanlinessSummaryItemContent)) {
            return false;
        }
        LXCleanlinessSummaryItemContent lXCleanlinessSummaryItemContent = (LXCleanlinessSummaryItemContent) other;
        return this.iconId == lXCleanlinessSummaryItemContent.iconId && Intrinsics.m123810e(this.text, lXCleanlinessSummaryItemContent.text);
    }

    public final int getIconId() {
        return this.iconId;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (Integer.hashCode(this.iconId) * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "LXCleanlinessSummaryItemContent(iconId=" + this.iconId + ", text=" + this.text + ")";
    }
}
