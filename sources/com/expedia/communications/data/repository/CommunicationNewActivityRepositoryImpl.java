package com.expedia.communications.data.repository;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.platformfeatures.result.EGResult;
import du3.C23268a;
import jg1.CommunicationCenterEntryPointQuery;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qs1.CommunicationNewActivityModel;

/* compiled from: CommunicationNewActivityRepository.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/communications/data/repository/CommunicationNewActivityRepositoryImpl;", "Lcom/expedia/communications/data/repository/CommunicationNewActivityRepository;", "Lcom/expedia/communications/data/repository/CommunicationCenterQueryRepository;", "queriesRepository", "<init>", "(Lcom/expedia/communications/data/repository/CommunicationCenterQueryRepository;)V", "Law3/i;", "Lqs1/c;", "newActivity", "Law3/i;", "getNewActivity", "()Law3/i;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CommunicationNewActivityRepositoryImpl implements CommunicationNewActivityRepository {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5604i<CommunicationNewActivityModel> newActivity;

    public CommunicationNewActivityRepositoryImpl(@NotNull CommunicationCenterQueryRepository queriesRepository) {
        Intrinsics.checkNotNullParameter(queriesRepository, "queriesRepository");
        final InterfaceC5604i<EGResult<CommunicationCenterEntryPointQuery.Data>> newActivityQueryResult = queriesRepository.getNewActivityQueryResult();
        this.newActivity = new InterfaceC5604i<CommunicationNewActivityModel>() { // from class: com.expedia.communications.data.repository.CommunicationNewActivityRepositoryImpl$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.communications.data.repository.CommunicationNewActivityRepositoryImpl$special$$inlined$map$1$2 */
            public static final class C141432<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.communications.data.repository.CommunicationNewActivityRepositoryImpl$special$$inlined$map$1$2", m123675f = "CommunicationNewActivityRepository.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.communications.data.repository.CommunicationNewActivityRepositoryImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C141432.this.emit(null, this);
                    }
                }

                public C141432(InterfaceC5606j interfaceC5606j) {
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
                        boolean r0 = r6 instanceof com.expedia.communications.data.repository.CommunicationNewActivityRepositoryImpl$special$$inlined$map$1.C141432.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.communications.data.repository.CommunicationNewActivityRepositoryImpl$special$$inlined$map$1$2$1 r0 = (com.expedia.communications.data.repository.CommunicationNewActivityRepositoryImpl$special$$inlined$map$1.C141432.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.communications.data.repository.CommunicationNewActivityRepositoryImpl$special$$inlined$map$1$2$1 r0 = new com.expedia.communications.data.repository.CommunicationNewActivityRepositoryImpl$special$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L53
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.platformfeatures.result.EGResult r5 = (com.expedia.bookings.platformfeatures.result.EGResult) r5
                        java.lang.Object r5 = r5.getData()
                        jg1.d$d r5 = (jg1.CommunicationCenterEntryPointQuery.Data) r5
                        if (r5 == 0) goto L46
                        qs1.c r5 = com.expedia.communications.data.model.CommunicationNewActivityResourceKt.toCommunicationNewActivityModel(r5)
                        if (r5 != 0) goto L4a
                    L46:
                        qs1.c r5 = com.expedia.communications.data.model.CommunicationNewActivityResourceKt.getDefaultNewActivityModel()
                    L4a:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L53
                        return r1
                    L53:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.data.repository.CommunicationNewActivityRepositoryImpl$special$$inlined$map$1.C141432.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super CommunicationNewActivityModel> interfaceC5606j, Continuation continuation) {
                Object objCollect = newActivityQueryResult.collect(new C141432(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
    }

    @Override // com.expedia.communications.data.repository.CommunicationNewActivityRepository
    @NotNull
    public InterfaceC5604i<CommunicationNewActivityModel> getNewActivity() {
        return this.newActivity;
    }
}
