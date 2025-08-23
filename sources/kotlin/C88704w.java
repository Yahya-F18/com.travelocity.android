package kotlin;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.p063eg.shareduicomponents.customerprofile.C9139R;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import tm.UniversalProfileDialog;

/* compiled from: ProfileDialog.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a3\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ltm/z6;", "universalProfileDialog", "Lkotlin/Function0;", "", "onCancel", "onConfirm", "b", "(Ltm/z6;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zv1.w */
/* loaded from: classes18.dex */
public final class C88704w {
    /* renamed from: b */
    public static final void m278664b(@NotNull final UniversalProfileDialog universalProfileDialog, @NotNull final Function0<Unit> onCancel, @NotNull Function0<Unit> onConfirm, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final Function0<Unit> function0;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(universalProfileDialog, "universalProfileDialog");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-990122340);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(universalProfileDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCancel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onConfirm) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onConfirm;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-990122340, i16, -1, "com.eg.shareduicomponents.customerprofile.common.ProfileDialog (ProfileDialog.kt:15)");
            }
            String description = universalProfileDialog.getHeading().getUniversalProfileHeading().getDescription();
            if (description == null) {
                description = "";
            }
            String str = description;
            String title = universalProfileDialog.getTitle();
            String primary = universalProfileDialog.getConfirmButton().getUniversalProfileButton().getButton().getEgdsButton().getPrimary();
            interfaceC3048aMo12172C.mo12271u(-573129234);
            if (primary == null) {
                primary = C71330i.m223057b(C9139R.string.continue_text, interfaceC3048aMo12172C, 0);
            }
            String str2 = primary;
            interfaceC3048aMo12172C.mo12262r();
            String primary2 = universalProfileDialog.getCancelButton().getUniversalProfileButton().getButton().getEgdsButton().getPrimary();
            interfaceC3048aMo12172C.mo12271u(-573123790);
            if (primary2 == null) {
                primary2 = C71330i.m223057b(C9139R.string.cancel_undo_button, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(primary2, false, onCancel, 2, null);
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes2 = new EGDSDialogButtonAttributes(str2, false, onConfirm, 2, null);
            function0 = onConfirm;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18450q.m46267d(title, str, EnumC46643c.f187444e, new EGDSDialogButtonAttributes[]{eGDSDialogButtonAttributes, eGDSDialogButtonAttributes2}, onCancel, interfaceC3048a2, (EGDSDialogButtonAttributes.f187439d << 9) | 384 | (57344 & (i16 << 9)));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zv1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88704w.m278665c(universalProfileDialog, onCancel, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m278665c(UniversalProfileDialog universalProfileDialog, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m278664b(universalProfileDialog, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
