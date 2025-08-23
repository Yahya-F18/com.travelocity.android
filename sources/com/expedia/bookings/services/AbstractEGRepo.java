package com.expedia.bookings.services;

import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ReqResponseLog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import ma.Error;
import ma.InterfaceC46502u0;
import ma.InterfaceC46502u0.a;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;

/* compiled from: EGRepo.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u0002*\u0004\b\u0002\u0010\u00042\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u000f\u0010\rJ\u001f\u0010\u0013\u001a\u0004\u0018\u00018\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011H$¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00112\u0006\u0010\n\u001a\u00028\u0000H¤@¢\u0006\u0004\b\u0015\u0010\rJ\u0019\u0010\u0016\u001a\u0004\u0018\u00018\u00022\u0006\u0010\n\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00192\u0006\u0010\n\u001a\u00028\u00002\b\u0010\u0018\u001a\u0004\u0018\u00018\u0002H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u00192\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\"\u001a\u00020!2\n\u0010 \u001a\u00060\u001ej\u0002`\u001f2\u0006\u0010\n\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020!2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010$\u001a\u00028\u0002H\u0014¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0014¢\u0006\u0004\b'\u0010\u0017J\u0017\u0010)\u001a\u00020\u00192\u0006\u0010\n\u001a\u00028\u0000H\u0014¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/services/AbstractEGRepo;", "P", "Lma/u0$a;", "R", "T", "Lcom/expedia/bookings/services/EGRepo;", "Lxv3/k0;", "dispatcher", "<init>", "(Lxv3/k0;)V", Navigation.CAR_SEARCH_PARAMS, "Lkotlin/Result;", "fetchAndParse-gIAlu-s", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchAndParse", "loadData-gIAlu-s", "loadData", "Lma/e;", ReqResponseLog.KEY_RESPONSE, "parseResponse", "(Lma/e;)Ljava/lang/Object;", "fetch", "loadOfflineData", "(Ljava/lang/Object;)Ljava/lang/Object;", "cachedData", "", "shouldFetch", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "isError", "(Lma/e;)Z", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "", "onError", "(Ljava/lang/Exception;Ljava/lang/Object;)V", "data", "save", "(Ljava/lang/Object;Ljava/lang/Object;)V", "handleNullResult-IoAF18A", "handleNullResult", "allowNullResult", "(Ljava/lang/Object;)Z", "Lxv3/k0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class AbstractEGRepo<P, R extends InterfaceC46502u0.a, T> implements EGRepo<P, T> {

    @NotNull
    private final AbstractC84087k0 dispatcher;

    public AbstractEGRepo(@NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.dispatcher = dispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: fetchAndParse-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m279908fetchAndParsegIAlus(P r5, kotlin.coroutines.Continuation<? super kotlin.Result<? extends T>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.services.AbstractEGRepo$fetchAndParse$1
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.services.AbstractEGRepo$fetchAndParse$1 r0 = (com.expedia.bookings.services.AbstractEGRepo$fetchAndParse$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.services.AbstractEGRepo$fetchAndParse$1 r0 = new com.expedia.bookings.services.AbstractEGRepo$fetchAndParse$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$1
            java.lang.Object r4 = r0.L$0
            com.expedia.bookings.services.AbstractEGRepo r4 = (com.expedia.bookings.services.AbstractEGRepo) r4
            kotlin.ResultKt.m122984b(r6)     // Catch: java.lang.Exception -> L2f
            goto L49
        L2f:
            r6 = move-exception
            goto L78
        L31:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L39:
            kotlin.ResultKt.m122984b(r6)
            r0.L$0 = r4     // Catch: java.lang.Exception -> L2f
            r0.L$1 = r5     // Catch: java.lang.Exception -> L2f
            r0.label = r3     // Catch: java.lang.Exception -> L2f
            java.lang.Object r6 = r4.fetch(r5, r0)     // Catch: java.lang.Exception -> L2f
            if (r6 != r1) goto L49
            return r1
        L49:
            ma.e r6 = (ma.C46469e) r6     // Catch: java.lang.Exception -> L2f
            boolean r0 = r4.isError(r6)     // Catch: java.lang.Exception -> L2f
            if (r0 == 0) goto L65
            java.util.List<ma.h0> r6 = r6.errors     // Catch: java.lang.Exception -> L2f
            java.io.IOException r6 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)     // Catch: java.lang.Exception -> L2f
            r4.onError(r6, r5)     // Catch: java.lang.Exception -> L2f
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE     // Catch: java.lang.Exception -> L2f
            java.lang.Object r6 = kotlin.ResultKt.m122983a(r6)     // Catch: java.lang.Exception -> L2f
            java.lang.Object r4 = kotlin.Result.m122974b(r6)     // Catch: java.lang.Exception -> L2f
            return r4
        L65:
            java.lang.Object r6 = r4.parseResponse(r6)     // Catch: java.lang.Exception -> L2f
            if (r6 != 0) goto L70
            java.lang.Object r4 = r4.m279910handleNullResultIoAF18A(r5)     // Catch: java.lang.Exception -> L2f
            return r4
        L70:
            r4.save(r5, r6)     // Catch: java.lang.Exception -> L2f
            java.lang.Object r4 = kotlin.Result.m122974b(r6)     // Catch: java.lang.Exception -> L2f
            return r4
        L78:
            r4.onError(r6, r5)
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE
            java.lang.Object r4 = kotlin.ResultKt.m122983a(r6)
            java.lang.Object r4 = kotlin.Result.m122974b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.AbstractEGRepo.m279908fetchAndParsegIAlus(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: loadData-gIAlu-s$suspendImpl, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ <P, R extends ma.InterfaceC46502u0.a, T> java.lang.Object m279909loadDatagIAlus$suspendImpl(com.expedia.bookings.services.AbstractEGRepo<P, R, T> r5, P r6, kotlin.coroutines.Continuation<? super kotlin.Result<? extends T>> r7) {
        /*
            boolean r0 = r7 instanceof com.expedia.bookings.services.AbstractEGRepo$loadData$1
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.bookings.services.AbstractEGRepo$loadData$1 r0 = (com.expedia.bookings.services.AbstractEGRepo$loadData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.services.AbstractEGRepo$loadData$1 r0 = new com.expedia.bookings.services.AbstractEGRepo$loadData$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r7)
            goto L45
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.m122984b(r7)
            xv3.k0 r7 = r5.dispatcher
            com.expedia.bookings.services.AbstractEGRepo$loadData$2 r2 = new com.expedia.bookings.services.AbstractEGRepo$loadData$2
            r4 = 0
            r2.<init>(r5, r6, r4)
            r0.label = r3
            java.lang.Object r7 = xv3.C84078i.m264606g(r7, r2, r0)
            if (r7 != r1) goto L45
            return r1
        L45:
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r5 = r7.getValue()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.AbstractEGRepo.m279909loadDatagIAlus$suspendImpl(com.expedia.bookings.services.AbstractEGRepo, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean allowNullResult(P params) {
        return false;
    }

    public abstract Object fetch(P p14, @NotNull Continuation<? super C46469e<R>> continuation);

    @NotNull
    /* renamed from: handleNullResult-IoAF18A, reason: not valid java name */
    public Object m279910handleNullResultIoAF18A(P params) {
        Result.Companion companion = Result.INSTANCE;
        return Result.m122974b(ResultKt.m122983a(new Exception("Null data returned")));
    }

    public boolean isError(@NotNull C46469e<R> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        List<Error> list = response.errors;
        return (list == null || list.isEmpty() || response.data != 0) ? false : true;
    }

    @Override // com.expedia.bookings.services.EGRepo
    /* renamed from: loadData-gIAlu-s, reason: not valid java name */
    public Object mo279911loadDatagIAlus(P p14, @NotNull Continuation<? super Result<? extends T>> continuation) {
        return m279909loadDatagIAlus$suspendImpl(this, p14, continuation);
    }

    public T loadOfflineData(P params) {
        return null;
    }

    public void onError(@NotNull Exception e14, P params) {
        Intrinsics.checkNotNullParameter(e14, "e");
    }

    public abstract T parseResponse(@NotNull C46469e<R> response);

    public boolean shouldFetch(P params, T cachedData) {
        return true;
    }

    public void save(P params, T data) {
    }
}
