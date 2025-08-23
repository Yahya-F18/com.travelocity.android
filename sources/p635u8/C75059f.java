package p635u8;

import androidx.work.AbstractC4957v;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p731x8.C81815u;
import xv3.AbstractC84087k0;
import xv3.C84061e2;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84039a0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: WorkConstraintsTracker.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a)\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lu8/e;", "Lx8/u;", "spec", "Lxv3/k0;", "dispatcher", "Lu8/d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lxv3/b2;", "b", "(Lu8/e;Lx8/u;Lxv3/k0;Lu8/d;)Lxv3/b2;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "TAG", "work-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: u8.f */
/* loaded from: classes12.dex */
public final class C75059f {

    /* renamed from: a */
    @NotNull
    public static final String f303068a;

    /* compiled from: WorkConstraintsTracker.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1", m123675f = "WorkConstraintsTracker.kt", m123676l = {54}, m123677m = "invokeSuspend")
    /* renamed from: u8.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f303069d;

        /* renamed from: e */
        public final /* synthetic */ C75058e f303070e;

        /* renamed from: f */
        public final /* synthetic */ C81815u f303071f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC75057d f303072g;

        /* compiled from: WorkConstraintsTracker.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lu8/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lu8/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: u8.f$a$a, reason: collision with other inner class name */
        public static final class C90173a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC75057d f303073d;

            /* renamed from: e */
            public final /* synthetic */ C81815u f303074e;

            public C90173a(InterfaceC75057d interfaceC75057d, C81815u c81815u) {
                this.f303073d = interfaceC75057d;
                this.f303074e = c81815u;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull AbstractC75055b abstractC75055b, @NotNull Continuation<? super Unit> continuation) {
                this.f303073d.mo23491b(this.f303074e, abstractC75055b);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C75058e c75058e, C81815u c81815u, InterfaceC75057d interfaceC75057d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f303070e = c75058e;
            this.f303071f = c81815u;
            this.f303072g = interfaceC75057d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f303070e, this.f303071f, this.f303072g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f303069d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<AbstractC75055b> interfaceC5604iM235298b = this.f303070e.m235298b(this.f303071f);
                C90173a c90173a = new C90173a(this.f303072g, this.f303071f);
                this.f303069d = 1;
                if (interfaceC5604iM235298b.collect(c90173a, this) == objM68194g) {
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

    static {
        String strM23600i = AbstractC4957v.m23600i("WorkConstraintsTracker");
        Intrinsics.checkNotNullExpressionValue(strM23600i, "tagWithPrefix(\"WorkConstraintsTracker\")");
        f303068a = strM23600i;
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC84046b2 m235302b(@NotNull C75058e c75058e, @NotNull C81815u spec, @NotNull AbstractC84087k0 dispatcher, @NotNull InterfaceC75057d listener) {
        Intrinsics.checkNotNullParameter(c75058e, "<this>");
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC84039a0 interfaceC84039a0M264499b = C84061e2.m264499b(null, 1, null);
        C84086k.m264625d(C84107p0.m264714a(dispatcher.plus(interfaceC84039a0M264499b)), null, null, new a(c75058e, spec, listener, null), 3, null);
        return interfaceC84039a0M264499b;
    }
}
