package com.expedia.bookings.itin.car.pricingRewards;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogDisplayState;
import com.expedia.bookings.itin.utils.navigation.Intentable;
import com.expedia.bookings.itin.utils.navigation.ItinActivity;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifierGsonParserInterface;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarItinPricingAdditionalInfoActivity.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0014J\b\u0010%\u001a\u00020\"H\u0002J\b\u0010&\u001a\u00020\"H\u0002J\b\u0010'\u001a\u00020\"H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR\u001b\u0010\u000e\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u000f\u0010\bR\u001b\u0010\u0011\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0012\u0010\bR\u001b\u0010\u0014\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0015\u0010\bR\u001b\u0010\u0017\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u0018\u0010\bR$\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001b@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingAdditionalInfoActivity;", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogActivity;", "Lcom/expedia/bookings/itin/utils/navigation/ItinActivity;", "<init>", "()V", "lateFeesHeader", "Lcom/eg/android/ui/components/TextView;", "getLateFeesHeader", "()Lcom/eg/android/ui/components/TextView;", "lateFeesHeader$delegate", "Lkotlin/properties/ReadOnlyProperty;", "lateFeesContent", "getLateFeesContent", "lateFeesContent$delegate", "chargesForRefuelingHeader", "getChargesForRefuelingHeader", "chargesForRefuelingHeader$delegate", "chargesForRefuelingContent", "getChargesForRefuelingContent", "chargesForRefuelingContent$delegate", "additionalChargesOrRestrictionsHeader", "getAdditionalChargesOrRestrictionsHeader", "additionalChargesOrRestrictionsHeader$delegate", "additionalChargesOrRestrictionsContent", "getAdditionalChargesOrRestrictionsContent", "additionalChargesOrRestrictionsContent$delegate", "value", "Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingAdditionInfoViewModel;", "vm", "getVm", "()Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingAdditionInfoViewModel;", "setVm", "(Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingAdditionInfoViewModel;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setLateFeesSection", "setChargesForRefuelingSection", "setAdditionalChargesOrRestrictionsSection", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarItinPricingAdditionalInfoActivity extends UDSFullScreenDialogActivity implements ItinActivity {
    public CarItinPricingAdditionInfoViewModel vm;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(CarItinPricingAdditionalInfoActivity.class, "lateFeesHeader", "getLateFeesHeader()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingAdditionalInfoActivity.class, "lateFeesContent", "getLateFeesContent()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingAdditionalInfoActivity.class, "chargesForRefuelingHeader", "getChargesForRefuelingHeader()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingAdditionalInfoActivity.class, "chargesForRefuelingContent", "getChargesForRefuelingContent()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingAdditionalInfoActivity.class, "additionalChargesOrRestrictionsHeader", "getAdditionalChargesOrRestrictionsHeader()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingAdditionalInfoActivity.class, "additionalChargesOrRestrictionsContent", "getAdditionalChargesOrRestrictionsContent()Lcom/eg/android/ui/components/TextView;", 0))};

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* renamed from: lateFeesHeader$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty lateFeesHeader = KotterKnifeKt.bindView(this, C9867R.id.late_fees_header);

    /* renamed from: lateFeesContent$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty lateFeesContent = KotterKnifeKt.bindView(this, C9867R.id.late_fees_content);

    /* renamed from: chargesForRefuelingHeader$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty chargesForRefuelingHeader = KotterKnifeKt.bindView(this, C9867R.id.charges_for_refueling_header);

    /* renamed from: chargesForRefuelingContent$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty chargesForRefuelingContent = KotterKnifeKt.bindView(this, C9867R.id.charges_for_refueling_content);

    /* renamed from: additionalChargesOrRestrictionsHeader$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty additionalChargesOrRestrictionsHeader = KotterKnifeKt.bindView(this, C9867R.id.additional_charges_or_restrictions_header);

    /* renamed from: additionalChargesOrRestrictionsContent$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty additionalChargesOrRestrictionsContent = KotterKnifeKt.bindView(this, C9867R.id.additional_charges_or_restrictions_content);

    /* compiled from: CarItinPricingAdditionalInfoActivity.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingAdditionalInfoActivity$Companion;", "Lcom/expedia/bookings/itin/utils/navigation/Intentable;", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "itinIdentifierGsonParser", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifierGsonParserInterface;", "shouldFetchLatest", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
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
            Intent intent = new Intent(context, (Class<?>) CarItinPricingAdditionalInfoActivity.class);
            intent.putExtra(UDSFullScreenDialogActivity.DISPLAY_STATE, UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR);
            intent.putExtra("ITIN_IDENTIFIER", itinIdentifierGsonParser.toJson(itinIdentifier));
            return intent;
        }

        private Companion() {
        }
    }

    private final void setAdditionalChargesOrRestrictionsSection() {
        getVm().setAdditionalChargesHeaderContentCompletion(new Function1() { // from class: com.expedia.bookings.itin.car.pricingRewards.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinPricingAdditionalInfoActivity.setAdditionalChargesOrRestrictionsSection$lambda$2(this.f48456d, (CharSequence) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setAdditionalChargesOrRestrictionsSection$lambda$2(CarItinPricingAdditionalInfoActivity carItinPricingAdditionalInfoActivity, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!StringsKt.m130339n0(it)) {
            carItinPricingAdditionalInfoActivity.getAdditionalChargesOrRestrictionsContent().setMovementMethod(LinkMovementMethod.getInstance());
            TextViewExtensionsKt.setTextAndVisibility(carItinPricingAdditionalInfoActivity.getAdditionalChargesOrRestrictionsHeader(), carItinPricingAdditionalInfoActivity.getVm().getAdditionalChargesHeaderText());
            TextViewExtensionsKt.setTextAndVisibility(carItinPricingAdditionalInfoActivity.getAdditionalChargesOrRestrictionsContent(), it);
        }
        return Unit.f159932a;
    }

    private final void setChargesForRefuelingSection() {
        getVm().setChargesForRefuelingContentTextCompletion(new Function1() { // from class: com.expedia.bookings.itin.car.pricingRewards.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinPricingAdditionalInfoActivity.setChargesForRefuelingSection$lambda$1(this.f48455d, (CharSequence) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setChargesForRefuelingSection$lambda$1(CarItinPricingAdditionalInfoActivity carItinPricingAdditionalInfoActivity, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!StringsKt.m130339n0(it)) {
            carItinPricingAdditionalInfoActivity.getChargesForRefuelingContent().setMovementMethod(LinkMovementMethod.getInstance());
            TextViewExtensionsKt.setTextAndVisibility(carItinPricingAdditionalInfoActivity.getChargesForRefuelingHeader(), carItinPricingAdditionalInfoActivity.getVm().getChargesForRefuelingHeaderText());
            TextViewExtensionsKt.setTextAndVisibility(carItinPricingAdditionalInfoActivity.getChargesForRefuelingContent(), it);
        }
        return Unit.f159932a;
    }

    private final void setLateFeesSection() {
        getVm().setLateFeesContentTextCompletion(new Function1() { // from class: com.expedia.bookings.itin.car.pricingRewards.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinPricingAdditionalInfoActivity.setLateFeesSection$lambda$0(this.f48457d, (CharSequence) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setLateFeesSection$lambda$0(CarItinPricingAdditionalInfoActivity carItinPricingAdditionalInfoActivity, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!StringsKt.m130339n0(it)) {
            carItinPricingAdditionalInfoActivity.getLateFeesContent().setMovementMethod(LinkMovementMethod.getInstance());
            TextViewExtensionsKt.setTextAndVisibility(carItinPricingAdditionalInfoActivity.getLateFeesContent(), it);
            TextViewExtensionsKt.setTextAndVisibility(carItinPricingAdditionalInfoActivity.getLateFeesHeader(), carItinPricingAdditionalInfoActivity.getVm().getLateFeesHeaderText());
        }
        return Unit.f159932a;
    }

    @NotNull
    public final TextView getAdditionalChargesOrRestrictionsContent() {
        return (TextView) this.additionalChargesOrRestrictionsContent.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final TextView getAdditionalChargesOrRestrictionsHeader() {
        return (TextView) this.additionalChargesOrRestrictionsHeader.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final TextView getChargesForRefuelingContent() {
        return (TextView) this.chargesForRefuelingContent.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final TextView getChargesForRefuelingHeader() {
        return (TextView) this.chargesForRefuelingHeader.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final TextView getLateFeesContent() {
        return (TextView) this.lateFeesContent.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getLateFeesHeader() {
        return (TextView) this.lateFeesHeader.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final CarItinPricingAdditionInfoViewModel getVm() {
        CarItinPricingAdditionInfoViewModel carItinPricingAdditionInfoViewModel = this.vm;
        if (carItinPricingAdditionInfoViewModel != null) {
            return carItinPricingAdditionInfoViewModel;
        }
        Intrinsics.m123828w("vm");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C9867R.layout.car_itin_pricing_additional_information_activity);
        setToolbarTitle(getVm().getToolbarTitle());
        setLateFeesSection();
        setChargesForRefuelingSection();
        setAdditionalChargesOrRestrictionsSection();
    }

    public final void setVm(@NotNull CarItinPricingAdditionInfoViewModel carItinPricingAdditionInfoViewModel) {
        Intrinsics.checkNotNullParameter(carItinPricingAdditionInfoViewModel, "<set-?>");
        this.vm = carItinPricingAdditionInfoViewModel;
    }
}
