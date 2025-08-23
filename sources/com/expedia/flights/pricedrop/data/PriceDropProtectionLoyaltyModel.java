package com.expedia.flights.pricedrop.data;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ge.EgdsLoyaltyBadge;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDropProtectionLoyaltyModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u0010\t\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u001a\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J$\u0010\u0016\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ$\u0010\u001c\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017J\u0092\u0001\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0012J\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0012R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0012R+\u0010\t\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010\u0017R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b/\u0010\u0019R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b1\u0010\u001bR+\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010,\u001a\u0004\b2\u0010\u0017¨\u00063"}, m122960d2 = {"Lcom/expedia/flights/pricedrop/data/PriceDropProtectionLoyaltyModel;", "", "", "title", "description", "learnMoreText", "learnMoreAccessibility", "", "Lkotlin/Pair;", "learnMoreClickAnalytics", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "Lge/d5;", "badge", "displayAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lge/d5;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/List;", "component6", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "component7", "()Lge/d5;", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lge/d5;Ljava/util/List;)Lcom/expedia/flights/pricedrop/data/PriceDropProtectionLoyaltyModel;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getDescription", "getLearnMoreText", "getLearnMoreAccessibility", "Ljava/util/List;", "getLearnMoreClickAnalytics", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "getIcon", "Lge/d5;", "getBadge", "getDisplayAnalytics", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PriceDropProtectionLoyaltyModel {
    public static final int $stable = 8;
    private final EgdsLoyaltyBadge badge;
    private final String description;
    private final List<Pair<String, String>> displayAnalytics;
    private final Icon icon;
    private final String learnMoreAccessibility;
    private final List<Pair<String, String>> learnMoreClickAnalytics;

    @NotNull
    private final String learnMoreText;
    private final String title;

    public PriceDropProtectionLoyaltyModel(String str, String str2, @NotNull String learnMoreText, String str3, List<Pair<String, String>> list, Icon icon, EgdsLoyaltyBadge egdsLoyaltyBadge, List<Pair<String, String>> list2) {
        Intrinsics.checkNotNullParameter(learnMoreText, "learnMoreText");
        this.title = str;
        this.description = str2;
        this.learnMoreText = learnMoreText;
        this.learnMoreAccessibility = str3;
        this.learnMoreClickAnalytics = list;
        this.icon = icon;
        this.badge = egdsLoyaltyBadge;
        this.displayAnalytics = list2;
    }

    public static /* synthetic */ PriceDropProtectionLoyaltyModel copy$default(PriceDropProtectionLoyaltyModel priceDropProtectionLoyaltyModel, String str, String str2, String str3, String str4, List list, Icon icon, EgdsLoyaltyBadge egdsLoyaltyBadge, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = priceDropProtectionLoyaltyModel.title;
        }
        if ((i14 & 2) != 0) {
            str2 = priceDropProtectionLoyaltyModel.description;
        }
        if ((i14 & 4) != 0) {
            str3 = priceDropProtectionLoyaltyModel.learnMoreText;
        }
        if ((i14 & 8) != 0) {
            str4 = priceDropProtectionLoyaltyModel.learnMoreAccessibility;
        }
        if ((i14 & 16) != 0) {
            list = priceDropProtectionLoyaltyModel.learnMoreClickAnalytics;
        }
        if ((i14 & 32) != 0) {
            icon = priceDropProtectionLoyaltyModel.icon;
        }
        if ((i14 & 64) != 0) {
            egdsLoyaltyBadge = priceDropProtectionLoyaltyModel.badge;
        }
        if ((i14 & 128) != 0) {
            list2 = priceDropProtectionLoyaltyModel.displayAnalytics;
        }
        EgdsLoyaltyBadge egdsLoyaltyBadge2 = egdsLoyaltyBadge;
        List list3 = list2;
        List list4 = list;
        Icon icon2 = icon;
        return priceDropProtectionLoyaltyModel.copy(str, str2, str3, str4, list4, icon2, egdsLoyaltyBadge2, list3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getLearnMoreText() {
        return this.learnMoreText;
    }

    /* renamed from: component4, reason: from getter */
    public final String getLearnMoreAccessibility() {
        return this.learnMoreAccessibility;
    }

    public final List<Pair<String, String>> component5() {
        return this.learnMoreClickAnalytics;
    }

    /* renamed from: component6, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: component7, reason: from getter */
    public final EgdsLoyaltyBadge getBadge() {
        return this.badge;
    }

    public final List<Pair<String, String>> component8() {
        return this.displayAnalytics;
    }

    @NotNull
    public final PriceDropProtectionLoyaltyModel copy(String title, String description, @NotNull String learnMoreText, String learnMoreAccessibility, List<Pair<String, String>> learnMoreClickAnalytics, Icon icon, EgdsLoyaltyBadge badge, List<Pair<String, String>> displayAnalytics) {
        Intrinsics.checkNotNullParameter(learnMoreText, "learnMoreText");
        return new PriceDropProtectionLoyaltyModel(title, description, learnMoreText, learnMoreAccessibility, learnMoreClickAnalytics, icon, badge, displayAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDropProtectionLoyaltyModel)) {
            return false;
        }
        PriceDropProtectionLoyaltyModel priceDropProtectionLoyaltyModel = (PriceDropProtectionLoyaltyModel) other;
        return Intrinsics.m123810e(this.title, priceDropProtectionLoyaltyModel.title) && Intrinsics.m123810e(this.description, priceDropProtectionLoyaltyModel.description) && Intrinsics.m123810e(this.learnMoreText, priceDropProtectionLoyaltyModel.learnMoreText) && Intrinsics.m123810e(this.learnMoreAccessibility, priceDropProtectionLoyaltyModel.learnMoreAccessibility) && Intrinsics.m123810e(this.learnMoreClickAnalytics, priceDropProtectionLoyaltyModel.learnMoreClickAnalytics) && Intrinsics.m123810e(this.icon, priceDropProtectionLoyaltyModel.icon) && Intrinsics.m123810e(this.badge, priceDropProtectionLoyaltyModel.badge) && Intrinsics.m123810e(this.displayAnalytics, priceDropProtectionLoyaltyModel.displayAnalytics);
    }

    public final EgdsLoyaltyBadge getBadge() {
        return this.badge;
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<Pair<String, String>> getDisplayAnalytics() {
        return this.displayAnalytics;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final String getLearnMoreAccessibility() {
        return this.learnMoreAccessibility;
    }

    public final List<Pair<String, String>> getLearnMoreClickAnalytics() {
        return this.learnMoreClickAnalytics;
    }

    @NotNull
    public final String getLearnMoreText() {
        return this.learnMoreText;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.learnMoreText.hashCode()) * 31;
        String str3 = this.learnMoreAccessibility;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Pair<String, String>> list = this.learnMoreClickAnalytics;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Icon icon = this.icon;
        int iHashCode5 = (iHashCode4 + (icon == null ? 0 : icon.hashCode())) * 31;
        EgdsLoyaltyBadge egdsLoyaltyBadge = this.badge;
        int iHashCode6 = (iHashCode5 + (egdsLoyaltyBadge == null ? 0 : egdsLoyaltyBadge.hashCode())) * 31;
        List<Pair<String, String>> list2 = this.displayAnalytics;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceDropProtectionLoyaltyModel(title=" + this.title + ", description=" + this.description + ", learnMoreText=" + this.learnMoreText + ", learnMoreAccessibility=" + this.learnMoreAccessibility + ", learnMoreClickAnalytics=" + this.learnMoreClickAnalytics + ", icon=" + this.icon + ", badge=" + this.badge + ", displayAnalytics=" + this.displayAnalytics + ")";
    }
}
