package com.expedia.bookings.androidcommon.travelerselector.utils;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.Room;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.StepData;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectionInfo;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectorInputConfig;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectorValidations;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerType;
import com.expedia.bookings.utils.CloneUtils;
import com.expedia.bookingservicing.genericBooking.headsUp.tracking.BookingServicingHeadsUpTrackingKt;
import com.google.gson.C19427e;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageConfig.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\"\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002'(B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010#\u001a\u00020\u00102\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0%H\u0002J\u0016\u0010&\u001a\u00020\u001a2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0%H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010!\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001c¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/utils/PackageConfig;", "", "configUtils", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/ConfigUtils;", "pos", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/travelerselector/utils/ConfigUtils;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "setHF", "Ljava/util/HashSet;", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/PackageConfig$LOB;", "Lkotlin/collections/HashSet;", "setHC", "setFC", "setHFC", "packageHFdefaultInfo", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "getPackageHFdefaultInfo", "()Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "packageHCdefaultInfo", "getPackageHCdefaultInfo", "packageFCdefaultInfo", "getPackageFCdefaultInfo", "packageHFCdefaultInfo", "getPackageHFCdefaultInfo", "packageHFconfig", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "getPackageHFconfig", "()Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "packageHCconfig", "getPackageHCconfig", "packageFCconfig", "getPackageFCconfig", "packageHFCconfig", "getPackageHFCconfig", "getPackageDefaultInfo", "lobs", "", "getTravelerSelectorInputConfig", "Companion", "LOB", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class PackageConfig {

    @Deprecated
    public static final int FLIGHT_CHILD_MAX_AGE = 17;

    @Deprecated
    public static final int FLIGHT_CHILD_MIN_AGE = 2;

    @Deprecated
    public static final int HOTEL_CHILD_MAX_AGE = 17;

    @Deprecated
    public static final int HOTEL_CHILD_MIN_AGE = 0;

    @Deprecated
    public static final int INFANT_MAX_AGE = 1;

    @Deprecated
    public static final int INFANT_MIN_AGE = 0;

    @Deprecated
    public static final int MAX_GUESTS = 6;

    @Deprecated
    public static final int PACKAGES_MAX_ROOMS = 6;

    @Deprecated
    public static final int PACKAGE_CHILDREN_MAX_COUNT = 5;

    @Deprecated
    public static final int PACKAGE_CHILDREN_MIN_COUNT = 0;

    @Deprecated
    public static final int PACKAGE_INFANT_MAX_COUNT = 4;

    @Deprecated
    public static final int PACKAGE_INFANT_MIN_COUNT = 0;

    @Deprecated
    public static final int PACKAGE_MAX_ADULTS = 6;

    @Deprecated
    public static final int PACKAGE_MIN_ADULTS = 1;

    @Deprecated
    public static final int PACKAGE_YOUTH_AGE_LOWER_LIMIT = 12;

    @Deprecated
    public static final int PACKAGE_YOUTH_AGE_UPPER_LIMIT = 17;

    @NotNull
    private final ConfigUtils configUtils;

    @NotNull
    private final TravelerSelectorInputConfig packageFCconfig;

    @NotNull
    private final TravelerSelectionInfo packageFCdefaultInfo;

    @NotNull
    private final TravelerSelectorInputConfig packageHCconfig;

    @NotNull
    private final TravelerSelectionInfo packageHCdefaultInfo;

    @NotNull
    private final TravelerSelectorInputConfig packageHFCconfig;

    @NotNull
    private final TravelerSelectionInfo packageHFCdefaultInfo;

    @NotNull
    private final TravelerSelectorInputConfig packageHFconfig;

    @NotNull
    private final TravelerSelectionInfo packageHFdefaultInfo;

    @NotNull
    private final PointOfSaleSource pos;

    @NotNull
    private final HashSet<LOB> setFC;

    @NotNull
    private final HashSet<LOB> setHC;

    @NotNull
    private final HashSet<LOB> setHF;

    @NotNull
    private final HashSet<LOB> setHFC;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PackageConfig.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/utils/PackageConfig$Companion;", "", "<init>", "()V", "MAX_GUESTS", "", "PACKAGE_MIN_ADULTS", "PACKAGE_MAX_ADULTS", "PACKAGE_CHILDREN_MIN_COUNT", "PACKAGE_CHILDREN_MAX_COUNT", "PACKAGE_INFANT_MIN_COUNT", "PACKAGE_INFANT_MAX_COUNT", "PACKAGE_YOUTH_AGE_LOWER_LIMIT", "PACKAGE_YOUTH_AGE_UPPER_LIMIT", "FLIGHT_CHILD_MIN_AGE", "FLIGHT_CHILD_MAX_AGE", "INFANT_MIN_AGE", "INFANT_MAX_AGE", "PACKAGES_MAX_ROOMS", "HOTEL_CHILD_MIN_AGE", "HOTEL_CHILD_MAX_AGE", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PackageConfig.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/utils/PackageConfig$LOB;", "", "<init>", "(Ljava/lang/String;I)V", "HOTEL", BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, "CAR", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class LOB {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LOB[] $VALUES;
        public static final LOB HOTEL = new LOB("HOTEL", 0);
        public static final LOB FLIGHT = new LOB(BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, 1);
        public static final LOB CAR = new LOB("CAR", 2);

        private static final /* synthetic */ LOB[] $values() {
            return new LOB[]{HOTEL, FLIGHT, CAR};
        }

        static {
            LOB[] lobArr$values = $values();
            $VALUES = lobArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(lobArr$values);
        }

        private LOB(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<LOB> getEntries() {
            return $ENTRIES;
        }

        public static LOB valueOf(String str) {
            return (LOB) Enum.valueOf(LOB.class, str);
        }

        public static LOB[] values() {
            return (LOB[]) $VALUES.clone();
        }
    }

    public PackageConfig(@NotNull ConfigUtils configUtils, @NotNull PointOfSaleSource pos) {
        Intrinsics.checkNotNullParameter(configUtils, "configUtils");
        Intrinsics.checkNotNullParameter(pos, "pos");
        this.configUtils = configUtils;
        this.pos = pos;
        HashSet<LOB> hashSet = new HashSet<>();
        LOB lob = LOB.HOTEL;
        hashSet.add(lob);
        LOB lob2 = LOB.FLIGHT;
        hashSet.add(lob2);
        this.setHF = hashSet;
        HashSet<LOB> hashSet2 = new HashSet<>();
        hashSet2.add(lob);
        LOB lob3 = LOB.CAR;
        hashSet2.add(lob3);
        this.setHC = hashSet2;
        HashSet<LOB> hashSet3 = new HashSet<>();
        hashSet3.add(lob2);
        hashSet3.add(lob3);
        this.setFC = hashSet3;
        HashSet<LOB> hashSet4 = new HashSet<>();
        hashSet4.add(lob);
        hashSet4.add(lob2);
        hashSet4.add(lob3);
        this.setHFC = hashSet4;
        CloneUtils cloneUtils = CloneUtils.INSTANCE;
        this.packageHFdefaultInfo = (TravelerSelectionInfo) new C19427e().m53906l(new C19427e().m53917x(getPackageDefaultInfo(hashSet)), TravelerSelectionInfo.class);
        this.packageHCdefaultInfo = (TravelerSelectionInfo) new C19427e().m53906l(new C19427e().m53917x(getPackageDefaultInfo(hashSet2)), TravelerSelectionInfo.class);
        this.packageFCdefaultInfo = (TravelerSelectionInfo) new C19427e().m53906l(new C19427e().m53917x(getPackageDefaultInfo(hashSet3)), TravelerSelectionInfo.class);
        this.packageHFCdefaultInfo = (TravelerSelectionInfo) new C19427e().m53906l(new C19427e().m53917x(getPackageDefaultInfo(hashSet4)), TravelerSelectionInfo.class);
        this.packageHFconfig = getTravelerSelectorInputConfig(hashSet);
        this.packageHCconfig = getTravelerSelectorInputConfig(hashSet2);
        this.packageFCconfig = getTravelerSelectorInputConfig(hashSet3);
        this.packageHFCconfig = getTravelerSelectorInputConfig(hashSet4);
    }

    private final TravelerSelectionInfo getPackageDefaultInfo(Set<? extends LOB> lobs) {
        List listM123533t = C41063f.m123533t(new StepData(TravelerType.ADULT, 2, null, 4, null), new StepData(TravelerType.CHILD, 0, null, 4, null));
        if (lobs.contains(LOB.FLIGHT)) {
            listM123533t.add(new StepData(TravelerType.INFANT, 0, null, 4, null));
        }
        return new TravelerSelectionInfo(C41063f.m123533t(new Room(listM123533t)), false, false, 6, null);
    }

    private final TravelerSelectorInputConfig getTravelerSelectorInputConfig(Set<? extends LOB> lobs) {
        List listM123533t = C41063f.m123533t(this.configUtils.getAdultsConfig(1, 6));
        LOB lob = LOB.FLIGHT;
        if (lobs.contains(lob)) {
            listM123533t.add(this.configUtils.getChildrenConfig(C10001R.string.flight_children_age_label, 0, 5, 2, 17));
            listM123533t.add(this.configUtils.getInfantConfig(C10001R.string.flight_infants_age_label, 0, 4, 0, 1));
        } else {
            listM123533t.add(this.configUtils.getChildrenConfig(C10001R.string.hotel_children_age_label, 0, 5, 0, 17));
        }
        return new TravelerSelectorInputConfig(listM123533t, new TravelerSelectorValidations(lobs.contains(LOB.HOTEL) ? 6 : 1, 6, 12, 17), lobs.contains(lob) ? this.pos.getPointOfSale().getAirLineAgeRules() : null, null, null, false, 56, null);
    }

    @NotNull
    public final TravelerSelectorInputConfig getPackageFCconfig() {
        return this.packageFCconfig;
    }

    @NotNull
    public final TravelerSelectionInfo getPackageFCdefaultInfo() {
        return this.packageFCdefaultInfo;
    }

    @NotNull
    public final TravelerSelectorInputConfig getPackageHCconfig() {
        return this.packageHCconfig;
    }

    @NotNull
    public final TravelerSelectionInfo getPackageHCdefaultInfo() {
        return this.packageHCdefaultInfo;
    }

    @NotNull
    public final TravelerSelectorInputConfig getPackageHFCconfig() {
        return this.packageHFCconfig;
    }

    @NotNull
    public final TravelerSelectionInfo getPackageHFCdefaultInfo() {
        return this.packageHFCdefaultInfo;
    }

    @NotNull
    public final TravelerSelectorInputConfig getPackageHFconfig() {
        return this.packageHFconfig;
    }

    @NotNull
    public final TravelerSelectionInfo getPackageHFdefaultInfo() {
        return this.packageHFdefaultInfo;
    }
}
