package androidx.compose.foundation.text.selection;

import android.view.KeyEvent;
import androidx.compose.foundation.C2304r0;
import androidx.compose.foundation.InterfaceC1884e1;
import androidx.compose.foundation.text.C2394i;
import androidx.compose.foundation.text.C2588s;
import androidx.compose.foundation.text.EnumC2380f0;
import androidx.compose.foundation.text.EnumC2580o;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42762k;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.InterfaceC42755d;
import p759y.C84429g;
import p759y.C84432j;
import p759y.ContextMenuState;

/* compiled from: SelectionManager.android.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a,\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f*\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014²\u0006\u000e\u0010\u0013\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/input/key/c;", "keyEvent", "", "b", "(Landroid/view/KeyEvent;)Z", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/text/selection/h0;", "manager", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/selection/h0;)Landroidx/compose/ui/Modifier;", "Ly/i;", "state", "Lkotlin/Function1;", "Ly/g;", "", "Lkotlin/ExtensionFunctionType;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/h0;Ly/i;)Lkotlin/jvm/functions/Function1;", "Ll2/r;", "magnifierSize", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.j0 */
/* loaded from: classes.dex */
public final class C2611j0 {

    /* compiled from: SelectionManager.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ly/g;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly/g;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.selection.j0$a */
    public static final class a extends Lambda implements Function1<C84429g, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContextMenuState f13439d;

        /* renamed from: e */
        public final /* synthetic */ C2607h0 f13440e;

        /* compiled from: ContextMenu.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.selection.j0$a$a, reason: collision with other inner class name */
        public static final class C89143a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ ContextMenuState f13441d;

            /* renamed from: e */
            public final /* synthetic */ C2607h0 f13442e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89143a(ContextMenuState contextMenuState, C2607h0 c2607h0) {
                super(0);
                this.f13441d = contextMenuState;
                this.f13442e = c2607h0;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f13442e.m10099o();
                C84432j.m265664a(this.f13441d);
            }
        }

        /* compiled from: ContextMenu.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.selection.j0$a$b */
        public static final class b extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ ContextMenuState f13443d;

            /* renamed from: e */
            public final /* synthetic */ C2607h0 f13444e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ContextMenuState contextMenuState, C2607h0 c2607h0) {
                super(0);
                this.f13443d = contextMenuState;
                this.f13444e = c2607h0;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f13444e.m10073P();
                C84432j.m265664a(this.f13443d);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ContextMenuState contextMenuState, C2607h0 c2607h0) {
            super(1);
            this.f13439d = contextMenuState;
            this.f13440e = c2607h0;
        }

        /* renamed from: a */
        public final void m10139a(@NotNull C84429g c84429g) {
            ContextMenuState contextMenuState = this.f13439d;
            C84429g.m265646d(c84429g, new C2394i(EnumC2380f0.Copy), null, this.f13440e.m10068K(), null, new C89143a(contextMenuState, this.f13440e), 10, null);
            Unit unit = Unit.f159932a;
            ContextMenuState contextMenuState2 = this.f13439d;
            C84429g.m265646d(c84429g, new C2394i(EnumC2380f0.SelectAll), null, !this.f13440e.m10066I(), null, new b(contextMenuState2, this.f13440e), 10, null);
            C41063f.m123530q(unit, unit);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C84429g c84429g) {
            m10139a(c84429g);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionManager.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "h", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.selection.j0$b */
    public static final class b extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ C2607h0 f13445d;

        /* compiled from: SelectionManager.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld1/g;", "g", "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.selection.j0$b$a */
        public static final class a extends Lambda implements Function0<C21061g> {

            /* renamed from: d */
            public final /* synthetic */ C2607h0 f13446d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<C42769r> f13447e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2607h0 c2607h0, InterfaceC53449i1<C42769r> interfaceC53449i1) {
                super(0);
                this.f13446d = c2607h0;
                this.f13447e = interfaceC53449i1;
            }

            /* renamed from: g */
            public final long m10145g() {
                return C2609i0.m10129c(this.f13446d, b.m10142i(this.f13447e));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C21061g invoke() {
                return C21061g.m61887d(m10145g());
            }
        }

        /* compiled from: SelectionManager.android.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lkotlin/Function0;", "Ld1/g;", "center", "Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.selection.j0$b$b, reason: collision with other inner class name */
        public static final class C89144b extends Lambda implements Function1<Function0<? extends C21061g>, Modifier> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC42755d f13448d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<C42769r> f13449e;

            /* compiled from: SelectionManager.android.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ll2/d;", "Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.foundation.text.selection.j0$b$b$a */
            public static final class a extends Lambda implements Function1<InterfaceC42755d, C21061g> {

                /* renamed from: d */
                public final /* synthetic */ Function0<C21061g> f13450d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Function0<C21061g> function0) {
                    super(1);
                    this.f13450d = function0;
                }

                /* renamed from: a */
                public final long m10147a(@NotNull InterfaceC42755d interfaceC42755d) {
                    return this.f13450d.invoke().getPackedValue();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ C21061g invoke(InterfaceC42755d interfaceC42755d) {
                    return C21061g.m61887d(m10147a(interfaceC42755d));
                }
            }

            /* compiled from: SelectionManager.android.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/k;", "size", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.foundation.text.selection.j0$b$b$b, reason: collision with other inner class name */
            public static final class C89145b extends Lambda implements Function1<C42762k, Unit> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC42755d f13451d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC53449i1<C42769r> f13452e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89145b(InterfaceC42755d interfaceC42755d, InterfaceC53449i1<C42769r> interfaceC53449i1) {
                    super(1);
                    this.f13451d = interfaceC42755d;
                    this.f13452e = interfaceC53449i1;
                }

                /* renamed from: a */
                public final void m10148a(long j14) {
                    InterfaceC53449i1<C42769r> interfaceC53449i1 = this.f13452e;
                    InterfaceC42755d interfaceC42755d = this.f13451d;
                    b.m10143m(interfaceC53449i1, C42770s.m134851a(interfaceC42755d.mo6757S0(C42762k.m134793j(j14)), interfaceC42755d.mo6757S0(C42762k.m134792i(j14))));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C42762k c42762k) {
                    m10148a(c42762k.getPackedValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89144b(InterfaceC42755d interfaceC42755d, InterfaceC53449i1<C42769r> interfaceC53449i1) {
                super(1);
                this.f13448d = interfaceC42755d;
                this.f13449e = interfaceC53449i1;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Modifier invoke(@NotNull Function0<C21061g> function0) {
                return C2304r0.m8644f(Modifier.INSTANCE, new a(function0), null, new C89145b(this.f13448d, this.f13449e), 0.0f, true, 0L, 0.0f, 0.0f, false, InterfaceC1884e1.INSTANCE.m6784a(), 490, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2607h0 c2607h0) {
            super(3);
            this.f13445d = c2607h0;
        }

        /* renamed from: i */
        public static final long m10142i(InterfaceC53449i1<C42769r> interfaceC53449i1) {
            return interfaceC53449i1.getValue().getPackedValue();
        }

        /* renamed from: m */
        public static final void m10143m(InterfaceC53449i1<C42769r> interfaceC53449i1, long j14) {
            interfaceC53449i1.setValue(C42769r.m134841b(j14));
        }

        @NotNull
        /* renamed from: h */
        public final Modifier m10144h(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1914520728);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1914520728, i14, -1, "androidx.compose.foundation.text.selection.selectionMagnifier.<anonymous> (SelectionManager.android.kt:49)");
            }
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(C42769r.m134841b(C42769r.INSTANCE.m134850a()), null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f13445d);
            C2607h0 c2607h0 = this.f13445d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new a(c2607h0, interfaceC53449i1);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC42755d);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new C89144b(interfaceC42755d, interfaceC53449i1);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Modifier modifierM10025d = C2605g0.m10025d(modifier, function0, (Function1) objMo12199O3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM10025d;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m10144h(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Function1<C84429g, Unit> m10136a(@NotNull C2607h0 c2607h0, @NotNull ContextMenuState contextMenuState) {
        return new a(contextMenuState, c2607h0);
    }

    /* renamed from: b */
    public static final boolean m10137b(@NotNull KeyEvent keyEvent) {
        return C2588s.m9909a().mo9901a(keyEvent) == EnumC2580o.COPY;
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m10138c(@NotNull Modifier modifier, @NotNull C2607h0 c2607h0) {
        return !C2304r0.m8642d(0, 1, null) ? modifier : C3093f.m12880c(modifier, null, new b(c2607h0), 1, null);
    }
}
