package cy2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import gy2.C31093a;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ChatbotIntentValueInput;
import md0.ClientInfoInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p708wl.ChatbotConfigQuery;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import wx2.C81041b;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ChatBotConfigViewModel.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\n¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R%\u0010\u001e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00140\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lcy2/a;", "Landroidx/lifecycle/d1;", "Ltz2/u;", "telemetry", "Lgy2/a;", "vacExperienceApiProxy", "<init>", "(Ltz2/u;Lgy2/a;)V", "Lmd0/u40;", "context", "Lma/w0;", "", "Lmd0/oz;", "intentMessage", "", "q3", "(Lmd0/u40;Lma/w0;)V", "d", "Lgy2/a;", "Law3/e0;", "Luz2/d;", "Lwl/a$d;", "e", "Law3/e0;", "mutableChatbotConfigQuery", "Law3/s0;", PhoneLaunchActivity.TAG, "Law3/s0;", "r3", "()Law3/s0;", "chatbotConfigQuery", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cy2.a */
/* loaded from: classes2.dex */
public final class C20970a extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C31093a vacExperienceApiProxy;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<ChatbotConfigQuery.Data>> mutableChatbotConfigQuery;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<ChatbotConfigQuery.Data>> chatbotConfigQuery;

    /* compiled from: ChatBotConfigViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.launch.viewmodel.ChatBotConfigViewModel$fetchChatbotConfigQuery$1", m123675f = "ChatBotConfigViewModel.kt", m123676l = {39, 39}, m123677m = "invokeSuspend")
    /* renamed from: cy2.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f72295d;

        /* renamed from: f */
        public final /* synthetic */ ChatbotConfigQuery f72297f;

        /* compiled from: ChatBotConfigViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: cy2.a$a$a, reason: collision with other inner class name */
        public static final class C89620a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C20970a f72298d;

            public C89620a(C20970a c20970a) {
                this.f72298d = c20970a;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<ChatbotConfigQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f72298d.mutableChatbotConfigQuery.setValue(abstractC76863d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ChatbotConfigQuery chatbotConfigQuery, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f72297f = chatbotConfigQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C20970a.this.new a(this.f72297f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
        
            if (((aw3.InterfaceC5625s0) r6).collect(r1, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f72295d
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1e
                if (r1 == r2) goto L1a
                if (r1 == r3) goto L16
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L16:
                kotlin.ResultKt.m122984b(r6)
                goto L53
            L1a:
                kotlin.ResultKt.m122984b(r6)
                goto L41
            L1e:
                kotlin.ResultKt.m122984b(r6)
                cy2.a r6 = cy2.C20970a.this
                aw3.e0 r6 = cy2.C20970a.m61423o3(r6)
                uz2.d$b r1 = new uz2.d$b
                r4 = 0
                r1.<init>(r4, r4, r3, r4)
                r6.setValue(r1)
                cy2.a r6 = cy2.C20970a.this
                gy2.a r6 = cy2.C20970a.m61424p3(r6)
                wl.a r1 = r5.f72297f
                r5.f72295d = r2
                java.lang.Object r6 = r6.m92720e(r1, r5)
                if (r6 != r0) goto L41
                goto L52
            L41:
                aw3.s0 r6 = (aw3.InterfaceC5625s0) r6
                cy2.a$a$a r1 = new cy2.a$a$a
                cy2.a r2 = cy2.C20970a.this
                r1.<init>(r2)
                r5.f72295d = r3
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L53
            L52:
                return r0
            L53:
                kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
                r5.<init>()
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: cy2.C20970a.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C20970a(@NotNull InterfaceC74589u telemetry, @NotNull C31093a vacExperienceApiProxy) {
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(vacExperienceApiProxy, "vacExperienceApiProxy");
        this.vacExperienceApiProxy = vacExperienceApiProxy;
        InterfaceC5597e0<AbstractC76863d<ChatbotConfigQuery.Data>> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this.mutableChatbotConfigQuery = interfaceC5597e0M25784a;
        this.chatbotConfigQuery = C5608k.m25678b(interfaceC5597e0M25784a);
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        String string = uuidRandomUUID.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C81041b.f334779a.m256329c(string, telemetry);
    }

    /* renamed from: q3 */
    public final void m61425q3(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends List<ChatbotIntentValueInput>> intentMessage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentMessage, "intentMessage");
        ClientInfoInput clientInfoInputM146515a = context.m158959c().m146515a();
        String name = clientInfoInputM146515a != null ? clientInfoInputM146515a.getName() : null;
        if (name == null) {
            name = "";
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(new ChatbotConfigQuery(context, name, intentMessage), null), 3, null);
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC5625s0<AbstractC76863d<ChatbotConfigQuery.Data>> m61426r3() {
        return this.chatbotConfigQuery;
    }
}
