package q32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g42.InterfaceC28873a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.SourceDebugExtension;
import p245fp.FlightDetailsFISQuery;
import p296hp.FlightsDetailSelectedJourneyDetailsInformation;
import p296hp.FlightsDetailSelectedJourneyInformation;
import p32.CTAButtonData;
import p32.ErrorData;
import p32.FlightsSelectedJourneySection;
import p32.Pill;
import p415lq.FlightsActionableErrorMessaging;
import q32.AbstractC61916c;
import s32.C67886a;

/* compiled from: FlightsDetailsFISMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Lq32/b;", "Lg42/a;", "Lfp/a$b;", "Lq32/c;", "<init>", "()V", "remote", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lfp/a$b;)Lq32/c;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: q32.b */
/* loaded from: classes19.dex */
public final class C61915b implements InterfaceC28873a<FlightDetailsFISQuery.Data, AbstractC61916c> {
    /* renamed from: b */
    public final AbstractC61916c m193147b(FlightDetailsFISQuery.Data bVar) {
        List listM123527n;
        FlightsDetailSelectedJourneyDetailsInformation flightsDetailSelectedJourneyDetailsInformationM82560a;
        FlightsDetailSelectedJourneyDetailsInformation.FlightsSelectedJourneyInformation flightsSelectedJourneyInformation;
        FlightsDetailSelectedJourneyInformation flightsDetailSelectedJourneyInformation;
        FlightsDetailSelectedJourneyDetailsInformation flightsDetailSelectedJourneyDetailsInformationM82560a2;
        FlightsDetailSelectedJourneyDetailsInformation.FlightsSelectedJourneyInformation flightsSelectedJourneyInformation2;
        FlightsDetailSelectedJourneyInformation flightsDetailSelectedJourneyInformation2;
        List<FlightsDetailSelectedJourneyInformation.DetailPill> listM96667a;
        FlightDetailsFISQuery.ServerErrorMessaging eVarM82559b;
        FlightsActionableErrorMessaging flightsActionableErrorMessagingM82562a;
        FlightDetailsFISQuery.FlightsSelectedJourneyInformation dVarM82558a = bVar.getFlightsDetail().getFlightsSelectedJourneyInformation();
        String selectedId = null;
        if ((dVarM82558a != null ? dVarM82558a.getFlightsDetailSelectedJourneyDetailsInformation() : null) == null && (eVarM82559b = bVar.getFlightsDetail().getServerErrorMessaging()) != null && (flightsActionableErrorMessagingM82562a = eVarM82559b.getFlightsActionableErrorMessaging()) != null) {
            return new AbstractC61916c.FlightsJourneyDetailError(new ErrorData(0, flightsActionableErrorMessagingM82562a.getTitle(), null, new CTAButtonData(flightsActionableErrorMessagingM82562a.getAction().getFlightsAction().getDisplayAction(), null, null, null, 14, null), 5, null));
        }
        FlightDetailsFISQuery.FlightsSelectedJourneyInformation dVarM82558a2 = bVar.getFlightsDetail().getFlightsSelectedJourneyInformation();
        if (dVarM82558a2 == null || (flightsDetailSelectedJourneyDetailsInformationM82560a2 = dVarM82558a2.getFlightsDetailSelectedJourneyDetailsInformation()) == null || (flightsSelectedJourneyInformation2 = flightsDetailSelectedJourneyDetailsInformationM82560a2.getFlightsSelectedJourneyInformation()) == null || (flightsDetailSelectedJourneyInformation2 = flightsSelectedJourneyInformation2.getFlightsDetailSelectedJourneyInformation()) == null || (listM96667a = flightsDetailSelectedJourneyInformation2.m96667a()) == null) {
            listM123527n = null;
        } else {
            listM123527n = new ArrayList();
            Iterator<T> it = listM96667a.iterator();
            while (it.hasNext()) {
                Pill pillM213147s = C67886a.f271430a.m213147s(((FlightsDetailSelectedJourneyInformation.DetailPill) it.next()).getFlightsDetailDetailPills());
                if (pillM213147s != null) {
                    listM123527n.add(pillM213147s);
                }
            }
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list = listM123527n;
        FlightDetailsFISQuery.FlightsSelectedJourneyInformation dVarM82558a3 = bVar.getFlightsDetail().getFlightsSelectedJourneyInformation();
        if (dVarM82558a3 != null && (flightsDetailSelectedJourneyDetailsInformationM82560a = dVarM82558a3.getFlightsDetailSelectedJourneyDetailsInformation()) != null && (flightsSelectedJourneyInformation = flightsDetailSelectedJourneyDetailsInformationM82560a.getFlightsSelectedJourneyInformation()) != null && (flightsDetailSelectedJourneyInformation = flightsSelectedJourneyInformation.getFlightsDetailSelectedJourneyInformation()) != null) {
            selectedId = flightsDetailSelectedJourneyInformation.getSelectedId();
        }
        return new AbstractC61916c.FlightsJourneyDetailsModel(C41077t.m123592l(new Pair("flightJourneyDetailResultKey", new FlightsSelectedJourneySection(list, selectedId, null, 4, null))));
    }

    @Override // g42.InterfaceC28873a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC61916c mo62401a(FlightDetailsFISQuery.Data remote) {
        if (remote != null) {
            return m193147b(remote);
        }
        return null;
    }
}
