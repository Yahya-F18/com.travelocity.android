package com.expedia.bookings.launch.sectionheader;

import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchSectionSubheaderDataItem.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/launch/sectionheader/LaunchSectionSubheaderDataItem;", "Lcom/expedia/bookings/launch/sectionheader/LaunchSectionBaseHeaderDataItem;", "headerText", "", "<init>", "(Ljava/lang/String;)V", "getHeaderText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LaunchSectionSubheaderDataItem extends LaunchSectionBaseHeaderDataItem {
    public static final int $stable = 0;

    @NotNull
    private final String headerText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchSectionSubheaderDataItem(@NotNull String headerText) {
        super(headerText, LaunchDataItem.SECTION_SUBHEADER_VIEW);
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        this.headerText = headerText;
    }

    public static /* synthetic */ LaunchSectionSubheaderDataItem copy$default(LaunchSectionSubheaderDataItem launchSectionSubheaderDataItem, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = launchSectionSubheaderDataItem.headerText;
        }
        return launchSectionSubheaderDataItem.copy(str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    @NotNull
    public final LaunchSectionSubheaderDataItem copy(@NotNull String headerText) {
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        return new LaunchSectionSubheaderDataItem(headerText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LaunchSectionSubheaderDataItem) && Intrinsics.m123810e(this.headerText, ((LaunchSectionSubheaderDataItem) other).headerText);
    }

    @Override // com.expedia.bookings.launch.sectionheader.LaunchSectionBaseHeaderDataItem
    @NotNull
    public String getHeaderText() {
        return this.headerText;
    }

    public int hashCode() {
        return this.headerText.hashCode();
    }

    @NotNull
    public String toString() {
        return "LaunchSectionSubheaderDataItem(headerText=" + this.headerText + ")";
    }
}
