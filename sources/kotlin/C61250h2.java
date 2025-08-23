package kotlin;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18432h;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsButton;
import io.ably.lib.transport.Defaults;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import org.jetbrains.annotations.NotNull;
import p222ey.UniversalProfileAvatarChangeComponentFragment;
import p222ey.UniversalProfileDialogFragment;
import p222ey.UniversalProfileHeadingFragment;
import qr1.C62963h;
import wb3.AbstractC79142e;
import wb3.EnumC79139b;
import wb3.EnumC79141d;

/* compiled from: ErrorBanner.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a?\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\bH\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a3\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"", "errorDescription", "errorIconToken", "", "o", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Ley/g3;", "profileDialogFragment", "Lkotlin/Function1;", "", "onCancel", "onSettings", "q", "(Ley/g3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lpw1/x1;", "deniedPermissionType", "Ley/s$e;", "appPermission", Defaults.ABLY_VERSION_PARAM, "(Lpw1/x1;Ley/s$e;Landroidx/compose/runtime/a;I)Ley/g3;", "Lkotlin/Function0;", "onNeverMind", "onDiscard", "j", "(Ley/g3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "w", "(Landroid/content/Context;)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw1.h2 */
/* loaded from: classes18.dex */
public final class C61250h2 {

    /* compiled from: ErrorBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw1.h2$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f243558a;

        static {
            int[] iArr = new int[EnumC61329x1.values().length];
            try {
                iArr[EnumC61329x1.f243884d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC61329x1.f243885e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f243558a = iArr;
        }
    }

    /* renamed from: j */
    public static final void m191230j(@NotNull final UniversalProfileDialogFragment profileDialogFragment, @NotNull final Function0<Unit> onNeverMind, @NotNull final Function0<Unit> onDiscard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(profileDialogFragment, "profileDialogFragment");
        Intrinsics.checkNotNullParameter(onNeverMind, "onNeverMind");
        Intrinsics.checkNotNullParameter(onDiscard, "onDiscard");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1538943949);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(profileDialogFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onNeverMind) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDiscard) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1538943949, i15, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.DiscardDialog (ErrorBanner.kt:101)");
            }
            UniversalProfileHeadingFragment universalProfileHeadingFragment = profileDialogFragment.getHeading().getUniversalProfileHeadingFragment();
            String title = universalProfileHeadingFragment.getTitle();
            String description = universalProfileHeadingFragment.getDescription();
            EgdsButton egdsButton = profileDialogFragment.getCancelButton().getUniversalProfileButtonFragment().getButton().getEgdsButton();
            EgdsButton egdsButton2 = profileDialogFragment.getConfirmButton().getUniversalProfileButtonFragment().getButton().getEgdsButton();
            if (description != null && title != null) {
                EnumC46643c enumC46643c = EnumC46643c.f187444e;
                String strValueOf = String.valueOf(egdsButton.getPrimary());
                interfaceC3048aMo12172C.mo12271u(599900412);
                boolean z14 = (i15 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: pw1.y1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61250h2.m191234n(onNeverMind);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(strValueOf, false, (Function0) objMo12199O, 2, null);
                String strValueOf2 = String.valueOf(egdsButton2.getPrimary());
                interfaceC3048aMo12172C.mo12271u(599907674);
                boolean z15 = (i15 & 896) == 256;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: pw1.z1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61250h2.m191231k(onDiscard);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {eGDSDialogButtonAttributes, new EGDSDialogButtonAttributes(strValueOf2, true, (Function0) objMo12199O2)};
                interfaceC3048aMo12172C.mo12271u(599910057);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: pw1.a2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61250h2.m191232l();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18450q.m46267d(title, description, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O3, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 24960);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw1.b2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61250h2.m191233m(profileDialogFragment, onNeverMind, onDiscard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m191231k(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m191232l() {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m191233m(UniversalProfileDialogFragment universalProfileDialogFragment, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191230j(universalProfileDialogFragment, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m191234n(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m191235o(@NotNull final String errorDescription, @NotNull final String errorIconToken, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(errorDescription, "errorDescription");
        Intrinsics.checkNotNullParameter(errorIconToken, "errorIconToken");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2079627879);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(errorDescription) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(errorIconToken) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2079627879, i15, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.ErrorBanner (ErrorBanner.kt:27)");
            }
            int i16 = i15;
            AbstractC79142e.b bVar = new AbstractC79142e.b(EnumC79139b.f325966e);
            Integer numM195972m = C62963h.m195972m(errorIconToken, null, interfaceC3048aMo12172C, (i16 >> 3) & 14, 1);
            EnumC79141d enumC79141d = EnumC79141d.f325972e;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C18432h.m45947j(C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i17), c18518c.m48144E5(interfaceC3048aMo12172C, i17), c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, 8, null), "ErrorBanner"), bVar, null, errorDescription, numM195972m, null, enumC79141d, interfaceC3048aMo12172C, (AbstractC79142e.b.f325980c << 3) | 1572864 | ((i16 << 9) & 7168), 36);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw1.g2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61250h2.m191236p(errorDescription, errorIconToken, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m191236p(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191235o(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m191237q(@NotNull final UniversalProfileDialogFragment profileDialogFragment, @NotNull final Function1<? super Boolean, Unit> onCancel, @NotNull final Function1<? super Boolean, Unit> onSettings, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(profileDialogFragment, "profileDialogFragment");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onSettings, "onSettings");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(521826805);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(profileDialogFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCancel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSettings) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(521826805, i15, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.GoToSettingsDialog (ErrorBanner.kt:48)");
            }
            String title = profileDialogFragment.getHeading().getUniversalProfileHeadingFragment().getTitle();
            String title2 = profileDialogFragment.getTitle();
            EgdsButton egdsButton = profileDialogFragment.getCancelButton().getUniversalProfileButtonFragment().getButton().getEgdsButton();
            EgdsButton egdsButton2 = profileDialogFragment.getConfirmButton().getUniversalProfileButtonFragment().getButton().getEgdsButton();
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            if (title != null) {
                EnumC46643c enumC46643c = EnumC46643c.f187444e;
                String strValueOf = String.valueOf(egdsButton.getPrimary());
                interfaceC3048aMo12172C.mo12271u(-560748636);
                boolean z14 = (i15 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: pw1.c2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61250h2.m191238r(onCancel);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(strValueOf, false, (Function0) objMo12199O, 2, null);
                String strValueOf2 = String.valueOf(egdsButton2.getPrimary());
                interfaceC3048aMo12172C.mo12271u(-560741224);
                boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: pw1.d2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61250h2.m191239s(onSettings, context);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {eGDSDialogButtonAttributes, new EGDSDialogButtonAttributes(strValueOf2, true, (Function0) objMo12199O2)};
                interfaceC3048aMo12172C.mo12271u(-560737105);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: pw1.e2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61250h2.m191240t();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18450q.m46267d(title2, title, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O3, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 24960);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw1.f2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61250h2.m191241u(profileDialogFragment, onCancel, onSettings, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m191238r(Function1 function1) {
        function1.invoke(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m191239s(Function1 function1, Context context) {
        function1.invoke(Boolean.FALSE);
        m191243w(context);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m191240t() {
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m191241u(UniversalProfileDialogFragment universalProfileDialogFragment, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191237q(universalProfileDialogFragment, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: v */
    public static final UniversalProfileDialogFragment m191242v(@NotNull EnumC61329x1 deniedPermissionType, @NotNull UniversalProfileAvatarChangeComponentFragment.AppPermission appPermission, InterfaceC3048a interfaceC3048a, int i14) {
        UniversalProfileDialogFragment universalProfileDialogFragment;
        Intrinsics.checkNotNullParameter(deniedPermissionType, "deniedPermissionType");
        Intrinsics.checkNotNullParameter(appPermission, "appPermission");
        interfaceC3048a.mo12271u(-161521460);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-161521460, i14, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.getProfileDialogFragment (ErrorBanner.kt:84)");
        }
        int i15 = a.f243558a[deniedPermissionType.ordinal()];
        if (i15 == 1) {
            universalProfileDialogFragment = appPermission.getCameraAccess().getUniversalProfileDialogFragment();
        } else {
            if (i15 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            universalProfileDialogFragment = appPermission.getPhotoAccess().getUniversalProfileDialogFragment();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return universalProfileDialogFragment;
    }

    /* renamed from: w */
    public static final void m191243w(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        intent.addCategory("android.intent.category.DEFAULT");
        intent.addFlags(268435456);
        intent.addFlags(1073741824);
        intent.addFlags(8388608);
        context.startActivity(intent);
    }
}
