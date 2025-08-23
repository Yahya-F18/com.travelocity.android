package hw1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18448p;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import ge.EgdsBasicCheckBox;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jc3.C36494c;
import kotlin.C88643b;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md0.kl0;
import md0.lt4;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import rz2.C66903q;
import tm.UniversalProfileBasicCheckBox;
import tm.UniversalProfileCheckboxAnalyticEvent;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: UniversalProfileCheckBoxField.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0016\u0010\u0016\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lhw1/b;", "Lhw1/e;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Ltm/a2;", "field", "", "shouldValidateInput", "showError", "<init>", "(Ljava/lang/String;Ltm/a2;ZZ)V", "enabled", "Landroidx/compose/ui/Modifier;", "modifier", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "checkBoxSubtype", "Ltz2/v;", "tracking", "", "Ltm/a2$c;", "inputAnalyticsMap", "y", "(Ljava/lang/String;Ltz2/v;Ljava/util/Map;)V", "k", "Ltm/a2;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hw1.b */
/* loaded from: classes18.dex */
public final class C33188b extends AbstractC33191e {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfileBasicCheckBox field;

    public /* synthetic */ C33188b(String str, UniversalProfileBasicCheckBox universalProfileBasicCheckBox, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, universalProfileBasicCheckBox, (i14 & 4) != 0 ? true : z14, (i14 & 8) != 0 ? true : z15);
    }

    /* renamed from: x */
    public static final Unit m98310x(C33188b c33188b, InterfaceC74590v interfaceC74590v, Map map, EnumC78664a it) {
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1<String, Unit> function1M98323j = c33188b.m98323j();
        if (it == EnumC78664a.On) {
            c33188b.m98312y("SELECTED", interfaceC74590v, map);
            str = InterfaceC20301b.a.f69438p;
        } else {
            c33188b.m98312y("DESELECTED", interfaceC74590v, map);
            str = "false";
        }
        function1M98323j.invoke(str);
        return Unit.f159932a;
    }

    @Override // hw1.AbstractC33191e
    /* renamed from: c */
    public void mo98311c(boolean z14, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        lt4 subType;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(965458146);
        if (C3049b.m12463J()) {
            C3049b.m12472S(965458146, i14, -1, "com.eg.shareduicomponents.customerprofile.fields.UniversalProfileCheckBoxField.Content (UniversalProfileCheckBoxField.kt:39)");
        }
        EgdsBasicCheckBox egdsBasicCheckBox = this.field.getInput().getEgdsBasicCheckBox();
        List<UniversalProfileBasicCheckBox.InputAnalytic> listM230871c = this.field.m230871c();
        final LinkedHashMap linkedHashMap = null;
        if (listM230871c != null) {
            List<UniversalProfileBasicCheckBox.InputAnalytic> list = listM230871c;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
            for (UniversalProfileBasicCheckBox.InputAnalytic inputAnalytic : list) {
                UniversalProfileCheckboxAnalyticEvent universalProfileCheckboxAnalyticEvent = inputAnalytic.getUniversalProfileCheckboxAnalyticEvent();
                Pair pairM122991a = TuplesKt.m122991a((universalProfileCheckboxAnalyticEvent == null || (subType = universalProfileCheckboxAnalyticEvent.getSubType()) == null) ? null : subType.getRawValue(), inputAnalytic);
                linkedHashMap2.put(pairM122991a.m122970e(), pairM122991a.m122971f());
            }
            linkedHashMap = linkedHashMap2;
        }
        final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        String text = egdsBasicCheckBox.getCheckboxLabel().getText();
        boolean checkboxRequired = egdsBasicCheckBox.getCheckboxRequired();
        InterfaceC53449i1<EnumC78664a> interfaceC53449i1M109052c = Boolean.parseBoolean(m98322i()) ? C36494c.m109052c() : C36494c.m109051b();
        String description = egdsBasicCheckBox.getDescription();
        String errorMessage = egdsBasicCheckBox.getErrorMessage();
        String strM98318e = (errorMessage == null || errorMessage.length() == 0) ? m98318e() : egdsBasicCheckBox.getErrorMessage();
        interfaceC3048a.mo12271u(1822300448);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12203Q(linkedHashMap);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: hw1.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C33188b.m98310x(this.f125070d, tracking, linkedHashMap, (EnumC78664a) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C18448p.m46205g(text, modifier, interfaceC53449i1M109052c, z14, checkboxRequired, null, description, strM98318e, (Function1) objMo12199O, null, interfaceC3048a, (i14 & 112) | ((i14 << 9) & 7168), 544);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* renamed from: y */
    public final void m98312y(String checkBoxSubtype, InterfaceC74590v tracking, Map<String, UniversalProfileBasicCheckBox.InputAnalytic> inputAnalyticsMap) {
        UniversalProfileCheckboxAnalyticEvent universalProfileCheckboxAnalyticEvent;
        UniversalProfileBasicCheckBox.InputAnalytic inputAnalytic = inputAnalyticsMap != null ? inputAnalyticsMap.get(checkBoxSubtype) : null;
        if (inputAnalytic == null || (universalProfileCheckboxAnalyticEvent = inputAnalytic.getUniversalProfileCheckboxAnalyticEvent()) == null) {
            return;
        }
        C88643b.m278526b(universalProfileCheckboxAnalyticEvent, tracking);
    }

    public C33188b(@NotNull String identifier, @NotNull UniversalProfileBasicCheckBox field, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(field, "field");
        List<UniversalProfileBasicCheckBox.Validation> listM230872d = field.m230872d();
        List<UniversalProfileBasicCheckBox.Validation> listM123527n = listM230872d == null ? C41063f.m123527n() : listM230872d;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM123527n, 10));
        Iterator<T> it = listM123527n.iterator();
        while (it.hasNext()) {
            arrayList.add(((UniversalProfileBasicCheckBox.Validation) it.next()).getUniversalProfileValidationRule());
        }
        super(identifier, arrayList, field.getInput().getEgdsBasicCheckBox().getCheckboxRequired(), z14, z15);
        this.field = field;
        m98331s(field.getInput().getEgdsBasicCheckBox().getState() == kl0.f194392g ? InterfaceC20301b.a.f69438p : "false");
    }
}
