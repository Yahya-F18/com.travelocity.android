package kp1;

import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hp1.SmartFormTrackingData;
import ip1.C35294b;
import ip1.C35295c;
import ip1.C35296d;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p268gk.SmartFormMergeToggle;
import p268gk.SmartFormSection;

/* compiled from: SmartFormSectionElementFactory.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jý\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0007\u001a\u00020\u00062\u001e\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000b0\t0\b2$\u0010\u000f\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000b0\t\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\u0019\u001a\u00020\u00162\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\u0006\u0010\u001b\u001a\u00020\u00162\u0018\u0010\u001d\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u000b\u0012\u0004\u0012\u00020\u000e0\rH\u0000¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lkp1/f0;", "", "Lip1/b;", "fieldSetElementFactory", "<init>", "(Lip1/b;)V", "Lgk/q1$a;", "data", "Law3/s0;", "", "", "", "inputValueFlow", "Lkotlin/Function1;", "", "onMultipleValuesChange", "Lkotlin/Function0;", "resetErrorMessage", "onUserInteraction", "Lhp1/g;", "trackFormEvent", "onShowToast", "", "isCollapsibleModule", "getOnlyCountryCodeValue", "isPositiveValidationEnabled", "publishPrefillSignal", "isMultiRoomBookingEnabled", "Lgk/g0$a;", "updateMultiRoomMappingList", "Lkp1/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lgk/q1$a;Law3/s0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;)Lkp1/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lip1/b;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kp1.f0 */
/* loaded from: classes18.dex */
public final class C41427f0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C35294b fieldSetElementFactory;

    public C41427f0(@NotNull C35294b fieldSetElementFactory) {
        Intrinsics.checkNotNullParameter(fieldSetElementFactory, "fieldSetElementFactory");
        this.fieldSetElementFactory = fieldSetElementFactory;
    }

    /* renamed from: e */
    public static final Unit m130610e() {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m130611f() {
        return Unit.f159932a;
    }

    /* renamed from: c */
    public final InterfaceC41421c0 m130612c(@NotNull SmartFormSection.Element data, @NotNull InterfaceC5625s0<? extends Map<String, ? extends List<String>>> inputValueFlow, @NotNull Function1<? super Map<String, ? extends List<String>>, Unit> onMultipleValuesChange, @NotNull Function0<Unit> resetErrorMessage, @NotNull Function0<Unit> onUserInteraction, @NotNull Function1<? super SmartFormTrackingData, Unit> trackFormEvent, @NotNull Function1<? super String, Unit> onShowToast, boolean isCollapsibleModule, @NotNull Function1<? super String, String> getOnlyCountryCodeValue, boolean isPositiveValidationEnabled, @NotNull Function0<Unit> publishPrefillSignal, boolean isMultiRoomBookingEnabled, @NotNull Function1<? super List<SmartFormMergeToggle.DataMapping>, Unit> updateMultiRoomMappingList) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        Intrinsics.checkNotNullParameter(onMultipleValuesChange, "onMultipleValuesChange");
        Intrinsics.checkNotNullParameter(resetErrorMessage, "resetErrorMessage");
        Intrinsics.checkNotNullParameter(onUserInteraction, "onUserInteraction");
        Intrinsics.checkNotNullParameter(trackFormEvent, "trackFormEvent");
        Intrinsics.checkNotNullParameter(onShowToast, "onShowToast");
        Intrinsics.checkNotNullParameter(getOnlyCountryCodeValue, "getOnlyCountryCodeValue");
        Intrinsics.checkNotNullParameter(publishPrefillSignal, "publishPrefillSignal");
        Intrinsics.checkNotNullParameter(updateMultiRoomMappingList, "updateMultiRoomMappingList");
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
        if (data.getSmartFormPrefillSelection() != null) {
            return isCollapsibleModule ? new C41442n(data.getSmartFormPrefillSelection(), onMultipleValuesChange, resetErrorMessage, inputValueFlow, trackFormEvent, getOnlyCountryCodeValue) : new C41416a0(data.getSmartFormPrefillSelection(), onMultipleValuesChange, resetErrorMessage, inputValueFlow, trackFormEvent, publishPrefillSignal);
        }
        if (data.getSmartFormSubSection() != null) {
            if (isMultiRoomBookingEnabled) {
                return new C41417a1(data.getSmartFormSubSection(), new C35296d(this.fieldSetElementFactory), inputValueFlow, onMultipleValuesChange, resetErrorMessage, trackFormEvent, isCollapsibleModule, isPositiveValidationEnabled, getOnlyCountryCodeValue, onUserInteraction, onShowToast, true);
            }
            return null;
        }
        if (data.getSmartFormMergeToggle() != null) {
            updateMultiRoomMappingList.invoke(data.getSmartFormMergeToggle().m90302a());
        }
        return null;
    }
}
