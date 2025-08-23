package aq2;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import bq2.Tab;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import kd3.AbstractC40124b;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC88161b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.s73;
import md0.vr0;
import mr1.C53094c;
import qc3.AbstractC62205g;
import s72.C68042r;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;

/* compiled from: CondensedProductSelectorWithTabs.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a®\u0001\u0010\u0018\u001a\u00020\u0016\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102#\b\u0002\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u0012H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004*\b\u0012\u0004\u0012\u00020\u00000\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001f²\u0006\u000e\u0010\u001e\u001a\u00020\u001d8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lzp2/b;", "T", "Landroidx/compose/ui/Modifier;", "modifier", "", "items", "Lqc3/g;", "imageSize", "Landroidx/compose/foundation/layout/f1;", "imagePadding", "textPadding", "paddingBetweenTabs", "paddingForFirstItem", "paddingForLastItem", "Lmd0/s73;", "selectedType", "Lkd3/b;", "style", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "searchFormProductType", "", "onLobSelected", "d", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lqc3/g;Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;Lmd0/s73;Lkd3/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Lbq2/m;", "k", "(Ljava/util/List;)Ljava/util/List;", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aq2.m */
/* loaded from: classes2.dex */
public final class C5088m {

    /* compiled from: CondensedProductSelectorWithTabs.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.CondensedProductSelectorWithTabsKt$CondensedProductSelectorWithTabs$2$1$1", m123675f = "CondensedProductSelectorWithTabs.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: aq2.m$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f27621d;

        /* renamed from: e */
        public final /* synthetic */ List<T> f27622e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53434f1 f27623f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f27624g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends T> list, InterfaceC53434f1 interfaceC53434f1, InterfaceC77835d interfaceC77835d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f27622e = list;
            this.f27623f = interfaceC53434f1;
            this.f27624g = interfaceC77835d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f27622e, this.f27623f, this.f27624g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            s73 type;
            C23268a.m68194g();
            if (this.f27621d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC88161b interfaceC88161b = (InterfaceC88161b) CollectionsKt.m123365x0(this.f27622e, C5088m.m24036f(this.f27623f));
            if (interfaceC88161b != null && (type = interfaceC88161b.getType()) != null) {
                this.f27624g.publish(new C53094c(type, null, 2, null));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:261:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0117  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T extends kotlin.InterfaceC88161b> void m24034d(androidx.compose.p019ui.Modifier r31, final java.util.List<? extends T> r32, qc3.AbstractC62205g r33, androidx.compose.foundation.layout.InterfaceC2006f1 r34, androidx.compose.foundation.layout.InterfaceC2006f1 r35, androidx.compose.foundation.layout.InterfaceC2006f1 r36, androidx.compose.foundation.layout.InterfaceC2006f1 r37, androidx.compose.foundation.layout.InterfaceC2006f1 r38, md0.s73 r39, kd3.AbstractC40124b r40, kotlin.jvm.functions.Function1<? super md0.s73, kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aq2.C5088m.m24034d(androidx.compose.ui.Modifier, java.util.List, qc3.g, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, md0.s73, kd3.b, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m24035e(s73 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final int m24036f(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: g */
    public static final void m24037g(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: h */
    public static final Unit m24038h(List list, InterfaceC77835d interfaceC77835d, Function1 function1, InterfaceC74590v interfaceC74590v, String str, InterfaceC53434f1 interfaceC53434f1, int i14) {
        s73 type = ((InterfaceC88161b) list.get(i14)).getType();
        m24037g(interfaceC53434f1, i14);
        interfaceC77835d.publish(new C53094c(type, null, 2, null));
        function1.invoke(type);
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics("App Landing", str + type.getRawValue() + ".Clicked", vr0.f205000g));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m24039i(Modifier modifier, List list, AbstractC62205g abstractC62205g, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, InterfaceC2006f1 interfaceC2006f13, InterfaceC2006f1 interfaceC2006f14, InterfaceC2006f1 interfaceC2006f15, s73 s73Var, AbstractC40124b abstractC40124b, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m24034d(modifier, list, abstractC62205g, interfaceC2006f1, interfaceC2006f12, interfaceC2006f13, interfaceC2006f14, interfaceC2006f15, s73Var, abstractC40124b, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final List<Tab> m24041k(List<? extends InterfaceC88161b> list) {
        List<? extends InterfaceC88161b> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (InterfaceC88161b interfaceC88161b : list2) {
            arrayList.add(new Tab(interfaceC88161b.getLabel(), Integer.valueOf(interfaceC88161b.getIcon()), false, 4, null));
        }
        return arrayList;
    }
}
