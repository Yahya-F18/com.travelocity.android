package hw1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import ge.EgdsTextInputFieldFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C75356c;
import kotlin.C88643b;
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
import sb3.EnumC68191p;
import tm.UniversalProfileInteractionAnalyticEvent;
import tm.UniversalProfileTextInputField;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: UniversalProfileTextField.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lhw1/p;", "Lhw1/e;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Ltm/ud;", "field", "Ld2/r;", "imeAction", "", "shouldValidateInput", "showError", "<init>", "(Ljava/lang/String;Ltm/ud;IZZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ltz2/v;", "tracking", "", "Ltm/ud$b;", "inputAnalytics", "", "y", "(Ltz2/v;Ljava/util/List;)V", "enabled", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "k", "Ltm/ud;", "l", "I", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hw1.p */
/* loaded from: classes18.dex */
public final class C33202p extends AbstractC33191e {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfileTextInputField field;

    /* renamed from: l, reason: from kotlin metadata */
    public final int imeAction;

    public /* synthetic */ C33202p(String str, UniversalProfileTextInputField universalProfileTextInputField, int i14, boolean z14, boolean z15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, universalProfileTextInputField, i14, z14, z15);
    }

    /* renamed from: x */
    public static final Unit m98353x(C33202p c33202p, InterfaceC74590v interfaceC74590v, List list, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c33202p.m98323j().invoke(it);
        c33202p.m98354y(interfaceC74590v, list);
        return Unit.f159932a;
    }

    /* renamed from: y */
    private final void m98354y(InterfaceC74590v tracking, List<UniversalProfileTextInputField.InputAnalytic> inputAnalytics) {
        UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent;
        UniversalProfileTextInputField.InputAnalytic inputAnalytic = inputAnalytics != null ? (UniversalProfileTextInputField.InputAnalytic) CollectionsKt.firstOrNull(inputAnalytics) : null;
        if (inputAnalytic == null || (universalProfileInteractionAnalyticEvent = inputAnalytic.getUniversalProfileInteractionAnalyticEvent()) == null) {
            return;
        }
        C88643b.m278529e(universalProfileInteractionAnalyticEvent, tracking);
    }

    @Override // hw1.AbstractC33191e
    /* renamed from: c */
    public void mo98311c(boolean z14, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(-1308385674);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1308385674, i14, -1, "com.eg.shareduicomponents.customerprofile.fields.UniversalProfileTextField.Content (UniversalProfileTextField.kt:37)");
        }
        EgdsTextInputFieldFragment egdsTextInputFieldFragment = this.field.getInput().getEgdsTextInputFieldFragment();
        List<UniversalProfileTextInputField.InputAnalytic> listM231975b = this.field.m231975b();
        final ArrayList arrayList = null;
        if (listM231975b != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listM231975b) {
                UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent = ((UniversalProfileTextInputField.InputAnalytic) obj).getUniversalProfileInteractionAnalyticEvent();
                if (Intrinsics.m123810e(universalProfileInteractionAnalyticEvent != null ? universalProfileInteractionAnalyticEvent.getEventName() : null, "form_field.inputted")) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        }
        final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        String label = egdsTextInputFieldFragment.getLabel();
        EnumC68191p enumC68191p = EnumC68191p.f272817e;
        String placeholder = egdsTextInputFieldFragment.getPlaceholder();
        Boolean required = egdsTextInputFieldFragment.getRequired();
        boolean zBooleanValue = required != null ? required.booleanValue() : false;
        String strM98322i = m98322i();
        String strM98318e = m98318e();
        int i15 = this.imeAction;
        interfaceC3048a.mo12271u(1501756246);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12203Q(arrayList);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: hw1.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C33202p.m98353x(this.f125105d, tracking, arrayList, (String) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C75356c.m236281d(label, modifier, enumC68191p, strM98322i, placeholder, strM98318e, null, null, null, z14, zBooleanValue, false, i15, null, null, null, null, (Function1) objMo12199O, interfaceC3048a, (i14 & 112) | 384 | ((i14 << 27) & 1879048192), 0, 125376);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    public C33202p(String identifier, UniversalProfileTextInputField field, int i14, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(field, "field");
        List<UniversalProfileTextInputField.Validation> listM231977d = field.m231977d();
        List<UniversalProfileTextInputField.Validation> listM123527n = listM231977d == null ? C41063f.m123527n() : listM231977d;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM123527n, 10));
        Iterator<T> it = listM123527n.iterator();
        while (it.hasNext()) {
            arrayList.add(((UniversalProfileTextInputField.Validation) it.next()).getUniversalProfileValidationRule());
        }
        Boolean required = field.getInput().getEgdsTextInputFieldFragment().getRequired();
        super(identifier, arrayList, required != null ? required.booleanValue() : false, z14, z15);
        this.field = field;
        this.imeAction = i14;
        String value = field.getInput().getEgdsTextInputFieldFragment().getValue();
        m98331s(value == null ? "" : value);
    }
}
