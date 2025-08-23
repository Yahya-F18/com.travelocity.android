package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1951z;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LazyStaggeredGrid.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0089\u0001\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\u0002\b\u0015H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "state", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "Landroidx/compose/foundation/lazy/staggeredgrid/a;", "slots", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "", "reverseLayout", "Landroidx/compose/foundation/gestures/z;", "flingBehavior", "userScrollEnabled", "Ll2/h;", "mainAxisSpacing", "crossAxisSpacing", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/staggeredgrid/y;", "", "Lkotlin/ExtensionFunctionType;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/gestures/c0;Landroidx/compose/foundation/lazy/staggeredgrid/a;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/foundation/gestures/z;ZFFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.o */
/* loaded from: classes.dex */
public final class C2236o {

    /* compiled from: LazyStaggeredGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.o$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ LazyStaggeredGridState $state;

        /* renamed from: d */
        public final /* synthetic */ EnumC1906c0 f11174d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2214a f11175e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f11176f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2006f1 f11177g;

        /* renamed from: h */
        public final /* synthetic */ boolean f11178h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC1951z f11179i;

        /* renamed from: j */
        public final /* synthetic */ boolean f11180j;

        /* renamed from: k */
        public final /* synthetic */ float f11181k;

        /* renamed from: l */
        public final /* synthetic */ float f11182l;

        /* renamed from: m */
        public final /* synthetic */ Function1<InterfaceC2246y, Unit> f11183m;

        /* renamed from: n */
        public final /* synthetic */ int f11184n;

        /* renamed from: o */
        public final /* synthetic */ int f11185o;

        /* renamed from: p */
        public final /* synthetic */ int f11186p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(LazyStaggeredGridState lazyStaggeredGridState, EnumC1906c0 enumC1906c0, InterfaceC2214a interfaceC2214a, Modifier modifier, InterfaceC2006f1 interfaceC2006f1, boolean z14, InterfaceC1951z interfaceC1951z, boolean z15, float f14, float f15, Function1<? super InterfaceC2246y, Unit> function1, int i14, int i15, int i16) {
            super(2);
            this.$state = lazyStaggeredGridState;
            this.f11174d = enumC1906c0;
            this.f11175e = interfaceC2214a;
            this.f11176f = modifier;
            this.f11177g = interfaceC2006f1;
            this.f11178h = z14;
            this.f11179i = interfaceC1951z;
            this.f11180j = z15;
            this.f11181k = f14;
            this.f11182l = f15;
            this.f11183m = function1;
            this.f11184n = i14;
            this.f11185o = i15;
            this.f11186p = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2236o.m8326a(this.$state, this.f11174d, this.f11175e, this.f11176f, this.f11177g, this.f11178h, this.f11179i, this.f11180j, this.f11181k, this.f11182l, this.f11183m, interfaceC3048a, C53512x1.m167679a(this.f11184n | 1), C53512x1.m167679a(this.f11185o), this.f11186p);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0100  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8326a(@org.jetbrains.annotations.NotNull androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r27, @org.jetbrains.annotations.NotNull androidx.compose.foundation.gestures.EnumC1906c0 r28, @org.jetbrains.annotations.NotNull androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2214a r29, androidx.compose.p019ui.Modifier r30, androidx.compose.foundation.layout.InterfaceC2006f1 r31, boolean r32, androidx.compose.foundation.gestures.InterfaceC1951z r33, boolean r34, float r35, float r36, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2246y, kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, int r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 863
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.staggeredgrid.C2236o.m8326a(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState, androidx.compose.foundation.gestures.c0, androidx.compose.foundation.lazy.staggeredgrid.a, androidx.compose.ui.Modifier, androidx.compose.foundation.layout.f1, boolean, androidx.compose.foundation.gestures.z, boolean, float, float, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }
}
