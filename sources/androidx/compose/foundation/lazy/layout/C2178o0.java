package androidx.compose.foundation.lazy.layout;

import androidx.collection.AbstractC1774q0;
import androidx.collection.C1762k0;
import androidx.collection.C1776r0;
import androidx.compose.foundation.lazy.layout.AbstractC2173m;
import androidx.compose.foundation.lazy.layout.InterfaceC2153c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyLayoutKeyIndexMap.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u001c\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/o0;", "Landroidx/compose/foundation/lazy/layout/v;", "Lkotlin/ranges/IntRange;", "nearestRange", "Landroidx/compose/foundation/lazy/layout/m;", "intervalContent", "<init>", "(Lkotlin/ranges/IntRange;Landroidx/compose/foundation/lazy/layout/m;)V", "", Element.JSON_PROPERTY_KEY, "", "b", "(Ljava/lang/Object;)I", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)Ljava/lang/Object;", "Landroidx/collection/q0;", "Landroidx/collection/q0;", "map", "", "[Ljava/lang/Object;", C20312i.a.f69511n, "d", "I", "keysStartIndex", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.layout.o0 */
/* loaded from: classes.dex */
public final class C2178o0 implements InterfaceC2191v {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1774q0<Object> map;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Object[] keys;

    /* renamed from: d, reason: from kotlin metadata */
    public final int keysStartIndex;

    /* compiled from: LazyLayoutKeyIndexMap.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/c$a;", "Landroidx/compose/foundation/lazy/layout/m$a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/layout/c$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.layout.o0$a */
    public static final class a extends Lambda implements Function1<InterfaceC2153c.a<? extends AbstractC2173m.a>, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f10926d;

        /* renamed from: e */
        public final /* synthetic */ int f10927e;

        /* renamed from: f */
        public final /* synthetic */ C1762k0<Object> f10928f;

        /* renamed from: g */
        public final /* synthetic */ C2178o0 f10929g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, int i15, C1762k0<Object> c1762k0, C2178o0 c2178o0) {
            super(1);
            this.f10926d = i14;
            this.f10927e = i15;
            this.f10928f = c1762k0;
            this.f10929g = c2178o0;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0039  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m8163a(@org.jetbrains.annotations.NotNull androidx.compose.foundation.lazy.layout.InterfaceC2153c.a<? extends androidx.compose.foundation.lazy.layout.AbstractC2173m.a> r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r7.m8020c()
                androidx.compose.foundation.lazy.layout.m$a r0 = (androidx.compose.foundation.lazy.layout.AbstractC2173m.a) r0
                kotlin.jvm.functions.Function1 r0 = r0.getKey()
                int r1 = r6.f10926d
                int r2 = r7.getStartIndex()
                int r1 = java.lang.Math.max(r1, r2)
                int r2 = r6.f10927e
                int r3 = r7.getStartIndex()
                int r4 = r7.getSize()
                int r3 = r3 + r4
                int r3 = r3 + (-1)
                int r2 = java.lang.Math.min(r2, r3)
                if (r1 > r2) goto L57
            L27:
                if (r0 == 0) goto L39
                int r3 = r7.getStartIndex()
                int r3 = r1 - r3
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Object r3 = r0.invoke(r3)
                if (r3 != 0) goto L3d
            L39:
                java.lang.Object r3 = androidx.compose.foundation.lazy.layout.C2174m0.m8113a(r1)
            L3d:
                androidx.collection.k0<java.lang.Object> r4 = r6.f10928f
                r4.m6134s(r3, r1)
                androidx.compose.foundation.lazy.layout.o0 r4 = r6.f10929g
                java.lang.Object[] r4 = androidx.compose.foundation.lazy.layout.C2178o0.m8159a(r4)
                androidx.compose.foundation.lazy.layout.o0 r5 = r6.f10929g
                int r5 = androidx.compose.foundation.lazy.layout.C2178o0.m8160d(r5)
                int r5 = r1 - r5
                r4[r5] = r3
                if (r1 == r2) goto L57
                int r1 = r1 + 1
                goto L27
            L57:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.C2178o0.a.m8163a(androidx.compose.foundation.lazy.layout.c$a):void");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2153c.a<? extends AbstractC2173m.a> aVar) {
            m8163a(aVar);
            return Unit.f159932a;
        }
    }

    public C2178o0(@NotNull IntRange intRange, @NotNull AbstractC2173m<?> abstractC2173m) {
        InterfaceC2153c<Interval> interfaceC2153cMo7878n = abstractC2173m.mo7878n();
        int first = intRange.getFirst();
        if (first < 0) {
            throw new IllegalStateException("negative nearestRange.first");
        }
        int iMin = Math.min(intRange.getLast(), interfaceC2153cMo7878n.getSize() - 1);
        if (iMin < first) {
            this.map = C1776r0.m6230a();
            this.keys = new Object[0];
            this.keysStartIndex = 0;
        } else {
            int i14 = (iMin - first) + 1;
            this.keys = new Object[i14];
            this.keysStartIndex = first;
            C1762k0 c1762k0 = new C1762k0(i14);
            interfaceC2153cMo7878n.mo8017a(first, iMin, new a(first, iMin, c1762k0, this));
            this.map = c1762k0;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2191v
    /* renamed from: b */
    public int mo8161b(@NotNull Object key) {
        AbstractC1774q0<Object> abstractC1774q0 = this.map;
        int iM6221b = abstractC1774q0.m6221b(key);
        if (iM6221b >= 0) {
            return abstractC1774q0.values[iM6221b];
        }
        return -1;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2191v
    /* renamed from: c */
    public Object mo8162c(int index) {
        Object[] objArr = this.keys;
        int i14 = index - this.keysStartIndex;
        if (i14 < 0 || i14 > ArraysKt___ArraysKt.m123251d0(objArr)) {
            return null;
        }
        return objArr[i14];
    }
}
