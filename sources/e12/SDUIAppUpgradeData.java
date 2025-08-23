package e12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIAppUpgradeData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Le12/d;", "", "Le12/c;", "recommendedUpdateData", "Le12/b;", "forceUpgradeData", "<init>", "(Le12/c;Le12/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Le12/c;", "b", "()Le12/c;", "Le12/b;", "()Le12/b;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e12.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SDUIAppUpgradeData {

    /* renamed from: c */
    public static final int f83604c = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final RecommendedUpdateBannerModel recommendedUpdateData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ForceUpgradeScreenModel forceUpgradeData;

    /* JADX WARN: Multi-variable type inference failed */
    public SDUIAppUpgradeData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final ForceUpgradeScreenModel getForceUpgradeData() {
        return this.forceUpgradeData;
    }

    /* renamed from: b, reason: from getter */
    public final RecommendedUpdateBannerModel getRecommendedUpdateData() {
        return this.recommendedUpdateData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIAppUpgradeData)) {
            return false;
        }
        SDUIAppUpgradeData sDUIAppUpgradeData = (SDUIAppUpgradeData) other;
        return Intrinsics.m123810e(this.recommendedUpdateData, sDUIAppUpgradeData.recommendedUpdateData) && Intrinsics.m123810e(this.forceUpgradeData, sDUIAppUpgradeData.forceUpgradeData);
    }

    public int hashCode() {
        RecommendedUpdateBannerModel recommendedUpdateBannerModel = this.recommendedUpdateData;
        int iHashCode = (recommendedUpdateBannerModel == null ? 0 : recommendedUpdateBannerModel.hashCode()) * 31;
        ForceUpgradeScreenModel forceUpgradeScreenModel = this.forceUpgradeData;
        return iHashCode + (forceUpgradeScreenModel != null ? forceUpgradeScreenModel.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIAppUpgradeData(recommendedUpdateData=" + this.recommendedUpdateData + ", forceUpgradeData=" + this.forceUpgradeData + ")";
    }

    public SDUIAppUpgradeData(RecommendedUpdateBannerModel recommendedUpdateBannerModel, ForceUpgradeScreenModel forceUpgradeScreenModel) {
        this.recommendedUpdateData = recommendedUpdateBannerModel;
        this.forceUpgradeData = forceUpgradeScreenModel;
    }

    public /* synthetic */ SDUIAppUpgradeData(RecommendedUpdateBannerModel recommendedUpdateBannerModel, ForceUpgradeScreenModel forceUpgradeScreenModel, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : recommendedUpdateBannerModel, (i14 & 2) != 0 ? null : forceUpgradeScreenModel);
    }
}
