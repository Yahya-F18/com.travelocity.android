package com.expedia.bookings.itin.common;

import com.expedia.bookings.androidcommon.utils.imageloader.ImageLoader;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripProductItemViewModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0007H&J\u001c\u0010\t\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000bH&J\u001c\u0010\r\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000bH&J\u001c\u0010\u000e\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u000bH&J\u001c\u0010\u0010\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u000bH&J0\u0010\u0011\u001a\u00020\u00072&\u0010\n\u001a\"\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0\u0012\u0012\u0004\u0012\u00020\u00070\u000bH&J\u001c\u0010\u0014\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u000bH&J\u001c\u0010\u0015\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000bH&J\u001c\u0010\u0016\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000bH&J\u001c\u0010\u0017\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000bH&J\u001c\u0010\u0018\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000bH&J\u001c\u0010\u0019\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000bH&J\u001c\u0010\u001a\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/TripProductItemViewModel;", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", "tripProductOptionsViewModel", "Lcom/expedia/bookings/itin/common/ITripProductOptionsViewModel;", "getTripProductOptionsViewModel", "()Lcom/expedia/bookings/itin/common/ITripProductOptionsViewModel;", "bindProductDataToViews", "", "onTripFolderProductClick", "setTitleCompletion", "completion", "Lkotlin/Function1;", "", "setSubtitleCompletion", "setWidgetVisibilityCompletion", "", "setProductDescriptionVisibilityCompletion", "setIconCompletion", "Lkotlin/Triple;", "", "setIconVisibilityCompletion", "setBannerTextCompletion", "setProductContentDescriptionCompletion", "setRateYourHotelLinkCompletion", "setViewReceiptLinkCompletion", "setViewReceiptTitleCompletion", "setBookAgainURLCompletion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TripProductItemViewModel extends ImageLoader {
    void bindProductDataToViews();

    @NotNull
    ITripProductOptionsViewModel getTripProductOptionsViewModel();

    void onTripFolderProductClick();

    void setBannerTextCompletion(@NotNull Function1<? super String, Unit> completion);

    void setBookAgainURLCompletion(@NotNull Function1<? super String, Unit> completion);

    void setIconCompletion(@NotNull Function1<? super Triple<String, Integer, String>, Unit> completion);

    void setIconVisibilityCompletion(@NotNull Function1<? super Boolean, Unit> completion);

    void setProductContentDescriptionCompletion(@NotNull Function1<? super String, Unit> completion);

    void setProductDescriptionVisibilityCompletion(@NotNull Function1<? super Boolean, Unit> completion);

    void setRateYourHotelLinkCompletion(@NotNull Function1<? super String, Unit> completion);

    void setSubtitleCompletion(@NotNull Function1<? super String, Unit> completion);

    void setTitleCompletion(@NotNull Function1<? super String, Unit> completion);

    void setViewReceiptLinkCompletion(@NotNull Function1<? super String, Unit> completion);

    void setViewReceiptTitleCompletion(@NotNull Function1<? super String, Unit> completion);

    void setWidgetVisibilityCompletion(@NotNull Function1<? super Boolean, Unit> completion);
}
