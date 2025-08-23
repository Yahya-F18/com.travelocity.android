package w22;

import as.EGDSBasicTabsFragment;
import as.EGDSLocalizedTextFragment;
import as.FlightsJourneySeatContentFragment;
import as.FlightsSimpleLocalizationTemplateFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import ma.AbstractC46506w0;
import md0.AncillaryJourneySelectionsInput;
import md0.FlightsAncillaryCriteriaInput;
import md0.FlightsDetailAncillaryUpdateCriteriaInput;
import md0.TravellerAncillarySelectionInput;
import md0.gb1;
import md0.p01;
import o22.AbstractC56850a;
import org.jetbrains.annotations.NotNull;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import uz2.AbstractC76863d;
import w22.AbstractC78741j1;
import x22.C81476a;
import z22.C86674o0;

/* compiled from: SeatSelectionHelper.kt */
@Metadata(m122959d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0006\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0016\u0010\u0017JG\u0010\"\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0000¢\u0006\u0004\b\"\u0010#J'\u0010(\u001a\u00020\u00182\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00180$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0001¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020 2\u0006\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b*\u0010+J'\u0010-\u001a\u00020\u00182\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00180$2\b\u0010'\u001a\u0004\u0018\u00010,H\u0001¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\b\u0012\u0004\u0012\u0002000/H\u0000¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\b\u0012\u0004\u0012\u0002030/H\u0000¢\u0006\u0004\b4\u00102J\u001d\u00107\u001a\b\u0012\u0004\u0012\u000206052\u0006\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b7\u00108J!\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010\r\u001a\u00020\n2\u0006\u00109\u001a\u00020\u0015H\u0000¢\u0006\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Lw22/n1;", "", "<init>", "()V", "Lyr/b$b;", "content", "Lyr/b$g;", "footer", "Lmd0/gb1;", "flightsExperience", "Lw22/l1;", "i", "(Lyr/b$b;Lyr/b$g;Lmd0/gb1;)Lw22/l1;", "state", "", "j", "(Lw22/l1;)Z", "Lw22/g0;", "k", "(Lw22/g0;)Z", "Lkotlin/Pair;", "", "h", "(Lw22/l1;)Lkotlin/Pair;", "", "seatName", "Las/j1$g;", "seatSelectionMessages", "Lyr/b$s;", "newExperienceMessages", "Las/j1$a;", "cabinToastMessages", "Lw22/k1;", "toastAction", "g", "(Ljava/lang/String;Lw22/l1;Las/j1$g;Lyr/b$s;Las/j1$a;Lw22/k1;)Ljava/lang/String;", "", "replacer", "Las/f;", "template", "d", "([Ljava/lang/String;Las/f;)Ljava/lang/String;", PhoneLaunchActivity.TAG, "(Lw22/l1;)Lw22/k1;", "Las/i5;", "e", "([Ljava/lang/String;Las/i5;)Ljava/lang/String;", "Lma/w0;", "Lmd0/b01;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "Lmd0/u21;", "b", "", "Lmd0/yk;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw22/l1;)Ljava/util/List;", "currentLeg", "Lw22/j1;", "l", "(Lw22/l1;I)Lw22/j1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w22.n1 */
/* loaded from: classes19.dex */
public final class C78753n1 {

    /* renamed from: a */
    @NotNull
    public static final C78753n1 f323197a = new C78753n1();

    /* compiled from: SeatSelectionHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.n1$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f323198a;

        static {
            int[] iArr = new int[EnumC78744k1.values().length];
            try {
                iArr[EnumC78744k1.f323168d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC78744k1.f323173i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC78744k1.f323175k.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC78744k1.f323176l.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC78744k1.f323169e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC78744k1.f323170f.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC78744k1.f323172h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC78744k1.f323174j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC78744k1.f323171g.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f323198a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public final List<AncillaryJourneySelectionsInput> m247381a(@NotNull SeatMapUiState state) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(state, "state");
        ArrayList arrayList = new ArrayList();
        List<LegLevelState> listM247379b = state.m247379b();
        if (listM247379b != null) {
            int i14 = 0;
            for (Object obj : listM247379b) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList.add(new AncillaryJourneySelectionsInput(i14, null, arrayList2, 2, null));
                for (SeatConfirmedDetails seatConfirmedDetails : ((LegLevelState) obj).m247354c()) {
                    String ancillaryToken = seatConfirmedDetails.getAncillaryToken();
                    if (ancillaryToken == null || (listM123527n = C41062e.m123518e(ancillaryToken)) == null) {
                        listM123527n = C41063f.m123527n();
                    }
                    arrayList2.add(new TravellerAncillarySelectionInput(listM123527n, seatConfirmedDetails.getTravelerIndex()));
                }
                i14 = i15;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<FlightsDetailAncillaryUpdateCriteriaInput> m247382b() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return companion.m146519c(new FlightsDetailAncillaryUpdateCriteriaInput(C41063f.m123527n(), null, null, companion.m146519c(p01.f197417j), null, null, "", "", 54, null));
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<FlightsAncillaryCriteriaInput> m247383c() {
        return AbstractC46506w0.INSTANCE.m146519c(new FlightsAncillaryCriteriaInput(null, null, null, null, p01.f197417j, null, null, "", null, 367, null));
    }

    @NotNull
    /* renamed from: d */
    public final String m247384d(@NotNull String[] replacer, EGDSLocalizedTextFragment template) {
        Intrinsics.checkNotNullParameter(replacer, "replacer");
        if (template != null) {
            String template2 = template.getTemplate();
            int i14 = 0;
            String strM130407J = template2;
            for (Object obj : template.m24406c()) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                EGDSLocalizedTextFragment.Model model = (EGDSLocalizedTextFragment.Model) obj;
                String str = (String) ArraysKt___ArraysKt.m123255f0(replacer, i14);
                strM130407J = C41405k.m130407J(strM130407J, model.getSource(), str == null ? "" : str, false, 4, null);
                i14 = i15;
            }
            if (strM130407J != null) {
                return strM130407J;
            }
        }
        return "";
    }

    @NotNull
    /* renamed from: e */
    public final String m247385e(@NotNull String[] replacer, FlightsSimpleLocalizationTemplateFragment template) {
        Intrinsics.checkNotNullParameter(replacer, "replacer");
        if (template != null) {
            String template2 = template.getTemplate();
            int i14 = 0;
            String strM130407J = template2;
            for (Object obj : template.m24523c()) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                String str = (String) obj;
                String str2 = (String) ArraysKt___ArraysKt.m123255f0(replacer, i14);
                strM130407J = C41405k.m130407J(strM130407J, str, str2 == null ? "" : str2, false, 4, null);
                i14 = i15;
            }
            if (strM130407J != null) {
                return strM130407J;
            }
        }
        return "";
    }

    @NotNull
    /* renamed from: f */
    public final EnumC78744k1 m247386f(@NotNull SeatMapUiState state) {
        EnumC78744k1 enumC78744k1;
        LegLevelState legLevelState;
        Intrinsics.checkNotNullParameter(state, "state");
        List<LegLevelState> listM247379b = state.m247379b();
        LegLevelState legLevelState2 = listM247379b != null ? (LegLevelState) CollectionsKt.m123365x0(listM247379b, state.getCurrentLegIndex()) : null;
        if (legLevelState2 != null) {
            C78753n1 c78753n1 = f323197a;
            if (c78753n1.m247390j(state)) {
                enumC78744k1 = EnumC78744k1.f323175k;
            } else if (c78753n1.m247391k(legLevelState2)) {
                enumC78744k1 = EnumC78744k1.f323176l;
            } else {
                enumC78744k1 = EnumC78744k1.f323173i;
                List<LegLevelState> listM247379b2 = state.m247379b();
                if (listM247379b2 != null && (legLevelState = listM247379b2.get(state.getCurrentLegIndex())) != null && legLevelState.getTotalTravelerCount() == legLevelState.getSelectedTabIndex() + 1) {
                    enumC78744k1 = EnumC78744k1.f323176l;
                }
            }
            if (enumC78744k1 != null) {
                return enumC78744k1;
            }
        }
        return EnumC78744k1.f323177m;
    }

    @NotNull
    /* renamed from: g */
    public final String m247387g(@NotNull String seatName, @NotNull SeatMapUiState state, FlightsJourneySeatContentFragment.SeatSelectionMessages seatSelectionMessages, AndroidSeatMapDetailsLoadedQuery.SeatSelectionToastMessages newExperienceMessages, FlightsJourneySeatContentFragment.CabinToastMessages cabinToastMessages, EnumC78744k1 toastAction) {
        AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatSelectionToastMessages onFlightsSeatSelectionToastMessages;
        AndroidSeatMapDetailsLoadedQuery.SeatSelectionErrorMessage seatSelectionErrorMessage;
        AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatSelectionToastMessages onFlightsSeatSelectionToastMessages2;
        AndroidSeatMapDetailsLoadedQuery.SeatUnselectionErrorMessage seatUnselectionErrorMessage;
        AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatSelectionToastMessages onFlightsSeatSelectionToastMessages3;
        AndroidSeatMapDetailsLoadedQuery.SeatUnselectionSuccessMessage seatUnselectionSuccessMessage;
        FlightsJourneySeatContentFragment.SeatsSelectedForTrip seatsSelectedForTrip;
        AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatSelectionToastMessages onFlightsSeatSelectionToastMessages4;
        AndroidSeatMapDetailsLoadedQuery.SelectSeatForNextTravelerMessage selectSeatForNextTravelerMessage;
        AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatSelectionToastMessages onFlightsSeatSelectionToastMessages5;
        AndroidSeatMapDetailsLoadedQuery.SeatSelectionForTripMessage seatSelectionForTripMessage;
        FlightsJourneySeatContentFragment.SelectSeatForNextFlightMessage selectSeatForNextFlightMessage;
        FlightsJourneySeatContentFragment.SeatsSelectedForFlight seatsSelectedForFlight;
        FlightsJourneySeatContentFragment.SeatSelected seatSelected;
        Intrinsics.checkNotNullParameter(seatName, "seatName");
        Intrinsics.checkNotNullParameter(state, "state");
        int i14 = toastAction == null ? -1 : a.f323198a[toastAction.ordinal()];
        EGDSLocalizedTextFragment eGDSLocalizedTextFragment = null;
        flightsSimpleLocalizationTemplateFragment = null;
        FlightsSimpleLocalizationTemplateFragment flightsSimpleLocalizationTemplateFragment = null;
        flightsSimpleLocalizationTemplateFragment = null;
        FlightsSimpleLocalizationTemplateFragment flightsSimpleLocalizationTemplateFragment2 = null;
        eGDSLocalizedTextFragment = null;
        EGDSLocalizedTextFragment eGDSLocalizedTextFragment2 = null;
        eGDSLocalizedTextFragment = null;
        eGDSLocalizedTextFragment = null;
        EGDSLocalizedTextFragment eGDSLocalizedTextFragment3 = null;
        eGDSLocalizedTextFragment = null;
        eGDSLocalizedTextFragment = null;
        EGDSLocalizedTextFragment eGDSLocalizedTextFragment4 = null;
        flightsSimpleLocalizationTemplateFragment = null;
        FlightsSimpleLocalizationTemplateFragment flightsSimpleLocalizationTemplateFragment3 = null;
        eGDSLocalizedTextFragment = null;
        eGDSLocalizedTextFragment = null;
        EGDSLocalizedTextFragment eGDSLocalizedTextFragment5 = null;
        eGDSLocalizedTextFragment = null;
        eGDSLocalizedTextFragment = null;
        EGDSLocalizedTextFragment eGDSLocalizedTextFragment6 = null;
        eGDSLocalizedTextFragment = null;
        eGDSLocalizedTextFragment = null;
        if (i14 == 7) {
            String[] strArr = {seatName};
            if (newExperienceMessages != null && (onFlightsSeatSelectionToastMessages = newExperienceMessages.getOnFlightsSeatSelectionToastMessages()) != null && (seatSelectionErrorMessage = onFlightsSeatSelectionToastMessages.getSeatSelectionErrorMessage()) != null) {
                eGDSLocalizedTextFragment = seatSelectionErrorMessage.getEGDSLocalizedTextFragment();
            }
            return m247384d(strArr, eGDSLocalizedTextFragment);
        }
        if (i14 == 8) {
            String[] strArr2 = {seatName};
            if (newExperienceMessages != null && (onFlightsSeatSelectionToastMessages2 = newExperienceMessages.getOnFlightsSeatSelectionToastMessages()) != null && (seatUnselectionErrorMessage = onFlightsSeatSelectionToastMessages2.getSeatUnselectionErrorMessage()) != null) {
                eGDSLocalizedTextFragment6 = seatUnselectionErrorMessage.getEGDSLocalizedTextFragment();
            }
            return m247384d(strArr2, eGDSLocalizedTextFragment6);
        }
        if (i14 == 9) {
            String[] strArr3 = {seatName};
            if (newExperienceMessages != null && (onFlightsSeatSelectionToastMessages3 = newExperienceMessages.getOnFlightsSeatSelectionToastMessages()) != null && (seatUnselectionSuccessMessage = onFlightsSeatSelectionToastMessages3.getSeatUnselectionSuccessMessage()) != null) {
                eGDSLocalizedTextFragment5 = seatUnselectionSuccessMessage.getEGDSLocalizedTextFragment();
            }
            return m247384d(strArr3, eGDSLocalizedTextFragment5);
        }
        switch (a.f323198a[m247386f(state).ordinal()]) {
            case 1:
                String[] strArr4 = {seatName};
                if (seatSelectionMessages != null && (seatsSelectedForTrip = seatSelectionMessages.getSeatsSelectedForTrip()) != null) {
                    flightsSimpleLocalizationTemplateFragment3 = seatsSelectedForTrip.getFlightsSimpleLocalizationTemplateFragment();
                }
                return m247385e(strArr4, flightsSimpleLocalizationTemplateFragment3);
            case 2:
                String[] strArr5 = {seatName};
                if (newExperienceMessages != null && (onFlightsSeatSelectionToastMessages4 = newExperienceMessages.getOnFlightsSeatSelectionToastMessages()) != null && (selectSeatForNextTravelerMessage = onFlightsSeatSelectionToastMessages4.getSelectSeatForNextTravelerMessage()) != null) {
                    eGDSLocalizedTextFragment4 = selectSeatForNextTravelerMessage.getEGDSLocalizedTextFragment();
                }
                return m247384d(strArr5, eGDSLocalizedTextFragment4);
            case 3:
                String[] strArr6 = {seatName};
                if (newExperienceMessages != null && (onFlightsSeatSelectionToastMessages5 = newExperienceMessages.getOnFlightsSeatSelectionToastMessages()) != null && (seatSelectionForTripMessage = onFlightsSeatSelectionToastMessages5.getSeatSelectionForTripMessage()) != null) {
                    eGDSLocalizedTextFragment3 = seatSelectionForTripMessage.getEGDSLocalizedTextFragment();
                }
                return m247384d(strArr6, eGDSLocalizedTextFragment3);
            case 4:
                String[] strArr7 = {seatName};
                if (cabinToastMessages != null && (selectSeatForNextFlightMessage = cabinToastMessages.getSelectSeatForNextFlightMessage()) != null) {
                    eGDSLocalizedTextFragment2 = selectSeatForNextFlightMessage.getEGDSLocalizedTextFragment();
                }
                return m247384d(strArr7, eGDSLocalizedTextFragment2);
            case 5:
                String[] strArr8 = {seatName};
                if (seatSelectionMessages != null && (seatsSelectedForFlight = seatSelectionMessages.getSeatsSelectedForFlight()) != null) {
                    flightsSimpleLocalizationTemplateFragment2 = seatsSelectedForFlight.getFlightsSimpleLocalizationTemplateFragment();
                }
                return m247385e(strArr8, flightsSimpleLocalizationTemplateFragment2);
            case 6:
                String[] strArr9 = {seatName};
                if (seatSelectionMessages != null && (seatSelected = seatSelectionMessages.getSeatSelected()) != null) {
                    flightsSimpleLocalizationTemplateFragment = seatSelected.getFlightsSimpleLocalizationTemplateFragment();
                }
                return m247385e(strArr9, flightsSimpleLocalizationTemplateFragment);
            default:
                return "";
        }
    }

    /* renamed from: h */
    public final Pair<Integer, Integer> m247388h(@NotNull SeatMapUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        List<LegLevelState> listM247379b = state.m247379b();
        if (listM247379b == null) {
            return null;
        }
        List<LegLevelState> list = listM247379b;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        int i14 = 0;
        int i15 = 0;
        for (Object obj : list) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                C41063f.m123537x();
            }
            LegLevelState legLevelState = (LegLevelState) obj;
            List<SeatConfirmedDetails> listM247354c = legLevelState.m247354c();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = listM247354c.iterator();
            while (true) {
                boolean z14 = true;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String name = ((SeatConfirmedDetails) next).getName();
                if (name != null && name.length() != 0) {
                    z14 = false;
                }
                if (!z14) {
                    arrayList2.add(next);
                }
            }
            if (legLevelState.getTotalTravelerCount() > arrayList2.size()) {
                for (Object obj2 : legLevelState.m247354c()) {
                    int i17 = i14 + 1;
                    if (i14 < 0) {
                        C41063f.m123537x();
                    }
                    if (i14 != ((SeatConfirmedDetails) obj2).getTravelerIndex() - 1) {
                        return new Pair<>(Integer.valueOf(i15), Integer.valueOf(i14));
                    }
                    i14 = i17;
                }
                return new Pair<>(Integer.valueOf(i15), Integer.valueOf(legLevelState.m247354c().size()));
            }
            arrayList.add(Unit.f159932a);
            i15 = i16;
        }
        return null;
    }

    @NotNull
    /* renamed from: i */
    public final SeatMapUiState m247389i(@NotNull AndroidSeatMapDetailsLoadedQuery.Content content, @NotNull AndroidSeatMapDetailsLoadedQuery.Footer footer, @NotNull gb1 flightsExperience) {
        EGDSBasicTabsFragment eGDSBasicTabsFragment;
        List<EGDSBasicTabsFragment.Tab> listM24262c;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(footer, "footer");
        Intrinsics.checkNotNullParameter(flightsExperience, "flightsExperience");
        int size = content.m269983a().size();
        AndroidSeatMapDetailsLoadedQuery.TravelerInfo travelerInfo = content.getTravelerInfo();
        int size2 = (travelerInfo == null || (eGDSBasicTabsFragment = travelerInfo.getEGDSBasicTabsFragment()) == null || (listM24262c = eGDSBasicTabsFragment.m24262c()) == null) ? 1 : listM24262c.size();
        List<List<SeatConfirmedDetails>> listM272082f = C86674o0.m272082f(content);
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < size; i14++) {
            AbstractC56850a.SeatAncillaryDetailsFooterData seatAncillaryDetailsFooterDataM258014b = C81476a.m258014b(footer, i14);
            AbstractC76863d.Success success = seatAncillaryDetailsFooterDataM258014b != null ? new AbstractC76863d.Success(seatAncillaryDetailsFooterDataM258014b, false, null, null, 14, null) : null;
            List arrayList2 = (List) CollectionsKt.m123365x0(listM272082f, i14);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            arrayList.add(new LegLevelState(0, size2, success, null, arrayList2));
        }
        return new SeatMapUiState(0, arrayList, flightsExperience);
    }

    /* renamed from: j */
    public final boolean m247390j(@NotNull SeatMapUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        List<LegLevelState> listM247379b = state.m247379b();
        if (listM247379b == null) {
            return false;
        }
        List<LegLevelState> list = listM247379b;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        boolean z14 = true;
        while (it.hasNext()) {
            if (!f323197a.m247391k((LegLevelState) it.next())) {
                z14 = false;
            }
            arrayList.add(Unit.f159932a);
        }
        return z14;
    }

    /* renamed from: k */
    public final boolean m247391k(@NotNull LegLevelState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        List<SeatConfirmedDetails> listM247354c = state.m247354c();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM247354c.iterator();
        while (true) {
            boolean z14 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String name = ((SeatConfirmedDetails) next).getName();
            if (name != null && name.length() != 0) {
                z14 = false;
            }
            if (!z14) {
                arrayList.add(next);
            }
        }
        return state.getTotalTravelerCount() == arrayList.size();
    }

    /* renamed from: l */
    public final AbstractC78741j1 m247392l(@NotNull SeatMapUiState state, int currentLeg) {
        Intrinsics.checkNotNullParameter(state, "state");
        List<LegLevelState> listM247379b = state.m247379b();
        if (listM247379b == null || ((LegLevelState) CollectionsKt.m123365x0(listM247379b, currentLeg)) == null) {
            return null;
        }
        int i14 = currentLeg + 1;
        List<LegLevelState> listM247379b2 = state.m247379b();
        AbstractC78741j1 abstractC78741j1 = i14 == (listM247379b2 != null ? listM247379b2.size() : 0) ? AbstractC78741j1.b.f323156a : AbstractC78741j1.a.f323155a;
        if (!Intrinsics.m123810e(abstractC78741j1, AbstractC78741j1.a.f323155a)) {
            if (!Intrinsics.m123810e(abstractC78741j1, AbstractC78741j1.b.f323156a)) {
                return new AbstractC78741j1.ShowDialog(abstractC78741j1);
            }
            if (!f323197a.m247390j(state)) {
                return new AbstractC78741j1.ShowDialog(abstractC78741j1);
            }
        }
        return abstractC78741j1;
    }
}
