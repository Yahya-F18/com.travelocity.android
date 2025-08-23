package ke;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.sn0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsDynamicMapConfig.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b\u0015\u0010\f¨\u0006 "}, m122960d2 = {"Lke/b1;", "Lma/m0;", "", "accessToken", "darkThemeMapId", "mapId", "Lmd0/sn0;", "egdsMapProvider", "externalConfigContent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/sn0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "g", "Lmd0/sn0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/sn0;", "h", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke.b1, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsDynamicMapConfig implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessToken;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String darkThemeMapId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String mapId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final sn0 egdsMapProvider;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String externalConfigContent;

    public EgdsDynamicMapConfig(@NotNull String accessToken, String str, String str2, @NotNull sn0 egdsMapProvider, String str3) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(egdsMapProvider, "egdsMapProvider");
        this.accessToken = accessToken;
        this.darkThemeMapId = str;
        this.mapId = str2;
        this.egdsMapProvider = egdsMapProvider;
        this.externalConfigContent = str3;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* renamed from: b, reason: from getter */
    public final String getDarkThemeMapId() {
        return this.darkThemeMapId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final sn0 getEgdsMapProvider() {
        return this.egdsMapProvider;
    }

    /* renamed from: d, reason: from getter */
    public final String getExternalConfigContent() {
        return this.externalConfigContent;
    }

    /* renamed from: e, reason: from getter */
    public final String getMapId() {
        return this.mapId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsDynamicMapConfig)) {
            return false;
        }
        EgdsDynamicMapConfig egdsDynamicMapConfig = (EgdsDynamicMapConfig) other;
        return Intrinsics.m123810e(this.accessToken, egdsDynamicMapConfig.accessToken) && Intrinsics.m123810e(this.darkThemeMapId, egdsDynamicMapConfig.darkThemeMapId) && Intrinsics.m123810e(this.mapId, egdsDynamicMapConfig.mapId) && this.egdsMapProvider == egdsDynamicMapConfig.egdsMapProvider && Intrinsics.m123810e(this.externalConfigContent, egdsDynamicMapConfig.externalConfigContent);
    }

    public int hashCode() {
        int iHashCode = this.accessToken.hashCode() * 31;
        String str = this.darkThemeMapId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mapId;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.egdsMapProvider.hashCode()) * 31;
        String str3 = this.externalConfigContent;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EgdsDynamicMapConfig(accessToken=" + this.accessToken + ", darkThemeMapId=" + this.darkThemeMapId + ", mapId=" + this.mapId + ", egdsMapProvider=" + this.egdsMapProvider + ", externalConfigContent=" + this.externalConfigContent + ")";
    }
}
