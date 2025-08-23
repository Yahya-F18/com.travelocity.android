package androidx.compose.material3;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;
import p165d1.C21067m;
import p226f1.InterfaceC26244f;

/* compiled from: Divider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a0\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ll2/h;", "thickness", "Landroidx/compose/ui/graphics/Color;", "color", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/a;II)V", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.n */
/* loaded from: classes.dex */
public final class C2981n {

    /* compiled from: Divider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.n$a */
    public static final class a extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f17156d;

        /* renamed from: e */
        public final /* synthetic */ long f17157e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f14, long j14) {
            super(1);
            this.f17156d = f14;
            this.f17157e = j14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            float f14 = 2;
            InterfaceC26244f.m77890q0(interfaceC26244f, this.f17157e, C21062h.m61909a(0.0f, interfaceC26244f.mo6765w1(this.f17156d) / f14), C21062h.m61909a(C21067m.m61968i(interfaceC26244f.mo77893d()), interfaceC26244f.mo6765w1(this.f17156d) / f14), interfaceC26244f.mo6765w1(this.f17156d), 0, null, 0.0f, null, 0, 496, null);
        }
    }

    /* compiled from: Divider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.n$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f17158d;

        /* renamed from: e */
        public final /* synthetic */ float f17159e;

        /* renamed from: f */
        public final /* synthetic */ long f17160f;

        /* renamed from: g */
        public final /* synthetic */ int f17161g;

        /* renamed from: h */
        public final /* synthetic */ int f17162h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Modifier modifier, float f14, long j14, int i14, int i15) {
            super(2);
            this.f17158d = modifier;
            this.f17159e = f14;
            this.f17160f = j14;
            this.f17161g = i14;
            this.f17162h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2981n.m11976a(this.f17158d, this.f17159e, this.f17160f, interfaceC3048a, C53512x1.m167679a(this.f17161g | 1), this.f17162h);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e6  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11976a(androidx.compose.p019ui.Modifier r8, float r9, long r10, androidx.compose.runtime.InterfaceC3048a r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.C2981n.m11976a(androidx.compose.ui.Modifier, float, long, androidx.compose.runtime.a, int, int):void");
    }
}
