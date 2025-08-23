package vk0;

import android.content.Context;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.checkout.CheckoutIdentifiers;
import com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent;
import com.p063eg.checkout.C8905a;
import com.p063eg.checkout.presentation.C8940p;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xx1;
import wk0.C79947b;
import xv3.InterfaceC84103o0;
import yk0.C85666f;
import ym1.ErrorScreenIdentifiers;

/* compiled from: ErrorScreen.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b²\u0006\f\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lym1/a;", "screenIdentifiers", "Lcom/eg/checkout/presentation/p;", "activityViewModel", "Lwk0/b;", "screenViewModel", "", "d", "(Lym1/a;Lcom/eg/checkout/presentation/p;Lwk0/b;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/bookings/androidcommon/checkout/CheckoutIdentifiers;", "checkoutIdentifiers", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vk0.d */
/* loaded from: classes17.dex */
public final class C77899d {

    /* compiled from: ErrorScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.errorScreen.view.ErrorScreenKt$ErrorScreen$1$1", m123675f = "ErrorScreen.kt", m123676l = {56}, m123677m = "invokeSuspend")
    /* renamed from: vk0.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f319103d;

        /* renamed from: e */
        public final /* synthetic */ C85666f f319104e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f319105f;

        /* renamed from: g */
        public final /* synthetic */ String f319106g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C85666f c85666f, xx1 xx1Var, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f319104e = c85666f;
            this.f319105f = xx1Var;
            this.f319106g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f319104e, this.f319105f, this.f319106g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f319103d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f c85666f = this.f319104e;
                Log.Level level = Log.Level.ERROR;
                CheckoutLoggingEvent.ErrorPresented errorPresented = new CheckoutLoggingEvent.ErrorPresented(true, false, this.f319106g, this.f319105f.name(), null, "", 16, null);
                this.f319103d = 1;
                if (c85666f.m269095e(level, errorPresented, this) == objM68194g) {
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

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m244869d(ym1.ErrorScreenIdentifiers r23, com.p063eg.checkout.presentation.C8940p r24, wk0.C79947b r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 994
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vk0.C77899d.m244869d(ym1.a, com.eg.checkout.presentation.p, wk0.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final CheckoutIdentifiers m244870e(InterfaceC53426d3<CheckoutIdentifiers> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: f */
    public static final Unit m244871f(C8905a c8905a, Context context, String str, boolean z14) {
        if (str == null) {
            str = "/hotels";
        }
        c8905a.m35596f(str, context, true, z14);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m244872g(C8905a c8905a, Context context, String str) {
        if (str == null) {
            str = "/hotels";
        }
        C8905a.m35590g(c8905a, str, context, true, false, 8, null);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m244873h(ErrorScreenIdentifiers errorScreenIdentifiers, C8940p c8940p, C79947b c79947b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m244869d(errorScreenIdentifiers, c8940p, c79947b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
