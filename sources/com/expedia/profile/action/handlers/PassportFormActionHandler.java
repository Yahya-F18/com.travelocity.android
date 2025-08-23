package com.expedia.profile.action.handlers;

import aw3.InterfaceC5604i;
import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.profile.SDUIPassportAction;
import com.expedia.bookings.data.sdui.transformer.ActionHandler;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.profile.personalinfo.GQLFragmentCollector;
import com.expedia.profile.repo.PassportSource;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PassportFormActionHandler.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/action/handlers/PassportFormActionHandler;", "Lcom/expedia/bookings/data/sdui/transformer/ActionHandler;", "fragmentCollector", "Lcom/expedia/profile/personalinfo/GQLFragmentCollector;", "source", "Lcom/expedia/profile/repo/PassportSource;", "<init>", "(Lcom/expedia/profile/personalinfo/GQLFragmentCollector;Lcom/expedia/profile/repo/PassportSource;)V", "handle", "", "action", "Lcom/expedia/bookings/data/sdui/SDUIAction;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PassportFormActionHandler implements ActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final GQLFragmentCollector fragmentCollector;

    @NotNull
    private final PassportSource source;

    /* compiled from: PassportFormActionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/m0;", "<anonymous>", "()Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.action.handlers.PassportFormActionHandler$handle$1", m123675f = "PassportFormActionHandler.kt", m123676l = {16}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.action.handlers.PassportFormActionHandler$handle$1 */
    public static final class C175191 extends SuspendLambda implements Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, Object> {
        final /* synthetic */ SDUIAction $action;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C175191(SDUIAction sDUIAction, Continuation<? super C175191> continuation) {
            super(1, continuation);
            this.$action = sDUIAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return PassportFormActionHandler.this.new C175191(this.$action, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            PassportSource passportSource = PassportFormActionHandler.this.source;
            String actionContext = ((SDUIPassportAction) this.$action).getActionContext();
            this.label = 1;
            Object objFetch = passportSource.fetch(actionContext, this);
            return objFetch == objM68194g ? objM68194g : objFetch;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>> continuation) {
            return ((C175191) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PassportFormActionHandler(@NotNull GQLFragmentCollector fragmentCollector, @NotNull PassportSource source) {
        Intrinsics.checkNotNullParameter(fragmentCollector, "fragmentCollector");
        Intrinsics.checkNotNullParameter(source, "source");
        this.fragmentCollector = fragmentCollector;
        this.source = source;
    }

    @Override // com.expedia.bookings.data.sdui.transformer.ActionHandler
    public void handle(@NotNull SDUIAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof SDUIPassportAction) {
            this.fragmentCollector.collect(new C175191(action, null));
        }
    }
}
