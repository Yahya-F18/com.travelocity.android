package com.expedia.trips.local.itinbuilder;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.utils.GuestsPickerUtils;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripItinBuilderUserPreferencesDataSource.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ \u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/trips/local/itinbuilder/TripItinBuilderUserPreferencesDataSourceImpl;", "Lcom/expedia/trips/local/itinbuilder/TripItinBuilderUserPreferencesDataSource;", "Lcom/expedia/trips/local/itinbuilder/TripItineraryBuilderUserPreferencesDao;", "dao", "Lxv3/o0;", "scope", "<init>", "(Lcom/expedia/trips/local/itinbuilder/TripItineraryBuilderUserPreferencesDao;Lxv3/o0;)V", "", "clear", "()V", "", "userId", "tripId", "unsaveItinPreferences", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;", "preferences", "saveItinPreferences", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/i;", "tripItinBuilderUserPreferences", "(Ljava/lang/String;Ljava/lang/String;)Law3/i;", "fetchTripItinBuilderPreferences", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;", "Lcom/expedia/trips/local/itinbuilder/TripItineraryBuilderUserPreferencesDao;", "Lxv3/o0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripItinBuilderUserPreferencesDataSourceImpl implements TripItinBuilderUserPreferencesDataSource {
    public static final int $stable = 8;

    @NotNull
    private final TripItineraryBuilderUserPreferencesDao dao;

    @NotNull
    private final InterfaceC84103o0 scope;

    /* compiled from: TripItinBuilderUserPreferencesDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSourceImpl$clear$1", m123675f = "TripItinBuilderUserPreferencesDataSource.kt", m123676l = {46}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSourceImpl$clear$1 */
    public static final class C180631 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C180631(Continuation<? super C180631> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripItinBuilderUserPreferencesDataSourceImpl.this.new C180631(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                TripItineraryBuilderUserPreferencesDao tripItineraryBuilderUserPreferencesDao = TripItinBuilderUserPreferencesDataSourceImpl.this.dao;
                this.label = 1;
                if (tripItineraryBuilderUserPreferencesDao.clearItinBuilderPreferences(this) == objM68194g) {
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
            return ((C180631) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripItinBuilderUserPreferencesDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSourceImpl$saveItinPreferences$2", m123675f = "TripItinBuilderUserPreferencesDataSource.kt", m123676l = {GuestsPickerUtils.MAX_RAIL_SENIORS_AGE}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSourceImpl$saveItinPreferences$2 */
    public static final class C180642 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TripItinBuilderPreferences $preferences;
        final /* synthetic */ String $tripId;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C180642(String str, String str2, TripItinBuilderPreferences tripItinBuilderPreferences, Continuation<? super C180642> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$tripId = str2;
            this.$preferences = tripItinBuilderPreferences;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripItinBuilderUserPreferencesDataSourceImpl.this.new C180642(this.$userId, this.$tripId, this.$preferences, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                TripItineraryBuilderUserPreferencesDao tripItineraryBuilderUserPreferencesDao = TripItinBuilderUserPreferencesDataSourceImpl.this.dao;
                TripItinBuilderPreferencesEntity tripItinBuilderPreferencesEntity = new TripItinBuilderPreferencesEntity(this.$userId, this.$tripId, this.$preferences);
                this.label = 1;
                if (tripItineraryBuilderUserPreferencesDao.saveItinBuilderPreference(tripItinBuilderPreferencesEntity, this) == objM68194g) {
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
            return ((C180642) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripItinBuilderUserPreferencesDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSourceImpl$unsaveItinPreferences$2", m123675f = "TripItinBuilderUserPreferencesDataSource.kt", m123676l = {54}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSourceImpl$unsaveItinPreferences$2 */
    public static final class C180652 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $tripId;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C180652(String str, String str2, Continuation<? super C180652> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$tripId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripItinBuilderUserPreferencesDataSourceImpl.this.new C180652(this.$userId, this.$tripId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                TripItineraryBuilderUserPreferencesDao tripItineraryBuilderUserPreferencesDao = TripItinBuilderUserPreferencesDataSourceImpl.this.dao;
                String str = this.$userId;
                String str2 = this.$tripId;
                this.label = 1;
                if (tripItineraryBuilderUserPreferencesDao.unsaveItinBuilderPreference(str, str2, this) == objM68194g) {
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
            return ((C180652) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TripItinBuilderUserPreferencesDataSourceImpl(@NotNull TripItineraryBuilderUserPreferencesDao dao, @NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.dao = dao;
        this.scope = scope;
    }

    @Override // com.expedia.bookings.androidcommon.Clearable
    public void clear() {
        C84086k.m264625d(this.scope, null, null, new C180631(null), 3, null);
    }

    @Override // com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSource
    public TripItinBuilderPreferences fetchTripItinBuilderPreferences(@NotNull String userId, @NotNull String tripId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        TripItinBuilderPreferencesEntity tripItinBuilderPreferencesEntityFetchTripItinBuilderPreferences = this.dao.fetchTripItinBuilderPreferences(userId, tripId);
        if (tripItinBuilderPreferencesEntityFetchTripItinBuilderPreferences != null) {
            return tripItinBuilderPreferencesEntityFetchTripItinBuilderPreferences.getPreferences();
        }
        return null;
    }

    @Override // com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSource
    public Object saveItinPreferences(@NotNull String str, @NotNull String str2, @NotNull TripItinBuilderPreferences tripItinBuilderPreferences, @NotNull Continuation<? super Unit> continuation) {
        Object objM264606g = C84078i.m264606g(this.scope.getCoroutineContext(), new C180642(str, str2, tripItinBuilderPreferences, null), continuation);
        return objM264606g == C23268a.m68194g() ? objM264606g : Unit.f159932a;
    }

    @Override // com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSource
    @NotNull
    public InterfaceC5604i<TripItinBuilderPreferences> tripItinBuilderUserPreferences(@NotNull String userId, @NotNull String tripId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        final InterfaceC5604i<TripItinBuilderPreferencesEntity> interfaceC5604iTripItinBuilderPreferences = this.dao.tripItinBuilderPreferences(userId, tripId);
        return C5608k.m25663N(C5608k.m25707t(new InterfaceC5604i<TripItinBuilderPreferences>() { // from class: com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSourceImpl$tripItinBuilderUserPreferences$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSourceImpl$tripItinBuilderUserPreferences$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSourceImpl$tripItinBuilderUserPreferences$$inlined$map$1$2", m123675f = "TripItinBuilderUserPreferencesDataSource.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSourceImpl$tripItinBuilderUserPreferences$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.trips.local.itinbuilder.C18062x981e7011.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSourceImpl$tripItinBuilderUserPreferences$$inlined$map$1$2$1 r0 = (com.expedia.trips.local.itinbuilder.C18062x981e7011.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSourceImpl$tripItinBuilderUserPreferences$$inlined$map$1$2$1 r0 = new com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSourceImpl$tripItinBuilderUserPreferences$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.trips.local.itinbuilder.TripItinBuilderPreferencesEntity r5 = (com.expedia.trips.local.itinbuilder.TripItinBuilderPreferencesEntity) r5
                        if (r5 == 0) goto L3f
                        com.expedia.trips.local.itinbuilder.TripItinBuilderPreferences r5 = r5.getPreferences()
                        goto L40
                    L3f:
                        r5 = 0
                    L40:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.local.itinbuilder.C18062x981e7011.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super TripItinBuilderPreferences> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iTripItinBuilderPreferences.collect(new AnonymousClass2(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }), C84060e1.m264495b());
    }

    @Override // com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSource
    public Object unsaveItinPreferences(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation) {
        Object objM264606g = C84078i.m264606g(this.scope.getCoroutineContext(), new C180652(str, str2, null), continuation);
        return objM264606g == C23268a.m68194g() ? objM264606g : Unit.f159932a;
    }
}
