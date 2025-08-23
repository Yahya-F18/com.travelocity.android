package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42754c;
import p396l2.C42757f;
import p396l2.C42759h;
import p723x0.C81225c;
import p723x0.InterfaceC81233k;
import xv3.C84107p0;

/* compiled from: LazyListState.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"", "initialFirstVisibleItemIndex", "initialFirstVisibleItemScrollOffset", "Landroidx/compose/foundation/lazy/LazyListState;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IILandroidx/compose/runtime/a;II)Landroidx/compose/foundation/lazy/LazyListState;", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "DeltaThresholdForScrollAnimation", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "b", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "EmptyLazyListMeasureResult", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.a0 */
/* loaded from: classes.dex */
public final class C2079a0 {

    /* renamed from: a */
    public static final float f10442a = C42759h.m134762p(1);

    /* renamed from: b */
    @NotNull
    public static final LazyListMeasureResult f10443b = new LazyListMeasureResult(null, 0, false, 0.0f, new a(), 0.0f, false, C84107p0.m264714a(EmptyCoroutineContext.f160155d), C42757f.m134756b(1.0f, 0.0f, 2, null), C42754c.m134740b(0, 0, 0, 0, 15, null), C41063f.m123527n(), 0, 0, 0, false, EnumC1906c0.Vertical, 0, 0, null);

    /* compiled from: LazyListState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "g", "()Landroidx/compose/foundation/lazy/LazyListState;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.a0$b */
    public static final class b extends Lambda implements Function0<LazyListState> {

        /* renamed from: d */
        public final /* synthetic */ int f10447d;

        /* renamed from: e */
        public final /* synthetic */ int f10448e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, int i15) {
            super(0);
            this.f10447d = i14;
            this.f10448e = i15;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final LazyListState invoke() {
            return new LazyListState(this.f10447d, this.f10448e);
        }
    }

    @NotNull
    /* renamed from: c */
    public static final LazyListState m7737c(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16, int i17) {
        if ((i17 & 1) != 0) {
            i14 = 0;
        }
        if ((i17 & 2) != 0) {
            i15 = 0;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1470655220, i16, -1, "androidx.compose.foundation.lazy.rememberLazyListState (LazyListState.kt:80)");
        }
        Object[] objArr = new Object[0];
        InterfaceC81233k<LazyListState, ?> interfaceC81233kM7727a = LazyListState.INSTANCE.m7727a();
        boolean z14 = ((((i16 & 14) ^ 6) > 4 && interfaceC3048a.mo12283y(i14)) || (i16 & 6) == 4) | ((((i16 & 112) ^ 48) > 32 && interfaceC3048a.mo12283y(i15)) || (i16 & 48) == 32);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new b(i14, i15);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        LazyListState lazyListState = (LazyListState) C81225c.m256795d(objArr, interfaceC81233kM7727a, null, (Function0) objMo12199O, interfaceC3048a, 0, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return lazyListState;
    }

    /* compiled from: LazyListState.kt */
    @Metadata(m122959d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR,\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"androidx/compose/foundation/lazy/a0$a", "Landroidx/compose/ui/layout/l0;", "", "x", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getWidth", "()I", OTUXParamsKeys.OT_UX_WIDTH, "b", "getHeight", OTUXParamsKeys.OT_UX_HEIGHT, "", "Landroidx/compose/ui/layout/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Map;", Defaults.ABLY_VERSION_PARAM, "()Ljava/util/Map;", "getAlignmentLines$annotations", "alignmentLines", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.a0$a */
    public static final class a implements InterfaceC3324l0 {

        /* renamed from: a, reason: from kotlin metadata */
        public final int width;

        /* renamed from: b, reason: from kotlin metadata */
        public final int height;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Map<AbstractC3290a, Integer> alignmentLines = C41077t.m123590j();

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: getHeight, reason: from getter */
        public int getF18745b() {
            return this.height;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: getWidth, reason: from getter */
        public int getF18744a() {
            return this.width;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        @NotNull
        /* renamed from: v */
        public Map<AbstractC3290a, Integer> mo7684v() {
            return this.alignmentLines;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: x */
        public void mo7686x() {
        }
    }
}
