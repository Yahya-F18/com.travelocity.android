package yq1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: DynamicMapEvents.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u000eR!\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010 ¨\u0006!"}, m122960d2 = {"Lyq1/b;", "", "", "actionLocation", "pageName", "Lmd0/xx1;", "pageProductLine", "productType", "selectionId", "Lkotlin/Function0;", "regionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/xx1;", "()Lmd0/xx1;", "d", "e", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yq1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DynamicMapEventMetadata {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String actionLocation;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pageName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final xx1 pageProductLine;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String productType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String selectionId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Function0<String> regionId;

    public DynamicMapEventMetadata(@NotNull String actionLocation, @NotNull String pageName, xx1 xx1Var, @NotNull String productType, String str, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(actionLocation, "actionLocation");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(productType, "productType");
        this.actionLocation = actionLocation;
        this.pageName = pageName;
        this.pageProductLine = xx1Var;
        this.productType = productType;
        this.selectionId = str;
        this.regionId = function0;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getActionLocation() {
        return this.actionLocation;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    /* renamed from: c, reason: from getter */
    public final xx1 getPageProductLine() {
        return this.pageProductLine;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    /* renamed from: e */
    public final Function0<String> m269744e() {
        return this.regionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicMapEventMetadata)) {
            return false;
        }
        DynamicMapEventMetadata dynamicMapEventMetadata = (DynamicMapEventMetadata) other;
        return Intrinsics.m123810e(this.actionLocation, dynamicMapEventMetadata.actionLocation) && Intrinsics.m123810e(this.pageName, dynamicMapEventMetadata.pageName) && this.pageProductLine == dynamicMapEventMetadata.pageProductLine && Intrinsics.m123810e(this.productType, dynamicMapEventMetadata.productType) && Intrinsics.m123810e(this.selectionId, dynamicMapEventMetadata.selectionId) && Intrinsics.m123810e(this.regionId, dynamicMapEventMetadata.regionId);
    }

    /* renamed from: f, reason: from getter */
    public final String getSelectionId() {
        return this.selectionId;
    }

    public int hashCode() {
        int iHashCode = ((this.actionLocation.hashCode() * 31) + this.pageName.hashCode()) * 31;
        xx1 xx1Var = this.pageProductLine;
        int iHashCode2 = (((iHashCode + (xx1Var == null ? 0 : xx1Var.hashCode())) * 31) + this.productType.hashCode()) * 31;
        String str = this.selectionId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Function0<String> function0 = this.regionId;
        return iHashCode3 + (function0 != null ? function0.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DynamicMapEventMetadata(actionLocation=" + this.actionLocation + ", pageName=" + this.pageName + ", pageProductLine=" + this.pageProductLine + ", productType=" + this.productType + ", selectionId=" + this.selectionId + ", regionId=" + this.regionId + ")";
    }

    public /* synthetic */ DynamicMapEventMetadata(String str, String str2, xx1 xx1Var, String str3, String str4, Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : xx1Var, str3, (i14 & 16) != 0 ? null : str4, (i14 & 32) != 0 ? null : function0);
    }
}
