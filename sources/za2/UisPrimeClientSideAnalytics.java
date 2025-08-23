package za2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClientSideAnalytics.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lza2/r;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "", "Lza2/j;", "uisPrimeMessages", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: za2.r, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class UisPrimeClientSideAnalytics {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String referrerId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EgUisMicroMessage> uisPrimeMessages;

    public UisPrimeClientSideAnalytics(@NotNull String linkName, @NotNull String referrerId, @NotNull List<EgUisMicroMessage> uisPrimeMessages) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        Intrinsics.checkNotNullParameter(uisPrimeMessages, "uisPrimeMessages");
        this.linkName = linkName;
        this.referrerId = referrerId;
        this.uisPrimeMessages = uisPrimeMessages;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    @NotNull
    /* renamed from: c */
    public final List<EgUisMicroMessage> m273013c() {
        return this.uisPrimeMessages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UisPrimeClientSideAnalytics)) {
            return false;
        }
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = (UisPrimeClientSideAnalytics) other;
        return Intrinsics.m123810e(this.linkName, uisPrimeClientSideAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, uisPrimeClientSideAnalytics.referrerId) && Intrinsics.m123810e(this.uisPrimeMessages, uisPrimeClientSideAnalytics.uisPrimeMessages);
    }

    public int hashCode() {
        return (((this.linkName.hashCode() * 31) + this.referrerId.hashCode()) * 31) + this.uisPrimeMessages.hashCode();
    }

    @NotNull
    public String toString() {
        return "UisPrimeClientSideAnalytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", uisPrimeMessages=" + this.uisPrimeMessages + ")";
    }
}
