package wl2;

import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: ProductPillFilterGroups.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aO\u0010\u000b\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"", "Lwl2/a;", "groups", "Ln0/i1;", "", "selection", "Ll2/h;", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "Lkotlin/Function2;", "", "onClick", "e", "(Ljava/util/List;Ln0/i1;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wl2.f */
/* loaded from: classes2.dex */
public final class C80032f {

    /* compiled from: ProductPillFilterGroups.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wl2.f$a */
    public static final class a implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<String, String, Unit> f330248d;

        /* renamed from: e */
        public final /* synthetic */ ProductPillFilterData f330249e;

        /* renamed from: f */
        public final /* synthetic */ int f330250f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super String, ? super String, Unit> function2, ProductPillFilterData productPillFilterData, int i14) {
            this.f330248d = function2;
            this.f330249e = productPillFilterData;
            this.f330250f = i14;
        }

        /* renamed from: a */
        public final void m252417a() {
            this.f330248d.invoke(this.f330249e.getId(), this.f330249e.getName() + TypeaheadConstants.DOT_VALUE + this.f330250f);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m252417a();
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: wl2.f$b */
    public static final class b extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function2 f330251d;

        /* renamed from: e */
        public final /* synthetic */ List f330252e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function2 function2, List list) {
            super(1);
            this.f330251d = function2;
            this.f330252e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        @NotNull
        public final Object invoke(int i14) {
            return this.f330251d.invoke(Integer.valueOf(i14), this.f330252e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: wl2.f$c */
    public static final class c extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ List f330253d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List list) {
            super(1);
            this.f330253d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            this.f330253d.get(i14);
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: wl2.f$d */
    public static final class d extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f330254d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1 f330255e;

        /* renamed from: f */
        public final /* synthetic */ Function2 f330256f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List list, InterfaceC53449i1 interfaceC53449i1, Function2 function2) {
            super(4);
            this.f330254d = list;
            this.f330255e = interfaceC53449i1;
            this.f330256f = function2;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2);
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
            ProductPillFilterData productPillFilterData = (ProductPillFilterData) this.f330254d.get(i14);
            interfaceC3048a.mo12271u(344586668);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "pill");
            String accessibilityLabel = productPillFilterData.getAccessibilityLabel();
            String strM252406c = productPillFilterData.m252406c();
            boolean zM123810e = Intrinsics.m123810e(this.f330255e.getValue(), productPillFilterData.getId());
            interfaceC3048a.mo12271u(149671356);
            boolean zMo12268t = ((((i16 & 112) ^ 48) > 32 && interfaceC3048a.mo12283y(i14)) || (i16 & 48) == 32) | interfaceC3048a.mo12268t(this.f330256f) | interfaceC3048a.mo12268t(productPillFilterData);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(this.f330256f, productPillFilterData, i14);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18439k0.m46044c(strM252406c, zM123810e, modifierM15206a, null, null, false, accessibilityLabel, false, null, (Function0) objMo12199O, interfaceC3048a, 384, 440);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f2  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m252412e(@org.jetbrains.annotations.NotNull final java.util.List<wl2.ProductPillFilterData> r17, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.String> r18, float r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wl2.C80032f.m252412e(java.util.List, n0.i1, float, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m252413f(List list, InterfaceC53449i1 interfaceC53449i1, float f14, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m252412e(list, interfaceC53449i1, f14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m252414g(final List list, InterfaceC53449i1 interfaceC53449i1, Function2 function2, InterfaceC2252x LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        LazyRow.mo7967j(list.size(), new b(new Function2() { // from class: wl2.e
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C80032f.m252415h(list, ((Integer) obj).intValue(), (ProductPillFilterData) obj2);
            }
        }, list), new c(list), C76975c.m241306c(-1091073711, true, new d(list, interfaceC53449i1, function2)));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Object m252415h(List list, int i14, ProductPillFilterData productPillFilterData) {
        Intrinsics.checkNotNullParameter(productPillFilterData, "<unused var>");
        return ((ProductPillFilterData) list.get(i14)).getId();
    }

    /* renamed from: i */
    public static final Unit m252416i(List list, InterfaceC53449i1 interfaceC53449i1, float f14, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m252412e(list, interfaceC53449i1, f14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
