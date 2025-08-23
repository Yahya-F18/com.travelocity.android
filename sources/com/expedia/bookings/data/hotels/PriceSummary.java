package com.expedia.bookings.data.hotels;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p587rx.DisplayPrice;

/* compiled from: PriceSummary.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0018\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ^\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0015J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010(R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010%\u001a\u0004\b)\u0010\u0015\"\u0004\b*\u0010(R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010%\u001a\u0004\b+\u0010\u0015\"\u0004\b,\u0010(R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010%\u001a\u0004\b-\u0010\u0015\"\u0004\b.\u0010(R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010%\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010(R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00101\u001a\u0004\b2\u0010\u001b\"\u0004\b3\u00104¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/PriceSummary;", "", "", "lead", "leadAccessibilityLabel", "strikeOut", "strikeOutAccessibilityLabel", "disclaimerText", "", "secondaryMessages", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "isPriceAvailable", "()Z", "Lrx/b8;", "data", "", "parsePrice", "(Lrx/b8;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/expedia/bookings/data/hotels/PriceSummary;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLead", "setLead", "(Ljava/lang/String;)V", "getLeadAccessibilityLabel", "setLeadAccessibilityLabel", "getStrikeOut", "setStrikeOut", "getStrikeOutAccessibilityLabel", "setStrikeOutAccessibilityLabel", "getDisclaimerText", "setDisclaimerText", "Ljava/util/List;", "getSecondaryMessages", "setSecondaryMessages", "(Ljava/util/List;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PriceSummary {
    private String disclaimerText;
    private String lead;
    private String leadAccessibilityLabel;
    private List<String> secondaryMessages;
    private String strikeOut;
    private String strikeOutAccessibilityLabel;

    public PriceSummary() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ PriceSummary copy$default(PriceSummary priceSummary, String str, String str2, String str3, String str4, String str5, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = priceSummary.lead;
        }
        if ((i14 & 2) != 0) {
            str2 = priceSummary.leadAccessibilityLabel;
        }
        if ((i14 & 4) != 0) {
            str3 = priceSummary.strikeOut;
        }
        if ((i14 & 8) != 0) {
            str4 = priceSummary.strikeOutAccessibilityLabel;
        }
        if ((i14 & 16) != 0) {
            str5 = priceSummary.disclaimerText;
        }
        if ((i14 & 32) != 0) {
            list = priceSummary.secondaryMessages;
        }
        String str6 = str5;
        List list2 = list;
        return priceSummary.copy(str, str2, str3, str4, str6, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLead() {
        return this.lead;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLeadAccessibilityLabel() {
        return this.leadAccessibilityLabel;
    }

    /* renamed from: component3, reason: from getter */
    public final String getStrikeOut() {
        return this.strikeOut;
    }

    /* renamed from: component4, reason: from getter */
    public final String getStrikeOutAccessibilityLabel() {
        return this.strikeOutAccessibilityLabel;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    public final List<String> component6() {
        return this.secondaryMessages;
    }

    @NotNull
    public final PriceSummary copy(String lead, String leadAccessibilityLabel, String strikeOut, String strikeOutAccessibilityLabel, String disclaimerText, List<String> secondaryMessages) {
        return new PriceSummary(lead, leadAccessibilityLabel, strikeOut, strikeOutAccessibilityLabel, disclaimerText, secondaryMessages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceSummary)) {
            return false;
        }
        PriceSummary priceSummary = (PriceSummary) other;
        return Intrinsics.m123810e(this.lead, priceSummary.lead) && Intrinsics.m123810e(this.leadAccessibilityLabel, priceSummary.leadAccessibilityLabel) && Intrinsics.m123810e(this.strikeOut, priceSummary.strikeOut) && Intrinsics.m123810e(this.strikeOutAccessibilityLabel, priceSummary.strikeOutAccessibilityLabel) && Intrinsics.m123810e(this.disclaimerText, priceSummary.disclaimerText) && Intrinsics.m123810e(this.secondaryMessages, priceSummary.secondaryMessages);
    }

    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    public final String getLead() {
        return this.lead;
    }

    public final String getLeadAccessibilityLabel() {
        return this.leadAccessibilityLabel;
    }

    public final List<String> getSecondaryMessages() {
        return this.secondaryMessages;
    }

    public final String getStrikeOut() {
        return this.strikeOut;
    }

    public final String getStrikeOutAccessibilityLabel() {
        return this.strikeOutAccessibilityLabel;
    }

    public int hashCode() {
        String str = this.lead;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.leadAccessibilityLabel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.strikeOut;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.strikeOutAccessibilityLabel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.disclaimerText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.secondaryMessages;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final boolean isPriceAvailable() {
        return this.lead != null;
    }

    public final void parsePrice(@NotNull DisplayPrice data) {
        List<String> listM207980a;
        Intrinsics.checkNotNullParameter(data, "data");
        String role = data.getRole();
        if (Intrinsics.m123810e(role, "LEAD")) {
            this.lead = data.getPrice().getFormatted();
            String accessibilityLabel = data.getPrice().getAccessibilityLabel();
            if (accessibilityLabel == null) {
                accessibilityLabel = "";
            }
            this.leadAccessibilityLabel = accessibilityLabel;
            return;
        }
        if (Intrinsics.m123810e(role, "STRIKEOUT")) {
            this.strikeOut = data.getPrice().getFormatted();
            this.strikeOutAccessibilityLabel = data.getPrice().getAccessibilityLabel();
            DisplayPrice.Disclaimer disclaimer = data.getDisclaimer();
            this.disclaimerText = (disclaimer == null || (listM207980a = disclaimer.m207980a()) == null) ? null : (String) CollectionsKt.firstOrNull(listM207980a);
        }
    }

    public final void setDisclaimerText(String str) {
        this.disclaimerText = str;
    }

    public final void setLead(String str) {
        this.lead = str;
    }

    public final void setLeadAccessibilityLabel(String str) {
        this.leadAccessibilityLabel = str;
    }

    public final void setSecondaryMessages(List<String> list) {
        this.secondaryMessages = list;
    }

    public final void setStrikeOut(String str) {
        this.strikeOut = str;
    }

    public final void setStrikeOutAccessibilityLabel(String str) {
        this.strikeOutAccessibilityLabel = str;
    }

    @NotNull
    public String toString() {
        return "PriceSummary(lead=" + this.lead + ", leadAccessibilityLabel=" + this.leadAccessibilityLabel + ", strikeOut=" + this.strikeOut + ", strikeOutAccessibilityLabel=" + this.strikeOutAccessibilityLabel + ", disclaimerText=" + this.disclaimerText + ", secondaryMessages=" + this.secondaryMessages + ")";
    }

    public PriceSummary(String str, String str2, String str3, String str4, String str5, List<String> list) {
        this.lead = str;
        this.leadAccessibilityLabel = str2;
        this.strikeOut = str3;
        this.strikeOutAccessibilityLabel = str4;
        this.disclaimerText = str5;
        this.secondaryMessages = list;
    }

    public /* synthetic */ PriceSummary(String str, String str2, String str3, String str4, String str5, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5, (i14 & 32) != 0 ? null : list);
    }
}
