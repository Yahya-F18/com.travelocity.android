package com.expedia.bookings.tripplanning;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.C4702h;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.launch.coupon.CouponCardDataItem;
import com.expedia.bookings.launch.destination.LaunchDestinationViewModel;
import com.expedia.bookings.shared.data.LaunchTextDataItem;
import com.expedia.bookings.tripplanning.TripPlanningFoldersDataKeys;
import com.expedia.bookings.tripplanning.carousel.TripPlanningCarouselViewModel;
import com.expedia.bookings.tripplanning.explore.TripPlanningExploreDataItem;
import com.expedia.bookings.tripplanning.flight.TripPlanningFlightDetailDataItem;
import com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardDataItem;
import com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardViewModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningDiffUtil.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/TripPlanningDiffUtil;", "Landroidx/recyclerview/widget/h$f;", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "<init>", "()V", "Lcom/expedia/bookings/launch/destination/LaunchDestinationViewModel;", "oldItemViewModel", "newItemViewModel", "", "areDestinationContentsTheSame", "(Lcom/expedia/bookings/launch/destination/LaunchDestinationViewModel;Lcom/expedia/bookings/launch/destination/LaunchDestinationViewModel;)Z", "oldItem", "newItem", "areItemsTheSame", "(Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;)Z", "areContentsTheSame", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripPlanningDiffUtil extends C4702h.f<LaunchDataItem> {
    public static final int $stable = 0;

    @NotNull
    public static final TripPlanningDiffUtil INSTANCE = new TripPlanningDiffUtil();

    /* compiled from: TripPlanningDiffUtil.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TripPlanningFoldersDataKeys.values().length];
            try {
                iArr[TripPlanningFoldersDataKeys.SECTION_HEADER_VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.SECTION_SUBHEADER_VIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.DESTINATION_VIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.SEARCH_CARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.CAROUSEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.FLIGHT_SEARCH_DETAIL_CARD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.COUPON_BANNER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.PULL_REFRESH_MESSAGE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.HOTEL_XSELL_BANNER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[TripPlanningFoldersDataKeys.DIRECT_WORD.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private TripPlanningDiffUtil() {
    }

    private final boolean areDestinationContentsTheSame(LaunchDestinationViewModel oldItemViewModel, LaunchDestinationViewModel newItemViewModel) {
        return Intrinsics.m123810e(oldItemViewModel.getTitle(), newItemViewModel.getTitle()) && Intrinsics.m123810e(oldItemViewModel.getSubtitle(), newItemViewModel.getSubtitle()) && Intrinsics.m123810e(oldItemViewModel.getSecondSubtitle(), newItemViewModel.getSecondSubtitle());
    }

    @Override // androidx.recyclerview.widget.C4702h.f
    @SuppressLint({"DiffUtilEquals"})
    public boolean areContentsTheSame(@NotNull LaunchDataItem oldItem, @NotNull LaunchDataItem newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        switch (WhenMappings.$EnumSwitchMapping$0[TripPlanningFoldersDataKeys.INSTANCE.fromKey(oldItem.getKey()).ordinal()]) {
            case 1:
                return Intrinsics.m123810e((LaunchTextDataItem) oldItem, (LaunchTextDataItem) newItem);
            case 2:
                return Intrinsics.m123810e((LaunchTextDataItem) oldItem, (LaunchTextDataItem) newItem);
            case 3:
                return Intrinsics.m123810e(((TripPlanningExploreDataItem) oldItem).getViewModel().getUrl(), ((TripPlanningExploreDataItem) newItem).getViewModel().getUrl());
            case 4:
                TripPlanningSearchCardViewModel viewModel = ((TripPlanningSearchCardDataItem) oldItem).getViewModel();
                TripPlanningSearchCardViewModel viewModel2 = ((TripPlanningSearchCardDataItem) newItem).getViewModel();
                return Intrinsics.m123810e(viewModel.getTitle().toString(), viewModel2.getTitle().toString()) && Intrinsics.m123810e(viewModel.getSubtitle().toString(), viewModel2.getSubtitle().toString());
            case 5:
                return Intrinsics.m123810e(((TripPlanningCarouselViewModel) oldItem).getCarouselItems(), ((TripPlanningCarouselViewModel) newItem).getCarouselItems());
            case 6:
                return areDestinationContentsTheSame(((TripPlanningFlightDetailDataItem) oldItem).getTripPlanningFlightDetailViewModel(), ((TripPlanningFlightDetailDataItem) newItem).getTripPlanningFlightDetailViewModel());
            case 7:
                return Intrinsics.m123810e((CouponCardDataItem) oldItem, (CouponCardDataItem) newItem);
            case 8:
            case 9:
            case 10:
                return true;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // androidx.recyclerview.widget.C4702h.f
    public boolean areItemsTheSame(@NotNull LaunchDataItem oldItem, @NotNull LaunchDataItem newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        TripPlanningFoldersDataKeys.Companion companion = TripPlanningFoldersDataKeys.INSTANCE;
        TripPlanningFoldersDataKeys tripPlanningFoldersDataKeysFromKey = companion.fromKey(oldItem.getKey());
        TripPlanningFoldersDataKeys tripPlanningFoldersDataKeysFromKey2 = companion.fromKey(newItem.getKey());
        switch (WhenMappings.$EnumSwitchMapping$0[tripPlanningFoldersDataKeysFromKey.ordinal()]) {
            case 1:
                return tripPlanningFoldersDataKeysFromKey2 == TripPlanningFoldersDataKeys.SECTION_HEADER_VIEW;
            case 2:
                return tripPlanningFoldersDataKeysFromKey2 == TripPlanningFoldersDataKeys.SECTION_SUBHEADER_VIEW;
            case 3:
                return tripPlanningFoldersDataKeysFromKey2 == TripPlanningFoldersDataKeys.DESTINATION_VIEW;
            case 4:
                return tripPlanningFoldersDataKeysFromKey2 == TripPlanningFoldersDataKeys.SEARCH_CARD && ((TripPlanningSearchCardDataItem) oldItem).getId() == ((TripPlanningSearchCardDataItem) newItem).getId();
            case 5:
                return tripPlanningFoldersDataKeysFromKey2 == TripPlanningFoldersDataKeys.CAROUSEL && ((TripPlanningCarouselViewModel) oldItem).getId() == ((TripPlanningCarouselViewModel) newItem).getId();
            case 6:
                return tripPlanningFoldersDataKeysFromKey2 == TripPlanningFoldersDataKeys.FLIGHT_SEARCH_DETAIL_CARD;
            case 7:
                return tripPlanningFoldersDataKeysFromKey2 == TripPlanningFoldersDataKeys.COUPON_BANNER;
            case 8:
                return tripPlanningFoldersDataKeysFromKey2 == TripPlanningFoldersDataKeys.PULL_REFRESH_MESSAGE;
            case 9:
                return tripPlanningFoldersDataKeysFromKey2 == TripPlanningFoldersDataKeys.HOTEL_XSELL_BANNER;
            case 10:
                return tripPlanningFoldersDataKeysFromKey2 == TripPlanningFoldersDataKeys.DIRECT_WORD;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
