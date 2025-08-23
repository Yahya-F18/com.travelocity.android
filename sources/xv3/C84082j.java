package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Builders.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aS\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012'\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0007\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"T", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/Function2;", "Lxv3/o0;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/BuildersKt")
@SourceDebugExtension
/* renamed from: xv3.j */
/* loaded from: classes11.dex */
public final /* synthetic */ class C84082j {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> T m264620a(@org.jetbrains.annotations.NotNull kotlin.coroutines.CoroutineContext r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super xv3.InterfaceC84103o0, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r5) throws java.lang.InterruptedException {
        /*
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            kotlin.coroutines.ContinuationInterceptor$Key r1 = kotlin.coroutines.ContinuationInterceptor.INSTANCE
            kotlin.coroutines.CoroutineContext$Element r1 = r4.get(r1)
            kotlin.coroutines.ContinuationInterceptor r1 = (kotlin.coroutines.ContinuationInterceptor) r1
            if (r1 != 0) goto L1f
            xv3.y2 r1 = xv3.C84145y2.f346831a
            xv3.k1 r1 = r1.m264769b()
            xv3.u1 r2 = xv3.C84128u1.f346822d
            kotlin.coroutines.CoroutineContext r4 = r4.plus(r1)
            kotlin.coroutines.CoroutineContext r4 = xv3.C84079i0.m264617k(r2, r4)
            goto L42
        L1f:
            boolean r2 = r1 instanceof xv3.AbstractC84088k1
            r3 = 0
            if (r2 == 0) goto L27
            xv3.k1 r1 = (xv3.AbstractC84088k1) r1
            goto L28
        L27:
            r1 = r3
        L28:
            if (r1 == 0) goto L36
            boolean r2 = r1.m264642e1()
            if (r2 == 0) goto L31
            r3 = r1
        L31:
            if (r3 != 0) goto L34
            goto L36
        L34:
            r1 = r3
            goto L3c
        L36:
            xv3.y2 r1 = xv3.C84145y2.f346831a
            xv3.k1 r1 = r1.m264768a()
        L3c:
            xv3.u1 r2 = xv3.C84128u1.f346822d
            kotlin.coroutines.CoroutineContext r4 = xv3.C84079i0.m264617k(r2, r4)
        L42:
            xv3.g r2 = new xv3.g
            r2.<init>(r4, r0, r1)
            xv3.q0 r4 = xv3.EnumC84111q0.f346803d
            r2.m264414a1(r4, r2, r5)
            java.lang.Object r4 = r2.m264521b1()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: xv3.C84082j.m264620a(kotlin.coroutines.CoroutineContext, kotlin.jvm.functions.Function2):java.lang.Object");
    }

    /* renamed from: b */
    public static /* synthetic */ Object m264621b(CoroutineContext coroutineContext, Function2 function2, int i14, Object obj) throws InterruptedException {
        if ((i14 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f160155d;
        }
        return C84078i.m264604e(coroutineContext, function2);
    }
}
