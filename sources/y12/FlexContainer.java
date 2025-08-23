package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.mu0;
import md0.ou0;
import md0.pu0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContainerConfig.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010$\u001a\u0004\b!\u0010\u000f¨\u0006%"}, m122960d2 = {"Ly12/v;", "", "Lmd0/ou0;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "Lmd0/pu0;", "horizontal", "Lmd0/mu0;", "vertical", "Ly12/s;", SpacingElement.JSON_PROPERTY_PADDING, "", "spaceBetween", "<init>", "(Lmd0/ou0;Lmd0/pu0;Lmd0/mu0;Ly12/s;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/ou0;", "()Lmd0/ou0;", "b", "Lmd0/pu0;", "()Lmd0/pu0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/mu0;", "e", "()Lmd0/mu0;", "d", "Ly12/s;", "()Ly12/s;", "Ljava/lang/String;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.v, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlexContainer {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ou0 direction;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final pu0 horizontal;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final mu0 vertical;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ExperimentalPadding padding;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String spaceBetween;

    public FlexContainer(ou0 ou0Var, pu0 pu0Var, mu0 mu0Var, ExperimentalPadding experimentalPadding, @NotNull String spaceBetween) {
        Intrinsics.checkNotNullParameter(spaceBetween, "spaceBetween");
        this.direction = ou0Var;
        this.horizontal = pu0Var;
        this.vertical = mu0Var;
        this.padding = experimentalPadding;
        this.spaceBetween = spaceBetween;
    }

    /* renamed from: a, reason: from getter */
    public final ou0 getDirection() {
        return this.direction;
    }

    /* renamed from: b, reason: from getter */
    public final pu0 getHorizontal() {
        return this.horizontal;
    }

    /* renamed from: c, reason: from getter */
    public final ExperimentalPadding getPadding() {
        return this.padding;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getSpaceBetween() {
        return this.spaceBetween;
    }

    /* renamed from: e, reason: from getter */
    public final mu0 getVertical() {
        return this.vertical;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlexContainer)) {
            return false;
        }
        FlexContainer flexContainer = (FlexContainer) other;
        return this.direction == flexContainer.direction && this.horizontal == flexContainer.horizontal && this.vertical == flexContainer.vertical && Intrinsics.m123810e(this.padding, flexContainer.padding) && Intrinsics.m123810e(this.spaceBetween, flexContainer.spaceBetween);
    }

    public int hashCode() {
        ou0 ou0Var = this.direction;
        int iHashCode = (ou0Var == null ? 0 : ou0Var.hashCode()) * 31;
        pu0 pu0Var = this.horizontal;
        int iHashCode2 = (iHashCode + (pu0Var == null ? 0 : pu0Var.hashCode())) * 31;
        mu0 mu0Var = this.vertical;
        int iHashCode3 = (iHashCode2 + (mu0Var == null ? 0 : mu0Var.hashCode())) * 31;
        ExperimentalPadding experimentalPadding = this.padding;
        return ((iHashCode3 + (experimentalPadding != null ? experimentalPadding.hashCode() : 0)) * 31) + this.spaceBetween.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlexContainer(direction=" + this.direction + ", horizontal=" + this.horizontal + ", vertical=" + this.vertical + ", padding=" + this.padding + ", spaceBetween=" + this.spaceBetween + ")";
    }
}
