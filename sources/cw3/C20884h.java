package cw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84088k1;
import xv3.C84145y2;

/* compiled from: DispatchedContinuation.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\t\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\"\u0014\u0010\u000f\u001a\u00020\u000b8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u0010"}, m122960d2 = {"T", "Lkotlin/coroutines/Continuation;", "Lkotlin/Result;", "result", "", "b", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V", "Lcw3/g;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcw3/g;)Z", "Lcw3/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcw3/c0;", "UNDEFINED", "REUSABLE_CLAIMED", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw3.h */
/* loaded from: classes11.dex */
public final class C20884h {

    /* renamed from: a */
    @NotNull
    public static final C20875c0 f71953a = new C20875c0("UNDEFINED");

    /* renamed from: b */
    @JvmField
    @NotNull
    public static final C20875c0 f71954b = new C20875c0("REUSABLE_CLAIMED");

    /* JADX WARN: Removed duplicated region for block: B:27:0x008e A[Catch: all -> 0x0067, DONT_GENERATE, TryCatch #0 {all -> 0x0067, blocks: (B:11:0x003e, B:13:0x004c, B:15:0x0052, B:28:0x0091, B:18:0x0069, B:20:0x0079, B:25:0x0088, B:27:0x008e, B:33:0x009e, B:36:0x00a7, B:35:0x00a4, B:23:0x007f), top: B:45:0x003e, inners: #1 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void m61077b(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r6, @org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            boolean r0 = r6 instanceof cw3.C20882g
            if (r0 == 0) goto Lb2
            cw3.g r6 = (cw3.C20882g) r6
            java.lang.Object r0 = xv3.C84054d0.m264462b(r7)
            xv3.k0 r1 = r6.dispatcher
            kotlin.coroutines.CoroutineContext r2 = r6.getContext()
            boolean r1 = r1.mo61167w0(r2)
            r2 = 1
            if (r1 == 0) goto L26
            r6._state = r0
            r6.resumeMode = r2
            xv3.k0 r7 = r6.dispatcher
            kotlin.coroutines.CoroutineContext r0 = r6.getContext()
            r7.mo15152q0(r0, r6)
            goto Lac
        L26:
            xv3.y2 r1 = xv3.C84145y2.f346831a
            xv3.k1 r1 = r1.m264769b()
            boolean r3 = r1.m264638Z0()
            if (r3 == 0) goto L3b
            r6._state = r0
            r6.resumeMode = r2
            r1.m264635L0(r6)
            goto Lac
        L3b:
            r1.m264637V0(r2)
            kotlin.coroutines.CoroutineContext r3 = r6.getContext()     // Catch: java.lang.Throwable -> L67
            xv3.b2$b r4 = xv3.InterfaceC84046b2.INSTANCE     // Catch: java.lang.Throwable -> L67
            kotlin.coroutines.CoroutineContext$Element r3 = r3.get(r4)     // Catch: java.lang.Throwable -> L67
            xv3.b2 r3 = (xv3.InterfaceC84046b2) r3     // Catch: java.lang.Throwable -> L67
            if (r3 == 0) goto L69
            boolean r4 = r3.mo264413a()     // Catch: java.lang.Throwable -> L67
            if (r4 != 0) goto L69
            java.util.concurrent.CancellationException r7 = r3.mo264432Z()     // Catch: java.lang.Throwable -> L67
            r6.mo264427b(r0, r7)     // Catch: java.lang.Throwable -> L67
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L67
            java.lang.Object r7 = kotlin.ResultKt.m122983a(r7)     // Catch: java.lang.Throwable -> L67
            java.lang.Object r7 = kotlin.Result.m122974b(r7)     // Catch: java.lang.Throwable -> L67
            r6.resumeWith(r7)     // Catch: java.lang.Throwable -> L67
            goto L91
        L67:
            r7 = move-exception
            goto La8
        L69:
            kotlin.coroutines.Continuation<T> r0 = r6.continuation     // Catch: java.lang.Throwable -> L67
            java.lang.Object r3 = r6.countOrElement     // Catch: java.lang.Throwable -> L67
            kotlin.coroutines.CoroutineContext r4 = r0.getContext()     // Catch: java.lang.Throwable -> L67
            java.lang.Object r3 = cw3.C20889j0.m61099i(r4, r3)     // Catch: java.lang.Throwable -> L67
            cw3.c0 r5 = cw3.C20889j0.f71964a     // Catch: java.lang.Throwable -> L67
            if (r3 == r5) goto L7e
            xv3.d3 r0 = xv3.C84079i0.m264619m(r0, r4, r3)     // Catch: java.lang.Throwable -> L67
            goto L7f
        L7e:
            r0 = 0
        L7f:
            kotlin.coroutines.Continuation<T> r5 = r6.continuation     // Catch: java.lang.Throwable -> L9b
            r5.resumeWith(r7)     // Catch: java.lang.Throwable -> L9b
            kotlin.Unit r7 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L9b
            if (r0 == 0) goto L8e
            boolean r7 = r0.m264480b1()     // Catch: java.lang.Throwable -> L67
            if (r7 == 0) goto L91
        L8e:
            cw3.C20889j0.m61096f(r4, r3)     // Catch: java.lang.Throwable -> L67
        L91:
            boolean r7 = r1.m264641d1()     // Catch: java.lang.Throwable -> L67
            if (r7 != 0) goto L91
        L97:
            r1.m264633E0(r2)
            goto Lac
        L9b:
            r7 = move-exception
            if (r0 == 0) goto La4
            boolean r0 = r0.m264480b1()     // Catch: java.lang.Throwable -> L67
            if (r0 == 0) goto La7
        La4:
            cw3.C20889j0.m61096f(r4, r3)     // Catch: java.lang.Throwable -> L67
        La7:
            throw r7     // Catch: java.lang.Throwable -> L67
        La8:
            r6.m264430g(r7)     // Catch: java.lang.Throwable -> Lad
            goto L97
        Lac:
            return
        Lad:
            r6 = move-exception
            r1.m264633E0(r2)
            throw r6
        Lb2:
            r6.resumeWith(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cw3.C20884h.m61077b(kotlin.coroutines.Continuation, java.lang.Object):void");
    }

    /* renamed from: c */
    public static final boolean m61078c(@NotNull C20882g<? super Unit> c20882g) {
        Unit unit = Unit.f159932a;
        AbstractC84088k1 abstractC84088k1M264769b = C84145y2.f346831a.m264769b();
        if (abstractC84088k1M264769b.m264639b1()) {
            return false;
        }
        if (abstractC84088k1M264769b.m264638Z0()) {
            c20882g._state = unit;
            c20882g.resumeMode = 1;
            abstractC84088k1M264769b.m264635L0(c20882g);
            return true;
        }
        abstractC84088k1M264769b.m264637V0(true);
        try {
            c20882g.run();
            do {
            } while (abstractC84088k1M264769b.m264641d1());
        } finally {
            try {
                return false;
            } finally {
            }
        }
        return false;
    }
}
