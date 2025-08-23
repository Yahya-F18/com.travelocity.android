package com.expedia.flights.flightsInfoSite.domain;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import md0.mc1;
import org.jetbrains.annotations.NotNull;
import p649up.FlightsInfoSiteMessagingCardQuery;

/* compiled from: FlightsInfoSiteMessagingCardUseCase.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lup/b$f;", "", "Lmd0/mc1;", "toPrefetchData", "(Lup/b$f;)Ljava/util/List;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsInfoSiteMessagingCardUseCaseKt {
    @NotNull
    public static final List<mc1> toPrefetchData(@NotNull FlightsInfoSiteMessagingCardQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        FlightsInfoSiteMessagingCardQuery.UiComponentsMetadata uiComponentsMetadata = data.getFlightsDetail().getOnFlightsInformationResponse().getFlightsClientMetadata().getUiComponentsMetadata();
        List<mc1> listM238384a = uiComponentsMetadata != null ? uiComponentsMetadata.m238384a() : null;
        return listM238384a == null ? C41063f.m123527n() : listM238384a;
    }
}
