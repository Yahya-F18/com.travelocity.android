package vr1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.CommunicationCenterButton;
import re.CommunicationCenterMessageFragment;
import re.CommunicationCenterUiLinkAction;

/* compiled from: CTAExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, m122960d2 = {"Lre/dh$d;", "Lre/rg$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lre/dh$d;)Lre/rg$b;", "", "b", "(Lre/dh$d;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vr1.b */
/* loaded from: classes18.dex */
public final class C78265b {
    /* renamed from: a */
    public static final String m245832a(@NotNull CommunicationCenterMessageFragment.CallToActionButton callToActionButton) {
        EgdsButton egdsButton;
        Intrinsics.checkNotNullParameter(callToActionButton, "<this>");
        CommunicationCenterButton.Button button = callToActionButton.getCommunicationCenterButton().getButton();
        if (button == null || (egdsButton = button.getEgdsButton()) == null) {
            return null;
        }
        return egdsButton.getPrimary();
    }

    /* renamed from: b */
    public static final String m245833b(@NotNull CommunicationCenterMessageFragment.CallToActionButton callToActionButton) {
        CommunicationCenterUiLinkAction communicationCenterUiLinkAction;
        CommunicationCenterUiLinkAction.Resource resource;
        Intrinsics.checkNotNullParameter(callToActionButton, "<this>");
        CommunicationCenterButton.Action action = callToActionButton.getCommunicationCenterButton().getAction();
        if (action == null || (communicationCenterUiLinkAction = action.getCommunicationCenterUiLinkAction()) == null || (resource = communicationCenterUiLinkAction.getResource()) == null) {
            return null;
        }
        return resource.getValue();
    }

    /* renamed from: c */
    public static final CommunicationCenterButton.Button m245834c(@NotNull CommunicationCenterMessageFragment.CallToActionButton callToActionButton) {
        Intrinsics.checkNotNullParameter(callToActionButton, "<this>");
        return callToActionButton.getCommunicationCenterButton().getButton();
    }

    /* renamed from: d */
    public static final String m245835d(@NotNull CommunicationCenterMessageFragment.CallToActionButton callToActionButton) {
        EgdsButton egdsButton;
        Intrinsics.checkNotNullParameter(callToActionButton, "<this>");
        CommunicationCenterButton.Button button = callToActionButton.getCommunicationCenterButton().getButton();
        if (button == null || (egdsButton = button.getEgdsButton()) == null) {
            return null;
        }
        return egdsButton.getAccessibility();
    }
}
