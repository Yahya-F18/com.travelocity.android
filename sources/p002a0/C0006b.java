package p002a0;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0005a;
import xv3.InterfaceC84103o0;

/* compiled from: DragInteraction.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"La0/j;", "Ln0/d3;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La0/j;Landroidx/compose/runtime/a;I)Ln0/d3;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a0.b */
/* loaded from: classes.dex */
public final class C0006b {

    /* compiled from: DragInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.interaction.DragInteractionKt$collectIsDraggedAsState$1$1", m123675f = "DragInteraction.kt", m123676l = {84}, m123677m = "invokeSuspend")
    /* renamed from: a0.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f6d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0014j f7e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f8f;

        /* compiled from: DragInteraction.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"La0/i;", "interaction", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La0/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: a0.b$a$a, reason: collision with other inner class name */
        public static final class C89028a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ List<InterfaceC0005a.b> f9d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f10e;

            public C89028a(List<InterfaceC0005a.b> list, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f9d = list;
                this.f10e = interfaceC53449i1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull InterfaceC0013i interfaceC0013i, @NotNull Continuation<? super Unit> continuation) {
                if (interfaceC0013i instanceof InterfaceC0005a.b) {
                    this.f9d.add(interfaceC0013i);
                } else if (interfaceC0013i instanceof InterfaceC0005a.c) {
                    this.f9d.remove(((InterfaceC0005a.c) interfaceC0013i).getStart());
                } else if (interfaceC0013i instanceof InterfaceC0005a.a) {
                    this.f9d.remove(((InterfaceC0005a.a) interfaceC0013i).getStart());
                }
                this.f10e.setValue(Boxing.m123669a(!this.f9d.isEmpty()));
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0014j interfaceC0014j, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f7e = interfaceC0014j;
            this.f8f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f7e, this.f8f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f6d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ArrayList arrayList = new ArrayList();
                InterfaceC5604i<InterfaceC0013i> interfaceC5604iMo15c = this.f7e.mo15c();
                C89028a c89028a = new C89028a(arrayList, this.f8f);
                this.f6d = 1;
                if (interfaceC5604iMo15c.collect(c89028a, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC53426d3<Boolean> m7a(@NotNull InterfaceC0014j interfaceC0014j, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(101276833, i14, -1, "androidx.compose.foundation.interaction.collectIsDraggedAsState (DragInteraction.kt:79)");
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        int i15 = i14 & 14;
        boolean z14 = ((i15 ^ 6) > 4 && interfaceC3048a.mo12268t(interfaceC0014j)) || (i14 & 6) == 4;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new a(interfaceC0014j, interfaceC53449i1, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        C90423g0.m167427g(interfaceC0014j, (Function2) objMo12199O2, interfaceC3048a, i15);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53449i1;
    }
}
