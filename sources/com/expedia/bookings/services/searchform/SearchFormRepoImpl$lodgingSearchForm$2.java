package com.expedia.bookings.services.searchform;

import com.expedia.bookings.data.sdui.search.SDUISearchForm;
import com.expedia.bookings.extensions.ApolloExtensionsKt;
import du3.C23268a;
import ge.EgdsErrorSummary;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import ma.C46469e;
import mg.LodgingSearchForm;
import wf.SearchFormQuery;
import xv3.InterfaceC84103o0;

/* compiled from: SearchFormRepo.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "Lkotlin/Result;", "Lcom/expedia/bookings/data/sdui/search/SDUISearchForm;", "<anonymous>", "(Lxv3/o0;)Lkotlin/Result;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.services.searchform.SearchFormRepoImpl$lodgingSearchForm$2", m123675f = "SearchFormRepo.kt", m123676l = {24}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class SearchFormRepoImpl$lodgingSearchForm$2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Result<? extends SDUISearchForm>>, Object> {
    int label;
    final /* synthetic */ SearchFormRepoImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFormRepoImpl$lodgingSearchForm$2(SearchFormRepoImpl searchFormRepoImpl, Continuation<? super SearchFormRepoImpl$lodgingSearchForm$2> continuation) {
        super(2, continuation);
        this.this$0 = searchFormRepoImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchFormRepoImpl$lodgingSearchForm$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM122974b;
        SearchFormQuery.SearchForm searchForm;
        SearchFormQuery.Lodging lodging;
        SearchFormQuery.ErrorSummary errorSummary;
        SearchFormQuery.SearchForm searchForm2;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        try {
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                SearchFormRemoteDataSource searchFormRemoteDataSource = this.this$0.remoteDataSource;
                this.label = 1;
                obj = searchFormRemoteDataSource.lodgingSearchForm(this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C46469e c46469e = (C46469e) obj;
            SearchFormQuery.Data data = (SearchFormQuery.Data) c46469e.data;
            EgdsErrorSummary egdsErrorSummary = null;
            SearchFormQuery.Lodging lodging2 = (data == null || (searchForm2 = data.getSearchForm()) == null) ? null : searchForm2.getLodging();
            LodgingSearchForm lodgingSearchForm = lodging2 != null ? lodging2.getLodgingSearchForm() : null;
            SearchFormQuery.Data data2 = (SearchFormQuery.Data) c46469e.data;
            if (data2 != null && (searchForm = data2.getSearchForm()) != null && (lodging = searchForm.getLodging()) != null && (errorSummary = lodging.getErrorSummary()) != null) {
                egdsErrorSummary = errorSummary.getEgdsErrorSummary();
            }
            if (lodgingSearchForm != null) {
                Result.Companion companion = Result.INSTANCE;
                objM122974b = Result.m122974b(this.this$0.searchFormFactory.createSearchForm(lodging2.getEgdsSearchForm(), lodgingSearchForm, egdsErrorSummary));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                objM122974b = Result.m122974b(ResultKt.m122983a(ApolloExtensionsKt.toIOException(c46469e.errors)));
            }
        } catch (Exception e14) {
            Result.Companion companion3 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(e14));
        }
        return Result.m122973a(objM122974b);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Result<? extends SDUISearchForm>> continuation) {
        return ((SearchFormRepoImpl$lodgingSearchForm$2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
