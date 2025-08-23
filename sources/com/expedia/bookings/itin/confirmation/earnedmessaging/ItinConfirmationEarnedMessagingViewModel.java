package com.expedia.bookings.itin.confirmation.earnedmessaging;

import com.expedia.bookings.data.DrawableResource;
import kotlin.Metadata;

/* compiled from: ItinConfirmationEarnedMessagingViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u000e\u001a\u00020\u000fH&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/earnedmessaging/ItinConfirmationEarnedMessagingViewModel;", "", "earnedMessagingText", "", "getEarnedMessagingText", "()Ljava/lang/String;", "setEarnedMessagingText", "(Ljava/lang/String;)V", "earnedMessagingLogo", "Lcom/expedia/bookings/data/DrawableResource;", "getEarnedMessagingLogo", "()Lcom/expedia/bookings/data/DrawableResource;", "setEarnedMessagingLogo", "(Lcom/expedia/bookings/data/DrawableResource;)V", "trackEarnedMessagingImpression", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinConfirmationEarnedMessagingViewModel {
    DrawableResource getEarnedMessagingLogo();

    String getEarnedMessagingText();

    void setEarnedMessagingLogo(DrawableResource drawableResource);

    void setEarnedMessagingText(String str);

    void trackEarnedMessagingImpression();
}
