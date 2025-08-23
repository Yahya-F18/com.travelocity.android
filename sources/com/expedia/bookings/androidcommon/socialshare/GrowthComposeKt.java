package com.expedia.bookings.androidcommon.socialshare;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.socialshare.data.GrowthConstants;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import kotlin.C20482l0;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: GrowthCompose.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/GrowthButtonViewModel;", "viewModel", "", "GrowthShareButton", "(Lcom/expedia/bookings/androidcommon/socialshare/GrowthButtonViewModel;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "GrowthShareButtonTravelGuideScreenCall", "(Lcom/expedia/bookings/androidcommon/socialshare/GrowthButtonViewModel;Landroid/content/Context;Landroidx/compose/runtime/a;I)V", "", "shouldShow", "GrowthLoadingDialog", "(ZLandroidx/compose/runtime/a;I)V", "Lkotlin/Function0;", "onDismiss", "GrowthErrorDialog", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class GrowthComposeKt {
    private static final void GrowthErrorDialog(final boolean z14, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1921608983);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1921608983, i15, -1, "com.expedia.bookings.androidcommon.socialshare.GrowthErrorDialog (GrowthCompose.kt:86)");
            }
            if (z14) {
                String strM223057b = C71330i.m223057b(C10001R.string.growth_share_dialog_error_message, interfaceC3048aMo12172C, 0);
                EnumC46643c enumC46643c = EnumC46643c.f187444e;
                function02 = function0;
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {new EGDSDialogButtonAttributes(C71330i.m223057b(C10001R.string.button_text_ok, interfaceC3048aMo12172C, 0), false, function02, 2, null)};
                interfaceC3048aMo12172C.mo12271u(1860930479);
                boolean z15 = (i15 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.socialshare.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GrowthComposeKt.GrowthErrorDialog$lambda$9$lambda$8(function02);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18450q.m46268e(strM223057b, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 6) | 48);
            } else {
                function02 = function0;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.socialshare.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GrowthComposeKt.GrowthErrorDialog$lambda$10(z14, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GrowthErrorDialog$lambda$10(boolean z14, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        GrowthErrorDialog(z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GrowthErrorDialog$lambda$9$lambda$8(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    private static final void GrowthLoadingDialog(final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(6010769);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(6010769, i15, -1, "com.expedia.bookings.androidcommon.socialshare.GrowthLoadingDialog (GrowthCompose.kt:71)");
            }
            if (z14) {
                C20482l0.m59713d(null, null, new C3632f(false, false, false, 4, (DefaultConstructorMarker) null), interfaceC3048aMo12172C, 384, 3);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.socialshare.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GrowthComposeKt.GrowthLoadingDialog$lambda$7(z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GrowthLoadingDialog$lambda$7(boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        GrowthLoadingDialog(z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void GrowthShareButton(@NotNull final GrowthButtonViewModel viewModel, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1879523295);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1879523295, i15, -1, "com.expedia.bookings.androidcommon.socialshare.GrowthShareButton (GrowthCompose.kt:25)");
            }
            boolean z14 = false;
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(viewModel.getShowLoading(), null, interfaceC3048aMo12172C, 0, 1);
            InterfaceC53426d3 interfaceC53426d3M167615b2 = C53493s2.m167615b(viewModel.getShowError(), null, interfaceC3048aMo12172C, 0, 1);
            InterfaceC53426d3 interfaceC53426d3M167614a = C53493s2.m167614a(viewModel.getShouldShow(), Boolean.FALSE, null, interfaceC3048aMo12172C, 48, 2);
            GrowthLoadingDialog(((Boolean) interfaceC53426d3M167615b.getValue()).booleanValue(), interfaceC3048aMo12172C, 0);
            boolean zBooleanValue = ((Boolean) interfaceC53426d3M167615b2.getValue()).booleanValue();
            interfaceC3048aMo12172C.mo12271u(1799137316);
            int i16 = i15 & 14;
            boolean z15 = i16 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(viewModel));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new GrowthComposeKt$GrowthShareButton$1$1(viewModel);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            GrowthErrorDialog(zBooleanValue, (Function0) ((KFunction) objMo12199O), interfaceC3048aMo12172C, 0);
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            if (((Boolean) interfaceC53426d3M167614a.getValue()).booleanValue()) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, GrowthConstants.BUTTON_TAG);
                AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null);
                AbstractC82436f.IconOnly iconOnly = new AbstractC82436f.IconOnly(C10001R.drawable.ic_share, C71330i.m223057b(C10001R.string.share_action_content_description, interfaceC3048aMo12172C, 0));
                interfaceC3048aMo12172C.mo12271u(1799153895);
                if (i16 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(viewModel))) {
                    z14 = true;
                }
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context) | z14;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.bookings.androidcommon.socialshare.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GrowthComposeKt.GrowthShareButton$lambda$2$lambda$1(viewModel, context);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45618g(tertiary, (Function0) objMo12199O2, modifierM15206a, iconOnly, null, null, false, false, false, null, interfaceC3048aMo12172C, 390, 1008);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.socialshare.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GrowthComposeKt.GrowthShareButton$lambda$3(viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GrowthShareButton$lambda$2$lambda$1(GrowthButtonViewModel growthButtonViewModel, Context context) {
        growthButtonViewModel.onClick(context);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GrowthShareButton$lambda$3(GrowthButtonViewModel growthButtonViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        GrowthShareButton(growthButtonViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void GrowthShareButtonTravelGuideScreenCall(@NotNull final GrowthButtonViewModel viewModel, @NotNull final Context context, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2133294136);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2133294136, i15, -1, "com.expedia.bookings.androidcommon.socialshare.GrowthShareButtonTravelGuideScreenCall (GrowthCompose.kt:50)");
            }
            boolean z14 = false;
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(viewModel.getShowLoading(), null, interfaceC3048aMo12172C, 0, 1);
            InterfaceC53426d3 interfaceC53426d3M167615b2 = C53493s2.m167615b(viewModel.getShowError(), null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(1836850124);
            if (((Boolean) interfaceC53426d3M167615b.getValue()).booleanValue()) {
                GrowthLoadingDialog(((Boolean) interfaceC53426d3M167615b.getValue()).booleanValue(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1836852799);
            if (((Boolean) interfaceC53426d3M167615b2.getValue()).booleanValue()) {
                boolean zBooleanValue = ((Boolean) interfaceC53426d3M167615b2.getValue()).booleanValue();
                interfaceC3048aMo12172C.mo12271u(1836854838);
                boolean z15 = (i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(viewModel));
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new GrowthComposeKt$GrowthShareButtonTravelGuideScreenCall$1$1(viewModel);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                GrowthErrorDialog(zBooleanValue, (Function0) ((KFunction) objMo12199O), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (!((Boolean) interfaceC53426d3M167615b2.getValue()).booleanValue() && !((Boolean) interfaceC53426d3M167615b.getValue()).booleanValue()) {
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(1836858417);
                if ((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(viewModel))) {
                    z14 = true;
                }
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context) | z14;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new GrowthComposeKt$GrowthShareButtonTravelGuideScreenCall$2$1(viewModel, context, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.socialshare.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GrowthComposeKt.GrowthShareButtonTravelGuideScreenCall$lambda$6(viewModel, context, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GrowthShareButtonTravelGuideScreenCall$lambda$6(GrowthButtonViewModel growthButtonViewModel, Context context, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        GrowthShareButtonTravelGuideScreenCall(growthButtonViewModel, context, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
