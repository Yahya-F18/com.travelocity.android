package lt1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsInlineLink;
import ge.EgdsSpannableText;
import java.util.ArrayList;
import java.util.List;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p659v1.CustomAccessibilityAction;
import re.CreditCardSpannableText;

/* compiled from: A11YExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a3\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0000*\u0006\u0012\u0002\b\u00030\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\b\u001a\u00020\u0005*\u00020\u00022\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"", "Lkotlin/Function1;", "Lke/s3;", "", "onClick", "Lv1/e;", "b", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lke/s3;Lkotlin/jvm/functions/Function1;)Lv1/e;", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lt1.b */
/* loaded from: classes18.dex */
public final class C45269b {
    @NotNull
    /* renamed from: b */
    public static final List<CustomAccessibilityAction> m142982b(@NotNull List<?> list, @NotNull Function1<? super UiLinkAction, Unit> onClick) {
        EgdsInlineLink egdsInlineLink;
        EgdsInlineLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        EgdsInlineLink.LinkAction linkAction2;
        UiLinkAction uiLinkAction2;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof CreditCardSpannableText.InlineContent) {
                if (((CreditCardSpannableText.InlineContent) obj).getEgdsInlineLink() != null) {
                    arrayList.add(obj);
                }
            } else if ((obj instanceof EgdsSpannableText.InlineContent) && ((EgdsSpannableText.InlineContent) obj).getEgdsInlineLink() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            CustomAccessibilityAction customAccessibilityActionM142983c = null;
            if (obj2 instanceof CreditCardSpannableText.InlineContent) {
                EgdsInlineLink egdsInlineLink2 = ((CreditCardSpannableText.InlineContent) obj2).getEgdsInlineLink();
                if (egdsInlineLink2 != null && (linkAction2 = egdsInlineLink2.getLinkAction()) != null && (uiLinkAction2 = linkAction2.getUiLinkAction()) != null) {
                    customAccessibilityActionM142983c = m142983c(uiLinkAction2, onClick);
                }
            } else if ((obj2 instanceof EgdsSpannableText.InlineContent) && (egdsInlineLink = ((EgdsSpannableText.InlineContent) obj2).getEgdsInlineLink()) != null && (linkAction = egdsInlineLink.getLinkAction()) != null && (uiLinkAction = linkAction.getUiLinkAction()) != null) {
                customAccessibilityActionM142983c = m142983c(uiLinkAction, onClick);
            }
            if (customAccessibilityActionM142983c != null) {
                arrayList2.add(customAccessibilityActionM142983c);
            }
        }
        return arrayList2;
    }

    /* renamed from: c */
    public static final CustomAccessibilityAction m142983c(final UiLinkAction uiLinkAction, final Function1<? super UiLinkAction, Unit> function1) {
        String accessibility = uiLinkAction.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        return new CustomAccessibilityAction(accessibility, new Function0() { // from class: lt1.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C45269b.m142984d(function1, uiLinkAction));
            }
        });
    }

    /* renamed from: d */
    public static final boolean m142984d(Function1 function1, UiLinkAction uiLinkAction) {
        function1.invoke(uiLinkAction);
        return true;
    }
}
