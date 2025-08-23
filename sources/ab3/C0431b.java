package ab3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jd3.C36533p;
import jd3.C36537t;
import jd3.CellTemplate;
import jd3.DataCellDependencySource;
import jd3.EGDSTableAttributes;
import jd3.EGDSTableBorderStyle;
import jd3.EGDSTableCellAttributes;
import jd3.EGDSTableCellStyle;
import jd3.EGDSTableDataItem;
import jd3.EGDSTableHeaderItem;
import jd3.HeaderCellDependencySource;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;

/* compiled from: EGDSCellContentHelper.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a9\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ljd3/l;", "headerItem", "Ljd3/c;", "cellTemplate", "Ljd3/r;", "dependencySource", "Ljd3/g;", "borderStyle", "", "lastColumn", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Ljd3/l;Ljd3/c;Ljd3/r;Ljd3/g;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Ljd3/j;", "dataItem", "Ljd3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljd3/j;Ljd3/c;Ljd3/d;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Ljd3/f$c;", ShareLogConstants.SORT_TYPE, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ljd3/f$c;Ljd3/r;Ljd3/l;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ab3.b */
/* loaded from: classes7.dex */
public final class C0431b {

    /* compiled from: EGDSCellContentHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.b$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTableDataItem f2058d;

        /* renamed from: e */
        public final /* synthetic */ CellTemplate f2059e;

        /* renamed from: f */
        public final /* synthetic */ DataCellDependencySource f2060f;

        /* renamed from: g */
        public final /* synthetic */ boolean f2061g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f2062h;

        /* renamed from: i */
        public final /* synthetic */ int f2063i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EGDSTableDataItem eGDSTableDataItem, CellTemplate cellTemplate, DataCellDependencySource dataCellDependencySource, boolean z14, Modifier modifier, int i14) {
            super(2);
            this.f2058d = eGDSTableDataItem;
            this.f2059e = cellTemplate;
            this.f2060f = dataCellDependencySource;
            this.f2061g = z14;
            this.f2062h = modifier;
            this.f2063i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0431b.m1240a(this.f2058d, this.f2059e, this.f2060f, this.f2061g, this.f2062h, interfaceC3048a, C53512x1.m167679a(this.f2063i | 1));
        }
    }

    /* compiled from: EGDSCellContentHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.b$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTableHeaderItem f2064d;

        /* renamed from: e */
        public final /* synthetic */ CellTemplate f2065e;

        /* renamed from: f */
        public final /* synthetic */ HeaderCellDependencySource f2066f;

        /* renamed from: g */
        public final /* synthetic */ EGDSTableBorderStyle f2067g;

        /* renamed from: h */
        public final /* synthetic */ boolean f2068h;

        /* renamed from: i */
        public final /* synthetic */ Modifier f2069i;

        /* renamed from: j */
        public final /* synthetic */ int f2070j;

        /* renamed from: k */
        public final /* synthetic */ int f2071k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(EGDSTableHeaderItem eGDSTableHeaderItem, CellTemplate cellTemplate, HeaderCellDependencySource headerCellDependencySource, EGDSTableBorderStyle eGDSTableBorderStyle, boolean z14, Modifier modifier, int i14, int i15) {
            super(2);
            this.f2064d = eGDSTableHeaderItem;
            this.f2065e = cellTemplate;
            this.f2066f = headerCellDependencySource;
            this.f2067g = eGDSTableBorderStyle;
            this.f2068h = z14;
            this.f2069i = modifier;
            this.f2070j = i14;
            this.f2071k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0431b.m1241b(this.f2064d, this.f2065e, this.f2066f, this.f2067g, this.f2068h, this.f2069i, interfaceC3048a, C53512x1.m167679a(this.f2070j | 1), this.f2071k);
        }
    }

    /* renamed from: a */
    public static final void m1240a(@NotNull EGDSTableDataItem dataItem, CellTemplate cellTemplate, @NotNull DataCellDependencySource dependencySource, boolean z14, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3070c interfaceC3070cM12802e;
        Function1<EGDSTableDataItem, Function2<InterfaceC3048a, Integer, Unit>> function1M109118b;
        EGDSTableCellAttributes cellAttributes;
        EGDSTableCellStyle cellStyle;
        Intrinsics.checkNotNullParameter(dataItem, "dataItem");
        Intrinsics.checkNotNullParameter(dependencySource, "dependencySource");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1059892087);
        if (C3049b.m12463J()) {
            i15 = i14;
            C3049b.m12472S(1059892087, i15, -1, "com.expediagroup.egds.components.core.composables.table.DataCellContentBox (EGDSCellContentHelper.kt:74)");
        } else {
            i15 = i14;
        }
        Function2<InterfaceC3048a, Integer, Unit> function2Invoke = null;
        Modifier modifierM15206a = C3519q2.m15206a(C0438i.m1313m(C2043r1.m7569d(modifier, 0.0f, 1, null), dependencySource.getAttributes().getBorderStyle().getCellBorderType(), dependencySource.getAttributes().getBorderStyle().getCellBorder(), z14, dependencySource.getLastRow(), dataItem.getSourceReference().m109157e().getValue().booleanValue()), C36533p.f140138a.m109158a(dataItem.getTitle() + dataItem.getValue()));
        if (cellTemplate == null || (cellAttributes = cellTemplate.getCellAttributes()) == null || (cellStyle = cellAttributes.getCellStyle()) == null || (interfaceC3070cM12802e = cellStyle.getAlignment()) == null) {
            interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
        }
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2024l c2024l = C2024l.f10204a;
        if (cellTemplate != null && (function1M109118b = cellTemplate.m109118b()) != null) {
            function2Invoke = function1M109118b.invoke(dataItem);
        }
        interfaceC3048aMo12172C.mo12271u(66100011);
        if (function2Invoke != null) {
            function2Invoke.invoke(interfaceC3048aMo12172C, 0);
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(dataItem, cellTemplate, dependencySource, z14, modifier, i15));
        }
    }

    /* renamed from: b */
    public static final void m1241b(@NotNull EGDSTableHeaderItem headerItem, CellTemplate cellTemplate, @NotNull HeaderCellDependencySource dependencySource, @NotNull EGDSTableBorderStyle borderStyle, boolean z14, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC3070c interfaceC3070cM12802e;
        Function3<EGDSTableHeaderItem, C36537t, Function1<? super EnumC78664a, Unit>, Function2<InterfaceC3048a, Integer, Unit>> function3M109119c;
        EGDSTableCellAttributes cellAttributes;
        EGDSTableCellStyle cellStyle;
        Intrinsics.checkNotNullParameter(headerItem, "headerItem");
        Intrinsics.checkNotNullParameter(dependencySource, "dependencySource");
        Intrinsics.checkNotNullParameter(borderStyle, "borderStyle");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(852328508);
        boolean z15 = (i15 & 16) != 0 ? false : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(852328508, i14, -1, "com.expediagroup.egds.components.core.composables.table.HeaderContentBox (EGDSCellContentHelper.kt:30)");
        }
        dependencySource.m109161c();
        C36537t c36537t = new C36537t(true, dependencySource.m109159a(), false, null, 12, null);
        dependencySource.m109161c();
        c36537t.m109167e(EGDSTableAttributes.c.f140097d);
        c36537t.m109166d(false);
        Function2<InterfaceC3048a, Integer, Unit> function2Invoke = null;
        Modifier modifierM1315o = C0438i.m1315o(C2043r1.m7569d(C3519q2.m15206a(m1242c(modifier, c36537t.getSortTypeForHeader(), dependencySource, headerItem, interfaceC3048aMo12172C, ((i14 << 9) & 7168) | ((i14 >> 15) & 14) | 512), C36533p.f140138a.m109158a(headerItem.getTitle())), 0.0f, 1, null), borderStyle.getCellBorderType(), borderStyle.getCellBorder(), z15, false, false, 24, null);
        if (cellTemplate == null || (cellAttributes = cellTemplate.getCellAttributes()) == null || (cellStyle = cellAttributes.getCellStyle()) == null || (interfaceC3070cM12802e = cellStyle.getAlignment()) == null) {
            interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
        }
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM1315o);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2024l c2024l = C2024l.f10204a;
        if (cellTemplate != null && (function3M109119c = cellTemplate.m109119c()) != null) {
            function2Invoke = function3M109119c.invoke(headerItem, c36537t, dependencySource.m109160b());
        }
        interfaceC3048aMo12172C.mo12271u(1923856652);
        if (function2Invoke != null) {
            function2Invoke.invoke(interfaceC3048aMo12172C, 0);
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(headerItem, cellTemplate, dependencySource, borderStyle, z15, modifier, i14, i15));
        }
    }

    /* renamed from: c */
    public static final Modifier m1242c(Modifier modifier, EGDSTableAttributes.c cVar, HeaderCellDependencySource headerCellDependencySource, EGDSTableHeaderItem eGDSTableHeaderItem, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(2085148276);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2085148276, i14, -1, "com.expediagroup.egds.components.core.composables.table.headerClickModifier (EGDSCellContentHelper.kt:102)");
        }
        headerCellDependencySource.m109161c();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifier;
    }
}
