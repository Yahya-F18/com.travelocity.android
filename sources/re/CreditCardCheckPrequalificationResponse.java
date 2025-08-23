package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.js2;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardCheckPrequalificationResponse.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0019B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lre/ym;", "Lma/m0;", "", "applicantFirstName", "Lre/ym$a;", "data", "Lmd0/ja0;", "nextScreen", "<init>", "(Ljava/lang/String;Lre/ym$a;Lmd0/ja0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lre/ym$a;", "b", "()Lre/ym$a;", PhoneLaunchActivity.TAG, "Lmd0/ja0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/ja0;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.ym, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CreditCardCheckPrequalificationResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String applicantFirstName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Data data;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final md0.ja0 nextScreen;

    /* compiled from: CreditCardCheckPrequalificationResponse.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lre/ym$a;", "", "", "Lre/ym$b;", UrlParamsAndKeys.optionsParam, "Lmd0/js2;", "status", "<init>", "(Ljava/util/List;Lmd0/js2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lmd0/js2;", "()Lmd0/js2;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ym$a, reason: from toString */
    public static final /* data */ class Data {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Option> options;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final js2 status;

        public Data(List<Option> list, @NotNull js2 status) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.options = list;
            this.status = status;
        }

        /* renamed from: a */
        public final List<Option> m204016a() {
            return this.options;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final js2 getStatus() {
            return this.status;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Intrinsics.m123810e(this.options, data.options) && this.status == data.status;
        }

        public int hashCode() {
            List<Option> list = this.options;
            return ((list == null ? 0 : list.hashCode()) * 31) + this.status.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(options=" + this.options + ", status=" + this.status + ")";
        }
    }

    /* compiled from: CreditCardCheckPrequalificationResponse.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lre/ym$b;", "", "", "creditLineLimitAmount", "purchaseAnnualPercentageRate", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ym$b, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String creditLineLimitAmount;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String purchaseAnnualPercentageRate;

        public Option(@NotNull String creditLineLimitAmount, @NotNull String purchaseAnnualPercentageRate) {
            Intrinsics.checkNotNullParameter(creditLineLimitAmount, "creditLineLimitAmount");
            Intrinsics.checkNotNullParameter(purchaseAnnualPercentageRate, "purchaseAnnualPercentageRate");
            this.creditLineLimitAmount = creditLineLimitAmount;
            this.purchaseAnnualPercentageRate = purchaseAnnualPercentageRate;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCreditLineLimitAmount() {
            return this.creditLineLimitAmount;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPurchaseAnnualPercentageRate() {
            return this.purchaseAnnualPercentageRate;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.creditLineLimitAmount, option.creditLineLimitAmount) && Intrinsics.m123810e(this.purchaseAnnualPercentageRate, option.purchaseAnnualPercentageRate);
        }

        public int hashCode() {
            return (this.creditLineLimitAmount.hashCode() * 31) + this.purchaseAnnualPercentageRate.hashCode();
        }

        @NotNull
        public String toString() {
            return "Option(creditLineLimitAmount=" + this.creditLineLimitAmount + ", purchaseAnnualPercentageRate=" + this.purchaseAnnualPercentageRate + ")";
        }
    }

    public CreditCardCheckPrequalificationResponse(@NotNull String applicantFirstName, Data data, @NotNull md0.ja0 nextScreen) {
        Intrinsics.checkNotNullParameter(applicantFirstName, "applicantFirstName");
        Intrinsics.checkNotNullParameter(nextScreen, "nextScreen");
        this.applicantFirstName = applicantFirstName;
        this.data = data;
        this.nextScreen = nextScreen;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getApplicantFirstName() {
        return this.applicantFirstName;
    }

    /* renamed from: b, reason: from getter */
    public final Data getData() {
        return this.data;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final md0.ja0 getNextScreen() {
        return this.nextScreen;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardCheckPrequalificationResponse)) {
            return false;
        }
        CreditCardCheckPrequalificationResponse creditCardCheckPrequalificationResponse = (CreditCardCheckPrequalificationResponse) other;
        return Intrinsics.m123810e(this.applicantFirstName, creditCardCheckPrequalificationResponse.applicantFirstName) && Intrinsics.m123810e(this.data, creditCardCheckPrequalificationResponse.data) && this.nextScreen == creditCardCheckPrequalificationResponse.nextScreen;
    }

    public int hashCode() {
        int iHashCode = this.applicantFirstName.hashCode() * 31;
        Data data = this.data;
        return ((iHashCode + (data == null ? 0 : data.hashCode())) * 31) + this.nextScreen.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreditCardCheckPrequalificationResponse(applicantFirstName=" + this.applicantFirstName + ", data=" + this.data + ", nextScreen=" + this.nextScreen + ")";
    }
}
