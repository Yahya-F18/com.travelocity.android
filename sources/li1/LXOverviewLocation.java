package li1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.ActivityOverviewQuery;

/* compiled from: LXOverviewDataModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 ¨\u0006#"}, m122960d2 = {"Lli1/g;", "", "", "Lsk/e$c;", "contents", "Lsk/e$i;", "map", "Lke/l;", "clientSideAnalytics", "triggerClientSideAnalytics", "<init>", "(Ljava/util/List;Lsk/e$i;Lke/l;Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "getContents", "()Ljava/util/List;", "b", "Lsk/e$i;", "()Lsk/e$i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/l;", "getClientSideAnalytics", "()Lke/l;", "d", "getTriggerClientSideAnalytics", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: li1.g, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LXOverviewLocation {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List<ActivityOverviewQuery.Content> contents;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ActivityOverviewQuery.Map map;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clientSideAnalytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics triggerClientSideAnalytics;

    public LXOverviewLocation(List<ActivityOverviewQuery.Content> list, ActivityOverviewQuery.Map map, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2) {
        this.contents = list;
        this.map = map;
        this.clientSideAnalytics = clientSideAnalytics;
        this.triggerClientSideAnalytics = clientSideAnalytics2;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityOverviewQuery.Map getMap() {
        return this.map;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXOverviewLocation)) {
            return false;
        }
        LXOverviewLocation lXOverviewLocation = (LXOverviewLocation) other;
        return Intrinsics.m123810e(this.contents, lXOverviewLocation.contents) && Intrinsics.m123810e(this.map, lXOverviewLocation.map) && Intrinsics.m123810e(this.clientSideAnalytics, lXOverviewLocation.clientSideAnalytics) && Intrinsics.m123810e(this.triggerClientSideAnalytics, lXOverviewLocation.triggerClientSideAnalytics);
    }

    public int hashCode() {
        List<ActivityOverviewQuery.Content> list = this.contents;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        ActivityOverviewQuery.Map map = this.map;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
        int iHashCode3 = (iHashCode2 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.triggerClientSideAnalytics;
        return iHashCode3 + (clientSideAnalytics2 != null ? clientSideAnalytics2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LXOverviewLocation(contents=" + this.contents + ", map=" + this.map + ", clientSideAnalytics=" + this.clientSideAnalytics + ", triggerClientSideAnalytics=" + this.triggerClientSideAnalytics + ")";
    }
}
