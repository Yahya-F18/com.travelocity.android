package tj0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72669x;

/* compiled from: RumEvents.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\"\b\u0002\u0010\b\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00050\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR<\u0010\b\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00050\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Ltj0/c;", "Ltj0/h;", "", "viewId", "componentId", "", "Ltj0/x$a;", "", C20314k.a.f69536h, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "g", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "Ljava/util/Map;", "getAttributes", "()Ljava/util/Map;", "setAttributes", "(Ljava/util/Map;)V", "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.c, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ComponentContentReady extends AbstractC72649h {

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String viewId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String componentId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes;

    public /* synthetic */ ComponentContentReady(String str, String str2, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? C41077t.m123590j() : map);
    }

    @Override // tj0.AbstractC72649h, tj0.AbstractC72660o, tj0.InterfaceC72669x
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getViewId() {
        return this.viewId;
    }

    @Override // tj0.AbstractC72649h
    @NotNull
    /* renamed from: c, reason: from getter */
    public String getComponentId() {
        return this.componentId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComponentContentReady)) {
            return false;
        }
        ComponentContentReady componentContentReady = (ComponentContentReady) other;
        return Intrinsics.m123810e(this.viewId, componentContentReady.viewId) && Intrinsics.m123810e(this.componentId, componentContentReady.componentId) && Intrinsics.m123810e(this.attributes, componentContentReady.attributes);
    }

    @Override // tj0.AbstractC72649h, tj0.AbstractC72660o, tj0.InterfaceC72669x
    @NotNull
    public Map<InterfaceC72669x.a, Map<String, Object>> getAttributes() {
        return this.attributes;
    }

    public int hashCode() {
        return (((this.viewId.hashCode() * 31) + this.componentId.hashCode()) * 31) + this.attributes.hashCode();
    }

    @NotNull
    public String toString() {
        return "ComponentContentReady(viewId=" + this.viewId + ", componentId=" + this.componentId + ", attributes=" + this.attributes + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentContentReady(@NotNull String viewId, @NotNull String componentId, @NotNull Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes) {
        super(viewId, componentId, attributes);
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.viewId = viewId;
        this.componentId = componentId;
        this.attributes = attributes;
    }
}
