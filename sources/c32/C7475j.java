package c32;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import e52.C24064h;
import e52.C24082n;
import ge.EgdsStandardLink;
import ke.HttpURI;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: FlightsWebviewOrActionLink.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b²\u0006\u000e\u0010\n\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lge/x7;", "link", "Le52/h;", "actionHandler", "Landroidx/compose/ui/Modifier;", "modifier", "", "d", "(Lge/x7;Le52/h;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "showWebview", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c32.j */
/* loaded from: classes19.dex */
public final class C7475j {
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m31349d(@org.jetbrains.annotations.NotNull final ge.EgdsStandardLink r15, final e52.C24064h r16, androidx.compose.p019ui.Modifier r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c32.C7475j.m31349d(ge.x7, e52.h, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final boolean m31350e(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: f */
    public static final void m31351f(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: g */
    public static final Unit m31352g(HttpURI httpURI, InterfaceC74590v interfaceC74590v, EgdsStandardLink egdsStandardLink, C24064h c24064h, InterfaceC53449i1 interfaceC53449i1) {
        if ((httpURI != null ? httpURI.getValue() : null) != null) {
            m31351f(interfaceC53449i1, true);
            C68042r.m213549l(interfaceC74590v, egdsStandardLink.getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics());
        } else if (c24064h != null) {
            c24064h.mo70884b(C24082n.f85037a.m70981j(egdsStandardLink.getLinkAction().getUiLinkAction()));
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m31353h(InterfaceC53449i1 interfaceC53449i1) {
        m31351f(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m31354i(EgdsStandardLink egdsStandardLink, C24064h c24064h, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m31349d(egdsStandardLink, c24064h, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
