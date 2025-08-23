package y92;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import ge.EgdsPlainText;
import ge.EgdsStandardLink;
import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import l92.C43319j;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechResourceLinkActionFragment;
import p390ku.UpfunnelInsurtechLink;
import p390ku.UpfunnelInsurtechSpannableText;
import tc3.EGDSInlineLinkModel;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;

/* compiled from: InsurtechSpannableTextComponent.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aM\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0004\u0012\u00020\u00140\u00112\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017²\u0006\u0012\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lku/hc;", "insurtechSpannableText", "Landroidx/compose/ui/Modifier;", "modifier", "Ltc3/i;", "linkSize", "Lkotlin/Function1;", "", "", "onLinkClicked", "d", "(Lku/hc;Landroidx/compose/ui/Modifier;Ltc3/i;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Lku/hc$a;", "elements", "Ltz2/v;", "tracking", "Lkotlin/Pair;", "", "Ltc3/a;", "Ljava/util/StringJoiner;", "g", "(Ljava/util/List;Ltz2/v;Lkotlin/jvm/functions/Function1;)Lkotlin/Pair;", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y92.d */
/* loaded from: classes19.dex */
public final class C85120d {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m267624d(@org.jetbrains.annotations.NotNull final p390ku.UpfunnelInsurtechSpannableText r22, androidx.compose.p019ui.Modifier r23, tc3.EnumC72105i r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y92.C85120d.m267624d(ku.hc, androidx.compose.ui.Modifier, tc3.i, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final List<UpfunnelInsurtechSpannableText.Content> m267625e(InterfaceC53449i1<List<UpfunnelInsurtechSpannableText.Content>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: f */
    public static final Unit m267626f(UpfunnelInsurtechSpannableText upfunnelInsurtechSpannableText, Modifier modifier, EnumC72105i enumC72105i, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m267624d(upfunnelInsurtechSpannableText, modifier, enumC72105i, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Pair<List<EGDSInlineLinkModel>, StringJoiner> m267627g(List<UpfunnelInsurtechSpannableText.Content> list, final InterfaceC74590v interfaceC74590v, final Function1<? super String, Unit> function1) {
        UiLinkAction.Resource resource;
        Uri uri;
        EgdsStandardLink.LinkAction linkAction;
        UpfunnelInsurtechLink.Action action;
        InsurtechActionFragment insurtechActionFragment;
        InsurtechResourceLinkActionFragment insurtechResourceLinkActionFragment;
        InsurtechResourceLinkActionFragment.Link link;
        final UiLinkAction uiLinkAction;
        StringJoiner stringJoiner = new StringJoiner("");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (final UpfunnelInsurtechSpannableText.Content content : list) {
                if (content.getEgdsPlainText() != null) {
                    EgdsPlainText egdsPlainText = content.getEgdsPlainText();
                    stringJoiner.add(egdsPlainText != null ? egdsPlainText.getText() : null);
                } else if (content.getEgdsStandardLink() != null) {
                    EgdsStandardLink egdsStandardLink = content.getEgdsStandardLink();
                    String text = egdsStandardLink != null ? egdsStandardLink.getText() : null;
                    if (text == null) {
                        text = "";
                    }
                    UiLinkAction uiLinkAction2 = (egdsStandardLink == null || (linkAction = egdsStandardLink.getLinkAction()) == null) ? null : linkAction.getUiLinkAction();
                    if (uiLinkAction2 != null && (resource = uiLinkAction2.getResource()) != null && (uri = resource.getUri()) != null) {
                        value = uri.getValue();
                    }
                    stringJoiner.add("%@");
                    arrayList.add(new EGDSInlineLinkModel(text, new Function0() { // from class: y92.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C85120d.m267628h(value, content, interfaceC74590v, function1);
                        }
                    }));
                } else if (content.getUpfunnelInsurtechLink() != null) {
                    UpfunnelInsurtechLink upfunnelInsurtechLink = content.getUpfunnelInsurtechLink();
                    value = upfunnelInsurtechLink != null ? upfunnelInsurtechLink.getText() : null;
                    if (value == null) {
                        value = "";
                    }
                    if (upfunnelInsurtechLink != null && (action = upfunnelInsurtechLink.getAction()) != null && (insurtechActionFragment = action.getInsurtechActionFragment()) != null && (insurtechResourceLinkActionFragment = insurtechActionFragment.getInsurtechResourceLinkActionFragment()) != null && (link = insurtechResourceLinkActionFragment.getLink()) != null && (uiLinkAction = link.getUiLinkAction()) != null) {
                        final String value = uiLinkAction.getResource().getUri().getValue();
                        stringJoiner.add("%@");
                        arrayList.add(new EGDSInlineLinkModel(value, new Function0() { // from class: y92.c
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C85120d.m267629i(uiLinkAction, interfaceC74590v, function1, value);
                            }
                        }));
                    }
                }
            }
        }
        return new Pair<>(arrayList, stringJoiner);
    }

    /* renamed from: h */
    public static final Unit m267628h(String str, UpfunnelInsurtechSpannableText.Content content, InterfaceC74590v interfaceC74590v, Function1 function1) {
        EgdsStandardLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        if (str != null) {
            EgdsStandardLink egdsStandardLink = content.getEgdsStandardLink();
            if (egdsStandardLink != null && (linkAction = egdsStandardLink.getLinkAction()) != null && (uiLinkAction = linkAction.getUiLinkAction()) != null && (analytics = uiLinkAction.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
                C43319j.m136619c(clientSideAnalytics, interfaceC74590v, null, 2, null);
            }
            function1.invoke(str);
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m267629i(UiLinkAction uiLinkAction, InterfaceC74590v interfaceC74590v, Function1 function1, String str) {
        C43319j.m136619c(uiLinkAction.getAnalytics().getClientSideAnalytics(), interfaceC74590v, null, 2, null);
        function1.invoke(str);
        return Unit.f159932a;
    }
}
