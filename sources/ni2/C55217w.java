package ni2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18450q;
import java.util.ArrayList;
import java.util.Arrays;
import ke.UITertiaryButton;
import ke.UiPrimaryButton;
import ke.UiSecondaryButton;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import org.jetbrains.annotations.NotNull;
import sy.LodgingPlainDialog;

/* compiled from: LodgingPlainAlertDialog.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lsy/k7;", "lodgingPlainDialog", "Lkotlin/Function0;", "", "onDismiss", "d", "(Lsy/k7;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "size", "Lmc3/c;", "h", "(I)Lmc3/c;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ni2.w */
/* loaded from: classes18.dex */
public final class C55217w {
    /* renamed from: d */
    public static final void m171828d(@NotNull final LodgingPlainDialog lodgingPlainDialog, @NotNull Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z14;
        UiPrimaryButton uiPrimaryButton;
        String primary;
        UiSecondaryButton uiSecondaryButton;
        String primary2;
        UITertiaryButton uITertiaryButton;
        String primary3;
        final Function0<Unit> onDismiss = function0;
        Intrinsics.checkNotNullParameter(lodgingPlainDialog, "lodgingPlainDialog");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-751994540);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingPlainDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-751994540, i16, -1, "com.eg.shareduicomponents.messages.LodgingPlainAlertDialog (LodgingPlainAlertDialog.kt:31)");
            }
            ArrayList arrayList = new ArrayList();
            LodgingPlainDialog.TertiaryUIButton tertiaryUIButton = lodgingPlainDialog.getTertiaryUIButton();
            if (tertiaryUIButton != null && (uITertiaryButton = tertiaryUIButton.getUITertiaryButton()) != null && (primary3 = uITertiaryButton.getPrimary()) != null) {
                arrayList.add(new EGDSDialogButtonAttributes(primary3, false, onDismiss, 2, null));
            }
            LodgingPlainDialog.SecondaryUIButton secondaryUIButton = lodgingPlainDialog.getSecondaryUIButton();
            if (secondaryUIButton == null || (uiSecondaryButton = secondaryUIButton.getUiSecondaryButton()) == null || (primary2 = uiSecondaryButton.getPrimary()) == null) {
                onDismiss = function0;
            } else {
                onDismiss = function0;
                arrayList.add(new EGDSDialogButtonAttributes(primary2, false, onDismiss, 2, null));
            }
            LodgingPlainDialog.PrimaryUIButton primaryUIButton = lodgingPlainDialog.getPrimaryUIButton();
            if (primaryUIButton != null && (uiPrimaryButton = primaryUIButton.getUiPrimaryButton()) != null && (primary = uiPrimaryButton.getPrimary()) != null) {
                arrayList.add(new EGDSDialogButtonAttributes(primary, true, onDismiss));
            }
            String title = lodgingPlainDialog.getTitle();
            if (title == null || title.length() == 0) {
                interfaceC3048aMo12172C.mo12271u(-1478634613);
                String strE0 = CollectionsKt.m123302E0(lodgingPlainDialog.m220605a(), " ", null, null, 0, null, null, 62, null);
                EnumC46643c enumC46643cM171832h = m171832h(arrayList.size());
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) arrayList.toArray(new EGDSDialogButtonAttributes[0]);
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr2 = (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length);
                interfaceC3048aMo12172C.mo12271u(1891973795);
                z14 = (i16 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ni2.u
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C55217w.m171830f(onDismiss);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18450q.m46268e(strE0, enumC46643cM171832h, eGDSDialogButtonAttributesArr2, (Function0) objMo12199O, interfaceC3048aMo12172C, EGDSDialogButtonAttributes.f187439d << 6);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1479009031);
                String title2 = lodgingPlainDialog.getTitle();
                Intrinsics.m123812g(title2);
                String strE02 = CollectionsKt.m123302E0(lodgingPlainDialog.m220605a(), " ", null, null, 0, null, null, 62, null);
                EnumC46643c enumC46643cM171832h2 = m171832h(arrayList.size());
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr3 = (EGDSDialogButtonAttributes[]) arrayList.toArray(new EGDSDialogButtonAttributes[0]);
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr4 = (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr3, eGDSDialogButtonAttributesArr3.length);
                interfaceC3048aMo12172C.mo12271u(1891963267);
                z14 = (i16 & 112) == 32;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: ni2.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C55217w.m171829e(onDismiss);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18450q.m46267d(title2, strE02, enumC46643cM171832h2, eGDSDialogButtonAttributesArr4, (Function0) objMo12199O2, interfaceC3048aMo12172C, EGDSDialogButtonAttributes.f187439d << 9);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ni2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55217w.m171831g(lodgingPlainDialog, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m171829e(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m171830f(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m171831g(LodgingPlainDialog lodgingPlainDialog, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m171828d(lodgingPlainDialog, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final EnumC46643c m171832h(int i14) {
        return i14 > 2 ? EnumC46643c.f187443d : EnumC46643c.f187444e;
    }
}
