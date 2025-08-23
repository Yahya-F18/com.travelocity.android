package we2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import ge.EgdsStandardMessagingCard;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SoldOutData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lwe2/e;", "", "Lge/m1;", "egdsButton", "Lke/n;", "analytics", "Lge/b8;", "content", "<init>", "(Lge/m1;Lke/n;Lge/b8;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/m1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/m1;", "b", "Lke/n;", "()Lke/n;", "Lge/b8;", "()Lge/b8;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: we2.e, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SoldOutData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsButton egdsButton;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ClientSideImpressionEventAnalytics analytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EgdsStandardMessagingCard content;

    public SoldOutData(EgdsButton egdsButton, ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, EgdsStandardMessagingCard egdsStandardMessagingCard) {
        this.egdsButton = egdsButton;
        this.analytics = clientSideImpressionEventAnalytics;
        this.content = egdsStandardMessagingCard;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideImpressionEventAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsStandardMessagingCard getContent() {
        return this.content;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsButton getEgdsButton() {
        return this.egdsButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SoldOutData)) {
            return false;
        }
        SoldOutData soldOutData = (SoldOutData) other;
        return Intrinsics.m123810e(this.egdsButton, soldOutData.egdsButton) && Intrinsics.m123810e(this.analytics, soldOutData.analytics) && Intrinsics.m123810e(this.content, soldOutData.content);
    }

    public int hashCode() {
        EgdsButton egdsButton = this.egdsButton;
        int iHashCode = (egdsButton == null ? 0 : egdsButton.hashCode()) * 31;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = this.analytics;
        int iHashCode2 = (iHashCode + (clientSideImpressionEventAnalytics == null ? 0 : clientSideImpressionEventAnalytics.hashCode())) * 31;
        EgdsStandardMessagingCard egdsStandardMessagingCard = this.content;
        return iHashCode2 + (egdsStandardMessagingCard != null ? egdsStandardMessagingCard.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SoldOutData(egdsButton=" + this.egdsButton + ", analytics=" + this.analytics + ", content=" + this.content + ")";
    }
}
