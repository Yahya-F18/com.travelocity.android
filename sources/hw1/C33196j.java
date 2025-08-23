package hw1;

import ad3.EGDSRadioButtonAttributes;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18443m0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import ge.EgdsBasicRadioGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53513x2;
import kotlin.C88643b;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tm.UniversalProfileAnalyticEvent;
import tm.UniversalProfileBasicRadioGroup;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: UniversalProfileRadioGroupField.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lhw1/j;", "Lhw1/e;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Ltm/w2;", "field", "", "shouldValidateInput", "showError", "<init>", "(Ljava/lang/String;Ltm/w2;ZZ)V", "Ltz2/v;", "tracking", "", "Ltm/w2$b;", "inputAnalytics", "", "y", "(Ltz2/v;Ljava/util/List;)V", "enabled", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "k", "Ltm/w2;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hw1.j */
/* loaded from: classes18.dex */
public final class C33196j extends AbstractC33191e {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfileBasicRadioGroup field;

    public /* synthetic */ C33196j(String str, UniversalProfileBasicRadioGroup universalProfileBasicRadioGroup, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, universalProfileBasicRadioGroup, (i14 & 4) != 0 ? true : z14, (i14 & 8) != 0 ? true : z15);
    }

    /* renamed from: x */
    public static final Unit m98340x(InterfaceC53449i1 interfaceC53449i1, C33196j c33196j, EgdsBasicRadioGroup egdsBasicRadioGroup, InterfaceC74590v interfaceC74590v, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
        c33196j.m98323j().invoke(egdsBasicRadioGroup.m87693c().get(i14).getValue());
        c33196j.m98341y(interfaceC74590v, c33196j.field.m232033b());
        return Unit.f159932a;
    }

    /* renamed from: y */
    private final void m98341y(InterfaceC74590v tracking, List<UniversalProfileBasicRadioGroup.InputAnalytic> inputAnalytics) {
        UniversalProfileAnalyticEvent universalProfileAnalyticEvent;
        UniversalProfileBasicRadioGroup.InputAnalytic inputAnalytic = inputAnalytics != null ? (UniversalProfileBasicRadioGroup.InputAnalytic) CollectionsKt.firstOrNull(inputAnalytics) : null;
        if (inputAnalytic == null || (universalProfileAnalyticEvent = inputAnalytic.getUniversalProfileAnalyticEvent()) == null) {
            return;
        }
        C88643b.m278525a(universalProfileAnalyticEvent, tracking);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hw1.AbstractC33191e
    /* renamed from: c */
    public void mo98311c(boolean z14, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(-1929175260);
        int i16 = -1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1929175260, i14, -1, "com.eg.shareduicomponents.customerprofile.fields.UniversalProfileRadioGroupField.Content (UniversalProfileRadioGroupField.kt:35)");
        }
        final EgdsBasicRadioGroup egdsBasicRadioGroup = this.field.getInput().getEgdsBasicRadioGroup();
        final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        List<EgdsBasicRadioGroup.Option> listM87693c = egdsBasicRadioGroup.m87693c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM87693c, 10));
        Iterator<T> it = listM87693c.iterator();
        while (true) {
            i15 = 0;
            if (!it.hasNext()) {
                break;
            }
            EgdsBasicRadioGroup.Option option = (EgdsBasicRadioGroup.Option) it.next();
            String label = option.getLabel();
            String description = option.getDescription();
            if (!option.getDisabled() && z14) {
                i15 = 1;
            }
            arrayList.add(new EGDSRadioButtonAttributes(label, (String) null, description, (boolean) i15, 2, (DefaultConstructorMarker) null));
        }
        interfaceC3048a.mo12271u(158743611);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            Iterator<EgdsBasicRadioGroup.Option> it4 = egdsBasicRadioGroup.m87693c().iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                if (Intrinsics.m123810e(it4.next().getValue(), egdsBasicRadioGroup.getSelected())) {
                    i16 = i15;
                    break;
                }
                i15++;
            }
            objMo12199O = C53513x2.m167685f(Integer.valueOf(i16), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        int iIntValue = ((Number) interfaceC53449i1.getValue()).intValue();
        String strM98318e = m98318e();
        String str = strM98318e.length() > 0 ? strM98318e : null;
        interfaceC3048a.mo12271u(158754722);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(egdsBasicRadioGroup) | interfaceC3048a.mo12203Q(tracking);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: hw1.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C33196j.m98340x(interfaceC53449i1, this, egdsBasicRadioGroup, tracking, ((Integer) obj).intValue());
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C18443m0.m46089c(arrayList, iIntValue, (Function1) objMo12199O2, modifier, str, interfaceC3048a, (i14 << 6) & 7168, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    public C33196j(@NotNull String identifier, @NotNull UniversalProfileBasicRadioGroup field, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(field, "field");
        List<UniversalProfileBasicRadioGroup.Validation> listM232034c = field.m232034c();
        List<UniversalProfileBasicRadioGroup.Validation> listM123527n = listM232034c == null ? C41063f.m123527n() : listM232034c;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM123527n, 10));
        Iterator<T> it = listM123527n.iterator();
        while (it.hasNext()) {
            arrayList.add(((UniversalProfileBasicRadioGroup.Validation) it.next()).getUniversalProfileValidationRule());
        }
        super(identifier, arrayList, true, z14, z15);
        this.field = field;
        String selected = field.getInput().getEgdsBasicRadioGroup().getSelected();
        m98331s(selected == null ? "" : selected);
    }
}
