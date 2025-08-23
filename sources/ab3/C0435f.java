package ab3;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.C3182i0;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18526k;
import java.util.List;
import jd3.AbstractC36539v;
import jd3.C36522e;
import jd3.CellPosition;
import jd3.CellTemplate;
import jd3.DataCellDependencySource;
import jd3.EGDSTableAttributes;
import jd3.EGDSTableCellAttributes;
import jd3.EGDSTableCellStyle;
import jd3.EGDSTableDataItem;
import jd3.EGDSTableHeaderItem;
import jd3.HeaderCellDependencySource;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26242d;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p689w1.EnumC78664a;

/* compiled from: EGDSTableRowHelper.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a-\u0010\b\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001a7\u0010\r\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a=\u0010\u0014\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a9\u0010\u0017\u001a\u00020\u0007*\u00020\u00162\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a9\u0010\u0019\u001a\u00020\u0007*\u00020\u00162\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0019\u0010\u0018\u001aI\u0010\u001c\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a;\u0010!\u001a\u00020\u0007*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b!\u0010\"\u001aA\u0010#\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00122\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b#\u0010$\u001a-\u0010%\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"", "Ljd3/v;", "cellItems", "Ljd3/r;", "headerDependencySource", "Ljd3/d;", "dataCellDependencySource", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Ljd3/r;Ljd3/d;Landroidx/compose/runtime/a;I)V", "headerCellDependencySource", "Landroidx/compose/ui/Modifier;", "modifier", "h", "(Ljava/util/List;Ljd3/r;Ljd3/d;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "Ljd3/e;", "stickyTableMetaData", "", "columnCount", PhoneLaunchActivity.TAG, "(Ljava/util/List;Ljd3/d;Ljd3/r;Ljd3/e;ILandroidx/compose/runtime/a;I)V", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "d", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Ljava/util/List;Ljd3/r;Ljd3/d;ILandroidx/compose/runtime/a;I)V", "e", "Ljd3/f$d;", "stickyCellPosition", "g", "(Ljava/util/List;Ljd3/r;Ljd3/d;Landroidx/compose/ui/Modifier;Ljd3/f$d;ILandroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/o1;", "cellItem", "cellIndex", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/o1;Ljd3/v;Ljd3/r;Ljd3/d;IILandroidx/compose/runtime/a;I)V", "b", "(Ljd3/v;Ljd3/r;Ljd3/d;ILandroidx/compose/ui/Modifier;ILandroidx/compose/runtime/a;II)V", "p", "(Landroidx/compose/ui/Modifier;Ljd3/d;Ljava/util/List;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ab3.f */
/* loaded from: classes7.dex */
public final class C0435f {

    /* compiled from: EGDSTableRowHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.f$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2035o1 f2143d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC36539v f2144e;

        /* renamed from: f */
        public final /* synthetic */ HeaderCellDependencySource f2145f;

        /* renamed from: g */
        public final /* synthetic */ DataCellDependencySource f2146g;

        /* renamed from: h */
        public final /* synthetic */ int f2147h;

        /* renamed from: i */
        public final /* synthetic */ int f2148i;

        /* renamed from: j */
        public final /* synthetic */ int f2149j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC2035o1 interfaceC2035o1, AbstractC36539v abstractC36539v, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, int i14, int i15, int i16) {
            super(2);
            this.f2143d = interfaceC2035o1;
            this.f2144e = abstractC36539v;
            this.f2145f = headerCellDependencySource;
            this.f2146g = dataCellDependencySource;
            this.f2147h = i14;
            this.f2148i = i15;
            this.f2149j = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0435f.m1276a(this.f2143d, this.f2144e, this.f2145f, this.f2146g, this.f2147h, this.f2148i, interfaceC3048a, C53512x1.m167679a(this.f2149j | 1));
        }
    }

    /* compiled from: EGDSTableRowHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.f$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC36539v f2150d;

        /* renamed from: e */
        public final /* synthetic */ HeaderCellDependencySource f2151e;

        /* renamed from: f */
        public final /* synthetic */ DataCellDependencySource f2152f;

        /* renamed from: g */
        public final /* synthetic */ int f2153g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f2154h;

        /* renamed from: i */
        public final /* synthetic */ int f2155i;

        /* renamed from: j */
        public final /* synthetic */ int f2156j;

        /* renamed from: k */
        public final /* synthetic */ int f2157k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC36539v abstractC36539v, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, int i14, Modifier modifier, int i15, int i16, int i17) {
            super(2);
            this.f2150d = abstractC36539v;
            this.f2151e = headerCellDependencySource;
            this.f2152f = dataCellDependencySource;
            this.f2153g = i14;
            this.f2154h = modifier;
            this.f2155i = i15;
            this.f2156j = i16;
            this.f2157k = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0435f.m1277b(this.f2150d, this.f2151e, this.f2152f, this.f2153g, this.f2154h, this.f2155i, interfaceC3048a, C53512x1.m167679a(this.f2156j | 1), this.f2157k);
        }
    }

    /* compiled from: EGDSTableRowHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.f$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC36539v> f2158d;

        /* renamed from: e */
        public final /* synthetic */ HeaderCellDependencySource f2159e;

        /* renamed from: f */
        public final /* synthetic */ DataCellDependencySource f2160f;

        /* renamed from: g */
        public final /* synthetic */ int f2161g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends AbstractC36539v> list, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, int i14) {
            super(2);
            this.f2158d = list;
            this.f2159e = headerCellDependencySource;
            this.f2160f = dataCellDependencySource;
            this.f2161g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0435f.m1278c(this.f2158d, this.f2159e, this.f2160f, interfaceC3048a, C53512x1.m167679a(this.f2161g | 1));
        }
    }

    /* compiled from: EGDSTableRowHelper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ab3.f$d */
    public static final class d extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f2162d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C3662g c3662g) {
            super(1);
            this.f2162d = c3662g;
        }

        /* renamed from: a */
        public final void m1292a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f2162d.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f2162d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f2162d.getTop(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m1292a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTableRowHelper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ab3.f$e */
    public static final class e extends Lambda implements Function1<InterfaceC26241c, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f2163d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(float f14) {
            super(1);
            this.f2163d = f14;
        }

        /* renamed from: a */
        public final void m1293a(@NotNull InterfaceC26241c drawWithContent) {
            Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
            float fM61968i = C21067m.m61968i(drawWithContent.mo77893d()) + drawWithContent.mo6765w1(this.f2163d);
            float fM61966g = C21067m.m61966g(drawWithContent.mo77893d());
            int iM13369b = C3182i0.INSTANCE.m13369b();
            InterfaceC26242d drawContext = drawWithContent.getDrawContext();
            long jMo77859d = drawContext.mo77859d();
            drawContext.mo77857b().mo13211v();
            try {
                drawContext.getTransform().mo77867a(0.0f, 0.0f, fM61968i, fM61966g, iM13369b);
                drawWithContent.mo77875z0();
            } finally {
                drawContext.mo77857b().mo13207n();
                drawContext.mo77860e(jMo77859d);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
            m1293a(interfaceC26241c);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTableRowHelper.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ab3.f$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC36539v> f2164d;

        /* renamed from: e */
        public final /* synthetic */ HeaderCellDependencySource f2165e;

        /* renamed from: f */
        public final /* synthetic */ DataCellDependencySource f2166f;

        /* renamed from: g */
        public final /* synthetic */ int f2167g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List<AbstractC36539v> list, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, int i14) {
            super(2);
            this.f2164d = list;
            this.f2165e = headerCellDependencySource;
            this.f2166f = dataCellDependencySource;
            this.f2167g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1168661727, i14, -1, "com.expediagroup.egds.components.core.composables.table.FirstColumnStickyRow.<anonymous> (EGDSTableRowHelper.kt:159)");
            }
            C0435f.m1277b((AbstractC36539v) C41068k.m123552M(this.f2164d), this.f2165e, this.f2166f, 0, C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), this.f2167g, interfaceC3048a, 28232, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTableRowHelper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ab3.f$g */
    public static final class g extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f2168d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C3662g c3662g) {
            super(1);
            this.f2168d = c3662g;
        }

        /* renamed from: a */
        public final void m1294a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f2168d.getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m1294a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTableRowHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.f$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ConstraintLayoutScope f2169d;

        /* renamed from: e */
        public final /* synthetic */ List<AbstractC36539v> f2170e;

        /* renamed from: f */
        public final /* synthetic */ HeaderCellDependencySource f2171f;

        /* renamed from: g */
        public final /* synthetic */ DataCellDependencySource f2172g;

        /* renamed from: h */
        public final /* synthetic */ int f2173h;

        /* renamed from: i */
        public final /* synthetic */ int f2174i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(ConstraintLayoutScope constraintLayoutScope, List<AbstractC36539v> list, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, int i14, int i15) {
            super(2);
            this.f2169d = constraintLayoutScope;
            this.f2170e = list;
            this.f2171f = headerCellDependencySource;
            this.f2172g = dataCellDependencySource;
            this.f2173h = i14;
            this.f2174i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0435f.m1279d(this.f2169d, this.f2170e, this.f2171f, this.f2172g, this.f2173h, interfaceC3048a, C53512x1.m167679a(this.f2174i | 1));
        }
    }

    /* compiled from: EGDSTableRowHelper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ab3.f$i */
    public static final class i extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f2175d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C3662g c3662g) {
            super(1);
            this.f2175d = c3662g;
        }

        /* renamed from: a */
        public final void m1295a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f2175d.getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f2175d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f2175d.getTop(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m1295a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTableRowHelper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ab3.f$j */
    public static final class j extends Lambda implements Function1<InterfaceC26241c, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f2176d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(float f14) {
            super(1);
            this.f2176d = f14;
        }

        /* renamed from: a */
        public final void m1296a(@NotNull InterfaceC26241c drawWithContent) {
            Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
            float fMo6765w1 = 0.0f - drawWithContent.mo6765w1(this.f2176d);
            float fM61968i = C21067m.m61968i(drawWithContent.mo77893d());
            float fM61966g = C21067m.m61966g(drawWithContent.mo77893d());
            int iM13369b = C3182i0.INSTANCE.m13369b();
            InterfaceC26242d drawContext = drawWithContent.getDrawContext();
            long jMo77859d = drawContext.mo77859d();
            drawContext.mo77857b().mo13211v();
            try {
                drawContext.getTransform().mo77867a(fMo6765w1, 0.0f, fM61968i, fM61966g, iM13369b);
                drawWithContent.mo77875z0();
            } finally {
                drawContext.mo77857b().mo13207n();
                drawContext.mo77860e(jMo77859d);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
            m1296a(interfaceC26241c);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTableRowHelper.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ab3.f$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC36539v> f2177d;

        /* renamed from: e */
        public final /* synthetic */ HeaderCellDependencySource f2178e;

        /* renamed from: f */
        public final /* synthetic */ DataCellDependencySource f2179f;

        /* renamed from: g */
        public final /* synthetic */ int f2180g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(List<AbstractC36539v> list, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, int i14) {
            super(2);
            this.f2177d = list;
            this.f2178e = headerCellDependencySource;
            this.f2179f = dataCellDependencySource;
            this.f2180g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(356406387, i14, -1, "com.expediagroup.egds.components.core.composables.table.LastColumnStickyRow.<anonymous> (EGDSTableRowHelper.kt:220)");
            }
            C0435f.m1277b((AbstractC36539v) C41068k.m123554O(this.f2177d), this.f2178e, this.f2179f, this.f2177d.size(), C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), this.f2180g, interfaceC3048a, 25160, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTableRowHelper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ab3.f$l */
    public static final class l extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f2181d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(C3662g c3662g) {
            super(1);
            this.f2181d = c3662g;
        }

        /* renamed from: a */
        public final void m1297a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f2181d.getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m1297a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTableRowHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.f$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ConstraintLayoutScope f2182d;

        /* renamed from: e */
        public final /* synthetic */ List<AbstractC36539v> f2183e;

        /* renamed from: f */
        public final /* synthetic */ HeaderCellDependencySource f2184f;

        /* renamed from: g */
        public final /* synthetic */ DataCellDependencySource f2185g;

        /* renamed from: h */
        public final /* synthetic */ int f2186h;

        /* renamed from: i */
        public final /* synthetic */ int f2187i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(ConstraintLayoutScope constraintLayoutScope, List<AbstractC36539v> list, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, int i14, int i15) {
            super(2);
            this.f2182d = constraintLayoutScope;
            this.f2183e = list;
            this.f2184f = headerCellDependencySource;
            this.f2185g = dataCellDependencySource;
            this.f2186h = i14;
            this.f2187i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0435f.m1280e(this.f2182d, this.f2183e, this.f2184f, this.f2185g, this.f2186h, interfaceC3048a, C53512x1.m167679a(this.f2187i | 1));
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ab3.f$n */
    public static final class n extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f2188d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(C3673l0 c3673l0) {
            super(1);
            this.f2188d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f2188d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ab3.f$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f2189d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f2190e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f2191f;

        /* renamed from: g */
        public final /* synthetic */ C36522e f2192g;

        /* renamed from: h */
        public final /* synthetic */ List f2193h;

        /* renamed from: i */
        public final /* synthetic */ HeaderCellDependencySource f2194i;

        /* renamed from: j */
        public final /* synthetic */ DataCellDependencySource f2195j;

        /* renamed from: k */
        public final /* synthetic */ int f2196k;

        /* renamed from: l */
        public final /* synthetic */ int f2197l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, C36522e c36522e, List list, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, int i15, int i16) {
            super(2);
            this.f2190e = constraintLayoutScope;
            this.f2191f = function0;
            this.f2192g = c36522e;
            this.f2193h = list;
            this.f2194i = headerCellDependencySource;
            this.f2195j = dataCellDependencySource;
            this.f2196k = i15;
            this.f2197l = i16;
            this.f2189d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f2190e.getHelpersHashCode();
            this.f2190e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f2190e;
            interfaceC3048a.mo12271u(865868215);
            int i15 = s.f2218a[this.f2192g.getStickyCellPosition().ordinal()];
            if (i15 == 1) {
                interfaceC3048a2 = interfaceC3048a;
                interfaceC3048a2.mo12271u(-664801970);
                C0435f.m1279d(constraintLayoutScope, this.f2193h, this.f2194i, this.f2195j, this.f2196k, interfaceC3048a2, ConstraintLayoutScope.f20191i | 4680 | (57344 & this.f2197l));
                interfaceC3048a2.mo12262r();
            } else if (i15 != 2) {
                interfaceC3048a.mo12271u(866613640);
                interfaceC3048a.mo12262r();
                interfaceC3048a2 = interfaceC3048a;
            } else {
                interfaceC3048a.mo12271u(-664790643);
                interfaceC3048a2 = interfaceC3048a;
                C0435f.m1280e(constraintLayoutScope, this.f2193h, this.f2194i, this.f2195j, this.f2196k, interfaceC3048a2, ConstraintLayoutScope.f20191i | 4680 | (57344 & this.f2197l));
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12262r();
            if (this.f2190e.getHelpersHashCode() != helpersHashCode) {
                this.f2191f.invoke();
            }
        }
    }

    /* compiled from: EGDSTableRowHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.f$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC36539v> f2198d;

        /* renamed from: e */
        public final /* synthetic */ DataCellDependencySource f2199e;

        /* renamed from: f */
        public final /* synthetic */ HeaderCellDependencySource f2200f;

        /* renamed from: g */
        public final /* synthetic */ C36522e f2201g;

        /* renamed from: h */
        public final /* synthetic */ int f2202h;

        /* renamed from: i */
        public final /* synthetic */ int f2203i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(List<AbstractC36539v> list, DataCellDependencySource dataCellDependencySource, HeaderCellDependencySource headerCellDependencySource, C36522e c36522e, int i14, int i15) {
            super(2);
            this.f2198d = list;
            this.f2199e = dataCellDependencySource;
            this.f2200f = headerCellDependencySource;
            this.f2201g = c36522e;
            this.f2202h = i14;
            this.f2203i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0435f.m1281f(this.f2198d, this.f2199e, this.f2200f, this.f2201g, this.f2202h, interfaceC3048a, C53512x1.m167679a(this.f2203i | 1));
        }
    }

    /* compiled from: EGDSTableRowHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.f$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC36539v> f2204d;

        /* renamed from: e */
        public final /* synthetic */ HeaderCellDependencySource f2205e;

        /* renamed from: f */
        public final /* synthetic */ DataCellDependencySource f2206f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f2207g;

        /* renamed from: h */
        public final /* synthetic */ EGDSTableAttributes.d f2208h;

        /* renamed from: i */
        public final /* synthetic */ int f2209i;

        /* renamed from: j */
        public final /* synthetic */ int f2210j;

        /* renamed from: k */
        public final /* synthetic */ int f2211k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(List<? extends AbstractC36539v> list, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, Modifier modifier, EGDSTableAttributes.d dVar, int i14, int i15, int i16) {
            super(2);
            this.f2204d = list;
            this.f2205e = headerCellDependencySource;
            this.f2206f = dataCellDependencySource;
            this.f2207g = modifier;
            this.f2208h = dVar;
            this.f2209i = i14;
            this.f2210j = i15;
            this.f2211k = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0435f.m1282g(this.f2204d, this.f2205e, this.f2206f, this.f2207g, this.f2208h, this.f2209i, interfaceC3048a, C53512x1.m167679a(this.f2210j | 1), this.f2211k);
        }
    }

    /* compiled from: EGDSTableRowHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.f$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC36539v> f2212d;

        /* renamed from: e */
        public final /* synthetic */ HeaderCellDependencySource f2213e;

        /* renamed from: f */
        public final /* synthetic */ DataCellDependencySource f2214f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f2215g;

        /* renamed from: h */
        public final /* synthetic */ int f2216h;

        /* renamed from: i */
        public final /* synthetic */ int f2217i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(List<? extends AbstractC36539v> list, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, Modifier modifier, int i14, int i15) {
            super(2);
            this.f2212d = list;
            this.f2213e = headerCellDependencySource;
            this.f2214f = dataCellDependencySource;
            this.f2215g = modifier;
            this.f2216h = i14;
            this.f2217i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0435f.m1283h(this.f2212d, this.f2213e, this.f2214f, this.f2215g, interfaceC3048a, C53512x1.m167679a(this.f2216h | 1), this.f2217i);
        }
    }

    /* compiled from: EGDSTableRowHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.f$s */
    public /* synthetic */ class s {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2218a;

        static {
            int[] iArr = new int[EGDSTableAttributes.d.values().length];
            try {
                iArr[EGDSTableAttributes.d.f140103e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EGDSTableAttributes.d.f140104f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2218a = iArr;
        }
    }

    /* renamed from: a */
    public static final void m1276a(InterfaceC2035o1 interfaceC2035o1, AbstractC36539v abstractC36539v, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        EGDSTableCellAttributes cellAttributes;
        EGDSTableCellStyle cellStyle;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-266461756);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-266461756, i16, -1, "com.expediagroup.egds.components.core.composables.table.CellBox (EGDSTableRowHelper.kt:288)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        CellTemplate cellTemplate = (CellTemplate) CollectionsKt.m123365x0(dataCellDependencySource.getAttributes().m109130b(), i14);
        m1277b(abstractC36539v, headerCellDependencySource, dataCellDependencySource, i14, InterfaceC2035o1.m7538e(interfaceC2035o1, companion, (cellTemplate == null || (cellAttributes = cellTemplate.getCellAttributes()) == null || (cellStyle = cellAttributes.getCellStyle()) == null) ? 1.0f : cellStyle.getWeight(), false, 2, null), i15, interfaceC3048aMo12172C, ((i16 >> 3) & 7168) | 584 | (458752 & i16), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(interfaceC2035o1, abstractC36539v, headerCellDependencySource, dataCellDependencySource, i14, i15, i16));
        }
    }

    /* renamed from: b */
    public static final void m1277b(AbstractC36539v abstractC36539v, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, int i14, Modifier modifier, int i15, InterfaceC3048a interfaceC3048a, int i16, int i17) {
        int i18;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-714761769);
        Modifier modifier2 = (i17 & 16) != 0 ? Modifier.INSTANCE : modifier;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-714761769, i16, -1, "com.expediagroup.egds.components.core.composables.table.CellBox (EGDSTableRowHelper.kt:310)");
        }
        boolean z14 = C41063f.m123529p(dataCellDependencySource.getAttributes().m109130b()) == i14;
        CellTemplate cellTemplate = (CellTemplate) CollectionsKt.m123365x0(dataCellDependencySource.getAttributes().m109130b(), i14);
        if (cellTemplate == null) {
            i18 = i15;
        } else {
            i18 = i15;
            abstractC36539v.m109174b(new CellPosition(dataCellDependencySource.getRowIndex(), dataCellDependencySource.getSourceListSize(), i14, i18));
            if (abstractC36539v instanceof EGDSTableDataItem) {
                interfaceC3048aMo12172C.mo12271u(631615027);
                headerCellDependencySource.m109161c();
                interfaceC3048aMo12172C.mo12209T(851659215, null);
                C0431b.m1240a((EGDSTableDataItem) abstractC36539v, cellTemplate, dataCellDependencySource, z14, modifier2, interfaceC3048aMo12172C, (57344 & i16) | 520);
                interfaceC3048aMo12172C.mo12219Y();
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC36539v instanceof EGDSTableHeaderItem) {
                interfaceC3048aMo12172C.mo12271u(632078136);
                Modifier modifier3 = modifier2;
                C0431b.m1241b((EGDSTableHeaderItem) abstractC36539v, cellTemplate, headerCellDependencySource, dataCellDependencySource.getAttributes().getBorderStyle(), z14, modifier3, interfaceC3048aMo12172C, ((i16 << 3) & 458752) | 4608, 0);
                modifier2 = modifier3;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(632464768);
                interfaceC3048aMo12172C.mo12262r();
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(abstractC36539v, headerCellDependencySource, dataCellDependencySource, i14, modifier2, i18, i16, i17));
        }
    }

    /* renamed from: c */
    public static final void m1278c(@NotNull List<? extends AbstractC36539v> cellItems, @NotNull HeaderCellDependencySource headerDependencySource, @NotNull DataCellDependencySource dataCellDependencySource, InterfaceC3048a interfaceC3048a, int i14) {
        HeaderCellDependencySource headerCellDependencySource;
        DataCellDependencySource dataCellDependencySource2;
        List<? extends AbstractC36539v> list;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(cellItems, "cellItems");
        Intrinsics.checkNotNullParameter(headerDependencySource, "headerDependencySource");
        Intrinsics.checkNotNullParameter(dataCellDependencySource, "dataCellDependencySource");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-649137411);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-649137411, i14, -1, "com.expediagroup.egds.components.core.composables.table.EGDSTableRow (EGDSTableRowHelper.kt:39)");
        }
        int size = cellItems.size();
        C36522e stickyTableMetaData = dataCellDependencySource.getStickyTableMetaData();
        if (stickyTableMetaData != null) {
            interfaceC3048aMo12172C.mo12271u(-411580321);
            if (stickyTableMetaData.getStickyCellPosition() == EGDSTableAttributes.d.f140102d) {
                interfaceC3048aMo12172C.mo12271u(-411494544);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                headerCellDependencySource = headerDependencySource;
                dataCellDependencySource2 = dataCellDependencySource;
                m1282g(cellItems, headerCellDependencySource, dataCellDependencySource2, null, null, size, interfaceC3048a2, 584, 24);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-411217249);
                m1281f(CollectionsKt.m123358t1(cellItems), dataCellDependencySource, headerDependencySource, stickyTableMetaData, size, interfaceC3048aMo12172C, 584);
                dataCellDependencySource2 = dataCellDependencySource;
                headerCellDependencySource = headerDependencySource;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12262r();
            list = cellItems;
        } else {
            headerCellDependencySource = headerDependencySource;
            dataCellDependencySource2 = dataCellDependencySource;
            interfaceC3048aMo12172C.mo12271u(-410860904);
            list = cellItems;
            m1283h(list, headerCellDependencySource, dataCellDependencySource2, null, interfaceC3048aMo12172C, 584, 8);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(list, headerCellDependencySource, dataCellDependencySource2, i14));
        }
    }

    /* renamed from: d */
    public static final void m1279d(ConstraintLayoutScope constraintLayoutScope, List<AbstractC36539v> list, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1440817051);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1440817051, i15, -1, "com.expediagroup.egds.components.core.composables.table.FirstColumnStickyRow (EGDSTableRowHelper.kt:131)");
        }
        float elevation = C18526k.f60332a.m48610c(interfaceC3048aMo12172C, C18526k.f60333b).getElevation();
        ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
        C3662g c3662gM15583a = c3648aM15582q.m15583a();
        C3662g c3662gM15584b = c3648aM15582q.m15584b();
        Modifier.Companion companion = Modifier.INSTANCE;
        interfaceC3048aMo12172C.mo12271u(475201545);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(c3662gM15584b);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new d(c3662gM15584b);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12262r();
        Modifier modifierM6657c = FocusableKt.m6657c(constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O), true, null, 2, null);
        interfaceC3048aMo12172C.mo12271u(475211460);
        boolean zMo12277w = interfaceC3048aMo12172C.mo12277w(elevation);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12277w || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new e(elevation);
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12262r();
        Modifier modifierM7569d = C2043r1.m7569d(C3082j.m12849d(modifierM6657c, (Function1) objMo12199O2), 0.0f, 1, null);
        C36522e stickyTableMetaData = dataCellDependencySource.getStickyTableMetaData();
        C2774l3.m10993a(C2043r1.m7572g(modifierM7569d, stickyTableMetaData != null ? stickyTableMetaData.getStickyViewWeight() : 1.0f), null, 0L, 0L, null, elevation, C76975c.m241308e(1168661727, true, new f(list, headerCellDependencySource, dataCellDependencySource, i14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 30);
        interfaceC3048aMo12172C.mo12271u(475239252);
        boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(c3662gM15583a);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new g(c3662gM15583a);
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        interfaceC3048aMo12172C.mo12262r();
        Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O3);
        C36522e stickyTableMetaData2 = dataCellDependencySource.getStickyTableMetaData();
        Modifier modifierM7572g = C2043r1.m7572g(modifierM15580o, stickyTableMetaData2 != null ? stickyTableMetaData2.getScrollViewWeight() : 1.0f);
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7572g);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2024l c2024l = C2024l.f10204a;
        m1282g(list, headerCellDependencySource, dataCellDependencySource, null, EGDSTableAttributes.d.f140103e, i14, interfaceC3048aMo12172C, ((i15 << 3) & 458752) | 25160, 8);
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(constraintLayoutScope, list, headerCellDependencySource, dataCellDependencySource, i14, i15));
        }
    }

    /* renamed from: e */
    public static final void m1280e(ConstraintLayoutScope constraintLayoutScope, List<AbstractC36539v> list, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(365185591);
        if (C3049b.m12463J()) {
            C3049b.m12472S(365185591, i15, -1, "com.expediagroup.egds.components.core.composables.table.LastColumnStickyRow (EGDSTableRowHelper.kt:193)");
        }
        float elevation = C18526k.f60332a.m48610c(interfaceC3048aMo12172C, C18526k.f60333b).getElevation();
        ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
        C3662g c3662gM15583a = c3648aM15582q.m15583a();
        C3662g c3662gM15584b = c3648aM15582q.m15584b();
        Modifier.Companion companion = Modifier.INSTANCE;
        interfaceC3048aMo12172C.mo12271u(2009445875);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(c3662gM15584b);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new i(c3662gM15584b);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12262r();
        Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
        interfaceC3048aMo12172C.mo12271u(2009454738);
        boolean zMo12277w = interfaceC3048aMo12172C.mo12277w(elevation);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12277w || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new j(elevation);
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12262r();
        Modifier modifierM7569d = C2043r1.m7569d(C3082j.m12849d(modifierM15580o, (Function1) objMo12199O2), 0.0f, 1, null);
        C36522e stickyTableMetaData = dataCellDependencySource.getStickyTableMetaData();
        C2774l3.m10993a(C2043r1.m7572g(modifierM7569d, stickyTableMetaData != null ? stickyTableMetaData.getStickyViewWeight() : 1.0f), null, 0L, 0L, null, elevation, C76975c.m241308e(356406387, true, new k(list, headerCellDependencySource, dataCellDependencySource, i14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 30);
        interfaceC3048aMo12172C.mo12271u(2009483462);
        boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(c3662gM15583a);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new l(c3662gM15583a);
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        interfaceC3048aMo12172C.mo12262r();
        Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O3);
        C36522e stickyTableMetaData2 = dataCellDependencySource.getStickyTableMetaData();
        Modifier modifierM7572g = C2043r1.m7572g(modifierM15580o2, stickyTableMetaData2 != null ? stickyTableMetaData2.getScrollViewWeight() : 1.0f);
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7572g);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2024l c2024l = C2024l.f10204a;
        m1282g(list, headerCellDependencySource, dataCellDependencySource, null, EGDSTableAttributes.d.f140104f, i14, interfaceC3048aMo12172C, ((i15 << 3) & 458752) | 25160, 8);
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new m(constraintLayoutScope, list, headerCellDependencySource, dataCellDependencySource, i14, i15));
        }
    }

    /* renamed from: f */
    public static final void m1281f(List<AbstractC36539v> list, DataCellDependencySource dataCellDependencySource, HeaderCellDependencySource headerCellDependencySource, C36522e c36522e, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-294737808);
        if (C3049b.m12463J()) {
            i16 = i15;
            C3049b.m12472S(-294737808, i16, -1, "com.expediagroup.egds.components.core.composables.table.RowWithStickyColumn (EGDSTableRowHelper.kt:97)");
        } else {
            i16 = i15;
        }
        Modifier modifierM1291p = m1291p(Modifier.INSTANCE, dataCellDependencySource, list, interfaceC3048aMo12172C, 582);
        interfaceC3048aMo12172C.mo12197N(-270267587);
        interfaceC3048aMo12172C.mo12197N(-3687241);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new C3673l0();
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C3673l0 c3673l0 = (C3673l0) objMo12199O;
        interfaceC3048aMo12172C.mo12197N(-3687241);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new ConstraintLayoutScope();
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12221Z();
        ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
        interfaceC3048aMo12172C.mo12197N(-3687241);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        interfaceC3048aMo12172C.mo12221Z();
        Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
        C3297c0.m13978a(C77028m.m241498f(modifierM1291p, false, new n(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new o(constraintLayoutScope, 0, pairM15574j.m122968b(), c36522e, list, headerCellDependencySource, dataCellDependencySource, i14, i16)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new p(list, dataCellDependencySource, headerCellDependencySource, c36522e, i14, i15));
        }
    }

    /* renamed from: g */
    public static final void m1282g(List<? extends AbstractC36539v> list, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, Modifier modifier, EGDSTableAttributes.d dVar, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        EGDSTableCellAttributes cellAttributes;
        EGDSTableCellStyle cellStyle;
        C42759h widthForScrollableCell;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-583993053);
        Modifier modifier2 = (i16 & 8) != 0 ? Modifier.INSTANCE : modifier;
        EGDSTableAttributes.d dVar2 = (i16 & 16) != 0 ? EGDSTableAttributes.d.f140102d : dVar;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-583993053, i15, -1, "com.expediagroup.egds.components.core.composables.table.ScrollableRow (EGDSTableRowHelper.kt:257)");
        }
        Modifier modifier3 = modifier2;
        Modifier modifierM7555a = C2042r0.m7555a(ScrollKt.m6663b(modifier2, dataCellDependencySource.getScrollState(), false, null, false, 14, null), EnumC2048t0.Min);
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7555a);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2038p1 c2038p1 = C2038p1.f10238a;
        interfaceC3048aMo12172C.mo12271u(-1123943216);
        int i17 = 0;
        for (Object obj : list) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                C41063f.m123537x();
            }
            AbstractC36539v abstractC36539v = (AbstractC36539v) obj;
            CellTemplate cellTemplate = (CellTemplate) CollectionsKt.m123365x0(dataCellDependencySource.getAttributes().m109130b(), i17);
            m1277b(abstractC36539v, headerCellDependencySource, dataCellDependencySource, dVar2 == EGDSTableAttributes.d.f140103e ? i18 : i17, C2043r1.m7557A(Modifier.INSTANCE, (cellTemplate == null || (cellAttributes = cellTemplate.getCellAttributes()) == null || (cellStyle = cellAttributes.getCellStyle()) == null || (widthForScrollableCell = cellStyle.getWidthForScrollableCell()) == null) ? C42759h.m134762p(0) : widthForScrollableCell.m134769v()), i14, interfaceC3048aMo12172C, (458752 & i15) | 584, 0);
            i17 = i18;
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new q(list, headerCellDependencySource, dataCellDependencySource, modifier3, dVar2, i14, i15, i16));
        }
    }

    /* renamed from: h */
    public static final void m1283h(List<? extends AbstractC36539v> list, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-116762433);
        Modifier modifier2 = (i15 & 8) != 0 ? Modifier.INSTANCE : modifier;
        if (C3049b.m12463J()) {
            i16 = i14;
            C3049b.m12472S(-116762433, i16, -1, "com.expediagroup.egds.components.core.composables.table.TableRow (EGDSTableRowHelper.kt:74)");
        } else {
            i16 = i14;
        }
        Modifier modifierM1291p = m1291p(C2042r0.m7555a(modifier2, EnumC2048t0.Min), dataCellDependencySource, list, interfaceC3048aMo12172C, 576);
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM1291p);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2038p1 c2038p1 = C2038p1.f10238a;
        interfaceC3048aMo12172C.mo12271u(2002197142);
        int i17 = 0;
        for (Object obj : list) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                C41063f.m123537x();
            }
            m1276a(c2038p1, (AbstractC36539v) obj, headerCellDependencySource, dataCellDependencySource, i17, list.size(), interfaceC3048aMo12172C, 4678);
            i17 = i18;
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new r(list, headerCellDependencySource, dataCellDependencySource, modifier2, i16, i15));
        }
    }

    /* renamed from: p */
    public static final Modifier m1291p(Modifier modifier, DataCellDependencySource dataCellDependencySource, List<? extends AbstractC36539v> list, InterfaceC3048a interfaceC3048a, int i14) {
        EnumC78664a value;
        interfaceC3048a.mo12271u(1363825178);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1363825178, i14, -1, "com.expediagroup.egds.components.core.composables.table.rowModifier (EGDSTableRowHelper.kt:352)");
        }
        Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
        int rowIndex = dataCellDependencySource.getRowIndex();
        if (CollectionsKt.m123361v0(list) instanceof EGDSTableDataItem) {
            Object objV0 = CollectionsKt.m123361v0(list);
            Intrinsics.m123813h(objV0, "null cannot be cast to non-null type com.expediagroup.egds.components.core.model.table.EGDSTableDataItem");
            value = ((EGDSTableDataItem) objV0).getSourceReference().m109156d().getValue();
        } else {
            value = EnumC78664a.Off;
        }
        Modifier modifierM1311k = C0438i.m1311k(modifierM7573h, rowIndex, value, dataCellDependencySource.getAttributes().getRowStyle().getRowBackground(), 0L, 0L, 0L, interfaceC3048a, 0, 56);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM1311k;
    }
}
