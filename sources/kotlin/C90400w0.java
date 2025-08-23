package kotlin;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.p063eg.shareduicomponents.common.C9064R;
import java.util.Arrays;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import p005a3.C0149a;
import p607t1.C71330i;

/* compiled from: RequestNotificationsPermissionDialog.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a/\u0010\u0004\u001a\u00020\u00012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lkotlin/Function0;", "", "onDismiss", "onConfirm", PhoneLaunchActivity.TAG, "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cq1.w0, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C90400w0 {
    /* renamed from: f */
    public static final void m59833f(final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1130453202);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1901555087);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: cq1.r0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C90400w0.m59834g();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1901554031);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: cq1.s0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C90400w0.m59835h();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                function02 = (Function0) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1130453202, i16, -1, "com.eg.shareduicomponents.common.composable.RequestNotificationsPermissionDialog (RequestNotificationsPermissionDialog.kt:17)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(C71330i.m223057b(C9064R.string.enable_notifications_dialog_dismiss_button, interfaceC3048aMo12172C, 0), false, function0);
            String strM223057b = C71330i.m223057b(C9064R.string.enable_notifications_dialog_allow_button, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1901539022);
            boolean zMo12203Q = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: cq1.t0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90400w0.m59836i(function02, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            List listM123530q = C41063f.m123530q(eGDSDialogButtonAttributes, new EGDSDialogButtonAttributes(strM223057b, true, (Function0) objMo12199O3));
            String strM223057b2 = C71330i.m223057b(C9064R.string.enable_notifications_dialog_header, interfaceC3048aMo12172C, 0);
            String strM223057b3 = C71330i.m223057b(C9064R.string.enable_notifications_dialog_message, interfaceC3048aMo12172C, 0);
            EnumC46643c enumC46643c = EnumC46643c.f187444e;
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) listM123530q.toArray(new EGDSDialogButtonAttributes[0]);
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr2 = (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length);
            interfaceC3048aMo12172C.mo12271u(-1901516015);
            boolean z14 = (i16 & 14) == 4;
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function0() { // from class: cq1.u0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90400w0.m59837j(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18450q.m46267d(strM223057b2, strM223057b3, enumC46643c, eGDSDialogButtonAttributesArr2, (Function0) objMo12199O4, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cq1.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90400w0.m59838k(function0, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m59834g() {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m59835h() {
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m59836i(Function0 function0, Context context) {
        function0.invoke();
        Intent intentPutExtra = new Intent("android.settings.APP_NOTIFICATION_SETTINGS").addFlags(268435456).putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        C0149a.startActivity(context, intentPutExtra, null);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m59837j(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m59838k(Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m59833f(function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
