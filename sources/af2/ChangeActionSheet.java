package af2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingSummarySectionsData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Laf2/b;", "", "Laf2/c;", "clientSideAnalytics", "", "closeText", "Laf2/x;", "moreDetailsTrigger", "<init>", "(Laf2/c;Ljava/lang/String;Laf2/x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Laf2/c;", "getClientSideAnalytics", "()Laf2/c;", "b", "Ljava/lang/String;", "getCloseText", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Laf2/x;", "getMoreDetailsTrigger", "()Laf2/x;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: af2.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ChangeActionSheet {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clientSideAnalytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String closeText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final MoreDetailsTrigger moreDetailsTrigger;

    public ChangeActionSheet(ClientSideAnalytics clientSideAnalytics, String str, MoreDetailsTrigger moreDetailsTrigger) {
        this.clientSideAnalytics = clientSideAnalytics;
        this.closeText = str;
        this.moreDetailsTrigger = moreDetailsTrigger;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChangeActionSheet)) {
            return false;
        }
        ChangeActionSheet changeActionSheet = (ChangeActionSheet) other;
        return Intrinsics.m123810e(this.clientSideAnalytics, changeActionSheet.clientSideAnalytics) && Intrinsics.m123810e(this.closeText, changeActionSheet.closeText) && Intrinsics.m123810e(this.moreDetailsTrigger, changeActionSheet.moreDetailsTrigger);
    }

    public int hashCode() {
        ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
        int iHashCode = (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode()) * 31;
        String str = this.closeText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        MoreDetailsTrigger moreDetailsTrigger = this.moreDetailsTrigger;
        return iHashCode2 + (moreDetailsTrigger != null ? moreDetailsTrigger.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ChangeActionSheet(clientSideAnalytics=" + this.clientSideAnalytics + ", closeText=" + this.closeText + ", moreDetailsTrigger=" + this.moreDetailsTrigger + ")";
    }
}
