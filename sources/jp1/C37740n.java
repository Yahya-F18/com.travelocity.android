package jp1;

import ad3.EGDSRadioButtonAttributes;
import android.annotation.SuppressLint;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expediagroup.egds.components.core.composables.C18443m0;
import ge.EgdsRadioButton;
import hp1.EnumC32703h;
import hp1.SmartFormSideSheetFilterItem;
import hp1.SmartFormTrackingData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jm1.ValidationError;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p268gk.SmartFormInput;
import p268gk.SmartFormRadioGroup;
import p268gk.SmartFormRadioGroupInput;
import p662v4.C77246a;
import pp1.C60778d;

/* compiled from: SmartFormRadioGroupField.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B±\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u001e\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\b0\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u001e\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000e0\u0010\u0012 \u0010\u0016\u001a\u001c\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0\u0013\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000e0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R4\u0010\u0016\u001a\u001c\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, m122960d2 = {"Ljp1/n;", "Ljp1/e;", "Lgk/i1;", "data", "", "Lgk/b0$c;", "validations", "Law3/s0;", "", "", "inputValueFlow", "Lpp1/d;", "smartFormValidationEngine", "Lkotlin/Function2;", "", "onValueChange", "Lkotlin/Function1;", "Lhp1/g;", "trackFormEvent", "Lkotlin/Function3;", "Ljm1/b2;", "", "updateErrorFieldsState", "setFormFieldEntry", "<init>", "(Lgk/i1;Ljava/util/List;Law3/s0;Lpp1/d;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/Modifier;", "modifier", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "q", "Lgk/i1;", "r", "Lkotlin/jvm/functions/Function1;", "s", "Lkotlin/jvm/functions/Function3;", "l", "()Lkotlin/jvm/functions/Function3;", "Ljp1/l;", "t", "Ljava/util/List;", "smartFormRadioButtons", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jp1.n */
/* loaded from: classes18.dex */
public final class C37740n extends AbstractC37731e {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final SmartFormRadioGroupInput data;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Function1<SmartFormTrackingData, Unit> trackFormEvent;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Function3<String, ValidationError, Boolean, Unit> updateErrorFieldsState;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final List<SmartFormRadioButtonAttributes> smartFormRadioButtons;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C37740n(@NotNull SmartFormRadioGroupInput data, List<SmartFormInput.Validation> list, @NotNull InterfaceC5625s0<? extends Map<String, ? extends List<String>>> inputValueFlow, @NotNull C60778d smartFormValidationEngine, @NotNull Function2<? super String, ? super List<String>, Unit> onValueChange, @NotNull Function1<? super SmartFormTrackingData, Unit> trackFormEvent, @NotNull Function3<? super String, ? super ValidationError, ? super Boolean, Unit> updateErrorFieldsState, @NotNull Function1<? super String, Unit> setFormFieldEntry) {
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
        List<SmartFormRadioGroup.Option> listM90274d = data.getSmartFormRadioGroup().getSmartFormRadioGroup().m90274d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM90274d, 10));
        for (SmartFormRadioGroup.Option option : listM90274d) {
            EgdsRadioButton egdsRadioButton = option.getRadioButton().getEgdsRadioButton();
            arrayList.add(new SmartFormRadioButtonAttributes(option.getTrackingId(), egdsRadioButton.getValue(), new EGDSRadioButtonAttributes(egdsRadioButton.getLabel(), egdsRadioButton.getLabelSuffix(), egdsRadioButton.getDescription(), !egdsRadioButton.getDisabled())));
        }
        this.smartFormRadioButtons = CollectionsKt.m123352q1(arrayList);
        setFormFieldEntry.invoke(getInputId());
    }

    /* renamed from: z */
    public static final Unit m112974z(C37740n c37740n, int i14) {
        Function1<SmartFormTrackingData, Unit> function1 = c37740n.trackFormEvent;
        EnumC32703h enumC32703h = EnumC32703h.f122981l;
        String trackingId = c37740n.smartFormRadioButtons.get(i14).getTrackingId();
        SmartFormRadioGroupInput.AnalyticsData analyticsData = c37740n.data.getAnalyticsData();
        function1.invoke(new SmartFormTrackingData(enumC32703h, null, null, null, null, C41062e.m123518e(new SmartFormSideSheetFilterItem(trackingId, analyticsData != null ? analyticsData.getFieldName() : null, c37740n.smartFormRadioButtons.get(i14).getValue())), null, null, null, null, 990, null));
        c37740n.m112951t(true);
        c37740n.m112943j().invoke(C41062e.m123518e(c37740n.smartFormRadioButtons.get(i14).getValue()));
        return Unit.f159932a;
    }

    @Override // jp1.AbstractC37731e
    @SuppressLint({"UnrememberedMutableState"})
    /* renamed from: b */
    public void mo112930b(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(-8556350);
        int i15 = -1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-8556350, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.field.SmartFormRadioGroupField.Content (SmartFormRadioGroupField.kt:59)");
        }
        super.mo112930b(modifier, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT);
        Map map = (Map) C77246a.m242495c(m112942i(), null, null, null, interfaceC3048a, 0, 7).getValue();
        List<SmartFormRadioButtonAttributes> list = this.smartFormRadioButtons;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((SmartFormRadioButtonAttributes) it.next()).getRadioButtonAttributes());
        }
        List list2 = (List) map.get(getInputId());
        String str = list2 != null ? (String) CollectionsKt.firstOrNull(list2) : null;
        Iterator<SmartFormRadioButtonAttributes> it4 = this.smartFormRadioButtons.iterator();
        int i16 = 0;
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            if (Intrinsics.m123810e(it4.next().getValue(), str)) {
                i15 = i16;
                break;
            }
            i16++;
        }
        Modifier modifierM15206a = C3519q2.m15206a(modifier, "SmartFormRadioGroupField");
        InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Integer.valueOf(i15), null, 2, null);
        String strM112938e = m112938e();
        String str2 = strM112938e.length() == 0 ? null : strM112938e;
        interfaceC3048a.mo12271u(-814624813);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: jp1.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C37740n.m112974z(this.f144886d, ((Integer) obj).intValue());
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C18443m0.m46090d(arrayList, modifierM15206a, (Function1) objMo12199O, str2, interfaceC53449i1M167685f, interfaceC3048a, 0, 0);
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
