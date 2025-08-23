package qf2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheaperDatesEventData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002\u0016\u0019BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0016\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u001c\u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0019\u0010\u001e¨\u0006#"}, m122960d2 = {"Lqf2/a;", "", "", "startDate", "endDate", "priceType", "", "priceDisplayed", "priceTotalCostAmount", "", "pricePercentageDifference", "priceAdjustmentAmount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Integer;Ljava/lang/Number;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "d", "Ljava/lang/Number;", "()Ljava/lang/Number;", "e", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "h", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qf2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class CheaperDatesEventData {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f248194i = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String startDate;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String endDate;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String priceType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Number priceDisplayed;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Number priceTotalCostAmount;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Integer pricePercentageDifference;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Number priceAdjustmentAmount;

    /* compiled from: CheaperDatesEventData.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J?\u0010\u000e\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\n\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\r\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019¨\u0006\u001e"}, m122960d2 = {"Lqf2/a$a;", "", "", "startDate", "endDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "priceType", "", "priceDisplayed", "priceTotalCostAmount", "", "pricePercentageDifference", "priceAdjustmentAmount", "b", "(Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Integer;Ljava/lang/Number;)Lqf2/a$a;", "Lqf2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lqf2/a;", "Ljava/lang/String;", "getStartDate", "()Ljava/lang/String;", "getEndDate", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/Number;", "e", PhoneLaunchActivity.TAG, "Ljava/lang/Integer;", "g", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qf2.a$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public final String startDate;

        /* renamed from: b, reason: from kotlin metadata */
        public final String endDate;

        /* renamed from: c, reason: from kotlin metadata */
        public String priceType;

        /* renamed from: d, reason: from kotlin metadata */
        public Number priceDisplayed;

        /* renamed from: e, reason: from kotlin metadata */
        public Number priceTotalCostAmount;

        /* renamed from: f, reason: from kotlin metadata */
        public Integer pricePercentageDifference;

        /* renamed from: g, reason: from kotlin metadata */
        public Number priceAdjustmentAmount;

        public a(String str, String str2) {
            this.startDate = str;
            this.endDate = str2;
        }

        @NotNull
        /* renamed from: a */
        public final CheaperDatesEventData m194091a() {
            return new CheaperDatesEventData(this.startDate, this.endDate, this.priceType, this.priceDisplayed, this.priceTotalCostAmount, this.pricePercentageDifference, this.priceAdjustmentAmount);
        }

        @NotNull
        /* renamed from: b */
        public final a m194092b(String priceType, Number priceDisplayed, Number priceTotalCostAmount, Integer pricePercentageDifference, Number priceAdjustmentAmount) {
            this.priceType = priceType;
            this.priceDisplayed = priceDisplayed;
            this.priceTotalCostAmount = priceTotalCostAmount;
            this.pricePercentageDifference = pricePercentageDifference;
            this.priceAdjustmentAmount = priceAdjustmentAmount;
            return this;
        }
    }

    /* compiled from: CheaperDatesEventData.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lqf2/a$b;", "", "<init>", "()V", "", "startDate", "endDate", "Lqf2/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Lqf2/a$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qf2.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m194093a(String startDate, String endDate) {
            return new a(startDate, endDate);
        }

        public Companion() {
        }
    }

    public CheaperDatesEventData(String str, String str2, String str3, Number number, Number number2, Integer num, Number number3) {
        this.startDate = str;
        this.endDate = str2;
        this.priceType = str3;
        this.priceDisplayed = number;
        this.priceTotalCostAmount = number2;
        this.pricePercentageDifference = num;
        this.priceAdjustmentAmount = number3;
    }

    /* renamed from: a, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    /* renamed from: b, reason: from getter */
    public final Number getPriceAdjustmentAmount() {
        return this.priceAdjustmentAmount;
    }

    /* renamed from: c, reason: from getter */
    public final Number getPriceDisplayed() {
        return this.priceDisplayed;
    }

    /* renamed from: d, reason: from getter */
    public final Integer getPricePercentageDifference() {
        return this.pricePercentageDifference;
    }

    /* renamed from: e, reason: from getter */
    public final Number getPriceTotalCostAmount() {
        return this.priceTotalCostAmount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheaperDatesEventData)) {
            return false;
        }
        CheaperDatesEventData cheaperDatesEventData = (CheaperDatesEventData) other;
        return Intrinsics.m123810e(this.startDate, cheaperDatesEventData.startDate) && Intrinsics.m123810e(this.endDate, cheaperDatesEventData.endDate) && Intrinsics.m123810e(this.priceType, cheaperDatesEventData.priceType) && Intrinsics.m123810e(this.priceDisplayed, cheaperDatesEventData.priceDisplayed) && Intrinsics.m123810e(this.priceTotalCostAmount, cheaperDatesEventData.priceTotalCostAmount) && Intrinsics.m123810e(this.pricePercentageDifference, cheaperDatesEventData.pricePercentageDifference) && Intrinsics.m123810e(this.priceAdjustmentAmount, cheaperDatesEventData.priceAdjustmentAmount);
    }

    /* renamed from: f, reason: from getter */
    public final String getPriceType() {
        return this.priceType;
    }

    /* renamed from: g, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        String str = this.startDate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.endDate;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.priceType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Number number = this.priceDisplayed;
        int iHashCode4 = (iHashCode3 + (number == null ? 0 : number.hashCode())) * 31;
        Number number2 = this.priceTotalCostAmount;
        int iHashCode5 = (iHashCode4 + (number2 == null ? 0 : number2.hashCode())) * 31;
        Integer num = this.pricePercentageDifference;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Number number3 = this.priceAdjustmentAmount;
        return iHashCode6 + (number3 != null ? number3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheaperDatesEventData(startDate=" + this.startDate + ", endDate=" + this.endDate + ", priceType=" + this.priceType + ", priceDisplayed=" + this.priceDisplayed + ", priceTotalCostAmount=" + this.priceTotalCostAmount + ", pricePercentageDifference=" + this.pricePercentageDifference + ", priceAdjustmentAmount=" + this.priceAdjustmentAmount + ")";
    }
}
