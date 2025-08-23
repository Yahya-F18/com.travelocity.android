package a02;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollVisibleItemStyle;
import p396l2.C42759h;

/* compiled from: CollectionCarousel.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0081\u0001\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2,\u0010\u0015\u001a(\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\u000e¢\u0006\u0002\b\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a²\u0006\u000e\u0010\u0019\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "itemCount", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Lna3/a;", "innerPaddingStyle", "Lna3/d;", "visibleItemStyle", "Landroidx/compose/ui/c$c;", "contentAlignment", "", "snapEnabled", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/k;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "Lkotlin/ExtensionFunctionType;", "carouselContent", "d", "(Landroidx/compose/ui/Modifier;ILandroidx/compose/foundation/lazy/LazyListState;Lna3/a;Lna3/d;Landroidx/compose/ui/c$c;ZLkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "carouselWidth", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a02.d */
/* loaded from: classes19.dex */
public final class C0047d {
    /* JADX WARN: Removed duplicated region for block: B:110:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0116  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m124d(androidx.compose.p019ui.Modifier r21, final int r22, androidx.compose.foundation.lazy.LazyListState r23, na3.AbstractC53901a r24, na3.CarouselFreeScrollVisibleItemStyle r25, androidx.compose.p019ui.InterfaceC3070c.c r26, boolean r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function4<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 709
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a02.C0047d.m124d(androidx.compose.ui.Modifier, int, androidx.compose.foundation.lazy.LazyListState, na3.a, na3.d, androidx.compose.ui.c$c, boolean, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m125e(Modifier modifier, int i14, LazyListState lazyListState, AbstractC53901a abstractC53901a, CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle, InterfaceC3070c.c cVar, boolean z14, Function4 function4, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m124d(modifier, i14, lazyListState, abstractC53901a, carouselFreeScrollVisibleItemStyle, cVar, z14, function4, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final float m126f(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: g */
    public static final void m127g(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: h */
    public static final Unit m128h(InterfaceC53449i1 interfaceC53449i1, C42759h c42759h) {
        m127g(interfaceC53449i1, c42759h.m134769v());
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m129i(Modifier modifier, int i14, LazyListState lazyListState, AbstractC53901a abstractC53901a, CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle, InterfaceC3070c.c cVar, boolean z14, Function4 function4, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m124d(modifier, i14, lazyListState, abstractC53901a, carouselFreeScrollVisibleItemStyle, cVar, z14, function4, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
