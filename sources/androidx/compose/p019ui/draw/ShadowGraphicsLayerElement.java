package androidx.compose.p019ui.draw;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.BlockGraphicsLayerModifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: Shadow.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ \u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0010*\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001e\u001a\u00020\u0003HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0016\u0010%\u001a\u00020\tHÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b#\u0010$J\u0016\u0010'\u001a\u00020\tHÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b&\u0010$JE\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001ø\u0001\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010/\u001a\u00020.HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00103\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u000101HÖ\u0003¢\u0006\u0004\b3\u00104R\u001d\u0010\u0004\u001a\u00020\u00038\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0004\u00105\u001a\u0004\b6\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00107\u001a\u0004\b8\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b:\u0010\"R\u001d\u0010\n\u001a\u00020\t8\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010;\u001a\u0004\b<\u0010$R\u001d\u0010\u000b\u001a\u00020\t8\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010;\u001a\u0004\b=\u0010$\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006>"}, m122960d2 = {"Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/graphics/z;", "Ll2/h;", "elevation", "Landroidx/compose/ui/graphics/f2;", "shape", "", "clip", "Landroidx/compose/ui/graphics/Color;", "ambientColor", "spotColor", "<init>", "(FLandroidx/compose/ui/graphics/f2;ZJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/z0;", "", "Lkotlin/ExtensionFunctionType;", "createBlock", "()Lkotlin/jvm/functions/Function1;", "create", "()Landroidx/compose/ui/graphics/z;", "node", "update", "(Landroidx/compose/ui/graphics/z;)V", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "component1-D9Ej5fM", "()F", "component1", "component2", "()Landroidx/compose/ui/graphics/f2;", "component3", "()Z", "component4-0d7_KjU", "()J", "component4", "component5-0d7_KjU", "component5", "copy-gNMxBKI", "(FLandroidx/compose/ui/graphics/f2;ZJJ)Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "F", "getElevation-D9Ej5fM", "Landroidx/compose/ui/graphics/f2;", "getShape", "Z", "getClip", "J", "getAmbientColor-0d7_KjU", "getSpotColor-0d7_KjU", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final /* data */ class ShadowGraphicsLayerElement extends ModifierNodeElement<BlockGraphicsLayerModifier> {
    public static final int $stable = 0;
    private final long ambientColor;
    private final boolean clip;
    private final float elevation;

    @NotNull
    private final InterfaceC3172f2 shape;
    private final long spotColor;

    /* compiled from: Shadow.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/z0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.draw.ShadowGraphicsLayerElement$a */
    public static final class C3072a extends Lambda implements Function1<InterfaceC3247z0, Unit> {
        public C3072a() {
            super(1);
        }

        /* renamed from: a */
        public final void m12815a(@NotNull InterfaceC3247z0 interfaceC3247z0) {
            interfaceC3247z0.mo13186u(interfaceC3247z0.mo6765w1(ShadowGraphicsLayerElement.this.m279778getElevationD9Ej5fM()));
            interfaceC3247z0.mo13182r0(ShadowGraphicsLayerElement.this.getShape());
            interfaceC3247z0.mo13185t(ShadowGraphicsLayerElement.this.getClip());
            interfaceC3247z0.mo13149E(ShadowGraphicsLayerElement.this.m279777getAmbientColor0d7_KjU());
            interfaceC3247z0.mo13150F(ShadowGraphicsLayerElement.this.m279779getSpotColor0d7_KjU());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
            m12815a(interfaceC3247z0);
            return Unit.f159932a;
        }
    }

    public /* synthetic */ ShadowGraphicsLayerElement(float f14, InterfaceC3172f2 interfaceC3172f2, boolean z14, long j14, long j15, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, interfaceC3172f2, z14, j14, j15);
    }

    /* renamed from: copy-gNMxBKI$default, reason: not valid java name */
    public static /* synthetic */ ShadowGraphicsLayerElement m279772copygNMxBKI$default(ShadowGraphicsLayerElement shadowGraphicsLayerElement, float f14, InterfaceC3172f2 interfaceC3172f2, boolean z14, long j14, long j15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = shadowGraphicsLayerElement.elevation;
        }
        if ((i14 & 2) != 0) {
            interfaceC3172f2 = shadowGraphicsLayerElement.shape;
        }
        if ((i14 & 4) != 0) {
            z14 = shadowGraphicsLayerElement.clip;
        }
        if ((i14 & 8) != 0) {
            j14 = shadowGraphicsLayerElement.ambientColor;
        }
        if ((i14 & 16) != 0) {
            j15 = shadowGraphicsLayerElement.spotColor;
        }
        long j16 = j15;
        boolean z15 = z14;
        return shadowGraphicsLayerElement.m279776copygNMxBKI(f14, interfaceC3172f2, z15, j14, j16);
    }

    private final Function1<InterfaceC3247z0, Unit> createBlock() {
        return new C3072a();
    }

    /* renamed from: component1-D9Ej5fM, reason: not valid java name and from getter */
    public final float getElevation() {
        return this.elevation;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final InterfaceC3172f2 getShape() {
        return this.shape;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getClip() {
        return this.clip;
    }

    /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getAmbientColor() {
        return this.ambientColor;
    }

    /* renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
    public final long getSpotColor() {
        return this.spotColor;
    }

    @NotNull
    /* renamed from: copy-gNMxBKI, reason: not valid java name */
    public final ShadowGraphicsLayerElement m279776copygNMxBKI(float elevation, @NotNull InterfaceC3172f2 shape, boolean clip, long ambientColor, long spotColor) {
        return new ShadowGraphicsLayerElement(elevation, shape, clip, ambientColor, spotColor, null);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShadowGraphicsLayerElement)) {
            return false;
        }
        ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) other;
        return C42759h.m134764r(this.elevation, shadowGraphicsLayerElement.elevation) && Intrinsics.m123810e(this.shape, shadowGraphicsLayerElement.shape) && this.clip == shadowGraphicsLayerElement.clip && Color.m13122p(this.ambientColor, shadowGraphicsLayerElement.ambientColor) && Color.m13122p(this.spotColor, shadowGraphicsLayerElement.spotColor);
    }

    /* renamed from: getAmbientColor-0d7_KjU, reason: not valid java name */
    public final long m279777getAmbientColor0d7_KjU() {
        return this.ambientColor;
    }

    public final boolean getClip() {
        return this.clip;
    }

    /* renamed from: getElevation-D9Ej5fM, reason: not valid java name */
    public final float m279778getElevationD9Ej5fM() {
        return this.elevation;
    }

    @NotNull
    public final InterfaceC3172f2 getShape() {
        return this.shape;
    }

    /* renamed from: getSpotColor-0d7_KjU, reason: not valid java name */
    public final long m279779getSpotColor0d7_KjU() {
        return this.spotColor;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        return (((((((C42759h.m134765t(this.elevation) * 31) + this.shape.hashCode()) * 31) + Boolean.hashCode(this.clip)) * 31) + Color.m13128v(this.ambientColor)) * 31) + Color.m13128v(this.spotColor);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        c3523r1.m15214d(IconElement.JSON_PROPERTY_SHADOW);
        c3523r1.getProperties().m15356c("elevation", C42759h.m134760k(this.elevation));
        c3523r1.getProperties().m15356c("shape", this.shape);
        c3523r1.getProperties().m15356c("clip", Boolean.valueOf(this.clip));
        c3523r1.getProperties().m15356c("ambientColor", Color.m13116j(this.ambientColor));
        c3523r1.getProperties().m15356c("spotColor", Color.m13116j(this.spotColor));
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @NotNull
    public String toString() {
        return "ShadowGraphicsLayerElement(elevation=" + ((Object) C42759h.m134766u(this.elevation)) + ", shape=" + this.shape + ", clip=" + this.clip + ", ambientColor=" + ((Object) Color.m13129w(this.ambientColor)) + ", spotColor=" + ((Object) Color.m13129w(this.spotColor)) + ')';
    }

    private ShadowGraphicsLayerElement(float f14, InterfaceC3172f2 interfaceC3172f2, boolean z14, long j14, long j15) {
        this.elevation = f14;
        this.shape = interfaceC3172f2;
        this.clip = z14;
        this.ambientColor = j14;
        this.spotColor = j15;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public BlockGraphicsLayerModifier getNode() {
        return new BlockGraphicsLayerModifier(createBlock());
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull BlockGraphicsLayerModifier node) {
        node.m13765J1(createBlock());
        node.m13764I1();
    }
}
