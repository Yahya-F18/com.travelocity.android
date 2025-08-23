package yp1;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.um0;
import org.jetbrains.annotations.NotNull;
import qc3.EnumC62201c;

/* compiled from: BadgeDialogContentAttributes.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\u001a\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006&"}, m122960d2 = {"Lyp1/a;", "", "Landroidx/compose/ui/Modifier;", "columnModifier", "Landroidx/compose/ui/c$b;", "horizontalContentAlignment", "Lmd0/um0;", "headingType", "", "hasExpandoIndentationSpacing", "Lqc3/c;", "imageContentMode", "<init>", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/c$b;Lmd0/um0;ZLqc3/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "b", "Landroidx/compose/ui/c$b;", "d", "()Landroidx/compose/ui/c$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/um0;", "()Lmd0/um0;", "Z", "()Z", "e", "Lqc3/c;", "()Lqc3/c;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yp1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BadgeDialogContentAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier columnModifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final InterfaceC3070c.b horizontalContentAlignment;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final um0 headingType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean hasExpandoIndentationSpacing;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EnumC62201c imageContentMode;

    public BadgeDialogContentAttributes(@NotNull Modifier columnModifier, InterfaceC3070c.b bVar, um0 um0Var, boolean z14, EnumC62201c enumC62201c) {
        Intrinsics.checkNotNullParameter(columnModifier, "columnModifier");
        this.columnModifier = columnModifier;
        this.horizontalContentAlignment = bVar;
        this.headingType = um0Var;
        this.hasExpandoIndentationSpacing = z14;
        this.imageContentMode = enumC62201c;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Modifier getColumnModifier() {
        return this.columnModifier;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getHasExpandoIndentationSpacing() {
        return this.hasExpandoIndentationSpacing;
    }

    /* renamed from: c, reason: from getter */
    public final um0 getHeadingType() {
        return this.headingType;
    }

    /* renamed from: d, reason: from getter */
    public final InterfaceC3070c.b getHorizontalContentAlignment() {
        return this.horizontalContentAlignment;
    }

    /* renamed from: e, reason: from getter */
    public final EnumC62201c getImageContentMode() {
        return this.imageContentMode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BadgeDialogContentAttributes)) {
            return false;
        }
        BadgeDialogContentAttributes badgeDialogContentAttributes = (BadgeDialogContentAttributes) other;
        return Intrinsics.m123810e(this.columnModifier, badgeDialogContentAttributes.columnModifier) && Intrinsics.m123810e(this.horizontalContentAlignment, badgeDialogContentAttributes.horizontalContentAlignment) && this.headingType == badgeDialogContentAttributes.headingType && this.hasExpandoIndentationSpacing == badgeDialogContentAttributes.hasExpandoIndentationSpacing && this.imageContentMode == badgeDialogContentAttributes.imageContentMode;
    }

    public int hashCode() {
        int iHashCode = this.columnModifier.hashCode() * 31;
        InterfaceC3070c.b bVar = this.horizontalContentAlignment;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        um0 um0Var = this.headingType;
        int iHashCode3 = (((iHashCode2 + (um0Var == null ? 0 : um0Var.hashCode())) * 31) + Boolean.hashCode(this.hasExpandoIndentationSpacing)) * 31;
        EnumC62201c enumC62201c = this.imageContentMode;
        return iHashCode3 + (enumC62201c != null ? enumC62201c.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BadgeDialogContentAttributes(columnModifier=" + this.columnModifier + ", horizontalContentAlignment=" + this.horizontalContentAlignment + ", headingType=" + this.headingType + ", hasExpandoIndentationSpacing=" + this.hasExpandoIndentationSpacing + ", imageContentMode=" + this.imageContentMode + ")";
    }
}
