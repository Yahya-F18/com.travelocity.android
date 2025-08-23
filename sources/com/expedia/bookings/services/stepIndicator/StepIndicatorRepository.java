package com.expedia.bookings.services.stepIndicator;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.shared.FlightsConstants;
import e30.AndroidMultiItemStepIndicatorQuery;
import kotlin.Metadata;
import kotlin.Pair;
import ma.AbstractC46506w0;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: StepIndicatorRepository.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J}\u0010\u0010\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r0\f0\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "", "", FlightsConstants.LEG_NUMBER, "", "pageHeader", "Lma/w0;", "jcid", "multiItemSessionId", "multiItemPriceToken", UrlParamsAndKeys.obidParam, "Lws3/q;", "Lkotlin/Pair;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/e;", "Le30/a$e;", "stepIndicator", "(ILjava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)Lws3/q;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface StepIndicatorRepository {

    /* compiled from: StepIndicatorRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AbstractC80849q stepIndicator$default(StepIndicatorRepository stepIndicatorRepository, int i14, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stepIndicator");
            }
            if ((i15 & 4) != 0) {
                abstractC46506w0 = AbstractC46506w0.INSTANCE.m146517a();
            }
            AbstractC46506w0 abstractC46506w05 = abstractC46506w0;
            if ((i15 & 8) != 0) {
                abstractC46506w02 = AbstractC46506w0.INSTANCE.m146517a();
            }
            AbstractC46506w0 abstractC46506w06 = abstractC46506w02;
            if ((i15 & 16) != 0) {
                abstractC46506w03 = AbstractC46506w0.INSTANCE.m146517a();
            }
            AbstractC46506w0 abstractC46506w07 = abstractC46506w03;
            if ((i15 & 32) != 0) {
                abstractC46506w04 = AbstractC46506w0.INSTANCE.m146517a();
            }
            return stepIndicatorRepository.stepIndicator(i14, str, abstractC46506w05, abstractC46506w06, abstractC46506w07, abstractC46506w04);
        }
    }

    @NotNull
    AbstractC80849q<Pair<Integer, EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>>> stepIndicator(int legNumber, @NotNull String pageHeader, @NotNull AbstractC46506w0<String> jcid, @NotNull AbstractC46506w0<String> multiItemSessionId, @NotNull AbstractC46506w0<String> multiItemPriceToken, @NotNull AbstractC46506w0<String> originalBookingId);
}
