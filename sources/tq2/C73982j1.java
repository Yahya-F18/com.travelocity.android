package tq2;

import ab3.C0432c;
import ab3.C0434e;
import android.annotation.SuppressLint;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import gm2.ProductGalleryFullSheetData;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import jd3.C36522e;
import jd3.CellBorder;
import jd3.CellTemplate;
import jd3.EGDSTableAttributes;
import jd3.EGDSTableBorderStyle;
import jd3.EGDSTableCellAttributes;
import jd3.EGDSTableCellStyle;
import jd3.EGDSTableDataItem;
import jd3.EGDSTableRowStyle;
import jd3.TableDependencySource;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md0.PropertySearchCriteriaInput;
import md0.TripItemsToCompareInput;
import md0.vr0;
import p396l2.C42759h;
import p420m0.C45725d;
import p497oy.ShoppingProductCardSheet;
import p607t1.C71327f;
import p658v0.C76975c;
import p699wb.ShoppingCompareTableQuery;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq2.CompareDataSource;
import wq2.C80252e;
import yq2.AbstractC85949c;
import yq2.C85950d;

/* compiled from: ShoppingCompareTable.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0088\u0001\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2!\b\u0002\u0010\u0015\u001a\u001b\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0010¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aL\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182!\b\u0002\u0010\u0015\u001a\u001b\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0010¢\u0006\u0002\b\u0014H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aB\u0010!\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022!\b\u0002\u0010\u0015\u001a\u001b\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0010¢\u0006\u0002\b\u00142\u0006\u0010 \u001a\u00020\u001fH\u0003¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010%\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b%\u0010&\u001a@\u00100\u001a\u00020/2\u0006\u0010'\u001a\u00020\u001f2'\u0010.\u001a#\u0012\u0013\u0012\u00110)¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130-0(H\u0003¢\u0006\u0004\b0\u00101\u001a%\u00103\u001a\u00020\u001f*\u0002022\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b3\u00104¨\u00065"}, m122960d2 = {"", "compareCount", "Lyq2/d;", "compareTableViewModel", "", "isTabletMode", "refreshQuery", "Lmd0/w23;", "searchCriteriaInput", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "propertyIds", "Lmd0/kr3;", "tripItems", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/k;", "", "", "Lkotlin/ExtensionFunctionType;", "carouselOverlay", "p", "(ILyq2/d;ZZLmd0/w23;Landroidx/compose/ui/Modifier;Ljava/util/List;Lmd0/kr3;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "Lm0/d;", "widthSizeClass", "r", "(Lyq2/d;Landroidx/compose/ui/Modifier;Lm0/d;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "numProperties", "n", "(ILandroidx/compose/runtime/a;I)V", "Ll2/h;", "cellWidth", "h", "(Lyq2/d;Lkotlin/jvm/functions/Function4;FLandroidx/compose/runtime/a;II)V", "Lyq2/c;", "uiAction", "j", "(Lyq2/d;Lyq2/c;Landroidx/compose/runtime/a;I)V", "dpCellWidth", "Lkotlin/Function1;", "Ljd3/j;", "Lkotlin/ParameterName;", "name", "dataItem", "Lkotlin/Function0;", "getLodgingPropertyCell", "Ljd3/c;", "w", "(FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ljd3/c;", "Landroidx/compose/foundation/layout/n;", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/foundation/layout/n;Lm0/d;Lyq2/d;Landroidx/compose/runtime/a;I)F", "shopping-compare_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tq2.j1 */
/* loaded from: classes2.dex */
public final class C73982j1 {

    /* compiled from: ShoppingCompareTable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tq2.j1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<CompareDataSource> f298884d;

        /* renamed from: e */
        public final /* synthetic */ ArrayList<CellTemplate> f298885e;

        public a(List<CompareDataSource> list, ArrayList<CellTemplate> arrayList) {
            this.f298884d = list;
            this.f298885e = arrayList;
        }

        /* renamed from: a */
        public final void m233223a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(476634832, i14, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableContent.<anonymous>.<anonymous> (ShoppingCompareTable.kt:227)");
            }
            List<CompareDataSource> list = this.f298884d;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((CompareDataSource) it.next()).getSource());
            }
            C0434e.m1258a(arrayList, new TableDependencySource(new EGDSTableAttributes(new EGDSTableBorderStyle(EGDSTableAttributes.e.f140108e, EGDSTableAttributes.a.f140089f, new CellBorder(C18518c.f60317a.m48414m6(interfaceC3048a, C18518c.f60318b), C18516a.f60310a.m47783no(interfaceC3048a, C18516a.f60311b), null)), this.f298885e, new EGDSTableRowStyle(EGDSTableAttributes.b.f140093d), false), null, null, null, new C36522e(0.0f, 1.0f, EGDSTableAttributes.d.f140102d), 14, null), null, null, null, interfaceC3048a, TableDependencySource.f140146c << 3, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233223a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingCompareTable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tq2.j1$b */
    public static final class b implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C45725d f298886d;

        /* renamed from: e */
        public final /* synthetic */ C85950d f298887e;

        /* renamed from: f */
        public final /* synthetic */ Function4<InterfaceC2021k, Object, InterfaceC3048a, Integer, Unit> f298888f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(C45725d c45725d, C85950d c85950d, Function4<? super InterfaceC2021k, Object, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
            this.f298886d = c45725d;
            this.f298887e = c85950d;
            this.f298888f = function4;
        }

        /* renamed from: a */
        public final void m233224a(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1085451326, i14, -1, "com.eg.shareduicomponents.shoppingcompare.m1.ShoppingCompareTableContent.<anonymous>.<anonymous>.<anonymous> (ShoppingCompareTable.kt:146)");
            }
            C73982j1.m233207h(this.f298887e, this.f298888f, C73982j1.m233221v(BoxWithConstraints, this.f298886d, this.f298887e, interfaceC3048a, i14 & 14), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m233224a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m233207h(final C85950d c85950d, Function4<? super InterfaceC2021k, Object, ? super InterfaceC3048a, ? super Integer, Unit> function4, final float f14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1325911158);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(c85950d) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function4) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                function4 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1325911158, i16, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableContent (ShoppingCompareTable.kt:190)");
            }
            ArrayList arrayList = new ArrayList();
            List<CompareDataSource> listM245758a = c85950d.m269875C3().m245758a();
            List<CompareDataSource> list = listM245758a;
            Iterable<IndexedValue> iterableA1 = CollectionsKt.m123297A1(list);
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(iterableA1, 10)), 16));
            for (IndexedValue indexedValue : iterableA1) {
                linkedHashMap.put(Integer.valueOf(indexedValue.m123384c()), ((CompareDataSource) indexedValue.m123385d()).getTheme());
            }
            C74002q0 c74002q0 = new C74002q0(linkedHashMap, c85950d);
            interfaceC3048aMo12172C.mo12271u(2105932073);
            for (CompareDataSource compareDataSource : list) {
                arrayList.add(m233222w(f14, c74002q0.m233364u1(f14, function4), interfaceC3048aMo12172C, (i16 >> 6) & 14));
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7561E = C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(BorderKt.m6645g(C3080h.m12843a(C1998d1.m7348k(modifierM7561E, c18518c.m48120B5(interfaceC3048aMo12172C, i18)), C2329e.m8720d(c18518c.m48377i1(interfaceC3048aMo12172C, i18))), c18518c.m48414m6(interfaceC3048aMo12172C, i18), C18516a.f60310a.m47783no(interfaceC3048aMo12172C, C18516a.f60311b), C2329e.m8720d(c18518c.m48377i1(interfaceC3048aMo12172C, i18))), "Compare Property Content");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
            C53482q.m167586b(new C53504v1[0], C76975c.m241308e(476634832, true, new a(listM245758a, arrayList), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Function4<? super InterfaceC2021k, Object, ? super InterfaceC3048a, ? super Integer, Unit> function42 = function4;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tq2.e1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73982j1.m233208i(c85950d, function42, f14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m233208i(C85950d c85950d, Function4 function4, float f14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233207h(c85950d, function4, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m233209j(final C85950d c85950d, final AbstractC85949c abstractC85949c, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-275465863);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c85950d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC85949c) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-275465863, i15, -1, "com.eg.shareduicomponents.shoppingcompare.m1.CompareTableOverlay (ShoppingCompareTable.kt:263)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(1757390112);
            C20475j c20475j = new C20475j();
            int i16 = C20475j.f70343e;
            c20475j.m59707d(interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12262r();
            if (abstractC85949c instanceof AbstractC85949c.ViewDisclaimerAction) {
                interfaceC3048aMo12172C.mo12271u(-1355361776);
                AbstractC85949c.ViewDisclaimerAction viewDisclaimerAction = (AbstractC85949c.ViewDisclaimerAction) abstractC85949c;
                String title = viewDisclaimerAction.getData().getTitle();
                List<ShoppingCompareTableQuery.Body> listM245788b = viewDisclaimerAction.getData().m245788b();
                interfaceC3048aMo12172C.mo12271u(1757401014);
                boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(c85950d);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: tq2.f1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C73982j1.m233210k(abstractC85949c, c85950d, tracking);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C80252e.m253610d(null, c20475j, title, listM245788b, (Function0) objMo12199O, interfaceC3048a2, i16 << 3, 1);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                if (abstractC85949c instanceof AbstractC85949c.ViewImageGallery) {
                    interfaceC3048a2.mo12271u(-1354588574);
                    ProductGalleryFullSheetData data = ((AbstractC85949c.ViewImageGallery) abstractC85949c).getData();
                    interfaceC3048a2.mo12271u(1757422887);
                    boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(c85950d);
                    Object objMo12199O2 = interfaceC3048a2.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: tq2.g1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C73982j1.m233211l(c85950d);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a2.mo12262r();
                    C73958b1.m233197c(null, data, (Function0) objMo12199O2, interfaceC3048a2, ProductGalleryFullSheetData.f113614c << 3, 1);
                    interfaceC3048a2 = interfaceC3048a2;
                    interfaceC3048a2.mo12262r();
                } else {
                    if (!(abstractC85949c instanceof AbstractC85949c.a)) {
                        interfaceC3048a2.mo12271u(1757392058);
                        interfaceC3048a2.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048a2.mo12271u(-1354279566);
                    interfaceC3048a2.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tq2.h1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73982j1.m233212m(c85950d, abstractC85949c, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m233210k(AbstractC85949c abstractC85949c, C85950d c85950d, InterfaceC74590v interfaceC74590v) {
        ShoppingProductCardSheet.CloseAnalytics analytics = ((AbstractC85949c.ViewDisclaimerAction) abstractC85949c).getData().getAnalytics();
        if (analytics != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, analytics.getReferrerId(), analytics.getLinkName(), vr0.f205000g.toString(), null, 8, null);
        }
        c85950d.m269891S3(AbstractC85949c.a.f354450a);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m233211l(C85950d c85950d) {
        c85950d.m269891S3(AbstractC85949c.a.f354450a);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m233212m(C85950d c85950d, AbstractC85949c abstractC85949c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233209j(c85950d, abstractC85949c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m233213n(final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-462543148);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-462543148, i16, -1, "com.eg.shareduicomponents.shoppingcompare.m1.ContentLoading (ShoppingCompareTable.kt:173)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), "Compare Property Content Loading");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
            C74000p1.m233238n(i14, 0, interfaceC3048aMo12172C, i16 & 14, 2);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tq2.i1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73982j1.m233214o(i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m233214o(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233213n(i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0117  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m233215p(final int r27, @org.jetbrains.annotations.NotNull final yq2.C85950d r28, boolean r29, boolean r30, final md0.PropertySearchCriteriaInput r31, androidx.compose.p019ui.Modifier r32, java.util.List<java.lang.String> r33, md0.TripItemsToCompareInput r34, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.layout.InterfaceC2021k, java.lang.Object, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tq2.C73982j1.m233215p(int, yq2.d, boolean, boolean, md0.w23, androidx.compose.ui.Modifier, java.util.List, md0.kr3, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m233216q(int i14, C85950d c85950d, boolean z14, boolean z15, PropertySearchCriteriaInput propertySearchCriteriaInput, Modifier modifier, List list, TripItemsToCompareInput tripItemsToCompareInput, Function4 function4, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m233215p(i14, c85950d, z14, z15, propertySearchCriteriaInput, modifier, list, tripItemsToCompareInput, function4, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014d  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m233217r(@org.jetbrains.annotations.NotNull final yq2.C85950d r22, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r23, final p420m0.C45725d r24, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.layout.InterfaceC2021k, java.lang.Object, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 763
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tq2.C73982j1.m233217r(yq2.d, androidx.compose.ui.Modifier, m0.d, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m233218s(C85950d c85950d, Modifier modifier, C45725d c45725d, Function4 function4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233217r(c85950d, modifier, c45725d, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @SuppressLint({"UnusedBoxWithConstraintsScope"})
    /* renamed from: v */
    public static final float m233221v(InterfaceC2030n interfaceC2030n, C45725d c45725d, C85950d c85950d, InterfaceC3048a interfaceC3048a, int i14) {
        float f14;
        float fM223050a;
        interfaceC3048a.mo12271u(1170023219);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1170023219, i14, -1, "com.eg.shareduicomponents.shoppingcompare.m1.calculateColumnWidth (ShoppingCompareTable.kt:325)");
        }
        if (c85950d.m269877E3()) {
            float fM134762p = C42759h.m134762p(256);
            float fM134762p2 = C42759h.m134762p(352);
            C45725d.Companion companion = C45725d.INSTANCE;
            if (c45725d == null ? false : C45725d.m144061t(c45725d.getValue(), companion.m144069d())) {
                f14 = 1.5f;
            } else {
                f14 = c45725d != null ? C45725d.m144061t(c45725d.getValue(), companion.m144072g()) : false ? 2.5f : 3.5f;
            }
            float fM134769v = ((C42759h) C41123b.m123983u(C42759h.m134760k(C42759h.m134762p(interfaceC2030n.mo7530f() / f14)), C42759h.m134760k(fM134762p), C42759h.m134760k(fM134762p2))).m134769v();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM134769v;
        }
        if (c45725d == null ? false : C45725d.m144061t(c45725d.getValue(), C45725d.INSTANCE.m144071f())) {
            interfaceC3048a.mo12271u(-558237898);
            fM223050a = C71327f.m223050a(C18515R.dimen.sizing__76x, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-558159530);
            fM223050a = C71327f.m223050a(C18515R.dimen.sizing__48x, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM223050a;
    }

    /* renamed from: w */
    public static final CellTemplate m233222w(float f14, Function1<? super EGDSTableDataItem, ? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> function1, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1634093851);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1634093851, i14, -1, "com.eg.shareduicomponents.shoppingcompare.m1.getTableCellTemplate (ShoppingCompareTable.kt:303)");
        }
        CellTemplate cellTemplateM1250h = C0432c.f2072a.m1250h(function1, new EGDSTableCellAttributes(new EGDSTableCellStyle(InterfaceC3070c.INSTANCE.m12805h(), 0.0f, C42759h.m134760k(f14), 2, null), null, 2, null), interfaceC3048a, ((i14 >> 3) & 14) | (EGDSTableCellAttributes.f140115c << 3) | (C0432c.f2073b << 6));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return cellTemplateM1250h;
    }
}
