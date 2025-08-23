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
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\"\b\u0002\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00070\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0013R<\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00070\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Ltj0/f;", "Ltj0/h;", "", "viewId", "componentId", "", "visiblePercentage", "", "Ltj0/x$a;", "", C20314k.a.f69536h, "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;)V", "Ltj0/k;", "validate", "()Ltj0/k;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "g", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "I", "d", "j", "Ljava/util/Map;", "getAttributes", "()Ljava/util/Map;", "setAttributes", "(Ljava/util/Map;)V", "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.f, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ComponentReadyForInteraction extends AbstractC72649h {

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String viewId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String componentId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int visiblePercentage;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes;

    public /* synthetic */ ComponentReadyForInteraction(String str, String str2, int i14, Map map, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i15 & 4) != 0 ? 0 : i14, (i15 & 8) != 0 ? C41077t.m123590j() : map);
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
    public final int getVisiblePercentage() {
        return this.visiblePercentage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComponentReadyForInteraction)) {
            return false;
        }
        ComponentReadyForInteraction componentReadyForInteraction = (ComponentReadyForInteraction) other;
        return Intrinsics.m123810e(this.viewId, componentReadyForInteraction.viewId) && Intrinsics.m123810e(this.componentId, componentReadyForInteraction.componentId) && this.visiblePercentage == componentReadyForInteraction.visiblePercentage && Intrinsics.m123810e(this.attributes, componentReadyForInteraction.attributes);
    }

    @Override // tj0.AbstractC72649h, tj0.AbstractC72660o, tj0.InterfaceC72669x
    @NotNull
    public Map<InterfaceC72669x.a, Map<String, Object>> getAttributes() {
        return this.attributes;
    }

    public int hashCode() {
        return (((((this.viewId.hashCode() * 31) + this.componentId.hashCode()) * 31) + Integer.hashCode(this.visiblePercentage)) * 31) + this.attributes.hashCode();
    }

    @NotNull
    public String toString() {
        return "ComponentReadyForInteraction(viewId=" + this.viewId + ", componentId=" + this.componentId + ", visiblePercentage=" + this.visiblePercentage + ", attributes=" + this.attributes + ")";
    }

    @Override // tj0.AbstractC72649h, tj0.AbstractC72660o, tj0.InterfaceC72669x
    @NotNull
    public C72655k validate() {
        C72655k c72655kValidate = super.validate();
        return !c72655kValidate.getIsValid() ? c72655kValidate : C72671z.m228923m(this.visiblePercentage);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentReadyForInteraction(@NotNull String viewId, @NotNull String componentId, int i14, @NotNull Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes) {
        super(viewId, componentId, attributes);
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.viewId = viewId;
        this.componentId = componentId;
        this.visiblePercentage = i14;
        this.attributes = attributes;
    }
}
