package bq2;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.selection.C2319a;
import androidx.compose.material.C2799q3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3322k1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3328m1;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bq2.C6877e;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42759h;
import p658v0.C76975c;
import xv3.InterfaceC84103o0;

/* compiled from: CustomScrollableTabRow.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\u001ax\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072)\b\u0002\u0010\u0010\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0088\u0001\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072)\b\u0002\u0010\u0010\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0019\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0019\u0010\u001a\"\u0014\u0010\u001d\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\"\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%²\u0006\f\u0010#\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010$\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, m122960d2 = {"", "selectedTabIndex", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "contentColor", "Ll2/h;", "edgePadding", "Lkotlin/Function1;", "", "Lbq2/j;", "Lkotlin/ParameterName;", "name", "tabPositions", "", "indicator", "Lkotlin/Function0;", "tabs", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", TabsElement.JSON_PROPERTY_DIVIDER, "e", "(ILandroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "currentTabPosition", "i", "(Landroidx/compose/ui/Modifier;Lbq2/j;)Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "ScrollableTabRowMinimumTabWidth", "Lv/i;", "", "b", "Lv/i;", "ScrollableTabRowScrollSpec", "currentTabWidth", "indicatorOffset", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bq2.e */
/* loaded from: classes2.dex */
public final class C6877e {

    /* renamed from: a */
    public static final float f35895a = C42759h.m134762p(90);

    /* renamed from: b */
    @NotNull
    public static final InterfaceC76910i<Float> f35896b = C76914j.m240974n(Constants.SWIPE_THRESHOLD_VELOCITY, 0, C76927m0.m241042d(), 2, null);

    /* compiled from: CustomScrollableTabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bq2.e$a */
    public static final class a implements Function3<List<? extends CustomTabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f35897d;

        public a(int i14) {
            this.f35897d = i14;
        }

        /* renamed from: a */
        public final void m29574a(List<CustomTabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1645409170, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.CustomScrollableTabRow.<anonymous> (CustomScrollableTabRow.kt:49)");
            }
            C2799q3.f15321a.m11122b(C6877e.m29573i(Modifier.INSTANCE, tabPositions.get(this.f35897d)), 0.0f, 0L, interfaceC3048a, C2799q3.f15325e << 9, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CustomTabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m29574a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CustomScrollableTabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bq2.e$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f35898d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f35899e;

        /* renamed from: f */
        public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f35900f;

        /* renamed from: g */
        public final /* synthetic */ int f35901g;

        /* compiled from: CustomScrollableTabRow.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: bq2.e$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f35902d;

            /* renamed from: e */
            public final /* synthetic */ List<CustomTabPosition> f35903e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<CustomTabPosition> list) {
                this.f35902d = function3;
                this.f35903e = list;
            }

            /* renamed from: a */
            public final void m29580a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1164119820, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.CustomScrollableTabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CustomScrollableTabRow.kt:102)");
                }
                this.f35902d.invoke(this.f35903e, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m29580a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14) {
            this.f35898d = f14;
            this.f35899e = function2;
            this.f35900f = function3;
            this.f35901g = i14;
        }

        /* renamed from: i */
        public static final InterfaceC3324l0 m29577i(float f14, Function2 function2, final C6884l c6884l, final int i14, final Function3 function3, final InterfaceC3328m1 SubcomposeLayout, final C42753b c42753b) {
            Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
            int iMo6757S0 = SubcomposeLayout.mo6757S0(C6877e.f35895a);
            final int iMo6757S02 = SubcomposeLayout.mo6757S0(f14);
            long jM134719d = C42753b.m134719d(c42753b.getValue(), iMo6757S0, 0, 0, 0, 14, null);
            List<InterfaceC3318j0> listMo13950C0 = SubcomposeLayout.mo13950C0(EnumC6883k.f35941d, function2);
            final ArrayList<AbstractC3298c1> arrayList = new ArrayList(C41064g.m123540y(listMo13950C0, 10));
            Iterator<T> it = listMo13950C0.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC3318j0) it.next()).mo14089Y0(jM134719d));
            }
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.f160326d = iMo6757S02 * 2;
            final Ref.IntRef intRef2 = new Ref.IntRef();
            for (AbstractC3298c1 abstractC3298c1 : arrayList) {
                intRef.f160326d += abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                intRef2.f160326d = Math.max(intRef2.f160326d, abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
            }
            return InterfaceC3327m0.m14130T0(SubcomposeLayout, intRef.f160326d, intRef2.f160326d, null, new Function1() { // from class: bq2.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6877e.b.m29578k(iMo6757S02, arrayList, SubcomposeLayout, c6884l, i14, c42753b, intRef, intRef2, function3, (AbstractC3298c1.a) obj);
                }
            }, 4, null);
        }

        /* renamed from: k */
        public static final Unit m29578k(int i14, List list, InterfaceC3328m1 interfaceC3328m1, C6884l c6884l, int i15, C42753b c42753b, Ref.IntRef intRef, Ref.IntRef intRef2, Function3 function3, AbstractC3298c1.a aVar) {
            AbstractC3298c1.a layout = aVar;
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            int i16 = i14;
            while (it.hasNext()) {
                AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) it.next();
                AbstractC3298c1.a.m14006m(layout, abstractC3298c1, i16, 0, 0.0f, 4, null);
                arrayList.add(new CustomTabPosition(interfaceC3328m1.mo6764w(i16), interfaceC3328m1.mo6764w(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()), null));
                i16 += abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                layout = aVar;
            }
            for (InterfaceC3318j0 interfaceC3318j0 : interfaceC3328m1.mo13950C0(EnumC6883k.f35942e, C6873a.f35866a.m29557a())) {
                long value = c42753b.getValue();
                int i17 = intRef.f160326d;
                AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.m134719d(value, i17, i17, 0, 0, 8, null));
                AbstractC3298c1.a.m14006m(aVar, abstractC3298c1Mo14089Y0, 0, intRef2.f160326d - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), 0.0f, 4, null);
            }
            Iterator<T> it4 = interfaceC3328m1.mo13950C0(EnumC6883k.f35943f, C76975c.m241306c(-1164119820, true, new a(function3, arrayList))).iterator();
            while (it4.hasNext()) {
                AbstractC3298c1.a.m14006m(aVar, ((InterfaceC3318j0) it4.next()).mo14089Y0(C42753b.INSTANCE.m134736c(intRef.f160326d, intRef2.f160326d)), 0, 0, 0.0f, 4, null);
            }
            c6884l.m29597c(interfaceC3328m1, i14, arrayList, i15);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m29579h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1484597125, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.CustomScrollableTabRow.<anonymous> (CustomScrollableTabRow.kt:60)");
            }
            ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048a, 0, 1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                interfaceC3048a.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048a.mo12271u(-1119033671);
            boolean zMo12268t = interfaceC3048a.mo12268t(scrollStateM6664c) | interfaceC3048a.mo12268t(coroutineScope);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C6884l(scrollStateM6664c, coroutineScope);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            final C6884l c6884l = (C6884l) objMo12199O2;
            interfaceC3048a.mo12262r();
            Modifier modifierM12844b = C3080h.m12844b(C2319a.m8685a(ScrollKt.m6663b(C2043r1.m7563G(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12805h(), false, 2, null), scrollStateM6664c, false, null, false, 14, null)));
            interfaceC3048a.mo12271u(-1119019672);
            boolean zMo12277w = interfaceC3048a.mo12277w(this.f35898d) | interfaceC3048a.mo12268t(this.f35899e) | interfaceC3048a.mo12268t(this.f35900f) | interfaceC3048a.mo12203Q(c6884l) | interfaceC3048a.mo12283y(this.f35901g);
            final float f14 = this.f35898d;
            final Function2<InterfaceC3048a, Integer, Unit> function2 = this.f35899e;
            final int i15 = this.f35901g;
            final Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> function3 = this.f35900f;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12277w || objMo12199O3 == companion.m12453a()) {
                Object obj = new Function2() { // from class: bq2.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return C6877e.b.m29577i(f14, function2, c6884l, i15, function3, (InterfaceC3328m1) obj2, (C42753b) obj3);
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O3 = obj;
            }
            interfaceC3048a.mo12262r();
            C3322k1.m14099a(modifierM12844b, (Function2) objMo12199O3, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m29579h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CustomScrollableTabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bq2.e$c */
    public static final class c implements Function3<List<? extends CustomTabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f35904d;

        public c(int i14) {
            this.f35904d = i14;
        }

        /* renamed from: a */
        public final void m29581a(List<CustomTabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(278389770, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.CustomTabRow.<anonymous> (CustomScrollableTabRow.kt:125)");
            }
            C2799q3.f15321a.m11122b(C6877e.m29573i(Modifier.INSTANCE, tabPositions.get(this.f35904d)), 0.0f, 0L, interfaceC3048a, C2799q3.f15325e << 9, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CustomTabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m29581a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CustomScrollableTabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bq2.e$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f35905d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f35906e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f35907f;

        /* renamed from: g */
        public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f35908g;

        /* compiled from: CustomScrollableTabRow.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: bq2.e$d$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f35909d;

            /* renamed from: e */
            public final /* synthetic */ List<CustomTabPosition> f35910e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<CustomTabPosition> list) {
                this.f35909d = function3;
                this.f35910e = list;
            }

            /* renamed from: a */
            public final void m29587a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1726044779, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.CustomTabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CustomScrollableTabRow.kt:165)");
                }
                this.f35909d.invoke(this.f35910e, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m29587a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f35905d = f14;
            this.f35906e = function2;
            this.f35907f = function22;
            this.f35908g = function3;
        }

        /* renamed from: i */
        public static final InterfaceC3324l0 m29584i(Function2 function2, final Function2 function22, final Function3 function3, InterfaceC3328m1 interfaceC3328m1, final C42753b c42753b) {
            Object next;
            InterfaceC3328m1 SubcomposeLayout = interfaceC3328m1;
            Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
            final int iM134727l = C42753b.m134727l(c42753b.getValue());
            List<InterfaceC3318j0> listMo13950C0 = SubcomposeLayout.mo13950C0(EnumC6883k.f35941d, function2);
            int size = listMo13950C0.size();
            int i14 = iM134727l / size;
            List<InterfaceC3318j0> list = listMo13950C0;
            final ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int i15 = i14;
                arrayList.add(((InterfaceC3318j0) it.next()).mo14089Y0(C42753b.m134719d(c42753b.getValue(), i15, i15, 0, 0, 12, null)));
                i14 = i15;
            }
            final int i16 = i14;
            Iterator it4 = arrayList.iterator();
            if (it4.hasNext()) {
                next = it4.next();
                if (it4.hasNext()) {
                    int i17 = ((AbstractC3298c1) next).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                    while (true) {
                        Object next2 = it4.next();
                        int i18 = ((AbstractC3298c1) next2).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                        if (i17 < i18) {
                            next = next2;
                            i17 = i18;
                        }
                        if (!it4.hasNext()) {
                            break;
                        }
                        SubcomposeLayout = interfaceC3328m1;
                    }
                }
            } else {
                next = null;
            }
            AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) next;
            int i19 = abstractC3298c1 != null ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : 0;
            final ArrayList arrayList2 = new ArrayList(size);
            for (int i24 = 0; i24 < size; i24++) {
                arrayList2.add(new CustomTabPosition(C42759h.m134762p(SubcomposeLayout.mo6764w(i16) * i24), SubcomposeLayout.mo6764w(i16), null));
            }
            final InterfaceC3328m1 interfaceC3328m12 = SubcomposeLayout;
            final int i25 = i19;
            return InterfaceC3327m0.m14130T0(interfaceC3328m1, iM134727l, i25, null, new Function1() { // from class: bq2.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6877e.d.m29585k(arrayList, interfaceC3328m12, function22, i16, i25, c42753b, function3, arrayList2, iM134727l, (AbstractC3298c1.a) obj);
                }
            }, 4, null);
        }

        /* renamed from: k */
        public static final Unit m29585k(List list, InterfaceC3328m1 interfaceC3328m1, Function2 function2, int i14, int i15, C42753b c42753b, Function3 function3, List list2, int i16, AbstractC3298c1.a aVar) {
            AbstractC3298c1.a layout = aVar;
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            int i17 = 0;
            for (Object obj : list) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    C41063f.m123537x();
                }
                AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) obj;
                AbstractC3298c1.a.m14006m(layout, abstractC3298c1, i17 * i14, (i15 - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, 0.0f, 4, null);
                layout = aVar;
                i17 = i18;
            }
            Iterator<T> it = interfaceC3328m1.mo13950C0(EnumC6883k.f35942e, function2).iterator();
            while (it.hasNext()) {
                AbstractC3298c1 abstractC3298c1Mo14089Y0 = ((InterfaceC3318j0) it.next()).mo14089Y0(c42753b.getValue());
                AbstractC3298c1.a.m14006m(aVar, abstractC3298c1Mo14089Y0, 0, i15 - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), 0.0f, 4, null);
            }
            Iterator<T> it4 = interfaceC3328m1.mo13950C0(EnumC6883k.f35943f, C76975c.m241306c(1726044779, true, new a(function3, list2))).iterator();
            while (it4.hasNext()) {
                AbstractC3298c1.a.m14006m(aVar, ((InterfaceC3318j0) it4.next()).mo14089Y0(C42753b.INSTANCE.m134736c(i16, i15)), 0, 0, 0.0f, 4, null);
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m29586h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-895387213, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.CustomTabRow.<anonymous> (CustomScrollableTabRow.kt:139)");
            }
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), this.f35905d, 0.0f, 2, null);
            interfaceC3048a.mo12271u(871116658);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f35906e) | interfaceC3048a.mo12268t(this.f35907f) | interfaceC3048a.mo12268t(this.f35908g);
            final Function2<InterfaceC3048a, Integer, Unit> function2 = this.f35906e;
            final Function2<InterfaceC3048a, Integer, Unit> function22 = this.f35907f;
            final Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> function3 = this.f35908g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function2() { // from class: bq2.h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C6877e.d.m29584i(function2, function22, function3, (InterfaceC3328m1) obj, (C42753b) obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C3322k1.m14099a(modifierM7350m, (Function2) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m29586h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: bq2.e$e */
    public static final class e extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CustomTabPosition f35911d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(CustomTabPosition customTabPosition) {
            super(1);
            this.f35911d = customTabPosition;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("tabIndicatorOffset");
            c3523r1.m15215e(this.f35911d);
        }
    }

    /* compiled from: CustomScrollableTabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bq2.e$f */
    public static final class f implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ CustomTabPosition f35912d;

        public f(CustomTabPosition customTabPosition) {
            this.f35912d = customTabPosition;
        }

        /* renamed from: g */
        private static final float m29588g(InterfaceC53426d3<C42759h> interfaceC53426d3) {
            return interfaceC53426d3.getValue().m134769v();
        }

        /* renamed from: h */
        private static final float m29589h(InterfaceC53426d3<C42759h> interfaceC53426d3) {
            return interfaceC53426d3.getValue().m134769v();
        }

        /* renamed from: a */
        public final Modifier m29590a(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-1122263728);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1122263728, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.customTabIndicatorOffset.<anonymous> (CustomScrollableTabRow.kt:188)");
            }
            InterfaceC53426d3<C42759h> interfaceC53426d3M240889c = C76886c.m240889c(this.f35912d.getWidth(), C76914j.m240974n(Constants.SWIPE_THRESHOLD_VELOCITY, 0, C76927m0.m241042d(), 2, null), null, null, interfaceC3048a, 0, 12);
            Modifier modifierM7557A = C2043r1.m7557A(C2066z0.m7644e(C2043r1.m7563G(C2043r1.m7573h(composed, 0.0f, 1, null), InterfaceC3070c.INSTANCE.m12801d(), false, 2, null), m29589h(C76886c.m240889c(this.f35912d.getLeft(), C76914j.m240974n(Constants.SWIPE_THRESHOLD_VELOCITY, 0, C76927m0.m241042d(), 2, null), null, null, interfaceC3048a, 0, 12)), 0.0f, 2, null), m29588g(interfaceC53426d3M240889c));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM7557A;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m29590a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0113  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m29567c(final int r23, androidx.compose.p019ui.Modifier r24, long r25, long r27, float r29, kotlin.jvm.functions.Function3<? super java.util.List<bq2.CustomTabPosition>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bq2.C6877e.m29567c(int, androidx.compose.ui.Modifier, long, long, float, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m29568d(int i14, Modifier modifier, long j14, long j15, float f14, Function3 function3, Function2 function2, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m29567c(i14, modifier, j14, j15, f14, function3, function2, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010f  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m29569e(final int r25, androidx.compose.p019ui.Modifier r26, long r27, long r29, float r31, kotlin.jvm.functions.Function3<? super java.util.List<bq2.CustomTabPosition>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r32, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bq2.C6877e.m29569e(int, androidx.compose.ui.Modifier, long, long, float, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m29570f(int i14, Modifier modifier, long j14, long j15, float f14, Function3 function3, Function2 function2, Function2 function22, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m29569e(i14, modifier, j14, j15, f14, function3, function2, function22, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: i */
    public static final Modifier m29573i(@NotNull Modifier modifier, @NotNull CustomTabPosition currentTabPosition) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(currentTabPosition, "currentTabPosition");
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new e(currentTabPosition) : C3513p1.m15202a(), new f(currentTabPosition));
    }
}
