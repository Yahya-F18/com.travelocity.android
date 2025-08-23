package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import androidx.compose.foundation.lazy.layout.C2160f0;
import androidx.compose.p019ui.layout.C3325l1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p501p1.EnumC59280k1;
import p501p1.InterfaceC59283l1;

/* compiled from: LazyLayoutPrefetchState.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0016B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/r0;", "", "Landroidx/compose/foundation/lazy/layout/q;", "itemContentFactory", "Landroidx/compose/ui/layout/l1;", "subcomposeLayoutState", "Landroidx/compose/foundation/lazy/layout/v0;", "executor", "<init>", "(Landroidx/compose/foundation/lazy/layout/q;Landroidx/compose/ui/layout/l1;Landroidx/compose/foundation/lazy/layout/v0;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ll2/b;", "constraints", "Landroidx/compose/foundation/lazy/layout/s0;", "prefetchMetrics", "Landroidx/compose/foundation/lazy/layout/f0$b;", "d", "(IJLandroidx/compose/foundation/lazy/layout/s0;)Landroidx/compose/foundation/lazy/layout/f0$b;", "Landroidx/compose/foundation/lazy/layout/t0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IJLandroidx/compose/foundation/lazy/layout/s0;)Landroidx/compose/foundation/lazy/layout/t0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/layout/q;", "b", "Landroidx/compose/ui/layout/l1;", "Landroidx/compose/foundation/lazy/layout/v0;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.layout.r0 */
/* loaded from: classes.dex */
public final class C2184r0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C2181q itemContentFactory;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C3325l1 subcomposeLayoutState;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2192v0 executor;

    /* compiled from: LazyLayoutPrefetchState.kt */
    @Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0083\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000eB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00020\u0010*\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\rJ\u001a\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\f\u0018\u00010\u001dR\u00060\u0000R\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010!R\u001a\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0011\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010*R\u0016\u0010-\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010*R \u0010/\u001a\f\u0018\u00010\u001dR\u00060\u0000R\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010.R\u0016\u00100\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010*R\u0014\u00102\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u00101R\u0014\u00103\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u00101\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00064"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/r0$a;", "Landroidx/compose/foundation/lazy/layout/f0$b;", "Landroidx/compose/foundation/lazy/layout/t0;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ll2/b;", "constraints", "Landroidx/compose/foundation/lazy/layout/s0;", "prefetchMetrics", "<init>", "(Landroidx/compose/foundation/lazy/layout/r0;IJLandroidx/compose/foundation/lazy/layout/s0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "cancel", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/layout/u0;", "", "b", "(Landroidx/compose/foundation/lazy/layout/u0;)Z", "", "toString", "()Ljava/lang/String;", "", "average", "i", "(Landroidx/compose/foundation/lazy/layout/u0;J)Z", PhoneLaunchActivity.TAG, "g", "(J)V", "Landroidx/compose/foundation/lazy/layout/r0$a$a;", "Landroidx/compose/foundation/lazy/layout/r0;", "h", "()Landroidx/compose/foundation/lazy/layout/r0$a$a;", "I", "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/lazy/layout/s0;", "Landroidx/compose/ui/layout/l1$a;", "d", "Landroidx/compose/ui/layout/l1$a;", "precomposeHandle", "e", "Z", "isMeasured", "isCanceled", "hasResolvedNestedPrefetches", "Landroidx/compose/foundation/lazy/layout/r0$a$a;", "nestedPrefetchController", "isUrgent", "()Z", "isComposed", "isValid", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.layout.r0$a */
    public final class a implements C2160f0.b, InterfaceC2188t0 {

        /* renamed from: a, reason: from kotlin metadata */
        public final int index;

        /* renamed from: b, reason: from kotlin metadata */
        public final long constraints;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final C2186s0 prefetchMetrics;

        /* renamed from: d, reason: from kotlin metadata */
        public C3325l1.a precomposeHandle;

        /* renamed from: e, reason: from kotlin metadata */
        public boolean isMeasured;

        /* renamed from: f, reason: from kotlin metadata */
        public boolean isCanceled;

        /* renamed from: g, reason: from kotlin metadata */
        public boolean hasResolvedNestedPrefetches;

        /* renamed from: h, reason: from kotlin metadata */
        public C89100a nestedPrefetchController;

        /* renamed from: i, reason: from kotlin metadata */
        public boolean isUrgent;

        /* compiled from: LazyLayoutPrefetchState.kt */
        @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\"\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/r0$a$a;", "", "", "Landroidx/compose/foundation/lazy/layout/f0;", "states", "<init>", "(Landroidx/compose/foundation/lazy/layout/r0$a;Ljava/util/List;)V", "Landroidx/compose/foundation/lazy/layout/u0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/layout/u0;)Z", "Ljava/util/List;", "", "Landroidx/compose/foundation/lazy/layout/t0;", "b", "[Ljava/util/List;", "requestsByState", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "stateIndex", "d", "requestIndex", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.lazy.layout.r0$a$a, reason: collision with other inner class name */
        public final class C89100a {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final List<C2160f0> states;

            /* renamed from: b, reason: from kotlin metadata */
            @NotNull
            public final List<InterfaceC2188t0>[] requestsByState;

            /* renamed from: c, reason: from kotlin metadata */
            public int stateIndex;

            /* renamed from: d, reason: from kotlin metadata */
            public int requestIndex;

            public C89100a(@NotNull List<C2160f0> list) {
                this.states = list;
                this.requestsByState = new List[list.size()];
                if (list.isEmpty()) {
                    throw new IllegalArgumentException("NestedPrefetchController shouldn't be created with no states");
                }
            }

            /* renamed from: a */
            public final boolean m8197a(@NotNull InterfaceC2190u0 interfaceC2190u0) {
                if (this.stateIndex >= this.states.size()) {
                    return false;
                }
                if (a.this.isCanceled) {
                    throw new IllegalStateException("Should not execute nested prefetch on canceled request");
                }
                Trace.beginSection("compose:lazy:prefetch:nested");
                while (this.stateIndex < this.states.size()) {
                    try {
                        if (this.requestsByState[this.stateIndex] == null) {
                            if (interfaceC2190u0.mo8010a() <= 0) {
                                return true;
                            }
                            List<InterfaceC2188t0>[] listArr = this.requestsByState;
                            int i14 = this.stateIndex;
                            listArr[i14] = this.states.get(i14).m8056b();
                        }
                        List<InterfaceC2188t0> list = this.requestsByState[this.stateIndex];
                        Intrinsics.m123812g(list);
                        while (this.requestIndex < list.size()) {
                            if (list.get(this.requestIndex).mo8190b(interfaceC2190u0)) {
                                return true;
                            }
                            this.requestIndex++;
                        }
                        this.requestIndex = 0;
                        this.stateIndex++;
                    } finally {
                        Trace.endSection();
                    }
                }
                Unit unit = Unit.f159932a;
                return false;
            }
        }

        /* compiled from: LazyLayoutPrefetchState.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lp1/l1;", "it", "Lp1/k1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp1/l1;)Lp1/k1;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.lazy.layout.r0$a$b */
        public static final class b extends Lambda implements Function1<InterfaceC59283l1, EnumC59280k1> {

            /* renamed from: d */
            public final /* synthetic */ Ref.ObjectRef<List<C2160f0>> f10969d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref.ObjectRef<List<C2160f0>> objectRef) {
                super(1);
                this.f10969d = objectRef;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EnumC59280k1 invoke(@NotNull InterfaceC59283l1 interfaceC59283l1) {
                T tM123533t;
                Intrinsics.m123813h(interfaceC59283l1, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
                C2160f0 c2160f0M8222H1 = ((C2198y0) interfaceC59283l1).getPrefetchState();
                Ref.ObjectRef<List<C2160f0>> objectRef = this.f10969d;
                List<C2160f0> list = objectRef.f160328d;
                if (list != null) {
                    list.add(c2160f0M8222H1);
                    tM123533t = list;
                } else {
                    tM123533t = C41063f.m123533t(c2160f0M8222H1);
                }
                objectRef.f160328d = tM123533t;
                return EnumC59280k1.SkipSubtreeAndContinueTraversal;
            }
        }

        public /* synthetic */ a(C2184r0 c2184r0, int i14, long j14, C2186s0 c2186s0, DefaultConstructorMarker defaultConstructorMarker) {
            this(i14, j14, c2186s0);
        }

        @Override // androidx.compose.foundation.lazy.layout.C2160f0.b
        /* renamed from: a */
        public void mo8011a() {
            this.isUrgent = true;
        }

        @Override // androidx.compose.foundation.lazy.layout.InterfaceC2188t0
        /* renamed from: b */
        public boolean mo8190b(@NotNull InterfaceC2190u0 interfaceC2190u0) {
            if (!m8192e()) {
                return false;
            }
            Object objMo7895d = C2184r0.this.itemContentFactory.m8170d().invoke().mo7895d(this.index);
            if (!m8191d()) {
                if (!m8196i(interfaceC2190u0, (objMo7895d == null || !this.prefetchMetrics.m8204f().m6251a(objMo7895d)) ? this.prefetchMetrics.getAverageCompositionTimeNanos() : this.prefetchMetrics.m8204f().m6253c(objMo7895d))) {
                    return true;
                }
                C2186s0 c2186s0 = this.prefetchMetrics;
                long jNanoTime = System.nanoTime();
                Trace.beginSection("compose:lazy:prefetch:compose");
                try {
                    m8193f();
                    Unit unit = Unit.f159932a;
                    Trace.endSection();
                    long jNanoTime2 = System.nanoTime() - jNanoTime;
                    if (objMo7895d != null) {
                        c2186s0.m8204f().m6164p(objMo7895d, c2186s0.m8202d(jNanoTime2, c2186s0.m8204f().m6255e(objMo7895d, 0L)));
                    }
                    c2186s0.averageCompositionTimeNanos = c2186s0.m8202d(jNanoTime2, c2186s0.getAverageCompositionTimeNanos());
                } finally {
                }
            }
            if (!this.isUrgent) {
                if (!this.hasResolvedNestedPrefetches) {
                    if (interfaceC2190u0.mo8010a() <= 0) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        this.nestedPrefetchController = m8195h();
                        this.hasResolvedNestedPrefetches = true;
                        Unit unit2 = Unit.f159932a;
                    } finally {
                    }
                }
                C89100a c89100a = this.nestedPrefetchController;
                if (c89100a != null ? c89100a.m8197a(interfaceC2190u0) : false) {
                    return true;
                }
            }
            if (!this.isMeasured && !C42753b.m134731p(this.constraints)) {
                if (!m8196i(interfaceC2190u0, (objMo7895d == null || !this.prefetchMetrics.m8206h().m6251a(objMo7895d)) ? this.prefetchMetrics.getAverageMeasureTimeNanos() : this.prefetchMetrics.m8206h().m6253c(objMo7895d))) {
                    return true;
                }
                C2186s0 c2186s02 = this.prefetchMetrics;
                long jNanoTime3 = System.nanoTime();
                Trace.beginSection("compose:lazy:prefetch:measure");
                try {
                    m8194g(this.constraints);
                    Unit unit3 = Unit.f159932a;
                    Trace.endSection();
                    long jNanoTime4 = System.nanoTime() - jNanoTime3;
                    if (objMo7895d != null) {
                        c2186s02.m8206h().m6164p(objMo7895d, c2186s02.m8202d(jNanoTime4, c2186s02.m8206h().m6255e(objMo7895d, 0L)));
                    }
                    c2186s02.averageMeasureTimeNanos = c2186s02.m8202d(jNanoTime4, c2186s02.getAverageMeasureTimeNanos());
                } finally {
                }
            }
            return false;
        }

        @Override // androidx.compose.foundation.lazy.layout.C2160f0.b
        public void cancel() {
            if (this.isCanceled) {
                return;
            }
            this.isCanceled = true;
            C3325l1.a aVar = this.precomposeHandle;
            if (aVar != null) {
                aVar.dispose();
            }
            this.precomposeHandle = null;
        }

        /* renamed from: d */
        public final boolean m8191d() {
            return this.precomposeHandle != null;
        }

        /* renamed from: e */
        public final boolean m8192e() {
            if (this.isCanceled) {
                return false;
            }
            int itemCount = C2184r0.this.itemContentFactory.m8170d().invoke().getItemCount();
            int i14 = this.index;
            return i14 >= 0 && i14 < itemCount;
        }

        /* renamed from: f */
        public final void m8193f() {
            if (!m8192e()) {
                throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performComposition()");
            }
            if (this.precomposeHandle != null) {
                throw new IllegalArgumentException("Request was already composed!");
            }
            InterfaceC2185s interfaceC2185sInvoke = C2184r0.this.itemContentFactory.m8170d().invoke();
            Object objMo7894c = interfaceC2185sInvoke.mo7894c(this.index);
            this.precomposeHandle = C2184r0.this.subcomposeLayoutState.m14118i(objMo7894c, C2184r0.this.itemContentFactory.m8168b(this.index, objMo7894c, interfaceC2185sInvoke.mo7895d(this.index)));
        }

        /* renamed from: g */
        public final void m8194g(long constraints) {
            if (this.isCanceled) {
                throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()");
            }
            if (this.isMeasured) {
                throw new IllegalArgumentException("Request was already measured!");
            }
            this.isMeasured = true;
            C3325l1.a aVar = this.precomposeHandle;
            if (aVar == null) {
                throw new IllegalArgumentException("performComposition() must be called before performMeasure()");
            }
            int iMo13955a = aVar.mo13955a();
            for (int i14 = 0; i14 < iMo13955a; i14++) {
                aVar.mo13957c(i14, constraints);
            }
        }

        /* renamed from: h */
        public final C89100a m8195h() {
            C3325l1.a aVar = this.precomposeHandle;
            if (aVar == null) {
                throw new IllegalArgumentException("Should precompose before resolving nested prefetch states");
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            aVar.mo13956b("androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", new b(objectRef));
            List list = (List) objectRef.f160328d;
            if (list != null) {
                return new C89100a(list);
            }
            return null;
        }

        /* renamed from: i */
        public final boolean m8196i(InterfaceC2190u0 interfaceC2190u0, long j14) {
            long jMo8010a = interfaceC2190u0.mo8010a();
            return (this.isUrgent && jMo8010a > 0) || j14 < jMo8010a;
        }

        @NotNull
        public String toString() {
            return "HandleAndRequestImpl { index = " + this.index + ", constraints = " + ((Object) C42753b.m134732q(this.constraints)) + ", isComposed = " + m8191d() + ", isMeasured = " + this.isMeasured + ", isCanceled = " + this.isCanceled + " }";
        }

        public a(int i14, long j14, C2186s0 c2186s0) {
            this.index = i14;
            this.constraints = j14;
            this.prefetchMetrics = c2186s0;
        }
    }

    public C2184r0(@NotNull C2181q c2181q, @NotNull C3325l1 c3325l1, @NotNull InterfaceC2192v0 interfaceC2192v0) {
        this.itemContentFactory = c2181q;
        this.subcomposeLayoutState = c3325l1;
        this.executor = interfaceC2192v0;
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC2188t0 m8187c(int index, long constraints, @NotNull C2186s0 prefetchMetrics) {
        return new a(this, index, constraints, prefetchMetrics, null);
    }

    @NotNull
    /* renamed from: d */
    public final C2160f0.b m8188d(int index, long constraints, @NotNull C2186s0 prefetchMetrics) {
        a aVar = new a(this, index, constraints, prefetchMetrics, null);
        this.executor.mo8007a(aVar);
        return aVar;
    }
}
