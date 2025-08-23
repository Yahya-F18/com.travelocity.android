package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.C2304r0;
import androidx.compose.foundation.InterfaceC1884e1;
import androidx.compose.foundation.text.C2394i;
import androidx.compose.foundation.text.EnumC2380f0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.InterfaceC3438a1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p166d2.C21158j0;
import p396l2.C42762k;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.InterfaceC42755d;
import p421m1.C45868m;
import p724x1.C81433t0;
import p759y.C84429g;
import p759y.C84432j;
import p759y.ContextMenuState;

/* compiled from: TextFieldSelectionManager.android.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a,\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0018\u0010\u0011\u001a\u00020\u000e*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014²\u0006\u000e\u0010\u0013\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/text/selection/q0;", "manager", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/selection/q0;)Landroidx/compose/ui/Modifier;", "Ly/i;", "contextMenuState", "Lkotlin/Function1;", "Ly/g;", "", "Lkotlin/ExtensionFunctionType;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/q0;Ly/i;)Lkotlin/jvm/functions/Function1;", "Lm1/m;", "", "b", "(Lm1/m;)Z", "isShiftPressed", "Ll2/r;", "magnifierSize", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.s0 */
/* loaded from: classes.dex */
public final class C2629s0 {

    /* compiled from: TextFieldSelectionManager.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ly/g;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly/g;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.selection.s0$a */
    public static final class a extends Lambda implements Function1<C84429g, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2625q0 f13552d;

        /* renamed from: e */
        public final /* synthetic */ ContextMenuState f13553e;

        /* compiled from: ContextMenu.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.selection.s0$a$a, reason: collision with other inner class name */
        public static final class C89146a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ ContextMenuState f13554d;

            /* renamed from: e */
            public final /* synthetic */ C2625q0 f13555e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89146a(ContextMenuState contextMenuState, C2625q0 c2625q0) {
                super(0);
                this.f13554d = contextMenuState;
                this.f13555e = c2625q0;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f13555e.m10299s();
                C84432j.m265664a(this.f13554d);
            }
        }

        /* compiled from: ContextMenu.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.selection.s0$a$b */
        public static final class b extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ ContextMenuState f13556d;

            /* renamed from: e */
            public final /* synthetic */ C2625q0 f13557e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ContextMenuState contextMenuState, C2625q0 c2625q0) {
                super(0);
                this.f13556d = contextMenuState;
                this.f13557e = c2625q0;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f13557e.m10296o(false);
                C84432j.m265664a(this.f13556d);
            }
        }

        /* compiled from: ContextMenu.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.selection.s0$a$c */
        public static final class c extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ ContextMenuState f13558d;

            /* renamed from: e */
            public final /* synthetic */ C2625q0 f13559e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ContextMenuState contextMenuState, C2625q0 c2625q0) {
                super(0);
                this.f13558d = contextMenuState;
                this.f13559e = c2625q0;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f13559e.m10274T();
                C84432j.m265664a(this.f13558d);
            }
        }

        /* compiled from: ContextMenu.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.selection.s0$a$d */
        public static final class d extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ ContextMenuState f13560d;

            /* renamed from: e */
            public final /* synthetic */ C2625q0 f13561e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(ContextMenuState contextMenuState, C2625q0 c2625q0) {
                super(0);
                this.f13560d = contextMenuState;
                this.f13561e = c2625q0;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f13561e.m10275U();
                C84432j.m265664a(this.f13560d);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2625q0 c2625q0, ContextMenuState contextMenuState) {
            super(1);
            this.f13552d = c2625q0;
            this.f13553e = contextMenuState;
        }

        /* renamed from: a */
        public final void m10314a(@NotNull C84429g c84429g) {
            InterfaceC3438a1 clipboardManager;
            boolean z14 = this.f13552d.getVisualTransformation() instanceof C21158j0;
            boolean zM257761h = C81433t0.m257761h(this.f13552d.m10269O().getSelection());
            ContextMenuState contextMenuState = this.f13553e;
            C84429g.m265646d(c84429g, new C2394i(EnumC2380f0.Cut), null, (zM257761h || !this.f13552d.m10258D() || z14) ? false : true, null, new C89146a(contextMenuState, this.f13552d), 10, null);
            ContextMenuState contextMenuState2 = this.f13553e;
            C84429g.m265646d(c84429g, new C2394i(EnumC2380f0.Copy), null, (zM257761h || z14) ? false : true, null, new b(contextMenuState2, this.f13552d), 10, null);
            ContextMenuState contextMenuState3 = this.f13553e;
            C84429g.m265646d(c84429g, new C2394i(EnumC2380f0.Paste), null, this.f13552d.m10258D() && (clipboardManager = this.f13552d.getClipboardManager()) != null && clipboardManager.mo14888b(), null, new c(contextMenuState3, this.f13552d), 10, null);
            ContextMenuState contextMenuState4 = this.f13553e;
            C84429g.m265646d(c84429g, new C2394i(EnumC2380f0.SelectAll), null, C81433t0.m257763j(this.f13552d.m10269O().getSelection()) != this.f13552d.m10269O().m62133h().length(), null, new d(contextMenuState4, this.f13552d), 10, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C84429g c84429g) {
            m10314a(c84429g);
            return Unit.f159932a;
        }
    }

    /* compiled from: TextFieldSelectionManager.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "h", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.selection.s0$b */
    public static final class b extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ C2625q0 f13562d;

        /* compiled from: TextFieldSelectionManager.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld1/g;", "g", "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.selection.s0$b$a */
        public static final class a extends Lambda implements Function0<C21061g> {

            /* renamed from: d */
            public final /* synthetic */ C2625q0 f13563d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<C42769r> f13564e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2625q0 c2625q0, InterfaceC53449i1<C42769r> interfaceC53449i1) {
                super(0);
                this.f13563d = c2625q0;
                this.f13564e = interfaceC53449i1;
            }

            /* renamed from: g */
            public final long m10320g() {
                return C2627r0.m10309b(this.f13563d, b.m10317i(this.f13564e));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C21061g invoke() {
                return C21061g.m61887d(m10320g());
            }
        }

        /* compiled from: TextFieldSelectionManager.android.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lkotlin/Function0;", "Ld1/g;", "center", "Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.selection.s0$b$b, reason: collision with other inner class name */
        public static final class C89147b extends Lambda implements Function1<Function0<? extends C21061g>, Modifier> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC42755d f13565d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<C42769r> f13566e;

            /* compiled from: TextFieldSelectionManager.android.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ll2/d;", "Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.foundation.text.selection.s0$b$b$a */
            public static final class a extends Lambda implements Function1<InterfaceC42755d, C21061g> {

                /* renamed from: d */
                public final /* synthetic */ Function0<C21061g> f13567d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Function0<C21061g> function0) {
                    super(1);
                    this.f13567d = function0;
                }

                /* renamed from: a */
                public final long m10322a(@NotNull InterfaceC42755d interfaceC42755d) {
                    return this.f13567d.invoke().getPackedValue();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ C21061g invoke(InterfaceC42755d interfaceC42755d) {
                    return C21061g.m61887d(m10322a(interfaceC42755d));
                }
            }

            /* compiled from: TextFieldSelectionManager.android.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/k;", "size", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.foundation.text.selection.s0$b$b$b, reason: collision with other inner class name */
            public static final class C89148b extends Lambda implements Function1<C42762k, Unit> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC42755d f13568d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC53449i1<C42769r> f13569e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89148b(InterfaceC42755d interfaceC42755d, InterfaceC53449i1<C42769r> interfaceC53449i1) {
                    super(1);
                    this.f13568d = interfaceC42755d;
                    this.f13569e = interfaceC53449i1;
                }

                /* renamed from: a */
                public final void m10323a(long j14) {
                    InterfaceC53449i1<C42769r> interfaceC53449i1 = this.f13569e;
                    InterfaceC42755d interfaceC42755d = this.f13568d;
                    b.m10318m(interfaceC53449i1, C42770s.m134851a(interfaceC42755d.mo6757S0(C42762k.m134793j(j14)), interfaceC42755d.mo6757S0(C42762k.m134792i(j14))));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C42762k c42762k) {
                    m10323a(c42762k.getPackedValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89147b(InterfaceC42755d interfaceC42755d, InterfaceC53449i1<C42769r> interfaceC53449i1) {
                super(1);
                this.f13565d = interfaceC42755d;
                this.f13566e = interfaceC53449i1;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Modifier invoke(@NotNull Function0<C21061g> function0) {
                return C2304r0.m8644f(Modifier.INSTANCE, new a(function0), null, new C89148b(this.f13565d, this.f13566e), 0.0f, true, 0L, 0.0f, 0.0f, false, InterfaceC1884e1.INSTANCE.m6784a(), 490, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2625q0 c2625q0) {
            super(3);
            this.f13562d = c2625q0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final long m10317i(InterfaceC53449i1<C42769r> interfaceC53449i1) {
            return interfaceC53449i1.getValue().getPackedValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public static final void m10318m(InterfaceC53449i1<C42769r> interfaceC53449i1, long j14) {
            interfaceC53449i1.setValue(C42769r.m134841b(j14));
        }

        @NotNull
        /* renamed from: h */
        public final Modifier m10319h(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1980580247);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1980580247, i14, -1, "androidx.compose.foundation.text.selection.textFieldMagnifier.<anonymous> (TextFieldSelectionManager.android.kt:48)");
            }
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(C42769r.m134841b(C42769r.INSTANCE.m134850a()), null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f13562d);
            C2625q0 c2625q0 = this.f13562d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new a(c2625q0, interfaceC53449i1);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC42755d);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new C89147b(interfaceC42755d, interfaceC53449i1);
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
            return m10319h(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Function1<C84429g, Unit> m10311a(@NotNull C2625q0 c2625q0, @NotNull ContextMenuState contextMenuState) {
        return new a(c2625q0, contextMenuState);
    }

    /* renamed from: b */
    public static final boolean m10312b(@NotNull C45868m c45868m) {
        return false;
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m10313c(@NotNull Modifier modifier, @NotNull C2625q0 c2625q0) {
        return !C2304r0.m8642d(0, 1, null) ? modifier : C3093f.m12880c(modifier, null, new b(c2625q0), 1, null);
    }
}
