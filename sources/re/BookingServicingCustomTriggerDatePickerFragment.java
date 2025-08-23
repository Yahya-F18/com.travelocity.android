package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EGDSSingleDatePickerFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingCustomTriggerDatePickerFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0019\u001c B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0017\u0010$¨\u0006%"}, m122960d2 = {"Lre/u3;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lre/u3$a;", "datePicker", "Lre/u3$b;", "trigger", "", "Lre/u3$c;", "validationMessages", "<init>", "(Ljava/lang/String;Lre/u3$a;Lre/u3$b;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lre/u3$a;", "b", "()Lre/u3$a;", PhoneLaunchActivity.TAG, "Lre/u3$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/u3$b;", "g", "Ljava/util/List;", "()Ljava/util/List;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.u3, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingCustomTriggerDatePickerFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final DatePicker datePicker;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Trigger trigger;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<ValidationMessage> validationMessages;

    /* compiled from: BookingServicingCustomTriggerDatePickerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/u3$a;", "", "", "__typename", "Lj10/u;", "eGDSSingleDatePickerFragment", "<init>", "(Ljava/lang/String;Lj10/u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lj10/u;", "()Lj10/u;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.u3$a, reason: from toString */
    public static final /* data */ class DatePicker {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment;

        public DatePicker(@NotNull String __typename, @NotNull EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSSingleDatePickerFragment, "eGDSSingleDatePickerFragment");
            this.__typename = __typename;
            this.eGDSSingleDatePickerFragment = eGDSSingleDatePickerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSSingleDatePickerFragment getEGDSSingleDatePickerFragment() {
            return this.eGDSSingleDatePickerFragment;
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
            if (!(other instanceof DatePicker)) {
                return false;
            }
            DatePicker datePicker = (DatePicker) other;
            return Intrinsics.m123810e(this.__typename, datePicker.__typename) && Intrinsics.m123810e(this.eGDSSingleDatePickerFragment, datePicker.eGDSSingleDatePickerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSSingleDatePickerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DatePicker(__typename=" + this.__typename + ", eGDSSingleDatePickerFragment=" + this.eGDSSingleDatePickerFragment + ")";
        }
    }

    /* compiled from: BookingServicingCustomTriggerDatePickerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/u3$b;", "", "", "__typename", "Lre/z3;", "bookingServicingCustomTriggerFragment", "<init>", "(Ljava/lang/String;Lre/z3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/z3;", "()Lre/z3;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.u3$b, reason: from toString */
    public static final /* data */ class Trigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingCustomTriggerFragment bookingServicingCustomTriggerFragment;

        public Trigger(@NotNull String __typename, @NotNull BookingServicingCustomTriggerFragment bookingServicingCustomTriggerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingCustomTriggerFragment, "bookingServicingCustomTriggerFragment");
            this.__typename = __typename;
            this.bookingServicingCustomTriggerFragment = bookingServicingCustomTriggerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingCustomTriggerFragment getBookingServicingCustomTriggerFragment() {
            return this.bookingServicingCustomTriggerFragment;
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
            if (!(other instanceof Trigger)) {
                return false;
            }
            Trigger trigger = (Trigger) other;
            return Intrinsics.m123810e(this.__typename, trigger.__typename) && Intrinsics.m123810e(this.bookingServicingCustomTriggerFragment, trigger.bookingServicingCustomTriggerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingCustomTriggerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Trigger(__typename=" + this.__typename + ", bookingServicingCustomTriggerFragment=" + this.bookingServicingCustomTriggerFragment + ")";
        }
    }

    /* compiled from: BookingServicingCustomTriggerDatePickerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/u3$c;", "", "", "__typename", "Lre/f4;", "bookingServicingDatePickerValidationFragment", "<init>", "(Ljava/lang/String;Lre/f4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/f4;", "()Lre/f4;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.u3$c, reason: from toString */
    public static final /* data */ class ValidationMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingDatePickerValidationFragment bookingServicingDatePickerValidationFragment;

        public ValidationMessage(@NotNull String __typename, @NotNull BookingServicingDatePickerValidationFragment bookingServicingDatePickerValidationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingDatePickerValidationFragment, "bookingServicingDatePickerValidationFragment");
            this.__typename = __typename;
            this.bookingServicingDatePickerValidationFragment = bookingServicingDatePickerValidationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingDatePickerValidationFragment getBookingServicingDatePickerValidationFragment() {
            return this.bookingServicingDatePickerValidationFragment;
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
            if (!(other instanceof ValidationMessage)) {
                return false;
            }
            ValidationMessage validationMessage = (ValidationMessage) other;
            return Intrinsics.m123810e(this.__typename, validationMessage.__typename) && Intrinsics.m123810e(this.bookingServicingDatePickerValidationFragment, validationMessage.bookingServicingDatePickerValidationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingDatePickerValidationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ValidationMessage(__typename=" + this.__typename + ", bookingServicingDatePickerValidationFragment=" + this.bookingServicingDatePickerValidationFragment + ")";
        }
    }

    public BookingServicingCustomTriggerDatePickerFragment(@NotNull String accessibility, @NotNull DatePicker datePicker, @NotNull Trigger trigger, List<ValidationMessage> list) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(datePicker, "datePicker");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.accessibility = accessibility;
        this.datePicker = datePicker;
        this.trigger = trigger;
        this.validationMessages = list;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DatePicker getDatePicker() {
        return this.datePicker;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Trigger getTrigger() {
        return this.trigger;
    }

    /* renamed from: d */
    public final List<ValidationMessage> m203178d() {
        return this.validationMessages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingCustomTriggerDatePickerFragment)) {
            return false;
        }
        BookingServicingCustomTriggerDatePickerFragment bookingServicingCustomTriggerDatePickerFragment = (BookingServicingCustomTriggerDatePickerFragment) other;
        return Intrinsics.m123810e(this.accessibility, bookingServicingCustomTriggerDatePickerFragment.accessibility) && Intrinsics.m123810e(this.datePicker, bookingServicingCustomTriggerDatePickerFragment.datePicker) && Intrinsics.m123810e(this.trigger, bookingServicingCustomTriggerDatePickerFragment.trigger) && Intrinsics.m123810e(this.validationMessages, bookingServicingCustomTriggerDatePickerFragment.validationMessages);
    }

    public int hashCode() {
        int iHashCode = ((((this.accessibility.hashCode() * 31) + this.datePicker.hashCode()) * 31) + this.trigger.hashCode()) * 31;
        List<ValidationMessage> list = this.validationMessages;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "BookingServicingCustomTriggerDatePickerFragment(accessibility=" + this.accessibility + ", datePicker=" + this.datePicker + ", trigger=" + this.trigger + ", validationMessages=" + this.validationMessages + ")";
    }
}
