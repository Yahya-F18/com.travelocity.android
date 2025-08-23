package com.expedia.bookings.services.lastActivitySignal;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import du3.C23268a;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p199e4.InterfaceC23924e;
import p278h4.AbstractC31320d;
import p278h4.C31317a;
import p278h4.C31322f;
import p278h4.C31323g;

/* compiled from: LastActivitySignalOfflineDataSource.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001c\b\u0007\u0012\u0011\u0010\u0005\u001a\r\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J&\u0010\u0016\u001a\u00020\u00122\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\r2\u0006\u0010\u0015\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0005\u001a\r\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalOfflineDataSourceImpl;", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalOfflineDataSource;", "Le4/e;", "Lh4/d;", "Lkotlin/jvm/JvmSuppressWildcards;", "dataStore", "<init>", "(Le4/e;)V", "", Element.JSON_PROPERTY_KEY, "Lh4/d$a;", "stringKey", "(Ljava/lang/String;)Lh4/d$a;", "", "Law3/i;", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataModel;", "load", "(Ljava/util/List;)Law3/i;", "", "clearAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data", "save", "(Ljava/util/List;Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Le4/e;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LastActivitySignalOfflineDataSourceImpl implements LastActivitySignalOfflineDataSource {

    @NotNull
    private final InterfaceC23924e<AbstractC31320d> dataStore;

    /* compiled from: LastActivitySignalOfflineDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lh4/a;", "it", "", "<anonymous>", "(Lh4/a;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$clearAll$2", m123675f = "LastActivitySignalOfflineDataSource.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$clearAll$2 */
    public static final class C125542 extends SuspendLambda implements Function2<C31317a, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C125542(Continuation<? super C125542> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C125542 c125542 = new C125542(continuation);
            c125542.L$0 = obj;
            return c125542;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C31317a c31317a, Continuation<? super Unit> continuation) {
            return ((C125542) create(c31317a, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ((C31317a) this.L$0).m93313f();
            return Unit.f159932a;
        }
    }

    /* compiled from: LastActivitySignalOfflineDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lh4/a;", "it", "", "<anonymous>", "(Lh4/a;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$delete$2", m123675f = "LastActivitySignalOfflineDataSource.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$delete$2 */
    public static final class C125552 extends SuspendLambda implements Function2<C31317a, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $key;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C125552(String str, Continuation<? super C125552> continuation) {
            super(2, continuation);
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C125552 c125552 = LastActivitySignalOfflineDataSourceImpl.this.new C125552(this.$key, continuation);
            c125552.L$0 = obj;
            return c125552;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C31317a c31317a, Continuation<? super Unit> continuation) {
            return ((C125552) create(c31317a, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ((C31317a) this.L$0).m93316i(LastActivitySignalOfflineDataSourceImpl.this.stringKey(this.$key));
            return Unit.f159932a;
        }
    }

    /* compiled from: LastActivitySignalOfflineDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataModel;", "", "exception", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$load$2", m123675f = "LastActivitySignalOfflineDataSource.kt", m123676l = {52}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$load$2 */
    public static final class C125562 extends SuspendLambda implements Function3<InterfaceC5606j<? super LastActivitySignalDataModel>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C125562(Continuation<? super C125562> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super LastActivitySignalDataModel> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C125562 c125562 = new C125562(continuation);
            c125562.L$0 = interfaceC5606j;
            c125562.L$1 = th4;
            return c125562.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                Throwable th4 = (Throwable) this.L$1;
                if (!(th4 instanceof IOException)) {
                    throw th4;
                }
                this.L$0 = null;
                this.label = 1;
                if (interfaceC5606j.emit(null, this) == objM68194g) {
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

    /* compiled from: LastActivitySignalOfflineDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lh4/a;", "preferences", "", "<anonymous>", "(Lh4/a;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$save$2", m123675f = "LastActivitySignalOfflineDataSource.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$save$2 */
    public static final class C125572 extends SuspendLambda implements Function2<C31317a, Continuation<? super Unit>, Object> {
        final /* synthetic */ LastActivitySignalDataModel $data;
        final /* synthetic */ List<String> $key;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C125572(List<String> list, LastActivitySignalDataModel lastActivitySignalDataModel, Continuation<? super C125572> continuation) {
            super(2, continuation);
            this.$key = list;
            this.$data = lastActivitySignalDataModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C125572 c125572 = LastActivitySignalOfflineDataSourceImpl.this.new C125572(this.$key, this.$data, continuation);
            c125572.L$0 = obj;
            return c125572;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C31317a c31317a, Continuation<? super Unit> continuation) {
            return ((C125572) create(c31317a, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C31317a c31317a = (C31317a) this.L$0;
            c31317a.m93317j(LastActivitySignalOfflineDataSourceImpl.this.stringKey(this.$key.get(0)), this.$data.getSignal());
            c31317a.m93317j(LastActivitySignalOfflineDataSourceImpl.this.stringKey(this.$key.get(1)), String.valueOf(this.$data.getExpiryTimestamp()));
            c31317a.m93317j(LastActivitySignalOfflineDataSourceImpl.this.stringKey(this.$key.get(2)), this.$data.getExpediaUserId());
            return Unit.f159932a;
        }
    }

    public LastActivitySignalOfflineDataSourceImpl(@NotNull InterfaceC23924e<AbstractC31320d> dataStore) {
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.dataStore = dataStore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC31320d.a<String> stringKey(String key) {
        return C31322f.m93334f(key);
    }

    @Override // com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSource
    public Object clearAll(@NotNull Continuation<? super Unit> continuation) {
        Object objM93336a = C31323g.m93336a(this.dataStore, new C125542(null), continuation);
        return objM93336a == C23268a.m68194g() ? objM93336a : Unit.f159932a;
    }

    @Override // com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSource
    public Object delete(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objM93336a = C31323g.m93336a(this.dataStore, new C125552(str, null), continuation);
        return objM93336a == C23268a.m68194g() ? objM93336a : Unit.f159932a;
    }

    @Override // com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSource
    @NotNull
    public InterfaceC5604i<LastActivitySignalDataModel> load(@NotNull final List<String> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        final InterfaceC5604i<AbstractC31320d> data = this.dataStore.getData();
        return C5608k.m25707t(C5608k.m25688g(new InterfaceC5604i<LastActivitySignalDataModel>() { // from class: com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$load$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$load$$inlined$map$1$2 */
            public static final class C125532<T> implements InterfaceC5606j {
                final /* synthetic */ List $key$inlined;
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ LastActivitySignalOfflineDataSourceImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$load$$inlined$map$1$2", m123675f = "LastActivitySignalOfflineDataSource.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$load$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C125532.this.emit(null, this);
                    }
                }

                public C125532(InterfaceC5606j interfaceC5606j, LastActivitySignalOfflineDataSourceImpl lastActivitySignalOfflineDataSourceImpl, List list) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = lastActivitySignalOfflineDataSourceImpl;
                    this.$key$inlined = list;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                    /*
                        r7 = this;
                        boolean r0 = r9 instanceof com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$load$$inlined$map$1.C125532.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r9
                        com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$load$$inlined$map$1$2$1 r0 = (com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$load$$inlined$map$1.C125532.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$load$$inlined$map$1$2$1 r0 = new com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$load$$inlined$map$1$2$1
                        r0.<init>(r9)
                    L18:
                        java.lang.Object r9 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r9)
                        goto L8c
                    L29:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L31:
                        kotlin.ResultKt.m122984b(r9)
                        aw3.j r9 = r7.$this_unsafeFlow
                        h4.d r8 = (p278h4.AbstractC31320d) r8
                        com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl r2 = r7.this$0
                        java.util.List r4 = r7.$key$inlined
                        r5 = 0
                        java.lang.Object r4 = r4.get(r5)
                        java.lang.String r4 = (java.lang.String) r4
                        h4.d$a r2 = com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl.access$stringKey(r2, r4)
                        java.lang.Object r2 = r8.mo93311b(r2)
                        java.lang.String r2 = (java.lang.String) r2
                        com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl r4 = r7.this$0
                        java.util.List r5 = r7.$key$inlined
                        java.lang.Object r5 = r5.get(r3)
                        java.lang.String r5 = (java.lang.String) r5
                        h4.d$a r4 = com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl.access$stringKey(r4, r5)
                        java.lang.Object r4 = r8.mo93311b(r4)
                        java.lang.String r4 = (java.lang.String) r4
                        com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl r5 = r7.this$0
                        java.util.List r7 = r7.$key$inlined
                        r6 = 2
                        java.lang.Object r7 = r7.get(r6)
                        java.lang.String r7 = (java.lang.String) r7
                        h4.d$a r7 = com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl.access$stringKey(r5, r7)
                        java.lang.Object r7 = r8.mo93311b(r7)
                        java.lang.String r7 = (java.lang.String) r7
                        if (r2 == 0) goto L82
                        if (r4 == 0) goto L82
                        if (r7 == 0) goto L82
                        com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataModel r8 = new com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataModel
                        r8.<init>(r7, r2, r4)
                        goto L83
                    L82:
                        r8 = 0
                    L83:
                        r0.label = r3
                        java.lang.Object r7 = r9.emit(r8, r0)
                        if (r7 != r1) goto L8c
                        return r1
                    L8c:
                        kotlin.Unit r7 = kotlin.Unit.f159932a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl$load$$inlined$map$1.C125532.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super LastActivitySignalDataModel> interfaceC5606j, Continuation continuation) {
                Object objCollect = data.collect(new C125532(interfaceC5606j, this, key), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, new C125562(null)));
    }

    @Override // com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSource
    public Object save(@NotNull List<String> list, @NotNull LastActivitySignalDataModel lastActivitySignalDataModel, @NotNull Continuation<? super Unit> continuation) {
        Object objM93336a = C31323g.m93336a(this.dataStore, new C125572(list, lastActivitySignalDataModel, null), continuation);
        return objM93336a == C23268a.m68194g() ? objM93336a : Unit.f159932a;
    }
}
