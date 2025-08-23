package com.expedia.bookings.itin.tripstore.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinHotel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0085\u0001\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/Rules;", "", "lateArrivalInstructions", "", "currencyDisclaimer", "dualCurrencyText", "occupancyPolicies", "", "extraGuestPolicies", "taxesAndFeesInfo", "cancelChangeRulesIntroduction", "cancelChangeRules", "refundEligibiltyText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getLateArrivalInstructions", "()Ljava/lang/String;", "getCurrencyDisclaimer", "getDualCurrencyText", "getOccupancyPolicies", "()Ljava/util/List;", "getExtraGuestPolicies", "getTaxesAndFeesInfo", "getCancelChangeRulesIntroduction", "getCancelChangeRules", "getRefundEligibiltyText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Rules {
    private final List<String> cancelChangeRules;
    private final String cancelChangeRulesIntroduction;
    private final String currencyDisclaimer;
    private final String dualCurrencyText;

    @NotNull
    private final List<String> extraGuestPolicies;
    private final String lateArrivalInstructions;
    private final List<String> occupancyPolicies;
    private final String refundEligibiltyText;
    private final String taxesAndFeesInfo;

    public Rules(String str, String str2, String str3, List<String> list, @NotNull List<String> extraGuestPolicies, String str4, String str5, List<String> list2, String str6) {
        Intrinsics.checkNotNullParameter(extraGuestPolicies, "extraGuestPolicies");
        this.lateArrivalInstructions = str;
        this.currencyDisclaimer = str2;
        this.dualCurrencyText = str3;
        this.occupancyPolicies = list;
        this.extraGuestPolicies = extraGuestPolicies;
        this.taxesAndFeesInfo = str4;
        this.cancelChangeRulesIntroduction = str5;
        this.cancelChangeRules = list2;
        this.refundEligibiltyText = str6;
    }

    public static /* synthetic */ Rules copy$default(Rules rules, String str, String str2, String str3, List list, List list2, String str4, String str5, List list3, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = rules.lateArrivalInstructions;
        }
        if ((i14 & 2) != 0) {
            str2 = rules.currencyDisclaimer;
        }
        if ((i14 & 4) != 0) {
            str3 = rules.dualCurrencyText;
        }
        if ((i14 & 8) != 0) {
            list = rules.occupancyPolicies;
        }
        if ((i14 & 16) != 0) {
            list2 = rules.extraGuestPolicies;
        }
        if ((i14 & 32) != 0) {
            str4 = rules.taxesAndFeesInfo;
        }
        if ((i14 & 64) != 0) {
            str5 = rules.cancelChangeRulesIntroduction;
        }
        if ((i14 & 128) != 0) {
            list3 = rules.cancelChangeRules;
        }
        if ((i14 & 256) != 0) {
            str6 = rules.refundEligibiltyText;
        }
        List list4 = list3;
        String str7 = str6;
        String str8 = str4;
        String str9 = str5;
        List list5 = list2;
        String str10 = str3;
        return rules.copy(str, str2, str10, list, list5, str8, str9, list4, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLateArrivalInstructions() {
        return this.lateArrivalInstructions;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCurrencyDisclaimer() {
        return this.currencyDisclaimer;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDualCurrencyText() {
        return this.dualCurrencyText;
    }

    public final List<String> component4() {
        return this.occupancyPolicies;
    }

    @NotNull
    public final List<String> component5() {
        return this.extraGuestPolicies;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTaxesAndFeesInfo() {
        return this.taxesAndFeesInfo;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCancelChangeRulesIntroduction() {
        return this.cancelChangeRulesIntroduction;
    }

    public final List<String> component8() {
        return this.cancelChangeRules;
    }

    /* renamed from: component9, reason: from getter */
    public final String getRefundEligibiltyText() {
        return this.refundEligibiltyText;
    }

    @NotNull
    public final Rules copy(String lateArrivalInstructions, String currencyDisclaimer, String dualCurrencyText, List<String> occupancyPolicies, @NotNull List<String> extraGuestPolicies, String taxesAndFeesInfo, String cancelChangeRulesIntroduction, List<String> cancelChangeRules, String refundEligibiltyText) {
        Intrinsics.checkNotNullParameter(extraGuestPolicies, "extraGuestPolicies");
        return new Rules(lateArrivalInstructions, currencyDisclaimer, dualCurrencyText, occupancyPolicies, extraGuestPolicies, taxesAndFeesInfo, cancelChangeRulesIntroduction, cancelChangeRules, refundEligibiltyText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Rules)) {
            return false;
        }
        Rules rules = (Rules) other;
        return Intrinsics.m123810e(this.lateArrivalInstructions, rules.lateArrivalInstructions) && Intrinsics.m123810e(this.currencyDisclaimer, rules.currencyDisclaimer) && Intrinsics.m123810e(this.dualCurrencyText, rules.dualCurrencyText) && Intrinsics.m123810e(this.occupancyPolicies, rules.occupancyPolicies) && Intrinsics.m123810e(this.extraGuestPolicies, rules.extraGuestPolicies) && Intrinsics.m123810e(this.taxesAndFeesInfo, rules.taxesAndFeesInfo) && Intrinsics.m123810e(this.cancelChangeRulesIntroduction, rules.cancelChangeRulesIntroduction) && Intrinsics.m123810e(this.cancelChangeRules, rules.cancelChangeRules) && Intrinsics.m123810e(this.refundEligibiltyText, rules.refundEligibiltyText);
    }

    public final List<String> getCancelChangeRules() {
        return this.cancelChangeRules;
    }

    public final String getCancelChangeRulesIntroduction() {
        return this.cancelChangeRulesIntroduction;
    }

    public final String getCurrencyDisclaimer() {
        return this.currencyDisclaimer;
    }

    public final String getDualCurrencyText() {
        return this.dualCurrencyText;
    }

    @NotNull
    public final List<String> getExtraGuestPolicies() {
        return this.extraGuestPolicies;
    }

    public final String getLateArrivalInstructions() {
        return this.lateArrivalInstructions;
    }

    public final List<String> getOccupancyPolicies() {
        return this.occupancyPolicies;
    }

    public final String getRefundEligibiltyText() {
        return this.refundEligibiltyText;
    }

    public final String getTaxesAndFeesInfo() {
        return this.taxesAndFeesInfo;
    }

    public int hashCode() {
        String str = this.lateArrivalInstructions;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.currencyDisclaimer;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dualCurrencyText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.occupancyPolicies;
        int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.extraGuestPolicies.hashCode()) * 31;
        String str4 = this.taxesAndFeesInfo;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cancelChangeRulesIntroduction;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list2 = this.cancelChangeRules;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str6 = this.refundEligibiltyText;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Rules(lateArrivalInstructions=" + this.lateArrivalInstructions + ", currencyDisclaimer=" + this.currencyDisclaimer + ", dualCurrencyText=" + this.dualCurrencyText + ", occupancyPolicies=" + this.occupancyPolicies + ", extraGuestPolicies=" + this.extraGuestPolicies + ", taxesAndFeesInfo=" + this.taxesAndFeesInfo + ", cancelChangeRulesIntroduction=" + this.cancelChangeRulesIntroduction + ", cancelChangeRules=" + this.cancelChangeRules + ", refundEligibiltyText=" + this.refundEligibiltyText + ")";
    }
}
