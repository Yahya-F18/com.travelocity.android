package jo;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.wh1;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoveryIcon.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001e"}, m122960d2 = {"Ljo/c5;", "Lma/m0;", "", "description", "id", "Lmd0/wh1;", "theme", "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/wh1;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "Lmd0/wh1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/wh1;", "g", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jo.c5, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DiscoveryIcon implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final wh1 theme;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String token;

    public DiscoveryIcon(@NotNull String description, @NotNull String id4, wh1 wh1Var, @NotNull String token) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(token, "token");
        this.description = description;
        this.id = id4;
        this.theme = wh1Var;
        this.token = token;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: c, reason: from getter */
    public final wh1 getTheme() {
        return this.theme;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryIcon)) {
            return false;
        }
        DiscoveryIcon discoveryIcon = (DiscoveryIcon) other;
        return Intrinsics.m123810e(this.description, discoveryIcon.description) && Intrinsics.m123810e(this.id, discoveryIcon.id) && this.theme == discoveryIcon.theme && Intrinsics.m123810e(this.token, discoveryIcon.token);
    }

    public int hashCode() {
        int iHashCode = ((this.description.hashCode() * 31) + this.id.hashCode()) * 31;
        wh1 wh1Var = this.theme;
        return ((iHashCode + (wh1Var == null ? 0 : wh1Var.hashCode())) * 31) + this.token.hashCode();
    }

    @NotNull
    public String toString() {
        return "DiscoveryIcon(description=" + this.description + ", id=" + this.id + ", theme=" + this.theme + ", token=" + this.token + ")";
    }
}
