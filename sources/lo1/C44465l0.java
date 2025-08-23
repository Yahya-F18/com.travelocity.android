package lo1;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarConstants;
import com.p063eg.shareduicomponents.checkout.common.MessageInvalidInModuleNotificationParamEvent;
import du3.C23268a;
import jm1.C37256n;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ue2;
import md0.ve2;
import md0.xx1;
import p513pi.PaymentTravelerNotification;
import tz2.InterfaceC74589u;
import xv3.InterfaceC84103o0;
import ym1.ErrorScreenIdentifiers;

/* compiled from: PaymentNotification.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"", "sessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lpi/d5;", "data", "Ll2/h;", "topMargin", "", "e", "(Ljava/lang/String;Lmd0/xx1;Lpi/d5;FLandroidx/compose/runtime/a;II)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lo1.l0 */
/* loaded from: classes18.dex */
public final class C44465l0 {

    /* compiled from: PaymentNotification.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.PaymentNotificationKt$PaymentNotification$4$1", m123675f = "PaymentNotification.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: lo1.l0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f178503d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f178504e;

        /* renamed from: f */
        public final /* synthetic */ ue2 f178505f;

        /* renamed from: g */
        public final /* synthetic */ ve2 f178506g;

        /* renamed from: h */
        public final /* synthetic */ String f178507h;

        /* renamed from: i */
        public final /* synthetic */ xx1 f178508i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74589u interfaceC74589u, ue2 ue2Var, ve2 ve2Var, String str, xx1 xx1Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f178504e = interfaceC74589u;
            this.f178505f = ue2Var;
            this.f178506g = ve2Var;
            this.f178507h = str;
            this.f178508i = xx1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f178504e, this.f178505f, this.f178506g, this.f178507h, this.f178508i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f178503d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C37256n c37256n = C37256n.f143137a;
            InterfaceC74589u interfaceC74589u = this.f178504e;
            String string = this.f178505f.toString();
            c37256n.m111428d(interfaceC74589u, new MessageInvalidInModuleNotificationParamEvent("payment", null, null, this.f178507h, this.f178508i, this.f178506g.toString(), string, 6, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x027c  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m139918e(@org.jetbrains.annotations.NotNull final java.lang.String r36, @org.jetbrains.annotations.NotNull final md0.xx1 r37, @org.jetbrains.annotations.NotNull final p513pi.PaymentTravelerNotification r38, float r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lo1.C44465l0.m139918e(java.lang.String, md0.xx1, pi.d5, float, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m139919f(String str) {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m139920g(String str) {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m139921h(ErrorScreenIdentifiers it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m139922i(String str, xx1 xx1Var, PaymentTravelerNotification paymentTravelerNotification, float f14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m139918e(str, xx1Var, paymentTravelerNotification, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
