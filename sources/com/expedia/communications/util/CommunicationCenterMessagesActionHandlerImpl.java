package com.expedia.communications.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.PaymentsHandler;
import com.expedia.bookings.utils.intent.IntentFactory;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.communications.factory.ConversationDetailUrlFactory;
import com.expedia.communications.performance.VrboInboxComponentId;
import com.expedia.communications.performance.VrboInboxConversationDetailComponentId;
import com.expedia.performance.tracker.model.ScreenId;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.ComponentReadyForInteraction;
import tj0.InterfaceC72640c0;
import ur1.EnumC76260g;
import ur1.InterfaceC76255b;
import ur1.InterfaceC76256c;

/* compiled from: CommunicationCenterMessagesActionHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010'R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/communications/util/CommunicationCenterMessagesActionHandlerImpl;", "Lur1/c;", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "deeplinkHandler", "Lcom/expedia/communications/factory/ConversationDetailUrlFactory;", "conversationDetailUrlFactory", "Lcom/expedia/PaymentsHandler;", "paymentsHandler", "Ltj0/c0;", "rumTrackable", "Lcom/expedia/bookings/utils/intent/IntentFactory;", "intentFactory", "<init>", "(Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;Lcom/expedia/communications/factory/ConversationDetailUrlFactory;Lcom/expedia/PaymentsHandler;Ltj0/c0;Lcom/expedia/bookings/utils/intent/IntentFactory;)V", "Lur1/b$l;", "", "handleClick", "(Lur1/b$l;)V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "Landroid/content/Intent;", "createShareIntent", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/content/Intent;", "Lur1/g;", "componentRendered", "handleScreenComponentRendered", "(Lur1/g;)V", "Lur1/b;", "action", "handle", "(Lur1/b;)V", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "Lcom/expedia/communications/factory/ConversationDetailUrlFactory;", "Lcom/expedia/PaymentsHandler;", "Ltj0/c0;", "Lcom/expedia/bookings/utils/intent/IntentFactory;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CommunicationCenterMessagesActionHandlerImpl implements InterfaceC76256c {
    public static final int $stable = 8;

    @NotNull
    private final ConversationDetailUrlFactory conversationDetailUrlFactory;

    @NotNull
    private final DeepLinkActionHandler deeplinkHandler;

    @NotNull
    private final IntentFactory intentFactory;

    @NotNull
    private final INavUtilsWrapper navUtilsWrapper;

    @NotNull
    private final PaymentsHandler paymentsHandler;

    @NotNull
    private final InterfaceC72640c0 rumTrackable;

    /* compiled from: CommunicationCenterMessagesActionHandlerImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC76260g.values().length];
            try {
                iArr[EnumC76260g.f309387d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC76260g.f309388e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC76260g.f309389f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CommunicationCenterMessagesActionHandlerImpl(@NotNull INavUtilsWrapper navUtilsWrapper, @NotNull DeepLinkActionHandler deeplinkHandler, @NotNull ConversationDetailUrlFactory conversationDetailUrlFactory, @NotNull PaymentsHandler paymentsHandler, @NotNull InterfaceC72640c0 rumTrackable, @NotNull IntentFactory intentFactory) {
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "navUtilsWrapper");
        Intrinsics.checkNotNullParameter(deeplinkHandler, "deeplinkHandler");
        Intrinsics.checkNotNullParameter(conversationDetailUrlFactory, "conversationDetailUrlFactory");
        Intrinsics.checkNotNullParameter(paymentsHandler, "paymentsHandler");
        Intrinsics.checkNotNullParameter(rumTrackable, "rumTrackable");
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        this.navUtilsWrapper = navUtilsWrapper;
        this.deeplinkHandler = deeplinkHandler;
        this.conversationDetailUrlFactory = conversationDetailUrlFactory;
        this.paymentsHandler = paymentsHandler;
        this.rumTrackable = rumTrackable;
        this.intentFactory = intentFactory;
    }

    private final Intent createShareIntent(Context context, Uri uri) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setDataAndTypeAndNormalize(uri, context.getContentResolver().getType(uri));
        intent.setFlags(1);
        intent.putExtra("android.intent.extra.STREAM", uri);
        return intent;
    }

    private final void handleClick(InterfaceC76255b.l lVar) {
        if (lVar.getIsExternal()) {
            lVar.getContext().startActivity(this.intentFactory.createIntent("android.intent.action.VIEW", lVar.getUrl()));
        } else {
            DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(this.deeplinkHandler, lVar.getUrl(), lVar.getContext(), false, 4, null);
        }
    }

    private final void handleScreenComponentRendered(EnumC76260g componentRendered) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[componentRendered.ordinal()];
        if (i14 == 1) {
            this.rumTrackable.trackEvent(new ComponentReadyForInteraction(ScreenId.VRBO_INBOX.getId(), VrboInboxComponentId.INBOX_LIST.getId(), 0, null, 12, null));
        } else if (i14 == 2) {
            this.rumTrackable.trackEvent(new ComponentReadyForInteraction(ScreenId.VRBO_INBOX_CONVERSATION_DETAIL.getId(), VrboInboxConversationDetailComponentId.TOP_BAR_VIEW.getId(), 0, null, 12, null));
        } else {
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.rumTrackable.trackEvent(new ComponentReadyForInteraction(ScreenId.VRBO_INBOX_CONVERSATION_DETAIL.getId(), VrboInboxConversationDetailComponentId.MESSAGES_LIST_VIEW.getId(), 0, null, 12, null));
        }
    }

    @Override // ur1.InterfaceC76256c
    public void handle(@NotNull InterfaceC76255b action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof InterfaceC76255b.e) {
            InterfaceC76255b.e eVar = (InterfaceC76255b.e) action;
            DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(this.deeplinkHandler, eVar.getUrl(), eVar.getContext(), false, 4, null);
            return;
        }
        if (action instanceof InterfaceC76255b.s) {
            this.navUtilsWrapper.showAccountSignIn(((InterfaceC76255b.s) action).getContext());
            return;
        }
        if (action instanceof InterfaceC76255b.n) {
            InterfaceC76255b.n nVar = (InterfaceC76255b.n) action;
            DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(this.deeplinkHandler, this.conversationDetailUrlFactory.generateConversationUrl(nVar.getMessageId(), true), nVar.getContext(), false, 4, null);
            return;
        }
        if (action instanceof InterfaceC76255b.k) {
            this.paymentsHandler.handle((InterfaceC76255b.k) action, this.navUtilsWrapper);
            return;
        }
        if (action instanceof InterfaceC76255b.i) {
            InterfaceC76255b.i iVar = (InterfaceC76255b.i) action;
            DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(this.deeplinkHandler, iVar.getUrl(), iVar.getContext(), false, 4, null);
            return;
        }
        if (action instanceof InterfaceC76255b.j) {
            InterfaceC76255b.j jVar = (InterfaceC76255b.j) action;
            jVar.getContext().startActivity(Intent.createChooser(createShareIntent(jVar.getContext(), jVar.getUri()), null));
        } else if (action instanceof InterfaceC76255b.q) {
            InterfaceC76255b.q qVar = (InterfaceC76255b.q) action;
            DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(this.deeplinkHandler, qVar.getUrl(), qVar.getContext(), false, 4, null);
        } else if (action instanceof InterfaceC76255b.r) {
            handleScreenComponentRendered(((InterfaceC76255b.r) action).getComponent());
        } else if (action instanceof InterfaceC76255b.l) {
            handleClick((InterfaceC76255b.l) action);
        }
    }
}
