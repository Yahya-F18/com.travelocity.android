package com.expedia.profile.dashboard;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p199e4.InterfaceC23924e;
import p278h4.AbstractC31320d;
import p278h4.C31317a;
import p278h4.C31322f;
import p278h4.C31323g;

/* compiled from: ProfileDashboardOfflineDataSource.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001c\b\u0007\u0012\u0011\u0010\u0005\u001a\r\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000e2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0005\u001a\r\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/profile/dashboard/ProfileDashboardOfflineDataSourceImpl;", "Lcom/expedia/profile/dashboard/ProfileDashboardOfflineDataSource;", "Le4/e;", "Lh4/d;", "Lkotlin/jvm/JvmSuppressWildcards;", "dataStore", "<init>", "(Le4/e;)V", "", "userId", "Lh4/d$a;", "", Element.JSON_PROPERTY_KEY, "(Ljava/lang/String;)Lh4/d$a;", "Law3/i;", "load", "(Ljava/lang/String;)Law3/i;", "data", "", "save", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Le4/e;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProfileDashboardOfflineDataSourceImpl implements ProfileDashboardOfflineDataSource {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC23924e<AbstractC31320d> dataStore;

    /* compiled from: ProfileDashboardOfflineDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lh4/a;", "it", "", "<anonymous>", "(Lh4/a;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl$clearAll$2", m123675f = "ProfileDashboardOfflineDataSource.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl$clearAll$2 */
    public static final class C175702 extends SuspendLambda implements Function2<C31317a, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C175702(Continuation<? super C175702> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C175702 c175702 = new C175702(continuation);
            c175702.L$0 = obj;
            return c175702;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C31317a c31317a, Continuation<? super Unit> continuation) {
            return ((C175702) create(c31317a, continuation)).invokeSuspend(Unit.f159932a);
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

    /* compiled from: ProfileDashboardOfflineDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lh4/a;", "it", "", "<anonymous>", "(Lh4/a;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl$delete$2", m123675f = "ProfileDashboardOfflineDataSource.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl$delete$2 */
    public static final class C175712 extends SuspendLambda implements Function2<C31317a, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $key;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C175712(String str, Continuation<? super C175712> continuation) {
            super(2, continuation);
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C175712 c175712 = ProfileDashboardOfflineDataSourceImpl.this.new C175712(this.$key, continuation);
            c175712.L$0 = obj;
            return c175712;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C31317a c31317a, Continuation<? super Unit> continuation) {
            return ((C175712) create(c31317a, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ((C31317a) this.L$0).m93316i(ProfileDashboardOfflineDataSourceImpl.this.key(this.$key));
            return Unit.f159932a;
        }
    }

    /* compiled from: ProfileDashboardOfflineDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lh4/a;", "it", "", "<anonymous>", "(Lh4/a;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl$save$2", m123675f = "ProfileDashboardOfflineDataSource.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl$save$2 */
    public static final class C175722 extends SuspendLambda implements Function2<C31317a, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $data;
        final /* synthetic */ String $key;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C175722(String str, boolean z14, Continuation<? super C175722> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$data = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C175722 c175722 = ProfileDashboardOfflineDataSourceImpl.this.new C175722(this.$key, this.$data, continuation);
            c175722.L$0 = obj;
            return c175722;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C31317a c31317a, Continuation<? super Unit> continuation) {
            return ((C175722) create(c31317a, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ((C31317a) this.L$0).m93317j(ProfileDashboardOfflineDataSourceImpl.this.key(this.$key), Boxing.m123669a(this.$data));
            return Unit.f159932a;
        }
    }

    public ProfileDashboardOfflineDataSourceImpl(@NotNull InterfaceC23924e<AbstractC31320d> dataStore) {
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.dataStore = dataStore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC31320d.a<Boolean> key(String userId) {
        return C31322f.m93329a(userId);
    }

    @Override // com.expedia.bookings.services.repo.EGOfflineDataSource
    public Object clearAll(@NotNull Continuation<? super Unit> continuation) {
        Object objM93336a = C31323g.m93336a(this.dataStore, new C175702(null), continuation);
        return objM93336a == C23268a.m68194g() ? objM93336a : Unit.f159932a;
    }

    @Override // com.expedia.bookings.services.repo.EGOfflineDataSource
    public /* bridge */ /* synthetic */ Object delete(String str, Continuation continuation) {
        return delete2(str, (Continuation<? super Unit>) continuation);
    }

    @Override // com.expedia.bookings.services.repo.EGOfflineDataSource
    public /* bridge */ /* synthetic */ Object save(String str, Boolean bool, Continuation continuation) {
        return save(str, bool.booleanValue(), (Continuation<? super Unit>) continuation);
    }

    /* renamed from: delete, reason: avoid collision after fix types in other method */
    public Object delete2(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objM93336a = C31323g.m93336a(this.dataStore, new C175712(str, null), continuation);
        return objM93336a == C23268a.m68194g() ? objM93336a : Unit.f159932a;
    }

    @Override // com.expedia.bookings.services.repo.EGOfflineDataSource
    @NotNull
    public InterfaceC5604i<Boolean> load(@NotNull final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        final InterfaceC5604i<AbstractC31320d> data = this.dataStore.getData();
        return C5608k.m25707t(new InterfaceC5604i<Boolean>() { // from class: com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl$load$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl$load$$inlined$map$1$2 */
            public static final class C175692<T> implements InterfaceC5606j {
                final /* synthetic */ String $key$inlined;
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ ProfileDashboardOfflineDataSourceImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl$load$$inlined$map$1$2", m123675f = "ProfileDashboardOfflineDataSource.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl$load$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C175692.this.emit(null, this);
                    }
                }

                public C175692(InterfaceC5606j interfaceC5606j, ProfileDashboardOfflineDataSourceImpl profileDashboardOfflineDataSourceImpl, String str) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = profileDashboardOfflineDataSourceImpl;
                    this.$key$inlined = str;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl$load$$inlined$map$1.C175692.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl$load$$inlined$map$1$2$1 r0 = (com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl$load$$inlined$map$1.C175692.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl$load$$inlined$map$1$2$1 r0 = new com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl$load$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L4d
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r6 = r4.$this_unsafeFlow
                        h4.d r5 = (p278h4.AbstractC31320d) r5
                        com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl r2 = r4.this$0
                        java.lang.String r4 = r4.$key$inlined
                        h4.d$a r4 = com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl.access$key(r2, r4)
                        java.lang.Object r4 = r5.mo93311b(r4)
                        r0.label = r3
                        java.lang.Object r4 = r6.emit(r4, r0)
                        if (r4 != r1) goto L4d
                        return r1
                    L4d:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl$load$$inlined$map$1.C175692.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super Boolean> interfaceC5606j, Continuation continuation) {
                Object objCollect = data.collect(new C175692(interfaceC5606j, this, key), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    public Object save(@NotNull String str, boolean z14, @NotNull Continuation<? super Unit> continuation) {
        Object objM93336a = C31323g.m93336a(this.dataStore, new C175722(str, z14, null), continuation);
        return objM93336a == C23268a.m68194g() ? objM93336a : Unit.f159932a;
    }
}
