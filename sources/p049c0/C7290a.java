package p049c0;

import androidx.compose.foundation.gestures.C1900a0;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;

/* compiled from: PressDownGesture.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a.\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0080@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lm1/e0;", "Lc0/b;", "onDown", "Lkotlin/Function0;", "", "onUp", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/e0;Lc0/b;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: c0.a */
/* loaded from: classes.dex */
public final class C7290a {

    /* compiled from: PressDownGesture.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2", m123675f = "PressDownGesture.kt", m123676l = {WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT, 39}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: c0.a$a */
    public static final class a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f37857d;

        /* renamed from: e */
        public int f37858e;

        /* renamed from: f */
        public /* synthetic */ Object f37859f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC7291b f37860g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f37861h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC7291b interfaceC7291b, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f37860g = interfaceC7291b;
            this.f37861h = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f37860g, this.f37861h, continuation);
            aVar.f37859f = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
        
            if (r13 != r0) goto L20;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0061 -> B:20:0x0064). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r12.f37858e
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2c
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r12.f37857d
                m1.x r1 = (p421m1.PointerInputChange) r1
                java.lang.Object r4 = r12.f37859f
                m1.c r4 = (p421m1.InterfaceC45848c) r4
                kotlin.ResultKt.m122984b(r13)
                r7 = r12
                goto L64
            L1b:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L23:
                java.lang.Object r1 = r12.f37859f
                m1.c r1 = (p421m1.InterfaceC45848c) r1
                kotlin.ResultKt.m122984b(r13)
                r7 = r12
                goto L45
            L2c:
                kotlin.ResultKt.m122984b(r13)
                java.lang.Object r13 = r12.f37859f
                r4 = r13
                m1.c r4 = (p421m1.InterfaceC45848c) r4
                r12.f37859f = r4
                r12.f37858e = r3
                r5 = 0
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r12
                java.lang.Object r13 = androidx.compose.foundation.gestures.C1934q0.m7064e(r4, r5, r6, r7, r8, r9)
                if (r13 != r0) goto L44
                goto L63
            L44:
                r1 = r4
            L45:
                m1.x r13 = (p421m1.PointerInputChange) r13
                c0.b r12 = r7.f37860g
                long r4 = r13.getPosition()
                r12.mo9719a(r4)
                kotlin.jvm.functions.Function0<kotlin.Unit> r12 = r7.f37861h
                if (r12 == 0) goto L94
                r4 = r1
                r1 = r13
            L56:
                r7.f37859f = r4
                r7.f37857d = r1
                r7.f37858e = r2
                r12 = 0
                java.lang.Object r13 = p421m1.InterfaceC45848c.m144389G0(r4, r12, r7, r3, r12)
                if (r13 != r0) goto L64
            L63:
                return r0
            L64:
                m1.m r13 = (p421m1.C45868m) r13
                java.util.List r12 = r13.m144477c()
                int r13 = r12.size()
                r5 = 0
            L6f:
                if (r5 >= r13) goto L8f
                java.lang.Object r6 = r12.get(r5)
                m1.x r6 = (p421m1.PointerInputChange) r6
                long r8 = r6.getId()
                long r10 = r1.getId()
                boolean r8 = p421m1.C45882w.m144565d(r8, r10)
                if (r8 == 0) goto L8c
                boolean r6 = r6.getPressed()
                if (r6 == 0) goto L8c
                goto L56
            L8c:
                int r5 = r5 + 1
                goto L6f
            L8f:
                kotlin.jvm.functions.Function0<kotlin.Unit> r12 = r7.f37861h
                r12.invoke()
            L94:
                kotlin.Unit r12 = kotlin.Unit.f159932a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: p049c0.C7290a.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: a */
    public static final Object m30709a(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull InterfaceC7291b interfaceC7291b, Function0<Unit> function0, @NotNull Continuation<? super Unit> continuation) {
        Object objM6816d = C1900a0.m6816d(interfaceC45853e0, new a(interfaceC7291b, function0, null), continuation);
        return objM6816d == C23268a.m68194g() ? objM6816d : Unit.f159932a;
    }
}
