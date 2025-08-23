package x00;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicSelect;
import j10.EgdsSearchFormDatePickerField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSSearchFormButtonFragment;
import l10.EGDSSearchPlaybackFragment;
import ma.InterfaceC46486m0;
import n10.EgdsSearchFormLocationField;
import n10.SearchLocationFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsSearchFormFragment.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001:\n1*.D0/';47B\u008f\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010(\u001a\u0004\b.\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010(\u001a\u0004\b0\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b/\u00103R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b4\u00106R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b'\u00109R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b,\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b7\u0010?R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b*\u0010BR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b)\u0010C\u001a\u0004\bD\u0010ER\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\b=\u0010HR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bI\u0010(\u001a\u0004\b1\u0010\u001eR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\b@\u0010L¨\u0006M"}, m122960d2 = {"Lx00/e;", "Lma/m0;", "", "__typename", "Lx00/e$h;", "playback", "egdsElementId", "actionURL", "Lx00/e$e;", "errorSummary", "Lx00/e$f;", "pickUpLocation", "Lx00/e$c;", "dropOffLocation", "Lx00/e$a;", "dates", "Lx00/e$g;", "pickUpTime", "Lx00/e$d;", "dropOffTime", "Lx00/e$b;", "driverAgeCheck", "Lx00/e$i;", ClickstreamConstants.SEARCH_CATEGORY, "localDateFormat", "Lx00/e$j;", "searchLocation", "<init>", "(Ljava/lang/String;Lx00/e$h;Ljava/lang/String;Ljava/lang/String;Lx00/e$e;Lx00/e$f;Lx00/e$c;Lx00/e$a;Lx00/e$g;Lx00/e$d;Lx00/e$b;Lx00/e$i;Ljava/lang/String;Lx00/e$j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "n", "e", "Lx00/e$h;", "k", "()Lx00/e$h;", PhoneLaunchActivity.TAG, "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "h", "Lx00/e$e;", "()Lx00/e$e;", "i", "Lx00/e$f;", "()Lx00/e$f;", "j", "Lx00/e$c;", "()Lx00/e$c;", "Lx00/e$a;", "b", "()Lx00/e$a;", "l", "Lx00/e$g;", "()Lx00/e$g;", "m", "Lx00/e$d;", "()Lx00/e$d;", "Lx00/e$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lx00/e$b;", "o", "Lx00/e$i;", "()Lx00/e$i;", "p", "q", "Lx00/e$j;", "()Lx00/e$j;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x00.e, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class CarsSearchFormFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Playback playback;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String actionURL;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ErrorSummary errorSummary;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final PickUpLocation pickUpLocation;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final DropOffLocation dropOffLocation;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Dates dates;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final PickUpTime pickUpTime;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final DropOffTime dropOffTime;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final DriverAgeCheck driverAgeCheck;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final Search search;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final String localDateFormat;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final SearchLocation searchLocation;

    /* compiled from: CarsSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx00/e$a;", "", "", "__typename", "Lj10/f0;", "egdsSearchFormDatePickerField", "<init>", "(Ljava/lang/String;Lj10/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lj10/f0;", "()Lj10/f0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x00.e$a, reason: from toString */
    public static final /* data */ class Dates {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSearchFormDatePickerField egdsSearchFormDatePickerField;

        public Dates(@NotNull String __typename, @NotNull EgdsSearchFormDatePickerField egdsSearchFormDatePickerField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSearchFormDatePickerField, "egdsSearchFormDatePickerField");
            this.__typename = __typename;
            this.egdsSearchFormDatePickerField = egdsSearchFormDatePickerField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSearchFormDatePickerField getEgdsSearchFormDatePickerField() {
            return this.egdsSearchFormDatePickerField;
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
            if (!(other instanceof Dates)) {
                return false;
            }
            Dates dates = (Dates) other;
            return Intrinsics.m123810e(this.__typename, dates.__typename) && Intrinsics.m123810e(this.egdsSearchFormDatePickerField, dates.egdsSearchFormDatePickerField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSearchFormDatePickerField.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dates(__typename=" + this.__typename + ", egdsSearchFormDatePickerField=" + this.egdsSearchFormDatePickerField + ")";
        }
    }

    /* compiled from: CarsSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx00/e$b;", "", "", "__typename", "Lx00/a;", "carSearchFormDriverAgeCheckFragment", "<init>", "(Ljava/lang/String;Lx00/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx00/a;", "()Lx00/a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x00.e$b, reason: from toString */
    public static final /* data */ class DriverAgeCheck {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarSearchFormDriverAgeCheckFragment carSearchFormDriverAgeCheckFragment;

        public DriverAgeCheck(@NotNull String __typename, @NotNull CarSearchFormDriverAgeCheckFragment carSearchFormDriverAgeCheckFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carSearchFormDriverAgeCheckFragment, "carSearchFormDriverAgeCheckFragment");
            this.__typename = __typename;
            this.carSearchFormDriverAgeCheckFragment = carSearchFormDriverAgeCheckFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarSearchFormDriverAgeCheckFragment getCarSearchFormDriverAgeCheckFragment() {
            return this.carSearchFormDriverAgeCheckFragment;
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
            if (!(other instanceof DriverAgeCheck)) {
                return false;
            }
            DriverAgeCheck driverAgeCheck = (DriverAgeCheck) other;
            return Intrinsics.m123810e(this.__typename, driverAgeCheck.__typename) && Intrinsics.m123810e(this.carSearchFormDriverAgeCheckFragment, driverAgeCheck.carSearchFormDriverAgeCheckFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carSearchFormDriverAgeCheckFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DriverAgeCheck(__typename=" + this.__typename + ", carSearchFormDriverAgeCheckFragment=" + this.carSearchFormDriverAgeCheckFragment + ")";
        }
    }

    /* compiled from: CarsSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx00/e$c;", "", "", "__typename", "Ln10/a;", "egdsSearchFormLocationField", "<init>", "(Ljava/lang/String;Ln10/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ln10/a;", "()Ln10/a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x00.e$c, reason: from toString */
    public static final /* data */ class DropOffLocation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSearchFormLocationField egdsSearchFormLocationField;

        public DropOffLocation(@NotNull String __typename, @NotNull EgdsSearchFormLocationField egdsSearchFormLocationField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSearchFormLocationField, "egdsSearchFormLocationField");
            this.__typename = __typename;
            this.egdsSearchFormLocationField = egdsSearchFormLocationField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSearchFormLocationField getEgdsSearchFormLocationField() {
            return this.egdsSearchFormLocationField;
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
            if (!(other instanceof DropOffLocation)) {
                return false;
            }
            DropOffLocation dropOffLocation = (DropOffLocation) other;
            return Intrinsics.m123810e(this.__typename, dropOffLocation.__typename) && Intrinsics.m123810e(this.egdsSearchFormLocationField, dropOffLocation.egdsSearchFormLocationField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSearchFormLocationField.hashCode();
        }

        @NotNull
        public String toString() {
            return "DropOffLocation(__typename=" + this.__typename + ", egdsSearchFormLocationField=" + this.egdsSearchFormLocationField + ")";
        }
    }

    /* compiled from: CarsSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx00/e$d;", "", "", "__typename", "Lge/v0;", "egdsBasicSelect", "<init>", "(Ljava/lang/String;Lge/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/v0;", "()Lge/v0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x00.e$d, reason: from toString */
    public static final /* data */ class DropOffTime {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsBasicSelect egdsBasicSelect;

        public DropOffTime(@NotNull String __typename, EgdsBasicSelect egdsBasicSelect) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsBasicSelect = egdsBasicSelect;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsBasicSelect getEgdsBasicSelect() {
            return this.egdsBasicSelect;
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
            if (!(other instanceof DropOffTime)) {
                return false;
            }
            DropOffTime dropOffTime = (DropOffTime) other;
            return Intrinsics.m123810e(this.__typename, dropOffTime.__typename) && Intrinsics.m123810e(this.egdsBasicSelect, dropOffTime.egdsBasicSelect);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsBasicSelect egdsBasicSelect = this.egdsBasicSelect;
            return iHashCode + (egdsBasicSelect == null ? 0 : egdsBasicSelect.hashCode());
        }

        @NotNull
        public String toString() {
            return "DropOffTime(__typename=" + this.__typename + ", egdsBasicSelect=" + this.egdsBasicSelect + ")";
        }
    }

    /* compiled from: CarsSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx00/e$e;", "", "", "__typename", "Ll10/j;", "eGDSErrorSummaryFragment", "<init>", "(Ljava/lang/String;Ll10/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/j;", "()Ll10/j;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x00.e$e, reason: from toString */
    public static final /* data */ class ErrorSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSErrorSummaryFragment eGDSErrorSummaryFragment;

        public ErrorSummary(@NotNull String __typename, @NotNull EGDSErrorSummaryFragment eGDSErrorSummaryFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSErrorSummaryFragment, "eGDSErrorSummaryFragment");
            this.__typename = __typename;
            this.eGDSErrorSummaryFragment = eGDSErrorSummaryFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSErrorSummaryFragment getEGDSErrorSummaryFragment() {
            return this.eGDSErrorSummaryFragment;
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
            if (!(other instanceof ErrorSummary)) {
                return false;
            }
            ErrorSummary errorSummary = (ErrorSummary) other;
            return Intrinsics.m123810e(this.__typename, errorSummary.__typename) && Intrinsics.m123810e(this.eGDSErrorSummaryFragment, errorSummary.eGDSErrorSummaryFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSErrorSummaryFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorSummary(__typename=" + this.__typename + ", eGDSErrorSummaryFragment=" + this.eGDSErrorSummaryFragment + ")";
        }
    }

    /* compiled from: CarsSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx00/e$f;", "", "", "__typename", "Ln10/a;", "egdsSearchFormLocationField", "<init>", "(Ljava/lang/String;Ln10/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ln10/a;", "()Ln10/a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x00.e$f, reason: from toString */
    public static final /* data */ class PickUpLocation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSearchFormLocationField egdsSearchFormLocationField;

        public PickUpLocation(@NotNull String __typename, @NotNull EgdsSearchFormLocationField egdsSearchFormLocationField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSearchFormLocationField, "egdsSearchFormLocationField");
            this.__typename = __typename;
            this.egdsSearchFormLocationField = egdsSearchFormLocationField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSearchFormLocationField getEgdsSearchFormLocationField() {
            return this.egdsSearchFormLocationField;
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
            if (!(other instanceof PickUpLocation)) {
                return false;
            }
            PickUpLocation pickUpLocation = (PickUpLocation) other;
            return Intrinsics.m123810e(this.__typename, pickUpLocation.__typename) && Intrinsics.m123810e(this.egdsSearchFormLocationField, pickUpLocation.egdsSearchFormLocationField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSearchFormLocationField.hashCode();
        }

        @NotNull
        public String toString() {
            return "PickUpLocation(__typename=" + this.__typename + ", egdsSearchFormLocationField=" + this.egdsSearchFormLocationField + ")";
        }
    }

    /* compiled from: CarsSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx00/e$g;", "", "", "__typename", "Lge/v0;", "egdsBasicSelect", "<init>", "(Ljava/lang/String;Lge/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/v0;", "()Lge/v0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x00.e$g, reason: from toString */
    public static final /* data */ class PickUpTime {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsBasicSelect egdsBasicSelect;

        public PickUpTime(@NotNull String __typename, EgdsBasicSelect egdsBasicSelect) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsBasicSelect = egdsBasicSelect;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsBasicSelect getEgdsBasicSelect() {
            return this.egdsBasicSelect;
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
            if (!(other instanceof PickUpTime)) {
                return false;
            }
            PickUpTime pickUpTime = (PickUpTime) other;
            return Intrinsics.m123810e(this.__typename, pickUpTime.__typename) && Intrinsics.m123810e(this.egdsBasicSelect, pickUpTime.egdsBasicSelect);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsBasicSelect egdsBasicSelect = this.egdsBasicSelect;
            return iHashCode + (egdsBasicSelect == null ? 0 : egdsBasicSelect.hashCode());
        }

        @NotNull
        public String toString() {
            return "PickUpTime(__typename=" + this.__typename + ", egdsBasicSelect=" + this.egdsBasicSelect + ")";
        }
    }

    /* compiled from: CarsSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx00/e$h;", "", "", "__typename", "Ll10/v0;", "eGDSSearchPlaybackFragment", "<init>", "(Ljava/lang/String;Ll10/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/v0;", "()Ll10/v0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x00.e$h, reason: from toString */
    public static final /* data */ class Playback {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment;

        public Playback(@NotNull String __typename, @NotNull EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSSearchPlaybackFragment, "eGDSSearchPlaybackFragment");
            this.__typename = __typename;
            this.eGDSSearchPlaybackFragment = eGDSSearchPlaybackFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSSearchPlaybackFragment getEGDSSearchPlaybackFragment() {
            return this.eGDSSearchPlaybackFragment;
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
            if (!(other instanceof Playback)) {
                return false;
            }
            Playback playback = (Playback) other;
            return Intrinsics.m123810e(this.__typename, playback.__typename) && Intrinsics.m123810e(this.eGDSSearchPlaybackFragment, playback.eGDSSearchPlaybackFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSSearchPlaybackFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Playback(__typename=" + this.__typename + ", eGDSSearchPlaybackFragment=" + this.eGDSSearchPlaybackFragment + ")";
        }
    }

    /* compiled from: CarsSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx00/e$i;", "", "", "__typename", "Ll10/c0;", "eGDSSearchFormButtonFragment", "<init>", "(Ljava/lang/String;Ll10/c0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/c0;", "()Ll10/c0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x00.e$i, reason: from toString */
    public static final /* data */ class Search {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment;

        public Search(@NotNull String __typename, EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSSearchFormButtonFragment = eGDSSearchFormButtonFragment;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSSearchFormButtonFragment getEGDSSearchFormButtonFragment() {
            return this.eGDSSearchFormButtonFragment;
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
            if (!(other instanceof Search)) {
                return false;
            }
            Search search = (Search) other;
            return Intrinsics.m123810e(this.__typename, search.__typename) && Intrinsics.m123810e(this.eGDSSearchFormButtonFragment, search.eGDSSearchFormButtonFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment = this.eGDSSearchFormButtonFragment;
            return iHashCode + (eGDSSearchFormButtonFragment == null ? 0 : eGDSSearchFormButtonFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Search(__typename=" + this.__typename + ", eGDSSearchFormButtonFragment=" + this.eGDSSearchFormButtonFragment + ")";
        }
    }

    /* compiled from: CarsSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx00/e$j;", "", "", "__typename", "Ln10/a0;", "searchLocationFragment", "<init>", "(Ljava/lang/String;Ln10/a0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ln10/a0;", "()Ln10/a0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x00.e$j, reason: from toString */
    public static final /* data */ class SearchLocation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchLocationFragment searchLocationFragment;

        public SearchLocation(@NotNull String __typename, @NotNull SearchLocationFragment searchLocationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchLocationFragment, "searchLocationFragment");
            this.__typename = __typename;
            this.searchLocationFragment = searchLocationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchLocationFragment getSearchLocationFragment() {
            return this.searchLocationFragment;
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
            if (!(other instanceof SearchLocation)) {
                return false;
            }
            SearchLocation searchLocation = (SearchLocation) other;
            return Intrinsics.m123810e(this.__typename, searchLocation.__typename) && Intrinsics.m123810e(this.searchLocationFragment, searchLocation.searchLocationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchLocationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchLocation(__typename=" + this.__typename + ", searchLocationFragment=" + this.searchLocationFragment + ")";
        }
    }

    public CarsSearchFormFragment(@NotNull String __typename, Playback playback, String str, @NotNull String actionURL, ErrorSummary errorSummary, PickUpLocation pickUpLocation, DropOffLocation dropOffLocation, Dates dates, PickUpTime pickUpTime, DropOffTime dropOffTime, DriverAgeCheck driverAgeCheck, Search search, String str2, SearchLocation searchLocation) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(actionURL, "actionURL");
        this.__typename = __typename;
        this.playback = playback;
        this.egdsElementId = str;
        this.actionURL = actionURL;
        this.errorSummary = errorSummary;
        this.pickUpLocation = pickUpLocation;
        this.dropOffLocation = dropOffLocation;
        this.dates = dates;
        this.pickUpTime = pickUpTime;
        this.dropOffTime = dropOffTime;
        this.driverAgeCheck = driverAgeCheck;
        this.search = search;
        this.localDateFormat = str2;
        this.searchLocation = searchLocation;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getActionURL() {
        return this.actionURL;
    }

    /* renamed from: b, reason: from getter */
    public final Dates getDates() {
        return this.dates;
    }

    /* renamed from: c, reason: from getter */
    public final DriverAgeCheck getDriverAgeCheck() {
        return this.driverAgeCheck;
    }

    /* renamed from: d, reason: from getter */
    public final DropOffLocation getDropOffLocation() {
        return this.dropOffLocation;
    }

    /* renamed from: e, reason: from getter */
    public final DropOffTime getDropOffTime() {
        return this.dropOffTime;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarsSearchFormFragment)) {
            return false;
        }
        CarsSearchFormFragment carsSearchFormFragment = (CarsSearchFormFragment) other;
        return Intrinsics.m123810e(this.__typename, carsSearchFormFragment.__typename) && Intrinsics.m123810e(this.playback, carsSearchFormFragment.playback) && Intrinsics.m123810e(this.egdsElementId, carsSearchFormFragment.egdsElementId) && Intrinsics.m123810e(this.actionURL, carsSearchFormFragment.actionURL) && Intrinsics.m123810e(this.errorSummary, carsSearchFormFragment.errorSummary) && Intrinsics.m123810e(this.pickUpLocation, carsSearchFormFragment.pickUpLocation) && Intrinsics.m123810e(this.dropOffLocation, carsSearchFormFragment.dropOffLocation) && Intrinsics.m123810e(this.dates, carsSearchFormFragment.dates) && Intrinsics.m123810e(this.pickUpTime, carsSearchFormFragment.pickUpTime) && Intrinsics.m123810e(this.dropOffTime, carsSearchFormFragment.dropOffTime) && Intrinsics.m123810e(this.driverAgeCheck, carsSearchFormFragment.driverAgeCheck) && Intrinsics.m123810e(this.search, carsSearchFormFragment.search) && Intrinsics.m123810e(this.localDateFormat, carsSearchFormFragment.localDateFormat) && Intrinsics.m123810e(this.searchLocation, carsSearchFormFragment.searchLocation);
    }

    /* renamed from: f, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    /* renamed from: g, reason: from getter */
    public final ErrorSummary getErrorSummary() {
        return this.errorSummary;
    }

    /* renamed from: h, reason: from getter */
    public final String getLocalDateFormat() {
        return this.localDateFormat;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        Playback playback = this.playback;
        int iHashCode2 = (iHashCode + (playback == null ? 0 : playback.hashCode())) * 31;
        String str = this.egdsElementId;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.actionURL.hashCode()) * 31;
        ErrorSummary errorSummary = this.errorSummary;
        int iHashCode4 = (iHashCode3 + (errorSummary == null ? 0 : errorSummary.hashCode())) * 31;
        PickUpLocation pickUpLocation = this.pickUpLocation;
        int iHashCode5 = (iHashCode4 + (pickUpLocation == null ? 0 : pickUpLocation.hashCode())) * 31;
        DropOffLocation dropOffLocation = this.dropOffLocation;
        int iHashCode6 = (iHashCode5 + (dropOffLocation == null ? 0 : dropOffLocation.hashCode())) * 31;
        Dates dates = this.dates;
        int iHashCode7 = (iHashCode6 + (dates == null ? 0 : dates.hashCode())) * 31;
        PickUpTime pickUpTime = this.pickUpTime;
        int iHashCode8 = (iHashCode7 + (pickUpTime == null ? 0 : pickUpTime.hashCode())) * 31;
        DropOffTime dropOffTime = this.dropOffTime;
        int iHashCode9 = (iHashCode8 + (dropOffTime == null ? 0 : dropOffTime.hashCode())) * 31;
        DriverAgeCheck driverAgeCheck = this.driverAgeCheck;
        int iHashCode10 = (iHashCode9 + (driverAgeCheck == null ? 0 : driverAgeCheck.hashCode())) * 31;
        Search search = this.search;
        int iHashCode11 = (iHashCode10 + (search == null ? 0 : search.hashCode())) * 31;
        String str2 = this.localDateFormat;
        int iHashCode12 = (iHashCode11 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SearchLocation searchLocation = this.searchLocation;
        return iHashCode12 + (searchLocation != null ? searchLocation.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final PickUpLocation getPickUpLocation() {
        return this.pickUpLocation;
    }

    /* renamed from: j, reason: from getter */
    public final PickUpTime getPickUpTime() {
        return this.pickUpTime;
    }

    /* renamed from: k, reason: from getter */
    public final Playback getPlayback() {
        return this.playback;
    }

    /* renamed from: l, reason: from getter */
    public final Search getSearch() {
        return this.search;
    }

    /* renamed from: m, reason: from getter */
    public final SearchLocation getSearchLocation() {
        return this.searchLocation;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "CarsSearchFormFragment(__typename=" + this.__typename + ", playback=" + this.playback + ", egdsElementId=" + this.egdsElementId + ", actionURL=" + this.actionURL + ", errorSummary=" + this.errorSummary + ", pickUpLocation=" + this.pickUpLocation + ", dropOffLocation=" + this.dropOffLocation + ", dates=" + this.dates + ", pickUpTime=" + this.pickUpTime + ", dropOffTime=" + this.dropOffTime + ", driverAgeCheck=" + this.driverAgeCheck + ", search=" + this.search + ", localDateFormat=" + this.localDateFormat + ", searchLocation=" + this.searchLocation + ")";
    }
}
