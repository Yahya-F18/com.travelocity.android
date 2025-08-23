package com.expedia.bookings.launch.sectionheader;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchSectionHeaderDataItemFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/launch/sectionheader/LaunchSectionHeaderDataItemFactoryImpl;", "Lcom/expedia/bookings/launch/sectionheader/LaunchSectionHeaderDataItemFactory;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "createHeader", "Lcom/expedia/bookings/launch/sectionheader/LaunchSectionHeaderDataItem;", TextNodeElement.JSON_PROPERTY_TEXT, "", "resId", "", "createSubheader", "Lcom/expedia/bookings/launch/sectionheader/LaunchSectionSubheaderDataItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LaunchSectionHeaderDataItemFactoryImpl implements LaunchSectionHeaderDataItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    public LaunchSectionHeaderDataItemFactoryImpl(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    @Override // com.expedia.bookings.launch.sectionheader.LaunchSectionHeaderDataItemFactory
    @NotNull
    public LaunchSectionSubheaderDataItem createSubheader(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new LaunchSectionSubheaderDataItem(text);
    }

    @Override // com.expedia.bookings.launch.sectionheader.LaunchSectionHeaderDataItemFactory
    @NotNull
    public LaunchSectionSubheaderDataItem createSubheader(int resId) {
        return new LaunchSectionSubheaderDataItem(this.stringSource.fetch(resId));
    }

    @Override // com.expedia.bookings.launch.sectionheader.LaunchSectionHeaderDataItemFactory
    @NotNull
    public LaunchSectionHeaderDataItem createHeader(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new LaunchSectionHeaderDataItem(text);
    }

    @Override // com.expedia.bookings.launch.sectionheader.LaunchSectionHeaderDataItemFactory
    @NotNull
    public LaunchSectionHeaderDataItem createHeader(int resId) {
        return new LaunchSectionHeaderDataItem(this.stringSource.fetch(resId));
    }
}
