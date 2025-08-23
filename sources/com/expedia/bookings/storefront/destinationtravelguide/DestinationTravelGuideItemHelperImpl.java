package com.expedia.bookings.storefront.destinationtravelguide;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BrandNameProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationTravelGuideItemHelper.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\f\rB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/storefront/destinationtravelguide/DestinationTravelGuideItemHelperImpl;", "Lcom/expedia/bookings/storefront/destinationtravelguide/DestinationTravelGuideItemHelper;", "brandNameProvider", "Lcom/expedia/bookings/utils/BrandNameProvider;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/utils/BrandNameProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "showDestinationTravelGuideItem", "", "isSupportedBrand", "isAbTestSwitchedOn", "SupportedBrands", "AbTests", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DestinationTravelGuideItemHelperImpl implements DestinationTravelGuideItemHelper {
    public static final int $stable = 8;

    @NotNull
    private final BrandNameProvider brandNameProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DestinationTravelGuideItemHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/storefront/destinationtravelguide/DestinationTravelGuideItemHelperImpl$AbTests;", "", "brands", "", "Lcom/expedia/bookings/storefront/destinationtravelguide/DestinationTravelGuideItemHelperImpl$SupportedBrands;", "abTest", "Lcom/expedia/bookings/data/tnl/TnLMVTValue;", "<init>", "(Ljava/lang/String;ILjava/util/List;Lcom/expedia/bookings/data/tnl/TnLMVTValue;)V", "getBrands", "()Ljava/util/List;", "getAbTest", "()Lcom/expedia/bookings/data/tnl/TnLMVTValue;", "EXPEDIA_HOME_SCREEN_TRAVEL_GUIDE_ENTRY_POINT", "SHARED_UI_TRAVEL_GUIDE_ARRANGEMENT_HCOM", "VRBO_TRAVEL_GUIDES_AND_GALLERY", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class AbTests {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AbTests[] $VALUES;
        public static final AbTests EXPEDIA_HOME_SCREEN_TRAVEL_GUIDE_ENTRY_POINT = new AbTests("EXPEDIA_HOME_SCREEN_TRAVEL_GUIDE_ENTRY_POINT", 0, C41062e.m123518e(SupportedBrands.EXPEDIA), TnLMVTValue.SHARED_UI_HOME_SCREEN_TRAVEL_GUIDE_ENTRY_POINT);
        public static final AbTests SHARED_UI_TRAVEL_GUIDE_ARRANGEMENT_HCOM = new AbTests("SHARED_UI_TRAVEL_GUIDE_ARRANGEMENT_HCOM", 1, C41062e.m123518e(SupportedBrands.HCOM), TnLMVTValue.SHARED_UI_TRAVEL_GUIDE_ARRANGEMENT_HCOM);
        public static final AbTests VRBO_TRAVEL_GUIDES_AND_GALLERY = new AbTests("VRBO_TRAVEL_GUIDES_AND_GALLERY", 2, C41062e.m123518e(SupportedBrands.VRBO), TnLMVTValue.NATIVE_TRAVEL_GUIDES_GALLERY_VRBO);

        @NotNull
        private final TnLMVTValue abTest;

        @NotNull
        private final List<SupportedBrands> brands;

        private static final /* synthetic */ AbTests[] $values() {
            return new AbTests[]{EXPEDIA_HOME_SCREEN_TRAVEL_GUIDE_ENTRY_POINT, SHARED_UI_TRAVEL_GUIDE_ARRANGEMENT_HCOM, VRBO_TRAVEL_GUIDES_AND_GALLERY};
        }

        static {
            AbTests[] abTestsArr$values = $values();
            $VALUES = abTestsArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(abTestsArr$values);
        }

        private AbTests(String str, int i14, List list, TnLMVTValue tnLMVTValue) {
            this.brands = list;
            this.abTest = tnLMVTValue;
        }

        @NotNull
        public static EnumEntries<AbTests> getEntries() {
            return $ENTRIES;
        }

        public static AbTests valueOf(String str) {
            return (AbTests) Enum.valueOf(AbTests.class, str);
        }

        public static AbTests[] values() {
            return (AbTests[]) $VALUES.clone();
        }

        @NotNull
        public final TnLMVTValue getAbTest() {
            return this.abTest;
        }

        @NotNull
        public final List<SupportedBrands> getBrands() {
            return this.brands;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DestinationTravelGuideItemHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/storefront/destinationtravelguide/DestinationTravelGuideItemHelperImpl$SupportedBrands;", "", "brandName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getBrandName", "()Ljava/lang/String;", "EXPEDIA", "HCOM", "VRBO", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SupportedBrands {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SupportedBrands[] $VALUES;
        public static final SupportedBrands EXPEDIA = new SupportedBrands("EXPEDIA", 0, "expedia");
        public static final SupportedBrands HCOM = new SupportedBrands("HCOM", 1, "hcom");
        public static final SupportedBrands VRBO = new SupportedBrands("VRBO", 2, "vrbo");

        @NotNull
        private final String brandName;

        private static final /* synthetic */ SupportedBrands[] $values() {
            return new SupportedBrands[]{EXPEDIA, HCOM, VRBO};
        }

        static {
            SupportedBrands[] supportedBrandsArr$values = $values();
            $VALUES = supportedBrandsArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(supportedBrandsArr$values);
        }

        private SupportedBrands(String str, int i14, String str2) {
            this.brandName = str2;
        }

        @NotNull
        public static EnumEntries<SupportedBrands> getEntries() {
            return $ENTRIES;
        }

        public static SupportedBrands valueOf(String str) {
            return (SupportedBrands) Enum.valueOf(SupportedBrands.class, str);
        }

        public static SupportedBrands[] values() {
            return (SupportedBrands[]) $VALUES.clone();
        }

        @NotNull
        public final String getBrandName() {
            return this.brandName;
        }
    }

    public DestinationTravelGuideItemHelperImpl(@NotNull BrandNameProvider brandNameProvider, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.brandNameProvider = brandNameProvider;
        this.tnLEvaluator = tnLEvaluator;
    }

    private final boolean isAbTestSwitchedOn() {
        AbTests abTests;
        String brandConfigFlavor = this.brandNameProvider.getBrandConfigFlavor();
        AbTests[] abTestsArrValues = AbTests.values();
        int length = abTestsArrValues.length;
        int i14 = 0;
        while (true) {
            if (i14 >= length) {
                abTests = null;
                break;
            }
            abTests = abTestsArrValues[i14];
            List<SupportedBrands> brands = abTests.getBrands();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(brands, 10));
            Iterator<T> it = brands.iterator();
            while (it.hasNext()) {
                arrayList.add(((SupportedBrands) it.next()).getBrandName());
            }
            if (arrayList.contains(brandConfigFlavor)) {
                break;
            }
            i14++;
        }
        return abTests != null && this.tnLEvaluator.getEvaluationData(abTests.getAbTest(), true).getBucketValue() > 0;
    }

    private final boolean isSupportedBrand() {
        String brandConfigFlavor = this.brandNameProvider.getBrandConfigFlavor();
        SupportedBrands[] supportedBrandsArrValues = SupportedBrands.values();
        ArrayList arrayList = new ArrayList(supportedBrandsArrValues.length);
        for (SupportedBrands supportedBrands : supportedBrandsArrValues) {
            arrayList.add(supportedBrands.getBrandName());
        }
        return arrayList.contains(brandConfigFlavor);
    }

    @Override // com.expedia.bookings.storefront.destinationtravelguide.DestinationTravelGuideItemHelper
    public boolean showDestinationTravelGuideItem() {
        return isSupportedBrand() && isAbTestSwitchedOn();
    }
}
