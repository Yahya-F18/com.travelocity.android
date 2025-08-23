package eb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OpenDialogAction.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u0019\u001a\u0004\b(\u0010\u0010R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Leb2/i0;", "", "", "id", "description", "Leb2/f0;", "size", "token", "Leb2/h0;", "theme", "title", "Leb2/g0;", "spotLight", "<init>", "(Ljava/lang/String;Ljava/lang/String;Leb2/f0;Ljava/lang/String;Leb2/h0;Ljava/lang/String;Leb2/g0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getId", "b", "getDescription", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Leb2/f0;", "getSize", "()Leb2/f0;", "d", "getToken", "e", "Leb2/h0;", "getTheme", "()Leb2/h0;", PhoneLaunchActivity.TAG, "getTitle", "g", "Leb2/g0;", "getSpotLight", "()Leb2/g0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.i0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsIconVM {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EnumC24440f0 size;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String token;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EnumC24444h0 theme;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EnumC24442g0 spotLight;

    public TripsIconVM(@NotNull String id4, @NotNull String description, EnumC24440f0 enumC24440f0, @NotNull String token, EnumC24444h0 enumC24444h0, String str, EnumC24442g0 enumC24442g0) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(token, "token");
        this.id = id4;
        this.description = description;
        this.size = enumC24440f0;
        this.token = token;
        this.theme = enumC24444h0;
        this.title = str;
        this.spotLight = enumC24442g0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsIconVM)) {
            return false;
        }
        TripsIconVM tripsIconVM = (TripsIconVM) other;
        return Intrinsics.m123810e(this.id, tripsIconVM.id) && Intrinsics.m123810e(this.description, tripsIconVM.description) && this.size == tripsIconVM.size && Intrinsics.m123810e(this.token, tripsIconVM.token) && this.theme == tripsIconVM.theme && Intrinsics.m123810e(this.title, tripsIconVM.title) && this.spotLight == tripsIconVM.spotLight;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.description.hashCode()) * 31;
        EnumC24440f0 enumC24440f0 = this.size;
        int iHashCode2 = (((iHashCode + (enumC24440f0 == null ? 0 : enumC24440f0.hashCode())) * 31) + this.token.hashCode()) * 31;
        EnumC24444h0 enumC24444h0 = this.theme;
        int iHashCode3 = (iHashCode2 + (enumC24444h0 == null ? 0 : enumC24444h0.hashCode())) * 31;
        String str = this.title;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        EnumC24442g0 enumC24442g0 = this.spotLight;
        return iHashCode4 + (enumC24442g0 != null ? enumC24442g0.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsIconVM(id=" + this.id + ", description=" + this.description + ", size=" + this.size + ", token=" + this.token + ", theme=" + this.theme + ", title=" + this.title + ", spotLight=" + this.spotLight + ")";
    }
}
