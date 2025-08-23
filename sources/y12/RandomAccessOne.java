package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RandomAccessOne.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Ly12/n0;", "", "", "id", "", "Ly12/u0;", "mapping", "Ly12/i0;", Key.METADATA, "<init>", "(Ljava/lang/String;Ljava/util/List;Ly12/i0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getId", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ly12/i0;", "()Ly12/i0;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.n0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class RandomAccessOne {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateComponent> mapping;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Metadata metadata;

    public RandomAccessOne(@NotNull String id4, @NotNull List<TemplateComponent> mapping, Metadata metadata) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        this.id = id4;
        this.mapping = mapping;
        this.metadata = metadata;
    }

    @NotNull
    /* renamed from: a */
    public final List<TemplateComponent> m266371a() {
        return this.mapping;
    }

    /* renamed from: b, reason: from getter */
    public final Metadata getMetadata() {
        return this.metadata;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RandomAccessOne)) {
            return false;
        }
        RandomAccessOne randomAccessOne = (RandomAccessOne) other;
        return Intrinsics.m123810e(this.id, randomAccessOne.id) && Intrinsics.m123810e(this.mapping, randomAccessOne.mapping) && Intrinsics.m123810e(this.metadata, randomAccessOne.metadata);
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.mapping.hashCode()) * 31;
        Metadata metadata = this.metadata;
        return iHashCode + (metadata == null ? 0 : metadata.hashCode());
    }

    @NotNull
    public String toString() {
        return "RandomAccessOne(id=" + this.id + ", mapping=" + this.mapping + ", metadata=" + this.metadata + ")";
    }
}
