package p401l7;

import aw3.InterfaceC5604i;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84046b2;
import zv3.InterfaceC88764w;

/* compiled from: CancelableChannelFlow.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aU\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012-\u0010\t\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0002\b\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m122960d2 = {"T", "Lxv3/b2;", "controller", "Lkotlin/Function2;", "Ll7/t0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Law3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxv3/b2;Lkotlin/jvm/functions/Function2;)Law3/i;", "paging-common"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.d */
/* loaded from: classes12.dex */
public final class C43158d {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: CancelableChannelFlow.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Ll7/t0;", "", "<anonymous>", "(Ll7/t0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.CancelableChannelFlowKt$cancelableChannelFlow$1", m123675f = "CancelableChannelFlow.kt", m123676l = {WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT}, m123677m = "invokeSuspend")
    /* renamed from: l7.d$a */
    public static final class a<T> extends SuspendLambda implements Function2<InterfaceC43191t0<T>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172193d;

        /* renamed from: e */
        public /* synthetic */ Object f172194e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84046b2 f172195f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC43191t0<T>, Continuation<? super Unit>, Object> f172196g;

        /* compiled from: CancelableChannelFlow.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, m122960d2 = {"<anonymous>", "", "T", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: l7.d$a$a, reason: collision with other inner class name */
        public static final class C89907a extends Lambda implements Function1<Throwable, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC43191t0<T> f172197d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89907a(InterfaceC43191t0<T> interfaceC43191t0) {
                super(1);
                this.f172197d = interfaceC43191t0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
                invoke2(th4);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th4) {
                InterfaceC88764w.a.m278969a(this.f172197d, null, 1, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC84046b2 interfaceC84046b2, Function2<? super InterfaceC43191t0<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f172195f = interfaceC84046b2;
            this.f172196g = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f172195f, this.f172196g, continuation);
            aVar.f172194e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f172193d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC43191t0<T> interfaceC43191t0 = (InterfaceC43191t0) this.f172194e;
                this.f172195f.mo264438x(new C89907a(interfaceC43191t0));
                Function2<InterfaceC43191t0<T>, Continuation<? super Unit>, Object> function2 = this.f172196g;
                this.f172193d = 1;
                if (function2.invoke(interfaceC43191t0, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC43191t0<T> interfaceC43191t0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC43191t0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC5604i<T> m136084a(@NotNull InterfaceC84046b2 controller, @NotNull Function2<? super InterfaceC43191t0<T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(block, "block");
        return C43189s0.m136328a(new a(controller, block, null));
    }
}
