package tm1;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18432h;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import de.CouponRedemptionView;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.CouponIdentifierInput;
import md0.m82;
import md0.xx1;
import md0.z50;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import rm1.CouponSheetContentState;
import wb3.AbstractC79142e;
import wb3.EnumC79139b;
import wb3.EnumC79141d;
import wn1.C80072a;
import wn1.C80082k;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: AccountCouponContent.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001ai\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a)\u0010\u0018\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a?\u0010\u001e\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010!¨\u0006#²\u0006\u000e\u0010\"\u001a\u00020\n8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lrm1/a;", "couponSheetContentState", "Lkotlin/Function1;", "Lmd0/y50;", "", "onCouponApplyButtonClick", "Lde/n$e;", "updateSelectedCoupon", "Lde/n$a;", "data", "", "onApplyCouponLoadingState", "", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "isNewInModuleErrorEnabled", "l", "(Lrm1/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lde/n$a;ZLjava/lang/String;Lmd0/xx1;ZLandroidx/compose/runtime/a;I)V", "errorMessage", "Landroidx/compose/foundation/relocation/b;", "bringIntoViewRequester", "Landroidx/compose/ui/focus/y;", "focusRequester", "p", "(Ljava/lang/String;Landroidx/compose/foundation/relocation/b;Landroidx/compose/ui/focus/y;Landroidx/compose/runtime/a;I)V", "coupon", "Landroidx/compose/ui/Modifier;", "modifier", "selectedCoupon", "i", "(Lkotlin/jvm/functions/Function1;Lde/n$e;Landroidx/compose/ui/Modifier;Lde/n$e;Landroidx/compose/runtime/a;II)V", Defaults.ABLY_VERSION_PARAM, "()Ljava/lang/String;", "isLayoutRendered", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tm1.i */
/* loaded from: classes18.dex */
public final class C73663i {

    /* compiled from: AccountCouponContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tm1.i$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f297578d;

        /* renamed from: e */
        public final /* synthetic */ CouponRedemptionView.Coupon f297579e;

        public a(Modifier modifier, CouponRedemptionView.Coupon coupon) {
            this.f297578d = modifier;
            this.f297579e = coupon;
        }

        /* renamed from: a */
        public final void m232254a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1506391317, i14, -1, "com.eg.shareduicomponents.checkout.coupon.presentation.ui.component.AccountCouponCardContent.<anonymous> (AccountCouponContent.kt:184)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(this.f297578d, "account_coupon_card"), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM7573h, c18518c.m48120B5(interfaceC3048a, i15));
            CouponRedemptionView.Coupon coupon = this.f297579e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion2, 1.0f, false, 2, null);
            String name = coupon.getName();
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            int i16 = AbstractC52073a.c.f208127f;
            C18465v0.m46468a(name, cVar, modifierM7538e, 0, 0, null, interfaceC3048a, i16 << 3, 56);
            C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48128C5(interfaceC3048a, i15)), interfaceC3048a, 0);
            String value = coupon.getValue();
            interfaceC3048a.mo12271u(541434861);
            if (value != null) {
                C18465v0.m46468a(value, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a, i16 << 3, 60);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m232254a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AccountCouponContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.coupon.presentation.ui.component.AccountCouponContentKt$CouponErrorBanner$1$1", m123675f = "AccountCouponContent.kt", m123676l = {148}, m123677m = "invokeSuspend")
    /* renamed from: tm1.i$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f297580d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2306b f297581e;

        /* renamed from: f */
        public final /* synthetic */ C3143y f297582f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC2306b interfaceC2306b, C3143y c3143y, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f297581e = interfaceC2306b;
            this.f297582f = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f297581e, this.f297582f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f297580d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC2306b interfaceC2306b = this.f297581e;
                this.f297580d = 1;
                if (InterfaceC2306b.m8646b(interfaceC2306b, null, this, 1, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f297582f.m13095g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m232240i(final kotlin.jvm.functions.Function1<? super de.CouponRedemptionView.Coupon, kotlin.Unit> r23, final de.CouponRedemptionView.Coupon r24, androidx.compose.p019ui.Modifier r25, final de.CouponRedemptionView.Coupon r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tm1.C73663i.m232240i(kotlin.jvm.functions.Function1, de.n$e, androidx.compose.ui.Modifier, de.n$e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m232241j(Function1 function1, CouponRedemptionView.Coupon coupon) {
        function1.invoke(coupon);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m232242k(Function1 function1, CouponRedemptionView.Coupon coupon, Modifier modifier, CouponRedemptionView.Coupon coupon2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232240i(function1, coupon, modifier, coupon2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m232243l(@NotNull final CouponSheetContentState couponSheetContentState, @NotNull final Function1<? super CouponIdentifierInput, Unit> onCouponApplyButtonClick, @NotNull final Function1<? super CouponRedemptionView.Coupon, Unit> updateSelectedCoupon, final CouponRedemptionView.AccountCoupons accountCoupons, final boolean z14, @NotNull final String checkoutSessionId, @NotNull final xx1 lineOfBusiness, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C3143y c3143y;
        Modifier.Companion companion;
        Intrinsics.checkNotNullParameter(couponSheetContentState, "couponSheetContentState");
        Intrinsics.checkNotNullParameter(onCouponApplyButtonClick, "onCouponApplyButtonClick");
        Intrinsics.checkNotNullParameter(updateSelectedCoupon, "updateSelectedCoupon");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-622208922);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(couponSheetContentState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCouponApplyButtonClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(updateSelectedCoupon) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(accountCoupons) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(checkoutSessionId) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(lineOfBusiness) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-622208922, i15, -1, "com.eg.shareduicomponents.checkout.coupon.presentation.ui.component.AccountCouponContent (AccountCouponContent.kt:71)");
            }
            interfaceC3048aMo12172C.mo12271u(1699265454);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = C2308d.m8649a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC2306b interfaceC2306b = (InterfaceC2306b) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1699267866);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            C3143y c3143y2 = (C3143y) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            if (accountCoupons != null) {
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Modifier modifierM6667f = ScrollKt.m6667f(companion3, ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048aMo12172C.mo12271u(784240300);
                if (z15) {
                    companion = companion3;
                    Modifier modifierM15206a = C3519q2.m15206a(companion, "COUPON_NEW_MESSAGE_MODULE");
                    m82 m82Var = m82.f195601v;
                    float fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                    String strM232253v = m232253v();
                    interfaceC3048aMo12172C.mo12197N(1729797275);
                    InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
                    if (interfaceC4101i1M258235a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    c3143y = c3143y2;
                    AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C80072a.class), interfaceC4101i1M258235a, strM232253v, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12221Z();
                    C80072a c80072a = (C80072a) abstractC4086d1M258242e;
                    interfaceC3048aMo12172C.mo12271u(784250813);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O3 == companion2.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: tm1.a
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C73663i.m232245n((String) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C80082k.m252926q(modifierM15206a, checkoutSessionId, m82Var, true, fM48128C5, 0.0f, (Function1) objMo12199O3, null, null, lineOfBusiness, c80072a, null, null, null, interfaceC3048aMo12172C, ((i15 >> 12) & 112) | 1576326 | ((i15 << 9) & 1879048192), 0, 14752);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                } else {
                    c3143y = c3143y2;
                    companion = companion3;
                }
                interfaceC3048aMo12172C.mo12262r();
                String couponErrorBannerMessageState = couponSheetContentState.getCouponErrorBannerMessageState();
                interfaceC3048aMo12172C.mo12271u(784261117);
                if (couponErrorBannerMessageState != null) {
                    m232247p(couponErrorBannerMessageState, interfaceC2306b, c3143y, interfaceC3048aMo12172C, 384);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C18465v0.m46468a(accountCoupons.getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "sheet_account_coupon_message"), 0, 0, null, interfaceC3048a2, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                interfaceC3048aMo12172C = interfaceC3048a2;
                Modifier modifierM7574i = C2043r1.m7574i(companion, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b));
                int i16 = 0;
                C2049t1.m7612a(modifierM7574i, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(784278710);
                Iterator<T> it = accountCoupons.m63650b().iterator();
                while (it.hasNext()) {
                    m232240i(updateSelectedCoupon, (CouponRedemptionView.Coupon) it.next(), null, couponSheetContentState.getSelectedCoupon(), interfaceC3048aMo12172C, (i15 >> 6) & 14, 4);
                    i15 = i15;
                    i16 = i16;
                }
                int i17 = i16;
                int i18 = i15;
                interfaceC3048aMo12172C.mo12262r();
                Modifier.Companion companion5 = Modifier.INSTANCE;
                C2049t1.m7612a(C2043r1.m7574i(companion5, C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, i17);
                Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7573h(companion5, 0.0f, 1, null), "sheet_account_coupon_apply_button");
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, accountCoupons.getApplyV2().getApplyV2Button().getPrimary(), false, !z14, false, null, 106, null);
                interfaceC3048aMo12172C.mo12271u(784305613);
                int i19 = ((i18 & 112) == 32 ? 1 : i17) | ((i18 & 14) != 4 ? i17 : 1);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (i19 != 0 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: tm1.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C73663i.m232246o(onCouponApplyButtonClick, couponSheetContentState);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O4, modifierM15206a2, null, interfaceC3048aMo12172C, 384, 8);
                interfaceC3048aMo12172C.mo12244l();
                Unit unit2 = Unit.f159932a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tm1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73663i.m232244m(couponSheetContentState, onCouponApplyButtonClick, updateSelectedCoupon, accountCoupons, z14, checkoutSessionId, lineOfBusiness, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m232244m(CouponSheetContentState couponSheetContentState, Function1 function1, Function1 function12, CouponRedemptionView.AccountCoupons accountCoupons, boolean z14, String str, xx1 xx1Var, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232243l(couponSheetContentState, function1, function12, accountCoupons, z14, str, xx1Var, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m232245n(String str) {
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m232246o(Function1 function1, CouponSheetContentState couponSheetContentState) {
        String instanceId;
        z50 z50Var = z50.f207436h;
        CouponRedemptionView.Coupon selectedCoupon = couponSheetContentState.getSelectedCoupon();
        if (selectedCoupon == null || (instanceId = selectedCoupon.getInstanceId()) == null) {
            instanceId = "No Coupon Selected";
        }
        function1.invoke(new CouponIdentifierInput(z50Var, instanceId));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m232247p(final String str, @NotNull final InterfaceC2306b bringIntoViewRequester, @NotNull final C3143y focusRequester, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(bringIntoViewRequester, "bringIntoViewRequester");
        Intrinsics.checkNotNullParameter(focusRequester, "focusRequester");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1502420685);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(bringIntoViewRequester) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(focusRequester) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1502420685, i15, -1, "com.eg.shareduicomponents.checkout.coupon.presentation.ui.component.CouponErrorBanner (AccountCouponContent.kt:143)");
            }
            interfaceC3048aMo12172C.mo12271u(1406131737);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Boolean boolValueOf = Boolean.valueOf(m232248q(interfaceC53449i1));
            interfaceC3048aMo12172C.mo12271u(1406134355);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(bringIntoViewRequester);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new b(bringIntoViewRequester, focusRequester, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(1406140857);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: tm1.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C73663i.m232250s(interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6657c = FocusableKt.m6657c(C3144z.m13102a(C2308d.m8650b(C3343t0.m14150a(modifierM7573h, (Function1) objMo12199O3), bringIntoViewRequester), focusRequester), false, null, 3, null);
            interfaceC3048aMo12172C.mo12271u(1406152167);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: tm1.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C73663i.m232251t(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18432h.m45947j(C3519q2.m15206a(C77028m.m241495c(modifierM6657c, (Function1) objMo12199O4), "sheet_account_coupon_error_banner"), new AbstractC79142e.b(EnumC79139b.f325966e), null, str, null, null, EnumC79141d.f325973f, interfaceC3048aMo12172C, (AbstractC79142e.b.f325980c << 3) | 1572864 | ((i15 << 9) & 7168), 52);
            C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tm1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73663i.m232252u(str, bringIntoViewRequester, focusRequester, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final boolean m232248q(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: r */
    public static final void m232249r(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: s */
    public static final Unit m232250s(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        if (!m232248q(interfaceC53449i1) && C42769r.m134846g(coordinates.mo14052b()) > 0 && C42769r.m134845f(coordinates.mo14052b()) > 0) {
            m232249r(interfaceC53449i1, true);
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m232251t(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, String.valueOf(str));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m232252u(String str, InterfaceC2306b interfaceC2306b, C3143y c3143y, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232247p(str, interfaceC2306b, c3143y, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final String m232253v() {
        return "MESSAGE_MODULE_VIEWMODEL_KEYCOUPON_IN_MODULEINSTANCE_ID";
    }
}
