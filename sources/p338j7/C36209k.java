package p338j7;

import androidx.compose.animation.C1829o;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C1525t;
import androidx.view.C4098h1;
import androidx.view.InterfaceC1528w;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C33744n;
import kotlin.C33755x;
import kotlin.C33756y;
import kotlin.C53423d0;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p163d.C21023g;
import p338j7.C36202d;
import p658v0.C76975c;
import p723x0.C81229g;
import p723x0.InterfaceC81227e;
import p727x4.C81550a;

/* compiled from: NavHost.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aN\u0010\f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Li7/b0;", "navController", "", "startDestination", "Landroidx/compose/ui/Modifier;", "modifier", PlaceTypes.ROUTE, "Lkotlin/Function1;", "Li7/y;", "", "Lkotlin/ExtensionFunctionType;", "builder", "b", "(Li7/b0;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Li7/x;", "graph", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/b0;Li7/x;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "navigation-compose_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: j7.k */
/* loaded from: classes12.dex */
public final class C36209k {

    /* compiled from: NavHost.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.k$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f138904d;

        /* renamed from: e */
        public final /* synthetic */ String f138905e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f138906f;

        /* renamed from: g */
        public final /* synthetic */ String f138907g;

        /* renamed from: h */
        public final /* synthetic */ Function1<C33756y, Unit> f138908h;

        /* renamed from: i */
        public final /* synthetic */ int f138909i;

        /* renamed from: j */
        public final /* synthetic */ int f138910j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C33721b0 c33721b0, String str, Modifier modifier, String str2, Function1<? super C33756y, Unit> function1, int i14, int i15) {
            super(2);
            this.f138904d = c33721b0;
            this.f138905e = str;
            this.f138906f = modifier;
            this.f138907g = str2;
            this.f138908h = function1;
            this.f138909i = i14;
            this.f138910j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36209k.m108300b(this.f138904d, this.f138905e, this.f138906f, this.f138907g, this.f138908h, interfaceC3048a, this.f138909i | 1, this.f138910j);
        }
    }

    /* compiled from: NavHost.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.k$b */
    public static final class b extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f138911d;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"j7/k$b$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
        /* renamed from: j7.k$b$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C33721b0 f138912a;

            public a(C33721b0 c33721b0) {
                this.f138912a = c33721b0;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f138912a.mo100021s(false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C33721b0 c33721b0) {
            super(1);
            this.f138911d = c33721b0;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            this.f138911d.mo100021s(true);
            return new a(this.f138911d);
        }
    }

    /* compiled from: NavHost.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.k$c */
    public static final class c extends Lambda implements Function3<String, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f138913d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<List<C33744n>> f138914e;

        /* renamed from: f */
        public final /* synthetic */ C36202d f138915f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC81227e f138916g;

        /* compiled from: NavHost.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
        /* renamed from: j7.k$c$a */
        public static final class a extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f138917d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53426d3<List<C33744n>> f138918e;

            /* renamed from: f */
            public final /* synthetic */ C36202d f138919f;

            /* compiled from: Effects.kt */
            @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"j7/k$c$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
            /* renamed from: j7.k$c$a$a, reason: collision with other inner class name */
            public static final class C89833a implements InterfaceC53418c0 {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC53426d3 f138920a;

                /* renamed from: b */
                public final /* synthetic */ C36202d f138921b;

                public C89833a(InterfaceC53426d3 interfaceC53426d3, C36202d c36202d) {
                    this.f138920a = interfaceC53426d3;
                    this.f138921b = c36202d;
                }

                @Override // kotlin.InterfaceC53418c0
                public void dispose() {
                    Iterator it = C36209k.m108301c(this.f138920a).iterator();
                    while (it.hasNext()) {
                        this.f138921b.m108270m((C33744n) it.next());
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53426d3<? extends List<C33744n>> interfaceC53426d3, C36202d c36202d) {
                super(1);
                this.f138917d = interfaceC53449i1;
                this.f138918e = interfaceC53426d3;
                this.f138919f = c36202d;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                if (C36209k.m108302d(this.f138917d)) {
                    List listM108301c = C36209k.m108301c(this.f138918e);
                    C36202d c36202d = this.f138919f;
                    Iterator it = listM108301c.iterator();
                    while (it.hasNext()) {
                        c36202d.m108270m((C33744n) it.next());
                    }
                    C36209k.m108303e(this.f138917d, false);
                }
                return new C89833a(this.f138918e, this.f138919f);
            }
        }

        /* compiled from: NavHost.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
        /* renamed from: j7.k$c$b */
        public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C33744n f138922d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C33744n c33744n) {
                super(2);
                this.f138922d = c33744n;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                } else {
                    ((C36202d.b) this.f138922d.getDestination()).m108271K().invoke(this.f138922d, interfaceC3048a, 8);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53426d3<? extends List<C33744n>> interfaceC53426d3, C36202d c36202d, InterfaceC81227e interfaceC81227e) {
            super(3);
            this.f138913d = interfaceC53449i1;
            this.f138914e = interfaceC53426d3;
            this.f138915f = c36202d;
            this.f138916g = interfaceC81227e;
        }

        /* renamed from: a */
        public final void m108308a(@NotNull String it, InterfaceC3048a interfaceC3048a, int i14) {
            Object objPrevious;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 14) == 0) {
                i14 |= interfaceC3048a.mo12268t(it) ? 4 : 2;
            }
            if ((i14 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            List listM108301c = C36209k.m108301c(this.f138914e);
            ListIterator listIterator = listM108301c.listIterator(listM108301c.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator.previous();
                    if (Intrinsics.m123810e(it, ((C33744n) objPrevious).getId())) {
                        break;
                    }
                }
            }
            C33744n c33744n = (C33744n) objPrevious;
            Unit unit = Unit.f159932a;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f138913d;
            InterfaceC53426d3<List<C33744n>> interfaceC53426d3 = this.f138914e;
            C36202d c36202d = this.f138915f;
            interfaceC3048a.mo12197N(-3686095);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53449i1) | interfaceC3048a.mo12268t(interfaceC53426d3) | interfaceC3048a.mo12268t(c36202d);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(interfaceC53449i1, interfaceC53426d3, c36202d);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C90423g0.m167423c(unit, (Function1) objMo12199O, interfaceC3048a, 0);
            if (c33744n == null) {
                return;
            }
            C36206h.m108286a(c33744n, this.f138916g, C76975c.m241305b(interfaceC3048a, -631736544, true, new b(c33744n)), interfaceC3048a, 456);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(String str, InterfaceC3048a interfaceC3048a, Integer num) {
            m108308a(str, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: NavHost.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.k$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f138923d;

        /* renamed from: e */
        public final /* synthetic */ C33755x f138924e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f138925f;

        /* renamed from: g */
        public final /* synthetic */ int f138926g;

        /* renamed from: h */
        public final /* synthetic */ int f138927h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C33721b0 c33721b0, C33755x c33755x, Modifier modifier, int i14, int i15) {
            super(2);
            this.f138923d = c33721b0;
            this.f138924e = c33755x;
            this.f138925f = modifier;
            this.f138926g = i14;
            this.f138927h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36209k.m108299a(this.f138923d, this.f138924e, this.f138925f, interfaceC3048a, this.f138926g | 1, this.f138927h);
        }
    }

    /* compiled from: NavHost.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.k$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f138928d;

        /* renamed from: e */
        public final /* synthetic */ C33755x f138929e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f138930f;

        /* renamed from: g */
        public final /* synthetic */ int f138931g;

        /* renamed from: h */
        public final /* synthetic */ int f138932h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C33721b0 c33721b0, C33755x c33755x, Modifier modifier, int i14, int i15) {
            super(2);
            this.f138928d = c33721b0;
            this.f138929e = c33755x;
            this.f138930f = modifier;
            this.f138931g = i14;
            this.f138932h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36209k.m108299a(this.f138928d, this.f138929e, this.f138930f, interfaceC3048a, this.f138931g | 1, this.f138932h);
        }
    }

    /* compiled from: NavHost.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.k$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f138933d;

        /* renamed from: e */
        public final /* synthetic */ C33755x f138934e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f138935f;

        /* renamed from: g */
        public final /* synthetic */ int f138936g;

        /* renamed from: h */
        public final /* synthetic */ int f138937h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C33721b0 c33721b0, C33755x c33755x, Modifier modifier, int i14, int i15) {
            super(2);
            this.f138933d = c33721b0;
            this.f138934e = c33755x;
            this.f138935f = modifier;
            this.f138936g = i14;
            this.f138937h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36209k.m108299a(this.f138933d, this.f138934e, this.f138935f, interfaceC3048a, this.f138936g | 1, this.f138937h);
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.k$g */
    public static final class g implements InterfaceC5604i<List<? extends C33744n>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f138938d;

        /* compiled from: Emitters.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 6, 0})
        /* renamed from: j7.k$g$a */
        public static final class a<T> implements InterfaceC5606j, SuspendFunction {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f138939d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "androidx.navigation.compose.NavHostKt$NavHost$lambda-4$$inlined$map$1$2", m123675f = "NavHost.kt", m123676l = {224}, m123677m = "emit")
            /* renamed from: j7.k$g$a$a, reason: collision with other inner class name */
            public static final class C89834a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f138940d;

                /* renamed from: e */
                public int f138941e;

                public C89834a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f138940d = obj;
                    this.f138941e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j) {
                this.f138939d = interfaceC5606j;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof p338j7.C36209k.g.a.C89834a
                    if (r0 == 0) goto L13
                    r0 = r8
                    j7.k$g$a$a r0 = (p338j7.C36209k.g.a.C89834a) r0
                    int r1 = r0.f138941e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f138941e = r1
                    goto L18
                L13:
                    j7.k$g$a$a r0 = new j7.k$g$a$a
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.f138940d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f138941e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r8)
                    goto L6d
                L29:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L31:
                    kotlin.ResultKt.m122984b(r8)
                    aw3.j r6 = r6.f138939d
                    java.util.List r7 = (java.util.List) r7
                    java.lang.Iterable r7 = (java.lang.Iterable) r7
                    java.util.ArrayList r8 = new java.util.ArrayList
                    r8.<init>()
                    java.util.Iterator r7 = r7.iterator()
                L43:
                    boolean r2 = r7.hasNext()
                    if (r2 == 0) goto L64
                    java.lang.Object r2 = r7.next()
                    r4 = r2
                    i7.n r4 = (kotlin.C33744n) r4
                    i7.u r4 = r4.getDestination()
                    java.lang.String r4 = r4.getNavigatorName()
                    java.lang.String r5 = "composable"
                    boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r5)
                    if (r4 == 0) goto L43
                    r8.add(r2)
                    goto L43
                L64:
                    r0.f138941e = r3
                    java.lang.Object r6 = r6.emit(r8, r0)
                    if (r6 != r1) goto L6d
                    return r1
                L6d:
                    kotlin.Unit r6 = kotlin.Unit.f159932a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: p338j7.C36209k.g.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public g(InterfaceC5604i interfaceC5604i) {
            this.f138938d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(@NotNull InterfaceC5606j<? super List<? extends C33744n>> interfaceC5606j, @NotNull Continuation continuation) {
            Object objCollect = this.f138938d.collect(new a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final void m108299a(@NotNull C33721b0 navController, @NotNull C33755x graph, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(graph, "graph");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-957014592);
        if ((i15 & 4) != 0) {
            modifier = Modifier.INSTANCE;
        }
        Modifier modifier2 = modifier;
        InterfaceC4149x interfaceC4149x = (InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 8);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("NavHost requires a ViewModelStoreOwner to be provided via LocalViewModelStoreOwner");
        }
        InterfaceC1528w interfaceC1528wM61616a = C21023g.f72524a.m61616a(interfaceC3048aMo12172C, 8);
        C1525t onBackPressedDispatcher = interfaceC1528wM61616a != null ? interfaceC1528wM61616a.getOnBackPressedDispatcher() : null;
        navController.mo100022y0(interfaceC4149x);
        C4098h1 viewModelStore = interfaceC4101i1M258235a.getViewModelStore();
        Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStoreOwner.viewModelStore");
        navController.mo100020A0(viewModelStore);
        if (onBackPressedDispatcher != null) {
            navController.mo100023z0(onBackPressedDispatcher);
        }
        C90423g0.m167423c(navController, new b(navController), interfaceC3048aMo12172C, 8);
        navController.m100305w0(graph);
        InterfaceC81227e interfaceC81227eM256820a = C81229g.m256820a(interfaceC3048aMo12172C, 0);
        AbstractC33737j0 abstractC33737j0Mo100178e = navController.get_navigatorProvider().mo100178e("composable");
        C36202d c36202d = abstractC33737j0Mo100178e instanceof C36202d ? (C36202d) abstractC33737j0Mo100178e : null;
        if (c36202d == null) {
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F == null) {
                return;
            }
            interfaceC53450i2Mo12181F.mo12535a(new e(navController, graph, modifier2, i14, i15));
            return;
        }
        InterfaceC5625s0<List<C33744n>> interfaceC5625s0M100263J = navController.m100263J();
        interfaceC3048aMo12172C.mo12197N(-3686930);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC5625s0M100263J);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new g(navController.m100263J());
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        InterfaceC53426d3 interfaceC53426d3M167614a = C53493s2.m167614a((InterfaceC5604i) objMo12199O, C41063f.m123527n(), null, interfaceC3048aMo12172C, 8, 2);
        C33744n c33744n = (C33744n) CollectionsKt.m123306I0(m108301c(interfaceC53426d3M167614a));
        interfaceC3048aMo12172C.mo12197N(-3687241);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12221Z();
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
        interfaceC3048aMo12172C.mo12197N(1822173528);
        if (c33744n != null) {
            C1829o.m6474b(c33744n.getId(), modifier2, null, C76975c.m241305b(interfaceC3048aMo12172C, 1319254703, true, new c(interfaceC53449i1, interfaceC53426d3M167614a, c36202d, interfaceC81227eM256820a)), interfaceC3048aMo12172C, ((i14 >> 3) & 112) | 3072, 4);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
        }
        interfaceC3048aMo12172C.mo12221Z();
        AbstractC33737j0 abstractC33737j0Mo100178e2 = navController.get_navigatorProvider().mo100178e("dialog");
        C36205g c36205g = abstractC33737j0Mo100178e2 instanceof C36205g ? (C36205g) abstractC33737j0Mo100178e2 : null;
        if (c36205g == null) {
            InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F2 == null) {
                return;
            }
            interfaceC53450i2Mo12181F2.mo12535a(new f(navController, graph, modifier2, i14, i15));
            return;
        }
        C36203e.m108272a(c36205g, interfaceC3048aMo12172C, 0);
        InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F3 == null) {
            return;
        }
        interfaceC53450i2Mo12181F3.mo12535a(new d(navController, graph, modifier2, i14, i15));
    }

    /* renamed from: b */
    public static final void m108300b(@NotNull C33721b0 navController, @NotNull String startDestination, Modifier modifier, String str, @NotNull Function1<? super C33756y, Unit> builder, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(startDestination, "startDestination");
        Intrinsics.checkNotNullParameter(builder, "builder");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(141827520);
        if ((i15 & 4) != 0) {
            modifier = Modifier.INSTANCE;
        }
        Modifier modifier2 = modifier;
        if ((i15 & 8) != 0) {
            str = null;
        }
        String str2 = str;
        interfaceC3048aMo12172C.mo12197N(-3686095);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(str2) | interfaceC3048aMo12172C.mo12268t(startDestination) | interfaceC3048aMo12172C.mo12268t(builder);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            C33756y c33756y = new C33756y(navController.get_navigatorProvider(), startDestination, str2);
            builder.invoke(c33756y);
            objMo12199O = c33756y.mo100406a();
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        m108299a(navController, (C33755x) objMo12199O, modifier2, interfaceC3048aMo12172C, (i14 & 896) | 72, 0);
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new a(navController, startDestination, modifier2, str2, builder, i14, i15));
    }

    /* renamed from: c */
    public static final List<C33744n> m108301c(InterfaceC53426d3<? extends List<C33744n>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: d */
    public static final boolean m108302d(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: e */
    public static final void m108303e(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }
}
