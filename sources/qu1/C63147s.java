package qu1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import cu1.InterfaceC20687a;
import gt1.RemoteValidationData;
import java.util.List;
import ju1.FormModuleInputState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ku1.InterfaceC42177a;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import re.CreditCardSheetContent;

/* compiled from: FormModuleFields.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0089\u0001\u0010\u0012\u001a\u00020\t*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u001c\u0010\n\u001a\u0018\u0012\b\u0012\u00060\u0007j\u0002`\b\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\u000b2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t0\u000bH\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "Landroidx/compose/ui/Modifier;", "modifier", "", "Lku1/a;", "fields", "Lkotlin/Function2;", "", "Lcom/eg/shareduicomponents/creditcard/models/typealiases/applicationform/EgdsElementId;", "", "onFieldValueChange", "Lkotlin/Function1;", "Lre/iq;", "onInfoLinkClick", "Lcu1/a;", "onAction", "Lgt1/a;", "onRemoteInputFieldValidation", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/x;Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qu1.s */
/* loaded from: classes18.dex */
public final class C63147s {

    /* compiled from: FormModuleFields.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qu1.s$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f251872d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC42177a f251873e;

        /* renamed from: f */
        public final /* synthetic */ Function2<String, String, Unit> f251874f;

        /* renamed from: g */
        public final /* synthetic */ Function1<CreditCardSheetContent, Unit> f251875g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC20687a, Unit> f251876h;

        /* renamed from: i */
        public final /* synthetic */ Function1<RemoteValidationData, Unit> f251877i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, InterfaceC42177a interfaceC42177a, Function2<? super String, ? super String, Unit> function2, Function1<? super CreditCardSheetContent, Unit> function1, Function1<? super InterfaceC20687a, Unit> function12, Function1<? super RemoteValidationData, Unit> function13) {
            this.f251872d = modifier;
            this.f251873e = interfaceC42177a;
            this.f251874f = function2;
            this.f251875g = function1;
            this.f251876h = function12;
            this.f251877i = function13;
        }

        /* renamed from: a */
        public final void m196493a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2077689144, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.formModuleFields.<anonymous>.<anonymous> (FormModuleFields.kt:25)");
            }
            C63107a0.m196384g(C1998d1.m7352o(this.f251872d, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), (FormModuleInputState) this.f251873e, this.f251874f, this.f251875g, this.f251876h, this.f251877i, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m196493a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FormModuleFields.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qu1.s$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f251878d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC42177a f251879e;

        /* renamed from: f */
        public final /* synthetic */ Function2<String, String, Unit> f251880f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InterfaceC20687a, Unit> f251881g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, InterfaceC42177a interfaceC42177a, Function2<? super String, ? super String, Unit> function2, Function1<? super InterfaceC20687a, Unit> function1) {
            this.f251878d = modifier;
            this.f251879e = interfaceC42177a;
            this.f251880f = function2;
            this.f251881g = function1;
        }

        /* renamed from: a */
        public final void m196494a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1440441537, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.formModuleFields.<anonymous>.<anonymous> (FormModuleFields.kt:37)");
            }
            C63145r.m196456e(C1998d1.m7352o(this.f251878d, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), this.f251879e, this.f251880f, this.f251881g, null, interfaceC3048a, 0, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m196494a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final void m196492a(@NotNull InterfaceC2252x interfaceC2252x, @NotNull Modifier modifier, @NotNull List<? extends InterfaceC42177a> fields, @NotNull Function2<? super String, ? super String, Unit> onFieldValueChange, @NotNull Function1<? super CreditCardSheetContent, Unit> onInfoLinkClick, @NotNull Function1<? super InterfaceC20687a, Unit> function1, @NotNull Function1<? super RemoteValidationData, Unit> function12) {
        Function1<? super InterfaceC20687a, Unit> function13;
        Function1<? super InterfaceC20687a, Unit> onAction = function1;
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(onFieldValueChange, "onFieldValueChange");
        Intrinsics.checkNotNullParameter(onInfoLinkClick, "onInfoLinkClick");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Function1<? super RemoteValidationData, Unit> onRemoteInputFieldValidation = function12;
        Intrinsics.checkNotNullParameter(onRemoteInputFieldValidation, "onRemoteInputFieldValidation");
        for (InterfaceC42177a interfaceC42177a : fields) {
            if (interfaceC42177a instanceof FormModuleInputState) {
                String id4 = ((FormModuleInputState) interfaceC42177a).getId();
                a aVar = new a(modifier, interfaceC42177a, onFieldValueChange, onInfoLinkClick, onAction, onRemoteInputFieldValidation);
                function13 = onAction;
                InterfaceC2252x.m8447f(interfaceC2252x, id4, null, C76975c.m241306c(2077689144, true, aVar), 2, null);
            } else {
                function13 = onAction;
                InterfaceC2252x.m8447f(interfaceC2252x, interfaceC42177a.getId(), null, C76975c.m241306c(1440441537, true, new b(modifier, interfaceC42177a, onFieldValueChange, function13)), 2, null);
            }
            onRemoteInputFieldValidation = function12;
            onAction = function13;
        }
    }
}
