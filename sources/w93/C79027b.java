package w93;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3079g;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.draw.C3083k;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.AbstractC3179h1;
import androidx.compose.p019ui.graphics.C3182i0;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.graphics.InterfaceC3199m1;
import androidx.compose.p019ui.graphics.SolidColor;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;
import p165d1.C21065k;
import p165d1.C21066l;
import p165d1.C21067m;
import p165d1.C21068n;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import p226f1.InterfaceC26246h;
import p226f1.Stroke;
import p396l2.C42759h;

/* compiled from: DashedBorderCheckout.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a>\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a<\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u00122\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a;\u0010 \u001a\u00020\u0011*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!\u001a;\u0010(\u001a\u00020\u0011*\u00020\u00152\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)\u001a#\u0010+\u001a\u0004\u0018\u00010&2\b\u0010*\u001a\u0004\u0018\u00010$2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b+\u0010,\u001a\u0019\u0010-\u001a\u0004\u0018\u00010&2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b-\u0010.\u001a6\u00100\u001a\u00020\u0011*\u00020/2\u0006\u0010%\u001a\u00020$2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b0\u00101\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00062"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Ll2/h;", OTUXParamsKeys.OT_UX_WIDTH, "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/f2;", "shape", "on", "off", "e", "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/ui/graphics/f2;FF)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/b0;", "brush", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;FLandroidx/compose/ui/graphics/b0;Landroidx/compose/ui/graphics/f2;FF)Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/r1;", "", "Lkotlin/ExtensionFunctionType;", "j", "(FLandroidx/compose/ui/graphics/b0;Landroidx/compose/ui/graphics/f2;)Lkotlin/jvm/functions/Function1;", "Lf1/c;", "Lw93/d;", "outlines", "Lw93/e;", "paths", "Lw93/a;", "brushStroke", "Lw93/c;", "onOff", "", "inset", "h", "(Lf1/c;Lw93/d;Lw93/e;Lw93/a;Lw93/c;F)V", "", "isSimpleRoundRect", "Landroidx/compose/ui/graphics/h1;", "outline", "Landroidx/compose/ui/graphics/l1;", "pathClip", "d", "(Lf1/c;ZLandroidx/compose/ui/graphics/h1;Landroidx/compose/ui/graphics/b0;Lw93/c;Landroidx/compose/ui/graphics/l1;)V", "insetOutline", "i", "(Landroidx/compose/ui/graphics/h1;F)Landroidx/compose/ui/graphics/l1;", "k", "(Landroidx/compose/ui/graphics/h1;)Landroidx/compose/ui/graphics/l1;", "Lf1/f;", "g", "(Lf1/f;Landroidx/compose/ui/graphics/h1;Landroidx/compose/ui/graphics/b0;FF)V", "checkout_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w93.b */
/* loaded from: classes7.dex */
public final class C79027b {

    /* compiled from: DashedBorderCheckout.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: w93.b$a */
    public static final class a extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3172f2 f324365d;

        /* renamed from: e */
        public final /* synthetic */ float f324366e;

        /* renamed from: f */
        public final /* synthetic */ float f324367f;

        /* renamed from: g */
        public final /* synthetic */ float f324368g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC3154b0 f324369h;

        /* compiled from: DashedBorderCheckout.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/draw/g;", "Landroidx/compose/ui/draw/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/draw/g;)Landroidx/compose/ui/draw/k;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: w93.b$a$a, reason: collision with other inner class name */
        public static final class C90281a extends Lambda implements Function1<C3079g, C3083k> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC3172f2 f324370d;

            /* renamed from: e */
            public final /* synthetic */ float f324371e;

            /* renamed from: f */
            public final /* synthetic */ float f324372f;

            /* renamed from: g */
            public final /* synthetic */ float f324373g;

            /* renamed from: h */
            public final /* synthetic */ AbstractC3154b0 f324374h;

            /* compiled from: DashedBorderCheckout.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: w93.b$a$a$a, reason: collision with other inner class name */
            public static final class C90282a extends Lambda implements Function1<InterfaceC26241c, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Ref.ObjectRef<Stroke> f324375d;

                /* renamed from: e */
                public final /* synthetic */ AbstractC3179h1 f324376e;

                /* renamed from: f */
                public final /* synthetic */ Ref.ObjectRef<AbstractC3179h1> f324377f;

                /* renamed from: g */
                public final /* synthetic */ Ref.ObjectRef<InterfaceC3195l1> f324378g;

                /* renamed from: h */
                public final /* synthetic */ Ref.ObjectRef<InterfaceC3195l1> f324379h;

                /* renamed from: i */
                public final /* synthetic */ AbstractC3154b0 f324380i;

                /* renamed from: j */
                public final /* synthetic */ float f324381j;

                /* renamed from: k */
                public final /* synthetic */ float f324382k;

                /* renamed from: l */
                public final /* synthetic */ Ref.FloatRef f324383l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90282a(Ref.ObjectRef<Stroke> objectRef, AbstractC3179h1 abstractC3179h1, Ref.ObjectRef<AbstractC3179h1> objectRef2, Ref.ObjectRef<InterfaceC3195l1> objectRef3, Ref.ObjectRef<InterfaceC3195l1> objectRef4, AbstractC3154b0 abstractC3154b0, float f14, float f15, Ref.FloatRef floatRef) {
                    super(1);
                    this.f324375d = objectRef;
                    this.f324376e = abstractC3179h1;
                    this.f324377f = objectRef2;
                    this.f324378g = objectRef3;
                    this.f324379h = objectRef4;
                    this.f324380i = abstractC3154b0;
                    this.f324381j = f14;
                    this.f324382k = f15;
                    this.f324383l = floatRef;
                }

                /* renamed from: a */
                public final void m248088a(@NotNull InterfaceC26241c onDrawWithContent) {
                    Intrinsics.checkNotNullParameter(onDrawWithContent, "$this$onDrawWithContent");
                    onDrawWithContent.mo77875z0();
                    Ref.ObjectRef<Stroke> objectRef = this.f324375d;
                    if (objectRef.f160328d != null) {
                        C79027b.m248082h(onDrawWithContent, new DashedBorderOutlines(this.f324376e, this.f324377f.f160328d), new DashedBorderPaths(this.f324378g.f160328d, this.f324379h.f160328d), new DashedBorderBrushStroke(this.f324380i, objectRef.f160328d), new DashedBorderOnOff(this.f324381j, this.f324382k, null), this.f324383l.f160325d);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
                    m248088a(interfaceC26241c);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90281a(InterfaceC3172f2 interfaceC3172f2, float f14, float f15, float f16, AbstractC3154b0 abstractC3154b0) {
                super(1);
                this.f324370d = interfaceC3172f2;
                this.f324371e = f14;
                this.f324372f = f15;
                this.f324373g = f16;
                this.f324374h = abstractC3154b0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r18v0, types: [T, f1.k] */
            /* JADX WARN: Type inference failed for: r6v11, types: [T, androidx.compose.ui.graphics.l1] */
            /* JADX WARN: Type inference failed for: r6v5, types: [T, androidx.compose.ui.graphics.h1] */
            /* JADX WARN: Type inference failed for: r6v8, types: [T, androidx.compose.ui.graphics.l1] */
            /* JADX WARN: Type inference failed for: r9v14, types: [T, f1.k] */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C3083k invoke(@NotNull C3079g drawWithCache) {
                Intrinsics.checkNotNullParameter(drawWithCache, "$this$drawWithCache");
                AbstractC3179h1 abstractC3179h1Mo8675a = this.f324370d.mo8675a(drawWithCache.m12840d(), drawWithCache.getLayoutDirection(), drawWithCache);
                float fMo6765w1 = C42759h.m134764r(this.f324371e, C42759h.INSTANCE.m134770a()) ? 1.0f : drawWithCache.mo6765w1(this.f324371e);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                Ref.FloatRef floatRef = new Ref.FloatRef();
                Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                if (fMo6765w1 > 0.0f && C21067m.m61967h(drawWithCache.m12840d()) > 0.0f) {
                    if (abstractC3179h1Mo8675a instanceof AbstractC3179h1.b) {
                        objectRef2.f160328d = new Stroke(fMo6765w1, 0.0f, 0, 0, InterfaceC3199m1.Companion.m13492b(InterfaceC3199m1.INSTANCE, new float[]{drawWithCache.mo6765w1(this.f324372f), drawWithCache.mo6765w1(this.f324373g)}, 0.0f, 2, null), 14, null);
                    } else {
                        float f14 = fMo6765w1 * 1.2f;
                        float f15 = 2;
                        floatRef.f160325d = fMo6765w1 - (f14 / f15);
                        objectRef.f160328d = this.f324370d.mo8675a(C21068n.m61976a(C21067m.m61968i(drawWithCache.m12840d()) - (floatRef.f160325d * f15), C21067m.m61966g(drawWithCache.m12840d()) - (floatRef.f160325d * f15)), drawWithCache.getLayoutDirection(), drawWithCache);
                        objectRef2.f160328d = new Stroke(f14, 0.0f, 0, 0, InterfaceC3199m1.Companion.m13492b(InterfaceC3199m1.INSTANCE, new float[]{drawWithCache.mo6765w1(this.f324372f), drawWithCache.mo6765w1(this.f324373g)}, 0.0f, 2, null), 14, null);
                        objectRef3.f160328d = C79027b.m248085k(abstractC3179h1Mo8675a);
                        objectRef4.f160328d = C79027b.m248083i((AbstractC3179h1) objectRef.f160328d, floatRef.f160325d);
                    }
                }
                return drawWithCache.m12841r(new C90282a(objectRef2, abstractC3179h1Mo8675a, objectRef, objectRef4, objectRef3, this.f324374h, this.f324372f, this.f324373g, floatRef));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC3172f2 interfaceC3172f2, float f14, float f15, float f16, AbstractC3154b0 abstractC3154b0) {
            super(3);
            this.f324365d = interfaceC3172f2;
            this.f324366e = f14;
            this.f324367f = f15;
            this.f324368g = f16;
            this.f324369h = abstractC3154b0;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m248086a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(732742206);
            if (C3049b.m12463J()) {
                C3049b.m12472S(732742206, i14, -1, "com.expediagroup.egds.components.checkout.composables.modifiers.dashedBorder.<anonymous> (DashedBorderCheckout.kt:41)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1136102097);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f324365d) | interfaceC3048a.mo12277w(this.f324366e) | interfaceC3048a.mo12277w(this.f324367f) | interfaceC3048a.mo12277w(this.f324368g) | interfaceC3048a.mo12268t(this.f324369h);
            InterfaceC3172f2 interfaceC3172f2 = this.f324365d;
            float f14 = this.f324366e;
            float f15 = this.f324367f;
            float f16 = this.f324368g;
            AbstractC3154b0 abstractC3154b0 = this.f324369h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                C90281a c90281a = new C90281a(interfaceC3172f2, f14, f15, f16, abstractC3154b0);
                interfaceC3048a.mo12187I(c90281a);
                objMo12199O = c90281a;
            }
            interfaceC3048a.mo12262r();
            Modifier modifierThen = composed.then(C3082j.m12848c(companion, (Function1) objMo12199O));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierThen;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m248086a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: w93.b$b */
    public static final class b extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f324384d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC3154b0 f324385e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3172f2 f324386f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14, AbstractC3154b0 abstractC3154b0, InterfaceC3172f2 interfaceC3172f2) {
            super(1);
            this.f324384d = f14;
            this.f324385e = abstractC3154b0;
            this.f324386f = interfaceC3172f2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("border");
            c3523r1.getProperties().m15356c(OTUXParamsKeys.OT_UX_WIDTH, C42759h.m134760k(this.f324384d));
            if (this.f324385e instanceof SolidColor) {
                c3523r1.getProperties().m15356c("color", Color.m13116j(((SolidColor) this.f324385e).getValue()));
                c3523r1.m15215e(Color.m13116j(((SolidColor) this.f324385e).getValue()));
            } else {
                c3523r1.getProperties().m15356c("brush", this.f324385e);
            }
            c3523r1.getProperties().m15356c("shape", this.f324386f);
        }
    }

    /* renamed from: d */
    public static final void m248078d(InterfaceC26241c interfaceC26241c, boolean z14, AbstractC3179h1 abstractC3179h1, AbstractC3154b0 abstractC3154b0, DashedBorderOnOff dashedBorderOnOff, InterfaceC3195l1 interfaceC3195l1) {
        float fM61968i = C21067m.m61968i(interfaceC26241c.mo77893d());
        float fM61966g = C21067m.m61966g(interfaceC26241c.mo77893d());
        int iM13369b = C3182i0.INSTANCE.m13369b();
        InterfaceC26242d drawContext = interfaceC26241c.getDrawContext();
        long jMo77859d = drawContext.mo77859d();
        drawContext.mo77857b().mo13211v();
        try {
            drawContext.getTransform().mo77867a(0.0f, 0.0f, fM61968i, fM61966g, iM13369b);
            if (z14) {
                m248081g(interfaceC26241c, abstractC3179h1, abstractC3154b0, dashedBorderOnOff.getOn(), dashedBorderOnOff.getOff());
            } else {
                InterfaceC26244f.m77880N(interfaceC26241c, interfaceC3195l1, abstractC3154b0, 0.0f, new Stroke(0.0f, 0.0f, 0, 0, InterfaceC3199m1.Companion.m13492b(InterfaceC3199m1.INSTANCE, new float[]{interfaceC26241c.mo6765w1(dashedBorderOnOff.getOn()), interfaceC26241c.mo6765w1(dashedBorderOnOff.getOff())}, 0.0f, 2, null), 14, null), null, 0, 52, null);
            }
            drawContext.mo77857b().mo13207n();
            drawContext.mo77860e(jMo77859d);
        } catch (Throwable th4) {
            drawContext.mo77857b().mo13207n();
            drawContext.mo77860e(jMo77859d);
            throw th4;
        }
    }

    @NotNull
    /* renamed from: e */
    public static final Modifier m248079e(@NotNull Modifier dashedBorder, float f14, long j14, @NotNull InterfaceC3172f2 shape, float f15, float f16) {
        Intrinsics.checkNotNullParameter(dashedBorder, "$this$dashedBorder");
        Intrinsics.checkNotNullParameter(shape, "shape");
        return m248080f(dashedBorder, f14, new SolidColor(j14, null), shape, f15, f16);
    }

    @NotNull
    /* renamed from: f */
    public static final Modifier m248080f(@NotNull Modifier dashedBorder, float f14, @NotNull AbstractC3154b0 brush, @NotNull InterfaceC3172f2 shape, float f15, float f16) {
        Intrinsics.checkNotNullParameter(dashedBorder, "$this$dashedBorder");
        Intrinsics.checkNotNullParameter(brush, "brush");
        Intrinsics.checkNotNullParameter(shape, "shape");
        return C3093f.m12879b(dashedBorder, m248084j(f14, brush, shape), new a(shape, f14, f15, f16, brush));
    }

    /* renamed from: g */
    public static final void m248081g(InterfaceC26244f interfaceC26244f, AbstractC3179h1 abstractC3179h1, AbstractC3154b0 abstractC3154b0, float f14, float f15) {
        Intrinsics.m123813h(abstractC3179h1, "null cannot be cast to non-null type androidx.compose.ui.graphics.Outline.Rounded");
        C21065k roundRect = ((AbstractC3179h1.c) abstractC3179h1).getRoundRect();
        InterfaceC26244f.m77879M0(interfaceC26244f, abstractC3154b0, C21062h.m61909a(roundRect.getLeft(), roundRect.getTop()), C21068n.m61976a(roundRect.m61954j(), roundRect.m61948d()), roundRect.getTopLeftCornerRadius(), 0.0f, new Stroke(0.0f, 0.0f, 0, 0, InterfaceC3199m1.Companion.m13492b(InterfaceC3199m1.INSTANCE, new float[]{interfaceC26244f.mo6765w1(f14), interfaceC26244f.mo6765w1(f15)}, 0.0f, 2, null), 14, null), null, 0, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY, null);
    }

    /* renamed from: h */
    public static final void m248082h(InterfaceC26241c interfaceC26241c, DashedBorderOutlines dashedBorderOutlines, DashedBorderPaths dashedBorderPaths, DashedBorderBrushStroke dashedBorderBrushStroke, DashedBorderOnOff dashedBorderOnOff, float f14) {
        if (dashedBorderOutlines.getInsetOutline() == null || dashedBorderPaths.getPathClip() == null) {
            float width = dashedBorderBrushStroke.getStroke().getWidth();
            float f15 = width / 2;
            InterfaceC26244f.m77878K0(interfaceC26241c, dashedBorderBrushStroke.getBrush(), C21062h.m61909a(f15, f15), C21068n.m61976a(C21067m.m61968i(interfaceC26241c.mo77893d()) - width, C21067m.m61966g(interfaceC26241c.mo77893d()) - width), 0.0f, dashedBorderBrushStroke.getStroke(), null, 0, 104, null);
            return;
        }
        boolean z14 = (dashedBorderOutlines.getInsetOutline() instanceof AbstractC3179h1.c) && C21066l.m61959e(((AbstractC3179h1.c) dashedBorderOutlines.getInsetOutline()).getRoundRect());
        InterfaceC26242d drawContext = interfaceC26241c.getDrawContext();
        long jMo77859d = drawContext.mo77859d();
        drawContext.mo77857b().mo13211v();
        try {
            InterfaceC26246h transform = drawContext.getTransform();
            InterfaceC26246h.m77900i(transform, dashedBorderPaths.getPathClip(), 0, 2, null);
            if (z14) {
                transform.mo77868b(f14, f14);
            }
            if (z14) {
                AbstractC3179h1 insetOutline = dashedBorderOutlines.getInsetOutline();
                Intrinsics.m123813h(insetOutline, "null cannot be cast to non-null type androidx.compose.ui.graphics.Outline.Rounded");
                C21065k roundRect = ((AbstractC3179h1.c) insetOutline).getRoundRect();
                InterfaceC26244f.m77879M0(interfaceC26241c, dashedBorderBrushStroke.getBrush(), C21062h.m61909a(roundRect.getLeft(), roundRect.getTop()), C21068n.m61976a(roundRect.m61954j(), roundRect.m61948d()), roundRect.getTopLeftCornerRadius(), 0.0f, dashedBorderBrushStroke.getStroke(), null, 0, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY, null);
            } else if (dashedBorderPaths.getInsetPath() != null) {
                InterfaceC26244f.m77880N(interfaceC26241c, dashedBorderPaths.getInsetPath(), dashedBorderBrushStroke.getBrush(), 0.0f, dashedBorderBrushStroke.getStroke(), null, 0, 52, null);
            }
            drawContext.mo77857b().mo13207n();
            drawContext.mo77860e(jMo77859d);
            m248078d(interfaceC26241c, z14, dashedBorderOutlines.getOutline(), dashedBorderBrushStroke.getBrush(), dashedBorderOnOff, dashedBorderPaths.getPathClip());
        } catch (Throwable th4) {
            drawContext.mo77857b().mo13207n();
            drawContext.mo77860e(jMo77859d);
            throw th4;
        }
    }

    /* renamed from: i */
    public static final InterfaceC3195l1 m248083i(AbstractC3179h1 abstractC3179h1, float f14) {
        if (abstractC3179h1 instanceof AbstractC3179h1.c) {
            AbstractC3179h1.c cVar = (AbstractC3179h1.c) abstractC3179h1;
            if (!C21066l.m61959e(cVar.getRoundRect())) {
                InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
                InterfaceC3195l1.m13487r(interfaceC3195l1M13537a, cVar.getRoundRect(), null, 2, null);
                interfaceC3195l1M13537a.mo13470g(C21062h.m61909a(f14, f14));
                return interfaceC3195l1M13537a;
            }
        }
        if (!(abstractC3179h1 instanceof AbstractC3179h1.a)) {
            return null;
        }
        InterfaceC3195l1 interfaceC3195l1M13537a2 = C3213q.m13537a();
        interfaceC3195l1M13537a2.mo13474m(((AbstractC3179h1.a) abstractC3179h1).getPath(), C21062h.m61909a(f14, f14));
        return interfaceC3195l1M13537a2;
    }

    /* renamed from: j */
    public static final Function1<C3523r1, Unit> m248084j(float f14, AbstractC3154b0 abstractC3154b0, InterfaceC3172f2 interfaceC3172f2) {
        return C3513p1.m15203b() ? new b(f14, abstractC3154b0, interfaceC3172f2) : C3513p1.m15202a();
    }

    /* renamed from: k */
    public static final InterfaceC3195l1 m248085k(AbstractC3179h1 abstractC3179h1) {
        if (abstractC3179h1 instanceof AbstractC3179h1.c) {
            InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
            InterfaceC3195l1.m13487r(interfaceC3195l1M13537a, ((AbstractC3179h1.c) abstractC3179h1).getRoundRect(), null, 2, null);
            return interfaceC3195l1M13537a;
        }
        if (abstractC3179h1 instanceof AbstractC3179h1.a) {
            return ((AbstractC3179h1.a) abstractC3179h1).getPath();
        }
        return null;
    }
}
