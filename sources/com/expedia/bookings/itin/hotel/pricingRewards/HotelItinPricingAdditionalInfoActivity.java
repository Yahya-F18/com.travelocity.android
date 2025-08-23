package com.expedia.bookings.itin.hotel.pricingRewards;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.itin.common.ItinPricingAdditionalInfoView;
import com.expedia.bookings.itin.common.TaxesLabelProvider;
import com.expedia.bookings.itin.scopes.HotelPricingAdditionalInfoScope;
import com.expedia.bookings.itin.utils.navigation.Intentable;
import com.expedia.bookings.itin.utils.navigation.ItinActivity;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifierGsonParserInterface;
import com.expedia.bookings.utils.KotterKnifeKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: HotelItinPricingAdditionalInfoActivity.kt */
@Deprecated
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0012@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/itin/hotel/pricingRewards/HotelItinPricingAdditionalInfoActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "Lcom/expedia/bookings/itin/utils/navigation/ItinActivity;", "<init>", "()V", "additionalInfoView", "Lcom/expedia/bookings/itin/common/ItinPricingAdditionalInfoView;", "getAdditionalInfoView", "()Lcom/expedia/bookings/itin/common/ItinPricingAdditionalInfoView;", "additionalInfoView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "value", "Lcom/expedia/bookings/itin/scopes/HotelPricingAdditionalInfoScope;", "scope", "getScope", "()Lcom/expedia/bookings/itin/scopes/HotelPricingAdditionalInfoScope;", "setScope", "(Lcom/expedia/bookings/itin/scopes/HotelPricingAdditionalInfoScope;)V", "Lcom/expedia/bookings/itin/common/TaxesLabelProvider;", "taxesLabelProvider", "getTaxesLabelProvider", "()Lcom/expedia/bookings/itin/common/TaxesLabelProvider;", "setTaxesLabelProvider", "(Lcom/expedia/bookings/itin/common/TaxesLabelProvider;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HotelItinPricingAdditionalInfoActivity extends AbstractAppCompatActivity implements ItinActivity {

    /* renamed from: additionalInfoView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty additionalInfoView = KotterKnifeKt.bindView(this, C9869R.id.itin_addtional_info_view);
    public HotelPricingAdditionalInfoScope scope;
    public TaxesLabelProvider taxesLabelProvider;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingAdditionalInfoActivity.class, "additionalInfoView", "getAdditionalInfoView()Lcom/expedia/bookings/itin/common/ItinPricingAdditionalInfoView;", 0))};

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: HotelItinPricingAdditionalInfoActivity.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/itin/hotel/pricingRewards/HotelItinPricingAdditionalInfoActivity$Companion;", "Lcom/expedia/bookings/itin/utils/navigation/Intentable;", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "itinIdentifierGsonParser", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifierGsonParserInterface;", "shouldFetchLatest", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion implements Intentable {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // com.expedia.bookings.itin.utils.navigation.Intentable
        @NotNull
        public Intent createIntent(@NotNull Context context, @NotNull ItinIdentifier itinIdentifier, @NotNull ItinIdentifierGsonParserInterface itinIdentifierGsonParser, boolean shouldFetchLatest) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
            Intrinsics.checkNotNullParameter(itinIdentifierGsonParser, "itinIdentifierGsonParser");
            Intent intent = new Intent(context, (Class<?>) HotelItinPricingAdditionalInfoActivity.class);
            intent.putExtra("ITIN_IDENTIFIER", itinIdentifierGsonParser.toJson(itinIdentifier));
            return intent;
        }

        private Companion() {
        }
    }

    @NotNull
    public final ItinPricingAdditionalInfoView getAdditionalInfoView() {
        return (ItinPricingAdditionalInfoView) this.additionalInfoView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final HotelPricingAdditionalInfoScope getScope() {
        HotelPricingAdditionalInfoScope hotelPricingAdditionalInfoScope = this.scope;
        if (hotelPricingAdditionalInfoScope != null) {
            return hotelPricingAdditionalInfoScope;
        }
        Intrinsics.m123828w("scope");
        return null;
    }

    @NotNull
    public final TaxesLabelProvider getTaxesLabelProvider() {
        TaxesLabelProvider taxesLabelProvider = this.taxesLabelProvider;
        if (taxesLabelProvider != null) {
            return taxesLabelProvider;
        }
        Intrinsics.m123828w("taxesLabelProvider");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C9869R.layout.activity_itin_additional_info);
        getAdditionalInfoView().setViewModel(new HotelItinPricingAdditionalInfoViewModel(getScope(), getTaxesLabelProvider()));
        getAdditionalInfoView().getToolbarViewModel().getNavigationBackPressedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingAdditionalInfoActivity.onCreate.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelItinPricingAdditionalInfoActivity.this.finish();
            }
        });
        getScope().getItinRepo().getInvalidDataSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingAdditionalInfoActivity.onCreate.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelItinPricingAdditionalInfoActivity.this.finish();
            }
        });
    }

    public final void setScope(@NotNull HotelPricingAdditionalInfoScope hotelPricingAdditionalInfoScope) {
        Intrinsics.checkNotNullParameter(hotelPricingAdditionalInfoScope, "<set-?>");
        this.scope = hotelPricingAdditionalInfoScope;
    }

    public final void setTaxesLabelProvider(@NotNull TaxesLabelProvider taxesLabelProvider) {
        Intrinsics.checkNotNullParameter(taxesLabelProvider, "<set-?>");
        this.taxesLabelProvider = taxesLabelProvider;
    }
}
