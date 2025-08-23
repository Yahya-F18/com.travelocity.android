package aw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Collection.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0004\u001a6\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a:\u0010\t\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u0010\b*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00028\u0001H\u0086@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"T", "Law3/i;", "", "destination", "", "b", "(Law3/i;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "C", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Law3/i;Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/flow/FlowKt")
/* renamed from: aw3.o */
/* loaded from: classes11.dex */
public final /* synthetic */ class C5616o {

    /* compiled from: Collection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__CollectionKt", m123675f = "Collection.kt", m123676l = {22}, m123677m = "toCollection")
    /* renamed from: aw3.o$a */
    public static final class a<T, C extends Collection<? super T>> extends ContinuationImpl {

        /* renamed from: d */
        public Object f29855d;

        /* renamed from: e */
        public /* synthetic */ Object f29856e;

        /* renamed from: f */
        public int f29857f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f29856e = obj;
            this.f29857f |= Integer.MIN_VALUE;
            return C5608k.m25691h0(null, null, this);
        }
    }

    /* compiled from: Collection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aw3.o$b */
    public static final class b<T> implements InterfaceC5606j {

        /* renamed from: d */
        /* JADX INFO: Incorrect field signature: TC; */
        public final /* synthetic */ Collection f29858d;

        /* JADX WARN: Incorrect types in method signature: (TC;)V */
        public b(Collection collection) {
            this.f29858d = collection;
        }

        @Override // aw3.InterfaceC5606j
        public final Object emit(T t14, Continuation<? super Unit> continuation) {
            this.f29858d.add(t14);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T, C extends java.util.Collection<? super T>> java.lang.Object m25742a(@org.jetbrains.annotations.NotNull aw3.InterfaceC5604i<? extends T> r4, @org.jetbrains.annotations.NotNull C r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r6) {
        /*
            boolean r0 = r6 instanceof aw3.C5616o.a
            if (r0 == 0) goto L13
            r0 = r6
            aw3.o$a r0 = (aw3.C5616o.a) r0
            int r1 = r0.f29857f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f29857f = r1
            goto L18
        L13:
            aw3.o$a r0 = new aw3.o$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f29856e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f29857f
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f29855d
            java.util.Collection r4 = (java.util.Collection) r4
            kotlin.ResultKt.m122984b(r6)
            return r4
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r6)
            aw3.o$b r6 = new aw3.o$b
            r6.<init>(r5)
            r0.f29855d = r5
            r0.f29857f = r3
            java.lang.Object r4 = r4.collect(r6, r0)
            if (r4 != r1) goto L48
            return r1
        L48:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: aw3.C5616o.m25742a(aw3.i, java.util.Collection, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public static final <T> Object m25743b(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull List<T> list, @NotNull Continuation<? super List<? extends T>> continuation) {
        return C5608k.m25691h0(interfaceC5604i, list, continuation);
    }

    /* renamed from: c */
    public static /* synthetic */ Object m25744c(InterfaceC5604i interfaceC5604i, List list, Continuation continuation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = new ArrayList();
        }
        return C5608k.m25693i0(interfaceC5604i, list, continuation);
    }
}
