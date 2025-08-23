package j10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import q10.SearchFormClientSideAnalyticsFragment;

/* compiled from: EGDSOpenDatePickerActionFragment.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\n\u001fB!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ0\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001e¨\u0006 "}, m122960d2 = {"Lj10/q;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lj10/q$a;", "analytics", "Lj10/q$b;", "datePicker", "<init>", "(Ljava/lang/String;Lj10/q$a;Lj10/q$b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lj10/q$a;Lj10/q$b;)Lj10/q;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lj10/q$a;", "()Lj10/q$a;", PhoneLaunchActivity.TAG, "Lj10/q$b;", "()Lj10/q$b;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j10.q, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EGDSOpenDatePickerActionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final DatePicker datePicker;

    /* compiled from: EGDSOpenDatePickerActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lj10/q$a;", "", "", "__typename", "Lq10/u1;", "searchFormClientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Lq10/u1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lq10/u1;", "()Lq10/u1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j10.q$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;

        public Analytics(@NotNull String __typename, @NotNull SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchFormClientSideAnalyticsFragment, "searchFormClientSideAnalyticsFragment");
            this.__typename = __typename;
            this.searchFormClientSideAnalyticsFragment = searchFormClientSideAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchFormClientSideAnalyticsFragment getSearchFormClientSideAnalyticsFragment() {
            return this.searchFormClientSideAnalyticsFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.searchFormClientSideAnalyticsFragment, analytics.searchFormClientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchFormClientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", searchFormClientSideAnalyticsFragment=" + this.searchFormClientSideAnalyticsFragment + ")";
        }
    }

    /* compiled from: EGDSOpenDatePickerActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ2\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lj10/q$b;", "", "", "__typename", "Lj10/a;", "eGDSDateRangePickerFragment", "Lj10/u;", "eGDSSingleDatePickerFragment", "<init>", "(Ljava/lang/String;Lj10/a;Lj10/u;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lj10/a;Lj10/u;)Lj10/q$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "b", "Lj10/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lj10/a;", "Lj10/u;", "d", "()Lj10/u;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j10.q$b, reason: from toString */
    public static final /* data */ class DatePicker {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSDateRangePickerFragment eGDSDateRangePickerFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment;

        public DatePicker(@NotNull String __typename, EGDSDateRangePickerFragment eGDSDateRangePickerFragment, EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSDateRangePickerFragment = eGDSDateRangePickerFragment;
            this.eGDSSingleDatePickerFragment = eGDSSingleDatePickerFragment;
        }

        /* renamed from: b */
        public static /* synthetic */ DatePicker m107548b(DatePicker datePicker, String str, EGDSDateRangePickerFragment eGDSDateRangePickerFragment, EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = datePicker.__typename;
            }
            if ((i14 & 2) != 0) {
                eGDSDateRangePickerFragment = datePicker.eGDSDateRangePickerFragment;
            }
            if ((i14 & 4) != 0) {
                eGDSSingleDatePickerFragment = datePicker.eGDSSingleDatePickerFragment;
            }
            return datePicker.m107549a(str, eGDSDateRangePickerFragment, eGDSSingleDatePickerFragment);
        }

        @NotNull
        /* renamed from: a */
        public final DatePicker m107549a(@NotNull String __typename, EGDSDateRangePickerFragment eGDSDateRangePickerFragment, EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new DatePicker(__typename, eGDSDateRangePickerFragment, eGDSSingleDatePickerFragment);
        }

        /* renamed from: c, reason: from getter */
        public final EGDSDateRangePickerFragment getEGDSDateRangePickerFragment() {
            return this.eGDSDateRangePickerFragment;
        }

        /* renamed from: d, reason: from getter */
        public final EGDSSingleDatePickerFragment getEGDSSingleDatePickerFragment() {
            return this.eGDSSingleDatePickerFragment;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DatePicker)) {
                return false;
            }
            DatePicker datePicker = (DatePicker) other;
            return Intrinsics.m123810e(this.__typename, datePicker.__typename) && Intrinsics.m123810e(this.eGDSDateRangePickerFragment, datePicker.eGDSDateRangePickerFragment) && Intrinsics.m123810e(this.eGDSSingleDatePickerFragment, datePicker.eGDSSingleDatePickerFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSDateRangePickerFragment eGDSDateRangePickerFragment = this.eGDSDateRangePickerFragment;
            int iHashCode2 = (iHashCode + (eGDSDateRangePickerFragment == null ? 0 : eGDSDateRangePickerFragment.hashCode())) * 31;
            EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment = this.eGDSSingleDatePickerFragment;
            return iHashCode2 + (eGDSSingleDatePickerFragment != null ? eGDSSingleDatePickerFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DatePicker(__typename=" + this.__typename + ", eGDSDateRangePickerFragment=" + this.eGDSDateRangePickerFragment + ", eGDSSingleDatePickerFragment=" + this.eGDSSingleDatePickerFragment + ")";
        }
    }

    public EGDSOpenDatePickerActionFragment(String str, @NotNull Analytics analytics, @NotNull DatePicker datePicker) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(datePicker, "datePicker");
        this.accessibility = str;
        this.analytics = analytics;
        this.datePicker = datePicker;
    }

    /* renamed from: b */
    public static /* synthetic */ EGDSOpenDatePickerActionFragment m107541b(EGDSOpenDatePickerActionFragment eGDSOpenDatePickerActionFragment, String str, Analytics analytics, DatePicker datePicker, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = eGDSOpenDatePickerActionFragment.accessibility;
        }
        if ((i14 & 2) != 0) {
            analytics = eGDSOpenDatePickerActionFragment.analytics;
        }
        if ((i14 & 4) != 0) {
            datePicker = eGDSOpenDatePickerActionFragment.datePicker;
        }
        return eGDSOpenDatePickerActionFragment.m107542a(str, analytics, datePicker);
    }

    @NotNull
    /* renamed from: a */
    public final EGDSOpenDatePickerActionFragment m107542a(String accessibility, @NotNull Analytics analytics, @NotNull DatePicker datePicker) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(datePicker, "datePicker");
        return new EGDSOpenDatePickerActionFragment(accessibility, analytics, datePicker);
    }

    /* renamed from: c, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final DatePicker getDatePicker() {
        return this.datePicker;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSOpenDatePickerActionFragment)) {
            return false;
        }
        EGDSOpenDatePickerActionFragment eGDSOpenDatePickerActionFragment = (EGDSOpenDatePickerActionFragment) other;
        return Intrinsics.m123810e(this.accessibility, eGDSOpenDatePickerActionFragment.accessibility) && Intrinsics.m123810e(this.analytics, eGDSOpenDatePickerActionFragment.analytics) && Intrinsics.m123810e(this.datePicker, eGDSOpenDatePickerActionFragment.datePicker);
    }

    public int hashCode() {
        String str = this.accessibility;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.analytics.hashCode()) * 31) + this.datePicker.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSOpenDatePickerActionFragment(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", datePicker=" + this.datePicker + ")";
    }
}
