package aw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.BuilderInference;
import kotlin.C7166j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Zip.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u0087\u0001\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032F\u0010\f\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0089\u0001\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032F\u0010\f\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005¢\u0006\u0004\b\u0010\u0010\u000e\u001a\u0087\u0001\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00030\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0011\"\u0004\b\u0003\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00020\u000320\b\u0001\u0010\f\u001a*\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0013¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u009f\u0001\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00040\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0011\"\u0004\b\u0003\u0010\u0016\"\u0004\b\u0004\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00020\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00030\u000324\u0010\f\u001a0\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00040\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0018¢\u0006\u0004\b\u0019\u0010\u001a\u001a¹\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00050\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0011\"\u0004\b\u0003\u0010\u0016\"\u0004\b\u0004\u0010\u001b\"\u0004\b\u0005\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00020\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00030\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00040\u00032:\u0010\f\u001a6\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00050\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001d¢\u0006\u0004\b\t\u0010\u001e\u001a#\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010!0 \"\u0004\b\u0000\u0010\u001fH\u0002¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"T1", "T2", "R", "Law3/i;", CancelUrlParams.flow, "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lkotlin/coroutines/Continuation;", "", "transform", PhoneLaunchActivity.TAG, "(Law3/i;Law3/i;Lkotlin/jvm/functions/Function3;)Law3/i;", "flow2", "e", "T3", "flow3", "Lkotlin/Function4;", "d", "(Law3/i;Law3/i;Law3/i;Lkotlin/jvm/functions/Function4;)Law3/i;", "T4", "flow4", "Lkotlin/Function5;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Law3/i;Law3/i;Law3/i;Law3/i;Lkotlin/jvm/functions/Function5;)Law3/i;", "T5", "flow5", "Lkotlin/Function6;", "(Law3/i;Law3/i;Law3/i;Law3/i;Law3/i;Lkotlin/jvm/functions/Function6;)Law3/i;", "T", "Lkotlin/Function0;", "", "g", "()Lkotlin/jvm/functions/Function0;", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension
/* renamed from: aw3.c0 */
/* loaded from: classes11.dex */
public final /* synthetic */ class C5593c0 {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.c0$a */
    public static final class a<R> implements InterfaceC5604i<R> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i[] f29756d;

        /* renamed from: e */
        public final /* synthetic */ Function4 f29757e;

        /* compiled from: Zip.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"R", "T", "Law3/j;", "", "it", "", "<anonymous>", "(Law3/j;Lkotlin/Array;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$2", m123675f = "Zip.kt", m123676l = {259, 258}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: aw3.c0$a$a, reason: collision with other inner class name */
        public static final class C89295a extends SuspendLambda implements Function3<InterfaceC5606j<? super R>, Object[], Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f29758d;

            /* renamed from: e */
            public /* synthetic */ Object f29759e;

            /* renamed from: f */
            public /* synthetic */ Object f29760f;

            /* renamed from: g */
            public final /* synthetic */ Function4 f29761g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89295a(Continuation continuation, Function4 function4) {
                super(3, continuation);
                this.f29761g = function4;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(InterfaceC5606j<? super R> interfaceC5606j, Object[] objArr, Continuation<? super Unit> continuation) {
                C89295a c89295a = new C89295a(continuation, this.f29761g);
                c89295a.f29759e = interfaceC5606j;
                c89295a.f29760f = objArr;
                return c89295a.invokeSuspend(Unit.f159932a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0053, code lost:
            
                if (r1.emit(r8, r7) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r7.f29758d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L22
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.m122984b(r8)
                    goto L56
                L12:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L1a:
                    java.lang.Object r1 = r7.f29759e
                    aw3.j r1 = (aw3.InterfaceC5606j) r1
                    kotlin.ResultKt.m122984b(r8)
                    goto L4a
                L22:
                    kotlin.ResultKt.m122984b(r8)
                    java.lang.Object r8 = r7.f29759e
                    r1 = r8
                    aw3.j r1 = (aw3.InterfaceC5606j) r1
                    java.lang.Object r8 = r7.f29760f
                    java.lang.Object[] r8 = (java.lang.Object[]) r8
                    kotlin.jvm.functions.Function4 r4 = r7.f29761g
                    r5 = 0
                    r5 = r8[r5]
                    r6 = r8[r3]
                    r8 = r8[r2]
                    r7.f29759e = r1
                    r7.f29758d = r3
                    r3 = 6
                    kotlin.jvm.internal.InlineMarker.m123805c(r3)
                    java.lang.Object r8 = r4.invoke(r5, r6, r8, r7)
                    r3 = 7
                    kotlin.jvm.internal.InlineMarker.m123805c(r3)
                    if (r8 != r0) goto L4a
                    goto L55
                L4a:
                    r3 = 0
                    r7.f29759e = r3
                    r7.f29758d = r2
                    java.lang.Object r7 = r1.emit(r8, r7)
                    if (r7 != r0) goto L56
                L55:
                    return r0
                L56:
                    kotlin.Unit r7 = kotlin.Unit.f159932a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: aw3.C5593c0.a.C89295a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public a(InterfaceC5604i[] interfaceC5604iArr, Function4 function4) {
            this.f29756d = interfaceC5604iArr;
            this.f29757e = function4;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j interfaceC5606j, Continuation continuation) {
            Object objM30397a = C7166j.m30397a(interfaceC5606j, this.f29756d, C5593c0.m25598g(), new C89295a(null, this.f29757e), continuation);
            return objM30397a == C23268a.m68194g() ? objM30397a : Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.c0$b */
    public static final class b<R> implements InterfaceC5604i<R> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i[] f29762d;

        /* renamed from: e */
        public final /* synthetic */ Function5 f29763e;

        /* compiled from: Zip.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"R", "T", "Law3/j;", "", "it", "", "<anonymous>", "(Law3/j;Lkotlin/Array;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2$2", m123675f = "Zip.kt", m123676l = {259, 258}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: aw3.c0$b$a */
        public static final class a extends SuspendLambda implements Function3<InterfaceC5606j<? super R>, Object[], Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f29764d;

            /* renamed from: e */
            public /* synthetic */ Object f29765e;

            /* renamed from: f */
            public /* synthetic */ Object f29766f;

            /* renamed from: g */
            public final /* synthetic */ Function5 f29767g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Continuation continuation, Function5 function5) {
                super(3, continuation);
                this.f29767g = function5;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(InterfaceC5606j<? super R> interfaceC5606j, Object[] objArr, Continuation<? super Unit> continuation) {
                a aVar = new a(continuation, this.f29767g);
                aVar.f29765e = interfaceC5606j;
                aVar.f29766f = objArr;
                return aVar.invokeSuspend(Unit.f159932a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
            
                if (r1.emit(r11, r9) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r10.f29764d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L23
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.m122984b(r11)
                    goto L5b
                L12:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L1a:
                    java.lang.Object r1 = r10.f29765e
                    aw3.j r1 = (aw3.InterfaceC5606j) r1
                    kotlin.ResultKt.m122984b(r11)
                    r9 = r10
                    goto L4f
                L23:
                    kotlin.ResultKt.m122984b(r11)
                    java.lang.Object r11 = r10.f29765e
                    r1 = r11
                    aw3.j r1 = (aw3.InterfaceC5606j) r1
                    java.lang.Object r11 = r10.f29766f
                    java.lang.Object[] r11 = (java.lang.Object[]) r11
                    kotlin.jvm.functions.Function5 r4 = r10.f29767g
                    r5 = 0
                    r5 = r11[r5]
                    r6 = r11[r3]
                    r7 = r11[r2]
                    r8 = 3
                    r8 = r11[r8]
                    r10.f29765e = r1
                    r10.f29764d = r3
                    r11 = 6
                    kotlin.jvm.internal.InlineMarker.m123805c(r11)
                    r9 = r10
                    java.lang.Object r11 = r4.invoke(r5, r6, r7, r8, r9)
                    r10 = 7
                    kotlin.jvm.internal.InlineMarker.m123805c(r10)
                    if (r11 != r0) goto L4f
                    goto L5a
                L4f:
                    r10 = 0
                    r9.f29765e = r10
                    r9.f29764d = r2
                    java.lang.Object r10 = r1.emit(r11, r9)
                    if (r10 != r0) goto L5b
                L5a:
                    return r0
                L5b:
                    kotlin.Unit r10 = kotlin.Unit.f159932a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: aw3.C5593c0.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public b(InterfaceC5604i[] interfaceC5604iArr, Function5 function5) {
            this.f29762d = interfaceC5604iArr;
            this.f29763e = function5;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j interfaceC5606j, Continuation continuation) {
            Object objM30397a = C7166j.m30397a(interfaceC5606j, this.f29762d, C5593c0.m25598g(), new a(null, this.f29763e), continuation);
            return objM30397a == C23268a.m68194g() ? objM30397a : Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.c0$c */
    public static final class c<R> implements InterfaceC5604i<R> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i[] f29768d;

        /* renamed from: e */
        public final /* synthetic */ Function6 f29769e;

        /* compiled from: Zip.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"R", "T", "Law3/j;", "", "it", "", "<anonymous>", "(Law3/j;Lkotlin/Array;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2", m123675f = "Zip.kt", m123676l = {259, 258}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: aw3.c0$c$a */
        public static final class a extends SuspendLambda implements Function3<InterfaceC5606j<? super R>, Object[], Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f29770d;

            /* renamed from: e */
            public /* synthetic */ Object f29771e;

            /* renamed from: f */
            public /* synthetic */ Object f29772f;

            /* renamed from: g */
            public final /* synthetic */ Function6 f29773g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Continuation continuation, Function6 function6) {
                super(3, continuation);
                this.f29773g = function6;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(InterfaceC5606j<? super R> interfaceC5606j, Object[] objArr, Continuation<? super Unit> continuation) {
                a aVar = new a(continuation, this.f29773g);
                aVar.f29771e = interfaceC5606j;
                aVar.f29772f = objArr;
                return aVar.invokeSuspend(Unit.f159932a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x005b, code lost:
            
                if (r1.emit(r12, r10) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r11.f29770d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L23
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.m122984b(r12)
                    goto L5e
                L12:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r12)
                    throw r11
                L1a:
                    java.lang.Object r1 = r11.f29771e
                    aw3.j r1 = (aw3.InterfaceC5606j) r1
                    kotlin.ResultKt.m122984b(r12)
                    r10 = r11
                    goto L52
                L23:
                    kotlin.ResultKt.m122984b(r12)
                    java.lang.Object r12 = r11.f29771e
                    r1 = r12
                    aw3.j r1 = (aw3.InterfaceC5606j) r1
                    java.lang.Object r12 = r11.f29772f
                    java.lang.Object[] r12 = (java.lang.Object[]) r12
                    kotlin.jvm.functions.Function6 r4 = r11.f29773g
                    r5 = 0
                    r5 = r12[r5]
                    r6 = r12[r3]
                    r7 = r12[r2]
                    r8 = 3
                    r8 = r12[r8]
                    r9 = 4
                    r9 = r12[r9]
                    r11.f29771e = r1
                    r11.f29770d = r3
                    r12 = 6
                    kotlin.jvm.internal.InlineMarker.m123805c(r12)
                    r10 = r11
                    java.lang.Object r12 = r4.mo10115p(r5, r6, r7, r8, r9, r10)
                    r11 = 7
                    kotlin.jvm.internal.InlineMarker.m123805c(r11)
                    if (r12 != r0) goto L52
                    goto L5d
                L52:
                    r11 = 0
                    r10.f29771e = r11
                    r10.f29770d = r2
                    java.lang.Object r11 = r1.emit(r12, r10)
                    if (r11 != r0) goto L5e
                L5d:
                    return r0
                L5e:
                    kotlin.Unit r11 = kotlin.Unit.f159932a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: aw3.C5593c0.c.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public c(InterfaceC5604i[] interfaceC5604iArr, Function6 function6) {
            this.f29768d = interfaceC5604iArr;
            this.f29769e = function6;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j interfaceC5606j, Continuation continuation) {
            Object objM30397a = C7166j.m30397a(interfaceC5606j, this.f29768d, C5593c0.m25598g(), new a(null, this.f29769e), continuation);
            return objM30397a == C23268a.m68194g() ? objM30397a : Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"aw3/c0$d", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.c0$d */
    public static final class d<R> implements InterfaceC5604i<R> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f29774d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5604i f29775e;

        /* renamed from: f */
        public final /* synthetic */ Function3 f29776f;

        public d(InterfaceC5604i interfaceC5604i, InterfaceC5604i interfaceC5604i2, Function3 function3) {
            this.f29774d = interfaceC5604i;
            this.f29775e = interfaceC5604i2;
            this.f29776f = function3;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super R> interfaceC5606j, Continuation<? super Unit> continuation) {
            Object objM30397a = C7166j.m30397a(interfaceC5606j, new InterfaceC5604i[]{this.f29774d, this.f29775e}, C5593c0.m25598g(), new e(this.f29776f, null), continuation);
            return objM30397a == C23268a.m68194g() ? objM30397a : Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: Zip.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"R", "Law3/j;", "", "", "it", "", "<anonymous>", "(Law3/j;Lkotlin/Array;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1", m123675f = "Zip.kt", m123676l = {29, 29}, m123677m = "invokeSuspend")
    /* renamed from: aw3.c0$e */
    public static final class e<R> extends SuspendLambda implements Function3<InterfaceC5606j<? super R>, Object[], Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f29777d;

        /* renamed from: e */
        public /* synthetic */ Object f29778e;

        /* renamed from: f */
        public /* synthetic */ Object f29779f;

        /* renamed from: g */
        public final /* synthetic */ Function3<T1, T2, Continuation<? super R>, Object> f29780g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3, Continuation<? super e> continuation) {
            super(3, continuation);
            this.f29780g = function3;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super R> interfaceC5606j, Object[] objArr, Continuation<? super Unit> continuation) {
            e eVar = new e(this.f29780g, continuation);
            eVar.f29778e = interfaceC5606j;
            eVar.f29779f = objArr;
            return eVar.invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f29777d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L4c
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                java.lang.Object r1 = r6.f29778e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r7)
                goto L40
            L22:
                kotlin.ResultKt.m122984b(r7)
                java.lang.Object r7 = r6.f29778e
                r1 = r7
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                java.lang.Object r7 = r6.f29779f
                java.lang.Object[] r7 = (java.lang.Object[]) r7
                kotlin.jvm.functions.Function3<T1, T2, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r4 = r6.f29780g
                r5 = 0
                r5 = r7[r5]
                r7 = r7[r3]
                r6.f29778e = r1
                r6.f29777d = r3
                java.lang.Object r7 = r4.invoke(r5, r7, r6)
                if (r7 != r0) goto L40
                goto L4b
            L40:
                r3 = 0
                r6.f29778e = r3
                r6.f29777d = r2
                java.lang.Object r6 = r1.emit(r7, r6)
                if (r6 != r0) goto L4c
            L4b:
                return r0
            L4c:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5593c0.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: Zip.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aw3.c0$f */
    public static final class f implements Function0 {

        /* renamed from: d */
        public static final f f29781d = new f();

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final <T1, T2, T3, T4, T5, R> InterfaceC5604i<R> m25593b(@NotNull InterfaceC5604i<? extends T1> interfaceC5604i, @NotNull InterfaceC5604i<? extends T2> interfaceC5604i2, @NotNull InterfaceC5604i<? extends T3> interfaceC5604i3, @NotNull InterfaceC5604i<? extends T4> interfaceC5604i4, @NotNull InterfaceC5604i<? extends T5> interfaceC5604i5, @NotNull Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super R>, ? extends Object> function6) {
        return new c(new InterfaceC5604i[]{interfaceC5604i, interfaceC5604i2, interfaceC5604i3, interfaceC5604i4, interfaceC5604i5}, function6);
    }

    @NotNull
    /* renamed from: c */
    public static final <T1, T2, T3, T4, R> InterfaceC5604i<R> m25594c(@NotNull InterfaceC5604i<? extends T1> interfaceC5604i, @NotNull InterfaceC5604i<? extends T2> interfaceC5604i2, @NotNull InterfaceC5604i<? extends T3> interfaceC5604i3, @NotNull InterfaceC5604i<? extends T4> interfaceC5604i4, @NotNull Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super R>, ? extends Object> function5) {
        return new b(new InterfaceC5604i[]{interfaceC5604i, interfaceC5604i2, interfaceC5604i3, interfaceC5604i4}, function5);
    }

    @NotNull
    /* renamed from: d */
    public static final <T1, T2, T3, R> InterfaceC5604i<R> m25595d(@NotNull InterfaceC5604i<? extends T1> interfaceC5604i, @NotNull InterfaceC5604i<? extends T2> interfaceC5604i2, @NotNull InterfaceC5604i<? extends T3> interfaceC5604i3, @BuilderInference @NotNull Function4<? super T1, ? super T2, ? super T3, ? super Continuation<? super R>, ? extends Object> function4) {
        return new a(new InterfaceC5604i[]{interfaceC5604i, interfaceC5604i2, interfaceC5604i3}, function4);
    }

    @NotNull
    /* renamed from: e */
    public static final <T1, T2, R> InterfaceC5604i<R> m25596e(@NotNull InterfaceC5604i<? extends T1> interfaceC5604i, @NotNull InterfaceC5604i<? extends T2> interfaceC5604i2, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
        return C5608k.m25660K(interfaceC5604i, interfaceC5604i2, function3);
    }

    @JvmName
    @NotNull
    /* renamed from: f */
    public static final <T1, T2, R> InterfaceC5604i<R> m25597f(@NotNull InterfaceC5604i<? extends T1> interfaceC5604i, @NotNull InterfaceC5604i<? extends T2> interfaceC5604i2, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
        return new d(interfaceC5604i, interfaceC5604i2, function3);
    }

    /* renamed from: g */
    public static final <T> Function0<T[]> m25598g() {
        return f.f29781d;
    }
}
