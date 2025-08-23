package ke;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClientSideIncludeURLsAnalytics.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lke/s;", "Lma/m0;", "", "__typename", "", "urls", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke.s, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class ClientSideIncludeURLsAnalytics implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<String> urls;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics clientSideAnalytics;

    public ClientSideIncludeURLsAnalytics(@NotNull String __typename, List<String> list, @NotNull ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
        this.__typename = __typename;
        this.urls = list;
        this.clientSideAnalytics = clientSideAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getClientSideAnalytics() {
        return this.clientSideAnalytics;
    }

    /* renamed from: b */
    public final List<String> m120889b() {
        return this.urls;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientSideIncludeURLsAnalytics)) {
            return false;
        }
        ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics = (ClientSideIncludeURLsAnalytics) other;
        return Intrinsics.m123810e(this.__typename, clientSideIncludeURLsAnalytics.__typename) && Intrinsics.m123810e(this.urls, clientSideIncludeURLsAnalytics.urls) && Intrinsics.m123810e(this.clientSideAnalytics, clientSideIncludeURLsAnalytics.clientSideAnalytics);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        List<String> list = this.urls;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.clientSideAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClientSideIncludeURLsAnalytics(__typename=" + this.__typename + ", urls=" + this.urls + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
    }
}
