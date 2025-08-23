package com.expedia.bookings.services;

import aw3.InterfaceC5604i;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import fw3.C28469j;
import fw3.C28472m;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import la.C43323a;
import ma.C46469e;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;
import ut3.C76443a;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;

/* compiled from: Rx3ApolloProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/services/Rx3ApolloProvider;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "<init>", "()V", "Lma/u0$a;", "T", "Lla/a;", "call", "Lws3/q;", "Lma/e;", UrlParamsAndKeys.originKey, "(Lla/a;)Lws3/q;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class Rx3ApolloProvider implements Rx3ApolloSource {
    @Override // com.expedia.bookings.services.Rx3ApolloSource
    @NotNull
    public <T extends InterfaceC46502u0.a> AbstractC80849q<C46469e<T>> from(@NotNull C43323a<T> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        InterfaceC5604i<C46469e<D>> interfaceC5604iM136642k = call.m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        AbstractC80849q<C46469e<T>> abstractC80849qM255809t = C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255809t();
        Intrinsics.checkNotNullExpressionValue(abstractC80849qM255809t, "toObservable(...)");
        return abstractC80849qM255809t;
    }
}
