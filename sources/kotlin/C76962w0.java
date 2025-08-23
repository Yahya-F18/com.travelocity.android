package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.C53423d0;
import kotlin.C76959v0;
import kotlin.C76959v0.a;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: InfiniteTransition.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001ae\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u0005\"\b\b\u0001\u0010\u0007*\u00020\u0006*\u00020\u00022\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aA\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e*\u00020\u00022\u0006\u0010\b\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"", PillElement.JSON_PROPERTY_LABEL, "Lv/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Landroidx/compose/runtime/a;II)Lv/v0;", "T", "Lv/q;", "V", "initialValue", "targetValue", "Lv/z1;", "typeConverter", "Lv/u0;", "animationSpec", "Ln0/d3;", "b", "(Lv/v0;Ljava/lang/Object;Ljava/lang/Object;Lv/z1;Lv/u0;Ljava/lang/String;Landroidx/compose/runtime/a;II)Ln0/d3;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v0;FFLv/u0;Ljava/lang/String;Landroidx/compose/runtime/a;II)Ln0/d3;", "animation-core_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.w0 */
/* loaded from: classes.dex */
public final class C76962w0 {

    /* compiled from: InfiniteTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Lv/q;", "V", "", "invoke", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.w0$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ T f312474d;

        /* renamed from: e */
        public final /* synthetic */ C76959v0.a<T, V> f312475e;

        /* renamed from: f */
        public final /* synthetic */ T f312476f;

        /* renamed from: g */
        public final /* synthetic */ C76956u0<T> f312477g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(T t14, C76959v0.a<T, V> aVar, T t15, C76956u0<T> c76956u0) {
            super(0);
            this.f312474d = t14;
            this.f312475e = aVar;
            this.f312476f = t15;
            this.f312477g = c76956u0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (Intrinsics.m123810e(this.f312474d, this.f312475e.m241170l()) && Intrinsics.m123810e(this.f312476f, this.f312475e.m241171m())) {
                return;
            }
            this.f312475e.m241169C(this.f312474d, this.f312476f, this.f312477g);
        }
    }

    /* compiled from: InfiniteTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lv/q;", "V", "Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: v.w0$b */
    public static final class b extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C76959v0 f312478d;

        /* renamed from: e */
        public final /* synthetic */ C76959v0.a<T, V> f312479e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"v/w0$b$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: v.w0$b$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C76959v0 f312480a;

            /* renamed from: b */
            public final /* synthetic */ C76959v0.a f312481b;

            public a(C76959v0 c76959v0, C76959v0.a aVar) {
                this.f312480a = c76959v0;
                this.f312481b = aVar;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f312480a.m241163j(this.f312481b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C76959v0 c76959v0, C76959v0.a<T, V> aVar) {
            super(1);
            this.f312478d = c76959v0;
            this.f312479e = aVar;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            this.f312478d.m241159f(this.f312479e);
            return new a(this.f312478d, this.f312479e);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC53426d3<Float> m241252a(@NotNull C76959v0 c76959v0, float f14, float f15, @NotNull C76956u0<Float> c76956u0, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-644770905, i14, -1, "androidx.compose.animation.core.animateFloat (InfiniteTransition.kt:316)");
        }
        int i16 = i14 << 3;
        InterfaceC53426d3<Float> interfaceC53426d3M241253b = m241253b(c76959v0, Float.valueOf(f14), Float.valueOf(f15), C76885b2.m240862e(FloatCompanionObject.f160314a), c76956u0, str2, interfaceC3048a, (i14 & 1022) | (57344 & i16) | (i16 & 458752), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53426d3M241253b;
    }

    @NotNull
    /* renamed from: b */
    public static final <T, V extends AbstractC76942q> InterfaceC53426d3<T> m241253b(@NotNull C76959v0 c76959v0, T t14, T t15, @NotNull InterfaceC76972z1<T, V> interfaceC76972z1, @NotNull C76956u0<T> c76956u0, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        C76959v0 c76959v02;
        Object obj;
        Object obj2;
        C76956u0<T> c76956u02;
        if ((i15 & 16) != 0) {
            str = "ValueAnimation";
        }
        String str2 = str;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1062847727, i14, -1, "androidx.compose.animation.core.animateValue (InfiniteTransition.kt:260)");
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            c76959v02 = c76959v0;
            obj = t14;
            obj2 = t15;
            c76956u02 = c76956u0;
            C76959v0.a aVar = c76959v02.new a(obj, obj2, interfaceC76972z1, c76956u02, str2);
            interfaceC3048a.mo12187I(aVar);
            objMo12199O = aVar;
        } else {
            c76959v02 = c76959v0;
            obj = t14;
            obj2 = t15;
            c76956u02 = c76956u0;
        }
        C76959v0.a aVar2 = (C76959v0.a) objMo12199O;
        boolean z14 = true;
        boolean z15 = ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12203Q(obj)) || (i14 & 48) == 32) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12203Q(obj2)) || (i14 & 384) == 256);
        if ((((57344 & i14) ^ 24576) <= 16384 || !interfaceC3048a.mo12203Q(c76956u02)) && (i14 & 24576) != 16384) {
            z14 = false;
        }
        boolean z16 = z15 | z14;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z16 || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new a(obj, aVar2, obj2, c76956u02);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        C90423g0.m167429i((Function0) objMo12199O2, interfaceC3048a, 0);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(c76959v02);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new b(c76959v02, aVar2);
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        C90423g0.m167423c(aVar2, (Function1) objMo12199O3, interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return aVar2;
    }

    @NotNull
    /* renamed from: c */
    public static final C76959v0 m241254c(String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 1) != 0) {
            str = "InfiniteTransition";
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1013651573, i14, -1, "androidx.compose.animation.core.rememberInfiniteTransition (InfiniteTransition.kt:44)");
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C76959v0(str);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C76959v0 c76959v0 = (C76959v0) objMo12199O;
        c76959v0.m241164k(interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c76959v0;
    }
}
