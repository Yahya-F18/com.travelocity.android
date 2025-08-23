package com.expedia.trips.template;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import xv3.InterfaceC84103o0;

/* compiled from: TripsTemplateViewFragment.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.trips.template.TripsTemplateViewFragment$HandleDeeplinkStack$1$1", m123675f = "TripsTemplateViewFragment.kt", m123676l = {169}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsTemplateViewFragment$HandleDeeplinkStack$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TripsTemplateViewFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripsTemplateViewFragment$HandleDeeplinkStack$1$1(TripsTemplateViewFragment tripsTemplateViewFragment, Continuation<? super TripsTemplateViewFragment$HandleDeeplinkStack$1$1> continuation) {
        super(2, continuation);
        this.this$0 = tripsTemplateViewFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TripsTemplateViewFragment$HandleDeeplinkStack$1$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            final InterfaceC5604i interfaceC5604iM25652C = C5608k.m25652C(this.this$0.getViewModel().getLaunchDeeplink());
            final TripsTemplateViewFragment tripsTemplateViewFragment = this.this$0;
            InterfaceC5604i<TripsAction> interfaceC5604i = new InterfaceC5604i<TripsAction>() { // from class: com.expedia.trips.template.TripsTemplateViewFragment$HandleDeeplinkStack$1$1$invokeSuspend$$inlined$filter$1

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.trips.template.TripsTemplateViewFragment$HandleDeeplinkStack$1$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements InterfaceC5606j {
                    final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                    final /* synthetic */ TripsTemplateViewFragment this$0;

                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @DebugMetadata(m123674c = "com.expedia.trips.template.TripsTemplateViewFragment$HandleDeeplinkStack$1$1$invokeSuspend$$inlined$filter$1$2", m123675f = "TripsTemplateViewFragment.kt", m123676l = {50}, m123677m = "emit")
                    /* renamed from: com.expedia.trips.template.TripsTemplateViewFragment$HandleDeeplinkStack$1$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        Object L$1;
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

                    public AnonymousClass2(InterfaceC5606j interfaceC5606j, TripsTemplateViewFragment tripsTemplateViewFragment) {
                        this.$this_unsafeFlow = interfaceC5606j;
                        this.this$0 = tripsTemplateViewFragment;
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
                            boolean r0 = r6 instanceof com.expedia.trips.template.C18119x4d0077cb.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.expedia.trips.template.TripsTemplateViewFragment$HandleDeeplinkStack$1$1$invokeSuspend$$inlined$filter$1$2$1 r0 = (com.expedia.trips.template.C18119x4d0077cb.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.expedia.trips.template.TripsTemplateViewFragment$HandleDeeplinkStack$1$1$invokeSuspend$$inlined$filter$1$2$1 r0 = new com.expedia.trips.template.TripsTemplateViewFragment$HandleDeeplinkStack$1$1$invokeSuspend$$inlined$filter$1$2$1
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.result
                            java.lang.Object r1 = du3.C23268a.m68194g()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            kotlin.ResultKt.m122984b(r6)
                            goto L4e
                        L29:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L31:
                            kotlin.ResultKt.m122984b(r6)
                            aw3.j r6 = r4.$this_unsafeFlow
                            r2 = r5
                            com.expedia.bookings.androidcommon.navigation.TripsAction r2 = (com.expedia.bookings.androidcommon.navigation.TripsAction) r2
                            com.expedia.trips.template.TripsTemplateViewFragment r4 = r4.this$0
                            com.expedia.trips.template.TripsTemplateFragmentViewModel r4 = com.expedia.trips.template.TripsTemplateViewFragment.access$getViewModel(r4)
                            boolean r4 = r4.shouldHandleDeepLink()
                            if (r4 == 0) goto L4e
                            r0.label = r3
                            java.lang.Object r4 = r6.emit(r5, r0)
                            if (r4 != r1) goto L4e
                            return r1
                        L4e:
                            kotlin.Unit r4 = kotlin.Unit.f159932a
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.template.C18119x4d0077cb.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // aw3.InterfaceC5604i
                public Object collect(InterfaceC5606j<? super TripsAction> interfaceC5606j, Continuation continuation) {
                    Object objCollect = interfaceC5604iM25652C.collect(new AnonymousClass2(interfaceC5606j, tripsTemplateViewFragment), continuation);
                    return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                }
            };
            final TripsTemplateViewFragment tripsTemplateViewFragment2 = this.this$0;
            InterfaceC5606j<? super TripsAction> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.trips.template.TripsTemplateViewFragment$HandleDeeplinkStack$1$1.2
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((TripsAction) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(TripsAction tripsAction, Continuation<? super Unit> continuation) {
                    TripsTemplateViewFragment.navigate$default(tripsTemplateViewFragment2, tripsAction, false, 2, null);
                    tripsTemplateViewFragment2.getViewModel().handleDeepLink();
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (interfaceC5604i.collect(interfaceC5606j, this) == objM68194g) {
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
        return ((TripsTemplateViewFragment$HandleDeeplinkStack$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
