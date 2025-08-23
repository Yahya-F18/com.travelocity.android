package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.C2156d0;
import androidx.compose.foundation.lazy.layout.InterfaceC2153c;
import androidx.compose.foundation.lazy.layout.InterfaceC2191v;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: LazyListItemProvider.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010$\u001a\u0004\b\u001e\u0010%R\u0014\u0010'\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u001dR\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, m122960d2 = {"Landroidx/compose/foundation/lazy/n;", "Landroidx/compose/foundation/lazy/m;", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "Landroidx/compose/foundation/lazy/k;", "intervalContent", "Landroidx/compose/foundation/lazy/d;", "itemScope", "Landroidx/compose/foundation/lazy/layout/v;", "keyIndexMap", "<init>", "(Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/lazy/k;Landroidx/compose/foundation/lazy/d;Landroidx/compose/foundation/lazy/layout/v;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", Element.JSON_PROPERTY_KEY, "", "h", "(ILjava/lang/Object;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)Ljava/lang/Object;", "d", "b", "(Ljava/lang/Object;)I", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/LazyListState;", "Landroidx/compose/foundation/lazy/k;", "Landroidx/compose/foundation/lazy/d;", PhoneLaunchActivity.TAG, "()Landroidx/compose/foundation/lazy/d;", "Landroidx/compose/foundation/lazy/layout/v;", "()Landroidx/compose/foundation/lazy/layout/v;", "getItemCount", "itemCount", "", "g", "()Ljava/util/List;", "headerIndexes", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.n */
/* loaded from: classes.dex */
public final class C2201n implements InterfaceC2200m {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LazyListState state;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C2134k intervalContent;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C2083d itemScope;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2191v keyIndexMap;

    /* compiled from: LazyListItemProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.n$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f11008e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14) {
            super(2);
            this.f11008e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-824725566, i14, -1, "androidx.compose.foundation.lazy.LazyListItemProviderImpl.Item.<anonymous> (LazyListItemProvider.kt:77)");
            }
            C2134k c2134k = C2201n.this.intervalContent;
            int i15 = this.f11008e;
            C2201n c2201n = C2201n.this;
            InterfaceC2153c.a<C2133j> aVar = c2134k.mo7878n().get(i15);
            aVar.m8020c().m7965a().invoke(c2201n.getItemScope(), Integer.valueOf(i15 - aVar.getStartIndex()), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: LazyListItemProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.n$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f11010e;

        /* renamed from: f */
        public final /* synthetic */ Object f11011f;

        /* renamed from: g */
        public final /* synthetic */ int f11012g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, Object obj, int i15) {
            super(2);
            this.f11010e = i14;
            this.f11011f = obj;
            this.f11012g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2201n.this.mo7896h(this.f11010e, this.f11011f, interfaceC3048a, C53512x1.m167679a(this.f11012g | 1));
        }
    }

    public C2201n(@NotNull LazyListState lazyListState, @NotNull C2134k c2134k, @NotNull C2083d c2083d, @NotNull InterfaceC2191v interfaceC2191v) {
        this.state = lazyListState;
        this.intervalContent = c2134k;
        this.itemScope = c2083d;
        this.keyIndexMap = interfaceC2191v;
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2200m
    @NotNull
    /* renamed from: a, reason: from getter */
    public InterfaceC2191v getKeyIndexMap() {
        return this.keyIndexMap;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2185s
    /* renamed from: b */
    public int mo7893b(@NotNull Object key) {
        return getKeyIndexMap().mo8161b(key);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2185s
    @NotNull
    /* renamed from: c */
    public Object mo7894c(int index) {
        Object objMo8162c = getKeyIndexMap().mo8162c(index);
        return objMo8162c == null ? this.intervalContent.m8111p(index) : objMo8162c;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2185s
    /* renamed from: d */
    public Object mo7895d(int index) {
        return this.intervalContent.m8109m(index);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof C2201n) {
            return Intrinsics.m123810e(this.intervalContent, ((C2201n) other).intervalContent);
        }
        return false;
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2200m
    @NotNull
    /* renamed from: f, reason: from getter */
    public C2083d getItemScope() {
        return this.itemScope;
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2200m
    @NotNull
    /* renamed from: g */
    public List<Integer> mo8227g() {
        return this.intervalContent.m7969q();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2185s
    public int getItemCount() {
        return this.intervalContent.m8110o();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2185s
    /* renamed from: h */
    public void mo7896h(int i14, @NotNull Object obj, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        int i17;
        Object obj2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-462424778);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(obj) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(this) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            i17 = i14;
            obj2 = obj;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-462424778, i16, -1, "androidx.compose.foundation.lazy.LazyListItemProviderImpl.Item (LazyListItemProvider.kt:75)");
            }
            i17 = i14;
            obj2 = obj;
            C2156d0.m8034a(obj2, i17, this.state.getPinnedItems(), C76975c.m241308e(-824725566, true, new a(i14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 3072 | ((i16 << 3) & 112));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(i17, obj2, i15));
        }
    }

    public int hashCode() {
        return this.intervalContent.hashCode();
    }
}
