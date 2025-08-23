package jy2;

import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import du3.C23268a;
import fz2.C28638r;
import ix2.InterfaceC35731n;
import iy2.C35795d;
import java.util.List;
import k22.InterfaceC38625d;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kx2.C42344a;
import lx2.AbstractC45589b;
import lx2.EnumC45588a;
import ma.AbstractC46506w0;
import md0.AuthenticationConfigInput;
import md0.ContextInput;
import md0.VirtualAgentControlAttributeInput;
import md0.VirtualAgentControlMessageInput;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import px2.InterfaceC61538a;
import si2.C68779c;
import sx2.C70227d;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import vx2.AbstractC78518i0;
import vx2.ChatConfigs;
import vx2.ChatOptions;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: RomieViewModel.kt */
@Metadata(m122959d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJe\u0010 \u001a\u00020\u001f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020,H\u0000¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u001fH\u0000¢\u0006\u0004\b/\u0010#J\u000f\u00100\u001a\u00020\u001fH\u0014¢\u0006\u0004\b0\u0010#R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R*\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020,0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020,0D8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020J0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010BR\u0016\u0010N\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010MR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020P0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0017\u0010Y\u001a\u00020T8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X¨\u0006Z"}, m122960d2 = {"Ljy2/a;", "Lsx2/d;", "Lpx2/a;", "cds", "Lvx2/j;", "chatOptions", "Lsi2/c;", "networkStateMonitor", "<init>", "(Lpx2/a;Lvx2/j;Lsi2/c;)V", "Loz2/a;", "commonVMComponent", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/km;", "authenticationConfigInput", "Ltz2/u;", "telemetry", "Lix2/n;", "trackingProvider", "Lvx2/e;", "chatConfig", "", "pointOfSale", "Lk22/d;", "fileManager", "Lfz2/r;", "uriToFileConvertor", "Ltz2/o;", "experimentProvider", "", "S4", "(Loz2/a;Lmd0/u40;Lma/w0;Ltz2/u;Lix2/n;Lvx2/e;Ljava/lang/String;Lk22/d;Lfz2/r;Ltz2/o;)V", "X4", "()V", "Lmd0/u25;", "messageInput", "I0", "(Lmd0/u25;)V", "Lvx2/i0;", "event", "A4", "(Lvx2/i0;)V", "Llx2/b;", "T4", "(Llx2/b;)V", "W4", "onCleared", "T", "Lvx2/e;", "Q4", "()Lvx2/e;", "V4", "(Lvx2/e;)V", "U", "Lma/w0;", "getAuthenticationConfig", "()Lma/w0;", "U4", "(Lma/w0;)V", "authenticationConfig", "V", "Lmd0/u40;", "Law3/e0;", "W", "Law3/e0;", "_closeOptionState", "Law3/s0;", "X", "Law3/s0;", "getCloseOptionState", "()Law3/s0;", "closeOptionState", "", "Y", "_showSheetState", "Z", "isSkipResume", "", "Lmd0/y05;", "u0", "Ljava/util/List;", "conversationAttributes", "Liy2/d;", "v0", "Liy2/d;", "R4", "()Liy2/d;", "sessionTracker", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jy2.a */
/* loaded from: classes2.dex */
public final class C38440a extends C70227d {

    /* renamed from: T, reason: from kotlin metadata */
    public ChatConfigs chatConfig;

    /* renamed from: U, reason: from kotlin metadata */
    public AbstractC46506w0<AuthenticationConfigInput> authenticationConfig;

    /* renamed from: V, reason: from kotlin metadata */
    public ContextInput context;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC45589b> _closeOptionState;

    /* renamed from: X, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC45589b> closeOptionState;

    /* renamed from: Y, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _showSheetState;

    /* renamed from: Z, reason: from kotlin metadata */
    public boolean isSkipResume;

    /* renamed from: u0, reason: from kotlin metadata */
    @NotNull
    public final List<VirtualAgentControlAttributeInput> conversationAttributes;

    /* renamed from: v0, reason: from kotlin metadata */
    @NotNull
    public final C35795d sessionTracker;

    /* compiled from: RomieViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.romie.viewmodel.RomieViewModel$initializeRomieViewModel$1", m123675f = "RomieViewModel.kt", m123676l = {82, 84}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: jy2.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f148471d;

        /* renamed from: f */
        public final /* synthetic */ ChatConfigs f148473f;

        /* compiled from: RomieViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", "", "it"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.romie.viewmodel.RomieViewModel$initializeRomieViewModel$1$convoReady$1", m123675f = "RomieViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: jy2.a$a$a, reason: collision with other inner class name */
        public static final class C89873a extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {

            /* renamed from: d */
            public int f148474d;

            /* renamed from: e */
            public /* synthetic */ boolean f148475e;

            public C89873a(Continuation<? super C89873a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C89873a c89873a = new C89873a(continuation);
                c89873a.f148475e = ((Boolean) obj).booleanValue();
                return c89873a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f148474d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return Boxing.m123669a(this.f148475e);
            }

            public final Object invoke(boolean z14, Continuation<? super Boolean> continuation) {
                return ((C89873a) create(Boolean.valueOf(z14), continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: RomieViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", "", "it"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.romie.viewmodel.RomieViewModel$initializeRomieViewModel$1$convoReady$2", m123675f = "RomieViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: jy2.a$a$b */
        public static final class b extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {

            /* renamed from: d */
            public int f148476d;

            /* renamed from: e */
            public /* synthetic */ boolean f148477e;

            public b(Continuation<? super b> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(continuation);
                bVar.f148477e = ((Boolean) obj).booleanValue();
                return bVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f148476d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return Boxing.m123669a(this.f148477e);
            }

            public final Object invoke(boolean z14, Continuation<? super Boolean> continuation) {
                return ((b) create(Boolean.valueOf(z14), continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ChatConfigs chatConfigs, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f148473f = chatConfigs;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C38440a.this.new a(this.f148473f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0056, code lost:
        
            if (r2 == r1) goto L17;
         */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00c2  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                r19 = this;
                r0 = r19
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f148471d
                r3 = 0
                r4 = 2
                r5 = 0
                r6 = 1
                if (r2 == 0) goto L26
                if (r2 == r6) goto L20
                if (r2 != r4) goto L18
                kotlin.ResultKt.m122984b(r20)
                r2 = r20
                goto L59
            L18:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L20:
                kotlin.ResultKt.m122984b(r20)
                r2 = r20
                goto L3d
            L26:
                kotlin.ResultKt.m122984b(r20)
                jy2.a r2 = jy2.C38440a.this
                aw3.s0 r2 = jy2.C38440a.m114991O4(r2)
                jy2.a$a$a r7 = new jy2.a$a$a
                r7.<init>(r5)
                r0.f148471d = r6
                java.lang.Object r2 = aw3.C5608k.m25654E(r2, r7, r0)
                if (r2 != r1) goto L3d
                goto L58
            L3d:
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 != 0) goto L64
                jy2.a r2 = jy2.C38440a.this
                aw3.s0 r2 = jy2.C38440a.m114992P4(r2)
                jy2.a$a$b r7 = new jy2.a$a$b
                r7.<init>(r5)
                r0.f148471d = r4
                java.lang.Object r2 = aw3.C5608k.m25654E(r2, r7, r0)
                if (r2 != r1) goto L59
            L58:
                return r1
            L59:
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r1 = r2.booleanValue()
                if (r1 == 0) goto L62
                goto L64
            L62:
                r1 = r3
                goto L65
            L64:
                r1 = r6
            L65:
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r1)
                vx2.e r2 = r0.f148473f
                r1.getClass()
                java.lang.String r2 = r2.getInitialPrompt()
                int r2 = r2.length()
                if (r2 <= 0) goto L79
                r5 = r1
            L79:
                if (r5 == 0) goto Lb0
                jy2.a r1 = jy2.C38440a.this
                vx2.e r2 = r0.f148473f
                md0.u25 r7 = new md0.u25
                ma.w0$b r4 = ma.AbstractC46506w0.INSTANCE
                java.lang.String r2 = r2.getInitialPrompt()
                ma.w0 r15 = r4.m146519c(r2)
                java.util.UUID r2 = java.util.UUID.randomUUID()
                java.lang.String r4 = "randomUUID(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                java.lang.String r2 = r2.toString()
                java.lang.String r4 = "toString(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                r17 = 127(0x7f, float:1.78E-43)
                r18 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r16 = r2
                r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
                r1.mo114994I0(r7)
            Lb0:
                jy2.a r1 = jy2.C38440a.this
                iy2.d r1 = r1.getSessionTracker()
                vx2.e r0 = r0.f148473f
                java.lang.String r0 = r0.getInitialPrompt()
                int r0 = r0.length()
                if (r0 <= 0) goto Lc3
                r3 = r6
            Lc3:
                r1.m246468e(r3)
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: jy2.C38440a.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C38440a(@NotNull InterfaceC61538a cds, @NotNull ChatOptions chatOptions, @NotNull C68779c networkStateMonitor) {
        super(cds, chatOptions, networkStateMonitor);
        Intrinsics.checkNotNullParameter(cds, "cds");
        Intrinsics.checkNotNullParameter(chatOptions, "chatOptions");
        Intrinsics.checkNotNullParameter(networkStateMonitor, "networkStateMonitor");
        InterfaceC5597e0<AbstractC45589b> interfaceC5597e0M25784a = C5629u0.m25784a(AbstractC45589b.a.f183091a);
        this._closeOptionState = interfaceC5597e0M25784a;
        this.closeOptionState = C5608k.m25678b(interfaceC5597e0M25784a);
        this._showSheetState = C5629u0.m25784a(Boolean.FALSE);
        this.conversationAttributes = CollectionsKt.m123358t1(chatOptions.m246491a());
        this.sessionTracker = new C35795d();
    }

    @Override // sx2.C70227d
    /* renamed from: A4 */
    public void mo114993A4(@NotNull AbstractC78518i0 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof AbstractC78518i0.c) {
            this._showSheetState.setValue(Boolean.TRUE);
            m114998T4(AbstractC45589b.b.f183092a);
        } else if (event instanceof AbstractC78518i0.UserTyping) {
            super.mo114993A4(event);
        }
    }

    @Override // sx2.C70227d, vx2.InterfaceC78517i
    /* renamed from: I0 */
    public void mo114994I0(@NotNull VirtualAgentControlMessageInput messageInput) {
        Intrinsics.checkNotNullParameter(messageInput, "messageInput");
        this.sessionTracker.m246467d();
        super.mo114994I0(messageInput);
    }

    @NotNull
    /* renamed from: Q4 */
    public final ChatConfigs m114995Q4() {
        ChatConfigs chatConfigs = this.chatConfig;
        if (chatConfigs != null) {
            return chatConfigs;
        }
        Intrinsics.m123828w("chatConfig");
        return null;
    }

    @NotNull
    /* renamed from: R4, reason: from getter */
    public final C35795d getSessionTracker() {
        return this.sessionTracker;
    }

    /* renamed from: S4 */
    public final void m114997S4(@NotNull InterfaceC59117a commonVMComponent, @NotNull ContextInput context, @NotNull AbstractC46506w0<AuthenticationConfigInput> authenticationConfigInput, @NotNull InterfaceC74589u telemetry, @NotNull InterfaceC35731n trackingProvider, @NotNull ChatConfigs chatConfig, @NotNull String pointOfSale, @NotNull InterfaceC38625d fileManager, @NotNull C28638r uriToFileConvertor, @NotNull AbstractC74583o experimentProvider) {
        Intrinsics.checkNotNullParameter(commonVMComponent, "commonVMComponent");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authenticationConfigInput, "authenticationConfigInput");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(chatConfig, "chatConfig");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(fileManager, "fileManager");
        Intrinsics.checkNotNullParameter(uriToFileConvertor, "uriToFileConvertor");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        if (getViewModelInitialized()) {
            return;
        }
        super.m219037t4(commonVMComponent, telemetry, context, trackingProvider, pointOfSale, fileManager, uriToFileConvertor, experimentProvider);
        m115000V4(chatConfig);
        this.context = context;
        m114999U4(authenticationConfigInput);
        m115001W4();
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(chatConfig, null), 3, null);
    }

    /* renamed from: T4 */
    public final void m114998T4(@NotNull AbstractC45589b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this._showSheetState.setValue(Boolean.FALSE);
        if (!(event instanceof AbstractC45589b.a)) {
            if (event instanceof AbstractC45589b.b) {
                this._closeOptionState.setValue(event);
            }
        } else {
            InterfaceC35731n trackingProvider = getTrackingProvider();
            Intrinsics.m123813h(trackingProvider, "null cannot be cast to non-null type com.eg.shareduicomponents.virtualAgent.chatbot.chatgpt.ChatGPTTracking");
            ((C42344a) trackingProvider).m133424a(EnumC45588a.f183085e);
            this._closeOptionState.setValue(event);
        }
    }

    /* renamed from: U4 */
    public final void m114999U4(@NotNull AbstractC46506w0<AuthenticationConfigInput> abstractC46506w0) {
        Intrinsics.checkNotNullParameter(abstractC46506w0, "<set-?>");
        this.authenticationConfig = abstractC46506w0;
    }

    /* renamed from: V4 */
    public final void m115000V4(@NotNull ChatConfigs chatConfigs) {
        Intrinsics.checkNotNullParameter(chatConfigs, "<set-?>");
        this.chatConfig = chatConfigs;
    }

    /* renamed from: W4 */
    public final void m115001W4() {
        if (m114995Q4().getInitialPrompt().length() > 0) {
            this.isSkipResume = true;
            getCds().mo192191q1(true);
        }
        this.conversationAttributes.add(new VirtualAgentControlAttributeInput("skipResume", String.valueOf(this.isSkipResume)));
        this.conversationAttributes.add(new VirtualAgentControlAttributeInput("skipWelcome", String.valueOf(getCds().mo192166M0())));
        this.conversationAttributes.add(new VirtualAgentControlAttributeInput("forceNewConversation", "false"));
        getChatOptions().m246498h(this.conversationAttributes);
    }

    /* renamed from: X4 */
    public final void m115002X4() {
        getCds().mo192191q1(true);
        getCds().mo192193v(false);
        this.isSkipResume = true;
    }

    @Override // sx2.C70227d, androidx.view.AbstractC4086d1
    public void onCleared() {
        m218985B4();
        super.onCleared();
    }
}
