package ab3;

import android.view.View;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.List;
import jd3.AbstractC36539v;
import jd3.C36522e;
import jd3.C36532o;
import jd3.CellBorder;
import jd3.DataCellDependencySource;
import jd3.EGDSTableAttributes;
import jd3.EGDSTableDataItem;
import jd3.HeaderCellDependencySource;
import jd3.TableDependencySource;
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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p689w1.EnumC78664a;

/* compiled from: EGDSTable.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aa\u0010\f\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u001a\b\u0002\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0000\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0012\u0010\u0011\u001a7\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a%\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001aC\u0010!\u001a\u00020\b*\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\"\u001aX\u0010,\u001a\u00020\b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010&\u001a\u00020%2)\u0010+\u001a%\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b()\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0*\u0018\u00010\u0007H\u0003¢\u0006\u0004\b,\u0010-\u001a6\u00103\u001a\u00020\b2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\u0006\u00101\u001a\u0002002\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\b0*H\u0003ø\u0001\u0000¢\u0006\u0004\b3\u00104\u001a/\u00107\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0000062\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b7\u00108\u001a\u0017\u0010;\u001a\u00020\u000e2\u0006\u0010:\u001a\u000209H\u0003¢\u0006\u0004\b;\u0010<\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006="}, m122960d2 = {"", "Ljd3/o;", "tableDataSources", "Ljd3/u;", "tableDependencySource", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Lkotlin/Function1;", "", "onRefresh", "Lw1/a;", "onHeaderSelected", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljd3/u;Landroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "tableBorderModifier", "n", "(Ljd3/u;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "m", "dataSourceItem", "Ljd3/r;", "headerCellDependencySource", "", "sourceListSize", "e", "(Ljd3/o;Ljd3/u;Ljd3/r;Landroidx/compose/foundation/ScrollState;ILandroidx/compose/runtime/a;I)V", "selection", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljd3/u;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/lazy/x;", "sources", "Ljd3/e;", "stickyTableMetaData", "k", "(Landroidx/compose/foundation/lazy/x;Ljava/util/List;Ljd3/r;Ljd3/u;Ljd3/e;Landroidx/compose/foundation/ScrollState;)V", "Ljd3/v;", "dataItems", "Ljd3/d;", "dataCellDependencySource", "Lkotlin/ParameterName;", "name", "clickedItem", "Lkotlin/Function0;", "nestedView", "b", "(Ljava/util/List;Ljd3/r;Ljd3/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ljd3/a;", "border", "Landroidx/compose/ui/graphics/Color;", "contentBackground", "nestedContent", "d", "(Ljd3/a;JLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "mutableDataSources", "Lkotlin/Pair;", "l", "(Ljava/util/List;)Lkotlin/Pair;", "Ljd3/f$e;", "tableCornerRadius", "o", "(Ljd3/f$e;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ab3.e */
/* loaded from: classes7.dex */
public final class C0434e {

    /* compiled from: EGDSTable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.e$a */
    public static final class a extends Lambda implements Function1<List<? extends C36532o>, Unit> {

        /* renamed from: d */
        public static final a f2091d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m1273a(@NotNull List<C36532o> it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends C36532o> list) {
            m1273a(list);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.e$b */
    public static final class b extends Lambda implements Function1<EnumC78664a, Unit> {

        /* renamed from: d */
        public static final b f2092d = new b();

        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m1274a(@NotNull EnumC78664a it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78664a enumC78664a) {
            m1274a(enumC78664a);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "", "invoke", "(Landroidx/compose/foundation/lazy/x;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ab3.e$c */
    public static final class c extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TableDependencySource f2093d;

        /* renamed from: e */
        public final /* synthetic */ Pair<EnumC78664a, List<C36532o>> f2094e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EnumC78664a, Unit> f2095f;

        /* renamed from: g */
        public final /* synthetic */ EGDSTableAttributes f2096g;

        /* renamed from: h */
        public final /* synthetic */ List<C36532o> f2097h;

        /* renamed from: i */
        public final /* synthetic */ ScrollState f2098i;

        /* renamed from: j */
        public final /* synthetic */ C36532o f2099j;

        /* compiled from: EGDSTable.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/c;", "", "invoke", "(Landroidx/compose/foundation/lazy/c;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ab3.e$c$a */
        public static final class a extends Lambda implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C36532o f2100d;

            /* renamed from: e */
            public final /* synthetic */ TableDependencySource f2101e;

            /* renamed from: f */
            public final /* synthetic */ HeaderCellDependencySource f2102f;

            /* renamed from: g */
            public final /* synthetic */ ScrollState f2103g;

            /* renamed from: h */
            public final /* synthetic */ List<C36532o> f2104h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C36532o c36532o, TableDependencySource tableDependencySource, HeaderCellDependencySource headerCellDependencySource, ScrollState scrollState, List<C36532o> list) {
                super(3);
                this.f2100d = c36532o;
                this.f2101e = tableDependencySource;
                this.f2102f = headerCellDependencySource;
                this.f2103g = scrollState;
                this.f2104h = list;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC2082c, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1685883915, i14, -1, "com.expediagroup.egds.components.core.composables.table.EGDSTable.<anonymous>.<anonymous>.<anonymous> (EGDSTable.kt:77)");
                }
                C0434e.m1262e(this.f2100d, this.f2101e, this.f2102f, this.f2103g, this.f2104h.size(), interfaceC3048a, 584);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(TableDependencySource tableDependencySource, Pair<? extends EnumC78664a, ? extends List<C36532o>> pair, Function1<? super EnumC78664a, Unit> function1, EGDSTableAttributes eGDSTableAttributes, List<C36532o> list, ScrollState scrollState, C36532o c36532o) {
            super(1);
            this.f2093d = tableDependencySource;
            this.f2094e = pair;
            this.f2095f = function1;
            this.f2096g = eGDSTableAttributes;
            this.f2097h = list;
            this.f2098i = scrollState;
            this.f2099j = c36532o;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyColumn) {
            InterfaceC2252x interfaceC2252x;
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            C36522e stickyTableMetaData = this.f2093d.getStickyTableMetaData();
            InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(this.f2094e.m122970e(), null, 2, null);
            this.f2093d.m109171d();
            HeaderCellDependencySource headerCellDependencySource = new HeaderCellDependencySource(stickyTableMetaData, interfaceC53449i1M167685f, null, this.f2095f);
            if (this.f2096g.getDisplayHeaders()) {
                InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1685883915, true, new a(this.f2099j, this.f2093d, headerCellDependencySource, this.f2098i, this.f2097h)), 3, null);
                interfaceC2252x = LazyColumn;
            } else {
                interfaceC2252x = LazyColumn;
            }
            C0434e.m1268k(interfaceC2252x, this.f2097h, headerCellDependencySource, this.f2093d, stickyTableMetaData, this.f2098i);
        }
    }

    /* compiled from: EGDSTable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.e$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<C36532o> f2105d;

        /* renamed from: e */
        public final /* synthetic */ TableDependencySource f2106e;

        /* renamed from: f */
        public final /* synthetic */ ScrollState f2107f;

        /* renamed from: g */
        public final /* synthetic */ Function1<List<C36532o>, Unit> f2108g;

        /* renamed from: h */
        public final /* synthetic */ Function1<EnumC78664a, Unit> f2109h;

        /* renamed from: i */
        public final /* synthetic */ int f2110i;

        /* renamed from: j */
        public final /* synthetic */ int f2111j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(List<C36532o> list, TableDependencySource tableDependencySource, ScrollState scrollState, Function1<? super List<C36532o>, Unit> function1, Function1<? super EnumC78664a, Unit> function12, int i14, int i15) {
            super(2);
            this.f2105d = list;
            this.f2106e = tableDependencySource;
            this.f2107f = scrollState;
            this.f2108g = function1;
            this.f2109h = function12;
            this.f2110i = i14;
            this.f2111j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0434e.m1258a(this.f2105d, this.f2106e, this.f2107f, this.f2108g, this.f2109h, interfaceC3048a, C53512x1.m167679a(this.f2110i | 1), this.f2111j);
        }
    }

    /* compiled from: EGDSTable.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Ljd3/o;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ab3.e$e */
    public static final class e extends Lambda implements Function1<List<? extends C36532o>, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<List<C36532o>, Unit> f2112d;

        /* renamed from: e */
        public final /* synthetic */ View f2113e;

        /* renamed from: f */
        public final /* synthetic */ String f2114f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super List<C36532o>, Unit> function1, View view, String str) {
            super(1);
            this.f2112d = function1;
            this.f2113e = view;
            this.f2114f = str;
        }

        /* renamed from: a */
        public final void m1275a(@NotNull List<C36532o> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f2112d.invoke(it);
            this.f2113e.announceForAccessibility(this.f2114f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends C36532o> list) {
            m1275a(list);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ab3.e$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<C36532o, Function2<InterfaceC3048a, Integer, Unit>> f2115d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTableDataItem f2116e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function1<? super C36532o, ? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> function1, EGDSTableDataItem eGDSTableDataItem) {
            super(2);
            this.f2115d = function1;
            this.f2116e = eGDSTableDataItem;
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
                C3049b.m12472S(430671005, i14, -1, "com.expediagroup.egds.components.core.composables.table.EGDSTableDataRow.<anonymous>.<anonymous>.<anonymous> (EGDSTable.kt:202)");
            }
            this.f2115d.invoke(this.f2116e.getSourceReference()).invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.e$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC36539v> f2117d;

        /* renamed from: e */
        public final /* synthetic */ HeaderCellDependencySource f2118e;

        /* renamed from: f */
        public final /* synthetic */ DataCellDependencySource f2119f;

        /* renamed from: g */
        public final /* synthetic */ Function1<C36532o, Function2<InterfaceC3048a, Integer, Unit>> f2120g;

        /* renamed from: h */
        public final /* synthetic */ int f2121h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(List<? extends AbstractC36539v> list, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, Function1<? super C36532o, ? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> function1, int i14) {
            super(2);
            this.f2117d = list;
            this.f2118e = headerCellDependencySource;
            this.f2119f = dataCellDependencySource;
            this.f2120g = function1;
            this.f2121h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0434e.m1259b(this.f2117d, this.f2118e, this.f2119f, this.f2120g, interfaceC3048a, C53512x1.m167679a(this.f2121h | 1));
        }
    }

    /* compiled from: EGDSTable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.e$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TableDependencySource f2122d;

        /* renamed from: e */
        public final /* synthetic */ List<C36532o> f2123e;

        /* renamed from: f */
        public final /* synthetic */ int f2124f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(TableDependencySource tableDependencySource, List<C36532o> list, int i14) {
            super(2);
            this.f2122d = tableDependencySource;
            this.f2123e = list;
            this.f2124f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0434e.m1260c(this.f2122d, this.f2123e, interfaceC3048a, C53512x1.m167679a(this.f2124f | 1));
        }
    }

    /* compiled from: EGDSTable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.e$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CellBorder f2125d;

        /* renamed from: e */
        public final /* synthetic */ long f2126e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f2127f;

        /* renamed from: g */
        public final /* synthetic */ int f2128g;

        /* renamed from: h */
        public final /* synthetic */ int f2129h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(CellBorder cellBorder, long j14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f2125d = cellBorder;
            this.f2126e = j14;
            this.f2127f = function2;
            this.f2128g = i14;
            this.f2129h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0434e.m1261d(this.f2125d, this.f2126e, this.f2127f, interfaceC3048a, C53512x1.m167679a(this.f2128g | 1), this.f2129h);
        }
    }

    /* compiled from: EGDSTable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.e$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C36532o f2130d;

        /* renamed from: e */
        public final /* synthetic */ TableDependencySource f2131e;

        /* renamed from: f */
        public final /* synthetic */ HeaderCellDependencySource f2132f;

        /* renamed from: g */
        public final /* synthetic */ ScrollState f2133g;

        /* renamed from: h */
        public final /* synthetic */ int f2134h;

        /* renamed from: i */
        public final /* synthetic */ int f2135i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C36532o c36532o, TableDependencySource tableDependencySource, HeaderCellDependencySource headerCellDependencySource, ScrollState scrollState, int i14, int i15) {
            super(2);
            this.f2130d = c36532o;
            this.f2131e = tableDependencySource;
            this.f2132f = headerCellDependencySource;
            this.f2133g = scrollState;
            this.f2134h = i14;
            this.f2135i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0434e.m1262e(this.f2130d, this.f2131e, this.f2132f, this.f2133g, this.f2134h, interfaceC3048a, C53512x1.m167679a(this.f2135i | 1));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ab3.e$k */
    public static final class k extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ List f2136d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(List list) {
            super(1);
            this.f2136d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            this.f2136d.get(i14);
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ab3.e$l */
    public static final class l extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f2137d;

        /* renamed from: e */
        public final /* synthetic */ HeaderCellDependencySource f2138e;

        /* renamed from: f */
        public final /* synthetic */ List f2139f;

        /* renamed from: g */
        public final /* synthetic */ TableDependencySource f2140g;

        /* renamed from: h */
        public final /* synthetic */ C36522e f2141h;

        /* renamed from: i */
        public final /* synthetic */ ScrollState f2142i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(List list, HeaderCellDependencySource headerCellDependencySource, List list2, TableDependencySource tableDependencySource, C36522e c36522e, ScrollState scrollState) {
            super(4);
            this.f2137d = list;
            this.f2138e = headerCellDependencySource;
            this.f2139f = list2;
            this.f2140g = tableDependencySource;
            this.f2141h = c36522e;
            this.f2142i = scrollState;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1091073711, i16, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            C36532o c36532o = (C36532o) this.f2137d.get(i14);
            interfaceC3048a.mo12271u(92888773);
            List<EGDSTableDataItem> listM109153a = c36532o.m109153a();
            HeaderCellDependencySource headerCellDependencySource = this.f2138e;
            DataCellDependencySource dataCellDependencySource = new DataCellDependencySource(i14, this.f2140g.getAttributes(), C41063f.m123529p(this.f2139f) == i14, this.f2141h, this.f2142i, this.f2139f.size());
            this.f2140g.m109170c();
            C0434e.m1259b(listM109153a, headerCellDependencySource, dataCellDependencySource, null, interfaceC3048a, 584);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: a */
    public static final void m1258a(@NotNull List<C36532o> tableDataSources, @NotNull TableDependencySource tableDependencySource, ScrollState scrollState, Function1<? super List<C36532o>, Unit> function1, Function1<? super EnumC78664a, Unit> function12, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        ScrollState scrollStateM6664c;
        int i17;
        Intrinsics.checkNotNullParameter(tableDataSources, "tableDataSources");
        Intrinsics.checkNotNullParameter(tableDependencySource, "tableDependencySource");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(80559824);
        if ((i15 & 4) != 0) {
            scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1);
            i16 = i14;
            i17 = i16 & (-897);
        } else {
            i16 = i14;
            scrollStateM6664c = scrollState;
            i17 = i16;
        }
        Function1<? super List<C36532o>, Unit> function13 = (i15 & 8) != 0 ? a.f2091d : function1;
        Function1<? super EnumC78664a, Unit> function14 = (i15 & 16) != 0 ? b.f2092d : function12;
        if (C3049b.m12463J()) {
            C3049b.m12472S(80559824, i17, -1, "com.expediagroup.egds.components.core.composables.table.EGDSTable (EGDSTable.kt:50)");
        }
        C36532o c36532o = tableDataSources.get(0);
        EGDSTableAttributes attributes = tableDependencySource.getAttributes();
        Modifier modifierM1272o = m1272o(attributes.getBorderStyle().getTableCornerRadius(), interfaceC3048aMo12172C, 0);
        Pair<EnumC78664a, List<C36532o>> pairM1269l = m1269l(tableDataSources);
        new e(function13, (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k()), C71330i.m223057b(C18376R.string.accessibility_table_content_rearranged, interfaceC3048aMo12172C, 0));
        tableDependencySource.m109171d();
        Modifier modifierM1270m = m1270m(tableDependencySource, modifierM1272o, interfaceC3048aMo12172C, 8);
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM1270m);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2044s c2044s = C2044s.f10280a;
        Function1<? super EnumC78664a, Unit> function15 = function14;
        ScrollState scrollState2 = scrollStateM6664c;
        C2080b.m7739a(m1271n(tableDependencySource, modifierM1272o, interfaceC3048aMo12172C, 8), null, null, false, null, null, null, false, new c(tableDependencySource, pairM1269l, function15, attributes, tableDataSources, scrollState2, c36532o), interfaceC3048aMo12172C, 0, 254);
        m1260c(tableDependencySource, pairM1269l.m122971f(), interfaceC3048aMo12172C, 72);
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(tableDataSources, tableDependencySource, scrollState2, function13, function15, i16, i15));
        }
    }

    /* renamed from: b */
    public static final void m1259b(List<? extends AbstractC36539v> list, HeaderCellDependencySource headerCellDependencySource, DataCellDependencySource dataCellDependencySource, Function1<? super C36532o, ? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> function1, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1546473038);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1546473038, i14, -1, "com.expediagroup.egds.components.core.composables.table.EGDSTableDataRow (EGDSTable.kt:179)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2044s c2044s = C2044s.f10280a;
        C0435f.m1278c(list, headerCellDependencySource, dataCellDependencySource, interfaceC3048aMo12172C, 584);
        interfaceC3048aMo12172C.mo12271u(2016888492);
        if (CollectionsKt.firstOrNull(list) instanceof EGDSTableDataItem) {
            Object objV0 = CollectionsKt.m123361v0(list);
            Intrinsics.m123813h(objV0, "null cannot be cast to non-null type com.expediagroup.egds.components.core.model.table.EGDSTableDataItem");
            EGDSTableDataItem eGDSTableDataItem = (EGDSTableDataItem) objV0;
            if (eGDSTableDataItem.getSourceReference().m109157e().getValue().booleanValue()) {
                C0433d c0433d = C0433d.f2090a;
                long jM1253b = c0433d.m1253b(interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12271u(2016896473);
                if (dataCellDependencySource.getAttributes().getRowStyle().getRowBackground() == EGDSTableAttributes.b.f140094e && dataCellDependencySource.getRowIndex() % 2 == 0) {
                    jM1253b = c0433d.m1254c(interfaceC3048aMo12172C, 6);
                }
                interfaceC3048aMo12172C.mo12262r();
                if (function1 != null) {
                    m1261d(!dataCellDependencySource.getLastRow() ? dataCellDependencySource.getAttributes().getBorderStyle().getCellBorder() : null, jM1253b, C76975c.m241308e(430671005, true, new f(function1, eGDSTableDataItem), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 384, 0);
                }
            }
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(list, headerCellDependencySource, dataCellDependencySource, function1, i14));
        }
    }

    /* renamed from: c */
    public static final void m1260c(TableDependencySource tableDependencySource, List<C36532o> list, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(851608339);
        if (C3049b.m12463J()) {
            C3049b.m12472S(851608339, i14, -1, "com.expediagroup.egds.components.core.composables.table.FooterContent (EGDSTable.kt:141)");
        }
        tableDependencySource.m109169b();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(tableDependencySource, list, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1261d(jd3.CellBorder r21, long r22, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ab3.C0434e.m1261d(jd3.a, long, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final void m1262e(C36532o c36532o, TableDependencySource tableDependencySource, HeaderCellDependencySource headerCellDependencySource, ScrollState scrollState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1750845495);
        if (C3049b.m12463J()) {
            i16 = i15;
            C3049b.m12472S(1750845495, i16, -1, "com.expediagroup.egds.components.core.composables.table.TableRow (EGDSTable.kt:121)");
        } else {
            i16 = i15;
        }
        m1259b(c36532o.m109155c(), headerCellDependencySource, new DataCellDependencySource(0, tableDependencySource.getAttributes(), false, headerCellDependencySource.getStickyTableMetaData(), scrollState, i14), null, interfaceC3048aMo12172C, 3656);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(c36532o, tableDependencySource, headerCellDependencySource, scrollState, i14, i16));
        }
    }

    /* renamed from: k */
    public static final void m1268k(InterfaceC2252x interfaceC2252x, List<C36532o> list, HeaderCellDependencySource headerCellDependencySource, TableDependencySource tableDependencySource, C36522e c36522e, ScrollState scrollState) {
        interfaceC2252x.mo7967j(list.size(), null, new k(list), C76975c.m241306c(-1091073711, true, new l(list, headerCellDependencySource, list, tableDependencySource, c36522e, scrollState)));
    }

    /* renamed from: l */
    public static final Pair<EnumC78664a, List<C36532o>> m1269l(List<C36532o> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C36532o) obj).m109156d().getValue() == EnumC78664a.On) {
                arrayList.add(obj);
            }
        }
        return new Pair<>(!arrayList.isEmpty() ? arrayList.size() == list.size() ? EnumC78664a.On : EnumC78664a.Indeterminate : EnumC78664a.Off, arrayList);
    }

    /* renamed from: m */
    public static final Modifier m1270m(TableDependencySource tableDependencySource, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(312509820);
        if (C3049b.m12463J()) {
            C3049b.m12472S(312509820, i14, -1, "com.expediagroup.egds.components.core.composables.table.modifierForFooter (EGDSTable.kt:111)");
        }
        tableDependencySource.m109169b();
        Modifier.Companion companion = Modifier.INSTANCE;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return companion;
    }

    /* renamed from: n */
    public static final Modifier m1271n(TableDependencySource tableDependencySource, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(593902805);
        if (C3049b.m12463J()) {
            C3049b.m12472S(593902805, i14, -1, "com.expediagroup.egds.components.core.composables.table.modifierForFooterAbsent (EGDSTable.kt:104)");
        }
        tableDependencySource.m109169b();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifier;
    }

    /* renamed from: o */
    public static final Modifier m1272o(EGDSTableAttributes.e eVar, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-272998117);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-272998117, i14, -1, "com.expediagroup.egds.components.core.composables.table.tableBorder (EGDSTable.kt:244)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        long jM1252a = C0433d.f2090a.m1252a(interfaceC3048a, 6);
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        Modifier modifierM1310j = C0438i.m1310j(companion, eVar, jM1252a, c18518c.m48430o6(interfaceC3048a, i15), c18518c.m48414m6(interfaceC3048a, i15));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM1310j;
    }
}
