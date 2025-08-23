package com.expedia.bookings.home;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.platformfeatures.result.EGResult;
import du3.C23268a;
import java.util.List;
import kotlin.C7166j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Merge.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n¨\u0006\b"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "com/expedia/bookings/utils/FlowExtKt$flattenLatest$$inlined$flatMapLatest$1", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$flattenLatest$1", m123675f = "HomeScreenViewModel.kt", m123676l = {189}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class HomeScreenViewModelImpl$special$$inlined$flattenLatest$1 extends SuspendLambda implements Function3<InterfaceC5606j<? super List<? extends EGResult<? extends Block>>>, Iterable<? extends InterfaceC5604i<? extends EGResult<? extends Block>>>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public HomeScreenViewModelImpl$special$$inlined$flattenLatest$1(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC5606j<? super List<? extends EGResult<? extends Block>>> interfaceC5606j, Iterable<? extends InterfaceC5604i<? extends EGResult<? extends Block>>> iterable, Continuation<? super Unit> continuation) {
        HomeScreenViewModelImpl$special$$inlined$flattenLatest$1 homeScreenViewModelImpl$special$$inlined$flattenLatest$1 = new HomeScreenViewModelImpl$special$$inlined$flattenLatest$1(continuation);
        homeScreenViewModelImpl$special$$inlined$flattenLatest$1.L$0 = interfaceC5606j;
        homeScreenViewModelImpl$special$$inlined$flattenLatest$1.L$1 = iterable;
        return homeScreenViewModelImpl$special$$inlined$flattenLatest$1.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
            final InterfaceC5604i[] interfaceC5604iArr = (InterfaceC5604i[]) CollectionsKt.m123352q1((Iterable) this.L$1).toArray(new InterfaceC5604i[0]);
            InterfaceC5604i<List<? extends EGResult<? extends Block>>> interfaceC5604i = new InterfaceC5604i<List<? extends EGResult<? extends Block>>>() { // from class: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$flattenLatest$1.1

                /* compiled from: Zip.kt */
                @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"R", "T", "Law3/j;", "", "it", "", "<anonymous>", "(Law3/j;Lkotlin/Array;)V", "com/expedia/bookings/utils/FlowExtKt$flattenLatest$lambda$15$$inlined$combine$1$3"}, m122961k = 3, m122962mv = {2, 0, 0})
                @DebugMetadata(m123674c = "com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$flattenLatest$1$1$3", m123675f = "HomeScreenViewModel.kt", m123676l = {288}, m123677m = "invokeSuspend")
                @SourceDebugExtension
                /* renamed from: com.expedia.bookings.home.HomeScreenViewModelImpl$special$$inlined$flattenLatest$1$1$3, reason: invalid class name */
                public static final class AnonymousClass3 extends SuspendLambda implements Function3<InterfaceC5606j<? super List<? extends EGResult<? extends Block>>>, EGResult<? extends Block>[], Continuation<? super Unit>, Object> {
                    private /* synthetic */ Object L$0;
                    /* synthetic */ Object L$1;
                    int label;

                    public AnonymousClass3(Continuation continuation) {
                        super(3, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(InterfaceC5606j<? super List<? extends EGResult<? extends Block>>> interfaceC5606j, EGResult<? extends Block>[] eGResultArr, Continuation<? super Unit> continuation) {
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                        anonymousClass3.L$0 = interfaceC5606j;
                        anonymousClass3.L$1 = eGResultArr;
                        return anonymousClass3.invokeSuspend(Unit.f159932a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.label;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                            List listM123250c1 = ArraysKt___ArraysKt.m123250c1((Object[]) this.L$1);
                            this.label = 1;
                            if (interfaceC5606j.emit(listM123250c1, this) == objM68194g) {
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

                @Override // aw3.InterfaceC5604i
                public Object collect(InterfaceC5606j<? super List<? extends EGResult<? extends Block>>> interfaceC5606j2, Continuation continuation) {
                    final InterfaceC5604i[] interfaceC5604iArr2 = interfaceC5604iArr;
                    Object objM30397a = C7166j.m30397a(interfaceC5606j2, interfaceC5604iArr2, new Function0<EGResult<? extends Block>[]>() { // from class: com.expedia.bookings.home.HomeScreenViewModelImpl$special$.inlined.flattenLatest.1.1.2
                        @Override // kotlin.jvm.functions.Function0
                        public final EGResult<? extends Block>[] invoke() {
                            return new EGResult[interfaceC5604iArr2.length];
                        }
                    }, new AnonymousClass3(null), continuation);
                    return objM30397a == C23268a.m68194g() ? objM30397a : Unit.f159932a;
                }
            };
            this.label = 1;
            if (C5608k.m25712y(interfaceC5606j, interfaceC5604i, this) == objM68194g) {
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
