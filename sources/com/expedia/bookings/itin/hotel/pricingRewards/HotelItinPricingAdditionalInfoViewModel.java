package com.expedia.bookings.itin.hotel.pricingRewards;

import androidx.view.InterfaceC4106k0;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.itin.common.ItinAdditionalInfoItem;
import com.expedia.bookings.itin.common.ItinPricingAdditionInfoViewModelInterface;
import com.expedia.bookings.itin.common.TaxesLabelProvider;
import com.expedia.bookings.itin.scopes.HasItinIdentifier;
import com.expedia.bookings.itin.scopes.HasItinRepo;
import com.expedia.bookings.itin.scopes.HasLifecycleOwner;
import com.expedia.bookings.itin.scopes.HasStringProvider;
import com.expedia.bookings.itin.tripstore.data.HotelPropertyInfo;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.PaymentsAndCreditFees;
import com.expedia.bookings.itin.tripstore.data.Rules;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: HotelItinPricingAdditionalInfoViewModel.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0016\b\u0000\u0010\u0005 \u0001*\u00020\u0001*\u00020\u0002*\u00020\u0003*\u00020\u00042\u00020\u0006B\u0017\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000fR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R&\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR'\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/itin/hotel/pricingRewards/HotelItinPricingAdditionalInfoViewModel;", "Lcom/expedia/bookings/itin/scopes/HasLifecycleOwner;", "Lcom/expedia/bookings/itin/scopes/HasStringProvider;", "Lcom/expedia/bookings/itin/scopes/HasItinRepo;", "Lcom/expedia/bookings/itin/scopes/HasItinIdentifier;", "S", "Lcom/expedia/bookings/itin/common/ItinPricingAdditionInfoViewModelInterface;", "scope", "Lcom/expedia/bookings/itin/common/TaxesLabelProvider;", "taxesLabelProvider", "<init>", "(Lcom/expedia/bookings/itin/scopes/HasLifecycleOwner;Lcom/expedia/bookings/itin/common/TaxesLabelProvider;)V", "Lcom/expedia/bookings/itin/scopes/HasLifecycleOwner;", "getScope", "()Lcom/expedia/bookings/itin/scopes/HasLifecycleOwner;", "Lcom/expedia/bookings/itin/common/TaxesLabelProvider;", "Lvt3/b;", "", "toolbarTitleSubject", "Lvt3/b;", "getToolbarTitleSubject", "()Lvt3/b;", "", "Lcom/expedia/bookings/itin/common/ItinAdditionalInfoItem;", "additionalInfoItemSubject", "getAdditionalInfoItemSubject", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "Landroidx/lifecycle/k0;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "Lcom/expedia/bookings/androidcommon/utils/LiveDataObserver;", "hotelObserver", "Landroidx/lifecycle/k0;", "getHotelObserver", "()Landroidx/lifecycle/k0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class HotelItinPricingAdditionalInfoViewModel<S extends HasLifecycleOwner & HasStringProvider & HasItinRepo & HasItinIdentifier> implements ItinPricingAdditionInfoViewModelInterface {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<List<ItinAdditionalInfoItem>> additionalInfoItemSubject;

    @NotNull
    private final InterfaceC4106k0<Itin> hotelObserver;

    @NotNull
    private final ItinIdentifier identifier;

    @NotNull
    private final S scope;

    @NotNull
    private final TaxesLabelProvider taxesLabelProvider;

    @NotNull
    private final C78332b<String> toolbarTitleSubject;

    public HotelItinPricingAdditionalInfoViewModel(@NotNull S scope, @NotNull TaxesLabelProvider taxesLabelProvider) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(taxesLabelProvider, "taxesLabelProvider");
        this.scope = scope;
        this.taxesLabelProvider = taxesLabelProvider;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.toolbarTitleSubject = c78332bM246056c;
        C78332b<List<ItinAdditionalInfoItem>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.additionalInfoItemSubject = c78332bM246056c2;
        this.identifier = scope.getIdentifier();
        InterfaceC4106k0<Itin> interfaceC4106k0 = new InterfaceC4106k0() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.a
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Object obj) {
                HotelItinPricingAdditionalInfoViewModel.hotelObserver$lambda$8(this.f48564d, (Itin) obj);
            }
        };
        this.hotelObserver = interfaceC4106k0;
        scope.getItinRepo().getLiveDataItin().m18669j(scope.getLifecycleOwner(), interfaceC4106k0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hotelObserver$lambda$8(HotelItinPricingAdditionalInfoViewModel hotelItinPricingAdditionalInfoViewModel, Itin itin) {
        List<String> extraGuestPolicies;
        List<String> occupancyPolicies;
        String taxesAndFeesInfo;
        List<String> mandatoryFees;
        List<String> fees;
        String noFeesStaticText;
        String paymentsHotelFeesAndDepositsDisclaimer;
        Intrinsics.checkNotNullParameter(itin, "itin");
        ItinHotel hotelMatchingUniqueIdOrFirstHotelIfPresent = TripExtensionsKt.getHotelMatchingUniqueIdOrFirstHotelIfPresent(itin, hotelItinPricingAdditionalInfoViewModel.identifier.getUniqueId());
        if (hotelMatchingUniqueIdOrFirstHotelIfPresent != null) {
            hotelItinPricingAdditionalInfoViewModel.getToolbarTitleSubject().onNext(hotelItinPricingAdditionalInfoViewModel.scope.getStrings().fetch(C9867R.string.itin_price_summary_additional_info_button_text));
            ArrayList arrayList = new ArrayList();
            StringBuilder sb4 = new StringBuilder();
            PaymentsAndCreditFees paymentsAndCreditFees = hotelMatchingUniqueIdOrFirstHotelIfPresent.getPaymentsAndCreditFees();
            HotelPropertyInfo hotelPropertyInfo = hotelMatchingUniqueIdOrFirstHotelIfPresent.getHotelPropertyInfo();
            if (paymentsAndCreditFees != null && (paymentsHotelFeesAndDepositsDisclaimer = paymentsAndCreditFees.getPaymentsHotelFeesAndDepositsDisclaimer()) != null) {
                sb4.append(paymentsHotelFeesAndDepositsDisclaimer);
            }
            if (paymentsAndCreditFees != null && (noFeesStaticText = paymentsAndCreditFees.getNoFeesStaticText()) != null) {
                sb4.append(noFeesStaticText);
            }
            if (hotelPropertyInfo != null && (fees = hotelPropertyInfo.getFees()) != null) {
                Iterator<T> it = fees.iterator();
                while (it.hasNext()) {
                    sb4.append((String) it.next());
                }
            }
            if (hotelPropertyInfo != null && (mandatoryFees = hotelPropertyInfo.getMandatoryFees()) != null) {
                Iterator<T> it4 = mandatoryFees.iterator();
                while (it4.hasNext()) {
                    sb4.append((String) it4.next());
                }
            }
            if (!StringsKt.m130339n0(sb4)) {
                String strFetch = hotelItinPricingAdditionalInfoViewModel.scope.getStrings().fetch(C9869R.string.f46950x22df39f1);
                String string = sb4.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                arrayList.add(new ItinAdditionalInfoItem(strFetch, string));
            }
            Rules rules = hotelMatchingUniqueIdOrFirstHotelIfPresent.getRules();
            StringBuilder sb5 = new StringBuilder();
            if (rules != null && (taxesAndFeesInfo = rules.getTaxesAndFeesInfo()) != null) {
                sb5.append(taxesAndFeesInfo);
            }
            if (!StringsKt.m130339n0(sb5)) {
                String taxesLabel$default = TaxesLabelProvider.DefaultImpls.getTaxesLabel$default(hotelItinPricingAdditionalInfoViewModel.taxesLabelProvider, Integer.valueOf(C9869R.string.itin_hotel_details_price_summary_additional_info_taxes_and_fees), null, hotelMatchingUniqueIdOrFirstHotelIfPresent.getPaymentModel(), 2, null);
                String string2 = sb5.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                arrayList.add(new ItinAdditionalInfoItem(taxesLabel$default, string2));
            }
            StringBuilder sb6 = new StringBuilder();
            if (rules != null && (occupancyPolicies = rules.getOccupancyPolicies()) != null) {
                Iterator<T> it5 = occupancyPolicies.iterator();
                while (it5.hasNext()) {
                    sb6.append((String) it5.next());
                }
            }
            if (rules != null && (extraGuestPolicies = rules.getExtraGuestPolicies()) != null) {
                Iterator<T> it6 = extraGuestPolicies.iterator();
                while (it6.hasNext()) {
                    sb6.append((String) it6.next());
                }
            }
            if (!StringsKt.m130339n0(sb6)) {
                String strFetch2 = hotelItinPricingAdditionalInfoViewModel.scope.getStrings().fetch(C9869R.string.f46951x2c54ad38);
                String string3 = sb6.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                arrayList.add(new ItinAdditionalInfoItem(strFetch2, string3));
            }
            if (arrayList.isEmpty()) {
                return;
            }
            hotelItinPricingAdditionalInfoViewModel.getAdditionalInfoItemSubject().onNext(arrayList);
        }
    }

    @Override // com.expedia.bookings.itin.common.ItinPricingAdditionInfoViewModelInterface
    @NotNull
    public C78332b<List<ItinAdditionalInfoItem>> getAdditionalInfoItemSubject() {
        return this.additionalInfoItemSubject;
    }

    @NotNull
    public final InterfaceC4106k0<Itin> getHotelObserver() {
        return this.hotelObserver;
    }

    @NotNull
    public final S getScope() {
        return this.scope;
    }

    @Override // com.expedia.bookings.itin.common.ItinPricingAdditionInfoViewModelInterface
    @NotNull
    public C78332b<String> getToolbarTitleSubject() {
        return this.toolbarTitleSubject;
    }
}
