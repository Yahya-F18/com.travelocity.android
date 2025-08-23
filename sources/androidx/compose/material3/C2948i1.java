package androidx.compose.material3;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.C3220s1;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.AbstractC53500u1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: Surface.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001ah\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a8\u0010\u0013\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0012H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\"\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0007H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00188\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/f2;", "shape", "Landroidx/compose/ui/graphics/Color;", "color", "contentColor", "Ll2/h;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/j;", "border", "Lkotlin/Function0;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/f2;JJFFLandroidx/compose/foundation/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "backgroundColor", "", "d", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/f2;JLandroidx/compose/foundation/j;F)Landroidx/compose/ui/Modifier;", "elevation", "e", "(JFLandroidx/compose/runtime/a;I)J", "Ln0/u1;", "Ln0/u1;", "getLocalAbsoluteTonalElevation", "()Ln0/u1;", "LocalAbsoluteTonalElevation", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.i1 */
/* loaded from: classes.dex */
public final class C2948i1 {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<C42759h> f16917a = C53482q.m167588d(null, a.f16918d, 1, null);

    /* compiled from: Surface.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ll2/h;", "g", "()F"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.i1$a */
    public static final class a extends Lambda implements Function0<C42759h> {

        /* renamed from: d */
        public static final a f16918d = new a();

        public a() {
            super(0);
        }

        /* renamed from: g */
        public final float m11790g() {
            return C42759h.m134762p(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C42759h invoke() {
            return C42759h.m134760k(m11790g());
        }
    }

    /* compiled from: Surface.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.i1$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f16919d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3172f2 f16920e;

        /* renamed from: f */
        public final /* synthetic */ long f16921f;

        /* renamed from: g */
        public final /* synthetic */ float f16922g;

        /* renamed from: h */
        public final /* synthetic */ BorderStroke f16923h;

        /* renamed from: i */
        public final /* synthetic */ float f16924i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f16925j;

        /* compiled from: Surface.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.i1$b$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final a f16926d = new a();

            public a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
                C77035t.m241630c0(interfaceC77038w, true);
            }
        }

        /* compiled from: Surface.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material3.SurfaceKt$Surface$1$3", m123675f = "Surface.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material3.i1$b$b, reason: collision with other inner class name */
        public static final class C89211b extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f16927d;

            public C89211b(Continuation<? super C89211b> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89211b(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f16927d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
                return ((C89211b) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, InterfaceC3172f2 interfaceC3172f2, long j14, float f14, BorderStroke borderStroke, float f15, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f16919d = modifier;
            this.f16920e = interfaceC3172f2;
            this.f16921f = j14;
            this.f16922g = f14;
            this.f16923h = borderStroke;
            this.f16924i = f15;
            this.f16925j = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-70914509, i14, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:108)");
            }
            Modifier modifierM144485d = C45869m0.m144485d(C77028m.m241497e(C2948i1.m11788d(this.f16919d, this.f16920e, C2948i1.m11789e(this.f16921f, this.f16922g, interfaceC3048a, 0), this.f16923h, ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(this.f16924i)), false, a.f16926d), Unit.f159932a, new C89211b(null));
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f16925j;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), true);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM144485d);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            function2.invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: a */
    public static final void m11785a(Modifier modifier, InterfaceC3172f2 interfaceC3172f2, long j14, long j15, float f14, float f15, BorderStroke borderStroke, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 1) != 0) {
            modifier = Modifier.INSTANCE;
        }
        if ((i15 & 2) != 0) {
            interfaceC3172f2 = C3220s1.m13574a();
        }
        if ((i15 & 4) != 0) {
            j14 = C3004v.f17500a.m12077a(interfaceC3048a, 6).getSurface();
        }
        if ((i15 & 8) != 0) {
            j15 = C2937f.m11705c(j14, interfaceC3048a, (i14 >> 6) & 14);
        }
        if ((i15 & 16) != 0) {
            f14 = C42759h.m134762p(0);
        }
        if ((i15 & 32) != 0) {
            f15 = C42759h.m134762p(0);
        }
        if ((i15 & 64) != 0) {
            borderStroke = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-513881741, i14, -1, "androidx.compose.material3.Surface (Surface.kt:102)");
        }
        AbstractC53500u1<C42759h> abstractC53500u1 = f16917a;
        float fM134762p = C42759h.m134762p(((C42759h) interfaceC3048a.mo12231e(abstractC53500u1)).m134769v() + f14);
        C53482q.m167586b(new C53504v1[]{C2972k.m11899a().m167645d(Color.m13116j(j15)), abstractC53500u1.m167645d(C42759h.m134760k(fM134762p))}, C76975c.m241308e(-70914509, true, new b(modifier, interfaceC3172f2, j14, fM134762p, borderStroke, f15, function2), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }

    /* renamed from: d */
    public static final Modifier m11788d(Modifier modifier, InterfaceC3172f2 interfaceC3172f2, long j14, BorderStroke borderStroke, float f14) {
        InterfaceC3172f2 interfaceC3172f22;
        Modifier modifierM13760c;
        if (f14 > 0.0f) {
            interfaceC3172f22 = interfaceC3172f2;
            modifierM13760c = C3244y0.m13760c(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f14, 0.0f, 0.0f, 0.0f, 0.0f, 0L, interfaceC3172f22, false, null, 0L, 0L, 0, 124895, null);
        } else {
            interfaceC3172f22 = interfaceC3172f2;
            modifierM13760c = Modifier.INSTANCE;
        }
        return C3080h.m12843a(C1882e.m6777c(modifier.then(modifierM13760c).then(borderStroke != null ? BorderKt.m6643e(Modifier.INSTANCE, borderStroke, interfaceC3172f22) : Modifier.INSTANCE), j14, interfaceC3172f22), interfaceC3172f22);
    }

    /* renamed from: e */
    public static final long m11789e(long j14, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2079918090, i14, -1, "androidx.compose.material3.surfaceColorAtElevation (Surface.kt:465)");
        }
        long jM11703a = C2937f.m11703a(C3004v.f17500a.m12077a(interfaceC3048a, 6), j14, f14, interfaceC3048a, (i14 << 3) & 1008);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return jM11703a;
    }
}
