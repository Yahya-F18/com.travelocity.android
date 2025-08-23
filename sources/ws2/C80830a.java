package ws2;

import bx0.ConnectionChatSelected;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cx0.ConnectionHubAcceptSelected;
import dx0.ConnectionHubConnectSelected;
import ex0.ConnectionHubConnectionSelected;
import fx0.ConnectionHubDenySelected;
import gx0.ConnectionHubPresented;
import hx0.ConnectionRemoveNoSelected;
import ix0.ConnectionRemoveSelected;
import jx0.ConnectionRemoveYesSelected;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p473od.AcceptConnectionAction;
import p473od.DeclineConnectionAction;
import p473od.SendRequestAction;
import p473od.SocialConnectionsHubSuccessResponse;
import pe1.Event;
import pe1.Experience;
import pe1.UserAccountViewPublicProfileSelected;
import q91.PublicProfileSaveSettingsSelected;
import r91.PublicProfileSettingsPresented;
import tz2.InterfaceC74590v;
import wb1.SelfPublicProfileConnectionsSelected;
import xb1.SelfPublicProfilePresented;

/* compiled from: DynamicConnectionEvents.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\t\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u001b\u0010\u0014\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0012\u001a\u001b\u0010\u0015\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0012\u001a\u001b\u0010\u0016\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0012\u001a\u001b\u0010\u0017\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0017\u0010\u0012\u001a\u001b\u0010\u0018\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0012\u001a\u001b\u0010\u0019\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u0012\u001a\u001b\u0010\u001a\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u0012\u001a\u001b\u0010\u001b\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u0012¨\u0006\u001c"}, m122960d2 = {"Ltz2/v;", "Lod/j1$e;", "socialConnection", "", "pageName", "", "g", "(Ltz2/v;Lod/j1$e;Ljava/lang/String;)V", "Lod/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Lod/a$a;Ljava/lang/String;)V", "Lod/d$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/v;Lod/d$a;Ljava/lang/String;)V", "Lod/k$a;", "e", "(Ltz2/v;Lod/k$a;Ljava/lang/String;)V", "m", "(Ltz2/v;Ljava/lang/String;)V", "A", "k", "y", "u", "s", "o", "q", "i", "w", "connections_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ws2.a */
/* loaded from: classes2.dex */
public final class C80830a {
    /* renamed from: A */
    public static final void m255750A(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC74590v.a.m234668b(interfaceC74590v, UserAccountViewPublicProfileSelected.INSTANCE.m187346a(Event.INSTANCE.m187342a().m187341a(), Experience.INSTANCE.m187344a(pageName).m187343a()).m187345a(), null, 2, null);
    }

    /* renamed from: B */
    public static /* synthetic */ void m255751B(InterfaceC74590v interfaceC74590v, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Connection Hub";
        }
        m255750A(interfaceC74590v, str);
    }

    /* renamed from: a */
    public static final void m255752a(@NotNull InterfaceC74590v interfaceC74590v, @NotNull AcceptConnectionAction.Analytic socialConnection, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(socialConnection, "socialConnection");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(ConnectionHubAcceptSelected.INSTANCE.m61191a(cx0.Event.INSTANCE.m61193a().m61192a(), cx0.Experience.INSTANCE.m61195a(pageName).m61194a()).m61190a(), socialConnection.getPayload());
    }

    /* renamed from: b */
    public static /* synthetic */ void m255753b(InterfaceC74590v interfaceC74590v, AcceptConnectionAction.Analytic analytic, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = "Connection Hub";
        }
        m255752a(interfaceC74590v, analytic, str);
    }

    /* renamed from: c */
    public static final void m255754c(@NotNull InterfaceC74590v interfaceC74590v, @NotNull DeclineConnectionAction.Analytic socialConnection, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(socialConnection, "socialConnection");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(ConnectionHubDenySelected.INSTANCE.m84840a(fx0.Event.INSTANCE.m84842a().m84841a(), fx0.Experience.INSTANCE.m84844a(pageName).m84843a()).m84839a(), socialConnection.getPayload());
    }

    /* renamed from: d */
    public static /* synthetic */ void m255755d(InterfaceC74590v interfaceC74590v, DeclineConnectionAction.Analytic analytic, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = "Connection Hub";
        }
        m255754c(interfaceC74590v, analytic, str);
    }

    /* renamed from: e */
    public static final void m255756e(@NotNull InterfaceC74590v interfaceC74590v, @NotNull SendRequestAction.Analytic socialConnection, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(socialConnection, "socialConnection");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(ConnectionHubConnectSelected.INSTANCE.m69418a(dx0.Event.INSTANCE.m69420a().m69419a(), dx0.Experience.INSTANCE.m69422a(pageName).m69421a()).m69417a(), socialConnection.getPayload());
    }

    /* renamed from: f */
    public static /* synthetic */ void m255757f(InterfaceC74590v interfaceC74590v, SendRequestAction.Analytic analytic, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = "Connection Hub";
        }
        m255756e(interfaceC74590v, analytic, str);
    }

    /* renamed from: g */
    public static final void m255758g(@NotNull InterfaceC74590v interfaceC74590v, @NotNull SocialConnectionsHubSuccessResponse.ImpressionAnalytic socialConnection, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(socialConnection, "socialConnection");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC74590v.track(ConnectionHubPresented.INSTANCE.m92418a(gx0.Event.INSTANCE.m92420a().m92419a(), gx0.Experience.INSTANCE.m92422a(pageName).m92421a()).m92417a(), socialConnection.getPayload());
    }

    /* renamed from: h */
    public static /* synthetic */ void m255759h(InterfaceC74590v interfaceC74590v, SocialConnectionsHubSuccessResponse.ImpressionAnalytic impressionAnalytic, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = "Connection Hub";
        }
        m255758g(interfaceC74590v, impressionAnalytic, str);
    }

    /* renamed from: i */
    public static final void m255760i(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC74590v.a.m234668b(interfaceC74590v, ConnectionChatSelected.INSTANCE.m30418a(bx0.Event.INSTANCE.m30420a().m30419a(), bx0.Experience.INSTANCE.m30422a(pageName).m30421a()).m30417a(), null, 2, null);
    }

    /* renamed from: j */
    public static /* synthetic */ void m255761j(InterfaceC74590v interfaceC74590v, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Connection Hub";
        }
        m255760i(interfaceC74590v, str);
    }

    /* renamed from: k */
    public static final void m255762k(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC74590v.a.m234668b(interfaceC74590v, ConnectionHubConnectionSelected.INSTANCE.m76698a(ex0.Event.INSTANCE.m76700a().m76699a(), ex0.Experience.INSTANCE.m76702a(pageName).m76701a()).m76697a(), null, 2, null);
    }

    /* renamed from: l */
    public static /* synthetic */ void m255763l(InterfaceC74590v interfaceC74590v, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Connection Hub";
        }
        m255762k(interfaceC74590v, str);
    }

    /* renamed from: m */
    public static final void m255764m(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC74590v.a.m234668b(interfaceC74590v, SelfPublicProfileConnectionsSelected.INSTANCE.m249409a(wb1.Event.INSTANCE.m249405a().m249404a(), wb1.Experience.INSTANCE.m249407a(pageName).m249406a()).m249408a(), null, 2, null);
    }

    /* renamed from: n */
    public static /* synthetic */ void m255765n(InterfaceC74590v interfaceC74590v, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Connection Hub";
        }
        m255764m(interfaceC74590v, str);
    }

    /* renamed from: o */
    public static final void m255766o(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC74590v.a.m234668b(interfaceC74590v, ConnectionRemoveNoSelected.INSTANCE.m98551a(hx0.Event.INSTANCE.m98553a().m98552a(), hx0.Experience.INSTANCE.m98555a(pageName).m98554a()).m98550a(), null, 2, null);
    }

    /* renamed from: p */
    public static /* synthetic */ void m255767p(InterfaceC74590v interfaceC74590v, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Connection Hub";
        }
        m255766o(interfaceC74590v, str);
    }

    /* renamed from: q */
    public static final void m255768q(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC74590v.a.m234668b(interfaceC74590v, ConnectionRemoveSelected.INSTANCE.m106854a(ix0.Event.INSTANCE.m106856a().m106855a(), ix0.Experience.INSTANCE.m106858a(pageName).m106857a()).m106853a(), null, 2, null);
    }

    /* renamed from: r */
    public static /* synthetic */ void m255769r(InterfaceC74590v interfaceC74590v, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Connection Hub";
        }
        m255768q(interfaceC74590v, str);
    }

    /* renamed from: s */
    public static final void m255770s(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC74590v.a.m234668b(interfaceC74590v, ConnectionRemoveYesSelected.INSTANCE.m114897a(jx0.Event.INSTANCE.m114899a().m114898a(), jx0.Experience.INSTANCE.m114901a(pageName).m114900a()).m114896a(), null, 2, null);
    }

    /* renamed from: t */
    public static /* synthetic */ void m255771t(InterfaceC74590v interfaceC74590v, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Connection Hub";
        }
        m255770s(interfaceC74590v, str);
    }

    /* renamed from: u */
    public static final void m255772u(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC74590v.a.m234668b(interfaceC74590v, PublicProfileSaveSettingsSelected.INSTANCE.m193540a(q91.Event.INSTANCE.m193536a().m193535a(), q91.Experience.INSTANCE.m193538a(pageName).m193537a()).m193539a(), null, 2, null);
    }

    /* renamed from: v */
    public static /* synthetic */ void m255773v(InterfaceC74590v interfaceC74590v, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Connection Hub";
        }
        m255772u(interfaceC74590v, str);
    }

    /* renamed from: w */
    public static final void m255774w(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC74590v.a.m234668b(interfaceC74590v, PublicProfileSettingsPresented.INSTANCE.m198704a(r91.Event.INSTANCE.m198700a().m198699a(), r91.Experience.INSTANCE.m198702a(pageName).m198701a()).m198703a(), null, 2, null);
    }

    /* renamed from: x */
    public static /* synthetic */ void m255775x(InterfaceC74590v interfaceC74590v, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Connection Hub";
        }
        m255774w(interfaceC74590v, str);
    }

    /* renamed from: y */
    public static final void m255776y(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC74590v.a.m234668b(interfaceC74590v, SelfPublicProfilePresented.INSTANCE.m260378a(xb1.Event.INSTANCE.m260374a().m260373a(), xb1.Experience.INSTANCE.m260376a(pageName).m260375a()).m260377a(), null, 2, null);
    }

    /* renamed from: z */
    public static /* synthetic */ void m255777z(InterfaceC74590v interfaceC74590v, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Connection Hub";
        }
        m255776y(interfaceC74590v, str);
    }
}
