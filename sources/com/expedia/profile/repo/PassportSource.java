package com.expedia.profile.repo;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.utils.network.NetworkUtil;
import com.expedia.bookings.apollographql.AccountFormSubmitMutation;
import com.expedia.bookings.apollographql.Profile.GetPassportsInitialFormQuery;
import com.expedia.bookings.apollographql.type.GraphQLPairInput;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.profile.ProfileDataSource;
import com.expedia.profile.personalinfo.GQLFragmentSubmitSource;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46469e;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PassportSource.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ&\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J2\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/profile/repo/PassportSource;", "Lcom/expedia/profile/personalinfo/GQLFragmentSubmitSource;", "Lcom/expedia/bookings/services/profile/ProfileDataSource;", "dataSource", "Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;", "networkUtil", "Lcom/expedia/profile/repo/ResultProvider;", "resultProvider", "<init>", "(Lcom/expedia/bookings/services/profile/ProfileDataSource;Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;Lcom/expedia/profile/repo/ResultProvider;)V", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/m0;", "fetchData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "context", "fetch", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "actionContext", "", "Lcom/expedia/bookings/apollographql/type/GraphQLPairInput;", "graphQLPairInputs", "performSubmitAndGetComponent", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/profile/ProfileDataSource;", "Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;", "Lcom/expedia/profile/repo/ResultProvider;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PassportSource implements GQLFragmentSubmitSource {
    public static final int $stable = 8;

    @NotNull
    private final ProfileDataSource dataSource;

    @NotNull
    private final NetworkUtil networkUtil;

    @NotNull
    private final ResultProvider resultProvider;

    /* compiled from: PassportSource.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/m0;", "", "throwable", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.repo.PassportSource$fetch$3", m123675f = "PassportSource.kt", m123676l = {44}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.repo.PassportSource$fetch$3 */
    public static final class C177333 extends SuspendLambda implements Function3<InterfaceC5606j<? super EGResult<? extends InterfaceC46486m0>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C177333(Continuation<? super C177333> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super EGResult<? extends InterfaceC46486m0>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C177333 c177333 = PassportSource.this.new C177333(continuation);
            c177333.L$0 = interfaceC5606j;
            c177333.L$1 = th4;
            return c177333.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                EGResult<InterfaceC46486m0> exceptionResult = PassportSource.this.resultProvider.getExceptionResult((Throwable) this.L$1, "Initial PassportForm query failed.");
                this.L$0 = null;
                this.label = 1;
                if (interfaceC5606j.emit(exceptionResult, this) == objM68194g) {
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

    /* compiled from: PassportSource.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/m0;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.repo.PassportSource$performSubmitAndGetComponent$3", m123675f = "PassportSource.kt", m123676l = {80}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.repo.PassportSource$performSubmitAndGetComponent$3 */
    public static final class C177343 extends SuspendLambda implements Function3<InterfaceC5606j<? super EGResult<? extends InterfaceC46486m0>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C177343(Continuation<? super C177343> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super EGResult<? extends InterfaceC46486m0>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C177343 c177343 = PassportSource.this.new C177343(continuation);
            c177343.L$0 = interfaceC5606j;
            c177343.L$1 = th4;
            return c177343.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                EGResult<InterfaceC46486m0> exceptionResult = PassportSource.this.resultProvider.getExceptionResult((Throwable) this.L$1, "PassportForm submit failed.");
                this.L$0 = null;
                this.label = 1;
                if (interfaceC5606j.emit(exceptionResult, this) == objM68194g) {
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

    public PassportSource(@NotNull ProfileDataSource dataSource, @NotNull NetworkUtil networkUtil, @NotNull ResultProvider resultProvider) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(networkUtil, "networkUtil");
        Intrinsics.checkNotNullParameter(resultProvider, "resultProvider");
        this.dataSource = dataSource;
        this.networkUtil = networkUtil;
        this.resultProvider = resultProvider;
    }

    public final Object fetch(String str, @NotNull Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>> continuation) {
        if (!this.networkUtil.isOnline()) {
            return C5608k.m25661L(this.resultProvider.getNetworkOffline());
        }
        final InterfaceC5604i<C46469e<GetPassportsInitialFormQuery.Data>> passportForm = this.dataSource.getPassportForm(str);
        return C5608k.m25688g(new InterfaceC5604i<EGResult<? extends InterfaceC46486m0>>() { // from class: com.expedia.profile.repo.PassportSource$fetch$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.profile.repo.PassportSource$fetch$$inlined$map$1$2 */
            public static final class C177312<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ PassportSource this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.profile.repo.PassportSource$fetch$$inlined$map$1$2", m123675f = "PassportSource.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.profile.repo.PassportSource$fetch$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C177312.this.emit(null, this);
                    }
                }

                public C177312(InterfaceC5606j interfaceC5606j, PassportSource passportSource) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = passportSource;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
                    /*
                        r10 = this;
                        boolean r0 = r12 instanceof com.expedia.profile.repo.PassportSource$fetch$$inlined$map$1.C177312.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r12
                        com.expedia.profile.repo.PassportSource$fetch$$inlined$map$1$2$1 r0 = (com.expedia.profile.repo.PassportSource$fetch$$inlined$map$1.C177312.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.profile.repo.PassportSource$fetch$$inlined$map$1$2$1 r0 = new com.expedia.profile.repo.PassportSource$fetch$$inlined$map$1$2$1
                        r0.<init>(r12)
                    L18:
                        java.lang.Object r12 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.m122984b(r12)
                        goto Lb9
                    L2a:
                        java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                        java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                        r10.<init>(r11)
                        throw r10
                    L32:
                        kotlin.ResultKt.m122984b(r12)
                        aw3.j r12 = r10.$this_unsafeFlow
                        ma.e r11 = (ma.C46469e) r11
                        D extends ma.u0$a r2 = r11.data
                        com.expedia.bookings.apollographql.Profile.GetPassportsInitialFormQuery$Data r2 = (com.expedia.bookings.apollographql.Profile.GetPassportsInitialFormQuery.Data) r2
                        if (r2 == 0) goto L4a
                        com.expedia.bookings.apollographql.Profile.GetPassportsInitialFormQuery$PassportsForm r2 = r2.getPassportsForm()
                        if (r2 == 0) goto L4a
                        com.expedia.bookings.apollographql.fragment.ProfileAccountFormComponent r2 = r2.getProfileAccountFormComponent()
                        goto L4b
                    L4a:
                        r2 = 0
                    L4b:
                        if (r2 == 0) goto L5a
                        com.expedia.profile.repo.PassportSource r10 = r10.this$0
                        com.expedia.profile.repo.ResultProvider r10 = com.expedia.profile.repo.PassportSource.access$getResultProvider$p(r10)
                        java.lang.String r11 = "PassportForm query"
                        com.expedia.bookings.platformfeatures.result.EGResult r10 = r10.getSuccessResult(r2, r11)
                        goto Lb0
                    L5a:
                        com.apollographql.apollo.exception.ApolloException r2 = r11.exception
                        if (r2 == 0) goto L74
                        com.expedia.profile.repo.PassportSource r4 = r10.this$0
                        com.expedia.profile.repo.ResultProvider r4 = com.expedia.profile.repo.PassportSource.access$getResultProvider$p(r4)
                        java.lang.Throwable r5 = new java.lang.Throwable
                        r5.<init>(r2)
                        java.lang.String r2 = "Initial PassportForm query failed."
                        com.expedia.bookings.platformfeatures.result.EGResult r2 = r4.getExceptionResult(r5, r2)
                        if (r2 != 0) goto L72
                        goto L74
                    L72:
                        r10 = r2
                        goto Lb0
                    L74:
                        com.expedia.profile.repo.PassportSource r10 = r10.this$0
                        com.expedia.profile.repo.ResultProvider r4 = com.expedia.profile.repo.PassportSource.access$getResultProvider$p(r10)
                        java.util.List<ma.h0> r10 = r11.errors
                        if (r10 != 0) goto L82
                        java.util.List r10 = kotlin.collections.C41063f.m123527n()
                    L82:
                        java.lang.Iterable r10 = (java.lang.Iterable) r10
                        java.util.ArrayList r5 = new java.util.ArrayList
                        r11 = 10
                        int r11 = kotlin.collections.C41064g.m123540y(r10, r11)
                        r5.<init>(r11)
                        java.util.Iterator r10 = r10.iterator()
                    L93:
                        boolean r11 = r10.hasNext()
                        if (r11 == 0) goto La7
                        java.lang.Object r11 = r10.next()
                        ma.h0 r11 = (ma.Error) r11
                        java.lang.String r11 = r11.getMessage()
                        r5.add(r11)
                        goto L93
                    La7:
                        r8 = 4
                        r9 = 0
                        java.lang.String r6 = "Initial PassportForm query failed."
                        r7 = 0
                        com.expedia.bookings.platformfeatures.result.EGResult r10 = com.expedia.profile.repo.ResultProvider.getResponseErrorResult$default(r4, r5, r6, r7, r8, r9)
                    Lb0:
                        r0.label = r3
                        java.lang.Object r10 = r12.emit(r10, r0)
                        if (r10 != r1) goto Lb9
                        return r1
                    Lb9:
                        kotlin.Unit r10 = kotlin.Unit.f159932a
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.repo.PassportSource$fetch$$inlined$map$1.C177312.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends InterfaceC46486m0>> interfaceC5606j, Continuation continuation2) {
                Object objCollect = passportForm.collect(new C177312(interfaceC5606j, this), continuation2);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, new C177333(null));
    }

    @Override // com.expedia.profile.personalinfo.GQLFragmentSource
    public Object fetchData(@NotNull Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>> continuation) {
        return fetch(null, continuation);
    }

    @Override // com.expedia.profile.personalinfo.GQLFragmentSubmitSource
    public Object performSubmitAndGetComponent(@NotNull String str, @NotNull List<GraphQLPairInput> list, @NotNull Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>> continuation) {
        if (!this.networkUtil.isOnline()) {
            return C5608k.m25661L(this.resultProvider.getNetworkOffline());
        }
        final InterfaceC5604i<C46469e<AccountFormSubmitMutation.Data>> interfaceC5604iPerformAccountFormSubmitAndGetData = this.dataSource.performAccountFormSubmitAndGetData(str, list);
        return C5608k.m25688g(new InterfaceC5604i<EGResult<? extends InterfaceC46486m0>>() { // from class: com.expedia.profile.repo.PassportSource$performSubmitAndGetComponent$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.profile.repo.PassportSource$performSubmitAndGetComponent$$inlined$map$1$2 */
            public static final class C177322<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ PassportSource this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.profile.repo.PassportSource$performSubmitAndGetComponent$$inlined$map$1$2", m123675f = "PassportSource.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.profile.repo.PassportSource$performSubmitAndGetComponent$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C177322.this.emit(null, this);
                    }
                }

                public C177322(InterfaceC5606j interfaceC5606j, PassportSource passportSource) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = passportSource;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
                    /*
                        r10 = this;
                        boolean r0 = r12 instanceof com.expedia.profile.repo.PassportSource$performSubmitAndGetComponent$$inlined$map$1.C177322.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r12
                        com.expedia.profile.repo.PassportSource$performSubmitAndGetComponent$$inlined$map$1$2$1 r0 = (com.expedia.profile.repo.PassportSource$performSubmitAndGetComponent$$inlined$map$1.C177322.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.profile.repo.PassportSource$performSubmitAndGetComponent$$inlined$map$1$2$1 r0 = new com.expedia.profile.repo.PassportSource$performSubmitAndGetComponent$$inlined$map$1$2$1
                        r0.<init>(r12)
                    L18:
                        java.lang.Object r12 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.m122984b(r12)
                        goto Lb3
                    L2a:
                        java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                        java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                        r10.<init>(r11)
                        throw r10
                    L32:
                        kotlin.ResultKt.m122984b(r12)
                        aw3.j r12 = r10.$this_unsafeFlow
                        ma.e r11 = (ma.C46469e) r11
                        D extends ma.u0$a r2 = r11.data
                        com.expedia.bookings.apollographql.AccountFormSubmitMutation$Data r2 = (com.expedia.bookings.apollographql.AccountFormSubmitMutation.Data) r2
                        if (r2 == 0) goto L54
                        com.expedia.bookings.apollographql.AccountFormSubmitMutation$AccountFormSubmit r11 = r2.getAccountFormSubmit()
                        com.expedia.bookings.apollographql.fragment.ProfileAccountFormComponent r11 = r11.getProfileAccountFormComponent()
                        com.expedia.profile.repo.PassportSource r10 = r10.this$0
                        com.expedia.profile.repo.ResultProvider r10 = com.expedia.profile.repo.PassportSource.access$getResultProvider$p(r10)
                        java.lang.String r2 = "PassportForm submit success!"
                        com.expedia.bookings.platformfeatures.result.EGResult r10 = r10.getSuccessResult(r11, r2)
                        goto Laa
                    L54:
                        com.apollographql.apollo.exception.ApolloException r2 = r11.exception
                        if (r2 == 0) goto L6e
                        com.expedia.profile.repo.PassportSource r4 = r10.this$0
                        com.expedia.profile.repo.ResultProvider r4 = com.expedia.profile.repo.PassportSource.access$getResultProvider$p(r4)
                        java.lang.Throwable r5 = new java.lang.Throwable
                        r5.<init>(r2)
                        java.lang.String r2 = "PassportForm submit failed."
                        com.expedia.bookings.platformfeatures.result.EGResult r2 = r4.getExceptionResult(r5, r2)
                        if (r2 != 0) goto L6c
                        goto L6e
                    L6c:
                        r10 = r2
                        goto Laa
                    L6e:
                        com.expedia.profile.repo.PassportSource r10 = r10.this$0
                        com.expedia.profile.repo.ResultProvider r4 = com.expedia.profile.repo.PassportSource.access$getResultProvider$p(r10)
                        java.util.List<ma.h0> r10 = r11.errors
                        if (r10 != 0) goto L7c
                        java.util.List r10 = kotlin.collections.C41063f.m123527n()
                    L7c:
                        java.lang.Iterable r10 = (java.lang.Iterable) r10
                        java.util.ArrayList r5 = new java.util.ArrayList
                        r11 = 10
                        int r11 = kotlin.collections.C41064g.m123540y(r10, r11)
                        r5.<init>(r11)
                        java.util.Iterator r10 = r10.iterator()
                    L8d:
                        boolean r11 = r10.hasNext()
                        if (r11 == 0) goto La1
                        java.lang.Object r11 = r10.next()
                        ma.h0 r11 = (ma.Error) r11
                        java.lang.String r11 = r11.getMessage()
                        r5.add(r11)
                        goto L8d
                    La1:
                        r8 = 4
                        r9 = 0
                        java.lang.String r6 = "PassportForm submit failed."
                        r7 = 0
                        com.expedia.bookings.platformfeatures.result.EGResult r10 = com.expedia.profile.repo.ResultProvider.getResponseErrorResult$default(r4, r5, r6, r7, r8, r9)
                    Laa:
                        r0.label = r3
                        java.lang.Object r10 = r12.emit(r10, r0)
                        if (r10 != r1) goto Lb3
                        return r1
                    Lb3:
                        kotlin.Unit r10 = kotlin.Unit.f159932a
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.repo.PassportSource$performSubmitAndGetComponent$$inlined$map$1.C177322.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends InterfaceC46486m0>> interfaceC5606j, Continuation continuation2) {
                Object objCollect = interfaceC5604iPerformAccountFormSubmitAndGetData.collect(new C177322(interfaceC5606j, this), continuation2);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, new C177343(null));
    }
}
