package androidx.compose.foundation.lazy.layout;

import androidx.compose.p019ui.layout.C3295b1;
import androidx.compose.p019ui.layout.InterfaceC3292a1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.C53423d0;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyLayoutPinnableItem.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a7\u0010\t\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"", Element.JSON_PROPERTY_KEY, "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Landroidx/compose/foundation/lazy/layout/e0;", "pinnedItemList", "Lkotlin/Function0;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;ILandroidx/compose/foundation/lazy/layout/e0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.layout.d0 */
/* loaded from: classes.dex */
public final class C2156d0 {

    /* compiled from: LazyLayoutPinnableItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.layout.d0$a */
    public static final class a extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C2154c0 f10775d;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/foundation/lazy/layout/d0$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.lazy.layout.d0$a$a, reason: collision with other inner class name */
        public static final class C89093a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C2154c0 f10776a;

            public C89093a(C2154c0 c2154c0) {
                this.f10776a = c2154c0;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f10776a.m8026f();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2154c0 c2154c0) {
            super(1);
            this.f10775d = c2154c0;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            return new C89093a(this.f10775d);
        }
    }

    /* compiled from: LazyLayoutPinnableItem.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.layout.d0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Object f10777d;

        /* renamed from: e */
        public final /* synthetic */ int f10778e;

        /* renamed from: f */
        public final /* synthetic */ C2158e0 f10779f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f10780g;

        /* renamed from: h */
        public final /* synthetic */ int f10781h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Object obj, int i14, C2158e0 c2158e0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i15) {
            super(2);
            this.f10777d = obj;
            this.f10778e = i14;
            this.f10779f = c2158e0;
            this.f10780g = function2;
            this.f10781h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2156d0.m8034a(this.f10777d, this.f10778e, this.f10779f, this.f10780g, interfaceC3048a, C53512x1.m167679a(this.f10781h | 1));
        }
    }

    /* renamed from: a */
    public static final void m8034a(Object obj, int i14, @NotNull C2158e0 c2158e0, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2079116560);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(obj) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c2158e0) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2079116560, i16, -1, "androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem (LazyLayoutPinnableItem.kt:52)");
            }
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(obj) | interfaceC3048aMo12172C.mo12268t(c2158e0);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C2154c0(obj, c2158e0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C2154c0 c2154c0 = (C2154c0) objMo12199O;
            c2154c0.m8027g(i14);
            c2154c0.m8029i((InterfaceC3292a1) interfaceC3048aMo12172C.mo12231e(C3295b1.m13976a()));
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(c2154c0);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(c2154c0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            C90423g0.m167423c(c2154c0, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0);
            C53482q.m167585a(C3295b1.m13976a().m167645d(c2154c0), function2, interfaceC3048aMo12172C, ((i16 >> 6) & 112) | C53504v1.f214261i);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(obj, i14, c2158e0, function2, i15));
        }
    }
}
