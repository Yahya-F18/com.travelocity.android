package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.profile.action.resolver.SDUIActionResolver;
import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import com.expedia.profile.p138vm.LinkViewModel;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tc3.AbstractC72106j;
import tc3.EGDSInlineLinkModel;
import tc3.EGDSInlineLinks;
import tc3.EnumC72105i;

/* compiled from: EGDSSpannableTextToEGCTransformer.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/profile/transformer/EGDSSpannableTextToEGCTransformer;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/profile/action/resolver/SDUIActionResolver;", "actionResolver", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "analyticsLogger", "<init>", "(Lcom/expedia/profile/action/resolver/SDUIActionResolver;Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;)V", "", "completeText", "", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$ProfileLink;", OTUXParamsKeys.OT_UX_LINKS, "Ltc3/b;", "getEGDSTextAndLink", "(Ljava/lang/String;Ljava/util/List;)Ltc3/b;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Ltc3/j;", "linkStyle", "(Ljava/lang/String;Ljava/util/List;)Ltc3/j;", "Lcom/expedia/profile/action/resolver/SDUIActionResolver;", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class EGDSSpannableTextToEGCTransformer implements SDUIElementTransformer {
    public static final int $stable = 0;

    @NotNull
    private final SDUIActionResolver actionResolver;

    @NotNull
    private final ProfileAnalyticsLogger analyticsLogger;

    public EGDSSpannableTextToEGCTransformer(@NotNull SDUIActionResolver actionResolver, @NotNull ProfileAnalyticsLogger analyticsLogger) {
        Intrinsics.checkNotNullParameter(actionResolver, "actionResolver");
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        this.actionResolver = actionResolver;
        this.analyticsLogger = analyticsLogger;
    }

    private final EGDSInlineLinks getEGDSTextAndLink(String completeText, List<SDUIProfileElement.ProfileLink> links) {
        String str = completeText + " %@";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (SDUIProfileElement.ProfileLink profileLink : links) {
            linkedHashMap.put(profileLink.getText(), profileLink.getLinkAction());
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            final SDUIAction sDUIAction = (SDUIAction) entry.getValue();
            arrayList.add(new EGDSInlineLinkModel(str2, new Function0() { // from class: com.expedia.profile.transformer.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return EGDSSpannableTextToEGCTransformer.getEGDSTextAndLink$lambda$6$lambda$5(sDUIAction, this);
                }
            }));
        }
        return new EGDSInlineLinks(str, "%@", arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getEGDSTextAndLink$lambda$6$lambda$5(SDUIAction sDUIAction, EGDSSpannableTextToEGCTransformer eGDSSpannableTextToEGCTransformer) {
        if (sDUIAction != null) {
            eGDSSpannableTextToEGCTransformer.analyticsLogger.logEvent(sDUIAction.getAnalytics());
            eGDSSpannableTextToEGCTransformer.actionResolver.resolve(sDUIAction);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence transform$lambda$2$lambda$0(SDUIProfileElement.SDUIEGDSPlainText it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String text = it.getText();
        return text == null ? "" : text;
    }

    @NotNull
    public final AbstractC72106j linkStyle(@NotNull String completeText, @NotNull List<SDUIProfileElement.ProfileLink> links) {
        Intrinsics.checkNotNullParameter(completeText, "completeText");
        Intrinsics.checkNotNullParameter(links, "links");
        return new AbstractC72106j.a.C90153a(getEGDSTextAndLink(completeText, links), EnumC72105i.valueOf(((SDUIProfileElement.ProfileLink) CollectionsKt.m123361v0(links)).getSize().name())).m225013b();
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        SDUIProfileElement.SDUIEGDSSpannableText sDUIEGDSSpannableText = element instanceof SDUIProfileElement.SDUIEGDSSpannableText ? (SDUIProfileElement.SDUIEGDSSpannableText) element : null;
        if (sDUIEGDSSpannableText != null) {
            List<SDUIElement> components = sDUIEGDSSpannableText.getComponents();
            ArrayList arrayList = new ArrayList();
            for (Object obj : components) {
                if (obj instanceof SDUIProfileElement.SDUIEGDSPlainText) {
                    arrayList.add(obj);
                }
            }
            String strE0 = CollectionsKt.m123302E0(arrayList, "\n\n", null, null, 0, null, new Function1() { // from class: com.expedia.profile.transformer.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return EGDSSpannableTextToEGCTransformer.transform$lambda$2$lambda$0((SDUIProfileElement.SDUIEGDSPlainText) obj2);
                }
            }, 30, null);
            List<SDUIElement> components2 = sDUIEGDSSpannableText.getComponents();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : components2) {
                if (obj2 instanceof SDUIProfileElement.ProfileLink) {
                    arrayList2.add(obj2);
                }
            }
            List<AbstractC36062d<?>> listM123518e = C41062e.m123518e(new AbstractC36062d.EGLink(new LinkViewModel(linkStyle(strE0, arrayList2), new Function0() { // from class: com.expedia.profile.transformer.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            })));
            if (listM123518e != null) {
                return listM123518e;
            }
        }
        return C41063f.m123527n();
    }
}
