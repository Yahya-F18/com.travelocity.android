package ge;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.oq0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsNestedLevelOneStandardListItem.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lge/u5;", "Lma/m0;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/oq0;", "style", "<init>", "(Ljava/lang/String;Lmd0/oq0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Lmd0/oq0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/oq0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.u5, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsNestedLevelOneStandardListItem implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final oq0 style;

    public EgdsNestedLevelOneStandardListItem(@NotNull String text, oq0 oq0Var) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.style = oq0Var;
    }

    /* renamed from: a, reason: from getter */
    public final oq0 getStyle() {
        return this.style;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsNestedLevelOneStandardListItem)) {
            return false;
        }
        EgdsNestedLevelOneStandardListItem egdsNestedLevelOneStandardListItem = (EgdsNestedLevelOneStandardListItem) other;
        return Intrinsics.m123810e(this.text, egdsNestedLevelOneStandardListItem.text) && this.style == egdsNestedLevelOneStandardListItem.style;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        oq0 oq0Var = this.style;
        return iHashCode + (oq0Var == null ? 0 : oq0Var.hashCode());
    }

    @NotNull
    public String toString() {
        return "EgdsNestedLevelOneStandardListItem(text=" + this.text + ", style=" + this.style + ")";
    }
}
