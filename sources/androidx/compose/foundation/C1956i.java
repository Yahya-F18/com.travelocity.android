package androidx.compose.foundation;

import androidx.compose.p019ui.draw.C3079g;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.draw.C3083k;
import androidx.compose.p019ui.draw.InterfaceC3077e;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.AbstractC3179h1;
import androidx.compose.p019ui.graphics.C3182i0;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21055a;
import p165d1.C21062h;
import p165d1.C21063i;
import p165d1.C21066l;
import p165d1.C21067m;
import p165d1.C21068n;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import p226f1.Stroke;
import p396l2.C42759h;
import p501p1.AbstractC59275j;

/* compiled from: Border.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0013\u001a\u00020\u0012*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JF\u0010\u001a\u001a\u00020\u0012*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR0\u0010'\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00028\u0006@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010\u000b\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u00104\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00069"}, m122960d2 = {"Landroidx/compose/foundation/i;", "Lp1/j;", "Ll2/h;", "widthParameter", "Landroidx/compose/ui/graphics/b0;", "brushParameter", "Landroidx/compose/ui/graphics/f2;", "shapeParameter", "<init>", "(FLandroidx/compose/ui/graphics/b0;Landroidx/compose/ui/graphics/f2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/draw/g;", "brush", "Landroidx/compose/ui/graphics/h1$a;", "outline", "", "fillArea", "", "strokeWidth", "Landroidx/compose/ui/draw/k;", "J1", "(Landroidx/compose/ui/draw/g;Landroidx/compose/ui/graphics/b0;Landroidx/compose/ui/graphics/h1$a;ZF)Landroidx/compose/ui/draw/k;", "Landroidx/compose/ui/graphics/h1$c;", "Ld1/g;", "topLeft", "Ld1/m;", "borderSize", "K1", "(Landroidx/compose/ui/draw/g;Landroidx/compose/ui/graphics/b0;Landroidx/compose/ui/graphics/h1$c;JJZF)Landroidx/compose/ui/draw/k;", "Landroidx/compose/foundation/h;", "d", "Landroidx/compose/foundation/h;", "borderCache", "value", "e", "F", "N1", "()F", "P1", "(F)V", OTUXParamsKeys.OT_UX_WIDTH, PhoneLaunchActivity.TAG, "Landroidx/compose/ui/graphics/b0;", "L1", "()Landroidx/compose/ui/graphics/b0;", "O1", "(Landroidx/compose/ui/graphics/b0;)V", "g", "Landroidx/compose/ui/graphics/f2;", "M1", "()Landroidx/compose/ui/graphics/f2;", "r0", "(Landroidx/compose/ui/graphics/f2;)V", "shape", "Landroidx/compose/ui/draw/e;", "h", "Landroidx/compose/ui/draw/e;", "drawWithCacheModifierNode", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.i */
/* loaded from: classes.dex */
public final class C1956i extends AbstractC59275j {

    /* renamed from: d, reason: from kotlin metadata */
    public BorderCache borderCache;

    /* renamed from: e, reason: from kotlin metadata */
    public float width;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public AbstractC3154b0 brush;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3172f2 shape;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3077e drawWithCacheModifierNode;

    /* compiled from: Border.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.i$a */
    public static final class a extends Lambda implements Function1<InterfaceC26241c, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3179h1.a f9872d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC3154b0 f9873e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3179h1.a aVar, AbstractC3154b0 abstractC3154b0) {
            super(1);
            this.f9872d = aVar;
            this.f9873e = abstractC3154b0;
        }

        /* renamed from: a */
        public final void m7170a(@NotNull InterfaceC26241c interfaceC26241c) {
            interfaceC26241c.mo77875z0();
            InterfaceC26244f.m77880N(interfaceC26241c, this.f9872d.getPath(), this.f9873e, 0.0f, null, null, 0, 60, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
            m7170a(interfaceC26241c);
            return Unit.f159932a;
        }
    }

    /* compiled from: Border.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.i$b */
    public static final class b extends Lambda implements Function1<InterfaceC26241c, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C21063i f9874d;

        /* renamed from: e */
        public final /* synthetic */ Ref.ObjectRef<InterfaceC3155b1> f9875e;

        /* renamed from: f */
        public final /* synthetic */ long f9876f;

        /* renamed from: g */
        public final /* synthetic */ C3186j0 f9877g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C21063i c21063i, Ref.ObjectRef<InterfaceC3155b1> objectRef, long j14, C3186j0 c3186j0) {
            super(1);
            this.f9874d = c21063i;
            this.f9875e = objectRef;
            this.f9876f = j14;
            this.f9877g = c3186j0;
        }

        /* renamed from: a */
        public final void m7171a(@NotNull InterfaceC26241c interfaceC26241c) {
            interfaceC26241c.mo77875z0();
            float fM61930o = this.f9874d.m61930o();
            float fM61933r = this.f9874d.m61933r();
            Ref.ObjectRef<InterfaceC3155b1> objectRef = this.f9875e;
            long j14 = this.f9876f;
            C3186j0 c3186j0 = this.f9877g;
            interfaceC26241c.getDrawContext().getTransform().mo77868b(fM61930o, fM61933r);
            try {
                InterfaceC26244f.m77885V(interfaceC26241c, objectRef.f160328d, 0L, j14, 0L, 0L, 0.0f, null, c3186j0, 0, 0, 890, null);
            } finally {
                interfaceC26241c.getDrawContext().getTransform().mo77868b(-fM61930o, -fM61933r);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
            m7171a(interfaceC26241c);
            return Unit.f159932a;
        }
    }

    /* compiled from: Border.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.i$c */
    public static final class c extends Lambda implements Function1<InterfaceC26241c, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f9878d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC3154b0 f9879e;

        /* renamed from: f */
        public final /* synthetic */ long f9880f;

        /* renamed from: g */
        public final /* synthetic */ float f9881g;

        /* renamed from: h */
        public final /* synthetic */ float f9882h;

        /* renamed from: i */
        public final /* synthetic */ long f9883i;

        /* renamed from: j */
        public final /* synthetic */ long f9884j;

        /* renamed from: k */
        public final /* synthetic */ Stroke f9885k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, AbstractC3154b0 abstractC3154b0, long j14, float f14, float f15, long j15, long j16, Stroke stroke) {
            super(1);
            this.f9878d = z14;
            this.f9879e = abstractC3154b0;
            this.f9880f = j14;
            this.f9881g = f14;
            this.f9882h = f15;
            this.f9883i = j15;
            this.f9884j = j16;
            this.f9885k = stroke;
        }

        /* renamed from: a */
        public final void m7172a(@NotNull InterfaceC26241c interfaceC26241c) {
            interfaceC26241c.mo77875z0();
            if (this.f9878d) {
                InterfaceC26244f.m77879M0(interfaceC26241c, this.f9879e, 0L, 0L, this.f9880f, 0.0f, null, null, 0, 246, null);
                return;
            }
            float fM61862f = C21055a.m61862f(this.f9880f);
            float f14 = this.f9881g;
            if (fM61862f >= f14) {
                InterfaceC26244f.m77879M0(interfaceC26241c, this.f9879e, this.f9883i, this.f9884j, BorderKt.m6652n(this.f9880f, f14), 0.0f, this.f9885k, null, 0, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY, null);
                return;
            }
            float f15 = this.f9882h;
            float fM61968i = C21067m.m61968i(interfaceC26241c.mo77893d()) - this.f9882h;
            float fM61966g = C21067m.m61966g(interfaceC26241c.mo77893d()) - this.f9882h;
            int iM13368a = C3182i0.INSTANCE.m13368a();
            AbstractC3154b0 abstractC3154b0 = this.f9879e;
            long j14 = this.f9880f;
            InterfaceC26242d drawContext = interfaceC26241c.getDrawContext();
            long jMo77859d = drawContext.mo77859d();
            drawContext.mo77857b().mo13211v();
            try {
                drawContext.getTransform().mo77867a(f15, f15, fM61968i, fM61966g, iM13368a);
                InterfaceC26244f.m77879M0(interfaceC26241c, abstractC3154b0, 0L, 0L, j14, 0.0f, null, null, 0, 246, null);
            } finally {
                drawContext.mo77857b().mo13207n();
                drawContext.mo77860e(jMo77859d);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
            m7172a(interfaceC26241c);
            return Unit.f159932a;
        }
    }

    /* compiled from: Border.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.i$d */
    public static final class d extends Lambda implements Function1<InterfaceC26241c, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3195l1 f9886d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC3154b0 f9887e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC3195l1 interfaceC3195l1, AbstractC3154b0 abstractC3154b0) {
            super(1);
            this.f9886d = interfaceC3195l1;
            this.f9887e = abstractC3154b0;
        }

        /* renamed from: a */
        public final void m7173a(@NotNull InterfaceC26241c interfaceC26241c) {
            interfaceC26241c.mo77875z0();
            InterfaceC26244f.m77880N(interfaceC26241c, this.f9886d, this.f9887e, 0.0f, null, null, 0, 60, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
            m7173a(interfaceC26241c);
            return Unit.f159932a;
        }
    }

    /* compiled from: Border.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/draw/g;", "Landroidx/compose/ui/draw/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/draw/g;)Landroidx/compose/ui/draw/k;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.i$e */
    public static final class e extends Lambda implements Function1<C3079g, C3083k> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C3083k invoke(@NotNull C3079g c3079g) {
            if (c3079g.mo6765w1(C1956i.this.getWidth()) < 0.0f || C21067m.m61967h(c3079g.m12840d()) <= 0.0f) {
                return BorderKt.m6650l(c3079g);
            }
            float f14 = 2;
            float fMin = Math.min(C42759h.m134764r(C1956i.this.getWidth(), C42759h.INSTANCE.m134770a()) ? 1.0f : (float) Math.ceil(c3079g.mo6765w1(C1956i.this.getWidth())), (float) Math.ceil(C21067m.m61967h(c3079g.m12840d()) / f14));
            float f15 = fMin / f14;
            long jM61909a = C21062h.m61909a(f15, f15);
            long jM61976a = C21068n.m61976a(C21067m.m61968i(c3079g.m12840d()) - fMin, C21067m.m61966g(c3079g.m12840d()) - fMin);
            boolean z14 = f14 * fMin > C21067m.m61967h(c3079g.m12840d());
            AbstractC3179h1 abstractC3179h1Mo8675a = C1956i.this.getShape().mo8675a(c3079g.m12840d(), c3079g.getLayoutDirection(), c3079g);
            if (abstractC3179h1Mo8675a instanceof AbstractC3179h1.a) {
                C1956i c1956i = C1956i.this;
                return c1956i.m7162J1(c3079g, c1956i.getBrush(), (AbstractC3179h1.a) abstractC3179h1Mo8675a, z14, fMin);
            }
            if (abstractC3179h1Mo8675a instanceof AbstractC3179h1.c) {
                C1956i c1956i2 = C1956i.this;
                return c1956i2.m7163K1(c3079g, c1956i2.getBrush(), (AbstractC3179h1.c) abstractC3179h1Mo8675a, jM61909a, jM61976a, z14, fMin);
            }
            if (abstractC3179h1Mo8675a instanceof AbstractC3179h1.b) {
                return BorderKt.m6651m(c3079g, C1956i.this.getBrush(), jM61909a, jM61976a, z14, fMin);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public /* synthetic */ C1956i(float f14, AbstractC3154b0 abstractC3154b0, InterfaceC3172f2 interfaceC3172f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, abstractC3154b0, interfaceC3172f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d6  */
    /* JADX WARN: Type inference failed for: r21v0, types: [T, androidx.compose.ui.graphics.b1] */
    /* renamed from: J1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.p019ui.draw.C3083k m7162J1(androidx.compose.p019ui.draw.C3079g r39, androidx.compose.p019ui.graphics.AbstractC3154b0 r40, androidx.compose.p019ui.graphics.AbstractC3179h1.a r41, boolean r42, float r43) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 691
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.C1956i.m7162J1(androidx.compose.ui.draw.g, androidx.compose.ui.graphics.b0, androidx.compose.ui.graphics.h1$a, boolean, float):androidx.compose.ui.draw.k");
    }

    /* renamed from: K1 */
    public final C3083k m7163K1(C3079g c3079g, AbstractC3154b0 abstractC3154b0, AbstractC3179h1.c cVar, long j14, long j15, boolean z14, float f14) {
        if (C21066l.m61959e(cVar.getRoundRect())) {
            return c3079g.m12841r(new c(z14, abstractC3154b0, cVar.getRoundRect().getTopLeftCornerRadius(), f14 / 2, f14, j14, j15, new Stroke(f14, 0.0f, 0, 0, null, 30, null)));
        }
        if (this.borderCache == null) {
            this.borderCache = new BorderCache(null, null, null, null, 15, null);
        }
        BorderCache borderCache = this.borderCache;
        Intrinsics.m123812g(borderCache);
        return c3079g.m12841r(new d(BorderKt.m6649k(borderCache.m7156g(), cVar.getRoundRect(), f14, z14), abstractC3154b0));
    }

    @NotNull
    /* renamed from: L1, reason: from getter */
    public final AbstractC3154b0 getBrush() {
        return this.brush;
    }

    @NotNull
    /* renamed from: M1, reason: from getter */
    public final InterfaceC3172f2 getShape() {
        return this.shape;
    }

    /* renamed from: N1, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    /* renamed from: O1 */
    public final void m7167O1(@NotNull AbstractC3154b0 abstractC3154b0) {
        if (Intrinsics.m123810e(this.brush, abstractC3154b0)) {
            return;
        }
        this.brush = abstractC3154b0;
        this.drawWithCacheModifierNode.mo12830c1();
    }

    /* renamed from: P1 */
    public final void m7168P1(float f14) {
        if (C42759h.m134764r(this.width, f14)) {
            return;
        }
        this.width = f14;
        this.drawWithCacheModifierNode.mo12830c1();
    }

    /* renamed from: r0 */
    public final void m7169r0(@NotNull InterfaceC3172f2 interfaceC3172f2) {
        if (Intrinsics.m123810e(this.shape, interfaceC3172f2)) {
            return;
        }
        this.shape = interfaceC3172f2;
        this.drawWithCacheModifierNode.mo12830c1();
    }

    public C1956i(float f14, AbstractC3154b0 abstractC3154b0, InterfaceC3172f2 interfaceC3172f2) {
        this.width = f14;
        this.brush = abstractC3154b0;
        this.shape = interfaceC3172f2;
        this.drawWithCacheModifierNode = (InterfaceC3077e) delegate(C3082j.m12846a(new e()));
    }
}
