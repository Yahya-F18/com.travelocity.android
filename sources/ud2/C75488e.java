package ud2;

import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import cd2.AbstractC7937n1;
import cd2.LodgingCardData;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p760y0.SnapshotStateList;
import rz2.C66903q;
import s72.C68042r;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ud2.C75488e;
import xv3.InterfaceC84103o0;

/* compiled from: LodgingListingCardImpressionAnalytics.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u001a%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\u000b²\u0006\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "listState", "Ly0/v;", "Lcd2/n1;", "propertiesList", "", "b", "(Landroidx/compose/foundation/lazy/LazyListState;Ly0/v;Landroidx/compose/runtime/a;I)V", "", "", "previousIndexes", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ud2.e */
/* loaded from: classes19.dex */
public final class C75488e {

    /* compiled from: LodgingListingCardImpressionAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.analytics.LodgingListingCardImpressionAnalyticsKt$LodgingCardImpressionAnalytics$1$1", m123675f = "LodgingListingCardImpressionAnalytics.kt", m123676l = {39}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ud2.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f305677d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f305678e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<List<Integer>> f305679f;

        /* renamed from: g */
        public final /* synthetic */ SnapshotStateList<AbstractC7937n1> f305680g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f305681h;

        /* compiled from: LodgingListingCardImpressionAnalytics.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ud2.e$a$a, reason: collision with other inner class name */
        public static final class C90182a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ SnapshotStateList<AbstractC7937n1> f305682d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f305683e;

            public C90182a(SnapshotStateList<AbstractC7937n1> snapshotStateList, InterfaceC74590v interfaceC74590v) {
                this.f305682d = snapshotStateList;
                this.f305683e = interfaceC74590v;
            }

            /* renamed from: c */
            public static final LodgingCard.ImpressionAnalytics m236677c(SnapshotStateList snapshotStateList, int i14) {
                LodgingCardData data;
                Object objX0 = CollectionsKt.m123365x0(snapshotStateList, i14);
                AbstractC7937n1.a aVar = objX0 instanceof AbstractC7937n1.a ? (AbstractC7937n1.a) objX0 : null;
                if (aVar == null || (data = aVar.getData()) == null) {
                    return null;
                }
                return data.getImpressionAnalytics();
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<Integer> list, Continuation<? super Unit> continuation) {
                Sequence sequenceH0 = CollectionsKt.m123333h0(list);
                final SnapshotStateList<AbstractC7937n1> snapshotStateList = this.f305682d;
                Sequence<LodgingCard.ImpressionAnalytics> sequenceM130122B = SequencesKt___SequencesKt.m130122B(sequenceH0, new Function1() { // from class: ud2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C75488e.a.C90182a.m236677c(snapshotStateList, ((Integer) obj).intValue());
                    }
                });
                InterfaceC74590v interfaceC74590v = this.f305683e;
                for (LodgingCard.ImpressionAnalytics impressionAnalytics : sequenceM130122B) {
                    String linkName = impressionAnalytics.getLinkName();
                    if (linkName != null && linkName.length() != 0) {
                        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(linkName, impressionAnalytics.getReferrerId(), vr0.f205001h));
                    }
                }
                return Unit.f159932a;
            }
        }

        /* compiled from: Emitters.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"R", "Law3/j;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.analytics.LodgingListingCardImpressionAnalyticsKt$LodgingCardImpressionAnalytics$1$1$invokeSuspend$$inlined$transform$1", m123675f = "LodgingListingCardImpressionAnalytics.kt", m123676l = {36}, m123677m = "invokeSuspend")
        /* renamed from: ud2.e$a$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC5606j<? super List<? extends Integer>>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f305684d;

            /* renamed from: e */
            public /* synthetic */ Object f305685e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC5604i f305686f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1 f305687g;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: ud2.e$a$b$a, reason: collision with other inner class name */
            public static final class C90183a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j<List<? extends Integer>> f305688d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC53449i1 f305689e;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.analytics.LodgingListingCardImpressionAnalyticsKt$LodgingCardImpressionAnalytics$1$1$invokeSuspend$$inlined$transform$1$1", m123675f = "LodgingListingCardImpressionAnalytics.kt", m123676l = {42}, m123677m = "emit")
                /* renamed from: ud2.e$a$b$a$a, reason: collision with other inner class name */
                public static final class C90184a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f305690d;

                    /* renamed from: e */
                    public int f305691e;

                    public C90184a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f305690d = obj;
                        this.f305691e |= Integer.MIN_VALUE;
                        return C90183a.this.emit(null, this);
                    }
                }

                public C90183a(InterfaceC5606j interfaceC5606j, InterfaceC53449i1 interfaceC53449i1) {
                    this.f305689e = interfaceC53449i1;
                    this.f305688d = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(T r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof ud2.C75488e.a.b.C90183a.C90184a
                        if (r0 == 0) goto L13
                        r0 = r7
                        ud2.e$a$b$a$a r0 = (ud2.C75488e.a.b.C90183a.C90184a) r0
                        int r1 = r0.f305691e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f305691e = r1
                        goto L18
                    L13:
                        ud2.e$a$b$a$a r0 = new ud2.e$a$b$a$a
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.f305690d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f305691e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L5e
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j<java.util.List<? extends java.lang.Integer>> r7 = r5.f305688d
                        java.util.List r6 = (java.util.List) r6
                        r2 = r6
                        java.lang.Iterable r2 = (java.lang.Iterable) r2
                        n0.i1 r4 = r5.f305689e
                        java.util.List r4 = ud2.C75488e.m236672f(r4)
                        java.lang.Iterable r4 = (java.lang.Iterable) r4
                        java.util.List r2 = kotlin.collections.CollectionsKt.m123315R0(r2, r4)
                        r4 = r2
                        java.util.Collection r4 = (java.util.Collection) r4
                        boolean r4 = r4.isEmpty()
                        if (r4 != 0) goto L5e
                        n0.i1 r5 = r5.f305689e
                        ud2.C75488e.m236673g(r5, r6)
                        r0.f305691e = r3
                        java.lang.Object r5 = r7.emit(r2, r0)
                        if (r5 != r1) goto L5e
                        return r1
                    L5e:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ud2.C75488e.a.b.C90183a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC5604i interfaceC5604i, Continuation continuation, InterfaceC53449i1 interfaceC53449i1) {
                super(2, continuation);
                this.f305686f = interfaceC5604i;
                this.f305687g = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.f305686f, continuation, this.f305687g);
                bVar.f305685e = obj;
                return bVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC5606j<? super List<? extends Integer>> interfaceC5606j, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f305684d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f305685e;
                    InterfaceC5604i interfaceC5604i = this.f305686f;
                    C90183a c90183a = new C90183a(interfaceC5606j, this.f305687g);
                    this.f305684d = 1;
                    if (interfaceC5604i.collect(c90183a, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LazyListState lazyListState, InterfaceC53449i1<List<Integer>> interfaceC53449i1, SnapshotStateList<AbstractC7937n1> snapshotStateList, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f305678e = lazyListState;
            this.f305679f = interfaceC53449i1;
            this.f305680g = snapshotStateList;
            this.f305681h = interfaceC74590v;
        }

        /* renamed from: n */
        public static final List m236675n(LazyListState lazyListState) {
            List<InterfaceC2135l> listMo7673h = lazyListState.m7718t().mo7673h();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listMo7673h, 10));
            Iterator<T> it = listMo7673h.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((InterfaceC2135l) it.next()).getIndex()));
            }
            return arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f305678e, this.f305679f, this.f305680g, this.f305681h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f305677d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final LazyListState lazyListState = this.f305678e;
                InterfaceC5604i interfaceC5604iM25659J = C5608k.m25659J(new b(C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: ud2.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C75488e.a.m236675n(lazyListState);
                    }
                })), null, this.f305679f));
                C90182a c90182a = new C90182a(this.f305680g, this.f305681h);
                this.f305677d = 1;
                if (interfaceC5604iM25659J.collect(c90182a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: b */
    public static final void m236668b(@NotNull LazyListState listState, @NotNull SnapshotStateList<AbstractC7937n1> propertiesList, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final LazyListState lazyListState;
        final SnapshotStateList<AbstractC7937n1> snapshotStateList;
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(propertiesList, "propertiesList");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(816955580);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(listState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(propertiesList) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            lazyListState = listState;
            snapshotStateList = propertiesList;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(816955580, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.analytics.LodgingCardImpressionAnalytics (LodgingListingCardImpressionAnalytics.kt:24)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(-954515716);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(C41063f.m123527n(), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-954512374);
            int i16 = i15 & 14;
            boolean zMo12203Q = (i16 == 4) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                lazyListState = listState;
                snapshotStateList = propertiesList;
                a aVar = new a(lazyListState, interfaceC53449i1, snapshotStateList, interfaceC74590vM234673a, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O2 = aVar;
            } else {
                lazyListState = listState;
                snapshotStateList = propertiesList;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(lazyListState, (Function2) objMo12199O2, interfaceC3048aMo12172C, i16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ud2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75488e.m236671e(lazyListState, snapshotStateList, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final List<Integer> m236669c(InterfaceC53449i1<List<Integer>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: d */
    public static final void m236670d(InterfaceC53449i1<List<Integer>> interfaceC53449i1, List<Integer> list) {
        interfaceC53449i1.setValue(list);
    }

    /* renamed from: e */
    public static final Unit m236671e(LazyListState lazyListState, SnapshotStateList snapshotStateList, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m236668b(lazyListState, snapshotStateList, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
