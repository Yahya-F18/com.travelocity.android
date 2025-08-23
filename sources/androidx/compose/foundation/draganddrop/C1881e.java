package androidx.compose.foundation.draganddrop;

import androidx.compose.p019ui.draw.C3079g;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.draw.C3083k;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26244f;
import p501p1.AbstractC59275j;

/* compiled from: AndroidDragAndDropSource.android.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B0\u0012'\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\nRC\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0002\b\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\n¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/foundation/draganddrop/e;", "Lp1/j;", "Lkotlin/Function2;", "Landroidx/compose/foundation/draganddrop/c;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "dragAndDropSourceHandler", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "d", "Lkotlin/jvm/functions/Function2;", "H1", "()Lkotlin/jvm/functions/Function2;", "I1", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.draganddrop.e */
/* loaded from: classes.dex */
public final class C1881e extends AbstractC59275j {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function2<? super InterfaceC1879c, ? super Continuation<? super Unit>, ? extends Object> dragAndDropSourceHandler;

    /* compiled from: AndroidDragAndDropSource.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.draganddrop.e$a */
    public static final class a extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C1877a f9169d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1877a c1877a) {
            super(1);
            this.f9169d = c1877a;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            this.f9169d.m6748b(interfaceC26244f);
        }
    }

    /* compiled from: AndroidDragAndDropSource.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/draganddrop/c;", "", "<anonymous>", "(Landroidx/compose/foundation/draganddrop/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.draganddrop.DragSourceNodeWithDefaultPainter$2", m123675f = "AndroidDragAndDropSource.android.kt", m123676l = {101}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.draganddrop.e$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC1879c, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9170d;

        /* renamed from: e */
        public /* synthetic */ Object f9171e;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = C1881e.this.new b(continuation);
            bVar.f9171e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9170d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC1879c interfaceC1879c = (InterfaceC1879c) this.f9171e;
                Function2<InterfaceC1879c, Continuation<? super Unit>, Object> function2M6771H1 = C1881e.this.m6771H1();
                this.f9170d = 1;
                if (function2M6771H1.invoke(interfaceC1879c, this) == objM68194g) {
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
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1879c interfaceC1879c, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC1879c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AndroidDragAndDropSource.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.draganddrop.e$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<C3079g, C3083k> {
        public c(Object obj) {
            super(1, obj, C1877a.class, "cachePicture", "cachePicture(Landroidx/compose/ui/draw/CacheDrawScope;)Landroidx/compose/ui/draw/DrawResult;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final C3083k invoke(@NotNull C3079g c3079g) {
            return ((C1877a) this.receiver).m6747a(c3079g);
        }
    }

    public C1881e(@NotNull Function2<? super InterfaceC1879c, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.dragAndDropSourceHandler = function2;
        C1877a c1877a = new C1877a();
        delegate(C3082j.m12846a(new c(c1877a)));
        delegate(new C1878b(new a(c1877a), new b(null)));
    }

    @NotNull
    /* renamed from: H1 */
    public final Function2<InterfaceC1879c, Continuation<? super Unit>, Object> m6771H1() {
        return this.dragAndDropSourceHandler;
    }

    /* renamed from: I1 */
    public final void m6772I1(@NotNull Function2<? super InterfaceC1879c, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.dragAndDropSourceHandler = function2;
    }
}
