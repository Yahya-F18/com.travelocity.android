package com.expedia.bookings.universallogin;

import bw.IdentityUserAuthenticatorsListQuery;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalLoginSMSOTPRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/UniversalLoginSMSOTPRemoteDataSource;", "", "Lcom/expedia/bookings/universallogin/IdentityUserAuthenticatorsListQueryParams;", Navigation.CAR_SEARCH_PARAMS, "Lma/e;", "Lbw/l$b;", "performIdentityUserAuthenticatorsListQuery", "(Lcom/expedia/bookings/universallogin/IdentityUserAuthenticatorsListQueryParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface UniversalLoginSMSOTPRemoteDataSource {
    Object performIdentityUserAuthenticatorsListQuery(@NotNull IdentityUserAuthenticatorsListQueryParams identityUserAuthenticatorsListQueryParams, @NotNull Continuation<? super C46469e<IdentityUserAuthenticatorsListQuery.Data>> continuation);
}
