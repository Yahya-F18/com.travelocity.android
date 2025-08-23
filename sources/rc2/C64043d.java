package rc2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.C41123b;
import ma.AbstractC46506w0;
import md0.RangeValueInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import rc2.C64043d;
import s72.C68042r;
import tz2.InterfaceC74590v;
import zc3.AbstractC87105b;

/* compiled from: FiltersView.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\b\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a)\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a7\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00000\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a7\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00000\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0016\u0010\u0014\u001a\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"", "Lrc2/a;", "filters", "", "centeredPills", "Lkotlin/Function1;", "", "onFilterClick", "b", "(Ljava/util/List;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lmd0/ge3;", "searchCriteriaInput", "filter", "Ltz2/v;", "tracking", "g", "(Lmd0/ge3;Lrc2/a;Ltz2/v;)Lmd0/ge3;", "Lma/w0;", "Lmd0/i43;", "e", "(Lmd0/ge3;Lrc2/a;Ltz2/v;)Lma/w0;", "Lmd0/t93;", PhoneLaunchActivity.TAG, "d", "(Lmd0/ge3;)Lmd0/ge3;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rc2.d */
/* loaded from: classes19.dex */
public final class C64043d {

    /* compiled from: FiltersView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: rc2.d$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<FilterData> f255407d;

        /* renamed from: e */
        public final /* synthetic */ Function1<FilterData, Unit> f255408e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<FilterData> list, Function1<? super FilterData, Unit> function1) {
            this.f255407d = list;
            this.f255408e = function1;
        }

        /* renamed from: h */
        public static final Unit m199185h(Function1 function1, FilterData filterData) {
            function1.invoke(filterData);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m199186g(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(509113853, i14, -1, "com.eg.shareduicomponents.lodging.filters.FiltersView.<anonymous>.<anonymous> (FiltersView.kt:42)");
            }
            List<FilterData> list = this.f255407d;
            final Function1<FilterData, Unit> function1 = this.f255408e;
            for (final FilterData filterData : list) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                Modifier modifierM7349l = C1998d1.m7349l(companion, c18518c.m48517z5(interfaceC3048a2, i15), c18518c.m48517z5(interfaceC3048a2, i15));
                AbstractC87105b.a aVar = AbstractC87105b.a.f360154b;
                String value = filterData.getValue();
                String label = filterData.getLabel();
                if (label == null) {
                    label = "";
                }
                interfaceC3048a2.mo12271u(1639310308);
                boolean zMo12268t = interfaceC3048a2.mo12268t(function1) | interfaceC3048a2.mo12203Q(filterData);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: rc2.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C64043d.a.m199185h(function1, filterData);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                C18439k0.m46043b(label, modifierM7349l, null, aVar, false, (Function0) objMo12199O, value, false, null, null, interfaceC3048a2, 3072, 916);
                interfaceC3048a2 = interfaceC3048a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m199186g(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m199178b(@org.jetbrains.annotations.NotNull final java.util.List<rc2.FilterData> r23, boolean r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super rc2.FilterData, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rc2.C64043d.m199178b(java.util.List, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m199179c(List list, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m199178b(list, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public static final ShoppingSearchCriteriaInput m199180d(@NotNull ShoppingSearchCriteriaInput searchCriteriaInput) {
        Intrinsics.checkNotNullParameter(searchCriteriaInput, "searchCriteriaInput");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return ShoppingSearchCriteriaInput.m150476b(searchCriteriaInput, null, null, null, companion.m146519c(C41063f.m123527n()), companion.m146519c(C41063f.m123527n()), 7, null);
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC46506w0<List<RangeValueInput>> m199181e(@NotNull ShoppingSearchCriteriaInput searchCriteriaInput, @NotNull FilterData filter, InterfaceC74590v interfaceC74590v) {
        Map mapM123589B;
        Intrinsics.checkNotNullParameter(searchCriteriaInput, "searchCriteriaInput");
        Intrinsics.checkNotNullParameter(filter, "filter");
        List<RangeValueInput> listM146515a = searchCriteriaInput.m150481f().m146515a();
        if (listM146515a != null) {
            List<RangeValueInput> list = listM146515a;
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(((RangeValueInput) obj).getId(), obj);
            }
            mapM123589B = C41077t.m123589B(linkedHashMap);
        } else {
            mapM123589B = null;
        }
        if (mapM123589B == null) {
            return searchCriteriaInput.m150481f();
        }
        if (CollectionsKt.m123339k0(mapM123589B.keySet(), filter.getName())) {
            TypeIntrinsics.m123875d(mapM123589B).remove(filter.getName());
            if (interfaceC74590v != null) {
                C68042r.m213549l(interfaceC74590v, filter.getAnalytics());
            }
        }
        return AbstractC46506w0.INSTANCE.m146519c(CollectionsKt.m123352q1(mapM123589B.values()));
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC46506w0<List<SelectedValueInput>> m199182f(@NotNull ShoppingSearchCriteriaInput searchCriteriaInput, @NotNull FilterData filter, InterfaceC74590v interfaceC74590v) {
        Map mapM123589B;
        Intrinsics.checkNotNullParameter(searchCriteriaInput, "searchCriteriaInput");
        Intrinsics.checkNotNullParameter(filter, "filter");
        List<SelectedValueInput> listM146515a = searchCriteriaInput.m150482g().m146515a();
        if (listM146515a != null) {
            List<SelectedValueInput> list = listM146515a;
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(((SelectedValueInput) obj).getValue(), obj);
            }
            mapM123589B = C41077t.m123589B(linkedHashMap);
        } else {
            mapM123589B = null;
        }
        if (mapM123589B == null) {
            return searchCriteriaInput.m150482g();
        }
        if (CollectionsKt.m123339k0(mapM123589B.keySet(), filter.getValue())) {
            TypeIntrinsics.m123875d(mapM123589B).remove(filter.getValue());
            if (interfaceC74590v != null) {
                C68042r.m213549l(interfaceC74590v, filter.getAnalytics());
            }
        }
        return AbstractC46506w0.INSTANCE.m146519c(CollectionsKt.m123352q1(mapM123589B.values()));
    }

    @NotNull
    /* renamed from: g */
    public static final ShoppingSearchCriteriaInput m199183g(@NotNull ShoppingSearchCriteriaInput searchCriteriaInput, @NotNull FilterData filter, InterfaceC74590v interfaceC74590v) {
        Intrinsics.checkNotNullParameter(searchCriteriaInput, "searchCriteriaInput");
        Intrinsics.checkNotNullParameter(filter, "filter");
        return ShoppingSearchCriteriaInput.m150476b(searchCriteriaInput, null, null, null, m199181e(searchCriteriaInput, filter, interfaceC74590v), m199182f(searchCriteriaInput, filter, interfaceC74590v), 7, null);
    }
}
