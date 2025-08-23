package androidx.compose.foundation.pager;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p723x0.C81223a;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;

/* compiled from: PagerState.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\rB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tR.\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/foundation/pager/b;", "Landroidx/compose/foundation/pager/PagerState;", "", "currentPage", "", "currentPageOffsetFraction", "Lkotlin/Function0;", "updatedPageCount", "<init>", "(IFLkotlin/jvm/functions/Function0;)V", "Ln0/i1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ln0/i1;", "setPageCountState", "(Ln0/i1;)V", "pageCountState", "getPageCount", "()I", "pageCount", "b", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.pager.b */
/* loaded from: classes.dex */
public final class C2276b extends PagerState {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    @NotNull
    public static final InterfaceC81233k<C2276b, ?> f11420c = C81223a.m256787a(a.f11422d, b.f11423d);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<Function0<Integer>> pageCountState;

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lx0/m;", "Landroidx/compose/foundation/pager/b;", "it", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Landroidx/compose/foundation/pager/b;)Ljava/util/List;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.pager.b$a */
    public static final class a extends Lambda implements Function2<InterfaceC81235m, C2276b, List<? extends Object>> {

        /* renamed from: d */
        public static final a f11422d = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Object> invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C2276b c2276b) {
            return C41063f.m123530q(Integer.valueOf(c2276b.getCurrentPage()), Float.valueOf(C41123b.m123978p(c2276b.getCurrentPageOffsetFraction(), -0.5f, 0.5f)), Integer.valueOf(c2276b.getPageCount()));
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "", "it", "Landroidx/compose/foundation/pager/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Landroidx/compose/foundation/pager/b;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.pager.b$b */
    public static final class b extends Lambda implements Function1<List, C2276b> {

        /* renamed from: d */
        public static final b f11423d = new b();

        /* compiled from: PagerState.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.pager.b$b$a */
        public static final class a extends Lambda implements Function0<Integer> {

            /* renamed from: d */
            public final /* synthetic */ List<Object> f11424d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<? extends Object> list) {
                super(0);
                this.f11424d = list;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                Object obj = this.f11424d.get(2);
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Int");
                return (Integer) obj;
            }
        }

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2276b invoke(@NotNull List<? extends Object> list) {
            Object obj = list.get(0);
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            Object obj2 = list.get(1);
            Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.Float");
            return new C2276b(iIntValue, ((Float) obj2).floatValue(), new a(list));
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/foundation/pager/b$c;", "", "<init>", "()V", "Lx0/k;", "Landroidx/compose/foundation/pager/b;", "Saver", "Lx0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx0/k;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.pager.b$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<C2276b, ?> m8541a() {
            return C2276b.f11420c;
        }

        public Companion() {
        }
    }

    public C2276b(int i14, float f14, @NotNull Function0<Integer> function0) {
        super(i14, f14);
        this.pageCountState = C53513x2.m167685f(function0, null, 2, null);
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC53449i1<Function0<Integer>> m8537c() {
        return this.pageCountState;
    }

    @Override // androidx.compose.foundation.pager.PagerState
    public int getPageCount() {
        return this.pageCountState.getValue().invoke().intValue();
    }
}
