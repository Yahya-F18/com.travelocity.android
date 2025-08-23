package ip1;

import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hp1.SmartFormTrackingData;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kp1.C41416a0;
import kp1.C41426f;
import kp1.C41442n;
import kp1.C41448q;
import kp1.InterfaceC41421c0;
import org.jetbrains.annotations.NotNull;
import p268gk.SmartFormSubSection;

/* compiled from: SmartFormSubSectionElementFactory.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JÓ\u0001\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0007\u001a\u00020\u00062\u001e\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000b0\t0\b2$\u0010\u000f\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000b0\t\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lip1/d;", "", "Lip1/b;", "fieldSetElementFactory", "<init>", "(Lip1/b;)V", "Lgk/f2$a;", "data", "Law3/s0;", "", "", "", "inputValueFlow", "Lkotlin/Function1;", "", "onMultipleValuesChange", "Lkotlin/Function0;", "resetErrorMessage", "onUserInteraction", "Lhp1/g;", "trackFormEvent", "onShowToast", "", "isCollapsibleModule", "getOnlyCountryCodeValue", "isPositiveValidationEnabled", "isMultiRoomBookingEnabled", "Lkp1/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lgk/f2$a;Law3/s0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;ZZ)Lkp1/c0;", "Lip1/b;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ip1.d */
/* loaded from: classes18.dex */
public final class C35296d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C35294b fieldSetElementFactory;

    public C35296d(@NotNull C35294b fieldSetElementFactory) {
        Intrinsics.checkNotNullParameter(fieldSetElementFactory, "fieldSetElementFactory");
        this.fieldSetElementFactory = fieldSetElementFactory;
    }

    /* renamed from: a */
    public final InterfaceC41421c0 m105516a(@NotNull SmartFormSubSection.Element data, @NotNull InterfaceC5625s0<? extends Map<String, ? extends List<String>>> inputValueFlow, @NotNull Function1<? super Map<String, ? extends List<String>>, Unit> onMultipleValuesChange, @NotNull Function0<Unit> resetErrorMessage, @NotNull Function0<Unit> onUserInteraction, @NotNull Function1<? super SmartFormTrackingData, Unit> trackFormEvent, @NotNull Function1<? super String, Unit> onShowToast, boolean isCollapsibleModule, @NotNull Function1<? super String, String> getOnlyCountryCodeValue, boolean isPositiveValidationEnabled, boolean isMultiRoomBookingEnabled) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        Intrinsics.checkNotNullParameter(onMultipleValuesChange, "onMultipleValuesChange");
        Intrinsics.checkNotNullParameter(resetErrorMessage, "resetErrorMessage");
        Intrinsics.checkNotNullParameter(onUserInteraction, "onUserInteraction");
        Intrinsics.checkNotNullParameter(trackFormEvent, "trackFormEvent");
        Intrinsics.checkNotNullParameter(onShowToast, "onShowToast");
        Intrinsics.checkNotNullParameter(getOnlyCountryCodeValue, "getOnlyCountryCodeValue");
        if (data.getSmartFormFieldSet() != null) {
            return new C41448q(data.getSmartFormFieldSet(), this.fieldSetElementFactory, isMultiRoomBookingEnabled, inputValueFlow);
        }
        if (data.getSmartFormInput() != null) {
            return new C35295c(this.fieldSetElementFactory.getSmartFormFieldFactory(), data.getSmartFormInput(), inputValueFlow, isPositiveValidationEnabled, this.fieldSetElementFactory.m105512a());
        }
        if (data.getSmartFormText() != null) {
            return null;
        }
        if (data.getSmartFormCard() != null) {
            return new C41426f(data.getSmartFormCard(), onMultipleValuesChange, inputValueFlow, onUserInteraction, trackFormEvent, this.fieldSetElementFactory.getSmartFormFieldFactory().getSessionId(), this.fieldSetElementFactory.getSmartFormFieldFactory().getCom.expedia.cars.utils.CarConstants.KEY_LINE_OF_BUSINESS java.lang.String(), onShowToast, isCollapsibleModule, isPositiveValidationEnabled, isMultiRoomBookingEnabled);
        }
        if (data.getSmartFormPrefillSelection() == null) {
            return null;
        }
        if (isCollapsibleModule) {
            return new C41442n(data.getSmartFormPrefillSelection(), onMultipleValuesChange, resetErrorMessage, inputValueFlow, trackFormEvent, getOnlyCountryCodeValue);
        }
        return new C41416a0(data.getSmartFormPrefillSelection(), onMultipleValuesChange, resetErrorMessage, inputValueFlow, trackFormEvent, null, 32, null);
    }
}
