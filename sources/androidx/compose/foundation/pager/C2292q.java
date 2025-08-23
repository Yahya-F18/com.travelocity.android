package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.AbstractC2173m;
import androidx.compose.foundation.lazy.layout.C2156d0;
import androidx.compose.foundation.lazy.layout.InterfaceC2153c;
import androidx.compose.foundation.lazy.layout.InterfaceC2185s;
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

/* compiled from: LazyLayoutPager.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001b¨\u0006&"}, m122960d2 = {"Landroidx/compose/foundation/pager/q;", "Landroidx/compose/foundation/lazy/layout/s;", "Landroidx/compose/foundation/pager/PagerState;", "state", "Landroidx/compose/foundation/lazy/layout/m;", "Landroidx/compose/foundation/pager/k;", "intervalContent", "Landroidx/compose/foundation/lazy/layout/v;", "keyIndexMap", "<init>", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/lazy/layout/m;Landroidx/compose/foundation/lazy/layout/v;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", Element.JSON_PROPERTY_KEY, "", "h", "(ILjava/lang/Object;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)Ljava/lang/Object;", "b", "(Ljava/lang/Object;)I", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/pager/PagerState;", "Landroidx/compose/foundation/lazy/layout/m;", "Landroidx/compose/foundation/lazy/layout/v;", "Landroidx/compose/foundation/pager/v;", "d", "Landroidx/compose/foundation/pager/v;", "pagerScopeImpl", "getItemCount", "itemCount", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.pager.q */
/* loaded from: classes.dex */
public final class C2292q implements InterfaceC2185s {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final PagerState state;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC2173m<C2286k> intervalContent;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2191v keyIndexMap;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C2297v pagerScopeImpl = C2297v.f11619a;

    /* compiled from: LazyLayoutPager.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.pager.q$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f11556e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14) {
            super(2);
            this.f11556e = i14;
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
                C3049b.m12472S(1142237095, i14, -1, "androidx.compose.foundation.pager.PagerLazyLayoutItemProvider.Item.<anonymous> (LazyLayoutPager.kt:208)");
            }
            AbstractC2173m abstractC2173m = C2292q.this.intervalContent;
            int i15 = this.f11556e;
            C2292q c2292q = C2292q.this;
            InterfaceC2153c.a aVar = abstractC2173m.mo7878n().get(i15);
            ((C2286k) aVar.m8020c()).m8565a().invoke(c2292q.pagerScopeImpl, Integer.valueOf(i15 - aVar.getStartIndex()), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: LazyLayoutPager.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.pager.q$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f11558e;

        /* renamed from: f */
        public final /* synthetic */ Object f11559f;

        /* renamed from: g */
        public final /* synthetic */ int f11560g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, Object obj, int i15) {
            super(2);
            this.f11558e = i14;
            this.f11559f = obj;
            this.f11560g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2292q.this.mo7896h(this.f11558e, this.f11559f, interfaceC3048a, C53512x1.m167679a(this.f11560g | 1));
        }
    }

    public C2292q(@NotNull PagerState pagerState, @NotNull AbstractC2173m<C2286k> abstractC2173m, @NotNull InterfaceC2191v interfaceC2191v) {
        this.state = pagerState;
        this.intervalContent = abstractC2173m;
        this.keyIndexMap = interfaceC2191v;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2185s
    /* renamed from: b */
    public int mo7893b(@NotNull Object key) {
        return this.keyIndexMap.mo8161b(key);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2185s
    @NotNull
    /* renamed from: c */
    public Object mo7894c(int index) {
        Object objMo8162c = this.keyIndexMap.mo8162c(index);
        return objMo8162c == null ? this.intervalContent.m8111p(index) : objMo8162c;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof C2292q) {
            return Intrinsics.m123810e(this.intervalContent, ((C2292q) other).intervalContent);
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
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1201380429);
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
                C3049b.m12472S(-1201380429, i16, -1, "androidx.compose.foundation.pager.PagerLazyLayoutItemProvider.Item (LazyLayoutPager.kt:206)");
            }
            i17 = i14;
            obj2 = obj;
            C2156d0.m8034a(obj2, i17, this.state.getPinnedPages(), C76975c.m241308e(1142237095, true, new a(i14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 3072 | ((i16 << 3) & 112));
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
