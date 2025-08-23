package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.uh1;
import md0.wh1;
import org.jetbrains.annotations.NotNull;

/* compiled from: SduiNotificationIcon.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0016\u0010\"¨\u0006#"}, m122960d2 = {"Lre/md0;", "Lma/m0;", "", "id", "description", "Lmd0/uh1;", "size", "token", "Lmd0/wh1;", "theme", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/uh1;Ljava/lang/String;Lmd0/wh1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Lmd0/uh1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/uh1;", "g", "h", "Lmd0/wh1;", "()Lmd0/wh1;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.md0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class SduiNotificationIcon implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final uh1 size;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String token;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final wh1 theme;

    public SduiNotificationIcon(@NotNull String id4, @NotNull String description, uh1 uh1Var, @NotNull String token, wh1 wh1Var) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(token, "token");
        this.id = id4;
        this.description = description;
        this.size = uh1Var;
        this.token = token;
        this.theme = wh1Var;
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
    public final uh1 getSize() {
        return this.size;
    }

    /* renamed from: d, reason: from getter */
    public final wh1 getTheme() {
        return this.theme;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SduiNotificationIcon)) {
            return false;
        }
        SduiNotificationIcon sduiNotificationIcon = (SduiNotificationIcon) other;
        return Intrinsics.m123810e(this.id, sduiNotificationIcon.id) && Intrinsics.m123810e(this.description, sduiNotificationIcon.description) && this.size == sduiNotificationIcon.size && Intrinsics.m123810e(this.token, sduiNotificationIcon.token) && this.theme == sduiNotificationIcon.theme;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.description.hashCode()) * 31;
        uh1 uh1Var = this.size;
        int iHashCode2 = (((iHashCode + (uh1Var == null ? 0 : uh1Var.hashCode())) * 31) + this.token.hashCode()) * 31;
        wh1 wh1Var = this.theme;
        return iHashCode2 + (wh1Var != null ? wh1Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SduiNotificationIcon(id=" + this.id + ", description=" + this.description + ", size=" + this.size + ", token=" + this.token + ", theme=" + this.theme + ")";
    }
}
