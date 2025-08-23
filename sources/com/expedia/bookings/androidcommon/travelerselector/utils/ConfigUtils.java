package com.expedia.bookings.androidcommon.travelerselector.utils;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.Age;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.AgeInputConfig;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.StepInputConfig;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerType;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.StrUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConfigUtils.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ0\u0010\r\u001a\u00020\t2\b\b\u0001\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bJ0\u0010\u0011\u001a\u00020\t2\b\b\u0001\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bJ\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/utils/ConfigUtils;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "selectAgeDropDownField", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/Age;", "getAdultsConfig", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepInputConfig;", "minCount", "", "maxCount", "getChildrenConfig", "childAgeLabel", "ageRangeStart", "ageRangeEnd", "getInfantConfig", "infantAgeLabel", "getTravelerAgeList", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ConfigUtils {
    public static final int $stable = 8;

    @NotNull
    private final Age selectAgeDropDownField;

    @NotNull
    private final StringSource stringSource;

    public ConfigUtils(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
        this.selectAgeDropDownField = new Age(stringSource.fetch(C10001R.string.select_child_age), -1);
    }

    private final List<Age> getTravelerAgeList(int ageRangeStart, int ageRangeEnd) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.selectAgeDropDownField);
        if (ageRangeStart <= ageRangeEnd) {
            while (true) {
                arrayList.add(new Age(StrUtils.getChildTravelerAgeText(this.stringSource, ageRangeStart), ageRangeStart));
                if (ageRangeStart == ageRangeEnd) {
                    break;
                }
                ageRangeStart++;
            }
        }
        return arrayList;
    }

    @NotNull
    public final StepInputConfig getAdultsConfig(int minCount, int maxCount) {
        return new StepInputConfig(TravelerType.ADULT, this.stringSource.fetch(C10001R.string.adults_label), null, minCount, maxCount, false, false, null, 196, null);
    }

    @NotNull
    public final StepInputConfig getChildrenConfig(int childAgeLabel, int minCount, int maxCount, int ageRangeStart, int ageRangeEnd) {
        return new StepInputConfig(TravelerType.CHILD, this.stringSource.fetch(C10001R.string.children_label), this.stringSource.fetch(childAgeLabel), minCount, maxCount, true, false, new AgeInputConfig(this.stringSource.fetch(C10001R.string.children_number_TEMPLATE), getTravelerAgeList(ageRangeStart, ageRangeEnd), false, 4, null), 64, null);
    }

    @NotNull
    public final StepInputConfig getInfantConfig(int infantAgeLabel, int minCount, int maxCount, int ageRangeStart, int ageRangeEnd) {
        return new StepInputConfig(TravelerType.INFANT, this.stringSource.fetch(C10001R.string.infants_label), this.stringSource.fetch(infantAgeLabel), minCount, maxCount, true, true, new AgeInputConfig(this.stringSource.fetch(C10001R.string.infant_number_TEMPLATE), getTravelerAgeList(ageRangeStart, ageRangeEnd), false, 4, null));
    }
}
