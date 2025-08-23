package gy2;

import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46494q0;
import ma.InterfaceC46502u0;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import p699wb.ActiveConversationQuery;
import p699wb.ChatWindowUIQuery;
import p699wb.CreateConversationMutation;
import p699wb.SendConversationEventMutation;
import p699wb.SendMessageMutation;
import p699wb.VacChatHistoryQuery;
import p699wb.VacConfigQuery;
import p699wb.VirtualAgentControlChatbotPopupQuery;
import p699wb.VirtualAgentControlCoachmarkQuery;
import p708wl.ChatbotConfigQuery;
import uz2.AbstractC76863d;
import wx2.C81041b;
import wx2.EnumC81040a;
import zz2.C89027h;

/* compiled from: VacExperienceApiProxy.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 82\u00020\u0001:\u000248B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\n0\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\n0\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\u0006H\u0086@¢\u0006\u0004\b\u000e\u0010\fJ*\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006H\u0086@¢\u0006\u0004\b\u0010\u0010\fJ*\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\n0\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006H\u0086@¢\u0006\u0004\b\u0012\u0010\fJ*\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\n0\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006H\u0086@¢\u0006\u0004\b\u0014\u0010\fJ*\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\n0\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006H\u0086@¢\u0006\u0004\b\u0016\u0010\fJ*\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\n0\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00170\u0006H\u0086@¢\u0006\u0004\b\u0018\u0010\fJ*\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\n0\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ*\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\n0\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0019H\u0086@¢\u0006\u0004\b\u001f\u0010\u001dJ*\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\n0\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020 0\u0019H\u0086@¢\u0006\u0004\b!\u0010\u001dJ>\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t\"\b\b\u0000\u0010#*\u00020\"2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\b\b\u0002\u0010%\u001a\u00020$H\u0082@¢\u0006\u0004\b&\u0010'J>\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t\"\b\b\u0000\u0010#*\u00020(2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\b\b\u0002\u0010%\u001a\u00020$H\u0082@¢\u0006\u0004\b)\u0010*J=\u00102\u001a\u000201\"\b\b\u0000\u0010#*\u00020+2\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b2\u00103R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u00069"}, m122960d2 = {"Lgy2/a;", "", "Loz2/a;", "commonVMComponent", "<init>", "(Loz2/a;)V", "Lma/y0;", "Lwb/b$b;", "query", "Law3/s0;", "Luz2/d;", "d", "(Lma/y0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwb/k1$b;", "o", "Lwb/o1$c;", "q", "Lwb/l1$b;", "r", "Lwb/p1$c;", "n", "Lwb/f$f;", "p", "Lwl/a$d;", "e", "Lma/q0;", "Lwb/n$d;", "mutation", PhoneLaunchActivity.TAG, "(Lma/q0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwb/e1$b;", "l", "Lwb/d1$b;", "k", "Lma/y0$a;", "D", "", "shouldLog", "i", "(Lma/y0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lma/q0$a;", "g", "(Lma/q0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lma/u0$a;", "Lma/u0;", "operation", "egResult", "", "startTime", "", "m", "(Lma/u0;Luz2/d;J)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loz2/a;", "getCommonVMComponent", "()Loz2/a;", "b", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gy2.a */
/* loaded from: classes2.dex */
public final class C31093a {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f116445c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC59117a commonVMComponent;

    /* compiled from: VacExperienceApiProxy.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgy2/a$a;", "", "Loz2/a;", "commonVMComponent", "<init>", "(Loz2/a;)V", "b", "(Loz2/a;)Lgy2/a$a;", "Lgy2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lgy2/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Loz2/a;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gy2.a$a, reason: from toString */
    public static final /* data */ class Builder {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public InterfaceC59117a commonVMComponent;

        /* JADX WARN: Multi-variable type inference failed */
        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a */
        public final C31093a m92732a() {
            if (this.commonVMComponent == null) {
                throw new IllegalArgumentException("CommonVMComponent must be provided");
            }
            InterfaceC59117a interfaceC59117a = this.commonVMComponent;
            Intrinsics.m123812g(interfaceC59117a);
            return new C31093a(interfaceC59117a, null);
        }

        @NotNull
        /* renamed from: b */
        public final Builder m92733b(@NotNull InterfaceC59117a commonVMComponent) {
            Intrinsics.checkNotNullParameter(commonVMComponent, "commonVMComponent");
            this.commonVMComponent = commonVMComponent;
            return this;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Builder) && Intrinsics.m123810e(this.commonVMComponent, ((Builder) other).commonVMComponent);
        }

        public int hashCode() {
            InterfaceC59117a interfaceC59117a = this.commonVMComponent;
            if (interfaceC59117a == null) {
                return 0;
            }
            return interfaceC59117a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Builder(commonVMComponent=" + this.commonVMComponent + ")";
        }

        public Builder(InterfaceC59117a interfaceC59117a) {
            this.commonVMComponent = interfaceC59117a;
        }

        public /* synthetic */ Builder(InterfaceC59117a interfaceC59117a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : interfaceC59117a);
        }
    }

    /* compiled from: VacExperienceApiProxy.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lgy2/a$b;", "", "<init>", "()V", "Lgy2/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lgy2/a$a;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gy2.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* renamed from: a */
        public final Builder m92734a() {
            return new Builder(null, 1, 0 == true ? 1 : 0);
        }

        public Companion() {
        }
    }

    /* compiled from: VacExperienceApiProxy.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.network.VacExperienceApiProxy", m123675f = "VacExperienceApiProxy.kt", m123676l = {67, 67}, m123677m = "mutation")
    /* renamed from: gy2.a$c */
    public static final class c<D extends InterfaceC46494q0.a> extends ContinuationImpl {

        /* renamed from: d */
        public Object f116448d;

        /* renamed from: e */
        public Object f116449e;

        /* renamed from: f */
        public Object f116450f;

        /* renamed from: g */
        public boolean f116451g;

        /* renamed from: h */
        public long f116452h;

        /* renamed from: i */
        public /* synthetic */ Object f116453i;

        /* renamed from: k */
        public int f116455k;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f116453i = obj;
            this.f116455k |= Integer.MIN_VALUE;
            return C31093a.this.m92722g(null, false, this);
        }
    }

    /* compiled from: VacExperienceApiProxy.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gy2.a$d */
    public static final class d<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<D>> f116456d;

        /* renamed from: e */
        public final /* synthetic */ boolean f116457e;

        /* renamed from: f */
        public final /* synthetic */ C31093a f116458f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC46494q0<D> f116459g;

        /* renamed from: h */
        public final /* synthetic */ long f116460h;

        /* compiled from: VacExperienceApiProxy.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.network.VacExperienceApiProxy$mutation$2", m123675f = "VacExperienceApiProxy.kt", m123676l = {68}, m123677m = "emit")
        /* renamed from: gy2.a$d$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public Object f116461d;

            /* renamed from: e */
            public Object f116462e;

            /* renamed from: f */
            public /* synthetic */ Object f116463f;

            /* renamed from: g */
            public final /* synthetic */ d<T> f116464g;

            /* renamed from: h */
            public int f116465h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(d<? super T> dVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f116464g = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f116463f = obj;
                this.f116465h |= Integer.MIN_VALUE;
                return this.f116464g.emit(null, this);
            }
        }

        public d(InterfaceC5597e0<AbstractC76863d<D>> interfaceC5597e0, boolean z14, C31093a c31093a, InterfaceC46494q0<D> interfaceC46494q0, long j14) {
            this.f116456d = interfaceC5597e0;
            this.f116457e = z14;
            this.f116458f = c31093a;
            this.f116459g = interfaceC46494q0;
            this.f116460h = j14;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(uz2.AbstractC76863d<? extends D> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof gy2.C31093a.d.a
                if (r0 == 0) goto L13
                r0 = r6
                gy2.a$d$a r0 = (gy2.C31093a.d.a) r0
                int r1 = r0.f116465h
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f116465h = r1
                goto L18
            L13:
                gy2.a$d$a r0 = new gy2.a$d$a
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.f116463f
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f116465h
                r3 = 1
                if (r2 == 0) goto L3a
                if (r2 != r3) goto L32
                java.lang.Object r4 = r0.f116462e
                r5 = r4
                uz2.d r5 = (uz2.AbstractC76863d) r5
                java.lang.Object r4 = r0.f116461d
                gy2.a$d r4 = (gy2.C31093a.d) r4
                kotlin.ResultKt.m122984b(r6)
                goto L4c
            L32:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L3a:
                kotlin.ResultKt.m122984b(r6)
                aw3.e0<uz2.d<D>> r6 = r4.f116456d
                r0.f116461d = r4
                r0.f116462e = r5
                r0.f116465h = r3
                java.lang.Object r6 = r6.emit(r5, r0)
                if (r6 != r1) goto L4c
                return r1
            L4c:
                boolean r6 = r4.f116457e
                if (r6 == 0) goto L59
                gy2.a r6 = r4.f116458f
                ma.q0<D> r0 = r4.f116459g
                long r1 = r4.f116460h
                gy2.C31093a.m92716c(r6, r0, r5, r1)
            L59:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: gy2.C31093a.d.emit(uz2.d, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: VacExperienceApiProxy.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.network.VacExperienceApiProxy", m123675f = "VacExperienceApiProxy.kt", m123676l = {53, 53}, m123677m = "query")
    /* renamed from: gy2.a$e */
    public static final class e<D extends InterfaceC46510y0.a> extends ContinuationImpl {

        /* renamed from: d */
        public Object f116466d;

        /* renamed from: e */
        public Object f116467e;

        /* renamed from: f */
        public Object f116468f;

        /* renamed from: g */
        public boolean f116469g;

        /* renamed from: h */
        public long f116470h;

        /* renamed from: i */
        public /* synthetic */ Object f116471i;

        /* renamed from: k */
        public int f116473k;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f116471i = obj;
            this.f116473k |= Integer.MIN_VALUE;
            return C31093a.this.m92723i(null, false, this);
        }
    }

    /* compiled from: VacExperienceApiProxy.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gy2.a$f */
    public static final class f<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<D>> f116474d;

        /* renamed from: e */
        public final /* synthetic */ boolean f116475e;

        /* renamed from: f */
        public final /* synthetic */ C31093a f116476f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC46510y0<D> f116477g;

        /* renamed from: h */
        public final /* synthetic */ long f116478h;

        /* compiled from: VacExperienceApiProxy.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.network.VacExperienceApiProxy$query$2", m123675f = "VacExperienceApiProxy.kt", m123676l = {54}, m123677m = "emit")
        /* renamed from: gy2.a$f$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public Object f116479d;

            /* renamed from: e */
            public Object f116480e;

            /* renamed from: f */
            public /* synthetic */ Object f116481f;

            /* renamed from: g */
            public final /* synthetic */ f<T> f116482g;

            /* renamed from: h */
            public int f116483h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(f<? super T> fVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f116482g = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f116481f = obj;
                this.f116483h |= Integer.MIN_VALUE;
                return this.f116482g.emit(null, this);
            }
        }

        public f(InterfaceC5597e0<AbstractC76863d<D>> interfaceC5597e0, boolean z14, C31093a c31093a, InterfaceC46510y0<D> interfaceC46510y0, long j14) {
            this.f116474d = interfaceC5597e0;
            this.f116475e = z14;
            this.f116476f = c31093a;
            this.f116477g = interfaceC46510y0;
            this.f116478h = j14;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(uz2.AbstractC76863d<? extends D> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof gy2.C31093a.f.a
                if (r0 == 0) goto L13
                r0 = r6
                gy2.a$f$a r0 = (gy2.C31093a.f.a) r0
                int r1 = r0.f116483h
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f116483h = r1
                goto L18
            L13:
                gy2.a$f$a r0 = new gy2.a$f$a
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.f116481f
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f116483h
                r3 = 1
                if (r2 == 0) goto L3a
                if (r2 != r3) goto L32
                java.lang.Object r4 = r0.f116480e
                r5 = r4
                uz2.d r5 = (uz2.AbstractC76863d) r5
                java.lang.Object r4 = r0.f116479d
                gy2.a$f r4 = (gy2.C31093a.f) r4
                kotlin.ResultKt.m122984b(r6)
                goto L4c
            L32:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L3a:
                kotlin.ResultKt.m122984b(r6)
                aw3.e0<uz2.d<D>> r6 = r4.f116474d
                r0.f116479d = r4
                r0.f116480e = r5
                r0.f116483h = r3
                java.lang.Object r6 = r6.emit(r5, r0)
                if (r6 != r1) goto L4c
                return r1
            L4c:
                boolean r6 = r4.f116475e
                if (r6 == 0) goto L59
                gy2.a r6 = r4.f116476f
                ma.y0<D> r0 = r4.f116477g
                long r1 = r4.f116478h
                gy2.C31093a.m92716c(r6, r0, r5, r1)
            L59:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: gy2.C31093a.f.emit(uz2.d, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ C31093a(InterfaceC59117a interfaceC59117a, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC59117a);
    }

    /* renamed from: h */
    public static /* synthetic */ Object m92717h(C31093a c31093a, InterfaceC46494q0 interfaceC46494q0, boolean z14, Continuation continuation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return c31093a.m92722g(interfaceC46494q0, z14, continuation);
    }

    /* renamed from: j */
    public static /* synthetic */ Object m92718j(C31093a c31093a, InterfaceC46510y0 interfaceC46510y0, boolean z14, Continuation continuation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return c31093a.m92723i(interfaceC46510y0, z14, continuation);
    }

    /* renamed from: d */
    public final Object m92719d(@NotNull InterfaceC46510y0<ActiveConversationQuery.Data> interfaceC46510y0, @NotNull Continuation<? super InterfaceC5625s0<? extends AbstractC76863d<ActiveConversationQuery.Data>>> continuation) {
        return m92718j(this, interfaceC46510y0, false, continuation, 2, null);
    }

    /* renamed from: e */
    public final Object m92720e(@NotNull InterfaceC46510y0<ChatbotConfigQuery.Data> interfaceC46510y0, @NotNull Continuation<? super InterfaceC5625s0<? extends AbstractC76863d<ChatbotConfigQuery.Data>>> continuation) {
        return m92718j(this, interfaceC46510y0, false, continuation, 2, null);
    }

    /* renamed from: f */
    public final Object m92721f(@NotNull InterfaceC46494q0<CreateConversationMutation.Data> interfaceC46494q0, @NotNull Continuation<? super InterfaceC5625s0<? extends AbstractC76863d<CreateConversationMutation.Data>>> continuation) {
        return m92717h(this, interfaceC46494q0, false, continuation, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <D extends ma.InterfaceC46494q0.a> java.lang.Object m92722g(ma.InterfaceC46494q0<D> r21, boolean r22, kotlin.coroutines.Continuation<? super aw3.InterfaceC5625s0<? extends uz2.AbstractC76863d<? extends D>>> r23) {
        /*
            r20 = this;
            r0 = r20
            r1 = r23
            boolean r2 = r1 instanceof gy2.C31093a.c
            if (r2 == 0) goto L18
            r2 = r1
            gy2.a$c r2 = (gy2.C31093a.c) r2
            int r3 = r2.f116455k
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f116455k = r3
        L16:
            r6 = r2
            goto L1e
        L18:
            gy2.a$c r2 = new gy2.a$c
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r6.f116453i
            java.lang.Object r2 = du3.C23268a.m68194g()
            int r3 = r6.f116455k
            r4 = 1
            r9 = 2
            r10 = 0
            if (r3 == 0) goto L5b
            if (r3 == r4) goto L3f
            if (r3 != r9) goto L37
            java.lang.Object r0 = r6.f116448d
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            kotlin.ResultKt.m122984b(r1)
            return r0
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            long r3 = r6.f116452h
            boolean r0 = r6.f116451g
            java.lang.Object r5 = r6.f116450f
            aw3.e0 r5 = (aw3.InterfaceC5597e0) r5
            java.lang.Object r7 = r6.f116449e
            ma.q0 r7 = (ma.InterfaceC46494q0) r7
            java.lang.Object r8 = r6.f116448d
            gy2.a r8 = (gy2.C31093a) r8
            kotlin.ResultKt.m122984b(r1)
            r15 = r0
            r18 = r3
            r14 = r5
            r17 = r7
            r16 = r8
            goto L96
        L5b:
            kotlin.ResultKt.m122984b(r1)
            uz2.d$b r1 = new uz2.d$b
            r1.<init>(r10, r10, r9, r10)
            aw3.e0 r1 = aw3.C5629u0.m25784a(r1)
            oz2.a r3 = r0.commonVMComponent
            uz2.n r3 = r3.mo184982c()
            long r11 = java.lang.System.currentTimeMillis()
            r6.f116448d = r0
            r5 = r21
            r6.f116449e = r5
            r6.f116450f = r1
            r13 = r22
            r6.f116451g = r13
            r6.f116452h = r11
            r6.f116455k = r4
            r5 = 0
            r7 = 2
            r8 = 0
            r4 = r21
            java.lang.Object r3 = uz2.InterfaceC76873n.a.m240801c(r3, r4, r5, r6, r7, r8)
            if (r3 != r2) goto L8d
            goto Laf
        L8d:
            r17 = r21
            r16 = r0
            r14 = r1
            r1 = r3
            r18 = r11
            r15 = r13
        L96:
            aw3.i r1 = (aw3.InterfaceC5604i) r1
            aw3.i r0 = aw3.C5608k.m25686f(r1)
            gy2.a$d r13 = new gy2.a$d
            r13.<init>(r14, r15, r16, r17, r18)
            r6.f116448d = r14
            r6.f116449e = r10
            r6.f116450f = r10
            r6.f116455k = r9
            java.lang.Object r0 = r0.collect(r13, r6)
            if (r0 != r2) goto Lb0
        Laf:
            return r2
        Lb0:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: gy2.C31093a.m92722g(ma.q0, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <D extends ma.InterfaceC46510y0.a> java.lang.Object m92723i(ma.InterfaceC46510y0<D> r26, boolean r27, kotlin.coroutines.Continuation<? super aw3.InterfaceC5625s0<? extends uz2.AbstractC76863d<? extends D>>> r28) {
        /*
            r25 = this;
            r0 = r25
            r1 = r28
            boolean r2 = r1 instanceof gy2.C31093a.e
            if (r2 == 0) goto L18
            r2 = r1
            gy2.a$e r2 = (gy2.C31093a.e) r2
            int r3 = r2.f116473k
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f116473k = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            gy2.a$e r2 = new gy2.a$e
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.f116471i
            java.lang.Object r2 = du3.C23268a.m68194g()
            int r3 = r10.f116473k
            r4 = 1
            r13 = 2
            r14 = 0
            if (r3 == 0) goto L5d
            if (r3 == r4) goto L3f
            if (r3 != r13) goto L37
            java.lang.Object r0 = r10.f116466d
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            kotlin.ResultKt.m122984b(r1)
            return r0
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            long r3 = r10.f116470h
            boolean r0 = r10.f116469g
            java.lang.Object r5 = r10.f116468f
            aw3.e0 r5 = (aw3.InterfaceC5597e0) r5
            java.lang.Object r6 = r10.f116467e
            ma.y0 r6 = (ma.InterfaceC46510y0) r6
            java.lang.Object r7 = r10.f116466d
            gy2.a r7 = (gy2.C31093a) r7
            kotlin.ResultKt.m122984b(r1)
            r20 = r0
            r23 = r3
            r19 = r5
            r22 = r6
            r21 = r7
            goto La3
        L5d:
            kotlin.ResultKt.m122984b(r1)
            uz2.d$b r1 = new uz2.d$b
            r1.<init>(r14, r14, r13, r14)
            aw3.e0 r1 = aw3.C5629u0.m25784a(r1)
            oz2.a r3 = r0.commonVMComponent
            uz2.n r3 = r3.mo184982c()
            long r5 = java.lang.System.currentTimeMillis()
            r10.f116466d = r0
            r7 = r26
            r10.f116467e = r7
            r10.f116468f = r1
            r15 = r27
            r10.f116469g = r15
            r10.f116470h = r5
            r10.f116473k = r4
            r8 = r5
            r5 = 0
            r6 = 0
            r7 = 0
            r11 = r8
            r8 = 0
            r9 = 0
            r16 = r11
            r11 = 62
            r12 = 0
            r4 = r26
            java.lang.Object r3 = uz2.InterfaceC76873n.a.m240799a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 != r2) goto L98
            goto Lc0
        L98:
            r22 = r26
            r21 = r0
            r19 = r1
            r1 = r3
            r20 = r15
            r23 = r16
        La3:
            aw3.i r1 = (aw3.InterfaceC5604i) r1
            aw3.i r0 = aw3.C5608k.m25686f(r1)
            gy2.a$f r18 = new gy2.a$f
            r18.<init>(r19, r20, r21, r22, r23)
            r3 = r18
            r1 = r19
            r10.f116466d = r1
            r10.f116467e = r14
            r10.f116468f = r14
            r10.f116473k = r13
            java.lang.Object r0 = r0.collect(r3, r10)
            if (r0 != r2) goto Lc1
        Lc0:
            return r2
        Lc1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gy2.C31093a.m92723i(ma.y0, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: k */
    public final Object m92724k(@NotNull InterfaceC46494q0<SendConversationEventMutation.Data> interfaceC46494q0, @NotNull Continuation<? super InterfaceC5625s0<? extends AbstractC76863d<SendConversationEventMutation.Data>>> continuation) {
        return m92722g(interfaceC46494q0, false, continuation);
    }

    /* renamed from: l */
    public final Object m92725l(@NotNull InterfaceC46494q0<SendMessageMutation.Data> interfaceC46494q0, @NotNull Continuation<? super InterfaceC5625s0<? extends AbstractC76863d<SendMessageMutation.Data>>> continuation) {
        return m92717h(this, interfaceC46494q0, false, continuation, 2, null);
    }

    /* renamed from: m */
    public final <D extends InterfaceC46502u0.a> void m92726m(InterfaceC46502u0<D> operation, AbstractC76863d<? extends D> egResult, long startTime) {
        if (egResult instanceof AbstractC76863d.Error) {
            C81041b.f334779a.m256330d(EnumC81040a.f334773e, operation.name(), String.valueOf(((AbstractC76863d.Error) egResult).mo240752a()), C89027h.m279694a(Long.valueOf(startTime)));
        } else {
            if (egResult instanceof AbstractC76863d.Loading) {
                return;
            }
            if (!(egResult instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            C81041b.f334779a.m256331f(EnumC81040a.f334773e, operation.name(), C89027h.m279694a(Long.valueOf(startTime)));
        }
    }

    /* renamed from: n */
    public final Object m92727n(@NotNull InterfaceC46510y0<VirtualAgentControlCoachmarkQuery.Data> interfaceC46510y0, @NotNull Continuation<? super InterfaceC5625s0<? extends AbstractC76863d<VirtualAgentControlCoachmarkQuery.Data>>> continuation) {
        return m92718j(this, interfaceC46510y0, false, continuation, 2, null);
    }

    /* renamed from: o */
    public final Object m92728o(@NotNull InterfaceC46510y0<VacChatHistoryQuery.Data> interfaceC46510y0, @NotNull Continuation<? super InterfaceC5625s0<? extends AbstractC76863d<VacChatHistoryQuery.Data>>> continuation) {
        return m92718j(this, interfaceC46510y0, false, continuation, 2, null);
    }

    /* renamed from: p */
    public final Object m92729p(@NotNull InterfaceC46510y0<ChatWindowUIQuery.Data> interfaceC46510y0, @NotNull Continuation<? super InterfaceC5625s0<? extends AbstractC76863d<ChatWindowUIQuery.Data>>> continuation) {
        return m92718j(this, interfaceC46510y0, false, continuation, 2, null);
    }

    /* renamed from: q */
    public final Object m92730q(@NotNull InterfaceC46510y0<VirtualAgentControlChatbotPopupQuery.Data> interfaceC46510y0, @NotNull Continuation<? super InterfaceC5625s0<? extends AbstractC76863d<VirtualAgentControlChatbotPopupQuery.Data>>> continuation) {
        return m92718j(this, interfaceC46510y0, false, continuation, 2, null);
    }

    /* renamed from: r */
    public final Object m92731r(@NotNull InterfaceC46510y0<VacConfigQuery.Data> interfaceC46510y0, @NotNull Continuation<? super InterfaceC5625s0<? extends AbstractC76863d<VacConfigQuery.Data>>> continuation) {
        return m92718j(this, interfaceC46510y0, false, continuation, 2, null);
    }

    public C31093a(InterfaceC59117a interfaceC59117a) {
        this.commonVMComponent = interfaceC59117a;
    }
}
