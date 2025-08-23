package xn1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18432h;
import du3.C23268a;
import java.util.Locale;
import ke.UiBanner;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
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
import kotlin.jvm.internal.SourceDebugExtension;
import md0.m82;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p740xh.NewMessageModuleData;
import qr1.C62963h;
import vq1.C78226i;
import wb3.EnumC79141d;
import wn1.EnumC80088q;
import wn1.NewMessageModuleSpacing;
import wn1.NewMessageModuleTrackingData;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: MessagingCard.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¯\u0001\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u00072\u001a\u0010\u0011\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u00102\u001c\u0010\u0014\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u009f\u0001\u0010!\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u001c\u0010\u0014\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00072\u001c\u0010 \u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lxh/j0$a;", GrowthMobileProviderImpl.MESSAGE, "Lkotlin/Function0;", "", "onCardClick", "Lkotlin/Function1;", "", "linkAction", "Lwn1/o;", "spacing", "", "isErrorBanner", "Lwn1/p;", "tracking", "Lkotlin/Function2;", "onButtonClick", "Lkotlin/coroutines/Continuation;", "", "scrollToContainerModule", "Lmd0/m82;", "mmLocation", "g", "(Landroidx/compose/ui/Modifier;Lxh/j0$a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lwn1/o;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lmd0/m82;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/focus/y;", "focusRequester", "Landroidx/compose/foundation/relocation/b;", "bringIntoViewRequester", "errorTracking", "Lxv3/o0;", "coroutineScope", "scrollToErrorMsgInModule", "d", "(Lxh/j0$a;Lwn1/o;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/focus/y;Landroidx/compose/foundation/relocation/b;Lkotlin/jvm/functions/Function1;ZLxv3/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lmd0/m82;Landroidx/compose/runtime/a;II)V", "theme", "Lwb3/d;", "i", "(Ljava/lang/String;)Lwb3/d;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xn1.g */
/* loaded from: classes18.dex */
public final class C83447g {

    /* compiled from: MessagingCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.MessagingCardKt$MessageUiBanner$2$1", m123675f = "MessagingCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xn1.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f344054d;

        /* renamed from: e */
        public final /* synthetic */ boolean f344055e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f344056f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Continuation<? super Boolean>, Object> f344057g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Continuation<? super Unit>, Object> f344058h;

        /* compiled from: MessagingCard.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.MessagingCardKt$MessageUiBanner$2$1$1", m123675f = "MessagingCard.kt", m123676l = {169, 171}, m123677m = "invokeSuspend")
        /* renamed from: xn1.g$a$a, reason: collision with other inner class name */
        public static final class C90310a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f344059d;

            /* renamed from: e */
            public final /* synthetic */ Function1<Continuation<? super Boolean>, Object> f344060e;

            /* renamed from: f */
            public final /* synthetic */ Function1<Continuation<? super Unit>, Object> f344061f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C90310a(Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Function1<? super Continuation<? super Unit>, ? extends Object> function12, Continuation<? super C90310a> continuation) {
                super(2, continuation);
                this.f344060e = function1;
                this.f344061f = function12;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90310a(this.f344060e, this.f344061f, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
            
                if (r5.invoke(r4) == r0) goto L17;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r4.f344059d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.m122984b(r5)
                    goto L3f
                L12:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L1a:
                    kotlin.ResultKt.m122984b(r5)
                    goto L2c
                L1e:
                    kotlin.ResultKt.m122984b(r5)
                    kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> r5 = r4.f344060e
                    r4.f344059d = r3
                    java.lang.Object r5 = r5.invoke(r4)
                    if (r5 != r0) goto L2c
                    goto L3e
                L2c:
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    boolean r5 = r5.booleanValue()
                    if (r5 != 0) goto L3f
                    kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r5 = r4.f344061f
                    r4.f344059d = r2
                    java.lang.Object r4 = r5.invoke(r4)
                    if (r4 != r0) goto L3f
                L3e:
                    return r0
                L3f:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: xn1.C83447g.a.C90310a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C90310a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z14, InterfaceC84103o0 interfaceC84103o0, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Function1<? super Continuation<? super Unit>, ? extends Object> function12, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f344055e = z14;
            this.f344056f = interfaceC84103o0;
            this.f344057g = function1;
            this.f344058h = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f344055e, this.f344056f, this.f344057g, this.f344058h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f344054d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f344055e) {
                C84086k.m264625d(this.f344056f, null, null, new C90310a(this.f344057g, this.f344058h, null), 3, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MessagingCard.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.MessagingCardKt$MessagingCard$scrollToErrorMsgInModule$1$1", m123675f = "MessagingCard.kt", m123676l = {Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE}, m123677m = "invokeSuspend")
    /* renamed from: xn1.g$b */
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f344062d;

        /* renamed from: e */
        public final /* synthetic */ float f344063e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2306b f344064f;

        /* renamed from: g */
        public final /* synthetic */ C3143y f344065g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14, InterfaceC2306b interfaceC2306b, C3143y c3143y, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f344063e = f14;
            this.f344064f = interfaceC2306b;
            this.f344065g = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new b(this.f344063e, this.f344064f, this.f344065g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f344062d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C21063i c21063i = new C21063i(0.0f, 0.0f, 0.0f, this.f344063e * 1.5f);
                InterfaceC2306b interfaceC2306b = this.f344064f;
                this.f344062d = 1;
                if (interfaceC2306b.mo8647a(c21063i, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f344065g.m13095g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: d */
    public static final void m263042d(@NotNull final NewMessageModuleData.CheckoutMessage message, @NotNull final NewMessageModuleSpacing spacing, @NotNull final Modifier modifier, @NotNull final C3143y focusRequester, @NotNull final InterfaceC2306b bringIntoViewRequester, @NotNull final Function1<? super NewMessageModuleTrackingData, Unit> errorTracking, final boolean z14, @NotNull final InterfaceC84103o0 coroutineScope, @NotNull final Function1<? super Continuation<? super Boolean>, ? extends Object> scrollToContainerModule, @NotNull final Function1<? super Continuation<? super Unit>, ? extends Object> scrollToErrorMsgInModule, @NotNull final m82 mmLocation, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        int i17;
        EnumC79141d enumC79141dM263047i;
        String theme;
        Modifier modifier2;
        String str;
        int i18;
        Integer numM195972m;
        InterfaceC3048a interfaceC3048a2;
        UiBanner.Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(spacing, "spacing");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(focusRequester, "focusRequester");
        Intrinsics.checkNotNullParameter(bringIntoViewRequester, "bringIntoViewRequester");
        Intrinsics.checkNotNullParameter(errorTracking, "errorTracking");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(scrollToContainerModule, "scrollToContainerModule");
        Intrinsics.checkNotNullParameter(scrollToErrorMsgInModule, "scrollToErrorMsgInModule");
        Intrinsics.checkNotNullParameter(mmLocation, "mmLocation");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1722462502);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(message) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(spacing) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(focusRequester) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(bringIntoViewRequester) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(errorTracking) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(coroutineScope) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(scrollToContainerModule) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(scrollToErrorMsgInModule) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12268t(mmLocation) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i16 & 306783379) == 306783378 && (i17 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1722462502, i16, i17, "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.MessageUiBanner (MessagingCard.kt:135)");
            }
            interfaceC3048aMo12172C.mo12271u(-505662459);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = message.getCheckoutMessages().getComponentNative().getUiBanner();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            UiBanner uiBanner = (UiBanner) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            int i19 = i17;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            int i24 = i16;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C2049t1.m7612a(C2043r1.m7574i(companion2, spacing.getTopSpacing()), interfaceC3048aMo12172C, 0);
            String theme2 = uiBanner != null ? uiBanner.getTheme() : null;
            interfaceC3048aMo12172C.mo12271u(1831647137);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(theme2);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                if (uiBanner == null || (theme = uiBanner.getTheme()) == null || (enumC79141dM263047i = m263047i(theme)) == null) {
                    enumC79141dM263047i = EnumC79141d.f325972e;
                }
                objMo12199O2 = enumC79141dM263047i;
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final EnumC79141d enumC79141d = (EnumC79141d) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8650b = C2308d.m8650b(C3144z.m13102a(C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "MessageModuleUiBanner"), focusRequester), bringIntoViewRequester);
            interfaceC3048aMo12172C.mo12271u(1831661700);
            boolean zMo12268t2 = ((i24 & 458752) == 131072) | interfaceC3048aMo12172C.mo12268t(enumC79141d) | ((i19 & 14) == 4);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: xn1.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83447g.m263043e(enumC79141d, errorTracking, mmLocation);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(modifierM8650b, "NEW_MESSAGE_MODULE_", false, false, (Function0) objMo12199O3, 6, null);
            String heading = uiBanner != null ? uiBanner.getHeading() : null;
            String heading2 = (heading == null || heading.length() == 0) ? null : uiBanner.getHeading();
            String message2 = uiBanner != null ? uiBanner.getMessage() : null;
            String message3 = (message2 == null || message2.length() == 0) ? null : uiBanner.getMessage();
            String token = (uiBanner == null || (icon = uiBanner.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
            interfaceC3048aMo12172C.mo12271u(1831682847);
            if (token == null) {
                modifier2 = modifierM245677h;
                str = heading2;
                numM195972m = null;
                i18 = 0;
            } else {
                modifier2 = modifierM245677h;
                str = heading2;
                i18 = 0;
                numM195972m = C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18432h.m45947j(modifier2, null, str, message3, numM195972m, null, enumC79141d, interfaceC3048aMo12172C, 0, 34);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2049t1.m7612a(C2043r1.m7574i(companion2, spacing.getBottomSpacing()), interfaceC3048a2, i18);
            interfaceC3048a2.mo12244l();
            Boolean boolValueOf = Boolean.valueOf(z14);
            interfaceC3048a2.mo12271u(-505616807);
            int i25 = (interfaceC3048a2.mo12203Q(coroutineScope) ? 1 : 0) | ((i24 & 3670016) == 1048576 ? 1 : i18) | (interfaceC3048a2.mo12203Q(scrollToContainerModule) ? 1 : 0) | (interfaceC3048a2.mo12203Q(scrollToErrorMsgInModule) ? 1 : 0);
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (i25 != 0 || objMo12199O4 == companion.m12453a()) {
                a aVar = new a(z14, coroutineScope, scrollToContainerModule, scrollToErrorMsgInModule, null);
                interfaceC3048a2.mo12187I(aVar);
                objMo12199O4 = aVar;
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O4, interfaceC3048a2, (i24 >> 18) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83447g.m263044f(message, spacing, modifier, focusRequester, bringIntoViewRequester, errorTracking, z14, coroutineScope, scrollToContainerModule, scrollToErrorMsgInModule, mmLocation, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m263043e(EnumC79141d enumC79141d, Function1 function1, m82 m82Var) {
        if (enumC79141d == EnumC79141d.f325973f) {
            function1.invoke(new NewMessageModuleTrackingData(EnumC80088q.f330879d, null, m82Var.name(), null, null, null, null, 122, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m263044f(NewMessageModuleData.CheckoutMessage checkoutMessage, NewMessageModuleSpacing newMessageModuleSpacing, Modifier modifier, C3143y c3143y, InterfaceC2306b interfaceC2306b, Function1 function1, boolean z14, InterfaceC84103o0 interfaceC84103o0, Function1 function12, Function1 function13, m82 m82Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263042d(checkoutMessage, newMessageModuleSpacing, modifier, c3143y, interfaceC2306b, function1, z14, interfaceC84103o0, function12, function13, m82Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0130  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263045g(androidx.compose.p019ui.Modifier r19, @org.jetbrains.annotations.NotNull final p740xh.NewMessageModuleData.CheckoutMessage r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r22, @org.jetbrains.annotations.NotNull final wn1.NewMessageModuleSpacing r23, final boolean r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super wn1.NewMessageModuleTrackingData, kotlin.Unit> r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.Boolean, kotlin.Unit> r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r27, @org.jetbrains.annotations.NotNull final md0.m82 r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 957
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xn1.C83447g.m263045g(androidx.compose.ui.Modifier, xh.j0$a, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, wn1.o, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, md0.m82, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m263046h(Modifier modifier, NewMessageModuleData.CheckoutMessage checkoutMessage, Function0 function0, Function1 function1, NewMessageModuleSpacing newMessageModuleSpacing, boolean z14, Function1 function12, Function2 function2, Function1 function13, m82 m82Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263045g(modifier, checkoutMessage, function0, function1, newMessageModuleSpacing, z14, function12, function2, function13, m82Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final EnumC79141d m263047i(String str) {
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return Intrinsics.m123810e(upperCase, "ERROR") ? EnumC79141d.f325973f : EnumC79141d.f325972e;
    }
}
