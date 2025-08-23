package com.expedia.bookings.services.searchform;

import com.expedia.bookings.data.sdui.search.factory.SDUILodgingSearchFormFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;

/* compiled from: SearchFormRepo.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/services/searchform/SearchFormRepoImpl;", "Lcom/expedia/bookings/services/searchform/SearchFormRepo;", "Lcom/expedia/bookings/services/searchform/SearchFormRemoteDataSource;", "remoteDataSource", "Lcom/expedia/bookings/data/sdui/search/factory/SDUILodgingSearchFormFactory;", "searchFormFactory", "Lxv3/k0;", "dispatcher", "<init>", "(Lcom/expedia/bookings/services/searchform/SearchFormRemoteDataSource;Lcom/expedia/bookings/data/sdui/search/factory/SDUILodgingSearchFormFactory;Lxv3/k0;)V", "Lkotlin/Result;", "Lcom/expedia/bookings/data/sdui/search/SDUISearchForm;", "lodgingSearchForm-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lodgingSearchForm", "Lcom/expedia/bookings/services/searchform/SearchFormRemoteDataSource;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUILodgingSearchFormFactory;", "Lxv3/k0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SearchFormRepoImpl implements SearchFormRepo {

    @NotNull
    private final AbstractC84087k0 dispatcher;

    @NotNull
    private final SearchFormRemoteDataSource remoteDataSource;

    @NotNull
    private final SDUILodgingSearchFormFactory searchFormFactory;

    public SearchFormRepoImpl(@NotNull SearchFormRemoteDataSource remoteDataSource, @NotNull SDUILodgingSearchFormFactory searchFormFactory, @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(searchFormFactory, "searchFormFactory");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.remoteDataSource = remoteDataSource;
        this.searchFormFactory = searchFormFactory;
        this.dispatcher = dispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.services.searchform.SearchFormRepo
    /* renamed from: lodgingSearchForm-IoAF18A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo279915lodgingSearchFormIoAF18A(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<? extends com.expedia.bookings.data.sdui.search.SDUISearchForm>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.services.searchform.SearchFormRepoImpl$lodgingSearchForm$1
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.services.searchform.SearchFormRepoImpl$lodgingSearchForm$1 r0 = (com.expedia.bookings.services.searchform.SearchFormRepoImpl$lodgingSearchForm$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.services.searchform.SearchFormRepoImpl$lodgingSearchForm$1 r0 = new com.expedia.bookings.services.searchform.SearchFormRepoImpl$lodgingSearchForm$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r6)
            goto L45
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.m122984b(r6)
            xv3.k0 r6 = r5.dispatcher
            com.expedia.bookings.services.searchform.SearchFormRepoImpl$lodgingSearchForm$2 r2 = new com.expedia.bookings.services.searchform.SearchFormRepoImpl$lodgingSearchForm$2
            r4 = 0
            r2.<init>(r5, r4)
            r0.label = r3
            java.lang.Object r6 = xv3.C84078i.m264606g(r6, r2, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r5 = r6.getValue()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.searchform.SearchFormRepoImpl.mo279915lodgingSearchFormIoAF18A(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
