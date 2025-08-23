package su1;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.account.presenter.Presenter;
import cu1.InterfaceC20688b;
import du3.C23268a;
import fu1.InterfaceC28018a;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nv1.AbstractC56278g;
import ou1.InterfaceC58394b;
import qt1.InterfaceC63068a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FormScreenProvider.kt */
@Metadata(m122959d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ao\u0010\u0011\u001a\u00020\r\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\u000bH\u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"TFormData", "Landroidx/compose/ui/Modifier;", "modifier", "Lqt1/a;", "sessionTimeoutHandler", "Lnv1/g;", "formViewModel", "Lou1/b;", "uiState", "", "toolbarTitle", "Lkotlin/Function1;", "Lcu1/a;", "", "onAction", "Lcu1/b;", "onNavigationEvent", "d", "(Landroidx/compose/ui/Modifier;Lqt1/a;Lnv1/g;Lou1/b;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: su1.e2 */
/* loaded from: classes18.dex */
public final class C69746e2 {

    /* compiled from: FormScreenProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.composables.common.FormScreenProviderKt$FormScreenProvider$1$1$1", m123675f = "FormScreenProvider.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME}, m123677m = "invokeSuspend")
    /* renamed from: su1.e2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f279443d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f279444e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC28018a f279445f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LazyListState lazyListState, InterfaceC28018a interfaceC28018a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f279444e = lazyListState;
            this.f279445f = interfaceC28018a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f279444e, this.f279445f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f279443d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LazyListState lazyListState = this.f279444e;
                int index = ((InterfaceC28018a.ScrollToField) this.f279445f).getIndex();
                this.f279443d = 1;
                if (LazyListState.m7687H(lazyListState, index, 0, this, 2, null) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0161  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <TFormData> void m217774d(androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final qt1.InterfaceC63068a r21, @org.jetbrains.annotations.NotNull final nv1.AbstractC56278g<TFormData> r22, @org.jetbrains.annotations.NotNull final ou1.InterfaceC58394b r23, final java.lang.String r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cu1.InterfaceC20687a, kotlin.Unit> r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cu1.InterfaceC20688b, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: su1.C69746e2.m217774d(androidx.compose.ui.Modifier, qt1.a, nv1.g, ou1.b, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m217775e(InterfaceC84103o0 interfaceC84103o0, LazyListState lazyListState, InterfaceC28018a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof InterfaceC28018a.ScrollToField)) {
            throw new NoWhenBranchMatchedException();
        }
        C84086k.m264625d(interfaceC84103o0, null, null, new a(lazyListState, it, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m217776f(Function1 function1, InterfaceC20688b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m217777g(Modifier modifier, InterfaceC63068a interfaceC63068a, AbstractC56278g abstractC56278g, InterfaceC58394b interfaceC58394b, String str, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217774d(modifier, interfaceC63068a, abstractC56278g, interfaceC58394b, str, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
