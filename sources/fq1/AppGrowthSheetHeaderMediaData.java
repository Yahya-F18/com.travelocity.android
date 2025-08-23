package fq1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppGrowthSheetData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lfq1/h;", "", "", "type", "Lfq1/j0;", "darkModeResource", "defaultResource", "<init>", "(Ljava/lang/String;Lfq1/j0;Lfq1/j0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getType", "b", "Lfq1/j0;", "()Lfq1/j0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fq1.h, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AppGrowthSheetHeaderMediaData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final AppGrowthSheetShareMedia darkModeResource;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AppGrowthSheetShareMedia defaultResource;

    public AppGrowthSheetHeaderMediaData(String str, AppGrowthSheetShareMedia appGrowthSheetShareMedia, AppGrowthSheetShareMedia appGrowthSheetShareMedia2) {
        this.type = str;
        this.darkModeResource = appGrowthSheetShareMedia;
        this.defaultResource = appGrowthSheetShareMedia2;
    }

    /* renamed from: a, reason: from getter */
    public final AppGrowthSheetShareMedia getDarkModeResource() {
        return this.darkModeResource;
    }

    /* renamed from: b, reason: from getter */
    public final AppGrowthSheetShareMedia getDefaultResource() {
        return this.defaultResource;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppGrowthSheetHeaderMediaData)) {
            return false;
        }
        AppGrowthSheetHeaderMediaData appGrowthSheetHeaderMediaData = (AppGrowthSheetHeaderMediaData) other;
        return Intrinsics.m123810e(this.type, appGrowthSheetHeaderMediaData.type) && Intrinsics.m123810e(this.darkModeResource, appGrowthSheetHeaderMediaData.darkModeResource) && Intrinsics.m123810e(this.defaultResource, appGrowthSheetHeaderMediaData.defaultResource);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AppGrowthSheetShareMedia appGrowthSheetShareMedia = this.darkModeResource;
        int iHashCode2 = (iHashCode + (appGrowthSheetShareMedia == null ? 0 : appGrowthSheetShareMedia.hashCode())) * 31;
        AppGrowthSheetShareMedia appGrowthSheetShareMedia2 = this.defaultResource;
        return iHashCode2 + (appGrowthSheetShareMedia2 != null ? appGrowthSheetShareMedia2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AppGrowthSheetHeaderMediaData(type=" + this.type + ", darkModeResource=" + this.darkModeResource + ", defaultResource=" + this.defaultResource + ")";
    }
}
