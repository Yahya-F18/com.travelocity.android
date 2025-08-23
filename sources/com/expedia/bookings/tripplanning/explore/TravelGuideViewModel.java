package com.expedia.bookings.tripplanning.explore;

import android.view.View;
import com.expedia.bookings.androidcommon.shared.data.DrawableProvider;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelGuideViewModel.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/explore/TravelGuideViewModel;", "Landroid/view/View$OnClickListener;", "title", "", "getTitle", "()Ljava/lang/CharSequence;", NotificationMessage.NOTIF_KEY_SUB_TITLE, "getSubtitle", "drawableProvider", "Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "getDrawableProvider", "()Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "contentDescription", "", "getContentDescription", "()Ljava/lang/String;", "url", "getUrl", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface TravelGuideViewModel extends View.OnClickListener {
    @NotNull
    String getContentDescription();

    @NotNull
    DrawableProvider getDrawableProvider();

    @NotNull
    CharSequence getSubtitle();

    @NotNull
    CharSequence getTitle();

    @NotNull
    String getUrl();
}
