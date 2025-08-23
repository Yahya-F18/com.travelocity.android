package coil.compose;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.DrawModifier;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3316i1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import androidx.compose.p019ui.layout.LayoutModifier;
import androidx.compose.p019ui.platform.AbstractC3527s1;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p165d1.C21068n;
import p226f1.InterfaceC26241c;
import p275h1.AbstractC31158c;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42765n;

/* compiled from: ContentPainterModifier.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\u0004HÂ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÂ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\bHÂ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\nHÂ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\fHÂ\u0003¢\u0006\u0004\b!\u0010\"J)\u0010)\u001a\u00020&*\u00020#2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b'\u0010(J#\u0010.\u001a\u00020,*\u00020*2\u0006\u0010%\u001a\u00020+2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J#\u00100\u001a\u00020,*\u00020*2\u0006\u0010%\u001a\u00020+2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b0\u0010/J#\u00102\u001a\u00020,*\u00020*2\u0006\u0010%\u001a\u00020+2\u0006\u00101\u001a\u00020,H\u0016¢\u0006\u0004\b2\u0010/J#\u00103\u001a\u00020,*\u00020*2\u0006\u0010%\u001a\u00020+2\u0006\u00101\u001a\u00020,H\u0016¢\u0006\u0004\b3\u0010/J\u0013\u00106\u001a\u000205*\u000204H\u0016¢\u0006\u0004\b6\u00107JD\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b8\u00109J\u0010\u0010;\u001a\u00020:HÖ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020,HÖ\u0001¢\u0006\u0004\b=\u0010>J\u001a\u0010B\u001a\u00020A2\b\u0010@\u001a\u0004\u0018\u00010?HÖ\u0003¢\u0006\u0004\bB\u0010CR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010DR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010ER\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010FR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010GR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010H\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006I"}, m122960d2 = {"Lcoil/compose/ContentPainterModifier;", "Landroidx/compose/ui/layout/LayoutModifier;", "Landroidx/compose/ui/draw/DrawModifier;", "Landroidx/compose/ui/platform/s1;", "Lh1/c;", PlaceTypes.PAINTER, "Landroidx/compose/ui/c;", "alignment", "Landroidx/compose/ui/layout/l;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "<init>", "(Lh1/c;Landroidx/compose/ui/c;Landroidx/compose/ui/layout/l;FLandroidx/compose/ui/graphics/j0;)V", "Ld1/m;", "dstSize", "calculateScaledSize-E7KxVPU", "(J)J", "calculateScaledSize", "Ll2/b;", "constraints", "modifyConstraints-ZezNO4M", "modifyConstraints", "component1", "()Lh1/c;", "component2", "()Landroidx/compose/ui/c;", "component3", "()Landroidx/compose/ui/layout/l;", "component4", "()F", "component5", "()Landroidx/compose/ui/graphics/j0;", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", "", OTUXParamsKeys.OT_UX_HEIGHT, "minIntrinsicWidth", "(Landroidx/compose/ui/layout/s;Landroidx/compose/ui/layout/r;I)I", "maxIntrinsicWidth", OTUXParamsKeys.OT_UX_WIDTH, "minIntrinsicHeight", "maxIntrinsicHeight", "Lf1/c;", "", "draw", "(Lf1/c;)V", "copy", "(Lh1/c;Landroidx/compose/ui/c;Landroidx/compose/ui/layout/l;FLandroidx/compose/ui/graphics/j0;)Lcoil/compose/ContentPainterModifier;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lh1/c;", "Landroidx/compose/ui/c;", "Landroidx/compose/ui/layout/l;", "F", "Landroidx/compose/ui/graphics/j0;", "coil-compose-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes12.dex */
public final /* data */ class ContentPainterModifier extends AbstractC3527s1 implements LayoutModifier, DrawModifier {

    @NotNull
    private final InterfaceC3070c alignment;
    private final float alpha;
    private final C3186j0 colorFilter;

    @NotNull
    private final InterfaceC3323l contentScale;

    @NotNull
    private final AbstractC31158c painter;

    /* compiled from: ContentPainterModifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: coil.compose.ContentPainterModifier$a */
    public static final class C8499a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f43295d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8499a(AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f43295d = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m34554a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14006m(aVar, this.f43295d, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m34554a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: coil.compose.ContentPainterModifier$b */
    public static final class C8500b extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC31158c f43296d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3070c f43297e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3323l f43298f;

        /* renamed from: g */
        public final /* synthetic */ float f43299g;

        /* renamed from: h */
        public final /* synthetic */ C3186j0 f43300h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8500b(AbstractC31158c abstractC31158c, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0) {
            super(1);
            this.f43296d = abstractC31158c;
            this.f43297e = interfaceC3070c;
            this.f43298f = interfaceC3323l;
            this.f43299g = f14;
            this.f43300h = c3186j0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            Intrinsics.checkNotNullParameter(c3523r1, "$this$null");
            c3523r1.m15214d("content");
            c3523r1.getProperties().m15356c(PlaceTypes.PAINTER, this.f43296d);
            c3523r1.getProperties().m15356c("alignment", this.f43297e);
            c3523r1.getProperties().m15356c("contentScale", this.f43298f);
            c3523r1.getProperties().m15356c("alpha", Float.valueOf(this.f43299g));
            c3523r1.getProperties().m15356c("colorFilter", this.f43300h);
        }
    }

    public ContentPainterModifier(@NotNull AbstractC31158c abstractC31158c, @NotNull InterfaceC3070c interfaceC3070c, @NotNull InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0) {
        AbstractC31158c abstractC31158c2;
        InterfaceC3070c interfaceC3070c2;
        InterfaceC3323l interfaceC3323l2;
        float f15;
        C3186j0 c3186j02;
        Function1 function1M15202a;
        if (C3513p1.m15203b()) {
            abstractC31158c2 = abstractC31158c;
            interfaceC3070c2 = interfaceC3070c;
            interfaceC3323l2 = interfaceC3323l;
            f15 = f14;
            c3186j02 = c3186j0;
            function1M15202a = new C8500b(abstractC31158c2, interfaceC3070c2, interfaceC3323l2, f15, c3186j02);
        } else {
            abstractC31158c2 = abstractC31158c;
            interfaceC3070c2 = interfaceC3070c;
            interfaceC3323l2 = interfaceC3323l;
            f15 = f14;
            c3186j02 = c3186j0;
            function1M15202a = C3513p1.m15202a();
        }
        super(function1M15202a);
        this.painter = abstractC31158c2;
        this.alignment = interfaceC3070c2;
        this.contentScale = interfaceC3323l2;
        this.alpha = f15;
        this.colorFilter = c3186j02;
    }

    /* renamed from: calculateScaledSize-E7KxVPU, reason: not valid java name */
    private final long m279806calculateScaledSizeE7KxVPU(long dstSize) {
        if (C21067m.m61970k(dstSize)) {
            return C21067m.INSTANCE.m61975b();
        }
        long intrinsicSize = this.painter.getIntrinsicSize();
        if (intrinsicSize == C21067m.INSTANCE.m61974a()) {
            return dstSize;
        }
        float fM61968i = C21067m.m61968i(intrinsicSize);
        if (Float.isInfinite(fM61968i) || Float.isNaN(fM61968i)) {
            fM61968i = C21067m.m61968i(dstSize);
        }
        float fM61966g = C21067m.m61966g(intrinsicSize);
        if (Float.isInfinite(fM61966g) || Float.isNaN(fM61966g)) {
            fM61966g = C21067m.m61966g(dstSize);
        }
        long jM61976a = C21068n.m61976a(fM61968i, fM61966g);
        return C3316i1.m14086b(jM61976a, this.contentScale.mo14102a(jM61976a, dstSize));
    }

    /* renamed from: component1, reason: from getter */
    private final AbstractC31158c getPainter() {
        return this.painter;
    }

    /* renamed from: component2, reason: from getter */
    private final InterfaceC3070c getAlignment() {
        return this.alignment;
    }

    /* renamed from: component3, reason: from getter */
    private final InterfaceC3323l getContentScale() {
        return this.contentScale;
    }

    /* renamed from: component4, reason: from getter */
    private final float getAlpha() {
        return this.alpha;
    }

    /* renamed from: component5, reason: from getter */
    private final C3186j0 getColorFilter() {
        return this.colorFilter;
    }

    public static /* synthetic */ ContentPainterModifier copy$default(ContentPainterModifier contentPainterModifier, AbstractC31158c abstractC31158c, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC31158c = contentPainterModifier.painter;
        }
        if ((i14 & 2) != 0) {
            interfaceC3070c = contentPainterModifier.alignment;
        }
        if ((i14 & 4) != 0) {
            interfaceC3323l = contentPainterModifier.contentScale;
        }
        if ((i14 & 8) != 0) {
            f14 = contentPainterModifier.alpha;
        }
        if ((i14 & 16) != 0) {
            c3186j0 = contentPainterModifier.colorFilter;
        }
        C3186j0 c3186j02 = c3186j0;
        InterfaceC3323l interfaceC3323l2 = interfaceC3323l;
        return contentPainterModifier.copy(abstractC31158c, interfaceC3070c, interfaceC3323l2, f14, c3186j02);
    }

    /* renamed from: modifyConstraints-ZezNO4M, reason: not valid java name */
    private final long m279807modifyConstraintsZezNO4M(long constraints) {
        float fM134729n;
        int iM134728m;
        float fM34594a;
        boolean zM134725j = C42753b.m134725j(constraints);
        boolean zM134724i = C42753b.m134724i(constraints);
        if (!zM134725j || !zM134724i) {
            boolean z14 = C42753b.m134723h(constraints) && C42753b.m134722g(constraints);
            long intrinsicSize = this.painter.getIntrinsicSize();
            if (intrinsicSize != C21067m.INSTANCE.m61974a()) {
                if (z14 && (zM134725j || zM134724i)) {
                    fM134729n = C42753b.m134727l(constraints);
                    iM134728m = C42753b.m134726k(constraints);
                } else {
                    float fM61968i = C21067m.m61968i(intrinsicSize);
                    float fM61966g = C21067m.m61966g(intrinsicSize);
                    fM134729n = (Float.isInfinite(fM61968i) || Float.isNaN(fM61968i)) ? C42753b.m134729n(constraints) : C8513l.m34595b(constraints, fM61968i);
                    if (!Float.isInfinite(fM61966g) && !Float.isNaN(fM61966g)) {
                        fM34594a = C8513l.m34594a(constraints, fM61966g);
                        long jM279806calculateScaledSizeE7KxVPU = m279806calculateScaledSizeE7KxVPU(C21068n.m61976a(fM134729n, fM34594a));
                        return C42753b.m134719d(constraints, C42754c.m134747i(constraints, C38171b.m114355d(C21067m.m61968i(jM279806calculateScaledSizeE7KxVPU))), 0, C42754c.m134746h(constraints, C38171b.m114355d(C21067m.m61966g(jM279806calculateScaledSizeE7KxVPU))), 0, 10, null);
                    }
                    iM134728m = C42753b.m134728m(constraints);
                }
                fM34594a = iM134728m;
                long jM279806calculateScaledSizeE7KxVPU2 = m279806calculateScaledSizeE7KxVPU(C21068n.m61976a(fM134729n, fM34594a));
                return C42753b.m134719d(constraints, C42754c.m134747i(constraints, C38171b.m114355d(C21067m.m61968i(jM279806calculateScaledSizeE7KxVPU2))), 0, C42754c.m134746h(constraints, C38171b.m114355d(C21067m.m61966g(jM279806calculateScaledSizeE7KxVPU2))), 0, 10, null);
            }
            if (z14) {
                return C42753b.m134719d(constraints, C42753b.m134727l(constraints), 0, C42753b.m134726k(constraints), 0, 10, null);
            }
        }
        return constraints;
    }

    @NotNull
    public final ContentPainterModifier copy(@NotNull AbstractC31158c painter, @NotNull InterfaceC3070c alignment, @NotNull InterfaceC3323l contentScale, float alpha, C3186j0 colorFilter) {
        return new ContentPainterModifier(painter, alignment, contentScale, alpha, colorFilter);
    }

    @Override // androidx.compose.p019ui.draw.DrawModifier
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        long jM279806calculateScaledSizeE7KxVPU = m279806calculateScaledSizeE7KxVPU(interfaceC26241c.mo77893d());
        long jMo12797a = this.alignment.mo12797a(C8513l.m34599f(jM279806calculateScaledSizeE7KxVPU), C8513l.m34599f(interfaceC26241c.mo77893d()), interfaceC26241c.getLayoutDirection());
        float fM134803c = C42765n.m134803c(jMo12797a);
        float fM134804d = C42765n.m134804d(jMo12797a);
        interfaceC26241c.getDrawContext().getTransform().mo77868b(fM134803c, fM134804d);
        this.painter.m92910j(interfaceC26241c, jM279806calculateScaledSizeE7KxVPU, this.alpha, this.colorFilter);
        interfaceC26241c.getDrawContext().getTransform().mo77868b(-fM134803c, -fM134804d);
        interfaceC26241c.mo77875z0();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentPainterModifier)) {
            return false;
        }
        ContentPainterModifier contentPainterModifier = (ContentPainterModifier) other;
        return Intrinsics.m123810e(this.painter, contentPainterModifier.painter) && Intrinsics.m123810e(this.alignment, contentPainterModifier.alignment) && Intrinsics.m123810e(this.contentScale, contentPainterModifier.contentScale) && Float.compare(this.alpha, contentPainterModifier.alpha) == 0 && Intrinsics.m123810e(this.colorFilter, contentPainterModifier.colorFilter);
    }

    public int hashCode() {
        int iHashCode = ((((((this.painter.hashCode() * 31) + this.alignment.hashCode()) * 31) + this.contentScale.hashCode()) * 31) + Float.hashCode(this.alpha)) * 31;
        C3186j0 c3186j0 = this.colorFilter;
        return iHashCode + (c3186j0 == null ? 0 : c3186j0.hashCode());
    }

    @Override // androidx.compose.p019ui.layout.LayoutModifier
    public int maxIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        if (this.painter.getIntrinsicSize() == C21067m.INSTANCE.m61974a()) {
            return interfaceC3338r.mo14136o0(i14);
        }
        int iMo14136o0 = interfaceC3338r.mo14136o0(C42753b.m134727l(m279807modifyConstraintsZezNO4M(C42754c.m134740b(0, i14, 0, 0, 13, null))));
        return Math.max(C38171b.m114355d(C21067m.m61966g(m279806calculateScaledSizeE7KxVPU(C21068n.m61976a(i14, iMo14136o0)))), iMo14136o0);
    }

    @Override // androidx.compose.p019ui.layout.LayoutModifier
    public int maxIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        if (this.painter.getIntrinsicSize() == C21067m.INSTANCE.m61974a()) {
            return interfaceC3338r.mo14134W0(i14);
        }
        int iMo14134W0 = interfaceC3338r.mo14134W0(C42753b.m134726k(m279807modifyConstraintsZezNO4M(C42754c.m134740b(0, 0, 0, i14, 7, null))));
        return Math.max(C38171b.m114355d(C21067m.m61968i(m279806calculateScaledSizeE7KxVPU(C21068n.m61976a(iMo14134W0, i14)))), iMo14134W0);
    }

    @Override // androidx.compose.p019ui.layout.LayoutModifier
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279705measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(m279807modifyConstraintsZezNO4M(j14));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new C8499a(abstractC3298c1Mo14089Y0), 4, null);
    }

    @Override // androidx.compose.p019ui.layout.LayoutModifier
    public int minIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        if (this.painter.getIntrinsicSize() == C21067m.INSTANCE.m61974a()) {
            return interfaceC3338r.mo14132I0(i14);
        }
        int iMo14132I0 = interfaceC3338r.mo14132I0(C42753b.m134727l(m279807modifyConstraintsZezNO4M(C42754c.m134740b(0, i14, 0, 0, 13, null))));
        return Math.max(C38171b.m114355d(C21067m.m61966g(m279806calculateScaledSizeE7KxVPU(C21068n.m61976a(i14, iMo14132I0)))), iMo14132I0);
    }

    @Override // androidx.compose.p019ui.layout.LayoutModifier
    public int minIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        if (this.painter.getIntrinsicSize() == C21067m.INSTANCE.m61974a()) {
            return interfaceC3338r.mo14133R0(i14);
        }
        int iMo14133R0 = interfaceC3338r.mo14133R0(C42753b.m134726k(m279807modifyConstraintsZezNO4M(C42754c.m134740b(0, 0, 0, i14, 7, null))));
        return Math.max(C38171b.m114355d(C21067m.m61968i(m279806calculateScaledSizeE7KxVPU(C21068n.m61976a(iMo14133R0, i14)))), iMo14133R0);
    }

    @Override // androidx.compose.p019ui.layout.LayoutModifier, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @NotNull
    public String toString() {
        return "ContentPainterModifier(painter=" + this.painter + ", alignment=" + this.alignment + ", contentScale=" + this.contentScale + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }
}
