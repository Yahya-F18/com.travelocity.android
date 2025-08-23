package uk0;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.C90394k1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.checkout.CheckoutIdentifiers;
import com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent;
import com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEventKt;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerComponentKt;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.checkout.C8905a;
import com.p063eg.checkout.presentation.C8940p;
import du3.C23268a;
import jk0.C37017b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lm1.C44373t;
import ma.AbstractC46506w0;
import md0.ConfirmationSummaryParamsInput;
import md0.fj2;
import md0.xx1;
import nn1.C55565c2;
import nn1.C55625w1;
import org.jetbrains.annotations.NotNull;
import p595s4.C67895a;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yk0.C85666f;
import yk0.C85668h;

/* compiled from: CheckoutConfirmationScreen.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a0\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015\u001a(\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a²\u0006\f\u0010\u0019\u001a\u00020\u00188\nX\u008a\u0084\u0002"}, m122960d2 = {"", "orderId", "Lcom/eg/checkout/presentation/p;", "activityViewModel", "Luk0/i;", "screenViewModel", "", "h", "(Ljava/lang/String;Lcom/eg/checkout/presentation/p;Luk0/i;Landroidx/compose/runtime/a;II)V", "Landroid/content/Context;", "context", "n", "(Lcom/eg/checkout/presentation/p;Landroid/content/Context;Landroidx/compose/runtime/a;I)V", "Lyk0/f;", "logger", "checkoutSessionId", "", "startTime", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "u", "(Lyk0/f;Ljava/lang/String;JLmd0/xx1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "(Lyk0/f;Ljava/lang/String;Lmd0/xx1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/androidcommon/checkout/CheckoutIdentifiers;", "checkoutIdentifiers", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uk0.h */
/* loaded from: classes17.dex */
public final class C75871h {

    /* compiled from: CheckoutConfirmationScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.confirmation.CheckoutConfirmationScreenKt$ConfirmationScreen$1$1", m123675f = "CheckoutConfirmationScreen.kt", m123676l = {GuestsPickerUtils.MAX_RAIL_SENIORS_AGE, 73}, m123677m = "invokeSuspend")
    /* renamed from: uk0.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f307297d;

        /* renamed from: e */
        public final /* synthetic */ C85666f f307298e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f307299f;

        /* renamed from: g */
        public final /* synthetic */ String f307300g;

        /* renamed from: h */
        public final /* synthetic */ C75872i f307301h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C85666f c85666f, xx1 xx1Var, String str, C75872i c75872i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f307298e = c85666f;
            this.f307299f = xx1Var;
            this.f307300g = str;
            this.f307301h = c75872i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f307298e, this.f307299f, this.f307300g, this.f307301h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
        
            if (uk0.C75871h.m237677t(r15, r1, r3, r14) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r14.f307297d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r15)
                goto L57
            L12:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L1a:
                kotlin.ResultKt.m122984b(r15)
                goto L43
            L1e:
                kotlin.ResultKt.m122984b(r15)
                yk0.f r15 = r14.f307298e
                com.expedia.android.foundation.remotelogger.model.Log$Level r1 = com.expedia.android.foundation.remotelogger.model.Log.Level.INFO
                md0.xx1 r4 = r14.f307299f
                java.lang.String r9 = r4.name()
                com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent$BookingPresented r5 = new com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent$BookingPresented
                java.lang.String r8 = r14.f307300g
                r12 = 16
                r13 = 0
                r6 = 1
                r7 = 0
                r10 = 0
                java.lang.String r11 = ""
                r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
                r14.f307297d = r3
                java.lang.Object r15 = r15.m269095e(r1, r5, r14)
                if (r15 != r0) goto L43
                goto L56
            L43:
                uk0.i r15 = r14.f307301h
                r15.m237682r3()
                yk0.f r15 = r14.f307298e
                java.lang.String r1 = r14.f307300g
                md0.xx1 r3 = r14.f307299f
                r14.f307297d = r2
                java.lang.Object r14 = uk0.C75871h.m237675r(r15, r1, r3, r14)
                if (r14 != r0) goto L57
            L56:
                return r0
            L57:
                kotlin.Unit r14 = kotlin.Unit.f159932a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: uk0.C75871h.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutConfirmationScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.confirmation.CheckoutConfirmationScreenKt$ConfirmationScreen$2$1$2$1$1", m123675f = "CheckoutConfirmationScreen.kt", m123676l = {113, 118}, m123677m = "invokeSuspend")
    /* renamed from: uk0.h$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f307302d;

        /* renamed from: e */
        public final /* synthetic */ C75872i f307303e;

        /* renamed from: f */
        public final /* synthetic */ String f307304f;

        /* renamed from: g */
        public final /* synthetic */ String f307305g;

        /* renamed from: h */
        public final /* synthetic */ C85666f f307306h;

        /* renamed from: i */
        public final /* synthetic */ long f307307i;

        /* renamed from: j */
        public final /* synthetic */ xx1 f307308j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C75872i c75872i, String str, String str2, C85666f c85666f, long j14, xx1 xx1Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f307303e = c75872i;
            this.f307304f = str;
            this.f307305g = str2;
            this.f307306h = c85666f;
            this.f307307i = j14;
            this.f307308j = xx1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f307303e, this.f307304f, this.f307305g, this.f307306h, this.f307307i, this.f307308j, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            if (uk0.C75871h.m237678u(r3, r4, r5, r7, r9) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.f307302d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r10)
                goto L44
            L12:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1a:
                kotlin.ResultKt.m122984b(r10)
                goto L32
            L1e:
                kotlin.ResultKt.m122984b(r10)
                uk0.i r10 = r9.f307303e
                java.lang.String r1 = r9.f307304f
                java.lang.String r4 = r9.f307305g
                yk0.f r5 = r9.f307306h
                r9.f307302d = r3
                java.lang.Object r10 = r10.m237680p3(r1, r4, r5, r9)
                if (r10 != r0) goto L32
                goto L43
            L32:
                yk0.f r3 = r9.f307306h
                java.lang.String r4 = r9.f307305g
                long r5 = r9.f307307i
                md0.xx1 r7 = r9.f307308j
                r9.f307302d = r2
                r8 = r9
                java.lang.Object r9 = uk0.C75871h.m237676s(r3, r4, r5, r7, r8)
                if (r9 != r0) goto L44
            L43:
                return r0
            L44:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: uk0.C75871h.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: h */
    public static final void m237665h(@NotNull final String orderId, C8940p c8940p, C75872i c75872i, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        C8940p c8940p2;
        C75872i c75872i2;
        InterfaceC3048a interfaceC3048a2;
        int i17;
        int i18;
        int i19;
        AbstractC4086d1 abstractC4086d1;
        int i24;
        AbstractC4086d1 abstractC4086d12;
        C85666f c85666f;
        String str;
        final C75872i c75872i3;
        Modifier modifierM7351n;
        Object obj;
        InterfaceC3048a interfaceC3048a3;
        C75872i c75872i4;
        String str2;
        final C75872i c75872i5;
        final C8940p c8940p3;
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-830445285);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(orderId) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            if ((i15 & 2) == 0) {
                c8940p2 = c8940p;
                int i25 = interfaceC3048aMo12172C.mo12203Q(c8940p2) ? 32 : 16;
                i16 |= i25;
            } else {
                c8940p2 = c8940p;
            }
            i16 |= i25;
        } else {
            c8940p2 = c8940p;
        }
        if ((i14 & 384) == 0) {
            if ((i15 & 4) == 0) {
                c75872i2 = c75872i;
                int i26 = interfaceC3048aMo12172C.mo12203Q(c75872i2) ? 256 : 128;
                i16 |= i26;
            } else {
                c75872i2 = c75872i;
            }
            i16 |= i26;
        } else {
            c75872i2 = c75872i;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c8940p3 = c8940p2;
            c75872i5 = c75872i2;
        } else {
            interfaceC3048aMo12172C.mo12207S();
            AbstractC4086d1 abstractC4086d1M258241d = null;
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                if ((i15 & 2) != 0) {
                    interfaceC3048aMo12172C.mo12271u(1747624808);
                    InterfaceC4101i1 interfaceC4101i1M18712a = C90394k1.m18712a((View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k()));
                    if (interfaceC4101i1M18712a == null) {
                        interfaceC3048a2 = interfaceC3048aMo12172C;
                        abstractC4086d12 = null;
                        i17 = 1729797275;
                        i18 = 8;
                        i19 = 1890788296;
                    } else {
                        interfaceC3048aMo12172C.mo12197N(1890788296);
                        i19 = 1890788296;
                        C4095g1.c cVarM213168a = C67895a.m213168a(interfaceC4101i1M18712a, interfaceC3048aMo12172C, 8);
                        interfaceC3048aMo12172C.mo12197N(1729797275);
                        AbstractC78835a defaultViewModelCreationExtras = interfaceC4101i1M18712a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M18712a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b;
                        i17 = 1729797275;
                        abstractC4086d12 = null;
                        interfaceC3048a2 = interfaceC3048aMo12172C;
                        i18 = 8;
                        abstractC4086d1M258241d = C81552c.m258241d(C8940p.class, interfaceC4101i1M18712a, null, cVarM213168a, defaultViewModelCreationExtras, interfaceC3048a2, 36936, 0);
                        interfaceC3048a2.mo12221Z();
                        interfaceC3048a2.mo12221Z();
                    }
                    if (abstractC4086d1M258241d == null) {
                        throw new IllegalStateException("Activity ViewModel does not exist");
                    }
                    interfaceC3048a2.mo12262r();
                    C8940p c8940p4 = (C8940p) abstractC4086d1M258241d;
                    i16 &= -113;
                    abstractC4086d1M258241d = abstractC4086d12;
                    c8940p2 = c8940p4;
                } else {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    i17 = 1729797275;
                    i18 = 8;
                    i19 = 1890788296;
                }
                if ((i15 & 4) != 0) {
                    interfaceC3048a2.mo12197N(i19);
                    InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a2, C81550a.f337112c);
                    if (interfaceC4101i1M258235a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    C4095g1.c cVarM213168a2 = C67895a.m213168a(interfaceC4101i1M258235a, interfaceC3048a2, i18);
                    interfaceC3048a2.mo12197N(i17);
                    abstractC4086d1 = abstractC4086d1M258241d;
                    AbstractC4086d1 abstractC4086d1M258241d2 = C81552c.m258241d(C75872i.class, interfaceC4101i1M258235a, null, cVarM213168a2, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a2, 36936, 0);
                    interfaceC3048a2.mo12221Z();
                    interfaceC3048a2.mo12221Z();
                    c75872i2 = (C75872i) abstractC4086d1M258241d2;
                    i16 &= -897;
                } else {
                    abstractC4086d1 = abstractC4086d1M258241d;
                }
                i24 = i16;
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 2) != 0) {
                    i16 &= -113;
                }
                if ((i15 & 4) != 0) {
                    i16 &= -897;
                }
                i24 = i16;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                abstractC4086d1 = null;
            }
            C8940p c8940p5 = c8940p2;
            C75872i c75872i6 = c75872i2;
            interfaceC3048a2.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(-830445285, i24, -1, "com.eg.checkout.presentation.confirmation.ConfirmationScreen (CheckoutConfirmationScreen.kt:42)");
            }
            final Context context = (Context) interfaceC3048a2.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final C8905a c8905a = (C8905a) interfaceC3048a2.mo12231e(C37017b.m110585c());
            C85666f c85666f2 = (C85666f) interfaceC3048a2.mo12231e(C85668h.m269101f());
            InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c8940p5.m35645r3(), null, null, null, interfaceC3048a4, 0, 7);
            String sessionId = m237666i(interfaceC53426d3M242495c).getSessionId();
            if (sessionId == null) {
                sessionId = "";
            }
            String str3 = sessionId;
            final xx1 lineOfBusiness = m237666i(interfaceC53426d3M242495c).getLineOfBusiness();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            int i27 = i24;
            InterfaceC53426d3 interfaceC53426d3M242495c2 = C77246a.m242495c(c8940p5.m35650w3(), null, null, null, interfaceC3048a4, 0, 7);
            Object objMo12199O = interfaceC3048a4.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a4));
                interfaceC3048a4.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048a4.mo12271u(-1039045619);
            Object objMo12199O2 = interfaceC3048a4.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
                ConfirmationSummaryParamsInput confirmationSummaryParamsInput = new ConfirmationSummaryParamsInput(companion2.m146518b(orderId), fj2.f191124i, companion2.m146518b(str3));
                interfaceC3048a4.mo12187I(confirmationSummaryParamsInput);
                objMo12199O2 = confirmationSummaryParamsInput;
            }
            ConfirmationSummaryParamsInput confirmationSummaryParamsInput2 = (ConfirmationSummaryParamsInput) objMo12199O2;
            interfaceC3048a4.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048a4.mo12271u(-1039037058);
            boolean zMo12203Q = interfaceC3048a4.mo12203Q(c85666f2) | interfaceC3048a4.mo12268t(lineOfBusiness) | interfaceC3048a4.mo12268t(str3) | interfaceC3048a4.mo12203Q(c75872i6);
            Object objMo12199O3 = interfaceC3048a4.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new a(c85666f2, lineOfBusiness, str3, c75872i6, null);
                c85666f = c85666f2;
                str = str3;
                c75872i3 = c75872i6;
                interfaceC3048a4.mo12187I(objMo12199O3);
            } else {
                c75872i3 = c75872i6;
                c85666f = c85666f2;
                str = str3;
            }
            interfaceC3048a4.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048a4, 6);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion4.m12808k(), interfaceC3048a4, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a4, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a4.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a4, companion3);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
            if (interfaceC3048a4.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a4.mo12250n();
            if (interfaceC3048a4.getInserting()) {
                interfaceC3048a4.mo12213V(function0M14357a);
            } else {
                interfaceC3048a4.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a4);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a4.mo12271u(-564233298);
            if (((Boolean) interfaceC53426d3M242495c2.getValue()).booleanValue()) {
                m237671n(c8940p5, context, interfaceC3048a4, (i27 >> 3) & 14);
            }
            interfaceC3048a4.mo12262r();
            interfaceC3048a4.mo12271u(-564228644);
            if (c75872i3.m237681q3()) {
                modifierM7351n = companion3;
            } else {
                C18518c c18518c = C18518c.f60317a;
                int i28 = C18518c.f60318b;
                modifierM7351n = C1998d1.m7351n(companion3, c18518c.m48144E5(interfaceC3048a4, i28), c18518c.m48144E5(interfaceC3048a4, i28), c18518c.m48144E5(interfaceC3048a4, i28), c18518c.m48144E5(interfaceC3048a4, i28));
            }
            interfaceC3048a4.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(modifierM7351n, "ConfirmationScreenContainer"), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion4.m12808k(), interfaceC3048a4, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a4, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a4.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a4, modifierM7573h);
            Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
            if (interfaceC3048a4.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a4.mo12250n();
            if (interfaceC3048a4.getInserting()) {
                interfaceC3048a4.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a4.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a4);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
            AbstractC46506w0.Companion companion6 = AbstractC46506w0.INSTANCE;
            AbstractC46506w0.Present presentM146518b = companion6.m146518b(confirmationSummaryParamsInput2);
            xx1 xx1Var = xx1.f206408l;
            boolean zM237681q3 = c75872i3.m237681q3();
            interfaceC3048a4.mo12271u(-1462810815);
            boolean zMo12203Q2 = interfaceC3048a4.mo12203Q(c8905a) | interfaceC3048a4.mo12203Q(context);
            Object objMo12199O4 = interfaceC3048a4.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: uk0.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C75871h.m237668k(c8905a, context, (String) obj2);
                    }
                };
                interfaceC3048a4.mo12187I(objMo12199O4);
            }
            Function1 function1 = (Function1) objMo12199O4;
            interfaceC3048a4.mo12262r();
            interfaceC3048a4.mo12271u(-1462801007);
            boolean zMo12203Q3 = interfaceC3048a4.mo12203Q(c75872i3) | interfaceC3048a4.mo12203Q(coroutineScope) | ((i27 & 14) == 4) | interfaceC3048a4.mo12268t(str) | interfaceC3048a4.mo12203Q(c85666f) | interfaceC3048a4.mo12286z(jCurrentTimeMillis) | interfaceC3048a4.mo12268t(lineOfBusiness);
            Object objMo12199O5 = interfaceC3048a4.mo12199O();
            if (zMo12203Q3 || objMo12199O5 == companion.m12453a()) {
                final C85666f c85666f3 = c85666f;
                final String str4 = str;
                interfaceC3048a3 = interfaceC3048a4;
                obj = new Function0() { // from class: uk0.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C75871h.m237669l(c75872i3, coroutineScope, orderId, str4, c85666f3, jCurrentTimeMillis, lineOfBusiness);
                    }
                };
                c75872i4 = c75872i3;
                str2 = str4;
                interfaceC3048a3.mo12187I(obj);
            } else {
                c75872i4 = c75872i3;
                obj = objMo12199O5;
                str2 = str;
                interfaceC3048a3 = interfaceC3048a4;
            }
            interfaceC3048a3.mo12262r();
            InterfaceC3048a interfaceC3048a5 = interfaceC3048a3;
            String str5 = str2;
            C44373t.m139721b(null, orderId, presentM146518b, null, null, null, false, null, null, null, companion3, str5, function1, (Function0) obj, xx1Var, zM237681q3, interfaceC3048a5, (i27 << 3) & 112, 24582, 1017);
            interfaceC3048aMo12172C = interfaceC3048a5;
            interfaceC3048aMo12172C.mo12244l();
            C18518c c18518c2 = C18518c.f60317a;
            int i29 = C18518c.f60318b;
            Modifier modifierM7351n2 = C1998d1.m7351n(companion3, c18518c2.m48144E5(interfaceC3048aMo12172C, i29), c18518c2.m48128C5(interfaceC3048aMo12172C, i29), c18518c2.m48144E5(interfaceC3048aMo12172C, i29), c18518c2.m48112A5(interfaceC3048aMo12172C, i29));
            InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7427h(), companion4.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n2);
            Function0<InterfaceC3377c> function0M14357a3 = companion5.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a3, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion5.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion5.m14362f());
            interfaceC3048aMo12172C.mo12271u(-1462764995);
            if (c8940p5.m35653z3()) {
                AbstractC46506w0.Present presentM146518b2 = companion6.m146518b(Boolean.FALSE);
                Modifier modifierM15206a = C3519q2.m15206a(companion3, "LoyaltySYWModule");
                C4095g1.c cVarM173528a = C55625w1.INSTANCE.m173528a();
                interfaceC3048aMo12172C.mo12197N(1729797275);
                InterfaceC4101i1 interfaceC4101i1M258235a2 = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
                if (interfaceC4101i1M258235a2 == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C55625w1.class), interfaceC4101i1M258235a2, null, cVarM173528a, interfaceC4101i1M258235a2 instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a2).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12221Z();
                C55625w1 c55625w1 = (C55625w1) abstractC4086d1M258242e;
                AbstractC46506w0.Present presentM146518b3 = companion6.m146518b(xx1Var);
                interfaceC3048aMo12172C.mo12271u(-1462749489);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: uk0.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C75871h.m237667j((String) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                C55565c2.m173323b(null, str5, null, presentM146518b3, presentM146518b2, null, null, null, false, null, null, null, modifierM15206a, (Function1) objMo12199O6, c55625w1, interfaceC3048aMo12172C, 0, (C55625w1.f220382n << 12) | 3456, 4069);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            c75872i5 = c75872i4;
            c8940p3 = c8940p5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uk0.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C75871h.m237670m(orderId, c8940p3, c75872i5, i14, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final CheckoutIdentifiers m237666i(InterfaceC53426d3<CheckoutIdentifiers> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: j */
    public static final Unit m237667j(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m237668k(C8905a c8905a, Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C8905a.m35590g(c8905a, it, context, false, false, 12, null);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m237669l(C75872i c75872i, InterfaceC84103o0 interfaceC84103o0, String str, String str2, C85666f c85666f, long j14, xx1 xx1Var) {
        c75872i.m237683s3();
        C84086k.m264625d(interfaceC84103o0, null, null, new b(c75872i, str, str2, c85666f, j14, xx1Var, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m237670m(String str, C8940p c8940p, C75872i c75872i, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237665h(str, c8940p, c75872i, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m237671n(@NotNull final C8940p activityViewModel, @NotNull final Context context, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(activityViewModel, "activityViewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2034834584);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(activityViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2034834584, i15, -1, "com.eg.checkout.presentation.confirmation.ShareBanner (CheckoutConfirmationScreen.kt:156)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            ShareBannerProvider shareBannerProvider = activityViewModel.getShareBannerProvider();
            interfaceC3048aMo12172C.mo12271u(1755595259);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(activityViewModel);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: uk0.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C75871h.m237672o(activityViewModel);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1755598184);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(activityViewModel) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: uk0.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C75871h.m237673p(activityViewModel, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            ShareBannerComponentKt.ShareBannerComponent(modifierM7349l, shareBannerProvider, function0, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uk0.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75871h.m237674q(activityViewModel, context, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m237672o(C8940p c8940p) {
        c8940p.m35637B3();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m237673p(C8940p c8940p, Context context) {
        Intent growthShareIntent;
        c8940p.m35642G3();
        ShareParams shareParams = c8940p.getShareParams();
        if (shareParams != null && (growthShareIntent = c8940p.getShareUtil().getGrowthShareIntent(context, shareParams, c8940p.m35646s3())) != null) {
            context.startActivity(growthShareIntent);
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m237674q(C8940p c8940p, Context context, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m237671n(c8940p, context, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Object m237677t(C85666f c85666f, String str, xx1 xx1Var, Continuation<? super Unit> continuation) {
        Object objM269095e = c85666f.m269095e(Log.Level.INFO, new CheckoutLoggingEvent.NTTIPageInitiatedEvent(true, false, str, xx1Var.name(), CheckoutLoggingEventKt.CHECKOUT_CONFIRMATION_PAGE_NAME), continuation);
        return objM269095e == C23268a.m68194g() ? objM269095e : Unit.f159932a;
    }

    /* renamed from: u */
    public static final Object m237678u(C85666f c85666f, String str, long j14, xx1 xx1Var, Continuation<? super Unit> continuation) {
        Object objM269095e = c85666f.m269095e(Log.Level.INFO, new CheckoutLoggingEvent.NTTIPageLoadedEvent(true, false, str, xx1Var.name(), CheckoutLoggingEventKt.CHECKOUT_CONFIRMATION_PAGE_NAME, System.currentTimeMillis() - j14), continuation);
        return objM269095e == C23268a.m68194g() ? objM269095e : Unit.f159932a;
    }
}
