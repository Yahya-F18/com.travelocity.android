package aw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.BuilderInference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import zv3.InterfaceC88761t;

/* compiled from: Builders.kt */
@Metadata(m122959d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aJ\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002/\b\u0001\u0010\u0007\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000b\"\u00028\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001aJ\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002/\b\u0001\u0010\u0007\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006¢\u0006\u0004\b\u0015\u0010\n\u001aJ\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002/\b\u0001\u0010\u0007\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006¢\u0006\u0004\b\u0016\u0010\n¨\u0006\u0017"}, m122960d2 = {"T", "Lkotlin/Function2;", "Law3/j;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Law3/i;", "d", "(Lkotlin/jvm/functions/Function2;)Law3/i;", "", "elements", PhoneLaunchActivity.TAG, "([Ljava/lang/Object;)Law3/i;", "value", "e", "(Ljava/lang/Object;)Law3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Law3/i;", "Lzv3/t;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension
/* renamed from: aw3.l */
/* loaded from: classes11.dex */
public final /* synthetic */ class C5610l {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"aw3/l$a", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.l$a */
    public static final class a<T> implements InterfaceC5604i<T> {

        /* renamed from: d */
        public final /* synthetic */ Object[] f29827d;

        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1", m123675f = "Builders.kt", m123676l = {110}, m123677m = "collect")
        /* renamed from: aw3.l$a$a, reason: collision with other inner class name */
        public static final class C89298a extends ContinuationImpl {

            /* renamed from: d */
            public /* synthetic */ Object f29828d;

            /* renamed from: e */
            public int f29829e;

            /* renamed from: g */
            public Object f29831g;

            /* renamed from: h */
            public Object f29832h;

            /* renamed from: i */
            public int f29833i;

            /* renamed from: j */
            public int f29834j;

            public C89298a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f29828d = obj;
                this.f29829e |= Integer.MIN_VALUE;
                return a.this.collect(null, this);
            }
        }

        public a(Object[] objArr) {
            this.f29827d = objArr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0060 -> B:20:0x0062). Please report as a decompilation issue!!! */
        @Override // aw3.InterfaceC5604i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object collect(aw3.InterfaceC5606j<? super T> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof aw3.C5610l.a.C89298a
                if (r0 == 0) goto L13
                r0 = r8
                aw3.l$a$a r0 = (aw3.C5610l.a.C89298a) r0
                int r1 = r0.f29829e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f29829e = r1
                goto L18
            L13:
                aw3.l$a$a r0 = new aw3.l$a$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f29828d
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f29829e
                r3 = 1
                if (r2 == 0) goto L3e
                if (r2 != r3) goto L36
                int r6 = r0.f29834j
                int r7 = r0.f29833i
                java.lang.Object r2 = r0.f29832h
                aw3.j r2 = (aw3.InterfaceC5606j) r2
                java.lang.Object r4 = r0.f29831g
                aw3.l$a r4 = (aw3.C5610l.a) r4
                kotlin.ResultKt.m122984b(r8)
                r8 = r2
                goto L62
            L36:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L3e:
                kotlin.ResultKt.m122984b(r8)
                java.lang.Object[] r8 = r6.f29827d
                int r8 = r8.length
                r2 = 0
                r5 = r7
                r7 = r6
                r6 = r8
                r8 = r5
            L49:
                if (r2 >= r6) goto L66
                java.lang.Object[] r4 = r7.f29827d
                r4 = r4[r2]
                r0.f29831g = r7
                r0.f29832h = r8
                r0.f29833i = r2
                r0.f29834j = r6
                r0.f29829e = r3
                java.lang.Object r4 = r8.emit(r4, r0)
                if (r4 != r1) goto L60
                return r1
            L60:
                r4 = r7
                r7 = r2
            L62:
                int r2 = r7 + 1
                r7 = r4
                goto L49
            L66:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5610l.a.collect(aw3.j, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"aw3/l$b", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.l$b */
    public static final class b<T> implements InterfaceC5604i<T> {

        /* renamed from: d */
        public final /* synthetic */ Object f29835d;

        public b(Object obj) {
            this.f29835d = obj;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super T> interfaceC5606j, Continuation<? super Unit> continuation) {
            Object objEmit = interfaceC5606j.emit((Object) this.f29835d, continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC5604i<T> m25721a(@BuilderInference @NotNull Function2<? super InterfaceC88761t<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new C5590b(function2, null, 0, null, 14, null);
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC5604i<T> m25722b(@BuilderInference @NotNull Function2<? super InterfaceC88761t<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new C5598f(function2, null, 0, null, 14, null);
    }

    @NotNull
    /* renamed from: c */
    public static final <T> InterfaceC5604i<T> m25723c() {
        return C5602h.f29804d;
    }

    @NotNull
    /* renamed from: d */
    public static final <T> InterfaceC5604i<T> m25724d(@BuilderInference @NotNull Function2<? super InterfaceC5606j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new C5603h0(function2);
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC5604i<T> m25725e(T t14) {
        return new b(t14);
    }

    @NotNull
    /* renamed from: f */
    public static final <T> InterfaceC5604i<T> m25726f(@NotNull T... tArr) {
        return new a(tArr);
    }
}
