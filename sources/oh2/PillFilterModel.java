package oh2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PillFilterModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJF\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b\u001c\u0010!¨\u0006\""}, m122960d2 = {"Loh2/a;", "", "", "name", "matchId", "", "isSelected", "Lke/l;", "selectAnalytics", "deselectAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLke/l;Lke/l;)V", "h", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;ZLke/l;Lke/l;)Loh2/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "g", "Lke/l;", PhoneLaunchActivity.TAG, "()Lke/l;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oh2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PillFilterModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String matchId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isSelected;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics selectAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics deselectAnalytics;

    public PillFilterModel(@NotNull String name, @NotNull String matchId, boolean z14, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(matchId, "matchId");
        this.name = name;
        this.matchId = matchId;
        this.isSelected = z14;
        this.selectAnalytics = clientSideAnalytics;
        this.deselectAnalytics = clientSideAnalytics2;
    }

    /* renamed from: b */
    public static /* synthetic */ PillFilterModel m179642b(PillFilterModel pillFilterModel, String str, String str2, boolean z14, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = pillFilterModel.name;
        }
        if ((i14 & 2) != 0) {
            str2 = pillFilterModel.matchId;
        }
        if ((i14 & 4) != 0) {
            z14 = pillFilterModel.isSelected;
        }
        if ((i14 & 8) != 0) {
            clientSideAnalytics = pillFilterModel.selectAnalytics;
        }
        if ((i14 & 16) != 0) {
            clientSideAnalytics2 = pillFilterModel.deselectAnalytics;
        }
        ClientSideAnalytics clientSideAnalytics3 = clientSideAnalytics2;
        boolean z15 = z14;
        return pillFilterModel.m179643a(str, str2, z15, clientSideAnalytics, clientSideAnalytics3);
    }

    @NotNull
    /* renamed from: a */
    public final PillFilterModel m179643a(@NotNull String name, @NotNull String matchId, boolean isSelected, ClientSideAnalytics selectAnalytics, ClientSideAnalytics deselectAnalytics) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(matchId, "matchId");
        return new PillFilterModel(name, matchId, isSelected, selectAnalytics, deselectAnalytics);
    }

    /* renamed from: c, reason: from getter */
    public final ClientSideAnalytics getDeselectAnalytics() {
        return this.deselectAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getMatchId() {
        return this.matchId;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PillFilterModel)) {
            return false;
        }
        PillFilterModel pillFilterModel = (PillFilterModel) other;
        return Intrinsics.m123810e(this.name, pillFilterModel.name) && Intrinsics.m123810e(this.matchId, pillFilterModel.matchId) && this.isSelected == pillFilterModel.isSelected && Intrinsics.m123810e(this.selectAnalytics, pillFilterModel.selectAnalytics) && Intrinsics.m123810e(this.deselectAnalytics, pillFilterModel.deselectAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final ClientSideAnalytics getSelectAnalytics() {
        return this.selectAnalytics;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* renamed from: h */
    public final boolean m179649h() {
        return this.name.length() > 0 || this.matchId.length() > 0;
    }

    public int hashCode() {
        int iHashCode = ((((this.name.hashCode() * 31) + this.matchId.hashCode()) * 31) + Boolean.hashCode(this.isSelected)) * 31;
        ClientSideAnalytics clientSideAnalytics = this.selectAnalytics;
        int iHashCode2 = (iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.deselectAnalytics;
        return iHashCode2 + (clientSideAnalytics2 != null ? clientSideAnalytics2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PillFilterModel(name=" + this.name + ", matchId=" + this.matchId + ", isSelected=" + this.isSelected + ", selectAnalytics=" + this.selectAnalytics + ", deselectAnalytics=" + this.deselectAnalytics + ")";
    }
}
