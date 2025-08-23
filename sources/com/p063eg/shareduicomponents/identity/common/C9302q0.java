package com.p063eg.shareduicomponents.identity.common;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsSpannableText;
import ge.EgdsStandardLink;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.hn0;
import md0.uq4;
import md0.vm0;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityBasicCheckBox;
import p251fw.EGDSSpannableText;
import p251fw.EGDSSpannableTextItem;
import p251fw.EGDSText;
import p251fw.EgdsIdentityStandardLink;
import p251fw.IdentitySpannableTextField;

/* compiled from: CommonUIExtensions.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0005\u001a\u00020\u0002*\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\f\u001a\u00020\u000b*\u00020\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0013\u001a\u00020\u0012*\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0000*\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018\u001a4\u0010\u001f\u001a\u00020\u001c\"\b\b\u0000\u0010\u001a*\u00020\u0019*\u00028\u00002\u0017\u0010\u001e\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\u0002\b\u001d¢\u0006\u0004\b\u001f\u0010 \u001a\u0015\u0010\"\u001a\u0004\u0018\u00010!*\u0004\u0018\u00010!¢\u0006\u0004\b\"\u0010#\"\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%¨\u0006'"}, m122960d2 = {"", "Lfw/h0$a;", "Lge/n7$b;", "g", "(Ljava/util/List;)Ljava/util/List;", PhoneLaunchActivity.TAG, "(Lfw/h0$a;)Lge/n7$b;", "Lfw/h0;", "Lfw/e6;", "h", "(Lfw/h0;)Lfw/e6;", "Lge/x7;", "e", "(Lfw/h0$a;)Lge/x7;", "Lfw/k0;", "Lge/x7$b;", "b", "(Lfw/k0;)Lge/x7$b;", "Lge/x7$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfw/k0;)Lge/x7$a;", "Ldw/o2;", "Lfw/e6$b;", "i", "(Ldw/o2;)Ljava/util/List;", "", "T", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "action", "d", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "", "Ljava/util/Set;", "executedInstances", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.identity.common.q0 */
/* loaded from: classes19.dex */
public final class C9302q0 {

    /* renamed from: a */
    @NotNull
    public static final Set<Object> f45639a = new LinkedHashSet();

    @NotNull
    /* renamed from: a */
    public static final EgdsStandardLink.LinkAction m36548a(@NotNull EGDSSpannableTextItem eGDSSpannableTextItem) {
        UiLinkAction.Resource resource;
        uq4 target;
        UiLinkAction.Analytics analytics;
        EgdsIdentityStandardLink egdsIdentityStandardLink;
        EgdsIdentityStandardLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        EgdsIdentityStandardLink egdsIdentityStandardLink2;
        EgdsIdentityStandardLink.LinkAction linkAction2;
        UiLinkAction uiLinkAction2;
        EgdsIdentityStandardLink egdsIdentityStandardLink3;
        EgdsIdentityStandardLink.LinkAction linkAction3;
        UiLinkAction uiLinkAction3;
        EgdsIdentityStandardLink egdsIdentityStandardLink4;
        EgdsIdentityStandardLink.LinkAction linkAction4;
        UiLinkAction uiLinkAction4;
        Intrinsics.checkNotNullParameter(eGDSSpannableTextItem, "<this>");
        EGDSText eGDSText = eGDSSpannableTextItem.getEGDSText();
        String accessibility = (eGDSText == null || (egdsIdentityStandardLink4 = eGDSText.getEgdsIdentityStandardLink()) == null || (linkAction4 = egdsIdentityStandardLink4.getLinkAction()) == null || (uiLinkAction4 = linkAction4.getUiLinkAction()) == null) ? null : uiLinkAction4.getAccessibility();
        EGDSText eGDSText2 = eGDSSpannableTextItem.getEGDSText();
        if (eGDSText2 == null || (egdsIdentityStandardLink3 = eGDSText2.getEgdsIdentityStandardLink()) == null || (linkAction3 = egdsIdentityStandardLink3.getLinkAction()) == null || (uiLinkAction3 = linkAction3.getUiLinkAction()) == null || (resource = uiLinkAction3.getResource()) == null) {
            resource = new UiLinkAction.Resource("", new Uri("", "", null, null, null, null));
        }
        EGDSText eGDSText3 = eGDSSpannableTextItem.getEGDSText();
        if (eGDSText3 == null || (egdsIdentityStandardLink2 = eGDSText3.getEgdsIdentityStandardLink()) == null || (linkAction2 = egdsIdentityStandardLink2.getLinkAction()) == null || (uiLinkAction2 = linkAction2.getUiLinkAction()) == null || (target = uiLinkAction2.getTarget()) == null) {
            target = uq4.f202408i;
        }
        EGDSText eGDSText4 = eGDSSpannableTextItem.getEGDSText();
        if (eGDSText4 == null || (egdsIdentityStandardLink = eGDSText4.getEgdsIdentityStandardLink()) == null || (linkAction = egdsIdentityStandardLink.getLinkAction()) == null || (uiLinkAction = linkAction.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null) {
            analytics = new UiLinkAction.Analytics("", new ClientSideAnalytics("", "", null));
        }
        return new EgdsStandardLink.LinkAction("", new UiLinkAction(accessibility, resource, target, analytics));
    }

    /* renamed from: b */
    public static final EgdsStandardLink.LinkIcon m36549b(@NotNull EGDSSpannableTextItem eGDSSpannableTextItem) {
        Icon icon;
        EgdsIdentityStandardLink egdsIdentityStandardLink;
        EgdsIdentityStandardLink.LinkIcon linkIcon;
        Intrinsics.checkNotNullParameter(eGDSSpannableTextItem, "<this>");
        EGDSText eGDSText = eGDSSpannableTextItem.getEGDSText();
        if (eGDSText == null || (egdsIdentityStandardLink = eGDSText.getEgdsIdentityStandardLink()) == null || (linkIcon = egdsIdentityStandardLink.getLinkIcon()) == null || (icon = linkIcon.getIcon()) == null) {
            icon = new Icon("", "", null, "", null, null, null);
        }
        return new EgdsStandardLink.LinkIcon("", icon);
    }

    /* renamed from: c */
    public static final String m36550c(String str) {
        if (str == null || StringsKt.m130339n0(str)) {
            return null;
        }
        return str;
    }

    /* renamed from: d */
    public static final <T> void m36551d(@NotNull T t14, @NotNull Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(t14, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Set<Object> set = f45639a;
        if (set.contains(t14)) {
            return;
        }
        set.add(t14);
        action.invoke(t14);
    }

    @NotNull
    /* renamed from: e */
    public static final EgdsStandardLink m36552e(@NotNull EGDSSpannableText.InlineContent inlineContent) {
        hn0 linkTextSize;
        EgdsIdentityStandardLink egdsIdentityStandardLink;
        EgdsIdentityStandardLink egdsIdentityStandardLink2;
        EgdsIdentityStandardLink egdsIdentityStandardLink3;
        EgdsIdentityStandardLink egdsIdentityStandardLink4;
        Intrinsics.checkNotNullParameter(inlineContent, "<this>");
        EGDSText eGDSText = inlineContent.getEGDSSpannableTextItem().getEGDSText();
        vm0 iconPosition = null;
        String text = (eGDSText == null || (egdsIdentityStandardLink4 = eGDSText.getEgdsIdentityStandardLink()) == null) ? null : egdsIdentityStandardLink4.getText();
        if (text == null) {
            text = "";
        }
        EGDSText eGDSText2 = inlineContent.getEGDSSpannableTextItem().getEGDSText();
        boolean z14 = (eGDSText2 == null || (egdsIdentityStandardLink3 = eGDSText2.getEgdsIdentityStandardLink()) == null || !egdsIdentityStandardLink3.getDisabled()) ? false : true;
        EGDSText eGDSText3 = inlineContent.getEGDSSpannableTextItem().getEGDSText();
        if (eGDSText3 == null || (egdsIdentityStandardLink2 = eGDSText3.getEgdsIdentityStandardLink()) == null || (linkTextSize = egdsIdentityStandardLink2.getLinkTextSize()) == null) {
            linkTextSize = hn0.f192393i;
        }
        EGDSText eGDSText4 = inlineContent.getEGDSSpannableTextItem().getEGDSText();
        if (eGDSText4 != null && (egdsIdentityStandardLink = eGDSText4.getEgdsIdentityStandardLink()) != null) {
            iconPosition = egdsIdentityStandardLink.getIconPosition();
        }
        return new EgdsStandardLink(text, z14, linkTextSize, iconPosition, m36549b(inlineContent.getEGDSSpannableTextItem()), m36548a(inlineContent.getEGDSSpannableTextItem()));
    }

    @NotNull
    /* renamed from: f */
    public static final EgdsSpannableText.InlineContent m36553f(@NotNull EGDSSpannableText.InlineContent inlineContent) {
        Intrinsics.checkNotNullParameter(inlineContent, "<this>");
        String str = inlineContent.get__typename();
        EGDSText eGDSText = inlineContent.getEGDSSpannableTextItem().getEGDSText();
        return new EgdsSpannableText.InlineContent(str, null, eGDSText != null ? eGDSText.getEgdsPlainText() : null, null, m36552e(inlineContent), null, null);
    }

    @NotNull
    /* renamed from: g */
    public static final List<EgdsSpannableText.InlineContent> m36554g(@NotNull List<EGDSSpannableText.InlineContent> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m36553f((EGDSSpannableText.InlineContent) it.next()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: h */
    public static final IdentitySpannableTextField m36555h(@NotNull EGDSSpannableText eGDSSpannableText) {
        Intrinsics.checkNotNullParameter(eGDSSpannableText, "<this>");
        return new IdentitySpannableTextField(C41063f.m123527n(), new IdentitySpannableTextField.Text("__typename", eGDSSpannableText), C41063f.m123527n());
    }

    /* renamed from: i */
    public static final List<IdentitySpannableTextField.LinkAnalytic> m36556i(@NotNull IdentityBasicCheckBox identityBasicCheckBox) {
        Intrinsics.checkNotNullParameter(identityBasicCheckBox, "<this>");
        List<IdentityBasicCheckBox.LinkAnalytic> listM68863c = identityBasicCheckBox.m68863c();
        if (listM68863c == null) {
            return null;
        }
        List<IdentityBasicCheckBox.LinkAnalytic> list = listM68863c;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new IdentitySpannableTextField.LinkAnalytic("__typename", ((IdentityBasicCheckBox.LinkAnalytic) it.next()).getIdentityAnalyticsPair()));
        }
        return arrayList;
    }
}
