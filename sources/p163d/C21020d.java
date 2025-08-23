package p163d;

import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC1524s;
import androidx.view.C1525t;
import androidx.view.InterfaceC1528w;
import androidx.view.InterfaceC4149x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53423d0;
import kotlin.C53493s2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: BackHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b²\u0006\u0012\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\nX\u008a\u0084\u0002"}, m122960d2 = {"", "enabled", "Lkotlin/Function0;", "", "onBack", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "currentOnBack", "activity-compose_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d.d */
/* loaded from: classes.dex */
public final class C21020d {

    /* compiled from: BackHandler.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: d.d$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ d f72509d;

        /* renamed from: e */
        public final /* synthetic */ boolean f72510e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar, boolean z14) {
            super(0);
            this.f72509d = dVar;
            this.f72510e = z14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f72509d.setEnabled(this.f72510e);
        }
    }

    /* compiled from: BackHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: d.d$b */
    public static final class b extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C1525t f72511d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC4149x f72512e;

        /* renamed from: f */
        public final /* synthetic */ d f72513f;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"d/d$b$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: d.d$b$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ d f72514a;

            public a(d dVar) {
                this.f72514a = dVar;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f72514a.remove();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C1525t c1525t, InterfaceC4149x interfaceC4149x, d dVar) {
            super(1);
            this.f72511d = c1525t;
            this.f72512e = interfaceC4149x;
            this.f72513f = dVar;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            this.f72511d.m4805i(this.f72512e, this.f72513f);
            return new a(this.f72513f);
        }
    }

    /* compiled from: BackHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: d.d$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f72515d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f72516e;

        /* renamed from: f */
        public final /* synthetic */ int f72517f;

        /* renamed from: g */
        public final /* synthetic */ int f72518g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f72515d = z14;
            this.f72516e = function0;
            this.f72517f = i14;
            this.f72518g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C21020d.m61607a(this.f72515d, this.f72516e, interfaceC3048a, this.f72517f | 1, this.f72518g);
        }
    }

    /* compiled from: BackHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"d/d$d", "Landroidx/activity/s;", "", "handleOnBackPressed", "()V", "activity-compose_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: d.d$d */
    public static final class d extends AbstractC1524s {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC53426d3<Function0<Unit>> f72519a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(boolean z14, InterfaceC53426d3<? extends Function0<Unit>> interfaceC53426d3) {
            super(z14);
            this.f72519a = interfaceC53426d3;
        }

        @Override // androidx.view.AbstractC1524s
        public void handleOnBackPressed() {
            C21020d.m61608b(this.f72519a).invoke();
        }
    }

    /* renamed from: a */
    public static final void m61607a(boolean z14, @NotNull Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-361453782);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(function0) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z14 = true;
            }
            InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(function0, interfaceC3048aMo12172C, (i16 >> 3) & 14);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new d(z14, interfaceC53426d3M167631r);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            d dVar = (d) objMo12199O;
            Boolean boolValueOf = Boolean.valueOf(z14);
            interfaceC3048aMo12172C.mo12197N(-3686552);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(boolValueOf) | interfaceC3048aMo12172C.mo12268t(dVar);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new a(dVar, z14);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C90423g0.m167429i((Function0) objMo12199O2, interfaceC3048aMo12172C, 0);
            InterfaceC1528w interfaceC1528wM61616a = C21023g.f72524a.m61616a(interfaceC3048aMo12172C, 6);
            if (interfaceC1528wM61616a == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
            }
            C1525t onBackPressedDispatcher = interfaceC1528wM61616a.getOnBackPressedDispatcher();
            InterfaceC4149x interfaceC4149x = (InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            C90423g0.m167422b(interfaceC4149x, onBackPressedDispatcher, new b(onBackPressedDispatcher, interfaceC4149x, dVar), interfaceC3048aMo12172C, 72);
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new c(z14, function0, i14, i15));
    }

    /* renamed from: b */
    public static final Function0<Unit> m61608b(InterfaceC53426d3<? extends Function0<Unit>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }
}
