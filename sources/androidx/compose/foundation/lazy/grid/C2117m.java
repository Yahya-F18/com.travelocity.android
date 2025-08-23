package androidx.compose.foundation.lazy.grid;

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

/* compiled from: LazyGridItemProvider.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b\u001c\u0010 R\u0014\u0010\"\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001bR\u0014\u0010&\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/m;", "Landroidx/compose/foundation/lazy/grid/l;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "state", "Landroidx/compose/foundation/lazy/grid/j;", "intervalContent", "Landroidx/compose/foundation/lazy/layout/v;", "keyIndexMap", "<init>", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/lazy/grid/j;Landroidx/compose/foundation/lazy/layout/v;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)Ljava/lang/Object;", "d", Element.JSON_PROPERTY_KEY, "", "h", "(ILjava/lang/Object;Landroidx/compose/runtime/a;I)V", "b", "(Ljava/lang/Object;)I", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "Landroidx/compose/foundation/lazy/grid/j;", "Landroidx/compose/foundation/lazy/layout/v;", "()Landroidx/compose/foundation/lazy/layout/v;", "getItemCount", "itemCount", "Landroidx/compose/foundation/lazy/grid/h0;", "i", "()Landroidx/compose/foundation/lazy/grid/h0;", "spanLayoutProvider", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.grid.m */
/* loaded from: classes.dex */
public final class C2117m implements InterfaceC2116l {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LazyGridState state;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C2113j intervalContent;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2191v keyIndexMap;

    /* compiled from: LazyGridItemProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.grid.m$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f10596e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14) {
            super(2);
            this.f10596e = i14;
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
                C3049b.m12472S(726189336, i14, -1, "androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl.Item.<anonymous> (LazyGridItemProvider.kt:76)");
            }
            C2113j c2113j = C2117m.this.intervalContent;
            int i15 = this.f10596e;
            InterfaceC2153c.a<C2111i> aVar = c2113j.mo7878n().get(i15);
            aVar.m8020c().m7872a().invoke(C2120p.f10603a, Integer.valueOf(i15 - aVar.getStartIndex()), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: LazyGridItemProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.grid.m$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f10598e;

        /* renamed from: f */
        public final /* synthetic */ Object f10599f;

        /* renamed from: g */
        public final /* synthetic */ int f10600g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, Object obj, int i15) {
            super(2);
            this.f10598e = i14;
            this.f10599f = obj;
            this.f10600g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2117m.this.mo7896h(this.f10598e, this.f10599f, interfaceC3048a, C53512x1.m167679a(this.f10600g | 1));
        }
    }

    public C2117m(@NotNull LazyGridState lazyGridState, @NotNull C2113j c2113j, @NotNull InterfaceC2191v interfaceC2191v) {
        this.state = lazyGridState;
        this.intervalContent = c2113j;
        this.keyIndexMap = interfaceC2191v;
    }

    @Override // androidx.compose.foundation.lazy.grid.InterfaceC2116l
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
        if (other instanceof C2117m) {
            return Intrinsics.m123810e(this.intervalContent, ((C2117m) other).intervalContent);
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
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1493551140);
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
                C3049b.m12472S(1493551140, i16, -1, "androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl.Item (LazyGridItemProvider.kt:74)");
            }
            i17 = i14;
            obj2 = obj;
            C2156d0.m8034a(obj2, i17, this.state.getPinnedItems(), C76975c.m241308e(726189336, true, new a(i14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 3072 | ((i16 << 3) & 112));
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

    @Override // androidx.compose.foundation.lazy.grid.InterfaceC2116l
    @NotNull
    /* renamed from: i */
    public C2110h0 mo7891i() {
        return this.intervalContent.getSpanLayoutProvider();
    }
}
