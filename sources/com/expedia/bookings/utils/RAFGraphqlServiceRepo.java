package com.expedia.bookings.utils;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import bg.InlineNotification;
import com.expedia.bookings.data.abacus.AbacusUtils;
import com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParams;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.cars.utils.Navigation;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ExposureInput;
import md0.af2;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p699wb.ReferAFriendQuery;
import re.ReferAFriendTile;
import tg.ReferralProgramQuery;

/* compiled from: IRAFGraphqlServiceRepo.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\bH\u0016¢\u0006\u0004\b\u0012\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/utils/RAFGraphqlServiceRepo;", "Lcom/expedia/bookings/utils/IRAFGraphqlServiceRepo;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "apolloClient", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Law3/i;", "", "Lbg/a$j;", "getSurfaceReferralProgramParts", "()Law3/i;", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", Navigation.CAR_SEARCH_PARAMS, "getSurfaceReferralProgramPartsWithParams", "(Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;)Law3/i;", "Lre/cc0;", "getReferralProgramParts", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class RAFGraphqlServiceRepo implements IRAFGraphqlServiceRepo {
    public static final int $stable = 8;

    @NotNull
    private final GraphqlClient apolloClient;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    /* compiled from: IRAFGraphqlServiceRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Law3/j;", "Lre/cc0;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.utils.RAFGraphqlServiceRepo$getReferralProgramParts$2", m123675f = "IRAFGraphqlServiceRepo.kt", m123676l = {83}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.utils.RAFGraphqlServiceRepo$getReferralProgramParts$2 */
    public static final class C128782 extends SuspendLambda implements Function3<InterfaceC5606j<? super ReferAFriendTile>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C128782(Continuation<? super C128782> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super ReferAFriendTile> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C128782 c128782 = new C128782(continuation);
            c128782.L$0 = interfaceC5606j;
            return c128782.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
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

    /* compiled from: IRAFGraphqlServiceRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/j;", "", "Lbg/a$j;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramParts$2", m123675f = "IRAFGraphqlServiceRepo.kt", m123676l = {49}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramParts$2 */
    public static final class C128792 extends SuspendLambda implements Function3<InterfaceC5606j<? super List<? extends InlineNotification.SubBody>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C128792(Continuation<? super C128792> continuation) {
            super(3, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super List<InlineNotification.SubBody>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C128792 c128792 = new C128792(continuation);
            c128792.L$0 = interfaceC5606j;
            return c128792.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                List listM123527n = C41063f.m123527n();
                this.label = 1;
                if (interfaceC5606j.emit(listM123527n, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super List<? extends InlineNotification.SubBody>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super List<InlineNotification.SubBody>>) interfaceC5606j, th4, continuation);
        }
    }

    /* compiled from: IRAFGraphqlServiceRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/j;", "", "Lbg/a$j;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramPartsWithParams$2", m123675f = "IRAFGraphqlServiceRepo.kt", m123676l = {71}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramPartsWithParams$2 */
    public static final class C128802 extends SuspendLambda implements Function3<InterfaceC5606j<? super List<? extends InlineNotification.SubBody>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C128802(Continuation<? super C128802> continuation) {
            super(3, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super List<InlineNotification.SubBody>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C128802 c128802 = new C128802(continuation);
            c128802.L$0 = interfaceC5606j;
            return c128802.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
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

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super List<? extends InlineNotification.SubBody>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super List<InlineNotification.SubBody>>) interfaceC5606j, th4, continuation);
        }
    }

    public RAFGraphqlServiceRepo(@NotNull GraphqlClient apolloClient, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.apolloClient = apolloClient;
        this.contextInputProvider = contextInputProvider;
    }

    @Override // com.expedia.bookings.utils.IRAFGraphqlServiceRepo
    @NotNull
    public InterfaceC5604i<ReferAFriendTile> getReferralProgramParts() {
        final InterfaceC5604i interfaceC5604iQuery$default = GraphqlClient.DefaultImpls.query$default(this.apolloClient, new ReferAFriendQuery(this.contextInputProvider.createContextInput(C41063f.m123527n())), null, null, 6, null);
        return C5608k.m25688g(new InterfaceC5604i<ReferAFriendTile>() { // from class: com.expedia.bookings.utils.RAFGraphqlServiceRepo$getReferralProgramParts$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.utils.RAFGraphqlServiceRepo$getReferralProgramParts$$inlined$map$1$2 */
            public static final class C128752<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.utils.RAFGraphqlServiceRepo$getReferralProgramParts$$inlined$map$1$2", m123675f = "IRAFGraphqlServiceRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.utils.RAFGraphqlServiceRepo$getReferralProgramParts$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C128752.this.emit(null, this);
                    }
                }

                public C128752(InterfaceC5606j interfaceC5606j) {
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
                        boolean r0 = r6 instanceof com.expedia.bookings.utils.RAFGraphqlServiceRepo$getReferralProgramParts$$inlined$map$1.C128752.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.utils.RAFGraphqlServiceRepo$getReferralProgramParts$$inlined$map$1$2$1 r0 = (com.expedia.bookings.utils.RAFGraphqlServiceRepo$getReferralProgramParts$$inlined$map$1.C128752.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.utils.RAFGraphqlServiceRepo$getReferralProgramParts$$inlined$map$1$2$1 r0 = new com.expedia.bookings.utils.RAFGraphqlServiceRepo$getReferralProgramParts$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L59
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        ma.e r5 = (ma.C46469e) r5
                        D extends ma.u0$a r5 = r5.data
                        wb.b1$b r5 = (p699wb.ReferAFriendQuery.Data) r5
                        if (r5 == 0) goto L4f
                        wb.b1$d r5 = r5.getTrips()
                        if (r5 == 0) goto L4f
                        wb.b1$c r5 = r5.getReferAFriend()
                        if (r5 == 0) goto L4f
                        re.cc0 r5 = r5.getReferAFriendTile()
                        goto L50
                    L4f:
                        r5 = 0
                    L50:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L59
                        return r1
                    L59:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.utils.RAFGraphqlServiceRepo$getReferralProgramParts$$inlined$map$1.C128752.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super ReferAFriendTile> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iQuery$default.collect(new C128752(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, new C128782(null));
    }

    @Override // com.expedia.bookings.utils.IRAFGraphqlServiceRepo
    @NotNull
    public InterfaceC5604i<List<InlineNotification.SubBody>> getSurfaceReferralProgramParts() {
        final InterfaceC5604i interfaceC5604iQuery$default = GraphqlClient.DefaultImpls.query$default(this.apolloClient, new ReferralProgramQuery(this.contextInputProvider.createContextInput(C41062e.m123518e(new ExposureInput(1, String.valueOf(AbacusUtils.HomeScreenFriendReferralCard.getKey())))), zl2.f207716l, xx1.f206411o, af2.f187801n, null, 16, null), null, null, 6, null);
        return C5608k.m25688g(new InterfaceC5604i<List<? extends InlineNotification.SubBody>>() { // from class: com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramParts$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramParts$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramParts$$inlined$map$1$2", m123675f = "IRAFGraphqlServiceRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramParts$$inlined$map$1$2$1, reason: invalid class name */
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
                        boolean r0 = r6 instanceof com.expedia.bookings.utils.C12876x75b12b71.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramParts$$inlined$map$1$2$1 r0 = (com.expedia.bookings.utils.C12876x75b12b71.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramParts$$inlined$map$1$2$1 r0 = new com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramParts$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L63
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        ma.e r5 = (ma.C46469e) r5
                        D extends ma.u0$a r5 = r5.data
                        tg.a$b r5 = (tg.ReferralProgramQuery.Data) r5
                        if (r5 == 0) goto L56
                        tg.a$d r5 = r5.getNotification()
                        if (r5 == 0) goto L56
                        tg.a$c r5 = r5.getInlineNotification()
                        if (r5 == 0) goto L56
                        bg.a r5 = r5.getInlineNotification()
                        if (r5 == 0) goto L56
                        java.util.List r5 = r5.m28210f()
                        if (r5 != 0) goto L5a
                    L56:
                        java.util.List r5 = kotlin.collections.C41063f.m123527n()
                    L5a:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L63
                        return r1
                    L63:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.utils.C12876x75b12b71.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super List<? extends InlineNotification.SubBody>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iQuery$default.collect(new AnonymousClass2(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, new C128792(null));
    }

    @Override // com.expedia.bookings.utils.IRAFGraphqlServiceRepo
    @NotNull
    public InterfaceC5604i<List<InlineNotification.SubBody>> getSurfaceReferralProgramPartsWithParams(@NotNull SDUIInlineNotificationQueryParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final InterfaceC5604i interfaceC5604iQuery$default = GraphqlClient.DefaultImpls.query$default(this.apolloClient, new ReferralProgramQuery(this.contextInputProvider.createContextInput(C41062e.m123518e(new ExposureInput(1, String.valueOf(AbacusUtils.HomeScreenFriendReferralCard.getKey())))), params.getFunnelLocation(), params.getLob(), params.getNotificationLocation(), null, 16, null), null, null, 6, null);
        return C5608k.m25688g(new InterfaceC5604i<List<? extends InlineNotification.SubBody>>() { // from class: com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramPartsWithParams$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramPartsWithParams$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramPartsWithParams$$inlined$map$1$2", m123675f = "IRAFGraphqlServiceRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramPartsWithParams$$inlined$map$1$2$1, reason: invalid class name */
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
                        boolean r0 = r6 instanceof com.expedia.bookings.utils.C12877x9701bea5.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramPartsWithParams$$inlined$map$1$2$1 r0 = (com.expedia.bookings.utils.C12877x9701bea5.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramPartsWithParams$$inlined$map$1$2$1 r0 = new com.expedia.bookings.utils.RAFGraphqlServiceRepo$getSurfaceReferralProgramPartsWithParams$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L5f
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        ma.e r5 = (ma.C46469e) r5
                        D extends ma.u0$a r5 = r5.data
                        tg.a$b r5 = (tg.ReferralProgramQuery.Data) r5
                        if (r5 == 0) goto L55
                        tg.a$d r5 = r5.getNotification()
                        if (r5 == 0) goto L55
                        tg.a$c r5 = r5.getInlineNotification()
                        if (r5 == 0) goto L55
                        bg.a r5 = r5.getInlineNotification()
                        if (r5 == 0) goto L55
                        java.util.List r5 = r5.m28210f()
                        goto L56
                    L55:
                        r5 = 0
                    L56:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L5f
                        return r1
                    L5f:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.utils.C12877x9701bea5.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super List<? extends InlineNotification.SubBody>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iQuery$default.collect(new AnonymousClass2(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, new C128802(null));
    }
}
