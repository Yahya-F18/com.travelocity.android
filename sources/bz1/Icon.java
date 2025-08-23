package bz1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.uh1;
import md0.wh1;
import org.jetbrains.annotations.NotNull;

/* compiled from: TCEModels.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lbz1/b;", "", "", "token", "id", "Lmd0/uh1;", "size", "Lmd0/wh1;", "theme", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/uh1;Lmd0/wh1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getToken", "b", "getId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/uh1;", "getSize", "()Lmd0/uh1;", "d", "Lmd0/wh1;", "getTheme", "()Lmd0/wh1;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class Icon {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String token;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final uh1 size;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final wh1 theme;

    public Icon(@NotNull String token, @NotNull String id4, @NotNull uh1 size, wh1 wh1Var) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(size, "size");
        this.token = token;
        this.id = id4;
        this.size = size;
        this.theme = wh1Var;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Icon)) {
            return false;
        }
        Icon icon = (Icon) other;
        return Intrinsics.m123810e(this.token, icon.token) && Intrinsics.m123810e(this.id, icon.id) && this.size == icon.size && this.theme == icon.theme;
    }

    public int hashCode() {
        int iHashCode = ((((this.token.hashCode() * 31) + this.id.hashCode()) * 31) + this.size.hashCode()) * 31;
        wh1 wh1Var = this.theme;
        return iHashCode + (wh1Var == null ? 0 : wh1Var.hashCode());
    }

    @NotNull
    public String toString() {
        return "Icon(token=" + this.token + ", id=" + this.id + ", size=" + this.size + ", theme=" + this.theme + ")";
    }
}
