package zv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84082j;
import xv3.InterfaceC84103o0;
import zv3.C88752k;

/* compiled from: Channels.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"E", "Lzv3/w;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lzv3/k;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzv3/w;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/channels/ChannelsKt")
@SourceDebugExtension
/* renamed from: zv3.o */
/* loaded from: classes11.dex */
public final /* synthetic */ class C88756o {

    /* compiled from: Channels.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "Lzv3/k;", "", "<anonymous>", "(Lxv3/o0;)Lzv3/k;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", m123675f = "Channels.kt", m123676l = {39}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zv3.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super C88752k<? extends Unit>>, Object> {

        /* renamed from: d */
        public int f367074d;

        /* renamed from: e */
        public /* synthetic */ Object f367075e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC88764w<E> f367076f;

        /* renamed from: g */
        public final /* synthetic */ E f367077g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC88764w<? super E> interfaceC88764w, E e14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f367076f = interfaceC88764w;
            this.f367077g = e14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f367076f, this.f367077g, continuation);
            aVar.f367075e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super C88752k<? extends Unit>> continuation) {
            return invoke2(interfaceC84103o0, (Continuation<? super C88752k<Unit>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM122974b;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f367074d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC88764w<E> interfaceC88764w = this.f367076f;
                    E e14 = this.f367077g;
                    Result.Companion companion = Result.INSTANCE;
                    this.f367074d = 1;
                    if (interfaceC88764w.mo136340t(e14, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                objM122974b = Result.m122974b(Unit.f159932a);
            } catch (Throwable th4) {
                Result.Companion companion2 = Result.INSTANCE;
                objM122974b = Result.m122974b(ResultKt.m122983a(th4));
            }
            return C88752k.m278928b(Result.m122980h(objM122974b) ? C88752k.INSTANCE.m278940c(Unit.f159932a) : C88752k.INSTANCE.m278938a(Result.m122977e(objM122974b)));
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC84103o0 interfaceC84103o0, Continuation<? super C88752k<Unit>> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: a */
    public static final <E> Object m278956a(@NotNull InterfaceC88764w<? super E> interfaceC88764w, E e14) {
        Object objMo136338j = interfaceC88764w.mo136338j(e14);
        if (objMo136338j instanceof C88752k.c) {
            return ((C88752k) C84082j.m264621b(null, new a(interfaceC88764w, e14, null), 1, null)).getHolder();
        }
        return C88752k.INSTANCE.m278940c(Unit.f159932a);
    }
}
