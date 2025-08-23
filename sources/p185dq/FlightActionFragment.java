package p185dq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.oz0;
import org.jetbrains.annotations.NotNull;
import p356jr.ClientSideMerchAnalyticsList;

/* compiled from: FlightActionFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001d#B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0017\u0010 R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Ldq/a;", "Lma/m0;", "Lmd0/oz0;", "displayType", "", "displayAction", "Ldq/a$b;", "relativeURI", "", "Ldq/a$a;", "clientSideAnalyticsList", "<init>", "(Lmd0/oz0;Ljava/lang/String;Ldq/a$b;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/oz0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/oz0;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Ldq/a$b;", "()Ldq/a$b;", "g", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dq.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightActionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final oz0 displayType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String displayAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final RelativeURI relativeURI;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<ClientSideAnalyticsList> clientSideAnalyticsList;

    /* compiled from: FlightActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldq/a$a;", "", "", "__typename", "Ljr/a;", "clientSideMerchAnalyticsList", "<init>", "(Ljava/lang/String;Ljr/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljr/a;", "()Ljr/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.a$a, reason: from toString */
    public static final /* data */ class ClientSideAnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideMerchAnalyticsList clientSideMerchAnalyticsList;

        public ClientSideAnalyticsList(@NotNull String __typename, @NotNull ClientSideMerchAnalyticsList clientSideMerchAnalyticsList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideMerchAnalyticsList, "clientSideMerchAnalyticsList");
            this.__typename = __typename;
            this.clientSideMerchAnalyticsList = clientSideMerchAnalyticsList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideMerchAnalyticsList getClientSideMerchAnalyticsList() {
            return this.clientSideMerchAnalyticsList;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientSideAnalyticsList)) {
                return false;
            }
            ClientSideAnalyticsList clientSideAnalyticsList = (ClientSideAnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, clientSideAnalyticsList.__typename) && Intrinsics.m123810e(this.clientSideMerchAnalyticsList, clientSideAnalyticsList.clientSideMerchAnalyticsList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideMerchAnalyticsList.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientSideAnalyticsList(__typename=" + this.__typename + ", clientSideMerchAnalyticsList=" + this.clientSideMerchAnalyticsList + ")";
        }
    }

    /* compiled from: FlightActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Ldq/a$b;", "", "", "value", "relativePath", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.a$b, reason: from toString */
    public static final /* data */ class RelativeURI {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String relativePath;

        public RelativeURI(@NotNull String value, @NotNull String relativePath) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(relativePath, "relativePath");
            this.value = value;
            this.relativePath = relativePath;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getRelativePath() {
            return this.relativePath;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RelativeURI)) {
                return false;
            }
            RelativeURI relativeURI = (RelativeURI) other;
            return Intrinsics.m123810e(this.value, relativeURI.value) && Intrinsics.m123810e(this.relativePath, relativeURI.relativePath);
        }

        public int hashCode() {
            return (this.value.hashCode() * 31) + this.relativePath.hashCode();
        }

        @NotNull
        public String toString() {
            return "RelativeURI(value=" + this.value + ", relativePath=" + this.relativePath + ")";
        }
    }

    public FlightActionFragment(@NotNull oz0 displayType, @NotNull String displayAction, RelativeURI relativeURI, List<ClientSideAnalyticsList> list) {
        Intrinsics.checkNotNullParameter(displayType, "displayType");
        Intrinsics.checkNotNullParameter(displayAction, "displayAction");
        this.displayType = displayType;
        this.displayAction = displayAction;
        this.relativeURI = relativeURI;
        this.clientSideAnalyticsList = list;
    }

    /* renamed from: a */
    public final List<ClientSideAnalyticsList> m67062a() {
        return this.clientSideAnalyticsList;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDisplayAction() {
        return this.displayAction;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final oz0 getDisplayType() {
        return this.displayType;
    }

    /* renamed from: d, reason: from getter */
    public final RelativeURI getRelativeURI() {
        return this.relativeURI;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightActionFragment)) {
            return false;
        }
        FlightActionFragment flightActionFragment = (FlightActionFragment) other;
        return this.displayType == flightActionFragment.displayType && Intrinsics.m123810e(this.displayAction, flightActionFragment.displayAction) && Intrinsics.m123810e(this.relativeURI, flightActionFragment.relativeURI) && Intrinsics.m123810e(this.clientSideAnalyticsList, flightActionFragment.clientSideAnalyticsList);
    }

    public int hashCode() {
        int iHashCode = ((this.displayType.hashCode() * 31) + this.displayAction.hashCode()) * 31;
        RelativeURI relativeURI = this.relativeURI;
        int iHashCode2 = (iHashCode + (relativeURI == null ? 0 : relativeURI.hashCode())) * 31;
        List<ClientSideAnalyticsList> list = this.clientSideAnalyticsList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightActionFragment(displayType=" + this.displayType + ", displayAction=" + this.displayAction + ", relativeURI=" + this.relativeURI + ", clientSideAnalyticsList=" + this.clientSideAnalyticsList + ")";
    }
}
