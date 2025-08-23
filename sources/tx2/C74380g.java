package tx2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import ix2.AbstractC35734q;
import ix2.ClientSideAttributes;
import ix2.EnumC35725h;
import ix2.EnumC35727j;
import ix2.InterfaceC35721d;
import ix2.InterfaceC35731n;
import java.util.Map;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m01.FormLinkSelected;
import md0.ConversationContextInput;
import org.jetbrains.annotations.NotNull;
import re.VacAnalyticsFragment;
import t01.Event;
import t01.Experience;
import t01.Form;
import t01.FormPresented;
import tz2.InterfaceC74590v;

/* compiled from: CommunicationCentreTracking.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJA\u0010\"\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010!\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\"\u0010#J#\u0010(\u001a\u00020\n2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010,R\u0016\u0010.\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010,R\u0014\u0010/\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010,¨\u00060"}, m122960d2 = {"Ltx2/g;", "Lix2/n;", "Ltz2/v;", "srcProvider", "<init>", "(Ltz2/v;)V", "Lcom/eg/clickstream/Event;", "event", "", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "", "track", "(Lcom/eg/clickstream/Event;Ljava/lang/String;)V", "Lix2/j;", "srcLocation", "pageNameDetailed", "h", "(Lix2/j;Ljava/lang/String;)V", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "i", "(Ljava/lang/String;)V", "Lmd0/x40;", "conversationContextInput", PhoneLaunchActivity.TAG, "(Lmd0/x40;)V", "e", "()Lmd0/x40;", "Lre/pf0;", "vacAnalyticFragment", "Lix2/b;", "clientSideAttributes", "Lix2/d;", "eventMapper", "pageName", "g", "(Lre/pf0;Lix2/b;Lix2/d;Ltz2/v;Ljava/lang/String;)V", "", "Lix2/h;", "Lix2/q;", "serverPayloadMap", "j", "(Ljava/util/Map;)V", "d", "Ltz2/v;", "Ljava/lang/String;", "serverPayloadCommonPageView", "serverPayloadCommonInteraction", "pageNameHome", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tx2.g */
/* loaded from: classes2.dex */
public final class C74380g implements InterfaceC35731n {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v srcProvider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public String serverPayloadCommonPageView;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public String serverPayloadCommonInteraction;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String pageNameHome;

    /* compiled from: CommunicationCentreTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tx2.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f300452a;

        static {
            int[] iArr = new int[EnumC35727j.values().length];
            try {
                iArr[EnumC35727j.f136782d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC35727j.f136783e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC35727j.f136784f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC35727j.f136785g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC35727j.f136787i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC35727j.f136788j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f300452a = iArr;
        }
    }

    public C74380g(@NotNull InterfaceC74590v srcProvider) {
        Intrinsics.checkNotNullParameter(srcProvider, "srcProvider");
        this.srcProvider = srcProvider;
        this.serverPayloadCommonPageView = "";
        this.serverPayloadCommonInteraction = "";
        this.pageNameHome = "communicationCentre.home";
    }

    @Override // ix2.InterfaceC35731n
    /* renamed from: e */
    public ConversationContextInput getConversationContextInput() {
        return null;
    }

    @Override // ix2.InterfaceC35731n
    /* renamed from: h */
    public void mo98846h(@NotNull EnumC35727j srcLocation, @NotNull String pageNameDetailed) {
        Intrinsics.checkNotNullParameter(srcLocation, "srcLocation");
        Intrinsics.checkNotNullParameter(pageNameDetailed, "pageNameDetailed");
        switch (a.f300452a[srcLocation.ordinal()]) {
            case 1:
                Event event = new Event(null, null, null, null, null, 31, null);
                Experience experience = new Experience(this.pageNameHome, null, 2, null);
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                track(new FormPresented(event, experience, new Form("communicationCentre", string), null, 8, null), this.serverPayloadCommonPageView);
                break;
            case 2:
                track(new FormLinkSelected(new m01.Event(null, null, null, null, "communicationCentre.home.close", 15, null), new m01.Experience(this.pageNameHome, "communicationCentre Home Page Closed"), null, null, 12, null), this.serverPayloadCommonInteraction);
                break;
            case 3:
                track(new FormLinkSelected(new m01.Event(null, null, null, null, "communicationCentre.home.input", 15, null), new m01.Experience(this.pageNameHome, "communicationCentre Input Tapped"), null, null, 12, null), this.serverPayloadCommonInteraction);
                break;
            case 4:
                track(new FormLinkSelected(new m01.Event(null, null, null, null, "communicationCentre.home.input.send", 15, null), new m01.Experience(this.pageNameHome, "Text Input Sent"), null, null, 12, null), this.serverPayloadCommonInteraction);
                break;
            case 5:
                Event event2 = new Event(null, null, null, null, "communicationCentre.error.pageLoad", 15, null);
                Experience experience2 = new Experience("communicationCentre.error", "Error Screen Shown");
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                track(new FormPresented(event2, experience2, new Form("communicationCentre", string2), null, 8, null), this.serverPayloadCommonPageView);
                break;
            case 6:
                track(new FormLinkSelected(new m01.Event(null, null, null, null, "communicationCentre.error.close", 15, null), new m01.Experience("communicationCentre.error", "Error Screen Closed"), null, null, 12, null), this.serverPayloadCommonInteraction);
                break;
        }
    }

    @Override // ix2.InterfaceC35731n
    /* renamed from: j */
    public void mo98848j(@NotNull Map<EnumC35725h, ? extends AbstractC35734q> serverPayloadMap) {
        Intrinsics.checkNotNullParameter(serverPayloadMap, "serverPayloadMap");
    }

    @Override // tz2.InterfaceC74590v
    public void track(@NotNull com.p063eg.clickstream.Event event, String serverPayload) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.srcProvider.track(event, serverPayload);
    }

    @Override // tz2.InterfaceC74590v
    @Deprecated
    public void trackEvent(@NotNull com.p063eg.clickstream.schema_v5.Event event, String str, String str2) {
        InterfaceC35731n.a.m106910e(this, event, str, str2);
    }

    @Override // tz2.InterfaceC74590v
    public void trackEvent(@NotNull String str, String str2, String str3, @NotNull Map<String, String> map) {
        InterfaceC35731n.a.m106911f(this, str, str2, str3, map);
    }

    @Override // ix2.InterfaceC35731n
    /* renamed from: f */
    public void mo98844f(ConversationContextInput conversationContextInput) {
    }

    @Override // ix2.InterfaceC35731n
    /* renamed from: i */
    public void mo98847i(String conversationId) {
    }

    @Override // ix2.InterfaceC35731n
    /* renamed from: g */
    public void mo98845g(VacAnalyticsFragment vacAnalyticFragment, ClientSideAttributes clientSideAttributes, InterfaceC35721d eventMapper, InterfaceC74590v srcProvider, String pageName) {
    }
}
