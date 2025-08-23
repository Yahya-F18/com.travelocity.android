package st2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TripsCarousel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aY\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u000026\u0010\t\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\n\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r²\u0006\u000e\u0010\u0007\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "currentlyVisiblePageIndex", "", "carouselContent", "itemCount", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function4;ILandroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: st2.c */
/* loaded from: classes2.dex */
public final class C69673c {

    /* compiled from: TripsCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: st2.c$a */
    public static final class a implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function4<Integer, Integer, InterfaceC3048a, Integer, Unit> f279211d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Integer> f279212e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function4<? super Integer, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, InterfaceC53449i1<Integer> interfaceC53449i1) {
            this.f279211d = function4;
            this.f279212e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m217554a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            if ((i15 & 6) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 4 : 2;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1360617409, i15, -1, "com.eg.shareduicomponents.trips.common.container.TripsCarousel.<anonymous> (TripsCarousel.kt:27)");
            }
            this.f279211d.invoke(Integer.valueOf(i14), Integer.valueOf(C69673c.m217549d(this.f279212e)), interfaceC3048a, Integer.valueOf(i15 & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m217554a(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217548c(androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function4<? super java.lang.Integer, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, final int r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: st2.C69673c.m217548c(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function4, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final int m217549d(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: e */
    public static final void m217550e(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: f */
    public static final Unit m217551f(InterfaceC53449i1 interfaceC53449i1, int i14) {
        m217550e(interfaceC53449i1, i14);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m217552g(Modifier modifier, Function4 function4, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m217548c(modifier, function4, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
