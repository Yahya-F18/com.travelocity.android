package com.expedia.p125lx.infosite.price;

import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityPrice;

/* compiled from: PriceDisplayInfo.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0018\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJP\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\"\u0010\rR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b%\u0010\r¨\u0006&"}, m122960d2 = {"Lcom/expedia/lx/infosite/price/PriceDisplayInfo;", "", "", "title", "Lwk/g6;", "priceObject", PillElement.JSON_PROPERTY_LABEL, "", "priceDescription", "activityLoyaltyPoints", "<init>", "(Ljava/lang/String;Lwk/g6;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lwk/g6;", "component3", "component4", "()Ljava/util/List;", "component5", "copy", "(Ljava/lang/String;Lwk/g6;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/expedia/lx/infosite/price/PriceDisplayInfo;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "Lwk/g6;", "getPriceObject", "getLabel", "Ljava/util/List;", "getPriceDescription", "getActivityLoyaltyPoints", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PriceDisplayInfo {
    public static final int $stable = 8;
    private final String activityLoyaltyPoints;
    private final String label;
    private final List<String> priceDescription;
    private final ActivityPrice priceObject;

    @NotNull
    private final String title;

    public PriceDisplayInfo(@NotNull String title, ActivityPrice activityPrice, String str, List<String> list, String str2) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.priceObject = activityPrice;
        this.label = str;
        this.priceDescription = list;
        this.activityLoyaltyPoints = str2;
    }

    public static /* synthetic */ PriceDisplayInfo copy$default(PriceDisplayInfo priceDisplayInfo, String str, ActivityPrice activityPrice, String str2, List list, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = priceDisplayInfo.title;
        }
        if ((i14 & 2) != 0) {
            activityPrice = priceDisplayInfo.priceObject;
        }
        if ((i14 & 4) != 0) {
            str2 = priceDisplayInfo.label;
        }
        if ((i14 & 8) != 0) {
            list = priceDisplayInfo.priceDescription;
        }
        if ((i14 & 16) != 0) {
            str3 = priceDisplayInfo.activityLoyaltyPoints;
        }
        String str4 = str3;
        String str5 = str2;
        return priceDisplayInfo.copy(str, activityPrice, str5, list, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final ActivityPrice getPriceObject() {
        return this.priceObject;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final List<String> component4() {
        return this.priceDescription;
    }

    /* renamed from: component5, reason: from getter */
    public final String getActivityLoyaltyPoints() {
        return this.activityLoyaltyPoints;
    }

    @NotNull
    public final PriceDisplayInfo copy(@NotNull String title, ActivityPrice priceObject, String label, List<String> priceDescription, String activityLoyaltyPoints) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new PriceDisplayInfo(title, priceObject, label, priceDescription, activityLoyaltyPoints);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDisplayInfo)) {
            return false;
        }
        PriceDisplayInfo priceDisplayInfo = (PriceDisplayInfo) other;
        return Intrinsics.m123810e(this.title, priceDisplayInfo.title) && Intrinsics.m123810e(this.priceObject, priceDisplayInfo.priceObject) && Intrinsics.m123810e(this.label, priceDisplayInfo.label) && Intrinsics.m123810e(this.priceDescription, priceDisplayInfo.priceDescription) && Intrinsics.m123810e(this.activityLoyaltyPoints, priceDisplayInfo.activityLoyaltyPoints);
    }

    public final String getActivityLoyaltyPoints() {
        return this.activityLoyaltyPoints;
    }

    public final String getLabel() {
        return this.label;
    }

    public final List<String> getPriceDescription() {
        return this.priceDescription;
    }

    public final ActivityPrice getPriceObject() {
        return this.priceObject;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        ActivityPrice activityPrice = this.priceObject;
        int iHashCode2 = (iHashCode + (activityPrice == null ? 0 : activityPrice.hashCode())) * 31;
        String str = this.label;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.priceDescription;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.activityLoyaltyPoints;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceDisplayInfo(title=" + this.title + ", priceObject=" + this.priceObject + ", label=" + this.label + ", priceDescription=" + this.priceDescription + ", activityLoyaltyPoints=" + this.activityLoyaltyPoints + ")";
    }
}
