package p289hf;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ie.C34123n;
import ie.EgdsOpenTravelerSelectorAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p240ff.C27075p;
import p240ff.EgdsOpenDatePickerAction;
import p380kf.C40362c;
import p380kf.UiAction;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EgdsSearchFormActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lhf/h;", "Lma/a;", "Lhf/g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lhf/g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lhf/g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hf.h */
/* loaded from: classes13.dex */
public final class C31991h implements InterfaceC46460a<EgdsSearchFormAction> {

    /* renamed from: a */
    @NotNull
    public static final C31991h f120250a = new C31991h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsSearchFormAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        UiAction uiActionM121258a;
        EgdsOpenTravelerSelectorAction egdsOpenTravelerSelectorActionM101643a;
        OpenTypeaheadAction openTypeaheadActionM94699a;
        EgdsOpenDatePickerAction egdsOpenDatePickerActionM80388a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EgdsSubmitSearchFormAction egdsSubmitSearchFormActionM94782a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("ActivityAddOfferToTripAction", "ActivityCloseDialogAction", "ActivityMultiItemTripUpdateAction", "ActivityOpenDialogAction", "ActivityOpenOffersModalAction", "ActivityPaginationAction", "ActivityRemoveOffersFromTripAction", "ActivityUpdateOfferInTripAction", "AgencyQuoteAction", "AirCreditWebAction", "BannerPlacementServiceUILinkAction", "CouponAndCreditAction", "CouponAndCreditChatbotAction", "CouponsAndCreditsSimpleAction", "CrossSellButtonAction", "CrossSellLinkAction", "CruiseAction", "DirectFeedbackOpenFormAction", "DirectFeedbackOpenNextPageAction", "DirectFeedbackOpenPreviousPageAction", "DirectFeedbackSubmitFormAction", "EGDSOpenDatePickerAction", "EGDSOpenTravelerSelectorAction", "EGDSSubmitSearchFormAction", "FlightsCreditSelectorOpenUIAction", "FlightsDialogCloseUIAction", "FlightsDialogTriggerUIAction", "MemberWalletBadge", "MemberWalletUIAction", "MishopDetailsUIAction", "MultiItemCrossSellUIButtonAction", "MultiItemCrossSellUICheckoutButtonAction", "MultiItemCrossSellUILinkAction", "OpenTypeaheadAction", "PaymentDialogButtonAction", "PriceInsightsCardDisclaimerToolTipAction", "PriceInsightsExistingDialogButtonAction", "PriceInsightsRetryTrackingDialogButtonAction", "ProfileAccountFormSubmitAction", "ProfileAddMembershipAction", "ProfileAddPassportAction", "ProfileFormSubmitAction", "ProfileLinkAction", "ProfileReloadAction", "ProfileRewardProgramFormAction", "ProfileUpdateMembershipAction", "ProfileUpdatePassportAction", "QuoteAction", "ShoppingSortAndFilterAction", "SupplyNavigationHeaderSearchTrigger", "TripsRetryOperationAction", "UIFlightAction", "UILinkAction", "WizardAdditionalUserInputRequiredAction", "WizardSubmitAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            uiActionM121258a = C40362c.f157045a.fromJson(reader, customScalarAdapters);
        } else {
            uiActionM121258a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSOpenTravelerSelectorAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsOpenTravelerSelectorActionM101643a = C34123n.f129584a.fromJson(reader, customScalarAdapters);
        } else {
            egdsOpenTravelerSelectorActionM101643a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("OpenTypeaheadAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            openTypeaheadActionM94699a = C31982c0.f120214a.fromJson(reader, customScalarAdapters);
        } else {
            openTypeaheadActionM94699a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSOpenDatePickerAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsOpenDatePickerActionM80388a = C27075p.f99272a.fromJson(reader, customScalarAdapters);
        } else {
            egdsOpenDatePickerActionM80388a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSSubmitSearchFormAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsSubmitSearchFormActionM94782a = C32011w.f120297a.fromJson(reader, customScalarAdapters);
        }
        return new EgdsSearchFormAction(strFromJson, uiActionM121258a, egdsOpenTravelerSelectorActionM101643a, openTypeaheadActionM94699a, egdsOpenDatePickerActionM80388a, egdsSubmitSearchFormActionM94782a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsSearchFormAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getUiAction() != null) {
            C40362c.f157045a.toJson(writer, customScalarAdapters, value.getUiAction());
        }
        if (value.getEgdsOpenTravelerSelectorAction() != null) {
            C34123n.f129584a.toJson(writer, customScalarAdapters, value.getEgdsOpenTravelerSelectorAction());
        }
        if (value.getOpenTypeaheadAction() != null) {
            C31982c0.f120214a.toJson(writer, customScalarAdapters, value.getOpenTypeaheadAction());
        }
        if (value.getEgdsOpenDatePickerAction() != null) {
            C27075p.f99272a.toJson(writer, customScalarAdapters, value.getEgdsOpenDatePickerAction());
        }
        if (value.getEgdsSubmitSearchFormAction() != null) {
            C32011w.f120297a.toJson(writer, customScalarAdapters, value.getEgdsSubmitSearchFormAction());
        }
    }
}
