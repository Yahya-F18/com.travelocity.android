package mp;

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
import mp.BagsClientActionFragment;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: BagsClientActionFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmp/c;", "Lma/a;", "Lmp/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmp/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmp/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.c */
/* loaded from: classes14.dex */
public final class C52699c implements InterfaceC46460a<BagsClientActionFragment> {

    /* renamed from: a */
    @NotNull
    public static final C52699c f211015a = new C52699c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "analyticsList", "egcsAnalytics");

    /* renamed from: c */
    public static final int f211017c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BagsClientActionFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        BagsClientActionFragment.OnFlightsTriggerDialogOrSheetAction onFlightsTriggerDialogOrSheetActionFromJson;
        BagsClientActionFragment.OnFlightsCreditSelectionAction onFlightsCreditSelectionActionFromJson;
        BagsClientActionFragment.OnFlightsResourceLinkAction onFlightsResourceLinkActionFromJson;
        BagsClientActionFragment.OnFlightsSelectionAction onFlightsSelectionActionFromJson;
        BagsClientActionFragment.OnFlightsSearchCriteriaChangeAction onFlightsSearchCriteriaChangeActionFromJson;
        BagsClientActionFragment.OnFlightsBoundNavigation onFlightsBoundNavigationFromJson;
        BagsClientActionFragment.OnFlightsNavigateToDetails onFlightsNavigateToDetailsFromJson;
        BagsClientActionFragment.OnMultiItemSelectProducts onMultiItemSelectProductsFromJson;
        BagsClientActionFragment.OnMultiItemSelectPackage onMultiItemSelectPackageFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        BagsClientActionFragment.OnInsuranceSwitchToggleAction onInsuranceSwitchToggleActionFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        List listFromJson = null;
        List listFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C52691b.f210981a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                listFromJson2 = C46463b.m146337a(C46463b.m146339c(C52707d.f211095a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsTriggerDialogOrSheetAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onFlightsTriggerDialogOrSheetActionFromJson = C52803p.f211494a.fromJson(reader, customScalarAdapters);
        } else {
            onFlightsTriggerDialogOrSheetActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsCreditSelectionAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onFlightsCreditSelectionActionFromJson = C52763k.f211315a.fromJson(reader, customScalarAdapters);
        } else {
            onFlightsCreditSelectionActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsResourceLinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onFlightsResourceLinkActionFromJson = C52779m.f211387a.fromJson(reader, customScalarAdapters);
        } else {
            onFlightsResourceLinkActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsSelectionAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onFlightsSelectionActionFromJson = C52795o.f211470a.fromJson(reader, customScalarAdapters);
        } else {
            onFlightsSelectionActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsSearchCriteriaChangeAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onFlightsSearchCriteriaChangeActionFromJson = C52787n.f211434a.fromJson(reader, customScalarAdapters);
        } else {
            onFlightsSearchCriteriaChangeActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsBoundNavigation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onFlightsBoundNavigationFromJson = C52755j.f211270a.fromJson(reader, customScalarAdapters);
        } else {
            onFlightsBoundNavigationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsNavigateToDetails"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onFlightsNavigateToDetailsFromJson = C52771l.f211363a.fromJson(reader, customScalarAdapters);
        } else {
            onFlightsNavigateToDetailsFromJson = null;
        }
        String str = strFromJson2;
        if (C46487n.m146445c(C46487n.m146453k("MultiItemSelectProducts"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onMultiItemSelectProductsFromJson = C52825s.f211598a.fromJson(reader, customScalarAdapters);
        } else {
            onMultiItemSelectProductsFromJson = null;
        }
        List list = listFromJson;
        if (C46487n.m146445c(C46487n.m146453k("MultiItemSelectPackage"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onMultiItemSelectPackageFromJson = C52818r.f211568a.fromJson(reader, customScalarAdapters);
        } else {
            onMultiItemSelectPackageFromJson = null;
        }
        BagsClientActionFragment.OnMultiItemSelectPackage onMultiItemSelectPackage = onMultiItemSelectPackageFromJson;
        if (C46487n.m146445c(C46487n.m146453k("InsuranceSwitchToggleAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onInsuranceSwitchToggleActionFromJson = C52811q.f211518a.fromJson(reader, customScalarAdapters);
        }
        if (list == null) {
            C46471f.m146418a(reader, "analyticsList");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 != null) {
            return new BagsClientActionFragment(strFromJson, str, list, listFromJson2, onFlightsTriggerDialogOrSheetActionFromJson, onFlightsCreditSelectionActionFromJson, onFlightsResourceLinkActionFromJson, onFlightsSelectionActionFromJson, onFlightsSearchCriteriaChangeActionFromJson, onFlightsBoundNavigationFromJson, onFlightsNavigateToDetailsFromJson, onMultiItemSelectProductsFromJson, onMultiItemSelectPackage, onInsuranceSwitchToggleActionFromJson);
        }
        C46471f.m146418a(reader, "egcsAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BagsClientActionFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analyticsList");
        C46463b.m146337a(C46463b.m146339c(C52691b.f210981a, true)).toJson(writer, customScalarAdapters, value.m165533b());
        writer.mo193593r0("egcsAnalytics");
        C46463b.m146337a(C46463b.m146339c(C52707d.f211095a, true)).toJson(writer, customScalarAdapters, value.m165534c());
        if (value.getOnFlightsTriggerDialogOrSheetAction() != null) {
            C52803p.f211494a.toJson(writer, customScalarAdapters, value.getOnFlightsTriggerDialogOrSheetAction());
        }
        if (value.getOnFlightsCreditSelectionAction() != null) {
            C52763k.f211315a.toJson(writer, customScalarAdapters, value.getOnFlightsCreditSelectionAction());
        }
        if (value.getOnFlightsResourceLinkAction() != null) {
            C52779m.f211387a.toJson(writer, customScalarAdapters, value.getOnFlightsResourceLinkAction());
        }
        if (value.getOnFlightsSelectionAction() != null) {
            C52795o.f211470a.toJson(writer, customScalarAdapters, value.getOnFlightsSelectionAction());
        }
        if (value.getOnFlightsSearchCriteriaChangeAction() != null) {
            C52787n.f211434a.toJson(writer, customScalarAdapters, value.getOnFlightsSearchCriteriaChangeAction());
        }
        if (value.getOnFlightsBoundNavigation() != null) {
            C52755j.f211270a.toJson(writer, customScalarAdapters, value.getOnFlightsBoundNavigation());
        }
        if (value.getOnFlightsNavigateToDetails() != null) {
            C52771l.f211363a.toJson(writer, customScalarAdapters, value.getOnFlightsNavigateToDetails());
        }
        if (value.getOnMultiItemSelectProducts() != null) {
            C52825s.f211598a.toJson(writer, customScalarAdapters, value.getOnMultiItemSelectProducts());
        }
        if (value.getOnMultiItemSelectPackage() != null) {
            C52818r.f211568a.toJson(writer, customScalarAdapters, value.getOnMultiItemSelectPackage());
        }
        if (value.getOnInsuranceSwitchToggleAction() != null) {
            C52811q.f211518a.toJson(writer, customScalarAdapters, value.getOnInsuranceSwitchToggleAction());
        }
    }
}
