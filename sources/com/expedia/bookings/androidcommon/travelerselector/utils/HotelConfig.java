package com.expedia.bookings.androidcommon.travelerselector.utils;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.Age;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.AgeInputConfig;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.Room;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.StepData;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.StepInputConfig;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectionInfo;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectorInputConfig;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectorValidations;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerType;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.CloneUtils;
import com.expedia.bookings.utils.StrUtils;
import com.google.gson.C19427e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelConfig.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\f\u001a\u00020\u0007J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/utils/HotelConfig;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "hotelFirstRoomDefaultInfo", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "hotelTravelerSelectorConfig", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "getHotelTravelerSelectorConfig", "()Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "getDefaultHotelInfo", "getChildTravelerAgeList", "", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/Age;", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class HotelConfig {
    public static final int CHILD_MAX_AGE = 17;
    public static final int CHILD_MIN_AGE = 0;
    public static final int HOTEL_MAXIMUM_ADULTS_IN_ROOM = 14;
    public static final int HOTEL_MAXIMUM_CHILDREN_IN_ROOM = 6;
    public static final int HOTEL_MAX_ROOMS = 8;
    public static final int HOTEL_MINIMUM_ADULTS_IN_ROOM = 1;
    public static final int HOTEL_MINIMUM_CHILDREN_IN_ROOM = 0;

    @NotNull
    private final TravelerSelectionInfo hotelFirstRoomDefaultInfo;

    @NotNull
    private final TravelerSelectorInputConfig hotelTravelerSelectorConfig;
    public static final int $stable = 8;

    public HotelConfig(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        TravelerType travelerType = TravelerType.ADULT;
        StepData stepData = new StepData(travelerType, 2, null, 4, null);
        TravelerType travelerType2 = TravelerType.CHILD;
        this.hotelFirstRoomDefaultInfo = new TravelerSelectionInfo(C41063f.m123533t(new Room(C41063f.m123530q(stepData, new StepData(travelerType2, 0, null, 4, null)))), false, false, 6, null);
        this.hotelTravelerSelectorConfig = new TravelerSelectorInputConfig(C41063f.m123530q(new StepInputConfig(travelerType, stringSource.fetch(C10001R.string.adults_label), null, 1, 14, false, false, null, 196, null), new StepInputConfig(travelerType2, stringSource.fetch(C10001R.string.children_label), stringSource.fetch(C10001R.string.hotel_children_age_label), 0, 6, true, false, new AgeInputConfig(stringSource.fetch(C10001R.string.children_number_TEMPLATE), getChildTravelerAgeList(stringSource), false, 4, null), 64, null)), new TravelerSelectorValidations(8, 0, 0, 0, 14, null), null, null, null, false, 60, null);
    }

    private final List<Age> getChildTravelerAgeList(StringSource stringSource) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Age(stringSource.fetch(C10001R.string.select_child_age), -1));
        for (int i14 = 0; i14 < 18; i14++) {
            arrayList.add(new Age(StrUtils.getChildTravelerAgeText(stringSource, i14), i14));
        }
        return arrayList;
    }

    @NotNull
    public final TravelerSelectionInfo getDefaultHotelInfo() {
        CloneUtils cloneUtils = CloneUtils.INSTANCE;
        return (TravelerSelectionInfo) new C19427e().m53906l(new C19427e().m53917x(this.hotelFirstRoomDefaultInfo), TravelerSelectionInfo.class);
    }

    @NotNull
    public final TravelerSelectorInputConfig getHotelTravelerSelectorConfig() {
        return this.hotelTravelerSelectorConfig;
    }
}
