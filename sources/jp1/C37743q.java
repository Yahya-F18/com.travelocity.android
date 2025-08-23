package jp1;

import android.annotation.SuppressLint;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3107c;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.checkout.common.BreadCrumbLogEvent;
import hp1.EnumC32703h;
import hp1.FormAttributes;
import hp1.SmartFormTrackingData;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jm1.C37256n;
import jm1.ValidationError;
import kotlin.C53513x2;
import kotlin.C75354a;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xx1;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p268gk.SmartFormInput;
import p268gk.SmartFormSelectInput;
import p268gk.SmartFormSelectInputOption;
import p662v4.C77246a;
import pp1.C60778d;
import rz2.C66903q;
import sb3.Option;
import tz2.InterfaceC74589u;

/* compiled from: SmartFormSelectInputField.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u0000 H2\u00020\u0001:\u0001IBÓ\u0001\u0012\u001e\u0010\u0006\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00030\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n0\u0012\u0012 \u0010\u0018\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\n0\u0015\u0012\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0012\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001fH\u0017¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R4\u0010\u0018\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\n0\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R/\u0010G\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010?8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006J"}, m122960d2 = {"Ljp1/q;", "Ljp1/e;", "Law3/s0;", "", "", "", "inputValueFlow", "Lgk/u1;", "data", "Lkotlin/Function2;", "", "onValueChange", "Lgk/b0$c;", "validations", "Lpp1/d;", "smartFormValidationEngine", "Lkotlin/Function0;", "onUserInteraction", "Lkotlin/Function1;", "Lhp1/g;", "trackFormEvent", "Lkotlin/Function3;", "Ljm1/b2;", "", "updateErrorFieldsState", "setFormFieldEntry", "sessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "<init>", "(Law3/s0;Lgk/u1;Lkotlin/jvm/functions/Function2;Ljava/util/List;Lpp1/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lmd0/xx1;)V", "Landroidx/compose/ui/Modifier;", "modifier", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "value", "F", "(Ljava/lang/String;)V", "Lgk/u1$b;", "C", "(Ljava/lang/String;)Lgk/u1$b;", "Lgk/y1;", "option", "G", "(Lgk/y1;)V", "Ltz2/u;", "telemetryProvider", "E", "(Ljava/lang/String;Ltz2/u;)V", "q", "Lgk/u1;", "r", "Lkotlin/jvm/functions/Function0;", "s", "Lkotlin/jvm/functions/Function1;", "t", "Lkotlin/jvm/functions/Function3;", "l", "()Lkotlin/jvm/functions/Function3;", "u", "Ljava/lang/String;", Defaults.ABLY_VERSION_PARAM, "Lmd0/xx1;", "Lsb3/t;", "<set-?>", "w", "Ln0/i1;", "D", "()Lsb3/t;", "H", "(Lsb3/t;)V", "selectedOption", "x", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jp1.q */
/* loaded from: classes18.dex */
public final class C37743q extends AbstractC37731e {

    /* renamed from: y */
    public static final int f144895y = 8;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final SmartFormSelectInput data;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onUserInteraction;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Function1<SmartFormTrackingData, Unit> trackFormEvent;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Function3<String, ValidationError, Boolean, Unit> updateErrorFieldsState;

    /* renamed from: u, reason: from kotlin metadata */
    public final String sessionId;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final xx1 lineOfBusiness;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 selectedOption;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C37743q(@NotNull InterfaceC5625s0<? extends Map<String, ? extends List<String>>> inputValueFlow, @NotNull SmartFormSelectInput data, @NotNull Function2<? super String, ? super List<String>, Unit> onValueChange, List<SmartFormInput.Validation> list, @NotNull C60778d smartFormValidationEngine, @NotNull Function0<Unit> onUserInteraction, @NotNull Function1<? super SmartFormTrackingData, Unit> trackFormEvent, @NotNull Function3<? super String, ? super ValidationError, ? super Boolean, Unit> updateErrorFieldsState, @NotNull Function1<? super String, Unit> setFormFieldEntry, String str, @NotNull xx1 lineOfBusiness) {
        super(data.getInputId(), null, list, inputValueFlow, smartFormValidationEngine, false, onValueChange, trackFormEvent, data.getSelectRequired(), updateErrorFieldsState, 34, null);
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(smartFormValidationEngine, "smartFormValidationEngine");
        Intrinsics.checkNotNullParameter(onUserInteraction, "onUserInteraction");
        Intrinsics.checkNotNullParameter(trackFormEvent, "trackFormEvent");
        Intrinsics.checkNotNullParameter(updateErrorFieldsState, "updateErrorFieldsState");
        Intrinsics.checkNotNullParameter(setFormFieldEntry, "setFormFieldEntry");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        this.data = data;
        this.onUserInteraction = onUserInteraction;
        this.trackFormEvent = trackFormEvent;
        this.updateErrorFieldsState = updateErrorFieldsState;
        this.sessionId = str;
        this.lineOfBusiness = lineOfBusiness;
        setFormFieldEntry.invoke(getInputId());
        this.selectedOption = C53513x2.m167685f(null, null, 2, null);
    }

    /* renamed from: A */
    public static final Unit m112975A(C37743q c37743q, InterfaceC3114f0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c37743q.onUserInteraction.invoke();
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m112976B(C37743q c37743q, InterfaceC74589u interfaceC74589u, Option option) {
        Intrinsics.checkNotNullParameter(option, "option");
        c37743q.m112982F(option.getLabel());
        Function1<SmartFormTrackingData, Unit> function1 = c37743q.trackFormEvent;
        EnumC32703h enumC32703h = EnumC32703h.f122980k;
        String selectLabel = c37743q.data.getSelectLabel();
        SmartFormSelectInput.AnalyticsData analyticsData = c37743q.data.getAnalyticsData();
        function1.invoke(new SmartFormTrackingData(enumC32703h, null, null, new FormAttributes(null, null, analyticsData != null ? analyticsData.getFieldName() : null, Boolean.valueOf(c37743q.data.getSelectRequired()), null, 19, null), selectLabel, null, null, null, null, null, 998, null));
        c37743q.m112981E(option.getIdentifier(), interfaceC74589u);
        c37743q.m112943j().invoke(C41062e.m123518e(option.getLabel()));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public final SmartFormSelectInput.Option m112979C(String value) {
        Object obj;
        Object next;
        SmartFormSelectInputOption smartFormSelectInputOption;
        Iterator<T> it = this.data.m90492d().iterator();
        do {
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            SmartFormSelectInput.Option option = (SmartFormSelectInput.Option) next;
            SmartFormSelectInputOption smartFormSelectInputOption2 = option.getSmartFormSelectInputOption();
            if (Intrinsics.m123810e(smartFormSelectInputOption2 != null ? smartFormSelectInputOption2.getValue() : null, value)) {
                break;
            }
            smartFormSelectInputOption = option.getSmartFormSelectInputOption();
        } while (!Intrinsics.m123810e(smartFormSelectInputOption != null ? smartFormSelectInputOption.getLabel() : null, value));
        obj = next;
        return (SmartFormSelectInput.Option) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D */
    public final Option m112980D() {
        return (Option) this.selectedOption.getValue();
    }

    /* renamed from: E */
    public final void m112981E(String data, InterfaceC74589u telemetryProvider) {
        C37256n c37256n = C37256n.f143137a;
        String str = this.sessionId;
        if (str == null) {
            str = "";
        }
        c37256n.m111428d(telemetryProvider, new BreadCrumbLogEvent("smartform", "smartform_country_code_updated", null, str, this.lineOfBusiness, C41076s.m123584f(TuplesKt.m122991a("contact:phone:country_code", data)), 4, null));
    }

    /* renamed from: F */
    public final void m112982F(String value) {
        SmartFormSelectInput.Option optionM112979C;
        if (value == null || (optionM112979C = m112979C(value)) == null) {
            return;
        }
        m112983G(optionM112979C.getSmartFormSelectInputOption());
    }

    /* renamed from: G */
    public final void m112983G(SmartFormSelectInputOption option) {
        if (option != null) {
            m112984H(new Option(option.getShortLabel(), option.getValue()));
        }
    }

    /* renamed from: H */
    public final void m112984H(Option option) {
        this.selectedOption.setValue(option);
    }

    @Override // jp1.AbstractC37731e
    @SuppressLint({"UnrememberedMutableState"})
    /* renamed from: b */
    public void mo112930b(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        SmartFormSelectInputOption smartFormSelectInputOption;
        String label;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(-900884188);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-900884188, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.field.SmartFormSelectInputField.Content (SmartFormSelectInputField.kt:65)");
        }
        super.mo112930b(modifier, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT);
        List list = (List) ((Map) C77246a.m242495c(m112942i(), null, null, null, interfaceC3048a, 0, 7).getValue()).get(getInputId());
        final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
        String str = list != null ? (String) CollectionsKt.firstOrNull(list) : null;
        if (str == null || str.length() == 0) {
            Iterator<T> it = this.data.m90492d().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                SmartFormSelectInputOption smartFormSelectInputOption2 = ((SmartFormSelectInput.Option) next).getSmartFormSelectInputOption();
                if (smartFormSelectInputOption2 != null ? Intrinsics.m123810e(smartFormSelectInputOption2.getSelected(), Boolean.TRUE) : false) {
                    break;
                }
            }
            SmartFormSelectInput.Option option = (SmartFormSelectInput.Option) next;
            if (option != null && (smartFormSelectInputOption = option.getSmartFormSelectInputOption()) != null && (label = smartFormSelectInputOption.getLabel()) != null) {
                m112981E(label, interfaceC74589u);
                m112943j().invoke(C41062e.m123518e(label));
            }
        } else {
            m112982F(list != null ? (String) list.get(0) : null);
        }
        List<SmartFormSelectInput.Option> listM90492d = this.data.m90492d();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it4 = listM90492d.iterator();
        while (it4.hasNext()) {
            SmartFormSelectInputOption smartFormSelectInputOption3 = ((SmartFormSelectInput.Option) it4.next()).getSmartFormSelectInputOption();
            Option option2 = smartFormSelectInputOption3 != null ? new Option(smartFormSelectInputOption3.getLabel(), smartFormSelectInputOption3.getValue()) : null;
            if (option2 != null) {
                arrayList.add(option2);
            }
        }
        Option optionM112980D = m112980D();
        Modifier modifierM15206a = C3519q2.m15206a(modifier, "SmartFormSelectInputField");
        Modifier.Companion companion = Modifier.INSTANCE;
        interfaceC3048a.mo12271u(1269363767);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: jp1.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C37743q.m112975A(this.f144891d, (InterfaceC3114f0) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM12936a = C3107c.m12936a(companion, (Function1) objMo12199O);
        InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        String selectLabel = this.data.getSelectLabel();
        boolean selectRequired = this.data.getSelectRequired();
        interfaceC3048a.mo12271u(1269337276);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(interfaceC74589u);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: jp1.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C37743q.m112976B(this.f144892d, interfaceC74589u, (Option) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C75354a.m236217a(arrayList, optionM112980D, (Function1) objMo12199O2, interfaceC53449i1M167685f, modifierM15206a, modifierM12936a, null, selectLabel, null, null, selectRequired, null, false, false, null, interfaceC3048a, 0, 0, 31552);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // jp1.AbstractC37731e
    @NotNull
    /* renamed from: l */
    public Function3<String, ValidationError, Boolean, Unit> mo112931l() {
        return this.updateErrorFieldsState;
    }
}
