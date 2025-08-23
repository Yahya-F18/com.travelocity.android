package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.lu0;
import org.jetbrains.annotations.NotNull;

/* compiled from: RandomAccessOne.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Ly12/l;", "", "Lmd0/lu0;", "type", "Ly12/i0;", Key.METADATA, "Ly12/h;", "config", "<init>", "(Lmd0/lu0;Ly12/i0;Ly12/h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/lu0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/lu0;", "b", "Ly12/i0;", "()Ly12/i0;", "Ly12/h;", "()Ly12/h;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.l, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class Element {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final lu0 type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Metadata metadata;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Config config;

    public Element(@NotNull lu0 type, @NotNull Metadata metadata, @NotNull Config config) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(config, "config");
        this.type = type;
        this.metadata = metadata;
        this.config = config;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Config getConfig() {
        return this.config;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Metadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final lu0 getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Element)) {
            return false;
        }
        Element element = (Element) other;
        return this.type == element.type && Intrinsics.m123810e(this.metadata, element.metadata) && Intrinsics.m123810e(this.config, element.config);
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.metadata.hashCode()) * 31) + this.config.hashCode();
    }

    @NotNull
    public String toString() {
        return "Element(type=" + this.type + ", metadata=" + this.metadata + ", config=" + this.config + ")";
    }
}
