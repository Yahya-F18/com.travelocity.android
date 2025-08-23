package fs1;

import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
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
import ca3.C7810a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import fs1.C27974w;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p275h1.AbstractC31158c;
import p307i2.C33529t;
import p607t1.C71326e;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qr1.C62963h;
import qs1.AbstractC63015x;
import ur1.C76259f;
import vb3.AbstractC77607a;
import vb3.AbstractC77610d;
import vb3.AbstractC77612f;

/* compiled from: GenericNotificationItem.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u001a{\u0010\r\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001aF\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0002\b\u0010H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a)\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a)\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0019\u0010\u0018\u001a)\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lqs1/x;", "model", "Lkotlin/Function0;", "", "onItemClick", "inverseReadStateAction", "deleteNotificationAction", "unsubscribeAction", "onActionsMenuClick", "Lkotlin/Function1;", "content", "h", "(Landroidx/compose/ui/Modifier;Lqs1/x;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Lkotlin/ExtensionFunctionType;", "j", "(Landroidx/compose/ui/Modifier;Lqs1/x;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "", "iconResource", "", "showBadge", "l", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZLandroidx/compose/runtime/a;II)V", "n", "title", "subTitle", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fs1.w */
/* loaded from: classes18.dex */
public final class C27974w {

    /* compiled from: GenericNotificationItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fs1.w$a */
    public static final class a implements Function3<ConstraintLayoutScope, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63015x f103682d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f103683e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f103684f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f103685g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f103686h;

        /* renamed from: i */
        public final /* synthetic */ Function3<Modifier, InterfaceC3048a, Integer, Unit> f103687i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC63015x abstractC63015x, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f103682d = abstractC63015x;
            this.f103683e = function0;
            this.f103684f = function02;
            this.f103685g = function03;
            this.f103686h = function04;
            this.f103687i = function3;
        }

        /* renamed from: C */
        public static final Unit m83333C(C3662g c3662g, float f14, C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), c3662g.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), c3662g.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), f14, 0.0f, 4, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m83340r(C3662g c3662g, C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), c3662g.getStart(), 0.0f, 0.0f, 6, null);
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m83341v(Function3 function3, C3662g c3662g, C3662g c3662g2, float f14, C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), function3 != null ? c3662g.getBottom() : c3662g2.getBottom(), f14, 0.0f, 4, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), c3662g2.getStart(), 0.0f, 0.0f, 6, null);
            return Unit.f159932a;
        }

        /* renamed from: w */
        public static final Unit m83342w(C3662g c3662g, C3662g c3662g2, C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), c3662g.getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), c3662g2.getStart(), 0.0f, 0.0f, 6, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m83343x(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            return Unit.f159932a;
        }

        /* renamed from: y */
        public static final Unit m83344y(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ConstraintLayoutScope constraintLayoutScope, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m83345n(constraintLayoutScope, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: n */
        public final void m83345n(ConstraintLayoutScope GenericNotificationItemLayout, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            int i15;
            Intrinsics.checkNotNullParameter(GenericNotificationItemLayout, "$this$GenericNotificationItemLayout");
            if ((i14 & 6) == 0) {
                i15 = i14 | ((i14 & 8) == 0 ? interfaceC3048a.mo12268t(GenericNotificationItemLayout) : interfaceC3048a.mo12203Q(GenericNotificationItemLayout) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(159576919, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.GenericNotificationItem.<anonymous> (GenericNotificationItem.kt:57)");
            }
            ConstraintLayoutScope.C3648a c3648aM15582q = GenericNotificationItemLayout.m15582q();
            final C3662g c3662gM15583a = c3648aM15582q.m15583a();
            final C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            final C3662g c3662gM15586d = c3648aM15582q.m15586d();
            final C3662g c3662gM15587e = c3648aM15582q.m15587e();
            AbstractC63015x abstractC63015x = this.f103682d;
            Function0<Unit> function0 = this.f103683e;
            Function0<Unit> function02 = this.f103684f;
            Function0<Unit> function03 = this.f103685g;
            Function0<Unit> function04 = this.f103686h;
            final Function3<Modifier, InterfaceC3048a, Integer, Unit> function3 = this.f103687i;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1788802009);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: fs1.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27974w.a.m83340r(c3662gM15584b, (C3660f) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C27974w.m83327l(GenericNotificationItemLayout.m15580o(companion, c3662gM15583a, (Function1) objMo12199O), abstractC63015x.getCom.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt.SHARE_TRIP_ICON_ID java.lang.String(), abstractC63015x.m196151l(), interfaceC3048a, 0, 0);
            interfaceC3048a.mo12271u(1788810719);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12268t(c3662gM15586d);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: fs1.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27974w.a.m83342w(c3662gM15583a, c3662gM15586d, (C3660f) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C27974w.m83321f(GenericNotificationItemLayout.m15580o(companion, c3662gM15584b, (Function1) objMo12199O2), abstractC63015x.getTitle(), abstractC63015x.getBody(), interfaceC3048a, 0);
            final String strM223057b = C71330i.m223057b(C9130R.string.notification_options, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(1788824726);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new Function1() { // from class: fs1.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27974w.a.m83343x((C3660f) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = GenericNotificationItemLayout.m15580o(companion, c3662gM15586d, (Function1) objMo12199O3);
            interfaceC3048a.mo12271u(1788830270);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(strM223057b);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = new Function1() { // from class: fs1.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27974w.a.m83344y(strM223057b, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C27958g0.m83305c(C77028m.m241497e(modifierM15580o, true, (Function1) objMo12199O4), abstractC63015x.getMenu().m196139e(abstractC63015x.m196151l(), interfaceC3048a, 0), function0, function02, function03, function04, interfaceC3048a, 0, 0);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            final float fM48136D5 = c18518c.m48136D5(interfaceC3048a, i16);
            interfaceC3048a.mo12271u(1743453918);
            if (function3 != null) {
                interfaceC3048a.mo12271u(1788846896);
                boolean zMo12268t4 = interfaceC3048a.mo12268t(c3662gM15584b) | interfaceC3048a.mo12277w(fM48136D5);
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12268t4 || objMo12199O5 == companion2.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: fs1.u
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C27974w.a.m83333C(c3662gM15584b, fM48136D5, (C3660f) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                interfaceC3048a.mo12262r();
                function3.invoke(GenericNotificationItemLayout.m15580o(companion, c3662gM15587e, (Function1) objMo12199O5), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1743462648);
            if (abstractC63015x.getDateText() != null) {
                final float fM48112A5 = c18518c.m48112A5(interfaceC3048a, i16);
                interfaceC3048a.mo12271u(1788859305);
                boolean zMo12268t5 = interfaceC3048a.mo12268t(function3) | interfaceC3048a.mo12268t(c3662gM15587e) | interfaceC3048a.mo12268t(c3662gM15584b) | interfaceC3048a.mo12277w(fM48112A5);
                Object objMo12199O6 = interfaceC3048a.mo12199O();
                if (zMo12268t5 || objMo12199O6 == companion2.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: fs1.v
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C27974w.a.m83341v(function3, c3662gM15587e, c3662gM15584b, fM48112A5, (C3660f) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O6);
                }
                interfaceC3048a.mo12262r();
                C18465v0.m46468a(abstractC63015x.getDateText(), new AbstractC52073a.b(null, null, 0, null, 15, null), GenericNotificationItemLayout.m15580o(companion, c3662gM15585c, (Function1) objMo12199O6), 0, 1, null, interfaceC3048a, (AbstractC52073a.b.f208126f << 3) | 24576, 40);
            }
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fs1.w$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f103688d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C3673l0 c3673l0) {
            super(1);
            this.f103688d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f103688d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fs1.w$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f103689d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f103690e;

        /* renamed from: f */
        public final /* synthetic */ Function3 f103691f;

        /* renamed from: g */
        public final /* synthetic */ Function0 f103692g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ConstraintLayoutScope constraintLayoutScope, Function3 function3, int i14, Function0 function0) {
            super(2);
            this.f103690e = constraintLayoutScope;
            this.f103691f = function3;
            this.f103692g = function0;
            this.f103689d = i14;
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
            int helpersHashCode = this.f103690e.getHelpersHashCode();
            this.f103690e.mo15579m();
            this.f103691f.invoke(this.f103690e, interfaceC3048a, Integer.valueOf(((this.f103689d >> 3) & 112) | 8));
            if (this.f103690e.getHelpersHashCode() != helpersHashCode) {
                this.f103692g.invoke();
            }
        }
    }

    /* renamed from: f */
    public static final void m83321f(final Modifier modifier, String str, String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str3;
        final String str4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-343856814);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str4 = str;
            str3 = str2;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-343856814, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.Body (GenericNotificationItem.kt:201)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            EnumC52075c enumC52075c = EnumC52075c.f208134e;
            AbstractC52073a.e eVar = new AbstractC52073a.e(EnumC52076d.f208150g, enumC52075c, 0, null, 12, null);
            C33529t.Companion companion2 = C33529t.INSTANCE;
            C18465v0.m46468a(str, eVar, null, companion2.m99604b(), 3, null, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 27648 | (AbstractC52073a.e.f208129f << 3), 36);
            interfaceC3048aMo12172C.mo12271u(312161754);
            if (str2 != null) {
                str3 = str2;
                str4 = str;
                C18465v0.m46468a(str3, new AbstractC52073a.c(EnumC52076d.f208148e, enumC52075c, 0, null, 12, null), null, companion2.m99604b(), 4, null, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | 27648 | (AbstractC52073a.c.f208127f << 3), 36);
            } else {
                str3 = str2;
                str4 = str;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fs1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27974w.m83322g(modifier, str4, str3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m83322g(Modifier modifier, String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m83321f(modifier, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m83323h(@NotNull final Modifier modifier, @NotNull final AbstractC63015x model, @NotNull final Function0<Unit> onItemClick, @NotNull final Function0<Unit> inverseReadStateAction, @NotNull final Function0<Unit> deleteNotificationAction, @NotNull final Function0<Unit> unsubscribeAction, @NotNull final Function0<Unit> onActionsMenuClick, final Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(inverseReadStateAction, "inverseReadStateAction");
        Intrinsics.checkNotNullParameter(deleteNotificationAction, "deleteNotificationAction");
        Intrinsics.checkNotNullParameter(unsubscribeAction, "unsubscribeAction");
        Intrinsics.checkNotNullParameter(onActionsMenuClick, "onActionsMenuClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(130363689);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(model) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onItemClick) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(inverseReadStateAction) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(deleteNotificationAction) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(unsubscribeAction) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onActionsMenuClick) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 8388608 : 4194304;
        }
        int i16 = i15;
        if ((4793491 & i16) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(130363689, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.GenericNotificationItem (GenericNotificationItem.kt:55)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            m83325j(modifier, model, onItemClick, C76975c.m241308e(159576919, true, new a(model, onActionsMenuClick, inverseReadStateAction, deleteNotificationAction, unsubscribeAction, function3), interfaceC3048aMo12172C, 54), interfaceC3048a2, (i16 & 14) | 3072 | (i16 & 112) | (i16 & 896));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fs1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27974w.m83324i(modifier, model, onItemClick, inverseReadStateAction, deleteNotificationAction, unsubscribeAction, onActionsMenuClick, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m83324i(Modifier modifier, AbstractC63015x abstractC63015x, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m83323h(modifier, abstractC63015x, function0, function02, function03, function04, function05, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m83325j(final Modifier modifier, final AbstractC63015x abstractC63015x, final Function0<Unit> function0, final Function3<? super ConstraintLayoutScope, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2029607727);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(abstractC63015x) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            function02 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        } else {
            function02 = function0;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2029607727, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.GenericNotificationItemLayout (GenericNotificationItem.kt:117)");
            }
            C76259f c76259f = C76259f.f309382a;
            Modifier modifierM7347j = C1998d1.m7347j(c76259f.m238907a(C2043r1.m7573h(C1998d1.m7347j(modifier, c76259f.m238920n(!abstractC63015x.m196151l(), interfaceC3048aMo12172C, 48)), 0.0f, 1, null)), c76259f.m238919m(!abstractC63015x.m196151l(), interfaceC3048aMo12172C, 48));
            interfaceC3048aMo12172C.mo12271u(-619613420);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8469b = C2258n.m8469b(modifierM7347j, (InterfaceC0016l) objMo12199O, null, true, null, null, function02, 24, null);
            int i16 = (i15 >> 3) & 896;
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O3;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O4, c3673l0, interfaceC3048aMo12172C, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM8469b, false, new b(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new c(constraintLayoutScope, function3, i16, pairM15574j.m122968b())), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fs1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27974w.m83326k(modifier, abstractC63015x, function0, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m83326k(Modifier modifier, AbstractC63015x abstractC63015x, Function0 function0, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m83325j(modifier, abstractC63015x, function0, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m83327l(Modifier modifier, final String str, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1669675588);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1669675588, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.Icon (GenericNotificationItem.kt:139)");
            }
            m83329n(modifier3, str, z14, interfaceC3048aMo12172C, i16 & 1022, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fs1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27974w.m83328m(modifier2, str, z14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m83328m(Modifier modifier, String str, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m83327l(modifier, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m83329n(Modifier modifier, final String str, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        int i17;
        AbstractC31158c abstractC31158cM223049c;
        float fM48461s5;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2136105289);
        int i18 = i15 & 1;
        if (i18 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        int i19 = i16;
        if ((i19 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2136105289, i19, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.IconDefault (GenericNotificationItem.kt:148)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            Modifier modifierM7574i = C2043r1.m7574i(C1998d1.m7352o(modifier4, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i24), 0.0f, 11, null), c18518c.m48247R4(interfaceC3048aMo12172C, i24));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(1020918564);
            if (z14) {
                i17 = 0;
                C7810a.m32195a(new AbstractC77610d.Notification(AbstractC77612f.a.f316525a, AbstractC77607a.b.f316455a), null, null, null, null, interfaceC3048aMo12172C, AbstractC77610d.Notification.f316504e, 30);
            } else {
                i17 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (StringsKt.m130339n0(str)) {
                interfaceC3048aMo12172C.mo12271u(1583987258);
                abstractC31158cM223049c = C18522g.f60324a.m48537F(interfaceC3048aMo12172C, C18522g.f60325b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1584046158);
                Integer numM195972m = C62963h.m195972m(str, "icon__", interfaceC3048aMo12172C, ((i19 >> 3) & 14) | 48, i17);
                interfaceC3048aMo12172C.mo12271u(1020931221);
                abstractC31158cM223049c = numM195972m == null ? null : C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, i17);
                interfaceC3048aMo12172C.mo12262r();
                if (abstractC31158cM223049c == null) {
                    abstractC31158cM223049c = C18522g.f60324a.m48537F(interfaceC3048aMo12172C, C18522g.f60325b);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1020938686);
                fM48461s5 = c18518c.m48120B5(interfaceC3048aMo12172C, i24);
            } else {
                interfaceC3048aMo12172C.mo12271u(1020939518);
                fM48461s5 = c18518c.m48461s5(interfaceC3048aMo12172C, i24);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46501b(abstractC31158cM223049c, enumC59867a, C1998d1.m7352o(companion2, fM48461s5, 0.0f, 0.0f, 0.0f, 14, null), null, null, interfaceC3048aMo12172C, 48, 24);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fs1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27974w.m83330o(modifier3, str, z14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m83330o(Modifier modifier, String str, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m83329n(modifier, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
