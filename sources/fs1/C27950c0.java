package fs1;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import cd3.AbstractC7990d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import du3.C23268a;
import fs1.C27950c0;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import p275h1.AbstractC31158c;
import p396l2.C42759h;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qr1.C62963h;
import qs1.AbstractC63013v;
import qs1.NotificationMenuItemModel;
import ur1.C76259f;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: NotificationActionsMenuBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u001aU\u0010\u000b\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u000f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"", "Lqs1/u;", "actions", "Ln0/i1;", "", "enableActionsMenu", "Lkotlin/Function0;", "", "inverseReadStateAction", "deleteNotificationAction", "unsubscribeAction", "j", "(Ljava/util/List;Ln0/i1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "action", "onClick", PhoneLaunchActivity.TAG, "(Lqs1/u;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fs1.c0 */
/* loaded from: classes18.dex */
public final class C27950c0 {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fs1.c0$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f103535d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f103535d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f103535d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fs1.c0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f103536d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f103537e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f103538f;

        /* renamed from: g */
        public final /* synthetic */ NotificationMenuItemModel f103539g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, NotificationMenuItemModel notificationMenuItemModel) {
            super(2);
            this.f103537e = constraintLayoutScope;
            this.f103538f = function0;
            this.f103539g = notificationMenuItemModel;
            this.f103536d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f103537e.getHelpersHashCode();
            this.f103537e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f103537e;
            interfaceC3048a.mo12271u(-320000199);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C62963h.m195970k(this.f103539g.getType().getIconId(), "icon__", C18376R.drawable.icon__info, interfaceC3048a, 48, 0), interfaceC3048a, 0);
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "ActionIcon");
            interfaceC3048a.mo12271u(1236615880);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = c.f103540d;
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18470y.m46501b(abstractC31158cM223049c, enumC59867a, constraintLayoutScope.m15580o(modifierM15206a, c3662gM15583a, (Function1) objMo12199O), null, null, interfaceC3048a, 48, 24);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48120B5 = c18518c.m48120B5(interfaceC3048a, i15);
            float fM48469t5 = c18518c.m48469t5(interfaceC3048a, i15);
            String text = this.f103539g.getText();
            AbstractC52073a.d dVar = new AbstractC52073a.d(null, null, 0, null, 15, null);
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, "ActionPrimaryText");
            interfaceC3048a.mo12271u(1236632474);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12277w(fM48120B5) | interfaceC3048a.mo12268t(c3662gM15585c) | interfaceC3048a.mo12277w(fM48469t5);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new d(c3662gM15583a, fM48120B5, c3662gM15585c, fM48469t5);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(text, dVar, constraintLayoutScope.m15580o(modifierM15206a2, c3662gM15584b, (Function1) objMo12199O2), 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 56);
            String subText = this.f103539g.getSubText();
            interfaceC3048a.mo12271u(1236648631);
            if (subText != null) {
                AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                Modifier modifierM15206a3 = C3519q2.m15206a(companion, "ActionSecondaryText");
                interfaceC3048a.mo12271u(-1096801370);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15584b) | interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12277w(fM48120B5);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new e(c3662gM15584b, c3662gM15583a, fM48120B5);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C18465v0.m46468a(subText, cVar, constraintLayoutScope.m15580o(modifierM15206a3, c3662gM15585c, (Function1) objMo12199O3), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f103537e.getHelpersHashCode() != helpersHashCode) {
                this.f103538f.invoke();
            }
        }
    }

    /* compiled from: NotificationActionsMenuBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fs1.c0$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final c f103540d = new c();

        /* renamed from: a */
        public final void m83275a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m83275a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationActionsMenuBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fs1.c0$d */
    public static final class d implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f103541d;

        /* renamed from: e */
        public final /* synthetic */ float f103542e;

        /* renamed from: f */
        public final /* synthetic */ C3662g f103543f;

        /* renamed from: g */
        public final /* synthetic */ float f103544g;

        public d(C3662g c3662g, float f14, C3662g c3662g2, float f15) {
            this.f103541d = c3662g;
            this.f103542e = f14;
            this.f103543f = c3662g2;
            this.f103544g = f15;
        }

        /* renamed from: a */
        public final void m83276a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f103541d.getEnd(), this.f103542e, 0.0f, 4, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), this.f103542e, 0.0f, 4, null);
            constrainAs.getBottom().mo15613a(this.f103543f.getTop(), this.f103544g, C42759h.m134762p(0));
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m83276a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationActionsMenuBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fs1.c0$e */
    public static final class e implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f103545d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f103546e;

        /* renamed from: f */
        public final /* synthetic */ float f103547f;

        public e(C3662g c3662g, C3662g c3662g2, float f14) {
            this.f103545d = c3662g;
            this.f103546e = c3662g2;
            this.f103547f = f14;
        }

        /* renamed from: a */
        public final void m83277a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f103545d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f103546e.getEnd(), this.f103547f, 0.0f, 4, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), this.f103547f, 0.0f, 4, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m83277a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationActionsMenuBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.NotificationActionsMenuBottomSheetKt$NotificationActionsMenuBottomSheet$1$1$1", m123675f = "NotificationActionsMenuBottomSheet.kt", m123676l = {48}, m123677m = "invokeSuspend")
    /* renamed from: fs1.c0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f103548d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f103549e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C2738f2 c2738f2, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f103549e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f103549e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f103548d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f103549e;
                this.f103548d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: NotificationActionsMenuBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fs1.c0$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<NotificationMenuItemModel> f103550d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f103551e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f103552f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f103553g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f103554h;

        /* renamed from: i */
        public final /* synthetic */ C2738f2 f103555i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f103556j;

        /* compiled from: NotificationActionsMenuBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.NotificationActionsMenuBottomSheetKt$NotificationActionsMenuBottomSheet$2$1$1$1$1$1", m123675f = "NotificationActionsMenuBottomSheet.kt", m123676l = {RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m123677m = "invokeSuspend")
        /* renamed from: fs1.c0$g$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f103557d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f103558e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f103558e = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f103558e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f103557d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2738f2 c2738f2 = this.f103558e;
                    this.f103557d = 1;
                    if (c2738f2.m10810j(this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public g(List<NotificationMenuItemModel> list, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f103550d = list;
            this.f103551e = function0;
            this.f103552f = function02;
            this.f103553g = function03;
            this.f103554h = interfaceC84103o0;
            this.f103555i = c2738f2;
            this.f103556j = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m83279h(NotificationMenuItemModel notificationMenuItemModel, Function0 function0, Function0 function02, Function0 function03, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, C2738f2 c2738f2) {
            AbstractC63013v type = notificationMenuItemModel.getType();
            if (type instanceof AbstractC63013v.a) {
                function0.invoke();
            } else if ((type instanceof AbstractC63013v.b) || (type instanceof AbstractC63013v.c)) {
                function02.invoke();
            } else if (type instanceof AbstractC63013v.e) {
                function03.invoke();
            }
            C84086k.m264625d(interfaceC84103o0, null, null, new a(c2738f2, null), 3, null);
            interfaceC53449i1.setValue(Boolean.FALSE);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m83280g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(153701578, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.NotificationActionsMenuBottomSheet.<anonymous> (NotificationActionsMenuBottomSheet.kt:52)");
            }
            Modifier modifierM238910d = C76259f.f309382a.m238910d(Modifier.INSTANCE);
            List<NotificationMenuItemModel> list = this.f103550d;
            final Function0<Unit> function0 = this.f103551e;
            final Function0<Unit> function02 = this.f103552f;
            final Function0<Unit> function03 = this.f103553g;
            final InterfaceC84103o0 interfaceC84103o0 = this.f103554h;
            final C2738f2 c2738f2 = this.f103555i;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f103556j;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM238910d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(-476358984);
            for (final NotificationMenuItemModel notificationMenuItemModel : list) {
                interfaceC3048a.mo12271u(-677150314);
                boolean zMo12268t = interfaceC3048a.mo12268t(notificationMenuItemModel) | interfaceC3048a.mo12268t(function0) | interfaceC3048a.mo12268t(function02) | interfaceC3048a.mo12268t(function03) | interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12203Q(c2738f2) | interfaceC3048a.mo12268t(interfaceC53449i1);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Object obj = new Function0() { // from class: fs1.d0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C27950c0.g.m83279h(notificationMenuItemModel, function0, function02, function03, interfaceC84103o0, interfaceC53449i1, c2738f2);
                        }
                    };
                    interfaceC3048a.mo12187I(obj);
                    objMo12199O = obj;
                }
                interfaceC3048a.mo12262r();
                C27950c0.m83267f(notificationMenuItemModel, (Function0) objMo12199O, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m83280g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationActionsMenuBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.NotificationActionsMenuBottomSheetKt$NotificationActionsMenuBottomSheet$3$1", m123675f = "NotificationActionsMenuBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fs1.c0$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f103559d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f103560e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f103561f;

        /* compiled from: NotificationActionsMenuBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: fs1.c0$h$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f103562a;

            static {
                int[] iArr = new int[EnumC2743g2.values().length];
                try {
                    iArr[EnumC2743g2.Hidden.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f103562a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C2738f2 c2738f2, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f103560e = c2738f2;
            this.f103561f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f103560e, this.f103561f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f103559d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (a.f103562a[this.f103560e.m10805e().ordinal()] == 1) {
                this.f103561f.setValue(Boxing.m123669a(false));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: f */
    public static final void m83267f(final NotificationMenuItemModel notificationMenuItemModel, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(528181428);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(notificationMenuItemModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(528181428, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.BottomSheetActionItem (NotificationActionsMenuBottomSheet.kt:89)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(-674926271);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: fs1.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27950c0.m83269h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241497e(modifierM7352o, true, (Function1) objMo12199O), "BottomSheetActionItem");
            interfaceC3048aMo12172C.mo12271u(-674923336);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: fs1.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C27950c0.m83270i(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O2, 7, null);
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O3;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O4;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O5, c3673l0, interfaceC3048aMo12172C, 4544);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C3297c0.m13978a(C77028m.m241498f(modifierM8471d, false, new a(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new b(constraintLayoutScope, 0, pairM15574j.m122968b(), notificationMenuItemModel)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fs1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27950c0.m83268g(notificationMenuItemModel, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m83268g(NotificationMenuItemModel notificationMenuItemModel, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m83267f(notificationMenuItemModel, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m83269h(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m83270i(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m83271j(@NotNull final List<NotificationMenuItemModel> actions, @NotNull InterfaceC53449i1<Boolean> interfaceC53449i1, @NotNull final Function0<Unit> inverseReadStateAction, @NotNull final Function0<Unit> deleteNotificationAction, @NotNull final Function0<Unit> unsubscribeAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC53449i1<Boolean> enableActionsMenu = interfaceC53449i1;
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(enableActionsMenu, "enableActionsMenu");
        Intrinsics.checkNotNullParameter(inverseReadStateAction, "inverseReadStateAction");
        Intrinsics.checkNotNullParameter(deleteNotificationAction, "deleteNotificationAction");
        Intrinsics.checkNotNullParameter(unsubscribeAction, "unsubscribeAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1570812365);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(actions) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enableActionsMenu) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(inverseReadStateAction) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(deleteNotificationAction) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(unsubscribeAction) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1570812365, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.NotificationActionsMenuBottomSheet (NotificationActionsMenuBottomSheet.kt:43)");
            }
            final C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Expanded, null, null, false, interfaceC3048aMo12172C, 6, 14);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            boolean zBooleanValue = enableActionsMenu.getValue().booleanValue();
            interfaceC3048aMo12172C.mo12271u(768222451);
            int i16 = i15 & 112;
            boolean zMo12203Q = (i16 == 32) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: fs1.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C27950c0.m83272k(coroutineScope, enableActionsMenu, c2738f2M10779j);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21020d.m61607a(zBooleanValue, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 0);
            g gVar = new g(actions, deleteNotificationAction, inverseReadStateAction, unsubscribeAction, coroutineScope, c2738f2M10779j, enableActionsMenu);
            enableActionsMenu = enableActionsMenu;
            C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(153701578, true, gVar, interfaceC3048aMo12172C, 54)), null, c2738f2M10779j, true, false, false, null, interfaceC3048aMo12172C, 224256 | AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6), 66);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            EnumC2743g2 enumC2743g2M10805e = c2738f2M10779j.m10805e();
            interfaceC3048aMo12172C.mo12271u(768261197);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j) | (i16 == 32);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new h(c2738f2M10779j, enableActionsMenu, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(enumC2743g2M10805e, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fs1.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27950c0.m83273l(actions, enableActionsMenu, inverseReadStateAction, deleteNotificationAction, unsubscribeAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m83272k(InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new f(c2738f2, null), 3, null);
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m83273l(List list, InterfaceC53449i1 interfaceC53449i1, Function0 function0, Function0 function02, Function0 function03, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m83271j(list, interfaceC53449i1, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
