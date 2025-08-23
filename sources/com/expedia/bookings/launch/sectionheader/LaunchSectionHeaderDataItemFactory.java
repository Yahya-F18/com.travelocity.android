package com.expedia.bookings.launch.sectionheader;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchSectionHeaderDataItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u0006\u001a\u00020\u0007H&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/launch/sectionheader/LaunchSectionHeaderDataItemFactory;", "", "createHeader", "Lcom/expedia/bookings/launch/sectionheader/LaunchSectionBaseHeaderDataItem;", TextNodeElement.JSON_PROPERTY_TEXT, "", "resId", "", "createSubheader", "Lcom/expedia/bookings/launch/sectionheader/LaunchSectionSubheaderDataItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface LaunchSectionHeaderDataItemFactory {
    @NotNull
    LaunchSectionBaseHeaderDataItem createHeader(int resId);

    @NotNull
    LaunchSectionBaseHeaderDataItem createHeader(@NotNull String text);

    @NotNull
    LaunchSectionSubheaderDataItem createSubheader(int resId);

    @NotNull
    LaunchSectionSubheaderDataItem createSubheader(@NotNull String text);
}
