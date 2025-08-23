package vr1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import ge.EgdsInlineLink;
import ge.EgdsPlainText;
import ge.EgdsStylizedText;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uq4;
import md0.w20;
import org.jetbrains.annotations.NotNull;
import p307i2.C33520k;
import p724x1.AbstractC81410i;
import p724x1.C81400d;
import p724x1.C81425p0;
import p724x1.InterfaceC81412j;
import p724x1.SpanStyle;
import re.CommunicationCenterMessageDescriptionFragment;
import re.CommunicationCenterMessageFragment;
import re.IconFragment;

/* compiled from: MessageFragmentExtension.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u0004\u0018\u00010\u0001*\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a9\u0010\u0016\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00100\u000f2\u001e\u0010\u0014\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u001b\u001a\u00020\u0013*\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a;\u0010\u001f\u001a\u00020\u0013*\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001d2\u001e\u0010\u0014\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lre/dh;", "Lge/c9;", "h", "(Lre/dh;)Lge/c9;", "Lre/zg;", "j", "(Lre/dh;)Lre/zg;", "", "i", "(Lre/dh;)Z", "g", "(Lre/zg;)Lge/c9;", "", PhoneLaunchActivity.TAG, "(Lre/dh;)Ljava/lang/String;", "", "Lre/zg$a;", "Lkotlin/Function3;", "Lke/l;", "", "onLinkClick", "Lx1/d;", "e", "(Ljava/util/List;Lkotlin/jvm/functions/Function3;)Lx1/d;", "Lx1/d$a;", "Lge/p6;", "egdsPlainText", "d", "(Lx1/d$a;Lge/p6;)V", "Lge/y4;", "egdsInlineLink", "b", "(Lx1/d$a;Lge/y4;Lkotlin/jvm/functions/Function3;)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vr1.f */
/* loaded from: classes18.dex */
public final class C78269f {
    /* renamed from: b */
    public static final void m245858b(C81400d.a aVar, EgdsInlineLink egdsInlineLink, final Function3<? super String, ? super Boolean, ? super ClientSideAnalytics, Unit> function3) {
        final String value = egdsInlineLink.getLinkAction().getUiLinkAction().getResource().getUri().getValue();
        final boolean z14 = egdsInlineLink.getLinkAction().getUiLinkAction().getTarget() == uq4.f202406g;
        final ClientSideAnalytics clientSideAnalytics = egdsInlineLink.getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics();
        int iM257454m = aVar.m257454m(new AbstractC81410i.b(value, new C81425p0(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, C33520k.INSTANCE.m99541d(), null, null, null, 61439, null), null, null, null, 14, null), new InterfaceC81412j() { // from class: vr1.e
            @Override // p724x1.InterfaceC81412j
            /* renamed from: a */
            public final void mo245856a(AbstractC81410i abstractC81410i) {
                C78269f.m245859c(function3, value, z14, clientSideAnalytics, abstractC81410i);
            }
        }));
        try {
            aVar.m257448g(value);
            Unit unit = Unit.f159932a;
        } finally {
            aVar.m257453l(iM257454m);
        }
    }

    /* renamed from: c */
    public static final void m245859c(Function3 function3, String str, boolean z14, ClientSideAnalytics clientSideAnalytics, AbstractC81410i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function3.invoke(str, Boolean.valueOf(z14), clientSideAnalytics);
    }

    /* renamed from: d */
    public static final void m245860d(C81400d.a aVar, EgdsPlainText egdsPlainText) {
        aVar.m257448g(egdsPlainText.getText());
    }

    @NotNull
    /* renamed from: e */
    public static final C81400d m245861e(@NotNull List<CommunicationCenterMessageDescriptionFragment.TextList> list, @NotNull Function3<? super String, ? super Boolean, ? super ClientSideAnalytics, Unit> onLinkClick) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        C81400d.a aVar = new C81400d.a(0, 1, null);
        for (CommunicationCenterMessageDescriptionFragment.TextList textList : list) {
            if (textList.getEgdsPlainText() != null) {
                m245860d(aVar, textList.getEgdsPlainText());
            } else if (textList.getEgdsInlineLink() != null) {
                m245858b(aVar, textList.getEgdsInlineLink(), onLinkClick);
            }
        }
        return aVar.m257458q();
    }

    /* renamed from: f */
    public static final String m245862f(@NotNull CommunicationCenterMessageFragment communicationCenterMessageFragment) {
        IconFragment iconFragment;
        Intrinsics.checkNotNullParameter(communicationCenterMessageFragment, "<this>");
        CommunicationCenterMessageFragment.Icon icon = communicationCenterMessageFragment.getIcon();
        if (icon == null || (iconFragment = icon.getIconFragment()) == null) {
            return null;
        }
        return iconFragment.getToken();
    }

    /* renamed from: g */
    public static final EgdsStylizedText m245863g(@NotNull CommunicationCenterMessageDescriptionFragment communicationCenterMessageDescriptionFragment) {
        Intrinsics.checkNotNullParameter(communicationCenterMessageDescriptionFragment, "<this>");
        CommunicationCenterMessageDescriptionFragment.Title title = communicationCenterMessageDescriptionFragment.getTitle();
        if (title != null) {
            return title.getEgdsStylizedText();
        }
        return null;
    }

    /* renamed from: h */
    public static final EgdsStylizedText m245864h(@NotNull CommunicationCenterMessageFragment communicationCenterMessageFragment) {
        Intrinsics.checkNotNullParameter(communicationCenterMessageFragment, "<this>");
        CommunicationCenterMessageFragment.Title title = communicationCenterMessageFragment.getTitle();
        if (title != null) {
            return title.getEgdsStylizedText();
        }
        return null;
    }

    /* renamed from: i */
    public static final boolean m245865i(@NotNull CommunicationCenterMessageFragment communicationCenterMessageFragment) {
        Intrinsics.checkNotNullParameter(communicationCenterMessageFragment, "<this>");
        return communicationCenterMessageFragment.getAlignment() == w20.f205205i;
    }

    /* renamed from: j */
    public static final CommunicationCenterMessageDescriptionFragment m245866j(@NotNull CommunicationCenterMessageFragment communicationCenterMessageFragment) {
        Intrinsics.checkNotNullParameter(communicationCenterMessageFragment, "<this>");
        CommunicationCenterMessageFragment.Description description = communicationCenterMessageFragment.getDescription();
        if (description != null) {
            return description.getCommunicationCenterMessageDescriptionFragment();
        }
        return null;
    }
}
