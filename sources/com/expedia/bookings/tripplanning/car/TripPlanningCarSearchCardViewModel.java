package com.expedia.bookings.tripplanning.car;

import android.content.Context;
import android.view.View;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardViewModel;
import com.expedia.bookings.utils.navigation.CarRouter;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningCarSearchCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÂ\u0003J\t\u0010\u001b\u001a\u00020\tHÂ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÂ\u0003JE\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/car/TripPlanningCarSearchCardViewModel;", "Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardViewModel;", "title", "", NotificationMessage.NOTIF_KEY_SUB_TITLE, "contentDescription", "", "url", "carRouter", "Lcom/expedia/bookings/utils/navigation/CarRouter;", "tripPlanningFoldersTracking", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/utils/navigation/CarRouter;Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;)V", "getTitle", "()Ljava/lang/CharSequence;", "getSubtitle", "getContentDescription", "()Ljava/lang/String;", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripPlanningCarSearchCardViewModel implements TripPlanningSearchCardViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CarRouter carRouter;

    @NotNull
    private final String contentDescription;

    @NotNull
    private final CharSequence subtitle;

    @NotNull
    private final CharSequence title;

    @NotNull
    private final TripPlanningFoldersTracking tripPlanningFoldersTracking;

    @NotNull
    private final String url;

    public TripPlanningCarSearchCardViewModel(@NotNull CharSequence title, @NotNull CharSequence subtitle, @NotNull String contentDescription, @NotNull String url, @NotNull CarRouter carRouter, @NotNull TripPlanningFoldersTracking tripPlanningFoldersTracking) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(carRouter, "carRouter");
        Intrinsics.checkNotNullParameter(tripPlanningFoldersTracking, "tripPlanningFoldersTracking");
        this.title = title;
        this.subtitle = subtitle;
        this.contentDescription = contentDescription;
        this.url = url;
        this.carRouter = carRouter;
        this.tripPlanningFoldersTracking = tripPlanningFoldersTracking;
    }

    /* renamed from: component4, reason: from getter */
    private final String getUrl() {
        return this.url;
    }

    /* renamed from: component5, reason: from getter */
    private final CarRouter getCarRouter() {
        return this.carRouter;
    }

    /* renamed from: component6, reason: from getter */
    private final TripPlanningFoldersTracking getTripPlanningFoldersTracking() {
        return this.tripPlanningFoldersTracking;
    }

    public static /* synthetic */ TripPlanningCarSearchCardViewModel copy$default(TripPlanningCarSearchCardViewModel tripPlanningCarSearchCardViewModel, CharSequence charSequence, CharSequence charSequence2, String str, String str2, CarRouter carRouter, TripPlanningFoldersTracking tripPlanningFoldersTracking, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            charSequence = tripPlanningCarSearchCardViewModel.title;
        }
        if ((i14 & 2) != 0) {
            charSequence2 = tripPlanningCarSearchCardViewModel.subtitle;
        }
        if ((i14 & 4) != 0) {
            str = tripPlanningCarSearchCardViewModel.contentDescription;
        }
        if ((i14 & 8) != 0) {
            str2 = tripPlanningCarSearchCardViewModel.url;
        }
        if ((i14 & 16) != 0) {
            carRouter = tripPlanningCarSearchCardViewModel.carRouter;
        }
        if ((i14 & 32) != 0) {
            tripPlanningFoldersTracking = tripPlanningCarSearchCardViewModel.tripPlanningFoldersTracking;
        }
        CarRouter carRouter2 = carRouter;
        TripPlanningFoldersTracking tripPlanningFoldersTracking2 = tripPlanningFoldersTracking;
        return tripPlanningCarSearchCardViewModel.copy(charSequence, charSequence2, str, str2, carRouter2, tripPlanningFoldersTracking2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CharSequence getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final TripPlanningCarSearchCardViewModel copy(@NotNull CharSequence title, @NotNull CharSequence subtitle, @NotNull String contentDescription, @NotNull String url, @NotNull CarRouter carRouter, @NotNull TripPlanningFoldersTracking tripPlanningFoldersTracking) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(carRouter, "carRouter");
        Intrinsics.checkNotNullParameter(tripPlanningFoldersTracking, "tripPlanningFoldersTracking");
        return new TripPlanningCarSearchCardViewModel(title, subtitle, contentDescription, url, carRouter, tripPlanningFoldersTracking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripPlanningCarSearchCardViewModel)) {
            return false;
        }
        TripPlanningCarSearchCardViewModel tripPlanningCarSearchCardViewModel = (TripPlanningCarSearchCardViewModel) other;
        return Intrinsics.m123810e(this.title, tripPlanningCarSearchCardViewModel.title) && Intrinsics.m123810e(this.subtitle, tripPlanningCarSearchCardViewModel.subtitle) && Intrinsics.m123810e(this.contentDescription, tripPlanningCarSearchCardViewModel.contentDescription) && Intrinsics.m123810e(this.url, tripPlanningCarSearchCardViewModel.url) && Intrinsics.m123810e(this.carRouter, tripPlanningCarSearchCardViewModel.carRouter) && Intrinsics.m123810e(this.tripPlanningFoldersTracking, tripPlanningCarSearchCardViewModel.tripPlanningFoldersTracking);
    }

    @Override // com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardViewModel
    @NotNull
    public String getContentDescription() {
        return this.contentDescription;
    }

    @Override // com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardViewModel
    @NotNull
    public CharSequence getSubtitle() {
        return this.subtitle;
    }

    @Override // com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardViewModel
    @NotNull
    public CharSequence getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.contentDescription.hashCode()) * 31) + this.url.hashCode()) * 31) + this.carRouter.hashCode()) * 31) + this.tripPlanningFoldersTracking.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        this.tripPlanningFoldersTracking.trackCarSearchCardClicked();
        CarRouter carRouter = this.carRouter;
        Context context = v14.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CarRouter.DefaultImpls.goToCarsSearch$default(carRouter, context, this.url, 0, 4, null);
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.title;
        CharSequence charSequence2 = this.subtitle;
        return "TripPlanningCarSearchCardViewModel(title=" + ((Object) charSequence) + ", subtitle=" + ((Object) charSequence2) + ", contentDescription=" + this.contentDescription + ", url=" + this.url + ", carRouter=" + this.carRouter + ", tripPlanningFoldersTracking=" + this.tripPlanningFoldersTracking + ")";
    }
}
