package qu1;

import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cu1.InterfaceC20687a;
import gt1.RemoteValidationData;
import iu1.ModuleState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import re.CreditCardSheetContent;

/* compiled from: FormModules.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u008b\u0001\u0010\u0012\u001a\u00020\t*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u001e\b\u0002\u0010\n\u001a\u0018\u0012\b\u0012\u00060\u0007j\u0002`\b\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\u000b2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t0\u000bH\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "Landroidx/compose/ui/Modifier;", "modifier", "", "Liu1/b;", "state", "Lkotlin/Function2;", "", "Lcom/eg/shareduicomponents/creditcard/models/typealiases/applicationform/EgdsElementId;", "", "onFieldValueChange", "Lkotlin/Function1;", "Lre/iq;", "onInfoLinkClick", "Lcu1/a;", "onAction", "Lgt1/a;", "onRemoteInputFieldValidation", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/x;Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qu1.c0 */
/* loaded from: classes18.dex */
public final class C63113c0 {
    /* renamed from: a */
    public static final void m196396a(@NotNull InterfaceC2252x interfaceC2252x, @NotNull Modifier modifier, @NotNull List<ModuleState> state, @NotNull Function2<? super String, ? super String, Unit> onFieldValueChange, @NotNull Function1<? super CreditCardSheetContent, Unit> onInfoLinkClick, @NotNull Function1<? super InterfaceC20687a, Unit> onAction, @NotNull Function1<? super RemoteValidationData, Unit> onRemoteInputFieldValidation) {
        InterfaceC2252x interfaceC2252x2;
        Modifier modifier2;
        Function2<? super String, ? super String, Unit> function2;
        Function1<? super CreditCardSheetContent, Unit> function1;
        Function1<? super InterfaceC20687a, Unit> function12;
        Function1<? super RemoteValidationData, Unit> function13;
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onFieldValueChange, "onFieldValueChange");
        Intrinsics.checkNotNullParameter(onInfoLinkClick, "onInfoLinkClick");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(onRemoteInputFieldValidation, "onRemoteInputFieldValidation");
        for (ModuleState moduleState : state) {
            if (moduleState.m106266l()) {
                C63110b0.m196394a(interfaceC2252x, modifier, moduleState.getTitle());
                String heading = moduleState.getHeading();
                String title = moduleState.getTitle();
                C63149t.m196497a(interfaceC2252x, modifier, heading, !(title == null || StringsKt.m130339n0(title)), moduleState.getIsRequired());
                C63135m.m196450a(interfaceC2252x, modifier, moduleState.getDescription());
                interfaceC2252x2 = interfaceC2252x;
                modifier2 = modifier;
                function2 = onFieldValueChange;
                function1 = onInfoLinkClick;
                function12 = onAction;
                function13 = onRemoteInputFieldValidation;
                C63147s.m196492a(interfaceC2252x2, modifier2, moduleState.m106260f(), function2, function1, function12, function13);
            } else {
                interfaceC2252x2 = interfaceC2252x;
                modifier2 = modifier;
                function2 = onFieldValueChange;
                function1 = onInfoLinkClick;
                function12 = onAction;
                function13 = onRemoteInputFieldValidation;
            }
            interfaceC2252x = interfaceC2252x2;
            modifier = modifier2;
            onFieldValueChange = function2;
            onInfoLinkClick = function1;
            onAction = function12;
            onRemoteInputFieldValidation = function13;
        }
    }
}
