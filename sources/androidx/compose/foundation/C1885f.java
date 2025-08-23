package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.AbstractC3179h1;
import androidx.compose.p019ui.graphics.C3183i1;
import androidx.compose.p019ui.graphics.C3220s1;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;
import p396l2.EnumC42771t;
import p501p1.C59292p;
import p501p1.C59301t0;
import p501p1.InterfaceC59290o;
import p501p1.InterfaceC59299s0;

/* compiled from: Background.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B)\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0011J\u0013\u0010\u0015\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u00103\u001a\u0002018\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b2\u0010\u001aR\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010,\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006="}, m122960d2 = {"Landroidx/compose/foundation/f;", "Lp1/o;", "Landroidx/compose/ui/Modifier$a;", "Lp1/s0;", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/b0;", "brush", "", "alpha", "Landroidx/compose/ui/graphics/f2;", "shape", "<init>", "(JLandroidx/compose/ui/graphics/b0;FLandroidx/compose/ui/graphics/f2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lf1/c;", "", "draw", "(Lf1/c;)V", "P0", "()V", "I1", "H1", "Landroidx/compose/ui/graphics/h1;", "J1", "(Lf1/c;)Landroidx/compose/ui/graphics/h1;", "d", "J", "getColor-0d7_KjU", "()J", "M1", "(J)V", "e", "Landroidx/compose/ui/graphics/b0;", "getBrush", "()Landroidx/compose/ui/graphics/b0;", "L1", "(Landroidx/compose/ui/graphics/b0;)V", PhoneLaunchActivity.TAG, "F", "getAlpha", "()F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(F)V", "g", "Landroidx/compose/ui/graphics/f2;", "K1", "()Landroidx/compose/ui/graphics/f2;", "r0", "(Landroidx/compose/ui/graphics/f2;)V", "Ld1/m;", "h", "lastSize", "Ll2/t;", "i", "Ll2/t;", "lastLayoutDirection", "j", "Landroidx/compose/ui/graphics/h1;", "lastOutline", "k", "lastShape", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.f */
/* loaded from: classes.dex */
public final class C1885f extends Modifier.AbstractC3066a implements InterfaceC59290o, InterfaceC59299s0 {

    /* renamed from: d, reason: from kotlin metadata */
    public long color;

    /* renamed from: e, reason: from kotlin metadata */
    public AbstractC3154b0 brush;

    /* renamed from: f, reason: from kotlin metadata */
    public float alpha;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3172f2 shape;

    /* renamed from: h, reason: from kotlin metadata */
    public long lastSize;

    /* renamed from: i, reason: from kotlin metadata */
    public EnumC42771t lastLayoutDirection;

    /* renamed from: j, reason: from kotlin metadata */
    public AbstractC3179h1 lastOutline;

    /* renamed from: k, reason: from kotlin metadata */
    public InterfaceC3172f2 lastShape;

    /* compiled from: Background.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.f$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<AbstractC3179h1> f9193d;

        /* renamed from: e */
        public final /* synthetic */ C1885f f9194e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC26241c f9195f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.ObjectRef<AbstractC3179h1> objectRef, C1885f c1885f, InterfaceC26241c interfaceC26241c) {
            super(0);
            this.f9193d = objectRef;
            this.f9194e = c1885f;
            this.f9195f = interfaceC26241c;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* JADX WARN: Type inference failed for: r5v2, types: [T, androidx.compose.ui.graphics.h1] */
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f9193d.f160328d = this.f9194e.getShape().mo8675a(this.f9195f.mo77893d(), this.f9195f.getLayoutDirection(), this.f9195f);
        }
    }

    public /* synthetic */ C1885f(long j14, AbstractC3154b0 abstractC3154b0, float f14, InterfaceC3172f2 interfaceC3172f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, abstractC3154b0, f14, interfaceC3172f2);
    }

    /* renamed from: H1 */
    public final void m6785H1(InterfaceC26241c interfaceC26241c) {
        InterfaceC26241c interfaceC26241c2;
        AbstractC3179h1 abstractC3179h1M6787J1 = m6787J1(interfaceC26241c);
        if (Color.m13122p(this.color, Color.INSTANCE.m13138h())) {
            interfaceC26241c2 = interfaceC26241c;
        } else {
            interfaceC26241c2 = interfaceC26241c;
            C3183i1.m13375f(interfaceC26241c2, abstractC3179h1M6787J1, this.color, 0.0f, null, null, 0, 60, null);
        }
        AbstractC3154b0 abstractC3154b0 = this.brush;
        if (abstractC3154b0 != null) {
            C3183i1.m13373d(interfaceC26241c2, abstractC3179h1M6787J1, abstractC3154b0, this.alpha, null, null, 0, 56, null);
        }
    }

    /* renamed from: I1 */
    public final void m6786I1(InterfaceC26241c interfaceC26241c) {
        if (!Color.m13122p(this.color, Color.INSTANCE.m13138h())) {
            InterfaceC26244f.m77888i1(interfaceC26241c, this.color, 0L, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
        }
        AbstractC3154b0 abstractC3154b0 = this.brush;
        if (abstractC3154b0 != null) {
            InterfaceC26244f.m77878K0(interfaceC26241c, abstractC3154b0, 0L, 0L, this.alpha, null, null, 0, 118, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, androidx.compose.ui.graphics.h1, java.lang.Object] */
    /* renamed from: J1 */
    public final AbstractC3179h1 m6787J1(InterfaceC26241c interfaceC26241c) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (C21067m.m61965f(interfaceC26241c.mo77893d(), this.lastSize) && interfaceC26241c.getLayoutDirection() == this.lastLayoutDirection && Intrinsics.m123810e(this.lastShape, this.shape)) {
            ?? r14 = this.lastOutline;
            Intrinsics.m123812g(r14);
            objectRef.f160328d = r14;
        } else {
            C59301t0.m185447a(this, new a(objectRef, this, interfaceC26241c));
        }
        this.lastOutline = (AbstractC3179h1) objectRef.f160328d;
        this.lastSize = interfaceC26241c.mo77893d();
        this.lastLayoutDirection = interfaceC26241c.getLayoutDirection();
        this.lastShape = this.shape;
        T t14 = objectRef.f160328d;
        Intrinsics.m123812g(t14);
        return (AbstractC3179h1) t14;
    }

    @NotNull
    /* renamed from: K1, reason: from getter */
    public final InterfaceC3172f2 getShape() {
        return this.shape;
    }

    /* renamed from: L1 */
    public final void m6789L1(AbstractC3154b0 abstractC3154b0) {
        this.brush = abstractC3154b0;
    }

    /* renamed from: M1 */
    public final void m6790M1(long j14) {
        this.color = j14;
    }

    @Override // p501p1.InterfaceC59299s0
    /* renamed from: P0 */
    public void mo6781P0() {
        this.lastSize = C21067m.INSTANCE.m61974a();
        this.lastLayoutDirection = null;
        this.lastOutline = null;
        this.lastShape = null;
        C59292p.m185386a(this);
    }

    /* renamed from: c */
    public final void m6791c(float f14) {
        this.alpha = f14;
    }

    @Override // p501p1.InterfaceC59290o
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        if (this.shape == C3220s1.m13574a()) {
            m6786I1(interfaceC26241c);
        } else {
            m6785H1(interfaceC26241c);
        }
        interfaceC26241c.mo77875z0();
    }

    /* renamed from: r0 */
    public final void m6792r0(@NotNull InterfaceC3172f2 interfaceC3172f2) {
        this.shape = interfaceC3172f2;
    }

    public C1885f(long j14, AbstractC3154b0 abstractC3154b0, float f14, InterfaceC3172f2 interfaceC3172f2) {
        this.color = j14;
        this.brush = abstractC3154b0;
        this.alpha = f14;
        this.shape = interfaceC3172f2;
        this.lastSize = C21067m.INSTANCE.m61974a();
    }
}
