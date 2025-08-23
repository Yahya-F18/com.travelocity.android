package kr2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.vk3;
import org.jetbrains.annotations.NotNull;

/* compiled from: SortAndFilterSignalPayload.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\t¨\u0006\u0017"}, m122960d2 = {"Lkr2/a;", "Lkr2/d;", "Lmd0/vk3;", "type", "", "filterId", "<init>", "(Lmd0/vk3;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/vk3;", "b", "()Lmd0/vk3;", "Ljava/lang/String;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kr2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class BasicFilterPayload implements InterfaceC41584d {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final vk3 type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String filterId;

    public BasicFilterPayload(@NotNull vk3 type, @NotNull String filterId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        this.type = type;
        this.filterId = filterId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getFilterId() {
        return this.filterId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final vk3 getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasicFilterPayload)) {
            return false;
        }
        BasicFilterPayload basicFilterPayload = (BasicFilterPayload) other;
        return this.type == basicFilterPayload.type && Intrinsics.m123810e(this.filterId, basicFilterPayload.filterId);
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.filterId.hashCode();
    }

    @NotNull
    public String toString() {
        return "BasicFilterPayload(type=" + this.type + ", filterId=" + this.filterId + ")";
    }
}
