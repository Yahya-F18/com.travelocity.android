package p415lq;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p714wr.C80449j4;
import p714wr.C80728wa;
import p714wr.FlightsBoundNavigationAction;
import p714wr.FlightsNavigateToDetailsAction;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ClientActionFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/l;", "Lma/a;", "Llq/j;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/j;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/j;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.l */
/* loaded from: classes14.dex */
public final class C44768l implements InterfaceC46460a<ClientActionFragment> {

    /* renamed from: a */
    @NotNull
    public static final C44768l f179860a = new C44768l();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "analyticsList");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ClientActionFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        FlightsResourceLinkActionFragment flightsResourceLinkActionFragmentFromJson;
        FlightsRedirectOrDialogFragment flightsRedirectOrDialogFragmentFromJson;
        FlightsSelectionActionFragment flightsSelectionActionFragmentFromJson;
        InsuranceCriteriaFragment insuranceCriteriaFragmentFromJson;
        FlightsSearchCriteriaChangeAction flightsSearchCriteriaChangeActionFromJson;
        FlightsNavigateToDetailsAction flightsNavigateToDetailsActionFromJson;
        FlightsBoundNavigationAction flightsBoundNavigationActionFromJson;
        FlightsClickActionFragment flightsClickActionFragmentFromJson;
        FlightsDialogCloseActionFragment flightsDialogCloseActionFragmentFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        MultiItemSelectProducts multiItemSelectProductsFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C44748k.f179789a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsResourceLinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsResourceLinkActionFragmentFromJson = C44861pe.f180256a.fromJson(reader, customScalarAdapters);
        } else {
            flightsResourceLinkActionFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsRedirectOrDialog"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsRedirectOrDialogFragmentFromJson = C44783le.f179922a.fromJson(reader, customScalarAdapters);
        } else {
            flightsRedirectOrDialogFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsSelectionAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsSelectionActionFragmentFromJson = C44824nf.f180070a.fromJson(reader, customScalarAdapters);
        } else {
            flightsSelectionActionFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsuranceSwitchToggleAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insuranceCriteriaFragmentFromJson = C44626dg.f179333a.fromJson(reader, customScalarAdapters);
        } else {
            insuranceCriteriaFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsSearchCriteriaChangeAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsSearchCriteriaChangeActionFromJson = C44744jf.f179775a.fromJson(reader, customScalarAdapters);
        } else {
            flightsSearchCriteriaChangeActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsNavigateToDetails"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsNavigateToDetailsActionFromJson = C80728wa.f333660a.fromJson(reader, customScalarAdapters);
        } else {
            flightsNavigateToDetailsActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsBoundNavigation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsBoundNavigationActionFromJson = C80449j4.f332646a.fromJson(reader, customScalarAdapters);
        } else {
            flightsBoundNavigationActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsClickAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsClickActionFragmentFromJson = C44694h4.f179572a.fromJson(reader, customScalarAdapters);
        } else {
            flightsClickActionFragmentFromJson = null;
        }
        String str = strFromJson2;
        if (C46487n.m146445c(C46487n.m146453k("FlightsDialogCloseAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsDialogCloseActionFragmentFromJson = C45041z4.f180922a.fromJson(reader, customScalarAdapters);
        } else {
            flightsDialogCloseActionFragmentFromJson = null;
        }
        List list = listFromJson;
        if (C46487n.m146445c(C46487n.m146453k("MultiItemSelectProducts"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            multiItemSelectProductsFromJson = C44725ig.f179718a.fromJson(reader, customScalarAdapters);
        }
        if (list != null) {
            return new ClientActionFragment(strFromJson, str, list, flightsResourceLinkActionFragmentFromJson, flightsRedirectOrDialogFragmentFromJson, flightsSelectionActionFragmentFromJson, insuranceCriteriaFragmentFromJson, flightsSearchCriteriaChangeActionFromJson, flightsNavigateToDetailsActionFromJson, flightsBoundNavigationActionFromJson, flightsClickActionFragmentFromJson, flightsDialogCloseActionFragmentFromJson, multiItemSelectProductsFromJson);
        }
        C46471f.m146418a(reader, "analyticsList");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ClientActionFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analyticsList");
        C46463b.m146337a(C46463b.m146339c(C44748k.f179789a, true)).toJson(writer, customScalarAdapters, value.m140951b());
        if (value.getFlightsResourceLinkActionFragment() != null) {
            C44861pe.f180256a.toJson(writer, customScalarAdapters, value.getFlightsResourceLinkActionFragment());
        }
        if (value.getFlightsRedirectOrDialogFragment() != null) {
            C44783le.f179922a.toJson(writer, customScalarAdapters, value.getFlightsRedirectOrDialogFragment());
        }
        if (value.getFlightsSelectionActionFragment() != null) {
            C44824nf.f180070a.toJson(writer, customScalarAdapters, value.getFlightsSelectionActionFragment());
        }
        if (value.getInsuranceCriteriaFragment() != null) {
            C44626dg.f179333a.toJson(writer, customScalarAdapters, value.getInsuranceCriteriaFragment());
        }
        if (value.getFlightsSearchCriteriaChangeAction() != null) {
            C44744jf.f179775a.toJson(writer, customScalarAdapters, value.getFlightsSearchCriteriaChangeAction());
        }
        if (value.getFlightsNavigateToDetailsAction() != null) {
            C80728wa.f333660a.toJson(writer, customScalarAdapters, value.getFlightsNavigateToDetailsAction());
        }
        if (value.getFlightsBoundNavigationAction() != null) {
            C80449j4.f332646a.toJson(writer, customScalarAdapters, value.getFlightsBoundNavigationAction());
        }
        if (value.getFlightsClickActionFragment() != null) {
            C44694h4.f179572a.toJson(writer, customScalarAdapters, value.getFlightsClickActionFragment());
        }
        if (value.getFlightsDialogCloseActionFragment() != null) {
            C45041z4.f180922a.toJson(writer, customScalarAdapters, value.getFlightsDialogCloseActionFragment());
        }
        if (value.getMultiItemSelectProducts() != null) {
            C44725ig.f179718a.toJson(writer, customScalarAdapters, value.getMultiItemSelectProducts());
        }
    }
}
