package com.expedia.p125lx.infosite.reviews.services;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.utils.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import la.C43323a;
import la.C43325c;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.ActivitySelectedValueInput;
import md0.ContextInput;
import md0.PaginationInput;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import p431mf.AndroidActivityDetailsActivityReviewsQuery;
import sa.C68114o;
import sa.EnumC68109j;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import zs3.InterfaceC88525o;

/* compiled from: LXReviewsNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J=\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00180\u00172\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\r¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/lx/infosite/reviews/services/LXReviewsNetworkDataSource;", "", "Lla/c;", "apolloClient", "Lws3/y;", "observeOn", "subscribeOn", "Lmd0/u40;", "contextInput", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "<init>", "(Lla/c;Lws3/y;Lws3/y;Lmd0/u40;Lcom/expedia/bookings/services/Rx3ApolloSource;)V", "", "Lna/f;", "getRequestHeaders", "()Ljava/util/List;", "", "activityId", "Lmd0/fm2;", "paginationInput", "Lmd0/u4;", "filters", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lmf/b$h;", "fetchReviews", "(Ljava/lang/String;Lmd0/fm2;Ljava/util/List;)Lws3/q;", "Lla/c;", "Lws3/y;", "Lmd0/u40;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXReviewsNetworkDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final ContextInput contextInput;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final Rx3ApolloSource rx3ApolloSource;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public LXReviewsNetworkDataSource(@NotNull C43325c apolloClient, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn, @NotNull ContextInput contextInput, @NotNull Rx3ApolloSource rx3ApolloSource) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        this.apolloClient = apolloClient;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.contextInput = contextInput;
        this.rx3ApolloSource = rx3ApolloSource;
    }

    private final List<HttpHeader> getRequestHeaders() {
        return C41062e.m123518e(new HttpHeader("x-page-id", Constants.PAGE_SITE_LX_INFO_HEADER_VALUE));
    }

    @NotNull
    public final AbstractC80849q<EGResult<AndroidActivityDetailsActivityReviewsQuery.Data>> fetchReviews(@NotNull String activityId, PaginationInput paginationInput, List<ActivitySelectedValueInput> filters) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        ContextInput contextInput = this.contextInput;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC80849q<EGResult<AndroidActivityDetailsActivityReviewsQuery.Data>> abstractC80849qOnErrorReturn = this.rx3ApolloSource.from(((C43323a) C68114o.m213793f(this.apolloClient.m136657x(new AndroidActivityDetailsActivityReviewsQuery(contextInput, activityId, companion.m146519c(paginationInput), companion.m146519c(filters))), EnumC68109j.f272421g)).m136640i(getRequestHeaders())).subscribeOn(this.subscribeOn).observeOn(this.observeOn).map(new InterfaceC88525o() { // from class: com.expedia.lx.infosite.reviews.services.LXReviewsNetworkDataSource.fetchReviews.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<AndroidActivityDetailsActivityReviewsQuery.Data> apply(C46469e<AndroidActivityDetailsActivityReviewsQuery.Data> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                D d14 = response.data;
                return d14 != 0 ? new EGResult.Success(d14) : new EGResult.Error(null, new Throwable("Null data received"));
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.lx.infosite.reviews.services.LXReviewsNetworkDataSource.fetchReviews.2
            @Override // zs3.InterfaceC88525o
            public final EGResult<AndroidActivityDetailsActivityReviewsQuery.Data> apply(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new EGResult.Error(null, error);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qOnErrorReturn, "onErrorReturn(...)");
        return abstractC80849qOnErrorReturn;
    }
}
