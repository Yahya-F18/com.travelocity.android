package hw1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import ge.EgdsTextAreaInputField;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C75355b;
import kotlin.C88643b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tm.UniversalProfileInteractionAnalyticEvent;
import tm.UniversalProfileTextAreaInputField;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: UniversalProfileTextAreaField.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lhw1/n;", "Lhw1/e;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Ltm/pd;", "field", "", "shouldValidateInput", "showError", "<init>", "(Ljava/lang/String;Ltm/pd;ZZ)V", "Ltz2/v;", "tracking", "", "Ltm/pd$b;", "inputAnalytics", "", "y", "(Ltz2/v;Ljava/util/List;)V", "enabled", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "k", "Ltm/pd;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hw1.n */
/* loaded from: classes18.dex */
public final class C33200n extends AbstractC33191e {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfileTextAreaInputField field;

    public C33200n(@NotNull String identifier, @NotNull UniversalProfileTextAreaInputField field, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(field, "field");
        List<UniversalProfileTextAreaInputField.Validation> listM231701c = field.m231701c();
        List<UniversalProfileTextAreaInputField.Validation> listM123527n = listM231701c == null ? C41063f.m123527n() : listM231701c;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM123527n, 10));
        Iterator<T> it = listM123527n.iterator();
        while (it.hasNext()) {
            arrayList.add(((UniversalProfileTextAreaInputField.Validation) it.next()).getUniversalProfileValidationRule());
        }
        Boolean required = field.getInput().getEgdsTextAreaInputField().getRequired();
        super(identifier, arrayList, required != null ? required.booleanValue() : false, z14, z15);
        this.field = field;
        String value = field.getInput().getEgdsTextAreaInputField().getValue();
        m98331s(value == null ? "" : value);
    }

    /* renamed from: x */
    public static final Unit m98350x(C33200n c33200n, InterfaceC74590v interfaceC74590v, List list, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c33200n.m98323j().invoke(it);
        c33200n.m98351y(interfaceC74590v, list);
        return Unit.f159932a;
    }

    /* renamed from: y */
    private final void m98351y(InterfaceC74590v tracking, List<UniversalProfileTextAreaInputField.InputAnalytic> inputAnalytics) {
        UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent;
        UniversalProfileTextAreaInputField.InputAnalytic inputAnalytic = inputAnalytics != null ? (UniversalProfileTextAreaInputField.InputAnalytic) CollectionsKt.firstOrNull(inputAnalytics) : null;
        if (inputAnalytic == null || (universalProfileInteractionAnalyticEvent = inputAnalytic.getUniversalProfileInteractionAnalyticEvent()) == null) {
            return;
        }
        C88643b.m278529e(universalProfileInteractionAnalyticEvent, tracking);
    }

    @Override // hw1.AbstractC33191e
    /* renamed from: c */
    public void mo98311c(boolean z14, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        final ArrayList arrayList;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(-1267249840);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1267249840, i14, -1, "com.eg.shareduicomponents.customerprofile.fields.UniversalProfileTextAreaField.Content (UniversalProfileTextAreaField.kt:35)");
        }
        EgdsTextAreaInputField egdsTextAreaInputField = this.field.getInput().getEgdsTextAreaInputField();
        List<UniversalProfileTextAreaInputField.InputAnalytic> listM231700b = this.field.m231700b();
        if (listM231700b != null) {
            arrayList = new ArrayList();
            for (Object obj : listM231700b) {
                UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent = ((UniversalProfileTextAreaInputField.InputAnalytic) obj).getUniversalProfileInteractionAnalyticEvent();
                if (Intrinsics.m123810e(universalProfileInteractionAnalyticEvent != null ? universalProfileInteractionAnalyticEvent.getEventName() : null, "form_field.inputted")) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        String label = egdsTextAreaInputField.getLabel();
        String placeholder = egdsTextAreaInputField.getPlaceholder();
        Boolean required = egdsTextAreaInputField.getRequired();
        boolean zBooleanValue = required != null ? required.booleanValue() : false;
        String strM98322i = m98322i();
        Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
        String strM98318e = m98318e();
        Integer minRows = egdsTextAreaInputField.getMinRows();
        int iIntValue = minRows != null ? minRows.intValue() : 0;
        Integer maxRows = egdsTextAreaInputField.getMaxRows();
        Integer numValueOf = Integer.valueOf(maxRows != null ? maxRows.intValue() : 0);
        interfaceC3048a.mo12271u(-904264023);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12203Q(arrayList);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: hw1.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C33200n.m98350x(this.f125101d, tracking, arrayList, (String) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C75355b.m236223b(label, modifierM7573h, strM98322i, placeholder, strM98318e, null, false, z14, zBooleanValue, numValueOf, iIntValue, null, (Function1) objMo12199O, interfaceC3048a, ((i14 << 21) & 29360128) | 1572864, 0, 2080);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
