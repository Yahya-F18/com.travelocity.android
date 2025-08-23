package s30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsInviteAction.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ls30/od;", "Lma/m0;", "Ls30/od$a;", "overview", "", "", "inputIds", "<init>", "(Ls30/od$a;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ls30/od$a;", "b", "()Ls30/od$a;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.od, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsInviteAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Overview overview;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> inputIds;

    /* compiled from: TripsInviteAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Ls30/od$a;", "", "", "tripViewId", "filter", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.od$a, reason: from toString */
    public static final /* data */ class Overview {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String tripViewId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String filter;

        public Overview(@NotNull String tripViewId, String str) {
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            this.tripViewId = tripViewId;
            this.filter = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getFilter() {
            return this.filter;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTripViewId() {
            return this.tripViewId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Overview)) {
                return false;
            }
            Overview overview = (Overview) other;
            return Intrinsics.m123810e(this.tripViewId, overview.tripViewId) && Intrinsics.m123810e(this.filter, overview.filter);
        }

        public int hashCode() {
            int iHashCode = this.tripViewId.hashCode() * 31;
            String str = this.filter;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Overview(tripViewId=" + this.tripViewId + ", filter=" + this.filter + ")";
        }
    }

    public TripsInviteAction(@NotNull Overview overview, @NotNull List<String> inputIds) {
        Intrinsics.checkNotNullParameter(overview, "overview");
        Intrinsics.checkNotNullParameter(inputIds, "inputIds");
        this.overview = overview;
        this.inputIds = inputIds;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m211972a() {
        return this.inputIds;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Overview getOverview() {
        return this.overview;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsInviteAction)) {
            return false;
        }
        TripsInviteAction tripsInviteAction = (TripsInviteAction) other;
        return Intrinsics.m123810e(this.overview, tripsInviteAction.overview) && Intrinsics.m123810e(this.inputIds, tripsInviteAction.inputIds);
    }

    public int hashCode() {
        return (this.overview.hashCode() * 31) + this.inputIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsInviteAction(overview=" + this.overview + ", inputIds=" + this.inputIds + ")";
    }
}
