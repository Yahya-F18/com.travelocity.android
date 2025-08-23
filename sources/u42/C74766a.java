package u42;

import as.FlightsIconFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g42.InterfaceC28873a;
import gq.FlightsInfoSiteProgressIndicatorQuery;
import iq.FlightStepperFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s72.C68031g;
import uz2.AbstractC76863d;
import v42.FlightInfoSiteStep;
import v42.FlightInfoSiteStepIndicator;
import v42.FlightStepperIconData;

/* compiled from: FlightInfoSiteStepperMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Lu42/a;", "Lg42/a;", "Lgq/a$b;", "Lv42/b;", "<init>", "()V", "remote", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lgq/a$b;)Lv42/b;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u42.a */
/* loaded from: classes19.dex */
public final class C74766a implements InterfaceC28873a<FlightsInfoSiteProgressIndicatorQuery.Data, FlightInfoSiteStepIndicator> {
    /* renamed from: b */
    public final FlightInfoSiteStepIndicator m235047b(FlightsInfoSiteProgressIndicatorQuery.Data data) {
        FlightsInfoSiteProgressIndicatorQuery.Stepper stepper = data.getFlightsDetail().getStepper();
        if ((stepper != null ? stepper.getFlightStepperFragment() : null) == null) {
            return null;
        }
        FlightsIconFragment flightsIconFragment = data.getFlightsDetail().getStepper().getFlightStepperFragment().getDelimiterIcon().getFlightsIconFragment();
        FlightStepperIconData flightStepperIconData = new FlightStepperIconData(flightsIconFragment.getId(), C68031g.m213507b(flightsIconFragment.getSize()), flightsIconFragment.getDescription());
        List<FlightStepperFragment.Step> listM105562d = data.getFlightsDetail().getStepper().getFlightStepperFragment().m105562d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM105562d, 10));
        for (FlightStepperFragment.Step step : listM105562d) {
            arrayList.add(new FlightInfoSiteStep(step.getFlightsStepperStepFragment().getLabel().getText().getEgdsTextWrapper(), step.getFlightsStepperStepFragment().getCurrentStep(), step.getFlightsStepperStepFragment().getAccessibilityMessage(), step.getFlightsStepperStepFragment().getActiveStepAccessibilityMessage(), step.getFlightsStepperStepFragment().getStep()));
        }
        return new FlightInfoSiteStepIndicator(arrayList, flightStepperIconData, data.getFlightsDetail().getStepper().getFlightStepperFragment().getAccessibilityMessage(), data.getFlightsDetail().getStepper().getFlightStepperFragment().m105561c());
    }

    @Override // g42.InterfaceC28873a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public FlightInfoSiteStepIndicator mo62401a(FlightsInfoSiteProgressIndicatorQuery.Data remote) {
        if (remote != null) {
            return m235047b(remote);
        }
        return null;
    }

    @NotNull
    /* renamed from: d */
    public AbstractC76863d<FlightInfoSiteStepIndicator> m235049d(@NotNull AbstractC76863d<FlightsInfoSiteProgressIndicatorQuery.Data> abstractC76863d) {
        return InterfaceC28873a.a.m85999a(this, abstractC76863d);
    }
}
