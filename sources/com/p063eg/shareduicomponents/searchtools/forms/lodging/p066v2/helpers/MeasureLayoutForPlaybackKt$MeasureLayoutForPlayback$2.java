package com.p063eg.shareduicomponents.searchtools.forms.lodging.p066v2.helpers;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.shareduicomponents.searchtools.forms.lodging.p066v2.helpers.MeasureLayoutForPlaybackKt$MeasureLayoutForPlayback$2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MeasureLayoutForPlayback.kt */
@Metadata(m122959d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000f\u001a\u00020\r*\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0012\u001a\u00020\r*\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J)\u0010\u0013\u001a\u00020\r*\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J)\u0010\u0014\u001a\u00020\r*\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, m122960d2 = {"com/eg/shareduicomponents/searchtools/forms/lodging/v2/helpers/MeasureLayoutForPlaybackKt$MeasureLayoutForPlayback$2", "Landroidx/compose/ui/layout/k0;", "Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", "", OTUXParamsKeys.OT_UX_HEIGHT, "e", "(Landroidx/compose/ui/layout/s;Ljava/util/List;I)I", OTUXParamsKeys.OT_UX_WIDTH, "d", "h", PhoneLaunchActivity.TAG, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class MeasureLayoutForPlaybackKt$MeasureLayoutForPlayback$2 implements InterfaceC3321k0 {

    /* renamed from: a */
    public final /* synthetic */ Function1<Integer, Unit> f46159a;

    /* JADX WARN: Multi-variable type inference failed */
    public MeasureLayoutForPlaybackKt$MeasureLayoutForPlayback$2(Function1<? super Integer, Unit> function1) {
        this.f46159a = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final Unit m36990b(AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        return Unit.f159932a;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: c */
    public InterfaceC3324l0 mo6306c(InterfaceC3327m0 measure, List<? extends InterfaceC3318j0> measurables, long j14) {
        Intrinsics.checkNotNullParameter(measure, "$this$measure");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        this.f46159a.invoke(Integer.valueOf(((InterfaceC3318j0) CollectionsKt.m123361v0(measurables)).mo14089Y0(j14).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()));
        return InterfaceC3327m0.m14130T0(measure, 0, 0, null, new Function1() { // from class: gq2.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MeasureLayoutForPlaybackKt$MeasureLayoutForPlayback$2.m36990b((AbstractC3298c1.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: d */
    public int mo6307d(InterfaceC3340s interfaceC3340s, List<? extends InterfaceC3338r> measurables, int i14) {
        Intrinsics.checkNotNullParameter(interfaceC3340s, "<this>");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        return 0;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: e */
    public int mo6308e(InterfaceC3340s interfaceC3340s, List<? extends InterfaceC3338r> measurables, int i14) {
        Intrinsics.checkNotNullParameter(interfaceC3340s, "<this>");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        return 0;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: f */
    public int mo6309f(InterfaceC3340s interfaceC3340s, List<? extends InterfaceC3338r> measurables, int i14) {
        Intrinsics.checkNotNullParameter(interfaceC3340s, "<this>");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        return 0;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: h */
    public int mo6310h(InterfaceC3340s interfaceC3340s, List<? extends InterfaceC3338r> measurables, int i14) {
        Intrinsics.checkNotNullParameter(interfaceC3340s, "<this>");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        return 0;
    }
}
