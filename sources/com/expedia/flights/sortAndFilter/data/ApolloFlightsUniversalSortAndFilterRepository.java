package com.expedia.flights.sortAndFilter.data;

import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.sortAndFilter.domain.FlightsUniversalSortAndFilterRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import la.C43325c;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ApolloFlightsUniversalSortAndFilterRepository.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J^\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\bH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/flights/sortAndFilter/data/ApolloFlightsUniversalSortAndFilterRepository;", "Lcom/expedia/flights/sortAndFilter/domain/FlightsUniversalSortAndFilterRepository;", "Lla/c;", "apolloClient", "<init>", "(Lla/c;)V", "Lmd0/u40;", "context", "", "Lmd0/j51;", "journeyCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/ge3;", "shoppingSearchCriteria", "", "pageHeaderValue", "Lmd0/o91;", "flightsSearchContextInput", "Lmd0/qd1;", "travelerDetails", "Lzj/cb;", "getUniversalSortAndFilter", "(Lmd0/u40;Ljava/util/List;Lmd0/db3;Lmd0/ge3;Ljava/lang/String;Lmd0/o91;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryName", "queryState", "", "shouldLogNetworkCall", "Lna/f;", "getRequestHeadersForUSF", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/List;", "Lla/c;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ApolloFlightsUniversalSortAndFilterRepository implements FlightsUniversalSortAndFilterRepository {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    /* compiled from: ApolloFlightsUniversalSortAndFilterRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.flights.sortAndFilter.data.ApolloFlightsUniversalSortAndFilterRepository", m123675f = "ApolloFlightsUniversalSortAndFilterRepository.kt", m123676l = {58}, m123677m = "getUniversalSortAndFilter")
    /* renamed from: com.expedia.flights.sortAndFilter.data.ApolloFlightsUniversalSortAndFilterRepository$getUniversalSortAndFilter$1 */
    public static final class C151771 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C151771(Continuation<? super C151771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ApolloFlightsUniversalSortAndFilterRepository.this.getUniversalSortAndFilter(null, null, null, null, null, null, null, this);
        }
    }

    public ApolloFlightsUniversalSortAndFilterRepository(@NotNull C43325c apolloClient) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        this.apolloClient = apolloClient;
    }

    @NotNull
    public final List<HttpHeader> getRequestHeadersForUSF(String queryName, String queryState, @NotNull String pageHeaderValue, boolean shouldLogNetworkCall) throws JSONException {
        Intrinsics.checkNotNullParameter(pageHeaderValue, "pageHeaderValue");
        List<HttpHeader> listM123533t = C41063f.m123533t(new HttpHeader(Constants.SERVICE_HEADER_NAME, "flights"), new HttpHeader("x-page-id", pageHeaderValue));
        if (shouldLogNetworkCall) {
            String strG0 = StringsKt.m130283G0(pageHeaderValue, FlightsConstants.FLIGHTS_SEARCH_CALL_PAGE_SITE_HEADER_VALUE_SUFFIX);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("requestQueryName", queryName);
            jSONObject.put("requestQueryState", queryState);
            jSONObject.put("pageName", strG0);
            Unit unit = Unit.f159932a;
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            listM123533t.add(new HttpHeader("X-EXTRAS", string));
        }
        return listM123533t;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.expedia.flights.sortAndFilter.domain.FlightsUniversalSortAndFilterRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getUniversalSortAndFilter(@org.jetbrains.annotations.NotNull md0.ContextInput r17, @org.jetbrains.annotations.NotNull java.util.List<md0.FlightsJourneyCriteriaInput> r18, md0.ShoppingContextInput r19, md0.ShoppingSearchCriteriaInput r20, @org.jetbrains.annotations.NotNull java.lang.String r21, md0.FlightsSearchContextInput r22, java.util.List<md0.FlightsTravelerDetailsInput> r23, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p813zj.ShoppingSortAndFilters> r24) {
        /*
            r16 = this;
            r0 = r16
            r1 = r24
            boolean r2 = r1 instanceof com.expedia.flights.sortAndFilter.data.ApolloFlightsUniversalSortAndFilterRepository.C151771
            if (r2 == 0) goto L17
            r2 = r1
            com.expedia.flights.sortAndFilter.data.ApolloFlightsUniversalSortAndFilterRepository$getUniversalSortAndFilter$1 r2 = (com.expedia.flights.sortAndFilter.data.ApolloFlightsUniversalSortAndFilterRepository.C151771) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.expedia.flights.sortAndFilter.data.ApolloFlightsUniversalSortAndFilterRepository$getUniversalSortAndFilter$1 r2 = new com.expedia.flights.sortAndFilter.data.ApolloFlightsUniversalSortAndFilterRepository$getUniversalSortAndFilter$1
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = du3.C23268a.m68194g()
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L35
            if (r4 != r5) goto L2d
            kotlin.ResultKt.m122984b(r1)
            goto L8a
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L35:
            kotlin.ResultKt.m122984b(r1)
            gs.a r6 = new gs.a
            ma.w0$b r1 = ma.AbstractC46506w0.INSTANCE
            r4 = r19
            ma.w0 r9 = r1.m146519c(r4)
            r4 = r20
            ma.w0 r10 = r1.m146519c(r4)
            r4 = r22
            ma.w0 r12 = r1.m146519c(r4)
            r4 = r23
            ma.w0 r13 = r1.m146519c(r4)
            r14 = 16
            r15 = 0
            r11 = 0
            r7 = r17
            r8 = r18
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            java.lang.String r1 = r6.name()
            md0.i91 r4 = md0.i91.f192828g
            java.lang.String r4 = r4.getRawValue()
            r7 = r21
            java.util.List r1 = r0.getRequestHeadersForUSF(r1, r4, r7, r5)
            la.c r0 = r0.apolloClient
            la.a r0 = r0.m136657x(r6)
            la.a r0 = r0.m136640i(r1)
            sa.j r1 = sa.EnumC68109j.f272421g
            java.lang.Object r0 = sa.C68114o.m213793f(r0, r1)
            la.a r0 = (la.C43323a) r0
            r2.label = r5
            java.lang.Object r1 = r0.m136638g(r2)
            if (r1 != r3) goto L8a
            return r3
        L8a:
            ma.e r1 = (ma.C46469e) r1
            D extends ma.u0$a r0 = r1.data
            gs.a$b r0 = (gs.AndroidFlightsUniversalSortAndFilterResultQuery.Data) r0
            if (r0 == 0) goto La3
            gs.a$c r0 = r0.getFlightsSearch()
            if (r0 == 0) goto La3
            gs.a$d r0 = r0.getUniversalSortAndFilterResult()
            if (r0 == 0) goto La3
            zj.cb r0 = r0.getShoppingSortAndFilters()
            return r0
        La3:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.sortAndFilter.data.ApolloFlightsUniversalSortAndFilterRepository.getUniversalSortAndFilter(md0.u40, java.util.List, md0.db3, md0.ge3, java.lang.String, md0.o91, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
