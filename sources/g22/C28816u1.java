package g22;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import b22.AbstractC5880b;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import f22.InterfaceC26297a;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import p485oo.UisPrimeClientAnalytics;
import y12.ClientSideAnalytics;
import y12.Tab;
import y12.TabsConfig;
import y12.TemplateComponent;
import z12.C86505b;

/* compiled from: Tabs.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ly12/u0;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Landroidx/compose/ui/Modifier;", "modifier", "Lf22/a;", "viewModel", "", "d", "(Ly12/u0;Landroidx/compose/ui/Modifier;Lf22/a;Landroidx/compose/runtime/a;II)V", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g22.u1 */
/* loaded from: classes19.dex */
public final class C28816u1 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m85867d(@org.jetbrains.annotations.NotNull final y12.TemplateComponent r15, androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final f22.InterfaceC26297a r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g22.C28816u1.m85867d(y12.u0, androidx.compose.ui.Modifier, f22.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m85868e(TemplateComponent templateComponent, Modifier modifier, InterfaceC26297a interfaceC26297a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85867d(templateComponent, modifier, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m85869f(InterfaceC53434f1 interfaceC53434f1, TabsConfig tabsConfig, InterfaceC26297a interfaceC26297a, int i14) {
        ClientSideAnalytics clientSideAnalyticsM271459e;
        interfaceC53434f1.setIntValue(i14);
        Tab tab = tabsConfig.m266406b().get(i14);
        interfaceC26297a.onAction(new AbstractC5880b.OnNavigationIntent(tabsConfig.m266406b().get(i14).getTarget()));
        UisPrimeClientAnalytics analytics = tab.getAnalytics();
        if (analytics != null && (clientSideAnalyticsM271459e = C86505b.m271459e(analytics)) != null) {
            interfaceC26297a.mo78035q0(clientSideAnalyticsM271459e);
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m85870g(TemplateComponent templateComponent, Modifier modifier, InterfaceC26297a interfaceC26297a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85867d(templateComponent, modifier, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
