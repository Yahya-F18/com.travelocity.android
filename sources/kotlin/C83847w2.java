package kotlin;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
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
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import qs1.AbstractC63015x;
import tr1.C74043a;
import ur1.C76259f;

/* compiled from: NotificationItem.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ae\u0010\r\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lqs1/x;", "card", "Ltr1/a;", "tracking", "Lkotlin/Function1;", "", "onItemClick", "Lkotlin/Function0;", "inverseReadStateAction", "unsubscribeAction", "deleteNotificationAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lqs1/x;Ltr1/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xr1.w2 */
/* loaded from: classes18.dex */
public final class C83847w2 {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.w2$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f345954d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f345954d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f345954d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xr1.w2$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f345955d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f345956e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f345957f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC63015x f345958g;

        /* renamed from: h */
        public final /* synthetic */ C74043a f345959h;

        /* renamed from: i */
        public final /* synthetic */ Function0 f345960i;

        /* renamed from: j */
        public final /* synthetic */ Function0 f345961j;

        /* renamed from: k */
        public final /* synthetic */ Function0 f345962k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, AbstractC63015x abstractC63015x, C74043a c74043a, Function0 function02, Function0 function03, Function0 function04) {
            super(2);
            this.f345956e = constraintLayoutScope;
            this.f345957f = function0;
            this.f345958g = abstractC63015x;
            this.f345959h = c74043a;
            this.f345960i = function02;
            this.f345961j = function03;
            this.f345962k = function04;
            this.f345955d = i14;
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
            int helpersHashCode = this.f345956e.getHelpersHashCode();
            this.f345956e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f345956e;
            interfaceC3048a.mo12271u(-209315280);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            AbstractC63015x abstractC63015x = this.f345958g;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(963083018);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(c3662gM15584b);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C83822r2.m263913b(abstractC63015x, constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O), interfaceC3048a, 0);
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b));
            interfaceC3048a.mo12271u(963092627);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12268t(c3662gM15585c);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new d(c3662gM15583a, c3662gM15585c);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O2);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15580o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C83721a3.m263663b(this.f345958g.getTitle(), interfaceC3048a, 0);
            String body = this.f345958g.getBody();
            if (body == null) {
                body = "";
            }
            C83832t2.m263961b(body, this.f345958g.m196151l(), interfaceC3048a, 0);
            String dateText = this.f345958g.getDateText();
            C83857y2.m264010b(dateText != null ? dateText : "", interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            AbstractC63015x abstractC63015x2 = this.f345958g;
            C74043a c74043a = this.f345959h;
            Function0 function0 = this.f345960i;
            Function0 function02 = this.f345961j;
            Function0 function03 = this.f345962k;
            interfaceC3048a.mo12271u(963113681);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(c3662gM15584b);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new e(c3662gM15584b);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C83810p2.m263849d(abstractC63015x2, c74043a, function0, function02, function03, constraintLayoutScope.m15580o(companion, c3662gM15585c, (Function1) objMo12199O3), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (this.f345956e.getHelpersHashCode() != helpersHashCode) {
                this.f345957f.invoke();
            }
        }
    }

    /* compiled from: NotificationItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.w2$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f345963d;

        public c(C3662g c3662g) {
            this.f345963d = c3662g;
        }

        /* renamed from: a */
        public final void m264000a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f345963d.getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m264000a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.w2$d */
    public static final class d implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f345964d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f345965e;

        public d(C3662g c3662g, C3662g c3662g2) {
            this.f345964d = c3662g;
            this.f345965e = c3662g2;
        }

        /* renamed from: a */
        public final void m264001a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f345964d.getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f345965e.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m264001a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.w2$e */
    public static final class e implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f345966d;

        public e(C3662g c3662g) {
            this.f345966d = c3662g;
        }

        /* renamed from: a */
        public final void m264002a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f345966d.getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.m15653t(1.0f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m264002a(c3660f);
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m263997c(@NotNull final Modifier modifier, @NotNull final AbstractC63015x card, @NotNull final C74043a tracking, @NotNull final Function1<? super AbstractC63015x, Unit> onItemClick, @NotNull final Function0<Unit> inverseReadStateAction, @NotNull final Function0<Unit> unsubscribeAction, @NotNull final Function0<Unit> deleteNotificationAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(inverseReadStateAction, "inverseReadStateAction");
        Intrinsics.checkNotNullParameter(unsubscribeAction, "unsubscribeAction");
        Intrinsics.checkNotNullParameter(deleteNotificationAction, "deleteNotificationAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1002766847);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(card) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onItemClick) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(inverseReadStateAction) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(unsubscribeAction) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(deleteNotificationAction) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1002766847, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.NotificationItem (NotificationItem.kt:29)");
            }
            interfaceC3048aMo12172C.mo12271u(-260110169);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            C76259f c76259f = C76259f.f309382a;
            Modifier modifierM7347j = C1998d1.m7347j(c76259f.m238907a(C2043r1.m7573h(C1998d1.m7347j(modifier, c76259f.m238920n(!card.m196151l(), interfaceC3048aMo12172C, 48)), 0.0f, 1, null)), c76259f.m238919m(!card.m196151l(), interfaceC3048aMo12172C, 48));
            interfaceC3048aMo12172C.mo12271u(-260096751);
            boolean zMo12203Q = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(card);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: xr1.u2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83847w2.m263998d(onItemClick, card);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8469b = C2258n.m8469b(modifierM7347j, interfaceC0016l, null, false, null, null, (Function0) objMo12199O2, 28, null);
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
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C3297c0.m13978a(C77028m.m241498f(modifierM8469b, false, new a(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new b(constraintLayoutScope, 0, pairM15574j.m122968b(), card, tracking, inverseReadStateAction, deleteNotificationAction, unsubscribeAction)), pairM15574j.m122967a(), interfaceC3048a2, 48, 0);
            interfaceC3048a2.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.v2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83847w2.m263999e(modifier, card, tracking, onItemClick, inverseReadStateAction, unsubscribeAction, deleteNotificationAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m263998d(Function1 function1, AbstractC63015x abstractC63015x) {
        function1.invoke(abstractC63015x);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m263999e(Modifier modifier, AbstractC63015x abstractC63015x, C74043a c74043a, Function1 function1, Function0 function0, Function0 function02, Function0 function03, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263997c(modifier, abstractC63015x, c74043a, function1, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
