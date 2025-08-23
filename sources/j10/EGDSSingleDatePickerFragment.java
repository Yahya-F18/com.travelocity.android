package j10;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.am0;
import org.jetbrains.annotations.NotNull;
import q10.SearchFormClientSideAnalyticsFragment;

/* compiled from: EGDSSingleDatePickerFragment.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001:\u0007\u001eL+),-0B\u0099\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJÀ\u0001\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010!R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b)\u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b,\u0010/R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010*\u001a\u0004\b-\u0010!R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b0\u00103R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b1\u00106R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b7\u0010*\u001a\u0004\b4\u0010!R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b7\u0010:R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b8\u0010=R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b;\u0010@R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bA\u0010*\u001a\u0004\b>\u0010!R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bA\u0010DR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bB\u0010GR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bE\u0010JR\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bK\u0010*\u001a\u0004\bH\u0010!¨\u0006M"}, m122960d2 = {"Lj10/u;", "Lma/m0;", "", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "clearButtonText", "Lj10/u$a;", "clearDatesButtonAnalytics", "dateFormat", "", "Lj10/u$b;", "datePickerContent", "Lmd0/am0;", "firstDayOfWeek", "footerText", "Lj10/u$c;", "selectedStartDate", "", "showClearDatesButton", "Lj10/u$d;", "startDateButtonAnalytics", "startDatePlaceholderText", "Lj10/u$e;", "submitButtonAnalytics", "Lj10/u$f;", "validDaysLowerBoundInclusive", "Lj10/u$g;", "validDaysUpperBoundInclusive", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lj10/u$a;Ljava/lang/String;Ljava/util/List;Lmd0/am0;Ljava/lang/String;Lj10/u$c;Ljava/lang/Boolean;Lj10/u$d;Ljava/lang/String;Lj10/u$e;Lj10/u$f;Lj10/u$g;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lj10/u$a;Ljava/lang/String;Ljava/util/List;Lmd0/am0;Ljava/lang/String;Lj10/u$c;Ljava/lang/Boolean;Lj10/u$d;Ljava/lang/String;Lj10/u$e;Lj10/u$f;Lj10/u$g;Ljava/lang/String;)Lj10/u;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "Lj10/u$a;", "()Lj10/u$a;", "g", "h", "Ljava/util/List;", "()Ljava/util/List;", "i", "Lmd0/am0;", "()Lmd0/am0;", "j", "k", "Lj10/u$c;", "()Lj10/u$c;", "l", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "m", "Lj10/u$d;", "()Lj10/u$d;", "n", "o", "Lj10/u$e;", "()Lj10/u$e;", "p", "Lj10/u$f;", "()Lj10/u$f;", "q", "Lj10/u$g;", "()Lj10/u$g;", "r", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j10.u, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EGDSSingleDatePickerFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String buttonText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String clearButtonText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ClearDatesButtonAnalytics clearDatesButtonAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dateFormat;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<DatePickerContent> datePickerContent;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final am0 firstDayOfWeek;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String footerText;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final SelectedStartDate selectedStartDate;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Boolean showClearDatesButton;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final StartDateButtonAnalytics startDateButtonAnalytics;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String startDatePlaceholderText;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final SubmitButtonAnalytics submitButtonAnalytics;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final ValidDaysLowerBoundInclusive validDaysLowerBoundInclusive;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: EGDSSingleDatePickerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lj10/u$a;", "", "", "__typename", "Lq10/u1;", "searchFormClientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Lq10/u1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lq10/u1;", "()Lq10/u1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j10.u$a, reason: from toString */
    public static final /* data */ class ClearDatesButtonAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;

        public ClearDatesButtonAnalytics(@NotNull String __typename, @NotNull SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment) {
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
            if (!(other instanceof ClearDatesButtonAnalytics)) {
                return false;
            }
            ClearDatesButtonAnalytics clearDatesButtonAnalytics = (ClearDatesButtonAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clearDatesButtonAnalytics.__typename) && Intrinsics.m123810e(this.searchFormClientSideAnalyticsFragment, clearDatesButtonAnalytics.searchFormClientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchFormClientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClearDatesButtonAnalytics(__typename=" + this.__typename + ", searchFormClientSideAnalyticsFragment=" + this.searchFormClientSideAnalyticsFragment + ")";
        }
    }

    /* compiled from: EGDSSingleDatePickerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lj10/u$b;", "", "", "__typename", "Lj10/d0;", "egdsDatePickerContent", "<init>", "(Ljava/lang/String;Lj10/d0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lj10/d0;", "()Lj10/d0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j10.u$b, reason: from toString */
    public static final /* data */ class DatePickerContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsDatePickerContent egdsDatePickerContent;

        public DatePickerContent(@NotNull String __typename, @NotNull EgdsDatePickerContent egdsDatePickerContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsDatePickerContent, "egdsDatePickerContent");
            this.__typename = __typename;
            this.egdsDatePickerContent = egdsDatePickerContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsDatePickerContent getEgdsDatePickerContent() {
            return this.egdsDatePickerContent;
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
            if (!(other instanceof DatePickerContent)) {
                return false;
            }
            DatePickerContent datePickerContent = (DatePickerContent) other;
            return Intrinsics.m123810e(this.__typename, datePickerContent.__typename) && Intrinsics.m123810e(this.egdsDatePickerContent, datePickerContent.egdsDatePickerContent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsDatePickerContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "DatePickerContent(__typename=" + this.__typename + ", egdsDatePickerContent=" + this.egdsDatePickerContent + ")";
        }
    }

    /* compiled from: EGDSSingleDatePickerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lj10/u$c;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lke/z;)Lj10/u$c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lke/z;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lke/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j10.u$c, reason: from toString */
    public static final /* data */ class SelectedStartDate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public SelectedStartDate(@NotNull String __typename, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(date, "date");
            this.__typename = __typename;
            this.date = date;
        }

        /* renamed from: b */
        public static /* synthetic */ SelectedStartDate m107580b(SelectedStartDate selectedStartDate, String str, Date date, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = selectedStartDate.__typename;
            }
            if ((i14 & 2) != 0) {
                date = selectedStartDate.date;
            }
            return selectedStartDate.m107581a(str, date);
        }

        @NotNull
        /* renamed from: a */
        public final SelectedStartDate m107581a(@NotNull String __typename, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(date, "date");
            return new SelectedStartDate(__typename, date);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Date getDate() {
            return this.date;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SelectedStartDate)) {
                return false;
            }
            SelectedStartDate selectedStartDate = (SelectedStartDate) other;
            return Intrinsics.m123810e(this.__typename, selectedStartDate.__typename) && Intrinsics.m123810e(this.date, selectedStartDate.date);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectedStartDate(__typename=" + this.__typename + ", date=" + this.date + ")";
        }
    }

    /* compiled from: EGDSSingleDatePickerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lj10/u$d;", "", "", "__typename", "Lq10/u1;", "searchFormClientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Lq10/u1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lq10/u1;", "()Lq10/u1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j10.u$d, reason: from toString */
    public static final /* data */ class StartDateButtonAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;

        public StartDateButtonAnalytics(@NotNull String __typename, @NotNull SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment) {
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
            if (!(other instanceof StartDateButtonAnalytics)) {
                return false;
            }
            StartDateButtonAnalytics startDateButtonAnalytics = (StartDateButtonAnalytics) other;
            return Intrinsics.m123810e(this.__typename, startDateButtonAnalytics.__typename) && Intrinsics.m123810e(this.searchFormClientSideAnalyticsFragment, startDateButtonAnalytics.searchFormClientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchFormClientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "StartDateButtonAnalytics(__typename=" + this.__typename + ", searchFormClientSideAnalyticsFragment=" + this.searchFormClientSideAnalyticsFragment + ")";
        }
    }

    /* compiled from: EGDSSingleDatePickerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lj10/u$e;", "", "", "__typename", "Lq10/u1;", "searchFormClientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Lq10/u1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lq10/u1;", "()Lq10/u1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j10.u$e, reason: from toString */
    public static final /* data */ class SubmitButtonAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;

        public SubmitButtonAnalytics(@NotNull String __typename, @NotNull SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment) {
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
            if (!(other instanceof SubmitButtonAnalytics)) {
                return false;
            }
            SubmitButtonAnalytics submitButtonAnalytics = (SubmitButtonAnalytics) other;
            return Intrinsics.m123810e(this.__typename, submitButtonAnalytics.__typename) && Intrinsics.m123810e(this.searchFormClientSideAnalyticsFragment, submitButtonAnalytics.searchFormClientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchFormClientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubmitButtonAnalytics(__typename=" + this.__typename + ", searchFormClientSideAnalyticsFragment=" + this.searchFormClientSideAnalyticsFragment + ")";
        }
    }

    /* compiled from: EGDSSingleDatePickerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lj10/u$f;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j10.u$f, reason: from toString */
    public static final /* data */ class ValidDaysLowerBoundInclusive {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public ValidDaysLowerBoundInclusive(@NotNull String __typename, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(date, "date");
            this.__typename = __typename;
            this.date = date;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Date getDate() {
            return this.date;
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
            if (!(other instanceof ValidDaysLowerBoundInclusive)) {
                return false;
            }
            ValidDaysLowerBoundInclusive validDaysLowerBoundInclusive = (ValidDaysLowerBoundInclusive) other;
            return Intrinsics.m123810e(this.__typename, validDaysLowerBoundInclusive.__typename) && Intrinsics.m123810e(this.date, validDaysLowerBoundInclusive.date);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "ValidDaysLowerBoundInclusive(__typename=" + this.__typename + ", date=" + this.date + ")";
        }
    }

    /* compiled from: EGDSSingleDatePickerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lj10/u$g;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j10.u$g, reason: from toString */
    public static final /* data */ class ValidDaysUpperBoundInclusive {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public ValidDaysUpperBoundInclusive(@NotNull String __typename, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(date, "date");
            this.__typename = __typename;
            this.date = date;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Date getDate() {
            return this.date;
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
            if (!(other instanceof ValidDaysUpperBoundInclusive)) {
                return false;
            }
            ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive = (ValidDaysUpperBoundInclusive) other;
            return Intrinsics.m123810e(this.__typename, validDaysUpperBoundInclusive.__typename) && Intrinsics.m123810e(this.date, validDaysUpperBoundInclusive.date);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "ValidDaysUpperBoundInclusive(__typename=" + this.__typename + ", date=" + this.date + ")";
        }
    }

    public EGDSSingleDatePickerFragment(@NotNull String buttonText, String str, ClearDatesButtonAnalytics clearDatesButtonAnalytics, @NotNull String dateFormat, List<DatePickerContent> list, @NotNull am0 firstDayOfWeek, String str2, SelectedStartDate selectedStartDate, Boolean bool, StartDateButtonAnalytics startDateButtonAnalytics, @NotNull String startDatePlaceholderText, SubmitButtonAnalytics submitButtonAnalytics, ValidDaysLowerBoundInclusive validDaysLowerBoundInclusive, ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        Intrinsics.checkNotNullParameter(firstDayOfWeek, "firstDayOfWeek");
        Intrinsics.checkNotNullParameter(startDatePlaceholderText, "startDatePlaceholderText");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.buttonText = buttonText;
        this.clearButtonText = str;
        this.clearDatesButtonAnalytics = clearDatesButtonAnalytics;
        this.dateFormat = dateFormat;
        this.datePickerContent = list;
        this.firstDayOfWeek = firstDayOfWeek;
        this.footerText = str2;
        this.selectedStartDate = selectedStartDate;
        this.showClearDatesButton = bool;
        this.startDateButtonAnalytics = startDateButtonAnalytics;
        this.startDatePlaceholderText = startDatePlaceholderText;
        this.submitButtonAnalytics = submitButtonAnalytics;
        this.validDaysLowerBoundInclusive = validDaysLowerBoundInclusive;
        this.validDaysUpperBoundInclusive = validDaysUpperBoundInclusive;
        this.__typename = __typename;
    }

    @NotNull
    /* renamed from: a */
    public final EGDSSingleDatePickerFragment m107560a(@NotNull String buttonText, String clearButtonText, ClearDatesButtonAnalytics clearDatesButtonAnalytics, @NotNull String dateFormat, List<DatePickerContent> datePickerContent, @NotNull am0 firstDayOfWeek, String footerText, SelectedStartDate selectedStartDate, Boolean showClearDatesButton, StartDateButtonAnalytics startDateButtonAnalytics, @NotNull String startDatePlaceholderText, SubmitButtonAnalytics submitButtonAnalytics, ValidDaysLowerBoundInclusive validDaysLowerBoundInclusive, ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        Intrinsics.checkNotNullParameter(firstDayOfWeek, "firstDayOfWeek");
        Intrinsics.checkNotNullParameter(startDatePlaceholderText, "startDatePlaceholderText");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        return new EGDSSingleDatePickerFragment(buttonText, clearButtonText, clearDatesButtonAnalytics, dateFormat, datePickerContent, firstDayOfWeek, footerText, selectedStartDate, showClearDatesButton, startDateButtonAnalytics, startDatePlaceholderText, submitButtonAnalytics, validDaysLowerBoundInclusive, validDaysUpperBoundInclusive, __typename);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* renamed from: d, reason: from getter */
    public final String getClearButtonText() {
        return this.clearButtonText;
    }

    /* renamed from: e, reason: from getter */
    public final ClearDatesButtonAnalytics getClearDatesButtonAnalytics() {
        return this.clearDatesButtonAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSSingleDatePickerFragment)) {
            return false;
        }
        EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment = (EGDSSingleDatePickerFragment) other;
        return Intrinsics.m123810e(this.buttonText, eGDSSingleDatePickerFragment.buttonText) && Intrinsics.m123810e(this.clearButtonText, eGDSSingleDatePickerFragment.clearButtonText) && Intrinsics.m123810e(this.clearDatesButtonAnalytics, eGDSSingleDatePickerFragment.clearDatesButtonAnalytics) && Intrinsics.m123810e(this.dateFormat, eGDSSingleDatePickerFragment.dateFormat) && Intrinsics.m123810e(this.datePickerContent, eGDSSingleDatePickerFragment.datePickerContent) && this.firstDayOfWeek == eGDSSingleDatePickerFragment.firstDayOfWeek && Intrinsics.m123810e(this.footerText, eGDSSingleDatePickerFragment.footerText) && Intrinsics.m123810e(this.selectedStartDate, eGDSSingleDatePickerFragment.selectedStartDate) && Intrinsics.m123810e(this.showClearDatesButton, eGDSSingleDatePickerFragment.showClearDatesButton) && Intrinsics.m123810e(this.startDateButtonAnalytics, eGDSSingleDatePickerFragment.startDateButtonAnalytics) && Intrinsics.m123810e(this.startDatePlaceholderText, eGDSSingleDatePickerFragment.startDatePlaceholderText) && Intrinsics.m123810e(this.submitButtonAnalytics, eGDSSingleDatePickerFragment.submitButtonAnalytics) && Intrinsics.m123810e(this.validDaysLowerBoundInclusive, eGDSSingleDatePickerFragment.validDaysLowerBoundInclusive) && Intrinsics.m123810e(this.validDaysUpperBoundInclusive, eGDSSingleDatePickerFragment.validDaysUpperBoundInclusive) && Intrinsics.m123810e(this.__typename, eGDSSingleDatePickerFragment.__typename);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getDateFormat() {
        return this.dateFormat;
    }

    /* renamed from: g */
    public final List<DatePickerContent> m107565g() {
        return this.datePickerContent;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final am0 getFirstDayOfWeek() {
        return this.firstDayOfWeek;
    }

    public int hashCode() {
        int iHashCode = this.buttonText.hashCode() * 31;
        String str = this.clearButtonText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ClearDatesButtonAnalytics clearDatesButtonAnalytics = this.clearDatesButtonAnalytics;
        int iHashCode3 = (((iHashCode2 + (clearDatesButtonAnalytics == null ? 0 : clearDatesButtonAnalytics.hashCode())) * 31) + this.dateFormat.hashCode()) * 31;
        List<DatePickerContent> list = this.datePickerContent;
        int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.firstDayOfWeek.hashCode()) * 31;
        String str2 = this.footerText;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SelectedStartDate selectedStartDate = this.selectedStartDate;
        int iHashCode6 = (iHashCode5 + (selectedStartDate == null ? 0 : selectedStartDate.hashCode())) * 31;
        Boolean bool = this.showClearDatesButton;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        StartDateButtonAnalytics startDateButtonAnalytics = this.startDateButtonAnalytics;
        int iHashCode8 = (((iHashCode7 + (startDateButtonAnalytics == null ? 0 : startDateButtonAnalytics.hashCode())) * 31) + this.startDatePlaceholderText.hashCode()) * 31;
        SubmitButtonAnalytics submitButtonAnalytics = this.submitButtonAnalytics;
        int iHashCode9 = (iHashCode8 + (submitButtonAnalytics == null ? 0 : submitButtonAnalytics.hashCode())) * 31;
        ValidDaysLowerBoundInclusive validDaysLowerBoundInclusive = this.validDaysLowerBoundInclusive;
        int iHashCode10 = (iHashCode9 + (validDaysLowerBoundInclusive == null ? 0 : validDaysLowerBoundInclusive.hashCode())) * 31;
        ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive = this.validDaysUpperBoundInclusive;
        return ((iHashCode10 + (validDaysUpperBoundInclusive != null ? validDaysUpperBoundInclusive.hashCode() : 0)) * 31) + this.__typename.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final String getFooterText() {
        return this.footerText;
    }

    /* renamed from: j, reason: from getter */
    public final SelectedStartDate getSelectedStartDate() {
        return this.selectedStartDate;
    }

    /* renamed from: k, reason: from getter */
    public final Boolean getShowClearDatesButton() {
        return this.showClearDatesButton;
    }

    /* renamed from: l, reason: from getter */
    public final StartDateButtonAnalytics getStartDateButtonAnalytics() {
        return this.startDateButtonAnalytics;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String getStartDatePlaceholderText() {
        return this.startDatePlaceholderText;
    }

    /* renamed from: n, reason: from getter */
    public final SubmitButtonAnalytics getSubmitButtonAnalytics() {
        return this.submitButtonAnalytics;
    }

    /* renamed from: o, reason: from getter */
    public final ValidDaysLowerBoundInclusive getValidDaysLowerBoundInclusive() {
        return this.validDaysLowerBoundInclusive;
    }

    /* renamed from: p, reason: from getter */
    public final ValidDaysUpperBoundInclusive getValidDaysUpperBoundInclusive() {
        return this.validDaysUpperBoundInclusive;
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "EGDSSingleDatePickerFragment(buttonText=" + this.buttonText + ", clearButtonText=" + this.clearButtonText + ", clearDatesButtonAnalytics=" + this.clearDatesButtonAnalytics + ", dateFormat=" + this.dateFormat + ", datePickerContent=" + this.datePickerContent + ", firstDayOfWeek=" + this.firstDayOfWeek + ", footerText=" + this.footerText + ", selectedStartDate=" + this.selectedStartDate + ", showClearDatesButton=" + this.showClearDatesButton + ", startDateButtonAnalytics=" + this.startDateButtonAnalytics + ", startDatePlaceholderText=" + this.startDatePlaceholderText + ", submitButtonAnalytics=" + this.submitButtonAnalytics + ", validDaysLowerBoundInclusive=" + this.validDaysLowerBoundInclusive + ", validDaysUpperBoundInclusive=" + this.validDaysUpperBoundInclusive + ", __typename=" + this.__typename + ")";
    }
}
