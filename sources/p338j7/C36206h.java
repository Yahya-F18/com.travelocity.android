package p338j7;

import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.ref.WeakReference;
import kotlin.C33744n;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p723x0.InterfaceC81227e;
import p727x4.C81550a;
import p727x4.C81552c;

/* compiled from: NavBackStackEntryProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a)\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\b\u001a\u00020\u0004*\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Li7/n;", "Lx0/e;", "saveableStateHolder", "Lkotlin/Function0;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/n;Lx0/e;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "b", "(Lx0/e;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "navigation-compose_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: j7.h */
/* loaded from: classes12.dex */
public final class C36206h {

    /* compiled from: NavBackStackEntryProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.h$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC81227e f138891d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f138892e;

        /* renamed from: f */
        public final /* synthetic */ int f138893f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC81227e interfaceC81227e, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f138891d = interfaceC81227e;
            this.f138892e = function2;
            this.f138893f = i14;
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
                C36206h.m108287b(this.f138891d, this.f138892e, interfaceC3048a, ((this.f138893f >> 3) & 112) | 8);
            }
        }
    }

    /* compiled from: NavBackStackEntryProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.h$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33744n f138894d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC81227e f138895e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f138896f;

        /* renamed from: g */
        public final /* synthetic */ int f138897g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(C33744n c33744n, InterfaceC81227e interfaceC81227e, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f138894d = c33744n;
            this.f138895e = interfaceC81227e;
            this.f138896f = function2;
            this.f138897g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36206h.m108286a(this.f138894d, this.f138895e, this.f138896f, interfaceC3048a, this.f138897g | 1);
        }
    }

    /* compiled from: NavBackStackEntryProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.h$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC81227e f138898d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f138899e;

        /* renamed from: f */
        public final /* synthetic */ int f138900f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC81227e interfaceC81227e, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f138898d = interfaceC81227e;
            this.f138899e = function2;
            this.f138900f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36206h.m108287b(this.f138898d, this.f138899e, interfaceC3048a, this.f138900f | 1);
        }
    }

    /* renamed from: a */
    public static final void m108286a(@NotNull C33744n c33744n, @NotNull InterfaceC81227e saveableStateHolder, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(c33744n, "<this>");
        Intrinsics.checkNotNullParameter(saveableStateHolder, "saveableStateHolder");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1579360880);
        C53482q.m167586b(new C53504v1[]{C81550a.f337110a.m258236b(c33744n), AndroidCompositionLocals_androidKt.getLocalLifecycleOwner().m167645d(c33744n), AndroidCompositionLocals_androidKt.m14823j().m167645d(c33744n)}, C76975c.m241305b(interfaceC3048aMo12172C, -52928304, true, new a(saveableStateHolder, content, i14)), interfaceC3048aMo12172C, 56);
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new b(c33744n, saveableStateHolder, content, i14));
    }

    /* renamed from: b */
    public static final void m108287b(InterfaceC81227e interfaceC81227e, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC78835a defaultViewModelCreationExtras;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1211832233);
        interfaceC3048aMo12172C.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        if (interfaceC4101i1M258235a instanceof InterfaceC4121o) {
            defaultViewModelCreationExtras = ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras();
            Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "{\n        viewModelStore…ModelCreationExtras\n    }");
        } else {
            defaultViewModelCreationExtras = AbstractC78835a.a.f323498b;
        }
        AbstractC4086d1 abstractC4086d1M258241d = C81552c.m258241d(C36199a.class, interfaceC4101i1M258235a, null, null, defaultViewModelCreationExtras, interfaceC3048aMo12172C, 36936, 0);
        interfaceC3048aMo12172C.mo12221Z();
        C36199a c36199a = (C36199a) abstractC4086d1M258241d;
        c36199a.m108264q3(new WeakReference<>(interfaceC81227e));
        interfaceC81227e.mo8098e(c36199a.getId(), function2, interfaceC3048aMo12172C, (i14 & 112) | 520);
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new c(interfaceC81227e, function2, i14));
    }
}
