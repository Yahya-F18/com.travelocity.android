package s72;

import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.InterfaceC2204q;
import androidx.compose.foundation.lazy.LazyListState;
import aw3.C5608k;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.google.gson.C19427e;
import com.p063eg.clickstream.serde.Key;
import du3.C23268a;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53493s2;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: TrackingExtensions.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\b\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t\u001aN\u0010\u0013\u001a\u00020\u0003\"\u0004\b\u0000\u0010\n*\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014\u001aH\u0010\u0015\u001a\u00020\u0003\"\u0004\b\u0000\u0010\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\u0011H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a)\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u001f*\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b \u0010!\u001a\u0019\u0010$\u001a\u00020\u0003*\u00020\u00002\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%\u001a\u0011\u0010'\u001a\u00020\u0001*\u00020&¢\u0006\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Ltz2/v;", "Lke/l;", "analytics", "", "l", "(Ltz2/v;Lke/l;)V", "Lmd0/vr0;", "eventTypeOverride", "m", "(Ltz2/v;Lke/l;Lmd0/vr0;)V", "T", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "", "visiblePageCount", "", "items", "Lkotlin/Function1;", "getImpressionAnalytics", "g", "(Ltz2/v;Landroidx/compose/foundation/lazy/LazyListState;ILjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Landroidx/compose/foundation/lazy/LazyListState;ILjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "state", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/lazy/LazyListState;)I", "Ls72/s;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls72/s;)Ljava/lang/String;", Key.EVENTS, "", "i", "(Ls72/s;Ljava/lang/String;)Ljava/util/Map;", "Lke/n;", "impression", "n", "(Ltz2/v;Lke/n;)V", "Lke/m4;", "k", "(Lke/m4;)Lke/l;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s72.r */
/* loaded from: classes19.dex */
public final class C68042r {

    /* compiled from: TrackingExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s72.r$a */
    public static final class a<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ Ref.BooleanRef f272083d;

        /* renamed from: e */
        public final /* synthetic */ Ref.IntRef f272084e;

        /* renamed from: f */
        public final /* synthetic */ int f272085f;

        /* renamed from: g */
        public final /* synthetic */ List<T> f272086g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f272087h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Ref.BooleanRef booleanRef, Ref.IntRef intRef, int i14, List<? extends T> list, Function1<? super Integer, Unit> function1) {
            this.f272083d = booleanRef;
            this.f272084e = intRef;
            this.f272085f = i14;
            this.f272086g = list;
            this.f272087h = function1;
        }

        /* renamed from: a */
        public final Object m213552a(int i14, Continuation<? super Unit> continuation) {
            Ref.BooleanRef booleanRef = this.f272083d;
            if (booleanRef.f160321d) {
                int i15 = 0;
                booleanRef.f160321d = false;
                Ref.IntRef intRef = this.f272084e;
                int i16 = this.f272085f;
                if (i14 > i16) {
                    i14 = i16 - 1;
                }
                intRef.f160326d = i14;
                int iMin = Math.min(i14, C41063f.m123529p(this.f272086g));
                if (iMin >= 0) {
                    while (true) {
                        this.f272087h.invoke(Boxing.m123672d(i15));
                        if (i15 == iMin) {
                            break;
                        }
                        i15++;
                    }
                }
            } else if (i14 > this.f272084e.f160326d) {
                this.f272087h.invoke(Boxing.m123672d(i14));
                this.f272084e.f160326d = i14;
            }
            return Unit.f159932a;
        }

        @Override // aw3.InterfaceC5606j
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return m213552a(((Number) obj).intValue(), continuation);
        }
    }

    /* compiled from: TrackingExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: s72.r$b */
    public static final class b<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ Ref.BooleanRef f272088d;

        /* renamed from: e */
        public final /* synthetic */ Ref.IntRef f272089e;

        /* renamed from: f */
        public final /* synthetic */ int f272090f;

        /* renamed from: g */
        public final /* synthetic */ List<T> f272091g;

        /* renamed from: h */
        public final /* synthetic */ Function1<T, ClientSideAnalytics> f272092h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f272093i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Ref.BooleanRef booleanRef, Ref.IntRef intRef, int i14, List<? extends T> list, Function1<? super T, ClientSideAnalytics> function1, InterfaceC74590v interfaceC74590v) {
            this.f272088d = booleanRef;
            this.f272089e = intRef;
            this.f272090f = i14;
            this.f272091g = list;
            this.f272092h = function1;
            this.f272093i = interfaceC74590v;
        }

        /* renamed from: a */
        public final Object m213553a(int i14, Continuation<? super Unit> continuation) {
            Ref.BooleanRef booleanRef = this.f272088d;
            if (booleanRef.f160321d) {
                int i15 = 0;
                booleanRef.f160321d = false;
                Ref.IntRef intRef = this.f272089e;
                int i16 = this.f272090f;
                if (i14 > i16) {
                    i14 = i16 - 1;
                }
                intRef.f160326d = i14;
                int iMin = Math.min(i14, C41063f.m123529p(this.f272091g));
                if (iMin >= 0) {
                    while (true) {
                        ClientSideAnalytics clientSideAnalytics = (ClientSideAnalytics) this.f272092h.invoke(this.f272091g.get(i15));
                        if (clientSideAnalytics != null) {
                            C68042r.m213549l(this.f272093i, clientSideAnalytics);
                        }
                        if (i15 == iMin) {
                            break;
                        }
                        i15++;
                    }
                }
            } else if (i14 > this.f272089e.f160326d) {
                ClientSideAnalytics clientSideAnalytics2 = (ClientSideAnalytics) this.f272092h.invoke(this.f272091g.get(i14));
                if (clientSideAnalytics2 != null) {
                    C68042r.m213549l(this.f272093i, clientSideAnalytics2);
                }
                this.f272089e.f160326d = i14;
            }
            return Unit.f159932a;
        }

        @Override // aw3.InterfaceC5606j
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return m213553a(((Number) obj).intValue(), continuation);
        }
    }

    /* renamed from: c */
    public static final String m213540c(UISPrimePageIdentity uISPrimePageIdentity) {
        if (uISPrimePageIdentity != null) {
            try {
                return new C19427e().m53917x(uISPrimePageIdentity);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: d */
    public static final <T> Object m213541d(@NotNull final LazyListState lazyListState, int i14, @NotNull List<? extends T> list, @NotNull Function1<? super Integer, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.f160321d = true;
        Object objCollect = C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: s72.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(C68042r.m213542e(lazyListState));
            }
        })).collect(new a(booleanRef, intRef, i14, list, function1), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* renamed from: e */
    public static final int m213542e(LazyListState lazyListState) {
        return m213543f(lazyListState);
    }

    /* renamed from: f */
    public static final int m213543f(LazyListState lazyListState) {
        InterfaceC2204q interfaceC2204qM7718t = lazyListState.m7718t();
        List<InterfaceC2135l> listMo7673h = interfaceC2204qM7718t.mo7673h();
        if (listMo7673h.isEmpty()) {
            return -1;
        }
        InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.m123304G0(listMo7673h);
        int index = interfaceC2135l.getIndex();
        return interfaceC2135l.getOffset() + interfaceC2135l.getSize() > interfaceC2204qM7718t.mo7674i() ? index - 1 : index;
    }

    /* renamed from: g */
    public static final <T> Object m213544g(@NotNull InterfaceC74590v interfaceC74590v, @NotNull final LazyListState lazyListState, int i14, @NotNull List<? extends T> list, @NotNull Function1<? super T, ClientSideAnalytics> function1, @NotNull Continuation<? super Unit> continuation) {
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.f160321d = true;
        Object objCollect = C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: s72.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(C68042r.m213545h(lazyListState));
            }
        })).collect(new b(booleanRef, intRef, i14, list, function1, interfaceC74590v), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* renamed from: h */
    public static final int m213545h(LazyListState lazyListState) {
        return m213543f(lazyListState);
    }

    @NotNull
    /* renamed from: i */
    public static final Map<String, String> m213546i(UISPrimePageIdentity uISPrimePageIdentity, @NotNull String events) {
        Intrinsics.checkNotNullParameter(events, "events");
        String strM213540c = m213540c(uISPrimePageIdentity);
        return strM213540c != null ? C41077t.m123594n(TuplesKt.m122991a(RewardsTrackingProviderFactoryKt.EVENTS, events), TuplesKt.m122991a(RewardsTrackingProviderFactoryKt.PAGE_IDENTITY, strM213540c)) : C41077t.m123590j();
    }

    /* renamed from: j */
    public static /* synthetic */ Map m213547j(UISPrimePageIdentity uISPrimePageIdentity, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "analytics.login_banner_tracking";
        }
        return m213546i(uISPrimePageIdentity, str);
    }

    @NotNull
    /* renamed from: k */
    public static final ClientSideAnalytics m213548k(@NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "<this>");
        return new ClientSideAnalytics(uisPrimeClientSideAnalytics.getLinkName(), uisPrimeClientSideAnalytics.getReferrerId(), null);
    }

    /* renamed from: l */
    public static final void m213549l(@NotNull InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        m213550m(interfaceC74590v, clientSideAnalytics, clientSideAnalytics != null ? clientSideAnalytics.getEventType() : null);
    }

    /* renamed from: m */
    public static final void m213550m(@NotNull InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, vr0 vr0Var) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        if (clientSideAnalytics == null || StringsKt.m130339n0(clientSideAnalytics.getReferrerId())) {
            return;
        }
        InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), vr0Var != null ? vr0Var.getRawValue() : null, null, 8, null);
    }

    /* renamed from: n */
    public static final void m213551n(@NotNull InterfaceC74590v interfaceC74590v, @NotNull ClientSideImpressionEventAnalytics impression) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(impression, "impression");
        InterfaceC74590v.a.m234672f(interfaceC74590v, impression.getReferrerId(), impression.getEvent(), vr0.f205001h.getRawValue(), null, 8, null);
    }
}
