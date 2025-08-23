package com.expedia.flights.flightsInfoSite.domain;

import aw3.InterfaceC5604i;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteLoadingData;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteQueryInputProvider;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteRepository;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteToolbarData;
import com.expedia.flights.shared.ToolbarData;
import com.google.android.gms.maps.model.PinConfig;
import h42.C31354d;
import h42.FlightsInfoSiteErrorModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46469e;
import md0.mc1;
import org.jetbrains.annotations.NotNull;
import p649up.FlightsInfoSiteLoadingQuery;
import p818zp.FlightInfoSiteErrorFragment;
import xv3.AbstractC84087k0;

/* compiled from: FlightsInfoSiteUseCase.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0097@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/domain/FlightsInfoSiteUseCase;", "Lcom/expedia/flights/flightsInfoSite/domain/UseCase;", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInputProvider;", "Law3/i;", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteLoadingData;", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteRepository;", "flightsInfoSiteRepository", "Lxv3/k0;", "dispatcher", "<init>", "(Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteRepository;Lxv3/k0;)V", "Lma/e;", "Lup/a$b;", "apolloResponse", "Lcom/expedia/flights/shared/ToolbarData;", "toolbarData", "mapFISData", "(Lma/e;Lcom/expedia/flights/shared/ToolbarData;)Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteLoadingData;", "input", "doWork", "(Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInputProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteRepository;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsInfoSiteUseCase extends UseCase<FlightsInfoSiteQueryInputProvider, InterfaceC5604i<? extends FlightsInfoSiteLoadingData>> {
    public static final int $stable = 8;

    @NotNull
    private final FlightsInfoSiteRepository flightsInfoSiteRepository;

    /* compiled from: FlightsInfoSiteUseCase.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteUseCase", m123675f = "FlightsInfoSiteUseCase.kt", m123676l = {PinConfig.BITMAP_WIDTH_DP}, m123677m = "doWork")
    /* renamed from: com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteUseCase$doWork$1 */
    public static final class C144811 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C144811(Continuation<? super C144811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlightsInfoSiteUseCase.this.doWork2((FlightsInfoSiteQueryInputProvider) null, (Continuation<? super InterfaceC5604i<FlightsInfoSiteLoadingData>>) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsInfoSiteUseCase(@NotNull FlightsInfoSiteRepository flightsInfoSiteRepository, @NotNull AbstractC84087k0 dispatcher) {
        super(dispatcher);
        Intrinsics.checkNotNullParameter(flightsInfoSiteRepository, "flightsInfoSiteRepository");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.flightsInfoSiteRepository = flightsInfoSiteRepository;
    }

    private final FlightsInfoSiteLoadingData mapFISData(C46469e<FlightsInfoSiteLoadingQuery.Data> apolloResponse, ToolbarData toolbarData) throws DataNotPresentException {
        ArrayList arrayList;
        FlightInfoSiteErrorFragment flightInfoSiteErrorFragment;
        List<FlightsInfoSiteLoadingQuery.Step> listM238336a;
        FlightsInfoSiteLoadingQuery.Data data = (FlightsInfoSiteLoadingQuery.Data) apolloResponse.data;
        if (data == null) {
            throw DataNotPresentException.INSTANCE;
        }
        FlightsInfoSiteLoadingQuery.FlightsStepperToolbarTitles flightsStepperToolbarTitles = data.getFlightsDetail().getOnFlightsInformationResponse().getFlightsStepperToolbarTitles();
        FlightsInfoSiteErrorModel flightsInfoSiteErrorModelM93419b = null;
        if (flightsStepperToolbarTitles == null || (listM238336a = flightsStepperToolbarTitles.m238336a()) == null) {
            arrayList = null;
        } else {
            List<FlightsInfoSiteLoadingQuery.Step> list = listM238336a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (FlightsInfoSiteLoadingQuery.Step step : list) {
                String title = step.getTitle();
                mc1 step2 = step.getStep();
                String subtitle = toolbarData != null ? toolbarData.getSubtitle() : null;
                if (subtitle == null) {
                    subtitle = "";
                }
                arrayList.add(new FlightsInfoSiteToolbarData(title, subtitle, step2));
            }
        }
        String journeyContinuationId = data.getFlightsDetail().getOnFlightsInformationResponse().getFlightsClientMetadata().getSelectedJourneyMetadata().getJourneyContinuationId();
        String str = journeyContinuationId != null ? journeyContinuationId : "";
        FlightsInfoSiteLoadingQuery.ServerErrorMessaging serverErrorMessaging = data.getFlightsDetail().getOnFlightsInformationResponse().getServerErrorMessaging();
        if (serverErrorMessaging != null && (flightInfoSiteErrorFragment = serverErrorMessaging.getFlightInfoSiteErrorFragment()) != null) {
            flightsInfoSiteErrorModelM93419b = C31354d.m93419b(flightInfoSiteErrorFragment);
        }
        return new FlightsInfoSiteLoadingData(arrayList, str, flightsInfoSiteErrorModelM93419b);
    }

    @Override // com.expedia.flights.flightsInfoSite.domain.UseCase
    public /* bridge */ /* synthetic */ Object doWork(FlightsInfoSiteQueryInputProvider flightsInfoSiteQueryInputProvider, Continuation<? super InterfaceC5604i<? extends FlightsInfoSiteLoadingData>> continuation) {
        return doWork2(flightsInfoSiteQueryInputProvider, (Continuation<? super InterfaceC5604i<FlightsInfoSiteLoadingData>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: doWork, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doWork2(@org.jetbrains.annotations.NotNull com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteQueryInputProvider r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteLoadingData>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteUseCase.C144811
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteUseCase$doWork$1 r0 = (com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteUseCase.C144811) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteUseCase$doWork$1 r0 = new com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteUseCase$doWork$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r4 = r0.L$1
            com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteUseCase r4 = (com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteUseCase) r4
            java.lang.Object r5 = r0.L$0
            com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteQueryInputProvider r5 = (com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteQueryInputProvider) r5
            kotlin.ResultKt.m122984b(r6)
            goto L4b
        L31:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L39:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteRepository r6 = r4.flightsInfoSiteRepository
            r0.L$0 = r5
            r0.L$1 = r4
            r0.label = r3
            java.lang.Object r6 = r6.fetchLoadingData(r5, r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            ma.e r6 = (ma.C46469e) r6
            com.expedia.flights.shared.ToolbarData r5 = r5.getToolbarData()
            com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteLoadingData r4 = r4.mapFISData(r6, r5)
            aw3.i r4 = aw3.C5608k.m25661L(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteUseCase.doWork2(com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteQueryInputProvider, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
