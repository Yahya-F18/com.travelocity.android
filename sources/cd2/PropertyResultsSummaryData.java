package cd2;

import ac2.ShopWithPointsToggleData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchQuery;

/* compiled from: LodgingPropertyListingData.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0002\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\"\u001a\u0004\b\u001e\u0010\u0012R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b \u0010#\u001a\u0004\b$\u0010%R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b\u001a\u0010\u001dR\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001b\u001a\u0004\b'\u0010\u001d¨\u0006("}, m122960d2 = {"Lcd2/m1;", "", "", "Lcd2/e1;", "headerMessages", "Lac2/b;", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "", "header", "Liv/b$n0;", "shoppingJoinListContainer", "Liv/b$d;", "contents", "Liv/b$m0;", "shoppingInvokeFunctionParams", "<init>", "(Ljava/util/List;Lac2/b;Ljava/lang/String;Liv/b$n0;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "b", "Lac2/b;", "d", "()Lac2/b;", "Ljava/lang/String;", "Liv/b$n0;", "e", "()Liv/b$n0;", PhoneLaunchActivity.TAG, "getShoppingInvokeFunctionParams", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.m1, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PropertyResultsSummaryData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AbstractC7893e1> headerMessages;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ShopWithPointsToggleData shopWithPoints;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String header;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final PropertySearchQuery.ShoppingJoinListContainer shoppingJoinListContainer;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<PropertySearchQuery.Content> contents;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<PropertySearchQuery.ShoppingInvokeFunctionParam> shoppingInvokeFunctionParams;

    /* JADX WARN: Multi-variable type inference failed */
    public PropertyResultsSummaryData(@NotNull List<? extends AbstractC7893e1> headerMessages, ShopWithPointsToggleData shopWithPointsToggleData, String str, PropertySearchQuery.ShoppingJoinListContainer shoppingJoinListContainer, List<PropertySearchQuery.Content> list, List<PropertySearchQuery.ShoppingInvokeFunctionParam> list2) {
        Intrinsics.checkNotNullParameter(headerMessages, "headerMessages");
        this.headerMessages = headerMessages;
        this.shopWithPoints = shopWithPointsToggleData;
        this.header = str;
        this.shoppingJoinListContainer = shoppingJoinListContainer;
        this.contents = list;
        this.shoppingInvokeFunctionParams = list2;
    }

    /* renamed from: a */
    public final List<PropertySearchQuery.Content> m32579a() {
        return this.contents;
    }

    /* renamed from: b, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    /* renamed from: c */
    public final List<AbstractC7893e1> m32581c() {
        return this.headerMessages;
    }

    /* renamed from: d, reason: from getter */
    public final ShopWithPointsToggleData getShopWithPoints() {
        return this.shopWithPoints;
    }

    /* renamed from: e, reason: from getter */
    public final PropertySearchQuery.ShoppingJoinListContainer getShoppingJoinListContainer() {
        return this.shoppingJoinListContainer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyResultsSummaryData)) {
            return false;
        }
        PropertyResultsSummaryData propertyResultsSummaryData = (PropertyResultsSummaryData) other;
        return Intrinsics.m123810e(this.headerMessages, propertyResultsSummaryData.headerMessages) && Intrinsics.m123810e(this.shopWithPoints, propertyResultsSummaryData.shopWithPoints) && Intrinsics.m123810e(this.header, propertyResultsSummaryData.header) && Intrinsics.m123810e(this.shoppingJoinListContainer, propertyResultsSummaryData.shoppingJoinListContainer) && Intrinsics.m123810e(this.contents, propertyResultsSummaryData.contents) && Intrinsics.m123810e(this.shoppingInvokeFunctionParams, propertyResultsSummaryData.shoppingInvokeFunctionParams);
    }

    public int hashCode() {
        int iHashCode = this.headerMessages.hashCode() * 31;
        ShopWithPointsToggleData shopWithPointsToggleData = this.shopWithPoints;
        int iHashCode2 = (iHashCode + (shopWithPointsToggleData == null ? 0 : shopWithPointsToggleData.hashCode())) * 31;
        String str = this.header;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        PropertySearchQuery.ShoppingJoinListContainer shoppingJoinListContainer = this.shoppingJoinListContainer;
        int iHashCode4 = (iHashCode3 + (shoppingJoinListContainer == null ? 0 : shoppingJoinListContainer.hashCode())) * 31;
        List<PropertySearchQuery.Content> list = this.contents;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<PropertySearchQuery.ShoppingInvokeFunctionParam> list2 = this.shoppingInvokeFunctionParams;
        return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PropertyResultsSummaryData(headerMessages=" + this.headerMessages + ", shopWithPoints=" + this.shopWithPoints + ", header=" + this.header + ", shoppingJoinListContainer=" + this.shoppingJoinListContainer + ", contents=" + this.contents + ", shoppingInvokeFunctionParams=" + this.shoppingInvokeFunctionParams + ")";
    }
}
