package androidx.constraintlayout.compose;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.constraintlayout.compose.C3678o;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.InterfaceC53425d2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p760y0.C84471z;

/* compiled from: ConstraintLayout.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\"\u0010&\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, m122960d2 = {"Landroidx/constraintlayout/compose/o;", "Landroidx/constraintlayout/compose/n;", "Ln0/d2;", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "scope", "<init>", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;)V", "Landroidx/constraintlayout/compose/n0;", "state", "", "Landroidx/compose/ui/layout/j0;", "measurables", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/n0;Ljava/util/List;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)Z", "b", "()V", PhoneLaunchActivity.TAG, "e", "d", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "getScope", "()Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "Ly0/z;", "Ly0/z;", "observer", "g", "Z", "getKnownDirty", "()Z", "k", "(Z)V", "knownDirty", "Lkotlin/Function1;", "h", "Lkotlin/jvm/functions/Function1;", "onCommitAffectingConstrainLambdas", "", "Landroidx/constraintlayout/compose/k;", "i", "Ljava/util/List;", "previousDatas", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.o */
/* loaded from: classes.dex */
public final class C3678o implements InterfaceC3676n, InterfaceC53425d2 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ConstraintLayoutScope scope;

    /* renamed from: e, reason: from kotlin metadata */
    public Handler handler;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C84471z observer;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean knownDirty;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function1<Unit, Unit> onCommitAffectingConstrainLambdas;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<C3670k> previousDatas;

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.o$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<InterfaceC3318j0> f20382d;

        /* renamed from: e */
        public final /* synthetic */ C3677n0 f20383e;

        /* renamed from: f */
        public final /* synthetic */ C3678o f20384f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends InterfaceC3318j0> list, C3677n0 c3677n0, C3678o c3678o) {
            super(0);
            this.f20382d = list;
            this.f20383e = c3677n0;
            this.f20384f = c3678o;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            List<InterfaceC3318j0> list = this.f20382d;
            C3677n0 c3677n0 = this.f20383e;
            C3678o c3678o = this.f20384f;
            int size = list.size() - 1;
            if (size < 0) {
                return;
            }
            int i14 = 0;
            while (true) {
                int i15 = i14 + 1;
                Object objMo14135a = list.get(i14).getParentData();
                C3670k c3670k = objMo14135a instanceof C3670k ? (C3670k) objMo14135a : null;
                if (c3670k != null) {
                    C3660f c3660f = new C3660f(c3670k.getRef().getId());
                    c3670k.m15695a().invoke(c3660f);
                    c3660f.m15639a(c3677n0);
                }
                c3678o.previousDatas.add(c3670k);
                if (i15 > size) {
                    return;
                } else {
                    i14 = i15;
                }
            }
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", "Lkotlin/Function0;"}, m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.o$b */
    public static final class b extends Lambda implements Function1<Function0<? extends Unit>, Unit> {
        public b() {
            super(1);
        }

        /* renamed from: h */
        public static final void m15749h(Function0 tmp0) {
            Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
            tmp0.invoke();
        }

        /* renamed from: g */
        public final void m15750g(@NotNull final Function0<Unit> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (Intrinsics.m123810e(Looper.myLooper(), Looper.getMainLooper())) {
                it.invoke();
                return;
            }
            Handler handler = C3678o.this.handler;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                C3678o.this.handler = handler;
            }
            handler.post(new Runnable() { // from class: androidx.constraintlayout.compose.p
                @Override // java.lang.Runnable
                public final void run() {
                    C3678o.b.m15749h(it);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
            m15750g(function0);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", "", "<anonymous parameter 0>"}, m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.o$c */
    public static final class c extends Lambda implements Function1<Unit, Unit> {
        public c() {
            super(1);
        }

        /* renamed from: a */
        public final void m15751a(@NotNull Unit noName_0) {
            Intrinsics.checkNotNullParameter(noName_0, "$noName_0");
            C3678o.this.m15747k(true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Unit unit) {
            m15751a(unit);
            return Unit.f159932a;
        }
    }

    public C3678o(@NotNull ConstraintLayoutScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        this.observer = new C84471z(new b());
        this.knownDirty = true;
        this.onCommitAffectingConstrainLambdas = new c();
        this.previousDatas = new ArrayList();
    }

    @Override // androidx.constraintlayout.compose.InterfaceC3676n
    /* renamed from: a */
    public void mo15608a(@NotNull C3677n0 state, @NotNull List<? extends InterfaceC3318j0> measurables) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        this.scope.m15672a(state);
        this.previousDatas.clear();
        this.observer.m265940o(Unit.f159932a, this.onCommitAffectingConstrainLambdas, new a(measurables, state, this));
        this.knownDirty = false;
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: b */
    public void mo6433b() {
        this.observer.m265944s();
    }

    @Override // androidx.constraintlayout.compose.InterfaceC3676n
    /* renamed from: c */
    public boolean mo15609c(@NotNull List<? extends InterfaceC3318j0> measurables) {
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        if (this.knownDirty || measurables.size() != this.previousDatas.size()) {
            return true;
        }
        int size = measurables.size() - 1;
        if (size >= 0) {
            int i14 = 0;
            while (true) {
                int i15 = i14 + 1;
                Object objMo14135a = measurables.get(i14).getParentData();
                if (!Intrinsics.m123810e(objMo14135a instanceof C3670k ? (C3670k) objMo14135a : null, this.previousDatas.get(i14))) {
                    return true;
                }
                if (i15 > size) {
                    break;
                }
                i14 = i15;
            }
        }
        return false;
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: f */
    public void mo6437f() {
        this.observer.m265945t();
        this.observer.m265935j();
    }

    /* renamed from: k */
    public final void m15747k(boolean z14) {
        this.knownDirty = z14;
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: e */
    public void mo6436e() {
    }
}
