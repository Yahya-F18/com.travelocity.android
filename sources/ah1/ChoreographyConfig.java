package ah1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChoreographyConfig.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0013\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lah1/d;", "", "", "enableChoreography", "hideLoading", "refreshKey", "Lah1/r;", "contentAnimation", "<init>", "(ZZLjava/lang/Object;Lah1/r;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "Lah1/r;", "()Lah1/r;", "choreography_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ah1.d, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ChoreographyConfig {

    /* renamed from: e */
    public static final int f4220e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean enableChoreography;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean hideLoading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Object refreshKey;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC0875r contentAnimation;

    public ChoreographyConfig() {
        this(false, false, null, null, 15, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC0875r getContentAnimation() {
        return this.contentAnimation;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getEnableChoreography() {
        return this.enableChoreography;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getHideLoading() {
        return this.hideLoading;
    }

    /* renamed from: d, reason: from getter */
    public final Object getRefreshKey() {
        return this.refreshKey;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChoreographyConfig)) {
            return false;
        }
        ChoreographyConfig choreographyConfig = (ChoreographyConfig) other;
        return this.enableChoreography == choreographyConfig.enableChoreography && this.hideLoading == choreographyConfig.hideLoading && Intrinsics.m123810e(this.refreshKey, choreographyConfig.refreshKey) && this.contentAnimation == choreographyConfig.contentAnimation;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.enableChoreography) * 31) + Boolean.hashCode(this.hideLoading)) * 31;
        Object obj = this.refreshKey;
        return ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.contentAnimation.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChoreographyConfig(enableChoreography=" + this.enableChoreography + ", hideLoading=" + this.hideLoading + ", refreshKey=" + this.refreshKey + ", contentAnimation=" + this.contentAnimation + ")";
    }

    public ChoreographyConfig(boolean z14, boolean z15, Object obj, @NotNull EnumC0875r contentAnimation) {
        Intrinsics.checkNotNullParameter(contentAnimation, "contentAnimation");
        this.enableChoreography = z14;
        this.hideLoading = z15;
        this.refreshKey = obj;
        this.contentAnimation = contentAnimation;
    }

    public /* synthetic */ ChoreographyConfig(boolean z14, boolean z15, Object obj, EnumC0875r enumC0875r, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? null : obj, (i14 & 8) != 0 ? EnumC0875r.f4276e : enumC0875r);
    }
}
