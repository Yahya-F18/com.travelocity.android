package androidx.compose.foundation.layout;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RowColumnImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\u0015\u0010\"\"\u0004\b#\u0010$R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010%\u001a\u0004\b \u0010&\"\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Landroidx/compose/foundation/layout/m1;", "", "", TextElement.JSON_PROPERTY_WEIGHT, "", "fill", "Landroidx/compose/foundation/layout/u;", "crossAxisAlignment", "Landroidx/compose/foundation/layout/c0;", "flowLayoutData", "<init>", "(FZLandroidx/compose/foundation/layout/u;Landroidx/compose/foundation/layout/c0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "d", "()F", "h", "(F)V", "b", "Z", "()Z", PhoneLaunchActivity.TAG, "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/layout/u;", "()Landroidx/compose/foundation/layout/u;", "e", "(Landroidx/compose/foundation/layout/u;)V", "Landroidx/compose/foundation/layout/c0;", "()Landroidx/compose/foundation/layout/c0;", "g", "(Landroidx/compose/foundation/layout/c0;)V", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.m1, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class RowColumnParentData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public float weight;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public boolean fill;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public AbstractC2050u crossAxisAlignment;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public FlowLayoutData flowLayoutData;

    public RowColumnParentData() {
        this(0.0f, false, null, null, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final AbstractC2050u getCrossAxisAlignment() {
        return this.crossAxisAlignment;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getFill() {
        return this.fill;
    }

    /* renamed from: c, reason: from getter */
    public final FlowLayoutData getFlowLayoutData() {
        return this.flowLayoutData;
    }

    /* renamed from: d, reason: from getter */
    public final float getWeight() {
        return this.weight;
    }

    /* renamed from: e */
    public final void m7525e(AbstractC2050u abstractC2050u) {
        this.crossAxisAlignment = abstractC2050u;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RowColumnParentData)) {
            return false;
        }
        RowColumnParentData rowColumnParentData = (RowColumnParentData) other;
        return Float.compare(this.weight, rowColumnParentData.weight) == 0 && this.fill == rowColumnParentData.fill && Intrinsics.m123810e(this.crossAxisAlignment, rowColumnParentData.crossAxisAlignment) && Intrinsics.m123810e(this.flowLayoutData, rowColumnParentData.flowLayoutData);
    }

    /* renamed from: f */
    public final void m7526f(boolean z14) {
        this.fill = z14;
    }

    /* renamed from: g */
    public final void m7527g(FlowLayoutData flowLayoutData) {
        this.flowLayoutData = flowLayoutData;
    }

    /* renamed from: h */
    public final void m7528h(float f14) {
        this.weight = f14;
    }

    public int hashCode() {
        int iHashCode = ((Float.hashCode(this.weight) * 31) + Boolean.hashCode(this.fill)) * 31;
        AbstractC2050u abstractC2050u = this.crossAxisAlignment;
        int iHashCode2 = (iHashCode + (abstractC2050u == null ? 0 : abstractC2050u.hashCode())) * 31;
        FlowLayoutData flowLayoutData = this.flowLayoutData;
        return iHashCode2 + (flowLayoutData != null ? flowLayoutData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RowColumnParentData(weight=" + this.weight + ", fill=" + this.fill + ", crossAxisAlignment=" + this.crossAxisAlignment + ", flowLayoutData=" + this.flowLayoutData + ')';
    }

    public RowColumnParentData(float f14, boolean z14, AbstractC2050u abstractC2050u, FlowLayoutData flowLayoutData) {
        this.weight = f14;
        this.fill = z14;
        this.crossAxisAlignment = abstractC2050u;
        this.flowLayoutData = flowLayoutData;
    }

    public /* synthetic */ RowColumnParentData(float f14, boolean z14, AbstractC2050u abstractC2050u, FlowLayoutData flowLayoutData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 0.0f : f14, (i14 & 2) != 0 ? true : z14, (i14 & 4) != 0 ? null : abstractC2050u, (i14 & 8) != 0 ? null : flowLayoutData);
    }
}
