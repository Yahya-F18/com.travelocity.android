package s00;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC46996bm;
import org.jetbrains.annotations.NotNull;

/* compiled from: BasicImageFragment.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ls00/j;", "Lma/m0;", "", "url", "description", "Lmd0/bm;", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/bm;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "Lmd0/bm;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/bm;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s00.j, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class BasicImageFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String url;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EnumC46996bm aspectRatio;

    public BasicImageFragment(@NotNull String url, @NotNull String description, EnumC46996bm enumC46996bm) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(description, "description");
        this.url = url;
        this.description = description;
        this.aspectRatio = enumC46996bm;
    }

    /* renamed from: a, reason: from getter */
    public final EnumC46996bm getAspectRatio() {
        return this.aspectRatio;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasicImageFragment)) {
            return false;
        }
        BasicImageFragment basicImageFragment = (BasicImageFragment) other;
        return Intrinsics.m123810e(this.url, basicImageFragment.url) && Intrinsics.m123810e(this.description, basicImageFragment.description) && this.aspectRatio == basicImageFragment.aspectRatio;
    }

    public int hashCode() {
        int iHashCode = ((this.url.hashCode() * 31) + this.description.hashCode()) * 31;
        EnumC46996bm enumC46996bm = this.aspectRatio;
        return iHashCode + (enumC46996bm == null ? 0 : enumC46996bm.hashCode());
    }

    @NotNull
    public String toString() {
        return "BasicImageFragment(url=" + this.url + ", description=" + this.description + ", aspectRatio=" + this.aspectRatio + ")";
    }
}
