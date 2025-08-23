package fq1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBadge;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppGrowthSheetData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0013\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lfq1/g;", "", "", "type", "Lge/s;", "badge", "Lfq1/h;", "media", "<init>", "(Ljava/lang/String;Lge/s;Lfq1/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getType", "b", "Lge/s;", "getBadge", "()Lge/s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lfq1/h;", "()Lfq1/h;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fq1.g, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AppGrowthSheetHeaderData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsBadge badge;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AppGrowthSheetHeaderMediaData media;

    public AppGrowthSheetHeaderData(String str, EgdsBadge egdsBadge, AppGrowthSheetHeaderMediaData appGrowthSheetHeaderMediaData) {
        this.type = str;
        this.badge = egdsBadge;
        this.media = appGrowthSheetHeaderMediaData;
    }

    /* renamed from: a, reason: from getter */
    public final AppGrowthSheetHeaderMediaData getMedia() {
        return this.media;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppGrowthSheetHeaderData)) {
            return false;
        }
        AppGrowthSheetHeaderData appGrowthSheetHeaderData = (AppGrowthSheetHeaderData) other;
        return Intrinsics.m123810e(this.type, appGrowthSheetHeaderData.type) && Intrinsics.m123810e(this.badge, appGrowthSheetHeaderData.badge) && Intrinsics.m123810e(this.media, appGrowthSheetHeaderData.media);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        EgdsBadge egdsBadge = this.badge;
        int iHashCode2 = (iHashCode + (egdsBadge == null ? 0 : egdsBadge.hashCode())) * 31;
        AppGrowthSheetHeaderMediaData appGrowthSheetHeaderMediaData = this.media;
        return iHashCode2 + (appGrowthSheetHeaderMediaData != null ? appGrowthSheetHeaderMediaData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AppGrowthSheetHeaderData(type=" + this.type + ", badge=" + this.badge + ", media=" + this.media + ")";
    }
}
