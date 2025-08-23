package hw1;

import android.annotation.SuppressLint;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ge.EgdsBasicOption;
import ge.EgdsBasicSelect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53513x2;
import kotlin.C75354a;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import sb3.Option;
import tm.UniversalProfileAnalyticEvent;
import tm.UniversalProfileBasicSelect;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: UniversalProfileSelectField.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R/\u0010.\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010&8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00105\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00066"}, m122960d2 = {"Lhw1/l;", "Lhw1/e;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Ltm/b3;", "field", "", "shouldValidateInput", "showError", "stateValue", "<init>", "(Ljava/lang/String;Ltm/b3;ZZLjava/lang/String;)V", "Ltz2/v;", "tracking", "", "Ltm/b3$b;", "inputAnalytics", "", "C", "(Ltz2/v;Ljava/util/List;)V", "enabled", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", PillElement.JSON_PROPERTY_LABEL, "B", "(Ljava/lang/String;Ljava/lang/String;)V", "Lge/v0$c;", UrlParamsAndKeys.optionsParam, "y", "(Ljava/util/List;)Lge/v0$c;", "k", "Ltm/b3;", "l", "Ljava/lang/String;", "getStateValue", "()Ljava/lang/String;", "Lsb3/t;", "<set-?>", "m", "Ln0/i1;", "z", "()Lsb3/t;", "A", "(Lsb3/t;)V", "optionSelect", "n", "Lge/v0$c;", "getDefaultOption", "()Lge/v0$c;", "setDefaultOption", "(Lge/v0$c;)V", "defaultOption", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hw1.l */
/* loaded from: classes18.dex */
public final class C33198l extends AbstractC33191e {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfileBasicSelect field;

    /* renamed from: l, reason: from kotlin metadata */
    public final String stateValue;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 optionSelect;

    /* renamed from: n, reason: from kotlin metadata */
    public EgdsBasicSelect.Option defaultOption;

    public /* synthetic */ C33198l(String str, UniversalProfileBasicSelect universalProfileBasicSelect, boolean z14, boolean z15, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, universalProfileBasicSelect, (i14 & 4) != 0 ? true : z14, (i14 & 8) != 0 ? true : z15, (i14 & 16) != 0 ? null : str2);
    }

    /* renamed from: C */
    private final void m98342C(InterfaceC74590v tracking, List<UniversalProfileBasicSelect.InputAnalytic> inputAnalytics) {
        UniversalProfileAnalyticEvent universalProfileAnalyticEvent;
        UniversalProfileBasicSelect.InputAnalytic inputAnalytic = inputAnalytics != null ? (UniversalProfileBasicSelect.InputAnalytic) CollectionsKt.firstOrNull(inputAnalytics) : null;
        if (inputAnalytic == null || (universalProfileAnalyticEvent = inputAnalytic.getUniversalProfileAnalyticEvent()) == null) {
            return;
        }
        C88643b.m278525a(universalProfileAnalyticEvent, tracking);
    }

    /* renamed from: x */
    public static final Unit m98344x(C33198l c33198l, InterfaceC74590v interfaceC74590v, Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c33198l.m98346B(it.getLabel(), it.getIdentifier());
        c33198l.m98323j().invoke(it.getIdentifier());
        c33198l.m98342C(interfaceC74590v, c33198l.field.m230935b());
        return Unit.f159932a;
    }

    /* renamed from: A */
    public final void m98345A(Option option) {
        this.optionSelect.setValue(option);
    }

    /* renamed from: B */
    public final void m98346B(@NotNull String label, @NotNull String identifier) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        m98345A(new Option(label, identifier));
    }

    @Override // hw1.AbstractC33191e
    @SuppressLint({"UnrememberedMutableState"})
    /* renamed from: c */
    public void mo98311c(boolean z14, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        String label;
        String value;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(-1485801324);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1485801324, i14, -1, "com.eg.shareduicomponents.customerprofile.fields.UniversalProfileSelectField.Content (UniversalProfileSelectField.kt:59)");
        }
        InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        EgdsBasicSelect egdsBasicSelect = this.field.getInput().getEgdsBasicSelect();
        final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        List<EgdsBasicSelect.Option> listM88343g = egdsBasicSelect.m88343g();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM88343g, 10));
        for (EgdsBasicSelect.Option option : listM88343g) {
            EgdsBasicOption egdsBasicOption = option.getEgdsBasicOption();
            String str = "";
            if (egdsBasicOption == null || (label = egdsBasicOption.getLabel()) == null) {
                label = "";
            }
            EgdsBasicOption egdsBasicOption2 = option.getEgdsBasicOption();
            if (egdsBasicOption2 != null && (value = egdsBasicOption2.getValue()) != null) {
                str = value;
            }
            arrayList.add(new Option(label, str));
        }
        Option optionM98348z = m98348z();
        String strM98318e = m98318e();
        String label2 = egdsBasicSelect.getLabel();
        interfaceC3048a.mo12271u(107665907);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(tracking);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: hw1.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C33198l.m98344x(this.f125095d, tracking, (Option) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C75354a.m236218b(arrayList, optionM98348z, (Function1) objMo12199O, interfaceC53449i1M167685f, modifier, null, label2, null, null, false, strM98318e, false, z14, null, interfaceC3048a, (i14 << 9) & 57344, (i14 << 6) & 896, 11168);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* renamed from: y */
    public final EgdsBasicSelect.Option m98347y(@NotNull List<EgdsBasicSelect.Option> options) {
        Object obj;
        Intrinsics.checkNotNullParameter(options, "options");
        Iterator<T> it = options.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            EgdsBasicOption egdsBasicOption = ((EgdsBasicSelect.Option) next).getEgdsBasicOption();
            if (Intrinsics.m123810e(egdsBasicOption != null ? egdsBasicOption.getValue() : null, this.stateValue)) {
                obj = next;
                break;
            }
        }
        return (EgdsBasicSelect.Option) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: z */
    public final Option m98348z() {
        return (Option) this.optionSelect.getValue();
    }

    public C33198l(@NotNull String identifier, @NotNull UniversalProfileBasicSelect field, boolean z14, boolean z15, String str) {
        String label;
        EgdsBasicOption egdsBasicOption;
        String value;
        EgdsBasicOption egdsBasicOption2;
        EgdsBasicOption egdsBasicOption3;
        EgdsBasicOption egdsBasicOption4;
        String value2;
        EgdsBasicOption egdsBasicOption5;
        EgdsBasicOption egdsBasicOption6;
        Boolean selected;
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(field, "field");
        List<UniversalProfileBasicSelect.Validation> listM230937d = field.m230937d();
        List<UniversalProfileBasicSelect.Validation> listM123527n = listM230937d == null ? C41063f.m123527n() : listM230937d;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM123527n, 10));
        Iterator<T> it = listM123527n.iterator();
        while (it.hasNext()) {
            arrayList.add(((UniversalProfileBasicSelect.Validation) it.next()).getUniversalProfileValidationRule());
        }
        super(identifier, arrayList, true, z14, z15);
        this.field = field;
        this.stateValue = str;
        Object obj = null;
        this.optionSelect = C53513x2.m167685f(null, null, 2, null);
        if (str != null && !StringsKt.m130339n0(str)) {
            this.defaultOption = m98347y(field.getInput().getEgdsBasicSelect().m88343g());
        }
        Iterator<T> it4 = field.getInput().getEgdsBasicSelect().m88343g().iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next = it4.next();
            EgdsBasicOption egdsBasicOption7 = ((EgdsBasicSelect.Option) next).getEgdsBasicOption();
            if ((egdsBasicOption7 == null || (selected = egdsBasicOption7.getSelected()) == null) ? false : selected.booleanValue()) {
                obj = next;
                break;
            }
        }
        EgdsBasicSelect.Option option = (EgdsBasicSelect.Option) obj;
        String value3 = "";
        if (option == null || (egdsBasicOption6 = option.getEgdsBasicOption()) == null || (label = egdsBasicOption6.getLabel()) == null) {
            EgdsBasicSelect.Option option2 = this.defaultOption;
            label = (option2 == null || (egdsBasicOption = option2.getEgdsBasicOption()) == null) ? "" : egdsBasicOption.getLabel();
        }
        if (option == null || (egdsBasicOption5 = option.getEgdsBasicOption()) == null || (value = egdsBasicOption5.getValue()) == null) {
            EgdsBasicSelect.Option option3 = this.defaultOption;
            value = (option3 == null || (egdsBasicOption2 = option3.getEgdsBasicOption()) == null) ? "" : egdsBasicOption2.getValue();
        }
        m98346B(label, value);
        if (option == null || (egdsBasicOption4 = option.getEgdsBasicOption()) == null || (value2 = egdsBasicOption4.getValue()) == null) {
            EgdsBasicSelect.Option option4 = this.defaultOption;
            if (option4 != null && (egdsBasicOption3 = option4.getEgdsBasicOption()) != null) {
                value3 = egdsBasicOption3.getValue();
            }
        } else {
            value3 = value2;
        }
        m98331s(value3);
    }
}
