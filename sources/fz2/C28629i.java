package fz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.vacsdk.vacwebsocket.model.MessageData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC49136lz;
import md0.yw1;
import org.jetbrains.annotations.NotNull;
import p618te.VirtualAgentControlInboundDynamicCardMessageFragment;
import p618te.VirtualAgentControlInboundFileMessageFragment;
import p618te.VirtualAgentControlInboundMessageFragment;
import p618te.VirtualAgentControlInboundQuickReplyFragment;
import p618te.VirtualAgentControlInboundTextMessageFragment;
import vx2.C78511f;

/* compiled from: FooterUtil.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lfz2/i;", "", "<init>", "()V", "Lvx2/f;", "chatFooterStates", "Lcom/vacsdk/vacwebsocket/model/MessageData;", "data", "", "b", "(Lvx2/f;Lcom/vacsdk/vacwebsocket/model/MessageData;)V", "chatInput", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Z", "Lfz2/x;", "Lfz2/x;", "convertorUtil", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fz2.i */
/* loaded from: classes2.dex */
public final class C28629i {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C28644x convertorUtil = new C28644x();

    /* compiled from: FooterUtil.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fz2.i$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f106277a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f106278b;

        static {
            int[] iArr = new int[yw1.values().length];
            try {
                iArr[yw1.f207060g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yw1.f207061h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f106277a = iArr;
            int[] iArr2 = new int[EnumC49136lz.values().length];
            try {
                iArr2[EnumC49136lz.f195364h.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC49136lz.f195363g.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f106278b = iArr2;
        }
    }

    /* renamed from: a */
    public final boolean m85265a(Object chatInput) {
        yw1 interactionMode;
        EnumC49136lz chatInputStatus;
        int i14;
        if (chatInput instanceof VirtualAgentControlInboundDynamicCardMessageFragment.ChatInput) {
            VirtualAgentControlInboundDynamicCardMessageFragment.ChatInput chatInput2 = (VirtualAgentControlInboundDynamicCardMessageFragment.ChatInput) chatInput;
            interactionMode = chatInput2.getInteractionMode();
            chatInputStatus = chatInput2.getChatInputStatus();
        } else if (chatInput instanceof VirtualAgentControlInboundFileMessageFragment.ChatInput) {
            VirtualAgentControlInboundFileMessageFragment.ChatInput chatInput3 = (VirtualAgentControlInboundFileMessageFragment.ChatInput) chatInput;
            interactionMode = chatInput3.getInteractionMode();
            chatInputStatus = chatInput3.getChatInputStatus();
        } else if (chatInput instanceof VirtualAgentControlInboundQuickReplyFragment.ChatInput) {
            VirtualAgentControlInboundQuickReplyFragment.ChatInput chatInput4 = (VirtualAgentControlInboundQuickReplyFragment.ChatInput) chatInput;
            interactionMode = chatInput4.getInteractionMode();
            chatInputStatus = chatInput4.getChatInputStatus();
        } else if (chatInput instanceof VirtualAgentControlInboundTextMessageFragment.ChatInput) {
            VirtualAgentControlInboundTextMessageFragment.ChatInput chatInput5 = (VirtualAgentControlInboundTextMessageFragment.ChatInput) chatInput;
            interactionMode = chatInput5.getInteractionMode();
            chatInputStatus = chatInput5.getChatInputStatus();
        } else {
            interactionMode = null;
            chatInputStatus = null;
        }
        boolean z14 = interactionMode == null || (i14 = a.f106277a[interactionMode.ordinal()]) == 1 || i14 != 2;
        if (chatInputStatus == null) {
            return z14;
        }
        int i15 = a.f106278b[chatInputStatus.ordinal()];
        return i15 == 1 || i15 != 2;
    }

    /* renamed from: b */
    public final void m85266b(@NotNull C78511f chatFooterStates, @NotNull MessageData data) {
        Intrinsics.checkNotNullParameter(chatFooterStates, "chatFooterStates");
        Intrinsics.checkNotNullParameter(data, "data");
        VirtualAgentControlInboundMessageFragment virtualAgentControlInboundMessageFragmentM85352l = this.convertorUtil.m85352l(data.getText());
        if (virtualAgentControlInboundMessageFragmentM85352l != null) {
            VirtualAgentControlInboundDynamicCardMessageFragment virtualAgentControlInboundDynamicCardMessageFragment = virtualAgentControlInboundMessageFragmentM85352l.getVirtualAgentControlInboundDynamicCardMessageFragment();
            if (virtualAgentControlInboundDynamicCardMessageFragment != null) {
                VirtualAgentControlInboundDynamicCardMessageFragment.StateUpdates stateUpdates = virtualAgentControlInboundDynamicCardMessageFragment.getStateUpdates();
                chatFooterStates.m246477b(m85265a(stateUpdates != null ? stateUpdates.getChatInput() : null));
            }
            VirtualAgentControlInboundFileMessageFragment virtualAgentControlInboundFileMessageFragment = virtualAgentControlInboundMessageFragmentM85352l.getVirtualAgentControlInboundFileMessageFragment();
            if (virtualAgentControlInboundFileMessageFragment != null) {
                VirtualAgentControlInboundFileMessageFragment.StateUpdates stateUpdates2 = virtualAgentControlInboundFileMessageFragment.getStateUpdates();
                chatFooterStates.m246477b(m85265a(stateUpdates2 != null ? stateUpdates2.getChatInput() : null));
            }
            VirtualAgentControlInboundQuickReplyFragment virtualAgentControlInboundQuickReplyFragment = virtualAgentControlInboundMessageFragmentM85352l.getVirtualAgentControlInboundQuickReplyFragment();
            if (virtualAgentControlInboundQuickReplyFragment != null) {
                VirtualAgentControlInboundQuickReplyFragment.StateUpdates stateUpdates3 = virtualAgentControlInboundQuickReplyFragment.getStateUpdates();
                chatFooterStates.m246477b(m85265a(stateUpdates3 != null ? stateUpdates3.getChatInput() : null));
            }
            VirtualAgentControlInboundTextMessageFragment virtualAgentControlInboundTextMessageFragment = virtualAgentControlInboundMessageFragmentM85352l.getVirtualAgentControlInboundTextMessageFragment();
            if (virtualAgentControlInboundTextMessageFragment != null) {
                VirtualAgentControlInboundTextMessageFragment.StateUpdates stateUpdates4 = virtualAgentControlInboundTextMessageFragment.getStateUpdates();
                chatFooterStates.m246477b(m85265a(stateUpdates4 != null ? stateUpdates4.getChatInput() : null));
            }
        }
    }
}
