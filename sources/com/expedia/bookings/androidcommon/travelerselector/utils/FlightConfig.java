package com.expedia.bookings.androidcommon.travelerselector.utils;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightConfig.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0010\u001a\u00020\tJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/utils/FlightConfig;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "pos", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "defaultInfo", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "selectAgeDropDownField", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/Age;", "flightTravelerSelectorConfig", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "getFlightTravelerSelectorConfig", "()Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "getDefaultTravelerInfo", "getChildTravelerAgeList", "", "getInfantTravelerAgeList", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class FlightConfig {

    @Deprecated
    public static final int CHILD_MAX_AGE = 17;

    @Deprecated
    public static final int CHILD_MIN_AGE = 2;

    @Deprecated
    public static final int FLIGHT_MAX_ADULTS = 6;

    @Deprecated
    public static final int FLIGHT_MAX_CHILDREN = 5;

    @Deprecated
    public static final int FLIGHT_MAX_GUESTS = 6;

    @Deprecated
    public static final int FLIGHT_MAX_INFANT = 4;

    @Deprecated
    public static final int FLIGHT_MIN_ADULTS = 1;

    @Deprecated
    public static final int FLIGHT_MIN_CHILDREN = 0;

    @Deprecated
    public static final int FLIGHT_MIN_INFANT = 0;

    @Deprecated
    public static final int FLIGHT_YOUTH_AGE_LOWER_LIMIT = 12;

    @Deprecated
    public static final int FLIGHT_YOUTH_AGE_UPPER_LIMIT = 17;

    @Deprecated
    public static final int INFANT_MAX_AGE = 1;

    @Deprecated
    public static final int INFANT_MIN_AGE = 0;

    @NotNull
    private final TravelerSelectionInfo defaultInfo;

    @NotNull
    private final TravelerSelectorInputConfig flightTravelerSelectorConfig;

    @NotNull
    private final Age selectAgeDropDownField;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: FlightConfig.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/utils/FlightConfig$Companion;", "", "<init>", "()V", "FLIGHT_MAX_GUESTS", "", "FLIGHT_MIN_ADULTS", "FLIGHT_MAX_ADULTS", "FLIGHT_MIN_CHILDREN", "FLIGHT_MAX_CHILDREN", "FLIGHT_MIN_INFANT", "FLIGHT_MAX_INFANT", "FLIGHT_YOUTH_AGE_LOWER_LIMIT", "FLIGHT_YOUTH_AGE_UPPER_LIMIT", "CHILD_MIN_AGE", "CHILD_MAX_AGE", "INFANT_MIN_AGE", "INFANT_MAX_AGE", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public FlightConfig(@NotNull StringSource stringSource, @NotNull PointOfSaleSource pos) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(pos, "pos");
        TravelerType travelerType = TravelerType.ADULT;
        StepData stepData = new StepData(travelerType, 1, null, 4, null);
        TravelerType travelerType2 = TravelerType.CHILD;
        StepData stepData2 = new StepData(travelerType2, 0, null, 4, null);
        TravelerType travelerType3 = TravelerType.INFANT;
        this.defaultInfo = new TravelerSelectionInfo(C41063f.m123533t(new Room(C41063f.m123530q(stepData, stepData2, new StepData(travelerType3, 0, null, 4, null)))), false, false, 6, null);
        this.selectAgeDropDownField = new Age(stringSource.fetch(C10001R.string.select_child_age), -1);
        this.flightTravelerSelectorConfig = new TravelerSelectorInputConfig(C41063f.m123530q(new StepInputConfig(travelerType, stringSource.fetch(C10001R.string.adults_label), null, 1, 6, false, false, null, 196, null), new StepInputConfig(travelerType2, stringSource.fetch(C10001R.string.children_label), stringSource.fetch(C10001R.string.flight_children_age_label), 0, 5, true, false, new AgeInputConfig(stringSource.fetch(C10001R.string.children_number_TEMPLATE), getChildTravelerAgeList(stringSource), false, 4, null), 64, null), new StepInputConfig(travelerType3, stringSource.fetch(C10001R.string.infants_label), stringSource.fetch(C10001R.string.flight_infants_age_label), 0, 4, true, true, new AgeInputConfig(stringSource.fetch(C10001R.string.infant_number_TEMPLATE), getInfantTravelerAgeList(stringSource), false, 4, null))), new TravelerSelectorValidations(0, 6, 12, 17, 1, null), pos.getPointOfSale().getAirLineAgeRules(), null, null, false, 56, null);
    }

    private final List<Age> getChildTravelerAgeList(StringSource stringSource) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.selectAgeDropDownField);
        for (int i14 = 2; i14 < 18; i14++) {
            arrayList.add(new Age(StrUtils.getChildTravelerAgeText(stringSource, i14), i14));
        }
        return arrayList;
    }

    private final List<Age> getInfantTravelerAgeList(StringSource stringSource) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.selectAgeDropDownField);
        for (int i14 = 0; i14 < 2; i14++) {
            arrayList.add(new Age(StrUtils.getChildTravelerAgeText(stringSource, i14), i14));
        }
        return arrayList;
    }

    @NotNull
    public final TravelerSelectionInfo getDefaultTravelerInfo() {
        CloneUtils cloneUtils = CloneUtils.INSTANCE;
        return (TravelerSelectionInfo) new C19427e().m53906l(new C19427e().m53917x(this.defaultInfo), TravelerSelectionInfo.class);
    }

    @NotNull
    public final TravelerSelectorInputConfig getFlightTravelerSelectorConfig() {
        return this.flightTravelerSelectorConfig;
    }
}
