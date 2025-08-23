package com.expedia.profile.utils;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.profile.utils.ProfileActionDialog;
import com.expediagroup.egds.components.core.composables.C18450q;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;

/* compiled from: ProfileActionDialogBuilder.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProfileActionDialog$Builder$build$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ ProfileActionDialog.Builder this$0;

    public ProfileActionDialog$Builder$build$1(ProfileActionDialog.Builder builder) {
        this.this$0 = builder;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr;
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-364689717, i14, -1, "com.expedia.profile.utils.ProfileActionDialog.Builder.build.<anonymous> (ProfileActionDialogBuilder.kt:82)");
        }
        if (((Boolean) this.this$0.showDialogOneActionTertiary.getValue()).booleanValue()) {
            String str = this.this$0.heading;
            String str2 = str == null ? "" : str;
            String str3 = this.this$0.dialogContent;
            String str4 = str3 == null ? "" : str3;
            EnumC46643c enumC46643c = this.this$0.egdsDialogButtonOrientation;
            List list = this.this$0.egdsDialogButtonAttributes;
            if (list == null || (eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) list.toArray(new EGDSDialogButtonAttributes[0])) == null) {
                eGDSDialogButtonAttributesArr = new EGDSDialogButtonAttributes[0];
            }
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr2 = (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length);
            interfaceC3048a.mo12271u(1324074309);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.profile.utils.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18450q.m46267d(str2, str4, enumC46643c, eGDSDialogButtonAttributesArr2, (Function0) objMo12199O, interfaceC3048a, (EGDSDialogButtonAttributes.f187439d << 9) | 24576);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
