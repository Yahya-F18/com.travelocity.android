package py2;

import cg1.Event;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fz2.C28639s;
import ix2.ClientSideAttributes;
import ix2.InterfaceC35731n;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md0.VirtualAgentControlMessageAttributesInput;
import md0.VirtualAgentControlMessageFlagsInput;
import md0.VirtualAgentControlMessageInput;
import org.jetbrains.annotations.NotNull;
import p618te.VacQuickReplyItem;
import p618te.VirtualAgentControlActionableFragment;
import p618te.VirtualAgentControlSendMessageActionFragment;
import vx2.ActionSourceData;
import vx2.C78516h0;
import vx2.C78531p;
import vx2.VacDialogData;

/* compiled from: ActionHandler.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\nJ%\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J0\u0010\u001a\u001a\u00020\b2!\u0010\u0019\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00152\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R3\u0010%\u001a\u001f\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\b\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, m122960d2 = {"Lpy2/d;", "", "<init>", "()V", "Lvx2/a;", "src", "Lvx2/p;", "chatWindowStates", "", "e", "(Lvx2/a;Lvx2/p;)V", PhoneLaunchActivity.TAG, "Lix2/n;", "trackingProvider", "h", "(Lvx2/a;Lvx2/p;Lix2/n;)V", "Lpy2/g;", "router", "k", "(Lpy2/g;)V", "Lkotlin/Function1;", "Lmd0/u25;", "Lkotlin/ParameterName;", "name", "messageInput", "callback", "l", "(Lkotlin/jvm/functions/Function1;)V", "", "Lte/z3$a;", "analytics", "d", "(Lix2/n;Lmd0/u25;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lpy2/g;", "b", "Lkotlin/jvm/functions/Function1;", "sendMsgAction", "Lfz2/s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lfz2/s;", "urlHandler", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: py2.d */
/* loaded from: classes2.dex */
public final class C61681d {

    /* renamed from: a, reason: from kotlin metadata */
    public InterfaceC61684g router;

    /* renamed from: b, reason: from kotlin metadata */
    public Function1<? super VirtualAgentControlMessageInput, Unit> sendMsgAction;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public C28639s urlHandler = new C28639s();

    /* renamed from: g */
    public static final Unit m192448g(C78531p c78531p) {
        if (c78531p != null) {
            c78531p.m246533F(null);
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m192449i(VacQuickReplyItem.Dialog dialog, C61681d c61681d, C78531p c78531p, ActionSourceData actionSourceData, InterfaceC35731n interfaceC35731n) {
        VacQuickReplyItem.SendMessage sendMessage = dialog.getOpenDialogButton().getSendMessage();
        if (sendMessage != null) {
            VirtualAgentControlMessageInput virtualAgentControlMessageInputM246489c = C78516h0.m246489c(sendMessage);
            Function1<? super VirtualAgentControlMessageInput, Unit> function1 = c61681d.sendMsgAction;
            if (function1 != null) {
                function1.invoke(virtualAgentControlMessageInputM246489c);
            }
            c78531p.m246533F(null);
            C78531p.m246521U(c78531p, false, null, actionSourceData.getQuickReplyItem(), 2, null);
            c61681d.m192451d(interfaceC35731n, virtualAgentControlMessageInputM246489c, dialog.getOpenDialogButton().m226509a());
        }
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m192450j(C78531p c78531p) {
        c78531p.m246533F(null);
        return Unit.f159932a;
    }

    /* renamed from: d */
    public final void m192451d(InterfaceC35731n trackingProvider, VirtualAgentControlMessageInput messageInput, List<VacQuickReplyItem.Analytic> analytics) {
        String strM146515a;
        AbstractC46506w0<String> abstractC46506w0M158368c;
        AbstractC46506w0<String> abstractC46506w0M156564a;
        if (analytics != null) {
            ArrayList<VacQuickReplyItem.Analytic> arrayList = new ArrayList();
            for (Object obj : analytics) {
                if (((VacQuickReplyItem.Analytic) obj).getVacAnalyticsFragment().getOnVirtualAgentControlInteractionAnalyticEvent() != null) {
                    arrayList.add(obj);
                }
            }
            for (VacQuickReplyItem.Analytic analytic : arrayList) {
                String eventName = Event.INSTANCE.m33478a().m33477a().getEventName();
                VirtualAgentControlMessageAttributesInput virtualAgentControlMessageAttributesInputM146515a = messageInput.m158921d().m146515a();
                if (virtualAgentControlMessageAttributesInputM146515a == null || (abstractC46506w0M156564a = virtualAgentControlMessageAttributesInputM146515a.m156564a()) == null || (strM146515a = abstractC46506w0M156564a.m146515a()) == null) {
                    VirtualAgentControlMessageFlagsInput virtualAgentControlMessageFlagsInputM146515a = messageInput.m158922e().m146515a();
                    strM146515a = (virtualAgentControlMessageFlagsInputM146515a == null || (abstractC46506w0M158368c = virtualAgentControlMessageFlagsInputM146515a.m158368c()) == null) ? null : abstractC46506w0M158368c.m146515a();
                    if (strM146515a == null) {
                        strM146515a = messageInput.getUmid();
                    }
                }
                InterfaceC35731n.a.m106908c(trackingProvider, null, new ClientSideAttributes(null, eventName, null, strM146515a, 5, null), null, null, null, 28, null);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: e */
    public final void m192452e(@NotNull ActionSourceData src, @NotNull C78531p chatWindowStates) {
        VirtualAgentControlActionableFragment.OnVirtualAgentControlWebviewAction onVirtualAgentControlWebviewAction;
        InterfaceC61684g interfaceC61684g;
        VirtualAgentControlSendMessageActionFragment virtualAgentControlSendMessageActionFragment;
        VirtualAgentControlActionableFragment.OnVirtualAgentControlDialogAction onVirtualAgentControlDialogAction;
        VirtualAgentControlActionableFragment.Action action;
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(chatWindowStates, "chatWindowStates");
        VirtualAgentControlActionableFragment vacActionableFrag = src.getVacActionableFrag();
        String str = (vacActionableFrag == null || (action = vacActionableFrag.getAction()) == null) ? null : action.get__typename();
        if (str != null) {
            switch (str.hashCode()) {
                case -1341936852:
                    if (str.equals("VirtualAgentControlWebviewAction") && (onVirtualAgentControlWebviewAction = src.getVacActionableFrag().getAction().getOnVirtualAgentControlWebviewAction()) != null) {
                        chatWindowStates.m246544Q(onVirtualAgentControlWebviewAction.getUri());
                        break;
                    }
                    break;
                case 785308981:
                    if (str.equals("VirtualAgentControlRedirectAction") && (interfaceC61684g = this.router) != null) {
                        VirtualAgentControlActionableFragment.OnVirtualAgentControlRedirectAction onVirtualAgentControlRedirectAction = src.getVacActionableFrag().getAction().getOnVirtualAgentControlRedirectAction();
                        String url = onVirtualAgentControlRedirectAction != null ? onVirtualAgentControlRedirectAction.getUrl() : null;
                        if (url != null && src.getContext() != null) {
                            interfaceC61684g.navigate(EnumC61683f.f245333d, url, src.getContext());
                            break;
                        }
                    }
                    break;
                case 799503250:
                    if (str.equals("VirtualAgentControlSendMessageAction") && (virtualAgentControlSendMessageActionFragment = src.getVacActionableFrag().getAction().getVirtualAgentControlSendMessageActionFragment()) != null) {
                        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(virtualAgentControlSendMessageActionFragment.getMessage());
                        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(virtualAgentControlSendMessageActionFragment.getPayload());
                        UUID uuidRandomUUID = UUID.randomUUID();
                        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
                        String string = uuidRandomUUID.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        VirtualAgentControlMessageInput virtualAgentControlMessageInput = new VirtualAgentControlMessageInput(null, null, null, null, null, null, abstractC46506w0M146519c2, abstractC46506w0M146519c, string, 63, null);
                        Function1<? super VirtualAgentControlMessageInput, Unit> function1 = this.sendMsgAction;
                        if (function1 != null) {
                            function1.invoke(virtualAgentControlMessageInput);
                            break;
                        }
                    }
                    break;
                case 1155483233:
                    if (str.equals("VirtualAgentControlDialogAction") && (onVirtualAgentControlDialogAction = src.getVacActionableFrag().getAction().getOnVirtualAgentControlDialogAction()) != null) {
                        chatWindowStates.m246544Q(onVirtualAgentControlDialogAction.getSrcDoc());
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x010b, code lost:
    
        r2 = ma.AbstractC46506w0.INSTANCE;
        r14 = r2.m146519c(r19.getText());
        r13 = r2.m146519c(r19.getDynamicCardActionFrag().getEvent().getPayload());
        r12 = r2.m146519c(md0.a35.f187619i);
        r2 = java.util.UUID.randomUUID();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "randomUUID(...)");
        r15 = r2.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r15, "toString(...)");
        r6 = new md0.VirtualAgentControlMessageInput(null, null, null, null, null, r12, r13, r14, r15, 31, null);
        r0 = r18.sendMsgAction;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x014d, code lost:
    
        if (r0 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x014f, code lost:
    
        r0.invoke(r6);
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m192453f(@org.jetbrains.annotations.NotNull vx2.ActionSourceData r19, final vx2.C78531p r20) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: py2.C61681d.m192453f(vx2.a, vx2.p):void");
    }

    /* renamed from: h */
    public final void m192454h(@NotNull final ActionSourceData src, @NotNull final C78531p chatWindowStates, @NotNull final InterfaceC35731n trackingProvider) {
        VacQuickReplyItem.Button1 button;
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(chatWindowStates, "chatWindowStates");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        if (src.getQuickReplyItem() != null) {
            if (src.getQuickReplyItem().getDialog() == null) {
                Function1<? super VirtualAgentControlMessageInput, Unit> function1 = this.sendMsgAction;
                if (function1 != null) {
                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                    AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(src.getQuickReplyItem().getOutboundMessage());
                    AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(src.getQuickReplyItem().getPayload());
                    UUID uuidRandomUUID = UUID.randomUUID();
                    Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
                    String string = uuidRandomUUID.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    function1.invoke(new VirtualAgentControlMessageInput(null, null, null, null, null, null, abstractC46506w0M146519c2, abstractC46506w0M146519c, string, 63, null));
                    return;
                }
                return;
            }
            final VacQuickReplyItem.Dialog dialog = src.getQuickReplyItem().getDialog();
            List<VacQuickReplyItem.Text> listM226503c = dialog.m226503c();
            String primary = null;
            if ((listM226503c != null ? listM226503c.get(0) : null) == null || dialog.getClose().getPrimary() == null) {
                return;
            }
            VacQuickReplyItem.OpenDialogButton openDialogButton = dialog.getOpenDialogButton();
            if (openDialogButton != null && (button = openDialogButton.getButton()) != null) {
                primary = button.getPrimary();
            }
            if (primary != null) {
                chatWindowStates.m246533F(new VacDialogData(dialog.m226503c().get(0).getValue(), null, EnumC46643c.f187444e, C41063f.m123530q(new EGDSDialogButtonAttributes(dialog.getOpenDialogButton().getButton().getPrimary(), false, new Function0() { // from class: py2.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61681d.m192449i(dialog, this, chatWindowStates, src, trackingProvider);
                    }
                }, 2, null), new EGDSDialogButtonAttributes(dialog.getClose().getPrimary(), false, new Function0() { // from class: py2.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61681d.m192450j(chatWindowStates);
                    }
                }, 2, null)), 2, null));
            }
        }
    }

    /* renamed from: k */
    public final void m192455k(InterfaceC61684g router) {
        this.router = router;
    }

    /* renamed from: l */
    public final void m192456l(@NotNull Function1<? super VirtualAgentControlMessageInput, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.sendMsgAction = callback;
    }
}
