package com.expedia.trips.legacy;

import android.content.Context;
import android.view.View;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.AbstractC4020m0;
import androidx.fragment.app.C4044y0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LegacyTripsView.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001au\u0010\u0013\u001a\u00020\u0010\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2,\u0010\u0012\u001a(\u0012\u0004\u0012\u00020\r\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00100\f¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aH\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u001d\u0010\u0017\u001a\u0019\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\f¢\u0006\u0002\b\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001b\u001a\u0004\u0018\u00010\n\"\b\b\u0000\u0010\u0001*\u00020\u0000H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a)\u0010\u001d\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Landroidx/fragment/app/Fragment;", "T", "Landroidx/compose/ui/Modifier;", "modifier", "", "refreshing", "", "containerId", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "tripsViewArgs", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lkotlin/Function2;", "Landroidx/fragment/app/m0;", "Lkotlin/ParameterName;", "name", "", "Lkotlin/ExtensionFunctionType;", "commit", "LegacyTripsView", "(Landroidx/compose/ui/Modifier;ZILcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Landroidx/fragment/app/FragmentManager;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Landroid/content/Context;", "context", "block", "Landroidx/fragment/app/FragmentContainerView;", "childFragmentFactory", "(Landroid/content/Context;ILandroidx/fragment/app/FragmentManager;Lkotlin/jvm/functions/Function2;)Landroidx/fragment/app/FragmentContainerView;", "rememberTemplateFragmentManager", "(Landroidx/compose/runtime/a;I)Landroidx/fragment/app/FragmentManager;", "refreshFragment", "(Landroidx/fragment/app/FragmentManager;ILcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)V", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LegacyTripsViewKt {
    /* JADX WARN: Removed duplicated region for block: B:101:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T extends androidx.fragment.app.Fragment> void LegacyTripsView(androidx.compose.p019ui.Modifier r18, final boolean r19, final int r20, @org.jetbrains.annotations.NotNull final com.expedia.bookings.androidcommon.navigation.TripsViewArgs r21, androidx.fragment.app.FragmentManager r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.fragment.app.AbstractC4020m0, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.legacy.LegacyTripsViewKt.LegacyTripsView(androidx.compose.ui.Modifier, boolean, int, com.expedia.bookings.androidcommon.navigation.TripsViewArgs, androidx.fragment.app.FragmentManager, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FragmentContainerView LegacyTripsView$lambda$3$lambda$2(int i14, FragmentManager fragmentManager, Function2 function2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return childFragmentFactory(context, i14, fragmentManager, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LegacyTripsView$lambda$4(Modifier modifier, boolean z14, int i14, TripsViewArgs tripsViewArgs, FragmentManager fragmentManager, Function2 function2, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        LegacyTripsView(modifier, z14, i14, tripsViewArgs, fragmentManager, function2, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    private static final FragmentContainerView childFragmentFactory(Context context, int i14, final FragmentManager fragmentManager, final Function2<? super AbstractC4020m0, ? super Integer, Unit> function2) {
        final FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        fragmentContainerView.setId(i14);
        fragmentContainerView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.expedia.trips.legacy.LegacyTripsViewKt$childFragmentFactory$1$1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v14) {
                Intrinsics.checkNotNullParameter(v14, "v");
                FragmentManager fragmentManager2 = fragmentManager;
                if (fragmentManager2 != null) {
                    Function2<AbstractC4020m0, Integer, Unit> function22 = function2;
                    AbstractC4020m0 abstractC4020m0M18184r = fragmentManager2.m18184r();
                    Intrinsics.checkNotNullExpressionValue(abstractC4020m0M18184r, "beginTransaction()");
                    function22.invoke(abstractC4020m0M18184r, Integer.valueOf(v14.getId()));
                    abstractC4020m0M18184r.mo18253l();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v14) {
                Fragment fragmentM18174n0;
                Intrinsics.checkNotNullParameter(v14, "v");
                fragmentContainerView.removeOnAttachStateChangeListener(this);
                FragmentManager fragmentManager2 = fragmentManager;
                if (fragmentManager2 != null && (fragmentM18174n0 = fragmentManager2.m18174n0(v14.getId())) != null) {
                    AbstractC4020m0 abstractC4020m0M18184r = fragmentManager.m18184r();
                    Intrinsics.checkNotNullExpressionValue(abstractC4020m0M18184r, "beginTransaction()");
                    abstractC4020m0M18184r.mo18257q(fragmentM18174n0);
                    abstractC4020m0M18184r.mo18253l();
                }
                fragmentContainerView.setId(-1);
            }
        });
        return fragmentContainerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshFragment(FragmentManager fragmentManager, int i14, TripsViewArgs tripsViewArgs) {
        Fragment fragmentM18174n0;
        if (fragmentManager == null || (fragmentM18174n0 = fragmentManager.m18174n0(i14)) == null) {
            return;
        }
        AbstractLegacyTripsFragment abstractLegacyTripsFragment = fragmentM18174n0 instanceof AbstractLegacyTripsFragment ? (AbstractLegacyTripsFragment) fragmentM18174n0 : null;
        if (abstractLegacyTripsFragment != null) {
            abstractLegacyTripsFragment.refresh(tripsViewArgs);
        }
    }

    private static final <T extends Fragment> FragmentManager rememberTemplateFragmentManager(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(77555963);
        if (C3049b.m12463J()) {
            C3049b.m12472S(77555963, i14, -1, "com.expedia.trips.legacy.rememberTemplateFragmentManager (LegacyTripsView.kt:80)");
        }
        View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
        Object obj = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        interfaceC3048a.mo12271u(1592135595);
        boolean zMo12268t = interfaceC3048a.mo12268t(view) | interfaceC3048a.mo12268t(obj);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            try {
                objMo12199O = C4044y0.m18525a(view).getChildFragmentManager();
            } catch (IllegalStateException unused) {
                FragmentActivity fragmentActivity = obj instanceof FragmentActivity ? (FragmentActivity) obj : null;
                objMo12199O = fragmentActivity != null ? fragmentActivity.getSupportFragmentManager() : null;
            }
            interfaceC3048a.mo12187I(objMo12199O);
        }
        FragmentManager fragmentManager = (FragmentManager) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fragmentManager;
    }
}
