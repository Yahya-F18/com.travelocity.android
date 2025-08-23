package com.expedia.bookings.tripplanning.searchcard;

import android.view.View;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningSearchCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardViewModel;", "Landroid/view/View$OnClickListener;", "title", "", "getTitle", "()Ljava/lang/CharSequence;", NotificationMessage.NOTIF_KEY_SUB_TITLE, "getSubtitle", "contentDescription", "", "getContentDescription", "()Ljava/lang/String;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface TripPlanningSearchCardViewModel extends View.OnClickListener {
    @NotNull
    String getContentDescription();

    @NotNull
    CharSequence getSubtitle();

    @NotNull
    CharSequence getTitle();
}
