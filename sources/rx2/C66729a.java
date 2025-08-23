package rx2;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.vacsdk.vacwebsocket.model.VacWebsocketType;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: TrackDisconnectTimeState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Law3/i;", "Lkotlin/Pair;", "Lcom/vacsdk/vacwebsocket/model/VacWebsocketType;", "", "webSocketConnectionState", "Law3/e0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Law3/i;)Law3/e0;", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx2.a */
/* loaded from: classes2.dex */
public final class C66729a {

    /* compiled from: TrackDisconnectTimeState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.cds.states.TrackDisconnectTimeStateKt$TrackDisconnectTimeState$1", m123675f = "TrackDisconnectTimeState.kt", m123676l = {21}, m123677m = "invokeSuspend")
    /* renamed from: rx2.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f267388d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5604i<Pair<VacWebsocketType, Object>> f267389e;

        /* renamed from: f */
        public final /* synthetic */ Ref.LongRef f267390f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC5597e0<Integer> f267391g;

        /* compiled from: TrackDisconnectTimeState.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: rx2.a$a$a, reason: collision with other inner class name */
        public static final class C90105a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Ref.LongRef f267392d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC5597e0<Integer> f267393e;

            /* compiled from: TrackDisconnectTimeState.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: rx2.a$a$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C90106a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f267394a;

                static {
                    int[] iArr = new int[VacWebsocketType.values().length];
                    try {
                        iArr[VacWebsocketType.VAC_CONNECTION_CONNECTED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[VacWebsocketType.VAC_CONNECTION_SUSPENDED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f267394a = iArr;
                }
            }

            public C90105a(Ref.LongRef longRef, InterfaceC5597e0<Integer> interfaceC5597e0) {
                this.f267392d = longRef;
                this.f267393e = interfaceC5597e0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Pair<? extends VacWebsocketType, ? extends Object> pair, Continuation<? super Unit> continuation) {
                int i14 = C90106a.f267394a[pair.m122970e().ordinal()];
                if (i14 == 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j14 = this.f267392d.f160327d;
                    if (j14 != -1) {
                        this.f267393e.setValue(Boxing.m123672d((int) (jCurrentTimeMillis - j14)));
                        this.f267392d.f160327d = -1L;
                    }
                } else if (i14 == 2) {
                    this.f267392d.f160327d = System.currentTimeMillis();
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC5604i<? extends Pair<? extends VacWebsocketType, ? extends Object>> interfaceC5604i, Ref.LongRef longRef, InterfaceC5597e0<Integer> interfaceC5597e0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f267389e = interfaceC5604i;
            this.f267390f = longRef;
            this.f267391g = interfaceC5597e0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f267389e, this.f267390f, this.f267391g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f267388d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<Pair<VacWebsocketType, Object>> interfaceC5604i = this.f267389e;
                C90105a c90105a = new C90105a(this.f267390f, this.f267391g);
                this.f267388d = 1;
                if (interfaceC5604i.collect(c90105a, this) == objM68194g) {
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

    @NotNull
    /* renamed from: a */
    public static final InterfaceC5597e0<Integer> m209371a(@NotNull InterfaceC5604i<? extends Pair<? extends VacWebsocketType, ? extends Object>> webSocketConnectionState) {
        Intrinsics.checkNotNullParameter(webSocketConnectionState, "webSocketConnectionState");
        InterfaceC5597e0<Integer> interfaceC5597e0M25784a = C5629u0.m25784a(0);
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.f160327d = -1L;
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264494a()), null, null, new a(webSocketConnectionState, longRef, interfaceC5597e0M25784a, null), 3, null);
        return interfaceC5597e0M25784a;
    }
}
