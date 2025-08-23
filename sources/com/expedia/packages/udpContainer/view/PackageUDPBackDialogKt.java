package com.expedia.packages.udpContainer.view;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.packages.C16389R;
import com.expediagroup.egds.components.core.composables.C18450q;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;

/* compiled from: PackageUDPBackDialog.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001aC\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"", "isPackageUDPBackButtonEnabled", "Lkotlin/Function0;", "", "onStartOver", "onDismiss", "", "title", GrowthMobileProviderImpl.MESSAGE, "PackageUDPBackDialog", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackageUDPBackDialogKt {
    public static final void PackageUDPBackDialog(final boolean z14, @NotNull final Function0<Unit> onStartOver, @NotNull Function0<Unit> onDismiss, @NotNull String title, @NotNull String message, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final String str;
        final String str2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onStartOver, "onStartOver");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(866746079);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onStartOver) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(title) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(message) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = message;
            str = title;
            function0 = onDismiss;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(866746079, i15, -1, "com.expedia.packages.udpContainer.view.PackageUDPBackDialog (PackageUDPBackDialog.kt:16)");
            }
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(C71330i.m223057b(C10001R.string.cancel_button_text, interfaceC3048aMo12172C, 0), false, onDismiss);
            String strM223057b = C71330i.m223057b(z14 ? C16389R.string.go_back : C16389R.string.start_again, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1377733040);
            boolean z15 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.packages.udpContainer.view.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PackageUDPBackDialogKt.PackageUDPBackDialog$lambda$1$lambda$0(onStartOver);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {eGDSDialogButtonAttributes, new EGDSDialogButtonAttributes(strM223057b, false, (Function0) objMo12199O)};
            int i16 = i15 >> 9;
            C18450q.m46267d(title, message, EnumC46643c.f187444e, eGDSDialogButtonAttributesArr, onDismiss, interfaceC3048aMo12172C, (i16 & 112) | (i16 & 14) | 384 | (EGDSDialogButtonAttributes.f187439d << 9) | ((i15 << 6) & 57344));
            str = title;
            str2 = message;
            function0 = onDismiss;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udpContainer.view.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackageUDPBackDialogKt.PackageUDPBackDialog$lambda$2(z14, onStartOver, function0, str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackageUDPBackDialog$lambda$1$lambda$0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackageUDPBackDialog$lambda$2(boolean z14, Function0 function0, Function0 function02, String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        PackageUDPBackDialog(z14, function0, function02, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
