package com.expedia.bookings.launch;

import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.page.HomeScreenTabbedPage;
import du3.C23268a;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: PhoneLaunchActivity.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivity$setComposeView$1$2", m123675f = "PhoneLaunchActivity.kt", m123676l = {540}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class PhoneLaunchActivity$setComposeView$1$2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PhoneLaunchActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneLaunchActivity$setComposeView$1$2(PhoneLaunchActivity phoneLaunchActivity, Continuation<? super PhoneLaunchActivity$setComposeView$1$2> continuation) {
        super(2, continuation);
        this.this$0 = phoneLaunchActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhoneLaunchActivity$setComposeView$1$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5625s0<List<HomeScreenTabbedPage>> tabbedPages = this.this$0.getViewModel().getTabbedPages();
            final PhoneLaunchActivity phoneLaunchActivity = this.this$0;
            InterfaceC5606j<? super List<HomeScreenTabbedPage>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.launch.PhoneLaunchActivity$setComposeView$1$2.1
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((List<HomeScreenTabbedPage>) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(List<HomeScreenTabbedPage> list, Continuation<? super Unit> continuation) {
                    StorefrontPagerAdapter pagerAdapter = phoneLaunchActivity.getPagerAdapter();
                    if (pagerAdapter != null) {
                        pagerAdapter.submitItems(list);
                    }
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (tabbedPages.collect(interfaceC5606j, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((PhoneLaunchActivity$setComposeView$1$2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
