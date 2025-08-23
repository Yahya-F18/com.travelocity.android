package p278h4;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p199e4.InterfaceC23924e;

/* compiled from: Preferences.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aA\u0010\b\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, m122960d2 = {"Le4/e;", "Lh4/d;", "Lkotlin/Function2;", "Lh4/a;", "Lkotlin/coroutines/Continuation;", "", "", "transform", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Le4/e;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "datastore-preferences-core"}, m122961k = 2, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: h4.g */
/* loaded from: classes.dex */
public final class C31323g {

    /* compiled from: Preferences.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lh4/d;", "it", "<anonymous>", "(Lh4/d;)Lh4/d;"}, m122961k = 3, m122962mv = {1, 5, 1})
    @DebugMetadata(m123674c = "androidx.datastore.preferences.core.PreferencesKt$edit$2", m123675f = "Preferences.kt", m123676l = {329}, m123677m = "invokeSuspend")
    /* renamed from: h4.g$a */
    public static final class a extends SuspendLambda implements Function2<AbstractC31320d, Continuation<? super AbstractC31320d>, Object> {

        /* renamed from: d */
        public int f117307d;

        /* renamed from: e */
        public /* synthetic */ Object f117308e;

        /* renamed from: f */
        public final /* synthetic */ Function2<C31317a, Continuation<? super Unit>, Object> f117309f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super C31317a, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f117309f = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f117309f, continuation);
            aVar.f117308e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f117307d;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C31317a c31317a = (C31317a) this.f117308e;
                ResultKt.m122984b(obj);
                return c31317a;
            }
            ResultKt.m122984b(obj);
            C31317a c31317aM93322c = ((AbstractC31320d) this.f117308e).m93322c();
            Function2<C31317a, Continuation<? super Unit>, Object> function2 = this.f117309f;
            this.f117308e = c31317aM93322c;
            this.f117307d = 1;
            return function2.invoke(c31317aM93322c, this) == objM68194g ? objM68194g : c31317aM93322c;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull AbstractC31320d abstractC31320d, Continuation<? super AbstractC31320d> continuation) {
            return ((a) create(abstractC31320d, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: a */
    public static final Object m93336a(@NotNull InterfaceC23924e<AbstractC31320d> interfaceC23924e, @NotNull Function2<? super C31317a, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super AbstractC31320d> continuation) {
        return interfaceC23924e.mo70360a(new a(function2, null), continuation);
    }
}
