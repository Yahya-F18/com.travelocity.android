package com.expedia.bookings.launch.sectionheader;

import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchSectionBaseHeaderDataItem.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/launch/sectionheader/LaunchSectionBaseHeaderDataItem;", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "", "headerText", "", Element.JSON_PROPERTY_KEY, "<init>", "(Ljava/lang/String;I)V", "Landroidx/recyclerview/widget/RecyclerView$e0;", "viewHolder", "", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$e0;)V", "Ljava/lang/String;", "getHeaderText", "()Ljava/lang/String;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class LaunchSectionBaseHeaderDataItem extends LaunchDataItem {
    public static final int $stable = 0;

    @NotNull
    private final String headerText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchSectionBaseHeaderDataItem(@NotNull String headerText, int i14) {
        super(i14);
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        this.headerText = headerText;
    }

    @Override // com.expedia.bookings.androidcommon.utils.LaunchDataItem
    public void bindData(@NotNull RecyclerView.AbstractC4667e0 viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof SectionHeaderViewHolder) {
            ((SectionHeaderViewHolder) viewHolder).bind(getHeaderText());
        }
    }

    @NotNull
    public String getHeaderText() {
        return this.headerText;
    }
}
