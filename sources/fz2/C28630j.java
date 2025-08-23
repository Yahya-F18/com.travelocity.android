package fz2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsToast;
import ix2.EnumC35725h;
import ix2.VirtualAgentControlInteractionAnalyticEventData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.m25;
import org.jetbrains.annotations.NotNull;
import p618te.VacConversationIntroFragment;
import p618te.VacFeedbackFormAsReportProblemFragment;
import p618te.VacMenuButtonListItem;
import p618te.VacMenuItemAction;
import p618te.VacToggleMenuListItem;
import p618te.VacToolbarFragment;
import p699wb.ChatWindowUIQuery;
import re.AvatarGroupFragment;
import re.EgdsButtonFragment;
import re.IconEgdsButtonFragment;
import re.IconFragment;
import re.VacAnalyticsFragment;
import re.VacChatFooterFragment;
import re.VacChatHeaderFragment;
import re.VirtualAgentControlButtonFragment;
import vx2.AbstractC78530o0;
import vx2.ChatGptOption;
import vx2.MenuData;
import vx2.ReportMessageFormHandler;
import vx2.VacChatFooterData;
import vx2.VacChatHeaderData;
import vx2.VacConversationIntro;
import vx2.VacReportProblemData;
import vx2.VacToolbarData;

/* compiled from: GraphQLToVacModels.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a)\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a!\u0010\"\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lre/vf0;", "data", "Lvx2/j0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lre/vf0;)Lvx2/j0;", "Lwb/f$k;", "headerFragments", "Lvx2/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwb/f$k;)Lvx2/o0;", "Lte/e2;", "conversationIntroFragment", "Lvx2/l0;", "g", "(Lte/e2;)Lvx2/l0;", "Lte/y2;", "reportProblemFragment", "Lvx2/q0;", PhoneLaunchActivity.TAG, "(Lte/y2;)Lvx2/q0;", "", "isSoundEnabled", "Lwb/f$n;", "settingsMenu", "", "Lvx2/a0;", "b", "(ZLwb/f$n;)Ljava/util/List;", "Lte/s3;", "vacMenuButtonListItem", "d", "(Lte/s3;)Lvx2/a0;", "Lte/n4;", "item", "e", "(ZLte/n4;)Lvx2/a0;", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fz2.j */
/* loaded from: classes2.dex */
public final class C28630j {
    @NotNull
    /* renamed from: a */
    public static final VacChatFooterData m85267a(VacChatFooterFragment vacChatFooterFragment) {
        String id4;
        String label;
        String disabledInputPlaceholder;
        VacChatFooterFragment.Microphone microphone;
        IconEgdsButtonFragment iconEgdsButtonFragment;
        IconEgdsButtonFragment.Icon icon;
        String id5;
        String placeholder;
        VacChatFooterFragment.Send send;
        IconEgdsButtonFragment iconEgdsButtonFragment2;
        IconEgdsButtonFragment.Icon icon2;
        VacChatFooterFragment.Attachment attachment;
        VacChatFooterFragment.Input input;
        VirtualAgentControlButtonFragment virtualAgentControlButtonFragment = null;
        VacChatFooterFragment.OnEGDSTextInputField onEGDSTextInputField = (vacChatFooterFragment == null || (input = vacChatFooterFragment.getInput()) == null) ? null : input.getOnEGDSTextInputField();
        if (vacChatFooterFragment != null && (attachment = vacChatFooterFragment.getAttachment()) != null) {
            virtualAgentControlButtonFragment = attachment.getVirtualAgentControlButtonFragment();
        }
        VirtualAgentControlButtonFragment virtualAgentControlButtonFragment2 = virtualAgentControlButtonFragment;
        if (vacChatFooterFragment == null || (send = vacChatFooterFragment.getSend()) == null || (iconEgdsButtonFragment2 = send.getIconEgdsButtonFragment()) == null || (icon2 = iconEgdsButtonFragment2.getIcon()) == null || (id4 = icon2.getId()) == null) {
            id4 = "";
        }
        if (onEGDSTextInputField == null || (label = onEGDSTextInputField.getLabel()) == null) {
            label = "";
        }
        return new VacChatFooterData(virtualAgentControlButtonFragment2, id4, label, (onEGDSTextInputField == null || (placeholder = onEGDSTextInputField.getPlaceholder()) == null) ? "" : placeholder, (vacChatFooterFragment == null || (microphone = vacChatFooterFragment.getMicrophone()) == null || (iconEgdsButtonFragment = microphone.getIconEgdsButtonFragment()) == null || (icon = iconEgdsButtonFragment.getIcon()) == null || (id5 = icon.getId()) == null) ? "" : id5, (vacChatFooterFragment == null || (disabledInputPlaceholder = vacChatFooterFragment.getDisabledInputPlaceholder()) == null) ? "" : disabledInputPlaceholder);
    }

    /* renamed from: b */
    public static final List<MenuData> m85268b(boolean z14, ChatWindowUIQuery.SettingsMenu settingsMenu) {
        ChatWindowUIQuery.OnVirtualAgentControlMenuPopoverView onVirtualAgentControlMenuPopoverView;
        MenuData menuDataM85271e;
        ChatWindowUIQuery.OnVirtualAgentControlMenuBottomSheetView onVirtualAgentControlMenuBottomSheetView;
        MenuData menuDataM85271e2;
        if (settingsMenu != null && (onVirtualAgentControlMenuBottomSheetView = settingsMenu.getOnVirtualAgentControlMenuBottomSheetView()) != null) {
            ArrayList arrayList = new ArrayList();
            for (ChatWindowUIQuery.Element element : onVirtualAgentControlMenuBottomSheetView.m248370a()) {
                VacMenuButtonListItem vacMenuButtonListItem = element.getVacMenuButtonListItem();
                if (vacMenuButtonListItem != null) {
                    arrayList.add(m85270d(vacMenuButtonListItem));
                }
                VacToggleMenuListItem vacToggleMenuListItem = element.getVacToggleMenuListItem();
                if (vacToggleMenuListItem != null && (menuDataM85271e2 = m85271e(z14, vacToggleMenuListItem)) != null) {
                    arrayList.add(menuDataM85271e2);
                }
            }
            return arrayList;
        }
        if (settingsMenu == null || (onVirtualAgentControlMenuPopoverView = settingsMenu.getOnVirtualAgentControlMenuPopoverView()) == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (ChatWindowUIQuery.Element1 element1 : onVirtualAgentControlMenuPopoverView.m248371a()) {
            VacMenuButtonListItem vacMenuButtonListItem2 = element1.getVacMenuButtonListItem();
            if (vacMenuButtonListItem2 != null) {
                arrayList2.add(m85270d(vacMenuButtonListItem2));
            }
            VacToggleMenuListItem vacToggleMenuListItem2 = element1.getVacToggleMenuListItem();
            if (vacToggleMenuListItem2 != null && (menuDataM85271e = m85271e(z14, vacToggleMenuListItem2)) != null) {
                arrayList2.add(menuDataM85271e);
            }
        }
        return arrayList2;
    }

    /* renamed from: c */
    public static final AbstractC78530o0 m85269c(ChatWindowUIQuery.Header header) {
        VacToolbarFragment vacToolbarFragment;
        IconEgdsButtonFragment iconEgdsButtonFragment;
        IconEgdsButtonFragment.Icon icon;
        String id4;
        VacChatHeaderFragment vacChatHeaderFragment;
        AvatarGroupFragment.Image image;
        String description;
        AvatarGroupFragment.Image image2;
        String url;
        AvatarGroupFragment avatarGroupFragment;
        List<AvatarGroupFragment.Item> listM202579a;
        VirtualAgentControlButtonFragment virtualAgentControlButtonFragment;
        VirtualAgentControlButtonFragment virtualAgentControlButtonFragment2;
        VirtualAgentControlButtonFragment.Button button;
        EgdsButtonFragment egdsButtonFragment;
        EgdsButtonFragment.Icon icon2;
        IconFragment iconFragment;
        String id5;
        String str = "";
        if (header == null || (vacChatHeaderFragment = header.getVacChatHeaderFragment()) == null) {
            if (header == null || (vacToolbarFragment = header.getVacToolbarFragment()) == null) {
                return null;
            }
            VacToolbarFragment.CloseButton closeButton = vacToolbarFragment.getCloseButton();
            if (closeButton != null && (iconEgdsButtonFragment = closeButton.getIconEgdsButtonFragment()) != null && (icon = iconEgdsButtonFragment.getIcon()) != null && (id4 = icon.getId()) != null) {
                str = id4;
            }
            return new VacToolbarData(str);
        }
        VacChatHeaderFragment.Close close = vacChatHeaderFragment.getClose();
        String str2 = (close == null || (virtualAgentControlButtonFragment2 = close.getVirtualAgentControlButtonFragment()) == null || (button = virtualAgentControlButtonFragment2.getButton()) == null || (egdsButtonFragment = button.getEgdsButtonFragment()) == null || (icon2 = egdsButtonFragment.getIcon()) == null || (iconFragment = icon2.getIconFragment()) == null || (id5 = iconFragment.getId()) == null) ? "" : id5;
        VacChatHeaderFragment.Close close2 = vacChatHeaderFragment.getClose();
        List<VirtualAgentControlButtonFragment.Analytic> listM201484a = (close2 == null || (virtualAgentControlButtonFragment = close2.getVirtualAgentControlButtonFragment()) == null) ? null : virtualAgentControlButtonFragment.m201484a();
        VacChatHeaderFragment.Avatar avatar = vacChatHeaderFragment.getAvatar();
        AvatarGroupFragment.Item item = (avatar == null || (avatarGroupFragment = avatar.getAvatarGroupFragment()) == null || (listM202579a = avatarGroupFragment.m202579a()) == null) ? null : (AvatarGroupFragment.Item) CollectionsKt.firstOrNull(listM202579a);
        String str3 = (item == null || (image2 = item.getImage()) == null || (url = image2.getUrl()) == null) ? "" : url;
        String str4 = (item == null || (image = item.getImage()) == null || (description = image.getDescription()) == null) ? "" : description;
        String text = vacChatHeaderFragment.getText();
        VacChatHeaderFragment.SettingsMenuTrigger settingsMenuTrigger = vacChatHeaderFragment.getSettingsMenuTrigger();
        return new VacChatHeaderData(str3, str4, text, str2, settingsMenuTrigger != null ? settingsMenuTrigger.getVirtualAgentControlTertiaryButtonFragment() : null, listM201484a, vacChatHeaderFragment.getVisuallyHiddenHeaderAccessibilityLabel());
    }

    @NotNull
    /* renamed from: d */
    public static final MenuData m85270d(@NotNull VacMenuButtonListItem vacMenuButtonListItem) {
        Intrinsics.checkNotNullParameter(vacMenuButtonListItem, "vacMenuButtonListItem");
        Icon icon = vacMenuButtonListItem.getIcon().getIcon();
        String label = vacMenuButtonListItem.getLabel();
        String accessibilityLabel = vacMenuButtonListItem.getAccessibilityLabel();
        VacMenuButtonListItem.Action action = vacMenuButtonListItem.getAction();
        VacMenuItemAction vacMenuItemAction = action != null ? action.getVacMenuItemAction() : null;
        List<VacMenuButtonListItem.Analytic> listM226154c = vacMenuButtonListItem.m226154c();
        ArrayList arrayList = new ArrayList();
        for (VacMenuButtonListItem.Analytic analytic : listM226154c) {
            VacAnalyticsFragment vacAnalyticsFragment = analytic != null ? analytic.getVacAnalyticsFragment() : null;
            if (vacAnalyticsFragment != null) {
                arrayList.add(vacAnalyticsFragment);
            }
        }
        return new MenuData(icon, label, accessibilityLabel, vacMenuItemAction, null, null, arrayList, 48, null);
    }

    /* renamed from: e */
    public static final MenuData m85271e(boolean z14, @NotNull VacToggleMenuListItem item) {
        EgdsToast egdsToast;
        ArrayList arrayList;
        EgdsToast egdsToast2;
        EgdsToast egdsToast3;
        Intrinsics.checkNotNullParameter(item, "item");
        String text = null;
        VacMenuItemAction vacMenuItemAction = new VacMenuItemAction(m25.f195457j, null);
        String id4 = item.getId();
        if (!Intrinsics.m123810e(id4, "toggleSound")) {
            if (!Intrinsics.m123810e(id4, "blockConversation")) {
                return null;
            }
            Icon icon = item.getUncheckedIcon().getIcon();
            String uncheckedLabel = item.getUncheckedLabel();
            String uncheckedAccessibilityLabel = item.getUncheckedAccessibilityLabel();
            VacToggleMenuListItem.UncheckedAction uncheckedAction = item.getUncheckedAction();
            VacMenuItemAction vacMenuItemAction2 = uncheckedAction != null ? uncheckedAction.getVacMenuItemAction() : null;
            InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.valueOf(item.getChecked()), null, 2, null);
            VacToggleMenuListItem.UncheckedToast uncheckedToast = item.getUncheckedToast();
            if (uncheckedToast != null && (egdsToast = uncheckedToast.getEgdsToast()) != null) {
                text = egdsToast.getText();
            }
            return new MenuData(icon, uncheckedLabel, uncheckedAccessibilityLabel, vacMenuItemAction2, interfaceC53449i1M167685f, text, null, 64, null);
        }
        Icon icon2 = z14 ? item.getUncheckedIcon().getIcon() : item.getCheckedIcon().getIcon();
        String uncheckedLabel2 = z14 ? item.getUncheckedLabel() : item.getCheckedLabel();
        String uncheckedAccessibilityLabel2 = z14 ? item.getUncheckedAccessibilityLabel() : item.getCheckedAccessibilityLabel();
        if (z14) {
            List<VacToggleMenuListItem.UncheckedAnalytic> listM225958l = item.m225958l();
            arrayList = new ArrayList();
            for (VacToggleMenuListItem.UncheckedAnalytic uncheckedAnalytic : listM225958l) {
                VacAnalyticsFragment vacAnalyticsFragment = uncheckedAnalytic != null ? uncheckedAnalytic.getVacAnalyticsFragment() : null;
                if (vacAnalyticsFragment != null) {
                    arrayList.add(vacAnalyticsFragment);
                }
            }
        } else {
            List<VacToggleMenuListItem.CheckedAnalytic> listM225950d = item.m225950d();
            arrayList = new ArrayList();
            for (VacToggleMenuListItem.CheckedAnalytic checkedAnalytic : listM225950d) {
                VacAnalyticsFragment vacAnalyticsFragment2 = checkedAnalytic != null ? checkedAnalytic.getVacAnalyticsFragment() : null;
                if (vacAnalyticsFragment2 != null) {
                    arrayList.add(vacAnalyticsFragment2);
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        InterfaceC53449i1 interfaceC53449i1M167685f2 = C53513x2.m167685f(Boolean.valueOf(z14), null, 2, null);
        if (z14) {
            VacToggleMenuListItem.UncheckedToast uncheckedToast2 = item.getUncheckedToast();
            if (uncheckedToast2 != null && (egdsToast3 = uncheckedToast2.getEgdsToast()) != null) {
                text = egdsToast3.getText();
            }
        } else {
            VacToggleMenuListItem.CheckedToast checkedToast = item.getCheckedToast();
            if (checkedToast != null && (egdsToast2 = checkedToast.getEgdsToast()) != null) {
                text = egdsToast2.getText();
            }
        }
        return new MenuData(icon2, uncheckedLabel2, uncheckedAccessibilityLabel2, vacMenuItemAction, interfaceC53449i1M167685f2, text, arrayList2);
    }

    @NotNull
    /* renamed from: f */
    public static final VacReportProblemData m85272f(VacFeedbackFormAsReportProblemFragment vacFeedbackFormAsReportProblemFragment) {
        String primary;
        String primary2;
        VacFeedbackFormAsReportProblemFragment.SubmitForm submitForm;
        VacFeedbackFormAsReportProblemFragment.OnUIPrimaryButton onUIPrimaryButton;
        String primary3;
        VacFeedbackFormAsReportProblemFragment.Comments comments;
        String placeholder;
        VacFeedbackFormAsReportProblemFragment.Comments comments2;
        String label;
        String secondary;
        VacFeedbackFormAsReportProblemFragment.OpenForm openForm;
        VacFeedbackFormAsReportProblemFragment.OnUITertiaryButton onUITertiaryButton;
        List<VacFeedbackFormAsReportProblemFragment.Analytic> listM226404a;
        VacFeedbackFormAsReportProblemFragment.OnVirtualAgentControlInteractionAnalyticEvent onVirtualAgentControlInteractionAnalyticEvent;
        List<VacFeedbackFormAsReportProblemFragment.Option> listM226407d;
        String text;
        VacFeedbackFormAsReportProblemFragment.Label label2;
        VacFeedbackFormAsReportProblemFragment.OnEGDSPlainText onEGDSPlainText;
        VacFeedbackFormAsReportProblemFragment.Form form;
        VacFeedbackFormAsReportProblemFragment.OnReportProblemForm onReportProblemForm = (vacFeedbackFormAsReportProblemFragment == null || (form = vacFeedbackFormAsReportProblemFragment.getForm()) == null) ? null : form.getOnReportProblemForm();
        ArrayList arrayList = new ArrayList();
        if (onReportProblemForm != null && (listM226407d = onReportProblemForm.m226407d()) != null) {
            for (VacFeedbackFormAsReportProblemFragment.Option option : listM226407d) {
                VacFeedbackFormAsReportProblemFragment.OnEGDSBasicCheckBox onEGDSBasicCheckBox = option.getOnEGDSBasicCheckBox();
                if (onEGDSBasicCheckBox == null || (label2 = onEGDSBasicCheckBox.getLabel()) == null || (onEGDSPlainText = label2.getOnEGDSPlainText()) == null || (text = onEGDSPlainText.getText()) == null) {
                    text = "";
                }
                VacFeedbackFormAsReportProblemFragment.OnEGDSBasicCheckBox onEGDSBasicCheckBox2 = option.getOnEGDSBasicCheckBox();
                arrayList.add(new ChatGptOption(text, onEGDSBasicCheckBox2 != null ? onEGDSBasicCheckBox2.getEnabled() : false));
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (onReportProblemForm != null && (listM226404a = onReportProblemForm.m226404a()) != null) {
            for (VacFeedbackFormAsReportProblemFragment.Analytic analytic : listM226404a) {
                if (Intrinsics.m123810e(analytic.get__typename(), "VirtualAgentControlInteractionAnalyticEvent") && (onVirtualAgentControlInteractionAnalyticEvent = analytic.getOnVirtualAgentControlInteractionAnalyticEvent()) != null) {
                    linkedHashMap.put(EnumC35725h.f136775d, new VirtualAgentControlInteractionAnalyticEventData(onVirtualAgentControlInteractionAnalyticEvent.getEventName(), onVirtualAgentControlInteractionAnalyticEvent.getEventVersion(), onVirtualAgentControlInteractionAnalyticEvent.getPayload()));
                }
            }
        }
        if (vacFeedbackFormAsReportProblemFragment == null || (openForm = vacFeedbackFormAsReportProblemFragment.getOpenForm()) == null || (onUITertiaryButton = openForm.getOnUITertiaryButton()) == null || (primary = onUITertiaryButton.getPrimary()) == null) {
            primary = "";
        }
        ReportMessageFormHandler reportMessageFormHandler = new ReportMessageFormHandler(primary, null);
        if (onReportProblemForm == null || (primary2 = onReportProblemForm.getPrimary()) == null) {
            primary2 = "";
        }
        return new VacReportProblemData(reportMessageFormHandler, primary2, (onReportProblemForm == null || (secondary = onReportProblemForm.getSecondary()) == null) ? "" : secondary, arrayList, (onReportProblemForm == null || (comments2 = onReportProblemForm.getComments()) == null || (label = comments2.getLabel()) == null) ? "" : label, (onReportProblemForm == null || (comments = onReportProblemForm.getComments()) == null || (placeholder = comments.getPlaceholder()) == null) ? "" : placeholder, (onReportProblemForm == null || (submitForm = onReportProblemForm.getSubmitForm()) == null || (onUIPrimaryButton = submitForm.getOnUIPrimaryButton()) == null || (primary3 = onUIPrimaryButton.getPrimary()) == null) ? "" : primary3, linkedHashMap);
    }

    /* renamed from: g */
    public static final VacConversationIntro m85273g(VacConversationIntroFragment vacConversationIntroFragment) {
        String primary;
        if (vacConversationIntroFragment == null) {
            return null;
        }
        String primary2 = vacConversationIntroFragment.getPrimary();
        String str = "";
        if (primary2 == null) {
            primary2 = "";
        }
        String secondary = vacConversationIntroFragment.getSecondary();
        if (secondary == null) {
            secondary = "";
        }
        VacConversationIntroFragment.BottomBorder bottomBorder = vacConversationIntroFragment.getBottomBorder();
        if (bottomBorder != null && (primary = bottomBorder.getPrimary()) != null) {
            str = primary;
        }
        return new VacConversationIntro(primary2, secondary, str);
    }
}
