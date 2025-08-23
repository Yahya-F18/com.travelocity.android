package jp1;

import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.checkout.common.SmartFormUnidentifiedField;
import hp1.SmartFormTrackingData;
import java.util.List;
import java.util.Map;
import jm1.C37256n;
import jm1.ValidationError;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p268gk.SmartFormCheckboxGroupInput;
import p268gk.SmartFormInput;
import p268gk.SmartFormPhoneNumberInput;
import p268gk.SmartFormRadioGroupInput;
import p268gk.SmartFormSelectInput;
import p268gk.SmartFormTextInput;
import pp1.C60778d;
import tz2.InterfaceC74589u;

/* compiled from: SmartFormFieldFactory.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0001\u0018\u00002\u00020\u0001B¯\u0001\u0012\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0004\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012 \u0010\u0017\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u0014\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\f¢\u0006\u0004\b\u0019\u0010\u001aJi\u0010$\u001a\u0004\u0018\u00010#2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u00012\u001e\u0010 \u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u001f0\u001e2\b\b\u0002\u0010!\u001a\u00020\u00162\u0014\b\u0002\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\f¢\u0006\u0004\b$\u0010%JS\u0010'\u001a\u0004\u0018\u00010#2\u0006\u0010\u001d\u001a\u00020&2\u001e\u0010 \u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u001f0\u001e2\u0006\u0010!\u001a\u00020\u00162\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\f¢\u0006\u0004\b'\u0010(R,\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010,R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b'\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0013\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b4\u00106\u001a\u0004\b7\u00108R.\u0010\u0017\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00109R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00100¨\u0006;"}, m122960d2 = {"Ljp1/h;", "", "Lkotlin/Function2;", "", "", "", "onValueChange", "Lkotlin/Function0;", "publishPrefillSignal", "Lpp1/d;", "smartFormValidationEngine", "onUserInteraction", "Lkotlin/Function1;", "Lhp1/g;", "trackFormEvent", "Ltz2/u;", "telemetryProvider", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "sessionId", "Lkotlin/Function3;", "Ljm1/b2;", "", "updateErrorFieldsState", "setFormFieldEntry", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lpp1/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ltz2/u;Lmd0/xx1;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;)V", "Lgk/b0$c;", "validations", "data", "Law3/s0;", "", "inputValueFlow", "isPositiveValidationEnabled", "autoFillMultiRoomFields", "Ljp1/e;", "d", "(Ljava/util/List;Ljava/lang/Object;Law3/s0;ZLkotlin/jvm/functions/Function1;)Ljp1/e;", "Lgk/b0;", "g", "(Lgk/b0;Law3/s0;ZLkotlin/jvm/functions/Function1;)Ljp1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function2;", "b", "Lkotlin/jvm/functions/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lpp1/d;", "e", "Lkotlin/jvm/functions/Function1;", PhoneLaunchActivity.TAG, "Ltz2/u;", "Lmd0/xx1;", "h", "()Lmd0/xx1;", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "Lkotlin/jvm/functions/Function3;", "j", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jp1.h */
/* loaded from: classes18.dex */
public final class C37734h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, List<String>, Unit> onValueChange;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> publishPrefillSignal;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C60778d smartFormValidationEngine;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onUserInteraction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<SmartFormTrackingData, Unit> trackFormEvent;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetryProvider;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final xx1 lineOfBusiness;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final String sessionId;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function3<String, ValidationError, Boolean, Unit> updateErrorFieldsState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> setFormFieldEntry;

    /* JADX WARN: Multi-variable type inference failed */
    public C37734h(@NotNull Function2<? super String, ? super List<String>, Unit> onValueChange, @NotNull Function0<Unit> publishPrefillSignal, @NotNull C60778d smartFormValidationEngine, @NotNull Function0<Unit> onUserInteraction, @NotNull Function1<? super SmartFormTrackingData, Unit> trackFormEvent, @NotNull InterfaceC74589u telemetryProvider, @NotNull xx1 lineOfBusiness, @NotNull String sessionId, @NotNull Function3<? super String, ? super ValidationError, ? super Boolean, Unit> updateErrorFieldsState, @NotNull Function1<? super String, Unit> setFormFieldEntry) {
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(publishPrefillSignal, "publishPrefillSignal");
        Intrinsics.checkNotNullParameter(smartFormValidationEngine, "smartFormValidationEngine");
        Intrinsics.checkNotNullParameter(onUserInteraction, "onUserInteraction");
        Intrinsics.checkNotNullParameter(trackFormEvent, "trackFormEvent");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(updateErrorFieldsState, "updateErrorFieldsState");
        Intrinsics.checkNotNullParameter(setFormFieldEntry, "setFormFieldEntry");
        this.onValueChange = onValueChange;
        this.publishPrefillSignal = publishPrefillSignal;
        this.smartFormValidationEngine = smartFormValidationEngine;
        this.onUserInteraction = onUserInteraction;
        this.trackFormEvent = trackFormEvent;
        this.telemetryProvider = telemetryProvider;
        this.lineOfBusiness = lineOfBusiness;
        this.sessionId = sessionId;
        this.updateErrorFieldsState = updateErrorFieldsState;
        this.setFormFieldEntry = setFormFieldEntry;
    }

    /* renamed from: c */
    public static final Unit m112956c() {
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static /* synthetic */ AbstractC37731e m112957e(C37734h c37734h, List list, Object obj, InterfaceC5625s0 interfaceC5625s0, boolean z14, Function1 function1, int i14, Object obj2) {
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        boolean z15 = z14;
        if ((i14 & 16) != 0) {
            function1 = new Function1() { // from class: jp1.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return C37734h.m112958f((String) obj3);
                }
            };
        }
        return c37734h.m112959d(list, obj, interfaceC5625s0, z15, function1);
    }

    /* renamed from: f */
    public static final Unit m112958f(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: d */
    public final AbstractC37731e m112959d(List<SmartFormInput.Validation> validations, Object data, @NotNull InterfaceC5625s0<? extends Map<String, ? extends List<String>>> inputValueFlow, boolean isPositiveValidationEnabled, @NotNull Function1<? super String, Unit> autoFillMultiRoomFields) {
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        Intrinsics.checkNotNullParameter(autoFillMultiRoomFields, "autoFillMultiRoomFields");
        if (data instanceof SmartFormTextInput) {
            return new C37750x((SmartFormTextInput) data, validations, this.smartFormValidationEngine, inputValueFlow, this.onValueChange, this.publishPrefillSignal, this.onUserInteraction, this.trackFormEvent, this.updateErrorFieldsState, this.setFormFieldEntry, isPositiveValidationEnabled, autoFillMultiRoomFields);
        }
        if (data instanceof SmartFormSelectInput) {
            return new C37743q(inputValueFlow, (SmartFormSelectInput) data, this.onValueChange, validations, this.smartFormValidationEngine, this.onUserInteraction, this.trackFormEvent, this.updateErrorFieldsState, this.setFormFieldEntry, this.sessionId, this.lineOfBusiness);
        }
        if (data instanceof SmartFormPhoneNumberInput) {
            SmartFormPhoneNumberInput smartFormPhoneNumberInput = (SmartFormPhoneNumberInput) data;
            return new C37737k(m112957e(this, validations, smartFormPhoneNumberInput.getPhoneNumber().getSmartFormTextInput(), inputValueFlow, isPositiveValidationEnabled, null, 16, null), m112957e(this, validations, smartFormPhoneNumberInput.getCountryCode().getSmartFormSelectInput(), inputValueFlow, false, null, 24, null), inputValueFlow, this.smartFormValidationEngine, this.updateErrorFieldsState, this.setFormFieldEntry);
        }
        if (data instanceof SmartFormCheckboxGroupInput) {
            return new C37729c((SmartFormCheckboxGroupInput) data, validations, inputValueFlow, this.smartFormValidationEngine, this.onValueChange, this.trackFormEvent, this.updateErrorFieldsState, this.setFormFieldEntry);
        }
        if (!(data instanceof SmartFormRadioGroupInput)) {
            return null;
        }
        return new C37740n((SmartFormRadioGroupInput) data, validations, inputValueFlow, this.smartFormValidationEngine, this.onValueChange, this.trackFormEvent, this.updateErrorFieldsState, this.setFormFieldEntry);
    }

    /* renamed from: g */
    public final AbstractC37731e m112960g(@NotNull SmartFormInput data, @NotNull InterfaceC5625s0<? extends Map<String, ? extends List<String>>> inputValueFlow, boolean isPositiveValidationEnabled, @NotNull Function1<? super String, Unit> autoFillMultiRoomFields) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        Intrinsics.checkNotNullParameter(autoFillMultiRoomFields, "autoFillMultiRoomFields");
        if (data.getInputComponent().getSmartFormTextInput() != null) {
            return m112959d(data.m90230c(), data.getInputComponent().getSmartFormTextInput(), inputValueFlow, isPositiveValidationEnabled, autoFillMultiRoomFields);
        }
        if (data.getInputComponent().getSmartFormCheckboxGroupInput() != null) {
            return m112957e(this, data.m90230c(), data.getInputComponent().getSmartFormCheckboxGroupInput(), inputValueFlow, false, null, 24, null);
        }
        if (data.getInputComponent().getSmartFormPhoneNumberInput() != null) {
            return m112957e(this, data.m90230c(), data.getInputComponent().getSmartFormPhoneNumberInput(), inputValueFlow, isPositiveValidationEnabled, null, 16, null);
        }
        if (data.getInputComponent().getSmartFormRadioGroupInput() != null) {
            return m112957e(this, data.m90230c(), data.getInputComponent().getSmartFormRadioGroupInput(), inputValueFlow, false, null, 24, null);
        }
        if (data.getInputComponent().getSmartFormSelectInput() != null) {
            return m112957e(this, data.m90230c(), data.getInputComponent().getSmartFormSelectInput(), inputValueFlow, false, null, 24, null);
        }
        C37256n.f143137a.m111427b(this.telemetryProvider, new SmartFormUnidentifiedField("smartform", null, null, this.sessionId, this.lineOfBusiness, data.getInputComponent().get__typename(), 6, null), null);
        return null;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public /* synthetic */ C37734h(Function2 function2, Function0 function0, C60778d c60778d, Function0 function02, Function1 function1, InterfaceC74589u interfaceC74589u, xx1 xx1Var, String str, Function3 function3, Function1 function12, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, (i14 & 2) != 0 ? new Function0() { // from class: jp1.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C37734h.m112956c();
            }
        } : function0, c60778d, function02, function1, interfaceC74589u, xx1Var, str, function3, function12);
    }
}
