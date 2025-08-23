package androidx.compose.p019ui.draw;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p275h1.AbstractC31158c;
import p501p1.C59292p;
import p501p1.C59312z;

/* compiled from: PainterModifier.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0014*\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\tHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b$\u0010%JN\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b3\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b5\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b7\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00108\u001a\u0004\b9\u0010!R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010:\u001a\u0004\b;\u0010#R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010<\u001a\u0004\b=\u0010%¨\u0006>"}, m122960d2 = {"Landroidx/compose/ui/draw/PainterElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/draw/o;", "Lh1/c;", PlaceTypes.PAINTER, "", "sizeToIntrinsics", "Landroidx/compose/ui/c;", "alignment", "Landroidx/compose/ui/layout/l;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "<init>", "(Lh1/c;ZLandroidx/compose/ui/c;Landroidx/compose/ui/layout/l;FLandroidx/compose/ui/graphics/j0;)V", "create", "()Landroidx/compose/ui/draw/o;", "node", "", "update", "(Landroidx/compose/ui/draw/o;)V", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "component1", "()Lh1/c;", "component2", "()Z", "component3", "()Landroidx/compose/ui/c;", "component4", "()Landroidx/compose/ui/layout/l;", "component5", "()F", "component6", "()Landroidx/compose/ui/graphics/j0;", "copy", "(Lh1/c;ZLandroidx/compose/ui/c;Landroidx/compose/ui/layout/l;FLandroidx/compose/ui/graphics/j0;)Landroidx/compose/ui/draw/PainterElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lh1/c;", "getPainter", "Z", "getSizeToIntrinsics", "Landroidx/compose/ui/c;", "getAlignment", "Landroidx/compose/ui/layout/l;", "getContentScale", "F", "getAlpha", "Landroidx/compose/ui/graphics/j0;", "getColorFilter", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
final /* data */ class PainterElement extends ModifierNodeElement<PainterModifier> {

    @NotNull
    private final InterfaceC3070c alignment;
    private final float alpha;
    private final C3186j0 colorFilter;

    @NotNull
    private final InterfaceC3323l contentScale;

    @NotNull
    private final AbstractC31158c painter;
    private final boolean sizeToIntrinsics;

    public PainterElement(@NotNull AbstractC31158c abstractC31158c, boolean z14, @NotNull InterfaceC3070c interfaceC3070c, @NotNull InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0) {
        this.painter = abstractC31158c;
        this.sizeToIntrinsics = z14;
        this.alignment = interfaceC3070c;
        this.contentScale = interfaceC3323l;
        this.alpha = f14;
        this.colorFilter = c3186j0;
    }

    public static /* synthetic */ PainterElement copy$default(PainterElement painterElement, AbstractC31158c abstractC31158c, boolean z14, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC31158c = painterElement.painter;
        }
        if ((i14 & 2) != 0) {
            z14 = painterElement.sizeToIntrinsics;
        }
        if ((i14 & 4) != 0) {
            interfaceC3070c = painterElement.alignment;
        }
        if ((i14 & 8) != 0) {
            interfaceC3323l = painterElement.contentScale;
        }
        if ((i14 & 16) != 0) {
            f14 = painterElement.alpha;
        }
        if ((i14 & 32) != 0) {
            c3186j0 = painterElement.colorFilter;
        }
        float f15 = f14;
        C3186j0 c3186j02 = c3186j0;
        return painterElement.copy(abstractC31158c, z14, interfaceC3070c, interfaceC3323l, f15, c3186j02);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final AbstractC31158c getPainter() {
        return this.painter;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getSizeToIntrinsics() {
        return this.sizeToIntrinsics;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final InterfaceC3070c getAlignment() {
        return this.alignment;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final InterfaceC3323l getContentScale() {
        return this.contentScale;
    }

    /* renamed from: component5, reason: from getter */
    public final float getAlpha() {
        return this.alpha;
    }

    /* renamed from: component6, reason: from getter */
    public final C3186j0 getColorFilter() {
        return this.colorFilter;
    }

    @NotNull
    public final PainterElement copy(@NotNull AbstractC31158c painter, boolean sizeToIntrinsics, @NotNull InterfaceC3070c alignment, @NotNull InterfaceC3323l contentScale, float alpha, C3186j0 colorFilter) {
        return new PainterElement(painter, sizeToIntrinsics, alignment, contentScale, alpha, colorFilter);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) other;
        return Intrinsics.m123810e(this.painter, painterElement.painter) && this.sizeToIntrinsics == painterElement.sizeToIntrinsics && Intrinsics.m123810e(this.alignment, painterElement.alignment) && Intrinsics.m123810e(this.contentScale, painterElement.contentScale) && Float.compare(this.alpha, painterElement.alpha) == 0 && Intrinsics.m123810e(this.colorFilter, painterElement.colorFilter);
    }

    @NotNull
    public final InterfaceC3070c getAlignment() {
        return this.alignment;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final C3186j0 getColorFilter() {
        return this.colorFilter;
    }

    @NotNull
    public final InterfaceC3323l getContentScale() {
        return this.contentScale;
    }

    @NotNull
    public final AbstractC31158c getPainter() {
        return this.painter;
    }

    public final boolean getSizeToIntrinsics() {
        return this.sizeToIntrinsics;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        int iHashCode = ((((((((this.painter.hashCode() * 31) + Boolean.hashCode(this.sizeToIntrinsics)) * 31) + this.alignment.hashCode()) * 31) + this.contentScale.hashCode()) * 31) + Float.hashCode(this.alpha)) * 31;
        C3186j0 c3186j0 = this.colorFilter;
        return iHashCode + (c3186j0 == null ? 0 : c3186j0.hashCode());
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        c3523r1.m15214d("paint");
        c3523r1.getProperties().m15356c(PlaceTypes.PAINTER, this.painter);
        c3523r1.getProperties().m15356c("sizeToIntrinsics", Boolean.valueOf(this.sizeToIntrinsics));
        c3523r1.getProperties().m15356c("alignment", this.alignment);
        c3523r1.getProperties().m15356c("contentScale", this.contentScale);
        c3523r1.getProperties().m15356c("alpha", Float.valueOf(this.alpha));
        c3523r1.getProperties().m15356c("colorFilter", this.colorFilter);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @NotNull
    public String toString() {
        return "PainterElement(painter=" + this.painter + ", sizeToIntrinsics=" + this.sizeToIntrinsics + ", alignment=" + this.alignment + ", contentScale=" + this.contentScale + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public PainterModifier getNode() {
        return new PainterModifier(this.painter, this.sizeToIntrinsics, this.alignment, this.contentScale, this.alpha, this.colorFilter);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull PainterModifier node) {
        boolean sizeToIntrinsics = node.getSizeToIntrinsics();
        boolean z14 = this.sizeToIntrinsics;
        boolean z15 = sizeToIntrinsics != z14 || (z14 && !C21067m.m61965f(node.getPainter().mo13533k(), this.painter.mo13533k()));
        node.m12864R1(this.painter);
        node.m12865S1(this.sizeToIntrinsics);
        node.m12861O1(this.alignment);
        node.m12863Q1(this.contentScale);
        node.m12866c(this.alpha);
        node.m12862P1(this.colorFilter);
        if (z15) {
            C59312z.m185495b(node);
        }
        C59292p.m185386a(node);
    }
}
