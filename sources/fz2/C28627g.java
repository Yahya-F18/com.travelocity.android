package fz2;

import com.expedia.bookings.growth.p077vm.ScreenshotDetectorImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import ma.AbstractC46506w0;
import md0.EventContentInput;
import md0.TypingIndicatorEventContentInput;
import md0.VirtualAgentControlConversationEventInput;
import md0.m35;
import md0.s15;
import org.jetbrains.annotations.NotNull;
import p618te.VacChatConfigFragment;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: ChatEventUtils.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010 ¨\u0006\""}, m122960d2 = {"Lfz2/g;", "", "Lxv3/o0;", "viewModelScope", "Lkotlin/Function1;", "Lmd0/i15;", "", "sendConversationEvent", "<init>", "(Lxv3/o0;Lkotlin/jvm/functions/Function1;)V", "", "typing", "g", "(Z)V", PhoneLaunchActivity.TAG, "()V", "Lte/y1$d;", "presenceConfig", "e", "(Lte/y1$d;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "isTyping", "d", "(Z)Lmd0/i15;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxv3/o0;", "b", "Lkotlin/jvm/functions/Function1;", "Z", "userTypingEventSent", "Lxv3/b2;", "Lxv3/b2;", "typingTimerJob", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fz2.g */
/* loaded from: classes2.dex */
public final class C28627g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 viewModelScope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<VirtualAgentControlConversationEventInput, Unit> sendConversationEvent;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean userTypingEventSent;

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC84046b2 typingTimerJob;

    /* compiled from: ChatEventUtils.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.util.ChatEventUtils$startTimer$1", m123675f = "ChatEventUtils.kt", m123676l = {27}, m123677m = "invokeSuspend")
    /* renamed from: fz2.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f106273d;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C28627g.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f106273d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f106273d = 1;
                if (C84143y0.m264760b(ScreenshotDetectorImpl.WAIT_TIME_TO_DETECT_SCREENSHOT_AGAIN, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            if (!C28627g.this.userTypingEventSent) {
                C28627g.this.m85254g(false);
                C28627g.this.userTypingEventSent = true;
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C28627g(@NotNull InterfaceC84103o0 viewModelScope, @NotNull Function1<? super VirtualAgentControlConversationEventInput, Unit> sendConversationEvent) {
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        Intrinsics.checkNotNullParameter(sendConversationEvent, "sendConversationEvent");
        this.viewModelScope = viewModelScope;
        this.sendConversationEvent = sendConversationEvent;
    }

    /* renamed from: c */
    public final void m85250c() {
        InterfaceC84046b2 interfaceC84046b2 = this.typingTimerJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.typingTimerJob = null;
    }

    /* renamed from: d */
    public final VirtualAgentControlConversationEventInput m85251d(boolean isTyping) {
        TypingIndicatorEventContentInput typingIndicatorEventContentInput = new TypingIndicatorEventContentInput(null, isTyping, 1, null);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        EventContentInput eventContentInput = new EventContentInput(companion.m146518b(typingIndicatorEventContentInput));
        return new VirtualAgentControlConversationEventInput(companion.m146518b(eventContentInput), s15.f199568i, companion.m146518b(new TypingIndicatorEventContentInput(null, isTyping, 1, null)));
    }

    /* renamed from: e */
    public final void m85252e(VacChatConfigFragment.PresenceConfig presenceConfig) {
        if ((presenceConfig != null ? presenceConfig.getMode() : null) == m35.f195495g) {
            this.sendConversationEvent.invoke(new VirtualAgentControlConversationEventInput(null, s15.f199567h, null, 5, null));
        }
    }

    /* renamed from: f */
    public final void m85253f() {
        this.sendConversationEvent.invoke(new VirtualAgentControlConversationEventInput(null, s15.f199566g, null, 5, null));
    }

    /* renamed from: g */
    public final void m85254g(boolean typing) {
        if (!typing) {
            if (!this.userTypingEventSent) {
                this.sendConversationEvent.invoke(m85251d(typing));
            }
            m85250c();
            return;
        }
        if (this.typingTimerJob == null) {
            this.sendConversationEvent.invoke(m85251d(typing));
            this.userTypingEventSent = false;
        }
        m85255h();
    }

    /* renamed from: h */
    public final void m85255h() {
        m85250c();
        this.typingTimerJob = C84086k.m264625d(this.viewModelScope, null, null, new a(null), 3, null);
    }
}
