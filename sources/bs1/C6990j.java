package bs1;

import android.content.res.Resources;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p275h1.AbstractC31158c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: NoItemsScreen.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a]\u0010\u000e\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0006j\u0002`\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f*4\b\u0000\u0010\u0010\"\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u00062\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0006¨\u0006\u0011"}, m122960d2 = {"", "imageUrl", "Lbs1/e;", "content", "Lbs1/c;", "action", "Lkotlin/Function2;", "Lbs1/d;", "Las1/c;", "", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/common/NoItemsActionClick;", "onActionClick", "Lh1/c;", IconElement.JSON_PROPERTY_ICON, "e", "(Ljava/lang/String;Lbs1/e;Lbs1/c;Lkotlin/jvm/functions/Function2;Lh1/c;Landroidx/compose/runtime/a;II)V", "NoItemsActionClick", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bs1.j */
/* loaded from: classes18.dex */
public final class C6990j {
    /* JADX WARN: Removed duplicated region for block: B:103:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01dc  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m29814e(final java.lang.String r39, bs1.NoItemsContent r40, bs1.NoItemsAction r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super bs1.InterfaceC6984d, ? super as1.AnalyticsUiState, kotlin.Unit> r42, p275h1.AbstractC31158c r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45, final int r46) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1075
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bs1.C6990j.m29814e(java.lang.String, bs1.e, bs1.c, kotlin.jvm.functions.Function2, h1.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m29815f(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m29816g(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m29817h(Function2 function2, NoItemsAction noItemsAction) {
        function2.invoke(noItemsAction.getType(), noItemsAction.getClickAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m29818i(String str, NoItemsContent noItemsContent, NoItemsAction noItemsAction, Function2 function2, AbstractC31158c abstractC31158c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m29814e(str, noItemsContent, noItemsAction, function2, abstractC31158c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
