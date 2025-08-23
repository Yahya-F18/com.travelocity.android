package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardDateInputField.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u001b\u001f\"\u0019B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0019\u0010&R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001d\u0010)¨\u0006*"}, m122960d2 = {"Lre/qn;", "Lma/m0;", "Lre/qn$a;", "day", "", "egdsElementId", "Lre/qn$b;", "month", "", "Lre/qn$c;", "validations", "Lre/qn$d;", "year", "<init>", "(Lre/qn$a;Ljava/lang/String;Lre/qn$b;Ljava/util/List;Lre/qn$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/qn$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/qn$a;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Lre/qn$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/qn$b;", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "Lre/qn$d;", "()Lre/qn$d;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.qn, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CreditCardDateInputField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Day day;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Month month;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<Validation> validations;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Year year;

    /* compiled from: CreditCardDateInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/qn$a;", "", "", "__typename", "Lre/ys;", "egdsCreditCardApplicationNumberInputField", "<init>", "(Ljava/lang/String;Lre/ys;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/ys;", "()Lre/ys;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.qn$a, reason: from toString */
    public static final /* data */ class Day {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsCreditCardApplicationNumberInputField egdsCreditCardApplicationNumberInputField;

        public Day(@NotNull String __typename, @NotNull EgdsCreditCardApplicationNumberInputField egdsCreditCardApplicationNumberInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsCreditCardApplicationNumberInputField, "egdsCreditCardApplicationNumberInputField");
            this.__typename = __typename;
            this.egdsCreditCardApplicationNumberInputField = egdsCreditCardApplicationNumberInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsCreditCardApplicationNumberInputField getEgdsCreditCardApplicationNumberInputField() {
            return this.egdsCreditCardApplicationNumberInputField;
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
            if (!(other instanceof Day)) {
                return false;
            }
            Day day = (Day) other;
            return Intrinsics.m123810e(this.__typename, day.__typename) && Intrinsics.m123810e(this.egdsCreditCardApplicationNumberInputField, day.egdsCreditCardApplicationNumberInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsCreditCardApplicationNumberInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "Day(__typename=" + this.__typename + ", egdsCreditCardApplicationNumberInputField=" + this.egdsCreditCardApplicationNumberInputField + ")";
        }
    }

    /* compiled from: CreditCardDateInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/qn$b;", "", "", "__typename", "Lre/ys;", "egdsCreditCardApplicationNumberInputField", "<init>", "(Ljava/lang/String;Lre/ys;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/ys;", "()Lre/ys;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.qn$b, reason: from toString */
    public static final /* data */ class Month {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsCreditCardApplicationNumberInputField egdsCreditCardApplicationNumberInputField;

        public Month(@NotNull String __typename, @NotNull EgdsCreditCardApplicationNumberInputField egdsCreditCardApplicationNumberInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsCreditCardApplicationNumberInputField, "egdsCreditCardApplicationNumberInputField");
            this.__typename = __typename;
            this.egdsCreditCardApplicationNumberInputField = egdsCreditCardApplicationNumberInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsCreditCardApplicationNumberInputField getEgdsCreditCardApplicationNumberInputField() {
            return this.egdsCreditCardApplicationNumberInputField;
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
            if (!(other instanceof Month)) {
                return false;
            }
            Month month = (Month) other;
            return Intrinsics.m123810e(this.__typename, month.__typename) && Intrinsics.m123810e(this.egdsCreditCardApplicationNumberInputField, month.egdsCreditCardApplicationNumberInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsCreditCardApplicationNumberInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "Month(__typename=" + this.__typename + ", egdsCreditCardApplicationNumberInputField=" + this.egdsCreditCardApplicationNumberInputField + ")";
        }
    }

    /* compiled from: CreditCardDateInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/qn$c;", "", "", "__typename", "Lre/lt;", "egdsCreditCardInputValidation", "<init>", "(Ljava/lang/String;Lre/lt;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/lt;", "()Lre/lt;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.qn$c, reason: from toString */
    public static final /* data */ class Validation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsCreditCardInputValidation egdsCreditCardInputValidation;

        public Validation(@NotNull String __typename, @NotNull EgdsCreditCardInputValidation egdsCreditCardInputValidation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsCreditCardInputValidation, "egdsCreditCardInputValidation");
            this.__typename = __typename;
            this.egdsCreditCardInputValidation = egdsCreditCardInputValidation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsCreditCardInputValidation getEgdsCreditCardInputValidation() {
            return this.egdsCreditCardInputValidation;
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
            if (!(other instanceof Validation)) {
                return false;
            }
            Validation validation = (Validation) other;
            return Intrinsics.m123810e(this.__typename, validation.__typename) && Intrinsics.m123810e(this.egdsCreditCardInputValidation, validation.egdsCreditCardInputValidation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsCreditCardInputValidation.hashCode();
        }

        @NotNull
        public String toString() {
            return "Validation(__typename=" + this.__typename + ", egdsCreditCardInputValidation=" + this.egdsCreditCardInputValidation + ")";
        }
    }

    /* compiled from: CreditCardDateInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/qn$d;", "", "", "__typename", "Lre/ys;", "egdsCreditCardApplicationNumberInputField", "<init>", "(Ljava/lang/String;Lre/ys;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/ys;", "()Lre/ys;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.qn$d, reason: from toString */
    public static final /* data */ class Year {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsCreditCardApplicationNumberInputField egdsCreditCardApplicationNumberInputField;

        public Year(@NotNull String __typename, @NotNull EgdsCreditCardApplicationNumberInputField egdsCreditCardApplicationNumberInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsCreditCardApplicationNumberInputField, "egdsCreditCardApplicationNumberInputField");
            this.__typename = __typename;
            this.egdsCreditCardApplicationNumberInputField = egdsCreditCardApplicationNumberInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsCreditCardApplicationNumberInputField getEgdsCreditCardApplicationNumberInputField() {
            return this.egdsCreditCardApplicationNumberInputField;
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
            if (!(other instanceof Year)) {
                return false;
            }
            Year year = (Year) other;
            return Intrinsics.m123810e(this.__typename, year.__typename) && Intrinsics.m123810e(this.egdsCreditCardApplicationNumberInputField, year.egdsCreditCardApplicationNumberInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsCreditCardApplicationNumberInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "Year(__typename=" + this.__typename + ", egdsCreditCardApplicationNumberInputField=" + this.egdsCreditCardApplicationNumberInputField + ")";
        }
    }

    public CreditCardDateInputField(@NotNull Day day, String str, @NotNull Month month, List<Validation> list, @NotNull Year year) {
        Intrinsics.checkNotNullParameter(day, "day");
        Intrinsics.checkNotNullParameter(month, "month");
        Intrinsics.checkNotNullParameter(year, "year");
        this.day = day;
        this.egdsElementId = str;
        this.month = month;
        this.validations = list;
        this.year = year;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Day getDay() {
        return this.day;
    }

    /* renamed from: b, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Month getMonth() {
        return this.month;
    }

    /* renamed from: d */
    public final List<Validation> m202537d() {
        return this.validations;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Year getYear() {
        return this.year;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardDateInputField)) {
            return false;
        }
        CreditCardDateInputField creditCardDateInputField = (CreditCardDateInputField) other;
        return Intrinsics.m123810e(this.day, creditCardDateInputField.day) && Intrinsics.m123810e(this.egdsElementId, creditCardDateInputField.egdsElementId) && Intrinsics.m123810e(this.month, creditCardDateInputField.month) && Intrinsics.m123810e(this.validations, creditCardDateInputField.validations) && Intrinsics.m123810e(this.year, creditCardDateInputField.year);
    }

    public int hashCode() {
        int iHashCode = this.day.hashCode() * 31;
        String str = this.egdsElementId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.month.hashCode()) * 31;
        List<Validation> list = this.validations;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.year.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreditCardDateInputField(day=" + this.day + ", egdsElementId=" + this.egdsElementId + ", month=" + this.month + ", validations=" + this.validations + ", year=" + this.year + ")";
    }
}
