package androidx.compose.foundation.lazy.layout;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyLayoutPrefetchState.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0016\u0014B0\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u001b\b\u0002\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\nJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R'\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\b\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010$\u001a\u0004\u0018\u00010\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010 \u001a\u0004\b\u001c\u0010!\"\u0004\b\"\u0010#\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/f0;", "", "Landroidx/compose/foundation/lazy/layout/v0;", "prefetchScheduler", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/layout/p0;", "", "Lkotlin/ExtensionFunctionType;", "onNestedPrefetch", "<init>", "(Landroidx/compose/foundation/lazy/layout/v0;Lkotlin/jvm/functions/Function1;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ll2/b;", "constraints", "Landroidx/compose/foundation/lazy/layout/f0$b;", "e", "(IJ)Landroidx/compose/foundation/lazy/layout/f0$b;", "", "Landroidx/compose/foundation/lazy/layout/t0;", "b", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/layout/v0;", "d", "()Landroidx/compose/foundation/lazy/layout/v0;", "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/foundation/lazy/layout/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/lazy/layout/s0;", "prefetchMetrics", "Landroidx/compose/foundation/lazy/layout/r0;", "Landroidx/compose/foundation/lazy/layout/r0;", "()Landroidx/compose/foundation/lazy/layout/r0;", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/lazy/layout/r0;)V", "prefetchHandleProvider", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.layout.f0 */
/* loaded from: classes.dex */
public final class C2160f0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final InterfaceC2192v0 prefetchScheduler;

    /* renamed from: b, reason: from kotlin metadata */
    public final Function1<InterfaceC2180p0, Unit> onNestedPrefetch;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C2186s0 prefetchMetrics;

    /* renamed from: d, reason: from kotlin metadata */
    public C2184r0 prefetchHandleProvider;

    /* compiled from: LazyLayoutPrefetchState.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/f0$a;", "Landroidx/compose/foundation/lazy/layout/p0;", "<init>", "(Landroidx/compose/foundation/lazy/layout/f0;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "Ll2/b;", "constraints", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IJ)V", "", "Landroidx/compose/foundation/lazy/layout/t0;", "Ljava/util/List;", "_requests", "", "b", "()Ljava/util/List;", "requests", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.layout.f0$a */
    public final class a implements InterfaceC2180p0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final List<InterfaceC2188t0> _requests = new ArrayList();

        public a() {
        }

        @Override // androidx.compose.foundation.lazy.layout.InterfaceC2180p0
        /* renamed from: a */
        public void mo8061a(int index) {
            m8063c(index, C2162g0.f10823a);
        }

        @NotNull
        /* renamed from: b */
        public final List<InterfaceC2188t0> m8062b() {
            return this._requests;
        }

        /* renamed from: c */
        public void m8063c(int index, long constraints) {
            C2184r0 prefetchHandleProvider = C2160f0.this.getPrefetchHandleProvider();
            if (prefetchHandleProvider == null) {
                return;
            }
            this._requests.add(prefetchHandleProvider.m8187c(index, constraints, C2160f0.this.prefetchMetrics));
        }
    }

    /* compiled from: LazyLayoutPrefetchState.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004\u0082\u0001\u0002\u0006\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/f0$b;", "", "", "cancel", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/layout/b;", "Landroidx/compose/foundation/lazy/layout/r0$a;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.layout.f0$b */
    public interface b {
        /* renamed from: a */
        void mo8011a();

        void cancel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2160f0() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: b */
    public final List<InterfaceC2188t0> m8056b() {
        Function1<InterfaceC2180p0, Unit> function1 = this.onNestedPrefetch;
        if (function1 == null) {
            return C41063f.m123527n();
        }
        a aVar = new a();
        function1.invoke(aVar);
        return aVar.m8062b();
    }

    /* renamed from: c, reason: from getter */
    public final C2184r0 getPrefetchHandleProvider() {
        return this.prefetchHandleProvider;
    }

    /* renamed from: d, reason: from getter */
    public final InterfaceC2192v0 getPrefetchScheduler() {
        return this.prefetchScheduler;
    }

    @NotNull
    /* renamed from: e */
    public final b m8059e(int index, long constraints) {
        b bVarM8188d;
        C2184r0 c2184r0 = this.prefetchHandleProvider;
        return (c2184r0 == null || (bVarM8188d = c2184r0.m8188d(index, constraints, this.prefetchMetrics)) == null) ? C2151b.f10760a : bVarM8188d;
    }

    /* renamed from: f */
    public final void m8060f(C2184r0 c2184r0) {
        this.prefetchHandleProvider = c2184r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2160f0(InterfaceC2192v0 interfaceC2192v0, Function1<? super InterfaceC2180p0, Unit> function1) {
        this.prefetchScheduler = interfaceC2192v0;
        this.onNestedPrefetch = function1;
        this.prefetchMetrics = new C2186s0();
    }

    public /* synthetic */ C2160f0(InterfaceC2192v0 interfaceC2192v0, Function1 function1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : interfaceC2192v0, (i14 & 2) != 0 ? null : function1);
    }
}
