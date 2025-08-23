package jp1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expediagroup.egds.components.core.composables.C18446o;
import ge.EgdsBasicCheckBox;
import hp1.EnumC32703h;
import hp1.SmartFormSideSheetFilterItem;
import hp1.SmartFormTrackingData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jc3.C36494c;
import jc3.EGDSCheckboxComposableAttributes;
import jm1.ValidationError;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p268gk.SmartFormCheckBoxGroup;
import p268gk.SmartFormCheckboxGroupInput;
import p268gk.SmartFormInput;
import p662v4.C77246a;
import p689w1.EnumC78664a;
import pp1.C60778d;

/* compiled from: SmartFormCheckboxGroupField.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B±\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u001e\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\b0\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u001e\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000e0\u0010\u0012 \u0010\u0016\u001a\u001c\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0\u0013\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000e0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R4\u0010\u0016\u001a\u001c\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Ljp1/c;", "Ljp1/e;", "Lgk/m;", "data", "", "Lgk/b0$c;", "validations", "Law3/s0;", "", "", "inputValueFlow", "Lpp1/d;", "smartFormValidationEngine", "Lkotlin/Function2;", "", "onValueChange", "Lkotlin/Function1;", "Lhp1/g;", "trackFormEvent", "Lkotlin/Function3;", "Ljm1/b2;", "", "updateErrorFieldsState", "setFormFieldEntry", "<init>", "(Lgk/m;Ljava/util/List;Law3/s0;Lpp1/d;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/Modifier;", "modifier", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "q", "Lgk/m;", "r", "Lkotlin/jvm/functions/Function1;", "s", "Lkotlin/jvm/functions/Function3;", "l", "()Lkotlin/jvm/functions/Function3;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jp1.c */
/* loaded from: classes18.dex */
public final class C37729c extends AbstractC37731e {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final SmartFormCheckboxGroupInput data;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Function1<SmartFormTrackingData, Unit> trackFormEvent;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Function3<String, ValidationError, Boolean, Unit> updateErrorFieldsState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C37729c(@NotNull SmartFormCheckboxGroupInput data, List<SmartFormInput.Validation> list, @NotNull InterfaceC5625s0<? extends Map<String, ? extends List<String>>> inputValueFlow, @NotNull C60778d smartFormValidationEngine, @NotNull Function2<? super String, ? super List<String>, Unit> onValueChange, @NotNull Function1<? super SmartFormTrackingData, Unit> trackFormEvent, @NotNull Function3<? super String, ? super ValidationError, ? super Boolean, Unit> updateErrorFieldsState, @NotNull Function1<? super String, Unit> setFormFieldEntry) {
        super(data.getInputId(), null, list, inputValueFlow, smartFormValidationEngine, false, onValueChange, trackFormEvent, false, updateErrorFieldsState, 290, null);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        Intrinsics.checkNotNullParameter(smartFormValidationEngine, "smartFormValidationEngine");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(trackFormEvent, "trackFormEvent");
        Intrinsics.checkNotNullParameter(updateErrorFieldsState, "updateErrorFieldsState");
        Intrinsics.checkNotNullParameter(setFormFieldEntry, "setFormFieldEntry");
        this.data = data;
        this.trackFormEvent = trackFormEvent;
        this.updateErrorFieldsState = updateErrorFieldsState;
        setFormFieldEntry.invoke(getInputId());
    }

    /* renamed from: z */
    public static final Unit m112929z(C37729c c37729c, SmartFormCheckBoxGroup.Option option, EgdsBasicCheckBox egdsBasicCheckBox, Map map, EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == EnumC78664a.On) {
            Function1<SmartFormTrackingData, Unit> function1 = c37729c.trackFormEvent;
            EnumC32703h enumC32703h = EnumC32703h.f122981l;
            String trackingId = option.getSmartFormCheckBox().getTrackingId();
            SmartFormCheckboxGroupInput.AnalyticsData analyticsData = c37729c.data.getAnalyticsData();
            function1.invoke(new SmartFormTrackingData(enumC32703h, null, null, null, null, C41062e.m123518e(new SmartFormSideSheetFilterItem(trackingId, analyticsData != null ? analyticsData.getFieldName() : null, egdsBasicCheckBox.getCheckboxLabel().getText())), null, null, null, null, 990, null));
        }
        c37729c.m112951t(true);
        Function1<List<String>, Unit> function1M112943j = c37729c.m112943j();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (((SmartFormCheckboxFieldAttributes) entry.getValue()).m112926a().getValue() == EnumC78664a.On) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it4 = linkedHashMap.entrySet().iterator();
        while (it4.hasNext()) {
            String value = ((SmartFormCheckboxFieldAttributes) ((Map.Entry) it4.next()).getValue()).getValue();
            if (value != null) {
                arrayList.add(value);
            }
        }
        function1M112943j.invoke(arrayList);
        return Unit.f159932a;
    }

    @Override // jp1.AbstractC37731e
    /* renamed from: b */
    public void mo112930b(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        EGDSCheckboxComposableAttributes eGDSCheckboxComposableAttributes;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(733515940);
        if (C3049b.m12463J()) {
            C3049b.m12472S(733515940, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.field.SmartFormCheckboxGroupField.Content (SmartFormCheckboxGroupField.kt:48)");
        }
        super.mo112930b(modifier, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT);
        Object objM123527n = (List) ((Map) C77246a.m242495c(m112942i(), null, null, null, interfaceC3048a, 0, 7).getValue()).get(getInputId());
        if (objM123527n == null) {
            objM123527n = C41063f.m123527n();
        }
        Object objM90311c = this.data.getSmartFormCheckBoxGroup().getSmartFormCheckBoxGroup().m90311c();
        interfaceC3048a.mo12271u(-1418901570);
        boolean zMo12268t = interfaceC3048a.mo12268t(objM90311c) | interfaceC3048a.mo12268t(objM123527n);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            List<SmartFormCheckBoxGroup.Option> listM90311c = this.data.getSmartFormCheckBoxGroup().getSmartFormCheckBoxGroup().m90311c();
            ArrayList<EgdsBasicCheckBox> arrayList = new ArrayList(C41064g.m123540y(listM90311c, 10));
            Iterator<T> it = listM90311c.iterator();
            while (it.hasNext()) {
                arrayList.add(((SmartFormCheckBoxGroup.Option) it.next()).getSmartFormCheckBox().getCheckbox().getEgdsBasicCheckBox());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(arrayList, 10)), 16));
            for (EgdsBasicCheckBox egdsBasicCheckBox : arrayList) {
                String text = egdsBasicCheckBox.getCheckboxLabel().getText();
                String value = egdsBasicCheckBox.getValue();
                if (value == null) {
                    value = "";
                }
                Pair pair = new Pair(text, new SmartFormCheckboxFieldAttributes(value, CollectionsKt.m123339k0((Iterable) objM123527n, egdsBasicCheckBox.getValue()) ? C36494c.m109052c() : C36494c.m109051b(), egdsBasicCheckBox.getCheckboxLabel().getText()));
                linkedHashMap.put(pair.m122970e(), pair.m122971f());
            }
            interfaceC3048a.mo12187I(linkedHashMap);
            objMo12199O = linkedHashMap;
        }
        final Map map = (Map) objMo12199O;
        interfaceC3048a.mo12262r();
        Modifier modifierM15206a = C3519q2.m15206a(modifier, "SmartFormCheckboxGroupField");
        String label = this.data.getLabel();
        String strM112938e = m112938e();
        if (strM112938e.length() == 0) {
            strM112938e = null;
        }
        interfaceC3048a.mo12271u(-1418866511);
        List<SmartFormCheckBoxGroup.Option> listM90311c2 = this.data.getSmartFormCheckBoxGroup().getSmartFormCheckBoxGroup().m90311c();
        ArrayList arrayList2 = new ArrayList();
        for (final SmartFormCheckBoxGroup.Option option : listM90311c2) {
            final EgdsBasicCheckBox egdsBasicCheckBox2 = option.getSmartFormCheckBox().getCheckbox().getEgdsBasicCheckBox();
            SmartFormCheckboxFieldAttributes smartFormCheckboxFieldAttributes = (SmartFormCheckboxFieldAttributes) map.get(egdsBasicCheckBox2.getCheckboxLabel().getText());
            interfaceC3048a.mo12271u(-1418858996);
            if (smartFormCheckboxFieldAttributes == null) {
                eGDSCheckboxComposableAttributes = null;
            } else {
                String text2 = egdsBasicCheckBox2.getCheckboxLabel().getText();
                String description = egdsBasicCheckBox2.getDescription();
                boolean checkboxRequired = egdsBasicCheckBox2.getCheckboxRequired();
                InterfaceC53449i1<EnumC78664a> interfaceC53449i1M112926a = smartFormCheckboxFieldAttributes.m112926a();
                interfaceC3048a.mo12271u(-830001314);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(option) | interfaceC3048a.mo12203Q(egdsBasicCheckBox2) | interfaceC3048a.mo12203Q(map);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: jp1.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C37729c.m112929z(this.f144839d, option, egdsBasicCheckBox2, map, (EnumC78664a) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                eGDSCheckboxComposableAttributes = new EGDSCheckboxComposableAttributes(text2, interfaceC53449i1M112926a, false, null, description, checkboxRequired, null, (Function1) objMo12199O2, null, 332, null);
            }
            interfaceC3048a.mo12262r();
            if (eGDSCheckboxComposableAttributes != null) {
                arrayList2.add(eGDSCheckboxComposableAttributes);
            }
        }
        interfaceC3048a.mo12262r();
        C18446o.m46182c(arrayList2, modifierM15206a, label, strM112938e, interfaceC3048a, 0, 0);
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
