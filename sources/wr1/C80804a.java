package wr1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.CommunicationCenterButton;
import re.CommunicationCenterMessageFragment;
import re.CommunicationCenterUiLinkAction;

/* compiled from: AttachmentExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lre/dh$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lre/dh$a;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr1.a */
/* loaded from: classes18.dex */
public final class C80804a {
    /* renamed from: a */
    public static final String m255687a(@NotNull CommunicationCenterMessageFragment.Attachment attachment) {
        EgdsButton egdsButton;
        Intrinsics.checkNotNullParameter(attachment, "<this>");
        CommunicationCenterButton.Button button = attachment.getCommunicationCenterButton().getButton();
        if (button == null || (egdsButton = button.getEgdsButton()) == null) {
            return null;
        }
        return egdsButton.getPrimary();
    }

    /* renamed from: b */
    public static final String m255688b(@NotNull CommunicationCenterMessageFragment.Attachment attachment) {
        EgdsButton egdsButton;
        Intrinsics.checkNotNullParameter(attachment, "<this>");
        CommunicationCenterButton.Button button = attachment.getCommunicationCenterButton().getButton();
        if (button == null || (egdsButton = button.getEgdsButton()) == null) {
            return null;
        }
        return egdsButton.getAccessibility();
    }

    /* renamed from: c */
    public static final String m255689c(@NotNull CommunicationCenterMessageFragment.Attachment attachment) {
        CommunicationCenterUiLinkAction communicationCenterUiLinkAction;
        CommunicationCenterUiLinkAction.Resource resource;
        Intrinsics.checkNotNullParameter(attachment, "<this>");
        CommunicationCenterButton.Action action = attachment.getCommunicationCenterButton().getAction();
        if (action == null || (communicationCenterUiLinkAction = action.getCommunicationCenterUiLinkAction()) == null || (resource = communicationCenterUiLinkAction.getResource()) == null) {
            return null;
        }
        return resource.getValue();
    }
}
