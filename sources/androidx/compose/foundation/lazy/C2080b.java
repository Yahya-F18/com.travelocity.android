package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.InterfaceC1951z;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LazyDsl.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ax\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001ax\u0010\u001a\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "", "reverseLayout", "Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", "Landroidx/compose/ui/c$c;", "verticalAlignment", "Landroidx/compose/foundation/gestures/z;", "flingBehavior", "userScrollEnabled", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/x;", "", "Lkotlin/ExtensionFunctionType;", "content", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/foundation/layout/g$e;Landroidx/compose/ui/c$c;Landroidx/compose/foundation/gestures/z;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/g$m;", "verticalArrangement", "Landroidx/compose/ui/c$b;", "horizontalAlignment", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/foundation/layout/g$m;Landroidx/compose/ui/c$b;Landroidx/compose/foundation/gestures/z;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.b */
/* loaded from: classes.dex */
public final class C2080b {

    /* compiled from: LazyDsl.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.b$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ LazyListState $state;

        /* renamed from: d */
        public final /* synthetic */ Modifier f10449d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2006f1 f10450e;

        /* renamed from: f */
        public final /* synthetic */ boolean f10451f;

        /* renamed from: g */
        public final /* synthetic */ C2008g.m f10452g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3070c.b f10453h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC1951z f10454i;

        /* renamed from: j */
        public final /* synthetic */ boolean f10455j;

        /* renamed from: k */
        public final /* synthetic */ Function1<InterfaceC2252x, Unit> f10456k;

        /* renamed from: l */
        public final /* synthetic */ int f10457l;

        /* renamed from: m */
        public final /* synthetic */ int f10458m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, LazyListState lazyListState, InterfaceC2006f1 interfaceC2006f1, boolean z14, C2008g.m mVar, InterfaceC3070c.b bVar, InterfaceC1951z interfaceC1951z, boolean z15, Function1<? super InterfaceC2252x, Unit> function1, int i14, int i15) {
            super(2);
            this.f10449d = modifier;
            this.$state = lazyListState;
            this.f10450e = interfaceC2006f1;
            this.f10451f = z14;
            this.f10452g = mVar;
            this.f10453h = bVar;
            this.f10454i = interfaceC1951z;
            this.f10455j = z15;
            this.f10456k = function1;
            this.f10457l = i14;
            this.f10458m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2080b.m7739a(this.f10449d, this.$state, this.f10450e, this.f10451f, this.f10452g, this.f10453h, this.f10454i, this.f10455j, this.f10456k, interfaceC3048a, C53512x1.m167679a(this.f10457l | 1), this.f10458m);
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.b$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ LazyListState $state;

        /* renamed from: d */
        public final /* synthetic */ Modifier f10459d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2006f1 f10460e;

        /* renamed from: f */
        public final /* synthetic */ boolean f10461f;

        /* renamed from: g */
        public final /* synthetic */ C2008g.e f10462g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3070c.c f10463h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC1951z f10464i;

        /* renamed from: j */
        public final /* synthetic */ boolean f10465j;

        /* renamed from: k */
        public final /* synthetic */ Function1<InterfaceC2252x, Unit> f10466k;

        /* renamed from: l */
        public final /* synthetic */ int f10467l;

        /* renamed from: m */
        public final /* synthetic */ int f10468m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, LazyListState lazyListState, InterfaceC2006f1 interfaceC2006f1, boolean z14, C2008g.e eVar, InterfaceC3070c.c cVar, InterfaceC1951z interfaceC1951z, boolean z15, Function1<? super InterfaceC2252x, Unit> function1, int i14, int i15) {
            super(2);
            this.f10459d = modifier;
            this.$state = lazyListState;
            this.f10460e = interfaceC2006f1;
            this.f10461f = z14;
            this.f10462g = eVar;
            this.f10463h = cVar;
            this.f10464i = interfaceC1951z;
            this.f10465j = z15;
            this.f10466k = function1;
            this.f10467l = i14;
            this.f10468m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2080b.m7740b(this.f10459d, this.$state, this.f10460e, this.f10461f, this.f10462g, this.f10463h, this.f10464i, this.f10465j, this.f10466k, interfaceC3048a, C53512x1.m167679a(this.f10467l | 1), this.f10468m);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fc  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m7739a(androidx.compose.p019ui.Modifier r29, androidx.compose.foundation.lazy.LazyListState r30, androidx.compose.foundation.layout.InterfaceC2006f1 r31, boolean r32, androidx.compose.foundation.layout.C2008g.m r33, androidx.compose.p019ui.InterfaceC3070c.b r34, androidx.compose.foundation.gestures.InterfaceC1951z r35, boolean r36, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.InterfaceC2252x, kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, int r39, int r40) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.C2080b.m7739a(androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.LazyListState, androidx.compose.foundation.layout.f1, boolean, androidx.compose.foundation.layout.g$m, androidx.compose.ui.c$b, androidx.compose.foundation.gestures.z, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fc  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m7740b(androidx.compose.p019ui.Modifier r29, androidx.compose.foundation.lazy.LazyListState r30, androidx.compose.foundation.layout.InterfaceC2006f1 r31, boolean r32, androidx.compose.foundation.layout.C2008g.e r33, androidx.compose.p019ui.InterfaceC3070c.c r34, androidx.compose.foundation.gestures.InterfaceC1951z r35, boolean r36, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.InterfaceC2252x, kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, int r39, int r40) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.C2080b.m7740b(androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.LazyListState, androidx.compose.foundation.layout.f1, boolean, androidx.compose.foundation.layout.g$e, androidx.compose.ui.c$c, androidx.compose.foundation.gestures.z, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }
}
