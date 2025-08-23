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

/* compiled from: FullscreenDialog.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, m122960d2 = {"Lcq1/z;", "", "<init>", "()V", "Lcq1/v;", "dialogData", "", "h", "(Lcq1/v;)V", "g", "d", "(Landroidx/compose/runtime/a;I)V", "Ln0/i1;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "_showFullscreenDialog", "b", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cq1.z */
/* loaded from: classes18.dex */
public final class C20520z {

    /* renamed from: c */
    public static final int f70476c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public InterfaceC53449i1<Boolean> _showFullscreenDialog;

    /* renamed from: b, reason: from kotlin metadata */
    public InterfaceC53449i1<FullScreenDialogData> dialogData;

    /* renamed from: e */
    public static final Unit m59843e(C20520z c20520z, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c20520z.m59846d(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m59844f(C20520z c20520z, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c20520z.m59846d(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m59845i(C20520z c20520z, FullScreenDialogData fullScreenDialogData) {
        c20520z.m59847g();
        fullScreenDialogData.m59808g().invoke();
        return Unit.f159932a;
    }

    /* renamed from: d */
    public final void m59846d(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1647432088);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1647432088, i15, -1, "com.eg.shareduicomponents.common.composable.FullScreenDialogHelper.Dialog (FullscreenDialog.kt:102)");
            }
            interfaceC3048aMo12172C.mo12271u(759342565);
            InterfaceC53449i1<FullScreenDialogData> interfaceC53449i1 = null;
            if (this._showFullscreenDialog == null) {
                interfaceC3048aMo12172C.mo12271u(759345097);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                this._showFullscreenDialog = (InterfaceC53449i1) objMo12199O;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(759346880);
            if (this.dialogData == null) {
                interfaceC3048aMo12172C.mo12271u(759348730);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(new FullScreenDialogData(null, null, null, null, null, null, null, 0, null, 511, null), null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                this.dialogData = (InterfaceC53449i1) objMo12199O2;
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53449i1<Boolean> interfaceC53449i12 = this._showFullscreenDialog;
            if (interfaceC53449i12 == null) {
                Intrinsics.m123828w("_showFullscreenDialog");
                interfaceC53449i12 = null;
            }
            if (!interfaceC53449i12.getValue().booleanValue()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cq1.x
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C20520z.m59843e(this.f70470d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            InterfaceC53449i1<FullScreenDialogData> interfaceC53449i13 = this.dialogData;
            if (interfaceC53449i13 == null) {
                Intrinsics.m123828w("dialogData");
            } else {
                interfaceC53449i1 = interfaceC53449i13;
            }
            C20464f0.m59697m(interfaceC53449i1.getValue(), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: cq1.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20520z.m59844f(this.f70472d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public final void m59847g() {
        InterfaceC53449i1<Boolean> interfaceC53449i1 = this._showFullscreenDialog;
        InterfaceC53449i1<FullScreenDialogData> interfaceC53449i12 = null;
        if (interfaceC53449i1 == null) {
            Intrinsics.m123828w("_showFullscreenDialog");
            interfaceC53449i1 = null;
        }
        interfaceC53449i1.setValue(Boolean.FALSE);
        InterfaceC53449i1<FullScreenDialogData> interfaceC53449i13 = this.dialogData;
        if (interfaceC53449i13 == null) {
            Intrinsics.m123828w("dialogData");
        } else {
            interfaceC53449i12 = interfaceC53449i13;
        }
        interfaceC53449i12.setValue(new FullScreenDialogData(null, null, null, null, null, null, null, 0, null, 511, null));
    }

    /* renamed from: h */
    public final void m59848h(@NotNull final FullScreenDialogData dialogData) {
        InterfaceC53449i1<FullScreenDialogData> interfaceC53449i1;
        Intrinsics.checkNotNullParameter(dialogData, "dialogData");
        if (this._showFullscreenDialog == null) {
            throw new ExceptionInInitializerError("FullScreenDialog.Dialog() not found in current Composable structure");
        }
        InterfaceC53449i1<FullScreenDialogData> interfaceC53449i12 = this.dialogData;
        InterfaceC53449i1<Boolean> interfaceC53449i13 = null;
        if (interfaceC53449i12 == null) {
            Intrinsics.m123828w("dialogData");
            interfaceC53449i1 = null;
        } else {
            interfaceC53449i1 = interfaceC53449i12;
        }
        interfaceC53449i1.setValue(FullScreenDialogData.m59804d(dialogData, null, null, null, null, null, new Function0() { // from class: cq1.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C20520z.m59845i(this.f70468d, dialogData);
            }
        }, null, 0, null, 479, null));
        InterfaceC53449i1<Boolean> interfaceC53449i14 = this._showFullscreenDialog;
        if (interfaceC53449i14 == null) {
            Intrinsics.m123828w("_showFullscreenDialog");
        } else {
            interfaceC53449i13 = interfaceC53449i14;
        }
        interfaceC53449i13.setValue(Boolean.TRUE);
    }
}
