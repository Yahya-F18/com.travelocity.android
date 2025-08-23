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
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\"\b\u0002\u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\n\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t0\t¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R<\u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\n\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t0\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Ltj0/e;", "Ltj0/h;", "", "viewId", "componentId", "", "visiblePercentage", "", "error", "", "Ltj0/x$a;", "", C20314k.a.f69536h, "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Throwable;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "g", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "I", "getVisiblePercentage", "j", "Ljava/lang/Throwable;", "d", "()Ljava/lang/Throwable;", "k", "Ljava/util/Map;", "getAttributes", "()Ljava/util/Map;", "setAttributes", "(Ljava/util/Map;)V", "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.e, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ComponentFailed extends AbstractC72649h {

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String viewId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String componentId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int visiblePercentage;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Throwable error;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes;

    public /* synthetic */ ComponentFailed(String str, String str2, int i14, Throwable th4, Map map, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i15 & 4) != 0 ? 0 : i14, th4, (i15 & 16) != 0 ? C41077t.m123590j() : map);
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

    /* renamed from: d, reason: from getter */
    public final Throwable getError() {
        return this.error;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComponentFailed)) {
            return false;
        }
        ComponentFailed componentFailed = (ComponentFailed) other;
        return Intrinsics.m123810e(this.viewId, componentFailed.viewId) && Intrinsics.m123810e(this.componentId, componentFailed.componentId) && this.visiblePercentage == componentFailed.visiblePercentage && Intrinsics.m123810e(this.error, componentFailed.error) && Intrinsics.m123810e(this.attributes, componentFailed.attributes);
    }

    @Override // tj0.AbstractC72649h, tj0.AbstractC72660o, tj0.InterfaceC72669x
    @NotNull
    public Map<InterfaceC72669x.a, Map<String, Object>> getAttributes() {
        return this.attributes;
    }

    public int hashCode() {
        int iHashCode = ((((this.viewId.hashCode() * 31) + this.componentId.hashCode()) * 31) + Integer.hashCode(this.visiblePercentage)) * 31;
        Throwable th4 = this.error;
        return ((iHashCode + (th4 == null ? 0 : th4.hashCode())) * 31) + this.attributes.hashCode();
    }

    @NotNull
    public String toString() {
        return "ComponentFailed(viewId=" + this.viewId + ", componentId=" + this.componentId + ", visiblePercentage=" + this.visiblePercentage + ", error=" + this.error + ", attributes=" + this.attributes + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentFailed(@NotNull String viewId, @NotNull String componentId, int i14, Throwable th4, @NotNull Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes) {
        super(viewId, componentId, attributes);
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.viewId = viewId;
        this.componentId = componentId;
        this.visiblePercentage = i14;
        this.error = th4;
        this.attributes = attributes;
    }
}
