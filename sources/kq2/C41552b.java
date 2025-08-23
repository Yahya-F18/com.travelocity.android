package kq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Airport;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.HierarchyInfo;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import e20.PackagesSearchFormFragment;
import e20.PackagesSearchFormSelectionFragment;
import e20.PackagesSearchFormSelectionItem;
import e20.SearchFormPartialStayFragment;
import j10.EgdsSearchFormDatePickerField;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l10.EGDSSearchFormLocationsFieldFragment;
import l10.EGDSSecondaryButtonSwapperFragment;
import l10.EgdsSearchFormInputField;
import lq2.CabinClassState;
import lq2.DatePickerState;
import lq2.EnumC45076i;
import lq2.LocationState;
import lq2.PackageTypeSectionState;
import lq2.PackagesErrorMessageData;
import lq2.PackagesSearchFormUIState;
import lq2.PackagesValidationData;
import lq2.PartialStayState;
import lq2.TravelerSelectorState;
import md0.ak2;
import md0.kl0;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import q10.EgdsSearchFormTravelersField;
import yp2.C85872a;
import yp2.C85877f;
import yp2.C85879h;

/* compiled from: PackagesSearchFormMapper.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lkq2/b;", "", "<init>", "()V", "Le20/a;", "formFragment", "Llq2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Le20/a;)Llq2/a;", "Llq2/g;", "e", "(Le20/a;)Llq2/g;", "Llq2/d;", "d", "(Le20/a;)Llq2/d;", "Llq2/c;", "b", "(Le20/a;)Llq2/c;", "Llq2/s;", PhoneLaunchActivity.TAG, "(Le20/a;)Llq2/s;", "Llq2/t;", "g", "(Le20/a;)Llq2/t;", "Llq2/n;", "state", "Llq2/r;", "h", "(Llq2/n;)Llq2/r;", "Llq2/i;", "error", "Llq2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Llq2/i;Llq2/n;)Llq2/h;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kq2.b */
/* loaded from: classes2.dex */
public final class C41552b {
    @NotNull
    /* renamed from: a */
    public final CabinClassState m130932a(@NotNull PackagesSearchFormFragment formFragment) {
        EgdsSearchFormInputField egdsSearchFormInputField;
        Intrinsics.checkNotNullParameter(formFragment, "formFragment");
        Iterator<T> it = formFragment.m70129a().iterator();
        while (true) {
            if (!it.hasNext()) {
                egdsSearchFormInputField = null;
                break;
            }
            egdsSearchFormInputField = ((PackagesSearchFormFragment.Element) it.next()).getEgdsSearchFormInputField();
            if (egdsSearchFormInputField != null) {
                break;
            }
        }
        return new CabinClassState(egdsSearchFormInputField != null, C85877f.m269614c(egdsSearchFormInputField), egdsSearchFormInputField);
    }

    @NotNull
    /* renamed from: b */
    public final DatePickerState m130933b(@NotNull PackagesSearchFormFragment formFragment) {
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerField;
        Intrinsics.checkNotNullParameter(formFragment, "formFragment");
        Iterator<T> it = formFragment.m70129a().iterator();
        while (true) {
            if (!it.hasNext()) {
                egdsSearchFormDatePickerField = null;
                break;
            }
            egdsSearchFormDatePickerField = ((PackagesSearchFormFragment.Element) it.next()).getEgdsSearchFormDatePickerField();
            if (egdsSearchFormDatePickerField != null) {
                break;
            }
        }
        return new DatePickerState(egdsSearchFormDatePickerField, false, null, 6, null);
    }

    @NotNull
    /* renamed from: c */
    public final PackagesErrorMessageData m130934c(EnumC45076i error, @NotNull PackagesSearchFormUIState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new PackagesErrorMessageData(error, state.getLocation().getOrigin(), state.getLocation().getDestination(), state.getLocation().m142193f(), state.getDatePicker().getDatePickerField(), state.getPartialStay().getDatePickerField(), state.getPartialStay().getPartialStayErrorMessageHolder());
    }

    @NotNull
    /* renamed from: d */
    public final LocationState m130935d(@NotNull PackagesSearchFormFragment formFragment) {
        EgdsSearchFormLocationField egdsSearchFormLocationField;
        EGDSSearchFormLocationsFieldFragment eGDSSearchFormLocationsFieldFragment;
        EGDSSearchFormLocationsFieldFragment.VerticalSwapper verticalSwapper;
        EGDSSearchFormLocationsFieldFragment.Destination destination;
        EgdsSearchFormLocationField egdsSearchFormLocationField2;
        EGDSSearchFormLocationsFieldFragment.Origin origin;
        Intrinsics.checkNotNullParameter(formFragment, "formFragment");
        Iterator<T> it = formFragment.m70129a().iterator();
        while (true) {
            if (!it.hasNext()) {
                egdsSearchFormLocationField = null;
                break;
            }
            egdsSearchFormLocationField = ((PackagesSearchFormFragment.Element) it.next()).getEgdsSearchFormLocationField();
            if (egdsSearchFormLocationField != null) {
                break;
            }
        }
        Iterator<T> it4 = formFragment.m70129a().iterator();
        while (true) {
            if (!it4.hasNext()) {
                eGDSSearchFormLocationsFieldFragment = null;
                break;
            }
            eGDSSearchFormLocationsFieldFragment = ((PackagesSearchFormFragment.Element) it4.next()).getEGDSSearchFormLocationsFieldFragment();
            if (eGDSSearchFormLocationsFieldFragment != null) {
                break;
            }
        }
        EgdsSearchFormLocationField egdsSearchFormLocationField3 = (eGDSSearchFormLocationsFieldFragment == null || (origin = eGDSSearchFormLocationsFieldFragment.getOrigin()) == null) ? null : origin.getEgdsSearchFormLocationField();
        EgdsSearchFormLocationField egdsSearchFormLocationField4 = (eGDSSearchFormLocationsFieldFragment == null || (destination = eGDSSearchFormLocationsFieldFragment.getDestination()) == null || (egdsSearchFormLocationField2 = destination.getEgdsSearchFormLocationField()) == null) ? egdsSearchFormLocationField : egdsSearchFormLocationField2;
        EGDSSecondaryButtonSwapperFragment eGDSSecondaryButtonSwapperFragment = (eGDSSearchFormLocationsFieldFragment == null || (verticalSwapper = eGDSSearchFormLocationsFieldFragment.getVerticalSwapper()) == null) ? null : verticalSwapper.getEGDSSecondaryButtonSwapperFragment();
        SuggestionV4 suggestionV4M269601i = C85872a.m269601i(egdsSearchFormLocationField3);
        SuggestionV4 suggestionV4M269601i2 = C85872a.m269601i(egdsSearchFormLocationField4);
        List<EGDSSearchFormLocationsFieldFragment.Validation> listM134436g = eGDSSearchFormLocationsFieldFragment != null ? eGDSSearchFormLocationsFieldFragment.m134436g() : null;
        if (listM134436g == null) {
            listM134436g = C41063f.m123527n();
        }
        List<EGDSSearchFormLocationsFieldFragment.Validation> list = listM134436g;
        PackagesSearchFormFragment.SearchLocation searchLocation = formFragment.getSearchLocation();
        return new LocationState(egdsSearchFormLocationField3, egdsSearchFormLocationField4, eGDSSecondaryButtonSwapperFragment, false, null, null, suggestionV4M269601i, suggestionV4M269601i2, list, searchLocation != null ? searchLocation.getSearchLocationFragment() : null, 56, null);
    }

    @NotNull
    /* renamed from: e */
    public final PackageTypeSectionState m130936e(@NotNull PackagesSearchFormFragment formFragment) {
        PackagesSearchFormSelectionFragment packagesSearchFormSelectionFragment;
        List listM123527n;
        List<PackagesSearchFormSelectionFragment.Item> listM70183a;
        Intrinsics.checkNotNullParameter(formFragment, "formFragment");
        PackagesSearchFormFragment.PackageSelection packageSelection = formFragment.getPackageSelection();
        if (packageSelection == null || (packagesSearchFormSelectionFragment = packageSelection.getPackagesSearchFormSelectionFragment()) == null) {
            return new PackageTypeSectionState(false, null, 3, null);
        }
        PackagesSearchFormSelectionFragment.Options options = packagesSearchFormSelectionFragment.getOptions();
        if (options == null || (listM70183a = options.m70183a()) == null) {
            listM123527n = C41063f.m123527n();
        } else {
            listM123527n = new ArrayList();
            Iterator<T> it = listM70183a.iterator();
            while (it.hasNext()) {
                PackagesSearchFormSelectionItem packagesSearchFormSelectionItem = ((PackagesSearchFormSelectionFragment.Item) it.next()).getPackagesSearchFormSelectionItem();
                if (packagesSearchFormSelectionItem != null) {
                    listM123527n.add(packagesSearchFormSelectionItem);
                }
            }
        }
        return new PackageTypeSectionState(true, listM123527n);
    }

    @NotNull
    /* renamed from: f */
    public final PartialStayState m130937f(@NotNull PackagesSearchFormFragment formFragment) {
        SearchFormPartialStayFragment searchFormPartialStayFragment;
        SearchFormPartialStayFragment.AddPartialStay addPartialStay;
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment;
        SearchFormPartialStayFragment searchFormPartialStayFragment2;
        SearchFormPartialStayFragment searchFormPartialStayFragment3;
        SearchFormPartialStayFragment.AddPartialStay addPartialStay2;
        SearchFormPartialStayFragment searchFormPartialStayFragment4;
        SearchFormPartialStayFragment.Dates dates;
        Intrinsics.checkNotNullParameter(formFragment, "formFragment");
        PackagesSearchFormFragment.PartialStay partialStay = formFragment.getPartialStay();
        kl0 state = null;
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerField = (partialStay == null || (searchFormPartialStayFragment4 = partialStay.getSearchFormPartialStayFragment()) == null || (dates = searchFormPartialStayFragment4.getDates()) == null) ? null : dates.getEgdsSearchFormDatePickerField();
        PackagesSearchFormFragment.PartialStay partialStay2 = formFragment.getPartialStay();
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment2 = (partialStay2 == null || (searchFormPartialStayFragment3 = partialStay2.getSearchFormPartialStayFragment()) == null || (addPartialStay2 = searchFormPartialStayFragment3.getAddPartialStay()) == null) ? null : addPartialStay2.getEGDSBasicCheckBoxFragment();
        PackagesSearchFormFragment.PartialStay partialStay3 = formFragment.getPartialStay();
        String errorMessage = (partialStay3 == null || (searchFormPartialStayFragment2 = partialStay3.getSearchFormPartialStayFragment()) == null) ? null : searchFormPartialStayFragment2.getErrorMessage();
        if (errorMessage == null) {
            errorMessage = "";
        }
        PackagesSearchFormFragment.PartialStay partialStay4 = formFragment.getPartialStay();
        if (partialStay4 != null && (searchFormPartialStayFragment = partialStay4.getSearchFormPartialStayFragment()) != null && (addPartialStay = searchFormPartialStayFragment.getAddPartialStay()) != null && (eGDSBasicCheckBoxFragment = addPartialStay.getEGDSBasicCheckBoxFragment()) != null) {
            state = eGDSBasicCheckBoxFragment.getState();
        }
        return new PartialStayState(egdsSearchFormDatePickerField, eGDSBasicCheckBoxFragment2, errorMessage, Boolean.valueOf(C85879h.m269647S(state)), false, null, 48, null);
    }

    @NotNull
    /* renamed from: g */
    public final TravelerSelectorState m130938g(@NotNull PackagesSearchFormFragment formFragment) {
        EgdsSearchFormTravelersField egdsSearchFormTravelersField;
        Intrinsics.checkNotNullParameter(formFragment, "formFragment");
        Iterator<T> it = formFragment.m70129a().iterator();
        while (true) {
            if (!it.hasNext()) {
                egdsSearchFormTravelersField = null;
                break;
            }
            EgdsSearchFormTravelersField egdsSearchFormTravelersField2 = ((PackagesSearchFormFragment.Element) it.next()).getEgdsSearchFormTravelersField();
            if (egdsSearchFormTravelersField2 != null) {
                egdsSearchFormTravelersField = egdsSearchFormTravelersField2;
                break;
            }
        }
        return new TravelerSelectorState(egdsSearchFormTravelersField != null ? EgdsSearchFormTravelersField.m192729b(egdsSearchFormTravelersField, null, null, null, null, null, null, null, null, null, false, null, null, C85879h.m269658g(egdsSearchFormTravelersField), 4095, null) : null);
    }

    @NotNull
    /* renamed from: h */
    public final PackagesValidationData m130939h(@NotNull PackagesSearchFormUIState state) {
        HierarchyInfo hierarchyInfo;
        Airport airport;
        HierarchyInfo hierarchyInfo2;
        Airport airport2;
        Intrinsics.checkNotNullParameter(state, "state");
        ak2 ak2VarM130954e = C41554d.m130954e(state.getPackageTypesSection().m142212d());
        EgdsSearchFormLocationField origin = state.getLocation().getOrigin();
        SuggestionV4 originSuggestion = state.getLocation().getOriginSuggestion();
        String airportCode = (originSuggestion == null || (hierarchyInfo2 = originSuggestion.getHierarchyInfo()) == null || (airport2 = hierarchyInfo2.getAirport()) == null) ? null : airport2.getAirportCode();
        EgdsSearchFormLocationField destination = state.getLocation().getDestination();
        SuggestionV4 destinationSuggestion = state.getLocation().getDestinationSuggestion();
        return new PackagesValidationData(ak2VarM130954e, airportCode, origin, (destinationSuggestion == null || (hierarchyInfo = destinationSuggestion.getHierarchyInfo()) == null || (airport = hierarchyInfo.getAirport()) == null) ? null : airport.getAirportCode(), destination, state.getDatePicker().getDatePickerField(), Intrinsics.m123810e(state.getPartialStay().getIsPartialStayChecked(), Boolean.TRUE) ? state.getPartialStay().getDatePickerField() : null);
    }
}
