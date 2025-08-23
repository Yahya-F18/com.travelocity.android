package z12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsInlineLink;
import ge.EgdsPlainText;
import java.util.ArrayList;
import java.util.List;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p825zx.PopUpMessage;
import p825zx.ProductTextInfoSection;
import re.EgdsStylizedTextFragment;
import y12.AbstractC84659x0;
import y12.Action;
import y12.Icon;
import y12.TooltipConfig;

/* compiled from: TooltipMapper.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lzx/j;", "Ly12/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lzx/j;)Ly12/w0;", "", "Lzx/e$b;", "Ly12/x0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "Lke/s3;", "Ly12/b;", "b", "(Lke/s3;)Ly12/b;", "Lzx/j$a;", "Ly12/a0;", "d", "(Lzx/j$a;)Ly12/a0;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z12.s */
/* loaded from: classes19.dex */
public final class C86522s {
    /* renamed from: a */
    public static final List<AbstractC84659x0> m271530a(List<PopUpMessage.Content> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (PopUpMessage.Content content : list) {
                EgdsPlainText egdsPlainText = content.getEgdsPlainText();
                if (egdsPlainText != null) {
                    arrayList.add(new AbstractC84659x0.PlainText(egdsPlainText.getText()));
                }
                EgdsInlineLink egdsInlineLink = content.getEgdsInlineLink();
                if (egdsInlineLink != null) {
                    arrayList.add(new AbstractC84659x0.InlineLink(egdsInlineLink.getText(), C86512i.m271484c(egdsInlineLink.getLinkTextSize()), egdsInlineLink.getLinkAction().getUiLinkAction().getResource().getUri().getValue(), egdsInlineLink.getDisabled(), m271531b(egdsInlineLink.getLinkAction().getUiLinkAction())));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final Action m271531b(UiLinkAction uiLinkAction) {
        return new Action(uiLinkAction.getResource().getUri().getValue(), uiLinkAction.getTarget(), C86505b.m271455a(uiLinkAction.getAnalytics().getClientSideAnalytics()));
    }

    @NotNull
    /* renamed from: c */
    public static final TooltipConfig m271532c(ProductTextInfoSection productTextInfoSection) {
        ProductTextInfoSection.Message message;
        PopUpMessage popUpMessage;
        List<PopUpMessage.Content> listM279226b;
        ProductTextInfoSection.Message message2;
        PopUpMessage popUpMessage2;
        ProductTextInfoSection.Icon icon;
        ProductTextInfoSection.Title title;
        List<AbstractC84659x0> listM271530a = null;
        String accessibilityText = productTextInfoSection != null ? productTextInfoSection.getAccessibilityText() : null;
        EgdsStylizedTextFragment egdsStylizedTextFragment = (productTextInfoSection == null || (title = productTextInfoSection.getTitle()) == null) ? null : title.getEgdsStylizedTextFragment();
        Icon iconM271533d = (productTextInfoSection == null || (icon = productTextInfoSection.getIcon()) == null) ? null : m271533d(icon);
        String title2 = (productTextInfoSection == null || (message2 = productTextInfoSection.getMessage()) == null || (popUpMessage2 = message2.getPopUpMessage()) == null) ? null : popUpMessage2.getTitle();
        if (productTextInfoSection != null && (message = productTextInfoSection.getMessage()) != null && (popUpMessage = message.getPopUpMessage()) != null && (listM279226b = popUpMessage.m279226b()) != null) {
            listM271530a = m271530a(listM279226b);
        }
        return new TooltipConfig(iconM271533d, new y12.PopUpMessage(title2, listM271530a, null, 4, null), egdsStylizedTextFragment, accessibilityText, null, 16, null);
    }

    /* renamed from: d */
    public static final Icon m271533d(ProductTextInfoSection.Icon icon) {
        com.bex.graphqlmodels.egds.fragment.Icon icon2;
        if (icon == null || (icon2 = icon.getIcon()) == null || StringsKt.m130339n0(icon2.getToken())) {
            return null;
        }
        return new Icon(icon2.getId(), icon2.getDescription(), icon2.getSize(), null, null, null, icon2.getToken(), false, 56, null);
    }
}
