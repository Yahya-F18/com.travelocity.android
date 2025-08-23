package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.C2156d0;
import androidx.compose.foundation.lazy.layout.InterfaceC2153c;
import androidx.compose.foundation.lazy.layout.InterfaceC2191v;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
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

/* compiled from: LazyStaggeredGridItemProvider.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b\u001c\u0010 R\u0014\u0010\"\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001bR\u0014\u0010&\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/k;", "Landroidx/compose/foundation/lazy/staggeredgrid/j;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/h;", "intervalContent", "Landroidx/compose/foundation/lazy/layout/v;", "keyIndexMap", "<init>", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/lazy/staggeredgrid/h;Landroidx/compose/foundation/lazy/layout/v;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)Ljava/lang/Object;", Element.JSON_PROPERTY_KEY, "b", "(Ljava/lang/Object;)I", "d", "", "h", "(ILjava/lang/Object;Landroidx/compose/runtime/a;I)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "Landroidx/compose/foundation/lazy/staggeredgrid/h;", "Landroidx/compose/foundation/lazy/layout/v;", "()Landroidx/compose/foundation/lazy/layout/v;", "getItemCount", "itemCount", "Landroidx/compose/foundation/lazy/staggeredgrid/d0;", "e", "()Landroidx/compose/foundation/lazy/staggeredgrid/d0;", "spanProvider", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.k */
/* loaded from: classes.dex */
public final class C2232k implements InterfaceC2231j {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LazyStaggeredGridState state;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C2228h intervalContent;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2191v keyIndexMap;

    /* compiled from: LazyStaggeredGridItemProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.k$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f11166e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14) {
            super(2);
            this.f11166e = i14;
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
                C3049b.m12472S(608834466, i14, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl.Item.<anonymous> (LazyStaggeredGridItemProvider.kt:78)");
            }
            C2228h c2228h = C2232k.this.intervalContent;
            int i15 = this.f11166e;
            InterfaceC2153c.a<C2226g> aVar = c2228h.mo7878n().get(i15);
            aVar.m8020c().m8310a().invoke(C2235n.f11173a, Integer.valueOf(i15 - aVar.getStartIndex()), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: LazyStaggeredGridItemProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.k$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f11168e;

        /* renamed from: f */
        public final /* synthetic */ Object f11169f;

        /* renamed from: g */
        public final /* synthetic */ int f11170g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, Object obj, int i15) {
            super(2);
            this.f11168e = i14;
            this.f11169f = obj;
            this.f11170g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2232k.this.mo7896h(this.f11168e, this.f11169f, interfaceC3048a, C53512x1.m167679a(this.f11170g | 1));
        }
    }

    public C2232k(@NotNull LazyStaggeredGridState lazyStaggeredGridState, @NotNull C2228h c2228h, @NotNull InterfaceC2191v interfaceC2191v) {
        this.state = lazyStaggeredGridState;
        this.intervalContent = c2228h;
        this.keyIndexMap = interfaceC2191v;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2231j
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

    @Override // androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2231j
    @NotNull
    /* renamed from: e */
    public C2221d0 mo8321e() {
        return this.intervalContent.getSpanProvider();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof C2232k) {
            return Intrinsics.m123810e(this.intervalContent, ((C2232k) other).intervalContent);
        }
        return false;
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
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(89098518);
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
                C3049b.m12472S(89098518, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl.Item (LazyStaggeredGridItemProvider.kt:76)");
            }
            i17 = i14;
            obj2 = obj;
            C2156d0.m8034a(obj2, i17, this.state.getPinnedItems(), C76975c.m241308e(608834466, true, new a(i14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 3072 | ((i16 << 3) & 112));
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
