package com.p063eg.checkout.presentation;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.p063eg.checkout.C8904R;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xx1;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import p163d.C21020d;
import p307i2.C33519j;
import p607t1.C71330i;
import p658v0.C76975c;
import sb3.AbstractC68185j;
import xv3.InterfaceC84103o0;
import yk0.C85666f;
import yk0.C85668h;
import za3.C87005e;

/* compiled from: CheckoutLoaderDialog.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\u001a+\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\b\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\b\u0010\t\u001a7\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012²\u0006\u000e\u0010\u0011\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "heading", "checkoutSessionId", "Lmd0/xx1;", "lineOfBusinessDomain", "", "g", "(Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Landroidx/compose/runtime/a;II)V", "e", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lyk0/f;", "logger", "time", Element.JSON_PROPERTY_KEY, "q", "(Lyk0/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "timeInSeconds", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.checkout.presentation.x */
/* loaded from: classes17.dex */
public final class C8950x {

    /* compiled from: CheckoutLoaderDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.CheckoutLoaderDialogKt$CheckoutLoaderDialog$1$1", m123675f = "CheckoutLoaderDialog.kt", m123676l = {46}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.checkout.presentation.x$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44567d;

        /* renamed from: e */
        public final /* synthetic */ C85666f f44568e;

        /* renamed from: f */
        public final /* synthetic */ String f44569f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f44570g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53434f1 f44571h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C85666f c85666f, String str, xx1 xx1Var, InterfaceC53434f1 interfaceC53434f1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f44568e = c85666f;
            this.f44569f = str;
            this.f44570g = xx1Var;
            this.f44571h = interfaceC53434f1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f44568e, this.f44569f, this.f44570g, this.f44571h, continuation);
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0024 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:12:0x0025). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f44567d
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.m122984b(r7)
                goto L25
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                kotlin.ResultKt.m122984b(r7)
            L1a:
                r6.f44567d = r2
                r3 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r7 = xv3.C84143y0.m264760b(r3, r6)
                if (r7 != r0) goto L25
                return r0
            L25:
                n0.f1 r7 = r6.f44571h
                int r7 = com.p063eg.checkout.presentation.C8950x.m35682n(r7)
                n0.f1 r1 = r6.f44571h
                int r7 = r7 + r2
                com.p063eg.checkout.presentation.C8950x.m35683o(r1, r7)
                n0.f1 r7 = r6.f44571h
                int r7 = com.p063eg.checkout.presentation.C8950x.m35682n(r7)
                r1 = 24
                if (r7 < r1) goto L1a
                yk0.f r7 = r6.f44568e
                java.lang.String r1 = r6.f44569f
                md0.xx1 r3 = r6.f44570g
                java.lang.String r3 = r3.toString()
                n0.f1 r4 = r6.f44571h
                int r4 = com.p063eg.checkout.presentation.C8950x.m35682n(r4)
                java.lang.String r4 = java.lang.String.valueOf(r4)
                java.lang.String r5 = "timeElapsedWhileActive"
                com.p063eg.checkout.presentation.C8950x.m35684p(r7, r1, r3, r4, r5)
                goto L1a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.p063eg.checkout.presentation.C8950x.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutLoaderDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.checkout.presentation.x$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f44572d;

        public b(String str) {
            this.f44572d = str;
        }

        /* renamed from: a */
        public final void m35686a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-498556037, i14, -1, "com.eg.checkout.presentation.CheckoutLoaderDialog.<anonymous> (CheckoutLoaderDialog.kt:67)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b));
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            String str = this.f44572d;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            C18422e0.m45866b(AbstractC68185j.c.f272777i, C3519q2.m15206a(companion, "CheckoutLoaderSpinner"), null, interfaceC3048a, AbstractC68185j.c.f272778j | 48, 4);
            C8950x.m35673e(str, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m35686a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"com/eg/checkout/presentation/x$c", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.checkout.presentation.x$c */
    public static final class c implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ C85666f f44573a;

        /* renamed from: b */
        public final /* synthetic */ String f44574b;

        /* renamed from: c */
        public final /* synthetic */ xx1 f44575c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53434f1 f44576d;

        public c(C85666f c85666f, String str, xx1 xx1Var, InterfaceC53434f1 interfaceC53434f1) {
            this.f44573a = c85666f;
            this.f44574b = str;
            this.f44575c = xx1Var;
            this.f44576d = interfaceC53434f1;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() throws JSONException {
            C8950x.m35685q(this.f44573a, this.f44574b, this.f44575c.toString(), String.valueOf(C8950x.m35676h(this.f44576d)), "totalTimeOnScreen");
        }
    }

    /* renamed from: e */
    public static final void m35673e(final String str, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(107977607);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(107977607, i15, -1, "com.eg.checkout.presentation.CheckoutLoaderContent (CheckoutLoaderDialog.kt:97)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-2015586062);
            if (str != null) {
                C18400a1.m45686b(str, AbstractC52077e.g.f208213b, C3519q2.m15206a(companion, "CheckoutLoaderHeading"), null, false, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0, interfaceC3048aMo12172C, (AbstractC52077e.g.f208222k << 3) | 384, 184);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18400a1.m45686b(C71330i.m223057b(C8904R.string.checkout_loader_paragraph_text, interfaceC3048aMo12172C, 0), AbstractC52077e.s.f208330b, C3519q2.m15206a(companion, "CheckoutLoaderParagraph"), null, true, null, null, C33519j.INSTANCE.m99525a(), interfaceC3048aMo12172C, (AbstractC52077e.s.f208339k << 3) | 24960, 104);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.checkout.presentation.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8950x.m35674f(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m35674f(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m35673e(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m35675g(String str, @NotNull final String checkoutSessionId, @NotNull final xx1 lineOfBusinessDomain, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        String str2;
        int i16;
        Object aVar;
        int i17;
        final String str3;
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusinessDomain, "lineOfBusinessDomain");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(570413062);
        int i18 = i15 & 1;
        if (i18 != 0) {
            i16 = i14 | 6;
            str2 = str;
        } else if ((i14 & 6) == 0) {
            str2 = str;
            i16 = (interfaceC3048aMo12172C.mo12268t(str2) ? 4 : 2) | i14;
        } else {
            str2 = str;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(checkoutSessionId) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(lineOfBusinessDomain) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str2;
        } else {
            String str4 = i18 != 0 ? null : str2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(570413062, i16, -1, "com.eg.checkout.presentation.CheckoutLoaderDialog (CheckoutLoaderDialog.kt:39)");
            }
            final C85666f c85666f = (C85666f) interfaceC3048aMo12172C.mo12231e(C85668h.m269101f());
            interfaceC3048aMo12172C.mo12271u(-799160211);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-799157866);
            int i19 = i16 & 112;
            int i24 = i16 & 896;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c85666f) | (i19 == 32) | (i24 == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                i17 = i24;
                aVar = new a(c85666f, checkoutSessionId, lineOfBusinessDomain, interfaceC53434f1, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
            } else {
                aVar = objMo12199O2;
                i17 = i24;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) aVar, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(-799141965);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.eg.checkout.presentation.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C8950x.m35678j();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21020d.m61607a(false, (Function0) objMo12199O3, interfaceC3048aMo12172C, 48, 1);
            String str5 = str4;
            int i25 = i17;
            C87005e.m273033a(new AbstractC7990d.c(false, C76975c.m241308e(-498556037, true, new b(str4), interfaceC3048aMo12172C, 54), 1, null), C3519q2.m15206a(Modifier.INSTANCE, "CheckoutLoader"), false, EnumC7989c.f41016f, null, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 3504, 16);
            interfaceC3048aMo12172C.mo12271u(-799113070);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c85666f) | (i19 == 32) | (i25 == 256);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: com.eg.checkout.presentation.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8950x.m35679k(c85666f, checkoutSessionId, lineOfBusinessDomain, interfaceC53434f1, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(unit, (Function1) objMo12199O4, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            str3 = str5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.checkout.presentation.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8950x.m35680l(str3, checkoutSessionId, lineOfBusinessDomain, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final int m35676h(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: i */
    public static final void m35677i(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: j */
    public static final Unit m35678j() {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final InterfaceC53418c0 m35679k(C85666f c85666f, String str, xx1 xx1Var, InterfaceC53434f1 interfaceC53434f1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new c(c85666f, str, xx1Var, interfaceC53434f1);
    }

    /* renamed from: l */
    public static final Unit m35680l(String str, String str2, xx1 xx1Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m35675g(str, str2, xx1Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m35685q(C85666f c85666f, String str, String str2, String str3, String str4) throws JSONException {
        c85666f.m269094d(Log.Level.INFO, new CheckoutLoggingEvent.ViewDataMonitor(true, false, str, str2, "CheckoutLoaderDialog", str4, str3));
    }
}
