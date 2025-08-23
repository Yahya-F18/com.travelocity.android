package com.expedia.legacy.tracking;

import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.packages.data.PackagesConstants;
import com.p063eg.clickstream.Tracker;
import hd1.Event;
import hd1.Experience;
import hd1.Typeahead;
import hd1.TypeaheadBlurred;
import id1.TypeaheadFocused;
import jd1.Destination;
import jd1.TypeaheadSuggestionSelected;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSearchClickStreamTracking.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/legacy/tracking/PackageSearchClickStreamTrackingImpl;", "Lcom/expedia/legacy/tracking/PackageSearchClickStreamTracking;", "clickStreamTracker", "Lcom/eg/clickstream/Tracker;", "<init>", "(Lcom/eg/clickstream/Tracker;)V", "trackPackageSearchFormInteractionTypeahead", "", "packageType", "Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "field", "", "dest", "trackPackageSearchFormFocusedTypeahead", "trackPackageSearchFormBlurredTypeahead", "providePageName", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PackageSearchClickStreamTrackingImpl implements PackageSearchClickStreamTracking {
    public static final int $stable = 8;

    @NotNull
    private Tracker clickStreamTracker;

    /* compiled from: PackageSearchClickStreamTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PackageSearchParams.PackageType.values().length];
            try {
                iArr[PackageSearchParams.PackageType.FLIGHT_HOTEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PackageSearchParams.PackageType.FLIGHT_CAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PackageSearchParams.PackageType.HOTEL_CAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PackageSearchParams.PackageType.FLIGHT_HOTEL_CAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PackageSearchClickStreamTrackingImpl(@NotNull Tracker clickStreamTracker) {
        Intrinsics.checkNotNullParameter(clickStreamTracker, "clickStreamTracker");
        this.clickStreamTracker = clickStreamTracker;
    }

    private final String providePageName(PackageSearchParams.PackageType packageType) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[packageType.ordinal()];
        if (i14 == 1) {
            return PackagesConstants.PACKAGES_FH_SEARCH;
        }
        if (i14 == 2) {
            return PackagesConstants.PACKAGES_FC_SEARCH;
        }
        if (i14 == 3) {
            return PackagesConstants.PACKAGES_HC_SEARCH;
        }
        if (i14 == 4) {
            return PackagesConstants.PACKAGES_FHC_SEARCH;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.expedia.legacy.tracking.PackageSearchClickStreamTracking
    public void trackPackageSearchFormBlurredTypeahead(@NotNull PackageSearchParams.PackageType packageType, @NotNull String field) {
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        Intrinsics.checkNotNullParameter(field, "field");
        String strProvidePageName = providePageName(packageType);
        Tracker.DefaultImpls.track$default(this.clickStreamTracker, new TypeaheadBlurred(new Event(null, null, null, null, null, 31, null), new Experience(strProvidePageName), null, new Typeahead(field)), null, 2, null);
    }

    @Override // com.expedia.legacy.tracking.PackageSearchClickStreamTracking
    public void trackPackageSearchFormFocusedTypeahead(@NotNull PackageSearchParams.PackageType packageType, @NotNull String field) {
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        Intrinsics.checkNotNullParameter(field, "field");
        String strProvidePageName = providePageName(packageType);
        Tracker.DefaultImpls.track$default(this.clickStreamTracker, new TypeaheadFocused(new id1.Event(null, null, null, null, null, 31, null), new id1.Experience(strProvidePageName), null, new id1.Typeahead(field)), null, 2, null);
    }

    @Override // com.expedia.legacy.tracking.PackageSearchClickStreamTracking
    public void trackPackageSearchFormInteractionTypeahead(@NotNull PackageSearchParams.PackageType packageType, @NotNull String field, @NotNull String dest) {
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(dest, "dest");
        String strProvidePageName = providePageName(packageType);
        jd1.Event event = new jd1.Event(null, null, null, null, null, 31, null);
        jd1.Experience experience = new jd1.Experience(strProvidePageName);
        jd1.Typeahead typeahead = new jd1.Typeahead(field);
        Tracker.DefaultImpls.track$default(this.clickStreamTracker, new TypeaheadSuggestionSelected(event, experience, new Destination(dest), typeahead), null, 2, null);
    }
}
