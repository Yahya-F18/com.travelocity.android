package vx2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacChatModels.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ8\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0018\u0010\f¨\u0006\u0019"}, m122960d2 = {"Lvx2/c;", "", "", "seemOffline", "checkConnection", "lostConnection", "tryToReconnect", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lvx2/c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.c, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class BannerData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String seemOffline;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checkConnection;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String lostConnection;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tryToReconnect;

    public BannerData(@NotNull String seemOffline, @NotNull String checkConnection, @NotNull String lostConnection, @NotNull String tryToReconnect) {
        Intrinsics.checkNotNullParameter(seemOffline, "seemOffline");
        Intrinsics.checkNotNullParameter(checkConnection, "checkConnection");
        Intrinsics.checkNotNullParameter(lostConnection, "lostConnection");
        Intrinsics.checkNotNullParameter(tryToReconnect, "tryToReconnect");
        this.seemOffline = seemOffline;
        this.checkConnection = checkConnection;
        this.lostConnection = lostConnection;
        this.tryToReconnect = tryToReconnect;
    }

    @NotNull
    /* renamed from: a */
    public final BannerData m246452a(@NotNull String seemOffline, @NotNull String checkConnection, @NotNull String lostConnection, @NotNull String tryToReconnect) {
        Intrinsics.checkNotNullParameter(seemOffline, "seemOffline");
        Intrinsics.checkNotNullParameter(checkConnection, "checkConnection");
        Intrinsics.checkNotNullParameter(lostConnection, "lostConnection");
        Intrinsics.checkNotNullParameter(tryToReconnect, "tryToReconnect");
        return new BannerData(seemOffline, checkConnection, lostConnection, tryToReconnect);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getCheckConnection() {
        return this.checkConnection;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLostConnection() {
        return this.lostConnection;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getSeemOffline() {
        return this.seemOffline;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTryToReconnect() {
        return this.tryToReconnect;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BannerData)) {
            return false;
        }
        BannerData bannerData = (BannerData) other;
        return Intrinsics.m123810e(this.seemOffline, bannerData.seemOffline) && Intrinsics.m123810e(this.checkConnection, bannerData.checkConnection) && Intrinsics.m123810e(this.lostConnection, bannerData.lostConnection) && Intrinsics.m123810e(this.tryToReconnect, bannerData.tryToReconnect);
    }

    public int hashCode() {
        return (((((this.seemOffline.hashCode() * 31) + this.checkConnection.hashCode()) * 31) + this.lostConnection.hashCode()) * 31) + this.tryToReconnect.hashCode();
    }

    @NotNull
    public String toString() {
        return "BannerData(seemOffline=" + this.seemOffline + ", checkConnection=" + this.checkConnection + ", lostConnection=" + this.lostConnection + ", tryToReconnect=" + this.tryToReconnect + ")";
    }
}
