package androidx.compose.material3;

import androidx.compose.foundation.layout.C1987a2;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2064y1;
import androidx.compose.material3.C2995s;
import androidx.compose.material3.internal.C2962m;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3322k1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3328m1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p658v0.C76975c;

/* compiled from: Scaffold.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0098\u0001\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001an\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "topBar", "bottomBar", "snackbarHost", "floatingActionButton", "Landroidx/compose/material3/s;", "floatingActionButtonPosition", "Landroidx/compose/ui/graphics/Color;", "containerColor", "contentColor", "Landroidx/compose/foundation/layout/y1;", "contentWindowInsets", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f1;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IJJLandroidx/compose/foundation/layout/y1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "fabPosition", "snackbar", "fab", "b", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/y1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Ll2/h;", "F", "FabSpacing", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.q0 */
/* loaded from: classes.dex */
public final class C2991q0 {

    /* renamed from: a */
    public static final float f17328a = C42759h.m134762p(16);

    /* compiled from: Scaffold.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/foundation/layout/y1;", "consumedWindowInsets", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/y1;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.q0$a */
    public static final class a extends Lambda implements Function1<InterfaceC2064y1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2962m f17329d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2064y1 f17330e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2962m c2962m, InterfaceC2064y1 interfaceC2064y1) {
            super(1);
            this.f17329d = c2962m;
            this.f17330e = interfaceC2064y1;
        }

        /* renamed from: a */
        public final void m12007a(@NotNull InterfaceC2064y1 interfaceC2064y1) {
            this.f17329d.m11874f(C1987a2.m7259h(this.f17330e, interfaceC2064y1));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2064y1 interfaceC2064y1) {
            m12007a(interfaceC2064y1);
            return Unit.f159932a;
        }
    }

    /* compiled from: Scaffold.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.q0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f17331d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17332e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f17333f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17334g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17335h;

        /* renamed from: i */
        public final /* synthetic */ C2962m f17336i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17337j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(int i14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, C2962m c2962m, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24) {
            super(2);
            this.f17331d = i14;
            this.f17332e = function2;
            this.f17333f = function3;
            this.f17334g = function22;
            this.f17335h = function23;
            this.f17336i = c2962m;
            this.f17337j = function24;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1979205334, i14, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
            }
            C2991q0.m12004b(this.f17331d, this.f17332e, this.f17333f, this.f17334g, this.f17335h, this.f17336i, this.f17337j, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: Scaffold.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.q0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f17338d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17339e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17340f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17341g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17342h;

        /* renamed from: i */
        public final /* synthetic */ int f17343i;

        /* renamed from: j */
        public final /* synthetic */ long f17344j;

        /* renamed from: k */
        public final /* synthetic */ long f17345k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC2064y1 f17346l;

        /* renamed from: m */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f17347m;

        /* renamed from: n */
        public final /* synthetic */ int f17348n;

        /* renamed from: o */
        public final /* synthetic */ int f17349o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, int i14, long j14, long j15, InterfaceC2064y1 interfaceC2064y1, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i15, int i16) {
            super(2);
            this.f17338d = modifier;
            this.f17339e = function2;
            this.f17340f = function22;
            this.f17341g = function23;
            this.f17342h = function24;
            this.f17343i = i14;
            this.f17344j = j14;
            this.f17345k = j15;
            this.f17346l = interfaceC2064y1;
            this.f17347m = function3;
            this.f17348n = i15;
            this.f17349o = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2991q0.m12003a(this.f17338d, this.f17339e, this.f17340f, this.f17341g, this.f17342h, this.f17343i, this.f17344j, this.f17345k, this.f17346l, this.f17347m, interfaceC3048a, C53512x1.m167679a(this.f17348n | 1), this.f17349o);
        }
    }

    /* compiled from: Scaffold.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/m1;", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m1;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.q0$d */
    public static final class d extends Lambda implements Function2<InterfaceC3328m1, C42753b, InterfaceC3324l0> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17350d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17351e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17352f;

        /* renamed from: g */
        public final /* synthetic */ int f17353g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC2064y1 f17354h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17355i;

        /* renamed from: j */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f17356j;

        /* compiled from: Scaffold.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.material3.q0$d$a */
        public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<AbstractC3298c1> f17357d;

            /* renamed from: e */
            public final /* synthetic */ List<AbstractC3298c1> f17358e;

            /* renamed from: f */
            public final /* synthetic */ List<AbstractC3298c1> f17359f;

            /* renamed from: g */
            public final /* synthetic */ List<AbstractC3298c1> f17360g;

            /* renamed from: h */
            public final /* synthetic */ C2990q f17361h;

            /* renamed from: i */
            public final /* synthetic */ int f17362i;

            /* renamed from: j */
            public final /* synthetic */ int f17363j;

            /* renamed from: k */
            public final /* synthetic */ InterfaceC2064y1 f17364k;

            /* renamed from: l */
            public final /* synthetic */ InterfaceC3328m1 f17365l;

            /* renamed from: m */
            public final /* synthetic */ int f17366m;

            /* renamed from: n */
            public final /* synthetic */ int f17367n;

            /* renamed from: o */
            public final /* synthetic */ Integer f17368o;

            /* renamed from: p */
            public final /* synthetic */ List<AbstractC3298c1> f17369p;

            /* renamed from: q */
            public final /* synthetic */ Integer f17370q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(List<? extends AbstractC3298c1> list, List<? extends AbstractC3298c1> list2, List<? extends AbstractC3298c1> list3, List<? extends AbstractC3298c1> list4, C2990q c2990q, int i14, int i15, InterfaceC2064y1 interfaceC2064y1, InterfaceC3328m1 interfaceC3328m1, int i16, int i17, Integer num, List<? extends AbstractC3298c1> list5, Integer num2) {
                super(1);
                this.f17357d = list;
                this.f17358e = list2;
                this.f17359f = list3;
                this.f17360g = list4;
                this.f17361h = c2990q;
                this.f17362i = i14;
                this.f17363j = i15;
                this.f17364k = interfaceC2064y1;
                this.f17365l = interfaceC3328m1;
                this.f17366m = i16;
                this.f17367n = i17;
                this.f17368o = num;
                this.f17369p = list5;
                this.f17370q = num2;
            }

            /* renamed from: a */
            public final void m12009a(@NotNull AbstractC3298c1.a aVar) {
                List<AbstractC3298c1> list = this.f17357d;
                int size = list.size();
                for (int i14 = 0; i14 < size; i14++) {
                    AbstractC3298c1.a.m14004i(aVar, list.get(i14), 0, 0, 0.0f, 4, null);
                }
                List<AbstractC3298c1> list2 = this.f17358e;
                int size2 = list2.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    AbstractC3298c1.a.m14004i(aVar, list2.get(i15), 0, 0, 0.0f, 4, null);
                }
                List<AbstractC3298c1> list3 = this.f17359f;
                int i16 = this.f17362i;
                int i17 = this.f17363j;
                InterfaceC2064y1 interfaceC2064y1 = this.f17364k;
                InterfaceC3328m1 interfaceC3328m1 = this.f17365l;
                int i18 = this.f17366m;
                int i19 = this.f17367n;
                int size3 = list3.size();
                for (int i24 = 0; i24 < size3; i24++) {
                    AbstractC3298c1.a.m14004i(aVar, list3.get(i24), ((i16 - i17) / 2) + interfaceC2064y1.mo7241a(interfaceC3328m1, interfaceC3328m1.getLayoutDirection()), i18 - i19, 0.0f, 4, null);
                }
                List<AbstractC3298c1> list4 = this.f17360g;
                int i25 = this.f17366m;
                Integer num = this.f17368o;
                int size4 = list4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    AbstractC3298c1.a.m14004i(aVar, list4.get(i26), 0, i25 - (num != null ? num.intValue() : 0), 0.0f, 4, null);
                }
                C2990q c2990q = this.f17361h;
                if (c2990q != null) {
                    List<AbstractC3298c1> list5 = this.f17369p;
                    int i27 = this.f17366m;
                    Integer num2 = this.f17370q;
                    int size5 = list5.size();
                    for (int i28 = 0; i28 < size5; i28++) {
                        AbstractC3298c1 abstractC3298c1 = list5.get(i28);
                        int left = c2990q.getLeft();
                        Intrinsics.m123812g(num2);
                        AbstractC3298c1.a.m14004i(aVar, abstractC3298c1, left, i27 - num2.intValue(), 0.0f, 4, null);
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                m12009a(aVar);
                return Unit.f159932a;
            }
        }

        /* compiled from: Scaffold.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.q0$d$b */
        public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2064y1 f17371d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC3328m1 f17372e;

            /* renamed from: f */
            public final /* synthetic */ List<AbstractC3298c1> f17373f;

            /* renamed from: g */
            public final /* synthetic */ int f17374g;

            /* renamed from: h */
            public final /* synthetic */ List<AbstractC3298c1> f17375h;

            /* renamed from: i */
            public final /* synthetic */ Integer f17376i;

            /* renamed from: j */
            public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f17377j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC2064y1 interfaceC2064y1, InterfaceC3328m1 interfaceC3328m1, List<? extends AbstractC3298c1> list, int i14, List<? extends AbstractC3298c1> list2, Integer num, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                super(2);
                this.f17371d = interfaceC2064y1;
                this.f17372e = interfaceC3328m1;
                this.f17373f = list;
                this.f17374g = i14;
                this.f17375h = list2;
                this.f17376i = num;
                this.f17377j = function3;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                Integer num;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1213360416, i14, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:238)");
                }
                InterfaceC2006f1 interfaceC2006f1M7258g = C1987a2.m7258g(this.f17371d, this.f17372e);
                this.f17377j.invoke(C1998d1.m7341d(C1998d1.m7346i(interfaceC2006f1M7258g, this.f17372e.getLayoutDirection()), this.f17373f.isEmpty() ? interfaceC2006f1M7258g.getTop() : this.f17372e.mo6764w(this.f17374g), C1998d1.m7345h(interfaceC2006f1M7258g, this.f17372e.getLayoutDirection()), (this.f17375h.isEmpty() || (num = this.f17376i) == null) ? interfaceC2006f1M7258g.getBottom() : this.f17372e.mo6764w(num.intValue())), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: Scaffold.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.q0$d$c */
        public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17378d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                super(2);
                this.f17378d = function2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-2146438447, i14, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:209)");
                }
                this.f17378d.invoke(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, int i14, InterfaceC2064y1 interfaceC2064y1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f17350d = function2;
            this.f17351e = function22;
            this.f17352f = function23;
            this.f17353g = i14;
            this.f17354h = interfaceC2064y1;
            this.f17355i = function24;
            this.f17356j = function3;
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC3324l0 m12008a(@NotNull InterfaceC3328m1 interfaceC3328m1, long j14) {
            Object obj;
            Object obj2;
            Object obj3;
            C2990q c2990q;
            Object obj4;
            Integer numValueOf;
            int height;
            int iMo7242b;
            Object obj5;
            Object obj6;
            int iMo6757S0;
            int iMo6757S02;
            int iM134727l = C42753b.m134727l(j14);
            int iM134726k = C42753b.m134726k(j14);
            long jM134719d = C42753b.m134719d(j14, 0, 0, 0, 0, 10, null);
            List<InterfaceC3318j0> listMo13950C0 = interfaceC3328m1.mo13950C0(EnumC2993r0.TopBar, this.f17350d);
            ArrayList arrayList = new ArrayList(listMo13950C0.size());
            int size = listMo13950C0.size();
            for (int i14 = 0; i14 < size; i14++) {
                arrayList.add(listMo13950C0.get(i14).mo14089Y0(jM134719d));
            }
            if (arrayList.isEmpty()) {
                obj = null;
            } else {
                obj = arrayList.get(0);
                int i15 = ((AbstractC3298c1) obj).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                int iM123529p = C41063f.m123529p(arrayList);
                if (1 <= iM123529p) {
                    int i16 = 1;
                    while (true) {
                        Object obj7 = arrayList.get(i16);
                        int i17 = ((AbstractC3298c1) obj7).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                        if (i15 < i17) {
                            obj = obj7;
                            i15 = i17;
                        }
                        if (i16 == iM123529p) {
                            break;
                        }
                        i16++;
                    }
                }
            }
            AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) obj;
            int i18 = abstractC3298c1 != null ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : 0;
            List<InterfaceC3318j0> listMo13950C02 = interfaceC3328m1.mo13950C0(EnumC2993r0.Snackbar, this.f17351e);
            InterfaceC2064y1 interfaceC2064y1 = this.f17354h;
            ArrayList arrayList2 = new ArrayList(listMo13950C02.size());
            int size2 = listMo13950C02.size();
            int i19 = 0;
            while (i19 < size2) {
                arrayList2.add(listMo13950C02.get(i19).mo14089Y0(C42754c.m134753o(jM134719d, (-interfaceC2064y1.mo7241a(interfaceC3328m1, interfaceC3328m1.getLayoutDirection())) - interfaceC2064y1.mo7243c(interfaceC3328m1, interfaceC3328m1.getLayoutDirection()), -interfaceC2064y1.mo7242b(interfaceC3328m1))));
                i19++;
                listMo13950C02 = listMo13950C02;
            }
            if (arrayList2.isEmpty()) {
                obj2 = null;
            } else {
                obj2 = arrayList2.get(0);
                int i24 = ((AbstractC3298c1) obj2).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                int iM123529p2 = C41063f.m123529p(arrayList2);
                if (1 <= iM123529p2) {
                    Object obj8 = obj2;
                    int i25 = i24;
                    int i26 = 1;
                    while (true) {
                        Object obj9 = arrayList2.get(i26);
                        int i27 = ((AbstractC3298c1) obj9).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                        if (i25 < i27) {
                            obj8 = obj9;
                            i25 = i27;
                        }
                        if (i26 == iM123529p2) {
                            break;
                        }
                        i26++;
                    }
                    obj2 = obj8;
                }
            }
            AbstractC3298c1 abstractC3298c12 = (AbstractC3298c1) obj2;
            int i28 = abstractC3298c12 != null ? abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : 0;
            if (arrayList2.isEmpty()) {
                obj3 = null;
            } else {
                obj3 = arrayList2.get(0);
                int i29 = ((AbstractC3298c1) obj3).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                int iM123529p3 = C41063f.m123529p(arrayList2);
                if (1 <= iM123529p3) {
                    Object obj10 = obj3;
                    int i34 = i29;
                    int i35 = 1;
                    while (true) {
                        Object obj11 = arrayList2.get(i35);
                        int i36 = ((AbstractC3298c1) obj11).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                        if (i34 < i36) {
                            obj10 = obj11;
                            i34 = i36;
                        }
                        if (i35 == iM123529p3) {
                            break;
                        }
                        i35++;
                    }
                    obj3 = obj10;
                }
            }
            AbstractC3298c1 abstractC3298c13 = (AbstractC3298c1) obj3;
            int i37 = abstractC3298c13 != null ? abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() : 0;
            List<InterfaceC3318j0> listMo13950C03 = interfaceC3328m1.mo13950C0(EnumC2993r0.Fab, this.f17352f);
            InterfaceC2064y1 interfaceC2064y12 = this.f17354h;
            int i38 = i37;
            ArrayList arrayList3 = new ArrayList(listMo13950C03.size());
            int size3 = listMo13950C03.size();
            int i39 = 0;
            while (i39 < size3) {
                int i44 = i28;
                ArrayList arrayList4 = arrayList;
                List<InterfaceC3318j0> list = listMo13950C03;
                int i45 = i18;
                AbstractC3298c1 abstractC3298c1Mo14089Y0 = listMo13950C03.get(i39).mo14089Y0(C42754c.m134753o(jM134719d, (-interfaceC2064y12.mo7241a(interfaceC3328m1, interfaceC3328m1.getLayoutDirection())) - interfaceC2064y12.mo7243c(interfaceC3328m1, interfaceC3328m1.getLayoutDirection()), -interfaceC2064y12.mo7242b(interfaceC3328m1)));
                if (abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() == 0 || abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() == 0) {
                    abstractC3298c1Mo14089Y0 = null;
                }
                if (abstractC3298c1Mo14089Y0 != null) {
                    arrayList3.add(abstractC3298c1Mo14089Y0);
                }
                i39++;
                arrayList = arrayList4;
                i28 = i44;
                listMo13950C03 = list;
                i18 = i45;
            }
            int i46 = i28;
            ArrayList arrayList5 = arrayList;
            int i47 = i18;
            if (arrayList3.isEmpty()) {
                c2990q = null;
            } else {
                if (arrayList3.isEmpty()) {
                    obj5 = null;
                } else {
                    obj5 = arrayList3.get(0);
                    int i48 = ((AbstractC3298c1) obj5).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                    int iM123529p4 = C41063f.m123529p(arrayList3);
                    if (1 <= iM123529p4) {
                        Object obj12 = obj5;
                        int i49 = i48;
                        int i54 = 1;
                        while (true) {
                            Object obj13 = arrayList3.get(i54);
                            int i55 = ((AbstractC3298c1) obj13).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                            if (i49 < i55) {
                                obj12 = obj13;
                                i49 = i55;
                            }
                            if (i54 == iM123529p4) {
                                break;
                            }
                            i54++;
                        }
                        obj5 = obj12;
                    }
                }
                Intrinsics.m123812g(obj5);
                int i56 = ((AbstractC3298c1) obj5).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                if (arrayList3.isEmpty()) {
                    obj6 = null;
                } else {
                    obj6 = arrayList3.get(0);
                    int i57 = ((AbstractC3298c1) obj6).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                    int iM123529p5 = C41063f.m123529p(arrayList3);
                    if (1 <= iM123529p5) {
                        int i58 = i57;
                        Object obj14 = obj6;
                        int i59 = 1;
                        while (true) {
                            Object obj15 = arrayList3.get(i59);
                            int i64 = ((AbstractC3298c1) obj15).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                            if (i58 < i64) {
                                obj14 = obj15;
                                i58 = i64;
                            }
                            if (i59 == iM123529p5) {
                                break;
                            }
                            i59++;
                        }
                        obj6 = obj14;
                    }
                }
                Intrinsics.m123812g(obj6);
                int i65 = ((AbstractC3298c1) obj6).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                int i66 = this.f17353g;
                C2995s.Companion companion = C2995s.INSTANCE;
                if (!C2995s.m12029e(i66, companion.m12032c())) {
                    if (!(C2995s.m12029e(i66, companion.m12030a()) ? true : C2995s.m12029e(i66, companion.m12031b()))) {
                        iMo6757S0 = (iM134727l - i56) / 2;
                    } else if (interfaceC3328m1.getLayoutDirection() == EnumC42771t.Ltr) {
                        iMo6757S02 = interfaceC3328m1.mo6757S0(C2991q0.f17328a);
                        iMo6757S0 = (iM134727l - iMo6757S02) - i56;
                    } else {
                        iMo6757S0 = interfaceC3328m1.mo6757S0(C2991q0.f17328a);
                    }
                    c2990q = new C2990q(iMo6757S0, i56, i65);
                } else if (interfaceC3328m1.getLayoutDirection() == EnumC42771t.Ltr) {
                    iMo6757S0 = interfaceC3328m1.mo6757S0(C2991q0.f17328a);
                    c2990q = new C2990q(iMo6757S0, i56, i65);
                } else {
                    iMo6757S02 = interfaceC3328m1.mo6757S0(C2991q0.f17328a);
                    iMo6757S0 = (iM134727l - iMo6757S02) - i56;
                    c2990q = new C2990q(iMo6757S0, i56, i65);
                }
            }
            List<InterfaceC3318j0> listMo13950C04 = interfaceC3328m1.mo13950C0(EnumC2993r0.BottomBar, C76975c.m241306c(-2146438447, true, new c(this.f17355i)));
            ArrayList arrayList6 = new ArrayList(listMo13950C04.size());
            int size4 = listMo13950C04.size();
            for (int i67 = 0; i67 < size4; i67++) {
                arrayList6.add(listMo13950C04.get(i67).mo14089Y0(jM134719d));
            }
            if (arrayList6.isEmpty()) {
                obj4 = null;
            } else {
                obj4 = arrayList6.get(0);
                int i68 = ((AbstractC3298c1) obj4).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                int iM123529p6 = C41063f.m123529p(arrayList6);
                if (1 <= iM123529p6) {
                    int i69 = 1;
                    while (true) {
                        Object obj16 = arrayList6.get(i69);
                        int i74 = ((AbstractC3298c1) obj16).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                        if (i68 < i74) {
                            i68 = i74;
                            obj4 = obj16;
                        }
                        if (i69 == iM123529p6) {
                            break;
                        }
                        i69++;
                    }
                }
            }
            AbstractC3298c1 abstractC3298c14 = (AbstractC3298c1) obj4;
            Integer numValueOf2 = abstractC3298c14 != null ? Integer.valueOf(abstractC3298c14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) : null;
            if (c2990q != null) {
                int i75 = this.f17353g;
                InterfaceC2064y1 interfaceC2064y13 = this.f17354h;
                if (numValueOf2 == null || C2995s.m12029e(i75, C2995s.INSTANCE.m12031b())) {
                    height = c2990q.getHeight() + interfaceC3328m1.mo6757S0(C2991q0.f17328a);
                    iMo7242b = interfaceC2064y13.mo7242b(interfaceC3328m1);
                } else {
                    height = numValueOf2.intValue() + c2990q.getHeight();
                    iMo7242b = interfaceC3328m1.mo6757S0(C2991q0.f17328a);
                }
                numValueOf = Integer.valueOf(height + iMo7242b);
            } else {
                numValueOf = null;
            }
            int iIntValue = i46 != 0 ? i46 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : this.f17354h.mo7242b(interfaceC3328m1)) : 0;
            List<InterfaceC3318j0> listMo13950C05 = interfaceC3328m1.mo13950C0(EnumC2993r0.MainContent, C76975c.m241306c(-1213360416, true, new b(this.f17354h, interfaceC3328m1, arrayList5, i47, arrayList6, numValueOf2, this.f17356j)));
            ArrayList arrayList7 = new ArrayList(listMo13950C05.size());
            int size5 = listMo13950C05.size();
            for (int i76 = 0; i76 < size5; i76++) {
                arrayList7.add(listMo13950C05.get(i76).mo14089Y0(jM134719d));
            }
            return InterfaceC3327m0.m14130T0(interfaceC3328m1, iM134727l, iM134726k, null, new a(arrayList7, arrayList5, arrayList2, arrayList6, c2990q, iM134727l, i38, this.f17354h, interfaceC3328m1, iM134726k, iIntValue, numValueOf2, arrayList3, numValueOf), 4, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3328m1 interfaceC3328m1, C42753b c42753b) {
            return m12008a(interfaceC3328m1, c42753b.getValue());
        }
    }

    /* compiled from: Scaffold.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.q0$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f17379d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17380e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f17381f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17382g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17383h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC2064y1 f17384i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17385j;

        /* renamed from: k */
        public final /* synthetic */ int f17386k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(int i14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, InterfaceC2064y1 interfaceC2064y1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, int i15) {
            super(2);
            this.f17379d = i14;
            this.f17380e = function2;
            this.f17381f = function3;
            this.f17382g = function22;
            this.f17383h = function23;
            this.f17384i = interfaceC2064y1;
            this.f17385j = function24;
            this.f17386k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2991q0.m12004b(this.f17379d, this.f17380e, this.f17381f, this.f17382g, this.f17383h, this.f17384i, this.f17385j, interfaceC3048a, C53512x1.m167679a(this.f17386k | 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m12003a(androidx.compose.p019ui.Modifier r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r30, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r31, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r32, int r33, long r34, long r36, androidx.compose.foundation.layout.InterfaceC2064y1 r38, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2006f1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r39, androidx.compose.runtime.InterfaceC3048a r40, int r41, int r42) {
        /*
            Method dump skipped, instructions count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.C2991q0.m12003a(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, int, long, long, androidx.compose.foundation.layout.y1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m12004b(int i14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, InterfaceC2064y1 interfaceC2064y1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function32;
        Function2<? super InterfaceC3048a, ? super Integer, Unit> function25;
        InterfaceC2064y1 interfaceC2064y12;
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-975511942);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            function32 = function3;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function32) ? 256 : 128;
        } else {
            function32 = function3;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            function25 = function23;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function25) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function25 = function23;
        }
        if ((196608 & i15) == 0) {
            interfaceC2064y12 = interfaceC2064y1;
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC2064y12) ? 131072 : 65536;
        } else {
            interfaceC2064y12 = interfaceC2064y1;
        }
        if ((i15 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function24) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i16 & 599187) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-975511942, i16, -1, "androidx.compose.material3.ScaffoldLayout (Scaffold.kt:138)");
            }
            boolean z14 = ((i16 & 112) == 32) | ((i16 & 7168) == 2048) | ((458752 & i16) == 131072) | ((57344 & i16) == 16384) | ((i16 & 14) == 4) | ((3670016 & i16) == 1048576) | ((i16 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                i17 = 1;
                d dVar = new d(function2, function22, function25, i14, interfaceC2064y12, function24, function32);
                interfaceC3048aMo12172C.mo12187I(dVar);
                objMo12199O = dVar;
            } else {
                i17 = 1;
            }
            C3322k1.m14099a(null, (Function2) objMo12199O, interfaceC3048aMo12172C, 0, i17);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(i14, function2, function3, function22, function23, interfaceC2064y1, function24, i15));
        }
    }
}
