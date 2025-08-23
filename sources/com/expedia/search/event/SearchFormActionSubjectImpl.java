package com.expedia.search.event;

import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.data.sdui.SDUISearchFormAction;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: SearchFormActionObserver.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR*\u0010\u0011\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060\bj\u0002`\u00100\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R*\u0010\u0007\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060\bj\u0002`\u00100\u000f0\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/search/event/SearchFormActionSubjectImpl;", "Lcom/expedia/search/event/SearchFormActionSubject;", "Lxv3/o0;", "scope", "<init>", "(Lxv3/o0;)V", "Lcom/expedia/bookings/data/sdui/SDUISearchFormAction;", "action", "", "elementId", "", "onAction", "(Lcom/expedia/bookings/data/sdui/SDUISearchFormAction;Ljava/lang/String;)V", "Lxv3/o0;", "Law3/d0;", "Lkotlin/Pair;", "Lcom/expedia/search/event/EGDSElementId;", "_action", "Law3/d0;", "Law3/i0;", "getAction", "()Law3/i0;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SearchFormActionSubjectImpl implements SearchFormActionSubject {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<Pair<SDUISearchFormAction, String>> _action;

    @NotNull
    private final InterfaceC84103o0 scope;

    /* compiled from: SearchFormActionObserver.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.search.event.SearchFormActionSubjectImpl$onAction$1", m123675f = "SearchFormActionObserver.kt", m123676l = {32}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.search.event.SearchFormActionSubjectImpl$onAction$1 */
    public static final class C178341 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SDUISearchFormAction $action;
        final /* synthetic */ String $elementId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C178341(SDUISearchFormAction sDUISearchFormAction, String str, Continuation<? super C178341> continuation) {
            super(2, continuation);
            this.$action = sDUISearchFormAction;
            this.$elementId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchFormActionSubjectImpl.this.new C178341(this.$action, this.$elementId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = SearchFormActionSubjectImpl.this._action;
                Pair pairM122991a = TuplesKt.m122991a(this.$action, this.$elementId);
                this.label = 1;
                if (interfaceC5595d0.emit(pairM122991a, this) == objM68194g) {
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
            return ((C178341) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public SearchFormActionSubjectImpl(@NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        this._action = C5609k0.m25715b(0, 0, null, 7, null);
    }

    @Override // com.expedia.search.event.SearchFormActionProducer
    @NotNull
    public InterfaceC5605i0<Pair<SDUISearchFormAction, String>> getAction() {
        return this._action;
    }

    @Override // com.expedia.search.event.SearchFormActionObserver
    public void onAction(@NotNull SDUISearchFormAction action, @NotNull String elementId) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(elementId, "elementId");
        C84086k.m264625d(this.scope, null, null, new C178341(action, elementId, null), 3, null);
    }
}
