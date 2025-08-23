package ru1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import gt1.RemoteValidationData;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nu1.InterfaceC56158c;
import qr1.C62963h;
import sb3.IconData;

/* compiled from: FormModuleTextInputField.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aq\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001e\b\u0002\u0010\b\u001a\u0018\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lnu1/c;", "state", "Lkotlin/Function2;", "", "Lcom/eg/shareduicomponents/creditcard/models/typealiases/applicationform/EgdsElementId;", "", "onFieldValueChange", "Landroidx/compose/ui/focus/y;", "focusRequester", "Lkotlin/Function0;", "isFocused", "Lkotlin/Function1;", "Lgt1/a;", "onRemoteInputFieldValidation", "h", "(Landroidx/compose/ui/Modifier;Lnu1/c;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/focus/y;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lsb3/s;", "p", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)Lsb3/s;", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ru1.c0 */
/* loaded from: classes18.dex */
public final class C66006c0 {
    /* JADX WARN: Removed duplicated region for block: B:102:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0133  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m207117h(androidx.compose.p019ui.Modifier r30, @org.jetbrains.annotations.NotNull final nu1.InterfaceC56158c r31, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> r32, androidx.compose.p019ui.focus.C3143y r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, kotlin.jvm.functions.Function1<? super gt1.RemoteValidationData, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 773
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru1.C66006c0.m207117h(androidx.compose.ui.Modifier, nu1.c, kotlin.jvm.functions.Function2, androidx.compose.ui.focus.y, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m207118i(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m207119j(InterfaceC56158c interfaceC56158c, Function2 function2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC56158c.mo114284f(it);
        function2.invoke(interfaceC56158c.getId(), interfaceC56158c.getResult().m91638a().getValue());
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m207120k(final InterfaceC56158c interfaceC56158c, Function0 function0, final InterfaceC56158c interfaceC56158c2, final InterfaceC53449i1 interfaceC53449i1, final Function1 function1, InterfaceC3114f0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC56158c.mo114298k(it.mo12973b(), new Function0() { // from class: ru1.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C66006c0.m207121l(interfaceC56158c, interfaceC56158c2, interfaceC53449i1, function1);
            }
        });
        if (it.mo12972a()) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m207121l(InterfaceC56158c interfaceC56158c, InterfaceC56158c interfaceC56158c2, InterfaceC53449i1 interfaceC53449i1, Function1 function1) {
        if (interfaceC56158c.getRemoteValidationType() != null) {
            String value = interfaceC56158c2.getValue();
            if (!Intrinsics.m123810e(value, interfaceC53449i1.getValue())) {
                function1.invoke(new RemoteValidationData(interfaceC56158c.getId(), interfaceC56158c.getRemoteValidationType(), interfaceC56158c2.getValue()));
                interfaceC53449i1.setValue(value);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m207122m(Modifier modifier, InterfaceC56158c interfaceC56158c, Function2 function2, C3143y c3143y, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m207117h(modifier, interfaceC56158c, function2, c3143y, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m207123n() {
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m207124o(RemoteValidationData remoteValidationData) {
        Intrinsics.checkNotNullParameter(remoteValidationData, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final IconData m207125p(Icon icon, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-704827113);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-704827113, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.fields.toIconData (FormModuleTextInputField.kt:81)");
        }
        Integer numM195972m = C62963h.m195972m(icon.getId(), "icon__", interfaceC3048a, 48, 0);
        IconData iconData = numM195972m != null ? new IconData(numM195972m.intValue(), icon.getDescription(), null, 4, null) : null;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iconData;
    }
}
