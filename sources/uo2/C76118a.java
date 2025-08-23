package uo2;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import fd3.EnumC27033d;
import fd3.EnumC27034e;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n93.C53876a;
import nd3.EnumC54973v;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p420m0.C45722a;
import p420m0.C45725d;
import rz2.C66903q;
import tz2.AbstractC74583o;
import w12.EnumC78671a;

/* compiled from: AppShellLayoutUtils.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u000f\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u000e\u0010\t\u001a\u000f\u0010\u000f\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u000f\u0010\t\u001a\u000f\u0010\u0010\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u0010\u0010\t\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001e\u001a\u00020\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0002¨\u0006\u001f"}, m122960d2 = {"Ll2/h;", "b", "(Landroidx/compose/runtime/a;I)F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lnd3/v;", "e", "(Landroidx/compose/runtime/a;I)Lnd3/v;", "", "j", "(Landroidx/compose/runtime/a;I)Z", "Landroid/content/Context;", "context", "i", "(Landroid/content/Context;)Z", "h", PhoneLaunchActivity.TAG, "g", "Landroid/app/Activity;", "Lm0/d;", "l", "(Landroid/app/Activity;Landroidx/compose/runtime/a;I)I", "incomingContext", "Landroidx/fragment/app/FragmentActivity;", "d", "(Landroid/content/Context;)Landroidx/fragment/app/FragmentActivity;", "", "id", "k", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "largeStandardSpacing", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uo2.a */
/* loaded from: classes2.dex */
public final class C76118a {
    /* renamed from: a */
    public static final float m238288a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(429307468);
        if (C3049b.m12463J()) {
            C3049b.m12472S(429307468, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.appshell.ui.getAppShellPageMargin (AppShellLayoutUtils.kt:31)");
        }
        FragmentActivity fragmentActivityM238291d = m238291d((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
        interfaceC3048a.mo12271u(567512321);
        C45725d c45725dM144057m = fragmentActivityM238291d == null ? null : C45725d.m144057m(m238299l(fragmentActivityM238291d, interfaceC3048a, 0));
        interfaceC3048a.mo12262r();
        C42759h c42759hM134760k = c45725dM144057m != null ? C42759h.m134760k(C53876a.m168814a(c45725dM144057m.getValue(), interfaceC3048a, 0)) : null;
        float fM134769v = c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.m134762p(0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134769v;
    }

    /* renamed from: b */
    public static final float m238289b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-684857064);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-684857064, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.appshell.ui.getBottomSheetTopPadding (AppShellLayoutUtils.kt:27)");
        }
        float fM48493w5 = C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48493w5;
    }

    @JvmName
    /* renamed from: c */
    public static final float m238290c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1913794183);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1913794183, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.appshell.ui.<get-largeStandardSpacing> (AppShellLayoutUtils.kt:24)");
        }
        float fM80227b = EnumC27033d.f99112g.m80227b(EnumC27034e.f99119e, interfaceC3048a, 54);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM80227b;
    }

    /* renamed from: d */
    public static final FragmentActivity m238291d(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof FragmentActivity) {
                return (FragmentActivity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    @NotNull
    /* renamed from: e */
    public static final EnumC54973v m238292e(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1598096617);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1598096617, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.appshell.ui.getToolbarMarginPageType (AppShellLayoutUtils.kt:35)");
        }
        EnumC54973v enumC54973v = m238297j(interfaceC3048a, 0) ? EnumC54973v.f217488e : EnumC54973v.f217489f;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return enumC54973v;
    }

    /* renamed from: f */
    public static final boolean m238293f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1150973872);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1150973872, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.appshell.ui.isAppShellBottomSheetExperiment (AppShellLayoutUtils.kt:68)");
        }
        boolean zM238298k = m238298k(EnumC78671a.f322525i.getId(), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zM238298k;
    }

    /* renamed from: g */
    public static final boolean m238294g(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(554552501);
        if (C3049b.m12463J()) {
            C3049b.m12472S(554552501, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.appshell.ui.isAppShellLayoutSpacingExperiment (AppShellLayoutUtils.kt:72)");
        }
        boolean zM238298k = m238298k(EnumC78671a.f322458T1.getId(), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zM238298k;
    }

    /* renamed from: h */
    public static final boolean m238295h(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(847674006);
        if (C3049b.m12463J()) {
            C3049b.m12472S(847674006, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.appshell.ui.isLargeScreenSize (AppShellLayoutUtils.kt:60)");
        }
        boolean z14 = ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp >= ((int) C18518c.f60317a.m48210N(interfaceC3048a, C18518c.f60318b));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: i */
    public static final boolean m238296i(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getConfiguration().screenWidthDp <= ((int) context.getResources().getDimension(C18515R.dimen.breakpoint__small__max));
    }

    /* renamed from: j */
    public static final boolean m238297j(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1587222942);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1587222942, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.appshell.ui.isSmallScreenSize (AppShellLayoutUtils.kt:39)");
        }
        boolean z14 = ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp <= ((int) C18518c.f60317a.m48234Q(interfaceC3048a, C18518c.f60318b));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: k */
    public static final boolean m238298k(String str, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1456030238);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1456030238, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.appshell.ui.isVariant (AppShellLayoutUtils.kt:95)");
        }
        boolean zIsVariant1 = ((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperimentAndLog(str).isVariant1();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zIsVariant1;
    }

    /* renamed from: l */
    public static final int m238299l(Activity activity, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-458914779);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-458914779, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.appshell.ui.windowWidthSize (AppShellLayoutUtils.kt:80)");
        }
        int widthSizeClass = C45722a.m144029a(activity, interfaceC3048a, i14 & 14).getWidthSizeClass();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return widthSizeClass;
    }
}
