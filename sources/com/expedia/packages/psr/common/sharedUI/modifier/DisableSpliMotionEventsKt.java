package com.expedia.packages.psr.common.sharedUI.modifier;

import androidx.compose.p019ui.Modifier;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p421m1.C45869m0;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;

/* compiled from: DisableSpliMotionEvents.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u001a\u0012\u0010\u0004\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¨\u0006\u0005"}, m122960d2 = {"gesturesDisabled", "Landroidx/compose/ui/Modifier;", "disabled", "", "visible", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class DisableSpliMotionEventsKt {

    /* compiled from: DisableSpliMotionEvents.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.common.sharedUI.modifier.DisableSpliMotionEventsKt$gesturesDisabled$1", m123675f = "DisableSpliMotionEvents.kt", m123676l = {19}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.common.sharedUI.modifier.DisableSpliMotionEventsKt$gesturesDisabled$1 */
    public static final class C166031 extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: DisableSpliMotionEvents.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.packages.psr.common.sharedUI.modifier.DisableSpliMotionEventsKt$gesturesDisabled$1$1", m123675f = "DisableSpliMotionEvents.kt", m123676l = {22}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: com.expedia.packages.psr.common.sharedUI.modifier.DisableSpliMotionEventsKt$gesturesDisabled$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;

            public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            /* JADX WARN: Removed duplicated region for block: B:11:0x002f A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0042 A[LOOP:0: B:13:0x003c->B:15:0x0042, LOOP_END] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002d -> B:12:0x0030). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r4.label
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r1 = r4.L$0
                    m1.c r1 = (p421m1.InterfaceC45848c) r1
                    kotlin.ResultKt.m122984b(r5)
                    goto L30
                L13:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L1b:
                    kotlin.ResultKt.m122984b(r5)
                    java.lang.Object r5 = r4.L$0
                    m1.c r5 = (p421m1.InterfaceC45848c) r5
                    r1 = r5
                L23:
                    m1.o r5 = p421m1.EnumC45872o.Initial
                    r4.L$0 = r1
                    r4.label = r2
                    java.lang.Object r5 = r1.mo144396b0(r5, r4)
                    if (r5 != r0) goto L30
                    return r0
                L30:
                    m1.m r5 = (p421m1.C45868m) r5
                    java.util.List r5 = r5.m144477c()
                    java.lang.Iterable r5 = (java.lang.Iterable) r5
                    java.util.Iterator r5 = r5.iterator()
                L3c:
                    boolean r3 = r5.hasNext()
                    if (r3 == 0) goto L23
                    java.lang.Object r3 = r5.next()
                    m1.x r3 = (p421m1.PointerInputChange) r3
                    r3.m144570a()
                    goto L3c
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.psr.common.sharedUI.modifier.DisableSpliMotionEventsKt.C166031.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C166031(Continuation<? super C166031> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C166031 c166031 = new C166031(continuation);
            c166031.L$0 = obj;
            return c166031;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.L$0;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
                this.label = 1;
                if (interfaceC45853e0.mo6756F0(anonymousClass1, this) == objM68194g) {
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
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((C166031) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    public static final Modifier gesturesDisabled(@NotNull Modifier modifier, boolean z14) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return z14 ? C45869m0.m144485d(modifier, Unit.f159932a, new C166031(null)) : modifier;
    }

    public static /* synthetic */ Modifier gesturesDisabled$default(Modifier modifier, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        return gesturesDisabled(modifier, z14);
    }

    @NotNull
    public static final Modifier visible(@NotNull Modifier modifier, boolean z14) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return z14 ? modifier : modifier.then(Invisible.INSTANCE);
    }
}
