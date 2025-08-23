package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.InterfaceC1951z;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: LazyGridDsl.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0080\u0001\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a-\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/b;", LayoutGridElement.JSON_PROPERTY_COLUMNS, "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "state", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "", "reverseLayout", "Landroidx/compose/foundation/layout/g$m;", "verticalArrangement", "Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", "Landroidx/compose/foundation/gestures/z;", "flingBehavior", "userScrollEnabled", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/grid/c0;", "", "Lkotlin/ExtensionFunctionType;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/foundation/layout/g$m;Landroidx/compose/foundation/layout/g$e;Landroidx/compose/foundation/gestures/z;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/lazy/grid/f0;", "d", "(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/g$e;Landroidx/compose/foundation/layout/f1;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/lazy/grid/f0;", "", "gridSize", "slotCount", "spacing", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(III)Ljava/util/List;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.grid.h */
/* loaded from: classes.dex */
public final class C2109h {

    /* compiled from: LazyGridDsl.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.grid.h$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ LazyGridState $state;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2097b f10539d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f10540e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2006f1 f10541f;

        /* renamed from: g */
        public final /* synthetic */ boolean f10542g;

        /* renamed from: h */
        public final /* synthetic */ C2008g.m f10543h;

        /* renamed from: i */
        public final /* synthetic */ C2008g.e f10544i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC1951z f10545j;

        /* renamed from: k */
        public final /* synthetic */ boolean f10546k;

        /* renamed from: l */
        public final /* synthetic */ Function1<InterfaceC2100c0, Unit> f10547l;

        /* renamed from: m */
        public final /* synthetic */ int f10548m;

        /* renamed from: n */
        public final /* synthetic */ int f10549n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC2097b interfaceC2097b, Modifier modifier, LazyGridState lazyGridState, InterfaceC2006f1 interfaceC2006f1, boolean z14, C2008g.m mVar, C2008g.e eVar, InterfaceC1951z interfaceC1951z, boolean z15, Function1<? super InterfaceC2100c0, Unit> function1, int i14, int i15) {
            super(2);
            this.f10539d = interfaceC2097b;
            this.f10540e = modifier;
            this.$state = lazyGridState;
            this.f10541f = interfaceC2006f1;
            this.f10542g = z14;
            this.f10543h = mVar;
            this.f10544i = eVar;
            this.f10545j = interfaceC1951z;
            this.f10546k = z15;
            this.f10547l = function1;
            this.f10548m = i14;
            this.f10549n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2109h.m7850a(this.f10539d, this.f10540e, this.$state, this.f10541f, this.f10542g, this.f10543h, this.f10544i, this.f10545j, this.f10546k, this.f10547l, interfaceC3048a, C53512x1.m167679a(this.f10548m | 1), this.f10549n);
        }
    }

    /* compiled from: LazyGridDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Ll2/d;", "Ll2/b;", "constraints", "Landroidx/compose/foundation/lazy/grid/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;J)Landroidx/compose/foundation/lazy/grid/e0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.grid.h$b */
    public static final class b extends Lambda implements Function2<InterfaceC42755d, C42753b, C2104e0> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2006f1 f10550d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2097b f10551e;

        /* renamed from: f */
        public final /* synthetic */ C2008g.e f10552f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC2006f1 interfaceC2006f1, InterfaceC2097b interfaceC2097b, C2008g.e eVar) {
            super(2);
            this.f10550d = interfaceC2006f1;
            this.f10551e = interfaceC2097b;
            this.f10552f = eVar;
        }

        @NotNull
        /* renamed from: a */
        public final C2104e0 m7854a(@NotNull InterfaceC42755d interfaceC42755d, long j14) {
            if (C42753b.m134727l(j14) == Integer.MAX_VALUE) {
                throw new IllegalArgumentException("LazyVerticalGrid's width should be bound by parent.");
            }
            InterfaceC2006f1 interfaceC2006f1 = this.f10550d;
            EnumC42771t enumC42771t = EnumC42771t.Ltr;
            int iM134727l = C42753b.m134727l(j14) - interfaceC42755d.mo6757S0(C42759h.m134762p(C1998d1.m7346i(interfaceC2006f1, enumC42771t) + C1998d1.m7345h(this.f10550d, enumC42771t)));
            InterfaceC2097b interfaceC2097b = this.f10551e;
            C2008g.e eVar = this.f10552f;
            int[] iArrP1 = CollectionsKt.m123350p1(interfaceC2097b.mo7814a(interfaceC42755d, iM134727l, interfaceC42755d.mo6757S0(eVar.getSpacing())));
            int[] iArr = new int[iArrP1.length];
            eVar.mo7442b(interfaceC42755d, iM134727l, iArrP1, enumC42771t, iArr);
            return new C2104e0(iArrP1, iArr);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ C2104e0 invoke(InterfaceC42755d interfaceC42755d, C42753b c42753b) {
            return m7854a(interfaceC42755d, c42753b.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fc  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m7850a(@org.jetbrains.annotations.NotNull androidx.compose.foundation.lazy.grid.InterfaceC2097b r28, androidx.compose.p019ui.Modifier r29, androidx.compose.foundation.lazy.grid.LazyGridState r30, androidx.compose.foundation.layout.InterfaceC2006f1 r31, boolean r32, androidx.compose.foundation.layout.C2008g.m r33, androidx.compose.foundation.layout.C2008g.e r34, androidx.compose.foundation.gestures.InterfaceC1951z r35, boolean r36, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.grid.InterfaceC2100c0, kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, int r39, int r40) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.C2109h.m7850a(androidx.compose.foundation.lazy.grid.b, androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.grid.LazyGridState, androidx.compose.foundation.layout.f1, boolean, androidx.compose.foundation.layout.g$m, androidx.compose.foundation.layout.g$e, androidx.compose.foundation.gestures.z, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final List<Integer> m7852c(int i14, int i15, int i16) {
        int i17 = i14 - (i16 * (i15 - 1));
        int i18 = i17 / i15;
        int i19 = i17 % i15;
        ArrayList arrayList = new ArrayList(i15);
        int i24 = 0;
        while (i24 < i15) {
            arrayList.add(Integer.valueOf((i24 < i19 ? 1 : 0) + i18));
            i24++;
        }
        return arrayList;
    }

    /* renamed from: d */
    public static final InterfaceC2106f0 m7853d(InterfaceC2097b interfaceC2097b, C2008g.e eVar, InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1632454918, i14, -1, "androidx.compose.foundation.lazy.grid.rememberColumnWidthSums (LazyGridDsl.kt:148)");
        }
        boolean z14 = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(interfaceC2097b)) || (i14 & 6) == 4) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(eVar)) || (i14 & 48) == 32) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(interfaceC2006f1)) || (i14 & 384) == 256);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C2101d(new b(interfaceC2006f1, interfaceC2097b, eVar));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC2106f0 interfaceC2106f0 = (InterfaceC2106f0) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC2106f0;
    }
}
