package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: BottomSheetDialog.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcq1/j;", "", "<init>", "()V", "Lcq1/f;", "dialogData", "", "dismissOnBackPress", "dismissOnClickOutside", "", "h", "(Lcq1/f;ZZ)V", "g", "d", "(Landroidx/compose/runtime/a;I)V", "Ln0/i1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "showDialog", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cq1.j */
/* loaded from: classes18.dex */
public final class C20475j {

    /* renamed from: e */
    public static final int f70343e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public InterfaceC53449i1<Boolean> showDialog;

    /* renamed from: b, reason: from kotlin metadata */
    public InterfaceC53449i1<BottomSheetDialogData> dialogData;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean dismissOnBackPress = true;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean dismissOnClickOutside = true;

    /* renamed from: e */
    public static final Unit m59703e(C20475j c20475j, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c20475j.m59707d(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m59704f(C20475j c20475j, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c20475j.m59707d(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static /* synthetic */ void m59705i(C20475j c20475j, BottomSheetDialogData bottomSheetDialogData, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bottomSheetDialogData = new BottomSheetDialogData(null, null, 0, 7, null);
        }
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        if ((i14 & 4) != 0) {
            z15 = true;
        }
        c20475j.m59709h(bottomSheetDialogData, z14, z15);
    }

    /* renamed from: j */
    public static final Unit m59706j(C20475j c20475j, BottomSheetDialogData bottomSheetDialogData) {
        c20475j.m59708g();
        bottomSheetDialogData.m59684f().invoke();
        return Unit.f159932a;
    }

    /* renamed from: d */
    public final void m59707d(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(849199454);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(849199454, i15, -1, "com.eg.shareduicomponents.common.composable.BottomSheetDialogHelper.Dialog (BottomSheetDialog.kt:66)");
            }
            interfaceC3048aMo12172C.mo12271u(879801010);
            InterfaceC53449i1<BottomSheetDialogData> interfaceC53449i1 = null;
            if (this.showDialog == null) {
                interfaceC3048aMo12172C.mo12271u(879802860);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                this.showDialog = (InterfaceC53449i1) objMo12199O;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(879804644);
            if (this.dialogData == null) {
                interfaceC3048aMo12172C.mo12271u(879806494);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(new BottomSheetDialogData(null, null, 0, 7, null), null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                this.dialogData = (InterfaceC53449i1) objMo12199O2;
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53449i1<Boolean> interfaceC53449i12 = this.showDialog;
            if (interfaceC53449i12 == null) {
                Intrinsics.m123828w("showDialog");
                interfaceC53449i12 = null;
            }
            if (!interfaceC53449i12.getValue().booleanValue()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cq1.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C20475j.m59703e(this.f70310d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            boolean z14 = this.dismissOnBackPress;
            boolean z15 = this.dismissOnClickOutside;
            InterfaceC53449i1<BottomSheetDialogData> interfaceC53449i13 = this.dialogData;
            if (interfaceC53449i13 == null) {
                Intrinsics.m123828w("dialogData");
            } else {
                interfaceC53449i1 = interfaceC53449i13;
            }
            C20490o.m59775i(interfaceC53449i1.getValue(), z14, z15, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: cq1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20475j.m59704f(this.f70340d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public final void m59708g() {
        InterfaceC53449i1<Boolean> interfaceC53449i1 = this.showDialog;
        InterfaceC53449i1<BottomSheetDialogData> interfaceC53449i12 = null;
        if (interfaceC53449i1 == null) {
            Intrinsics.m123828w("showDialog");
            interfaceC53449i1 = null;
        }
        interfaceC53449i1.setValue(Boolean.FALSE);
        InterfaceC53449i1<BottomSheetDialogData> interfaceC53449i13 = this.dialogData;
        if (interfaceC53449i13 == null) {
            Intrinsics.m123828w("dialogData");
        } else {
            interfaceC53449i12 = interfaceC53449i13;
        }
        interfaceC53449i12.setValue(new BottomSheetDialogData(null, null, 0, 7, null));
    }

    /* renamed from: h */
    public final void m59709h(@NotNull final BottomSheetDialogData dialogData, boolean dismissOnBackPress, boolean dismissOnClickOutside) {
        Intrinsics.checkNotNullParameter(dialogData, "dialogData");
        if (this.showDialog == null) {
            throw new ExceptionInInitializerError("BottomSheetDialog.Dialog() not found in current Composable structure");
        }
        InterfaceC53449i1<BottomSheetDialogData> interfaceC53449i1 = this.dialogData;
        InterfaceC53449i1<Boolean> interfaceC53449i12 = null;
        if (interfaceC53449i1 == null) {
            Intrinsics.m123828w("dialogData");
            interfaceC53449i1 = null;
        }
        interfaceC53449i1.setValue(BottomSheetDialogData.m59681d(dialogData, new Function0() { // from class: cq1.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C20475j.m59706j(this.f70308d, dialogData);
            }
        }, null, 0, 6, null));
        InterfaceC53449i1<Boolean> interfaceC53449i13 = this.showDialog;
        if (interfaceC53449i13 == null) {
            Intrinsics.m123828w("showDialog");
        } else {
            interfaceC53449i12 = interfaceC53449i13;
        }
        interfaceC53449i12.setValue(Boolean.TRUE);
        this.dismissOnBackPress = dismissOnBackPress;
        this.dismissOnClickOutside = dismissOnClickOutside;
    }
}
