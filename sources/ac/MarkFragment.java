package ac;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.gj2;
import org.jetbrains.annotations.NotNull;

/* compiled from: MarkFragment.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0016\u0010 R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\u0019\u0010\r¨\u0006\""}, m122960d2 = {"Lac/m6;", "Lma/m0;", "", "__typename", "description", "id", "markSize", "Lmd0/gj2;", ListElement.JSON_PROPERTY_ORIENTATION, "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/gj2;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "Lmd0/gj2;", "()Lmd0/gj2;", "i", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ac.m6, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class MarkFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String markSize;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final gj2 orientation;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String token;

    public MarkFragment(@NotNull String __typename, @NotNull String description, @NotNull String id4, String str, gj2 gj2Var, @NotNull String token) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(token, "token");
        this.__typename = __typename;
        this.description = description;
        this.id = id4;
        this.markSize = str;
        this.orientation = gj2Var;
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
    public final String getMarkSize() {
        return this.markSize;
    }

    /* renamed from: d, reason: from getter */
    public final gj2 getOrientation() {
        return this.orientation;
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
        if (!(other instanceof MarkFragment)) {
            return false;
        }
        MarkFragment markFragment = (MarkFragment) other;
        return Intrinsics.m123810e(this.__typename, markFragment.__typename) && Intrinsics.m123810e(this.description, markFragment.description) && Intrinsics.m123810e(this.id, markFragment.id) && Intrinsics.m123810e(this.markSize, markFragment.markSize) && this.orientation == markFragment.orientation && Intrinsics.m123810e(this.token, markFragment.token);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((((this.__typename.hashCode() * 31) + this.description.hashCode()) * 31) + this.id.hashCode()) * 31;
        String str = this.markSize;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        gj2 gj2Var = this.orientation;
        return ((iHashCode2 + (gj2Var != null ? gj2Var.hashCode() : 0)) * 31) + this.token.hashCode();
    }

    @NotNull
    public String toString() {
        return "MarkFragment(__typename=" + this.__typename + ", description=" + this.description + ", id=" + this.id + ", markSize=" + this.markSize + ", orientation=" + this.orientation + ", token=" + this.token + ")";
    }
}
