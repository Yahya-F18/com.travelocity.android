package tj0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72669x;

/* compiled from: RumEvents.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\r\u0010\u0004R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0011\u0010\u001aR\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R<\u0010*\u001a\u001c\u0012\u0004\u0012\u00020#\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\b0\"0\"8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Ltj0/s;", "Ltj0/o;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "viewId", "e", "resourceKey", PhoneLaunchActivity.TAG, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "statusCode", "", "g", "Ljava/lang/Long;", "()Ljava/lang/Long;", "size", "Ltj0/b0;", "h", "Ltj0/b0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ltj0/b0;", "kind", "", "Ltj0/x$a;", "i", "Ljava/util/Map;", "getAttributes", "()Ljava/util/Map;", "setAttributes", "(Ljava/util/Map;)V", C20314k.a.f69536h, "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.s, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ResourceStop extends AbstractC72660o {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String viewId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String resourceKey;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Integer statusCode;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Long size;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC72638b0 kind;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes;

    @Override // tj0.AbstractC72660o, tj0.InterfaceC72669x
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getViewId() {
        return this.viewId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC72638b0 getKind() {
        return this.kind;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getResourceKey() {
        return this.resourceKey;
    }

    /* renamed from: e, reason: from getter */
    public final Long getSize() {
        return this.size;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResourceStop)) {
            return false;
        }
        ResourceStop resourceStop = (ResourceStop) other;
        return Intrinsics.m123810e(this.viewId, resourceStop.viewId) && Intrinsics.m123810e(this.resourceKey, resourceStop.resourceKey) && Intrinsics.m123810e(this.statusCode, resourceStop.statusCode) && Intrinsics.m123810e(this.size, resourceStop.size) && this.kind == resourceStop.kind && Intrinsics.m123810e(this.attributes, resourceStop.attributes);
    }

    /* renamed from: f, reason: from getter */
    public final Integer getStatusCode() {
        return this.statusCode;
    }

    @Override // tj0.AbstractC72660o, tj0.InterfaceC72669x
    @NotNull
    public Map<InterfaceC72669x.a, Map<String, Object>> getAttributes() {
        return this.attributes;
    }

    public int hashCode() {
        int iHashCode = ((this.viewId.hashCode() * 31) + this.resourceKey.hashCode()) * 31;
        Integer num = this.statusCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l14 = this.size;
        return ((((iHashCode2 + (l14 != null ? l14.hashCode() : 0)) * 31) + this.kind.hashCode()) * 31) + this.attributes.hashCode();
    }

    @NotNull
    public String toString() {
        return "ResourceStop(viewId=" + this.viewId + ", resourceKey=" + this.resourceKey + ", statusCode=" + this.statusCode + ", size=" + this.size + ", kind=" + this.kind + ", attributes=" + this.attributes + ")";
    }
}
