package kx2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lx2.EnumC45588a;
import lx2.EnumC45590c;
import m01.FormLinkSelected;
import md0.ConversationContextInput;
import org.jetbrains.annotations.NotNull;
import re.VacAnalyticsFragment;
import t01.Event;
import t01.Experience;
import t01.Form;
import t01.FormPresented;
import tz2.InterfaceC74590v;

/* compiled from: ChatGPTTracking.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJA\u0010&\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010%\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020(¢\u0006\u0004\b)\u0010*R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010-R\u0016\u0010/\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010-R\u0014\u00100\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010-R\u0014\u00101\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010-¨\u00062"}, m122960d2 = {"Lkx2/a;", "Lix2/n;", "", "Lix2/h;", "Lix2/q;", "serverPayloadMap", "", "j", "(Ljava/util/Map;)V", "Lcom/eg/clickstream/Event;", "event", "", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "track", "(Lcom/eg/clickstream/Event;Ljava/lang/String;)V", "Lix2/j;", "srcLocation", "pageNameDetailed", "h", "(Lix2/j;Ljava/lang/String;)V", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "i", "(Ljava/lang/String;)V", "Lmd0/x40;", "conversationContextInput", PhoneLaunchActivity.TAG, "(Lmd0/x40;)V", "e", "()Lmd0/x40;", "Lre/pf0;", "vacAnalyticFragment", "Lix2/b;", "clientSideAttributes", "Lix2/d;", "eventMapper", "Ltz2/v;", "srcProvider", "pageName", "g", "(Lre/pf0;Lix2/b;Lix2/d;Ltz2/v;Ljava/lang/String;)V", "Llx2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Llx2/a;)V", "d", "Ltz2/v;", "Ljava/lang/String;", "serverPayloadCommonPageView", "serverPayloadCommonInteraction", "pageNameHome", "pageNameTripCreated", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kx2.a */
/* loaded from: classes2.dex */
public final class C42344a implements InterfaceC35731n {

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

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final String pageNameTripCreated;

    /* compiled from: ChatGPTTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kx2.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f168026a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f168027b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f168028c;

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
                iArr[EnumC35727j.f136786h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC35727j.f136787i.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC35727j.f136788j.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC35727j.f136789k.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC35727j.f136790l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC35727j.f136791m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC35727j.f136792n.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f168026a = iArr;
            int[] iArr2 = new int[EnumC45588a.values().length];
            try {
                iArr2[EnumC45588a.f183084d.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[EnumC45588a.f183085e.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[EnumC45588a.f183086f.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[EnumC45588a.f183087g.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[EnumC45588a.f183088h.ordinal()] = 5;
            } catch (NoSuchFieldError unused16) {
            }
            f168027b = iArr2;
            int[] iArr3 = new int[EnumC45590c.values().length];
            try {
                iArr3[EnumC45590c.f183093d.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[EnumC45590c.f183094e.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[EnumC45590c.f183095f.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[EnumC45590c.f183096g.ordinal()] = 4;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[EnumC45590c.f183097h.ordinal()] = 5;
            } catch (NoSuchFieldError unused21) {
            }
            f168028c = iArr3;
        }
    }

    /* renamed from: a */
    public final void m133424a(@NotNull EnumC45588a srcLocation) {
        Intrinsics.checkNotNullParameter(srcLocation, "srcLocation");
        int i14 = a.f168027b[srcLocation.ordinal()];
        if (i14 == 1) {
            Event event = new Event(null, null, null, null, "chatGPT.tripCreated.pageLoad", 15, null);
            Experience experience = new Experience(this.pageNameTripCreated, "Trip Created Modal Shown");
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            track(new FormPresented(event, experience, new Form("chatGPT", string), null, 8, null), this.serverPayloadCommonPageView);
            return;
        }
        if (i14 == 2) {
            track(new FormLinkSelected(new m01.Event(null, null, null, null, "chatGPT.tripCreated.continueChat", 15, null), new m01.Experience(this.pageNameTripCreated, "Continue Conversation Tapped"), null, null, 12, null), this.serverPayloadCommonInteraction);
            return;
        }
        if (i14 == 3) {
            track(new FormLinkSelected(new m01.Event(null, null, null, null, "chatGPT.tripCreated.endChat", 15, null), new m01.Experience(this.pageNameTripCreated, "End Conversation Tapped"), null, null, 12, null), this.serverPayloadCommonInteraction);
        } else if (i14 == 4) {
            track(new FormLinkSelected(new m01.Event(null, null, null, null, "chatGPT.tripCreated.deeplink", 15, null), new m01.Experience(this.pageNameTripCreated, "Trip Board deeplink tapped"), null, null, 12, null), this.serverPayloadCommonInteraction);
        } else {
            if (i14 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            track(new FormLinkSelected(new m01.Event(null, null, null, null, "chatGPT.home.noTrip", 15, null), new m01.Experience(this.pageNameHome, "ChatGPT Home Trip not created"), null, null, 12, null), this.serverPayloadCommonInteraction);
        }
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
        switch (a.f168026a[srcLocation.ordinal()]) {
            case 1:
                Event event = new Event(null, null, null, null, null, 31, null);
                Experience experience = new Experience(this.pageNameHome, null, 2, null);
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                track(new FormPresented(event, experience, new Form("chatGPT", string), null, 8, null), this.serverPayloadCommonPageView);
                return;
            case 2:
                track(new FormLinkSelected(new m01.Event(null, null, null, null, "chatGPT.home.close", 15, null), new m01.Experience(this.pageNameHome, "ChatGPT Home Page Closed"), null, null, 12, null), this.serverPayloadCommonInteraction);
                return;
            case 3:
                track(new FormLinkSelected(new m01.Event(null, null, null, null, "chatGPT.home.input", 15, null), new m01.Experience(this.pageNameHome, "ChatGPT Input Tapped"), null, null, 12, null), this.serverPayloadCommonInteraction);
                return;
            case 4:
                track(new FormLinkSelected(new m01.Event(null, null, null, null, "chatGPT.home.input.send", 15, null), new m01.Experience(this.pageNameHome, "Text Input Sent"), null, null, 12, null), this.serverPayloadCommonInteraction);
                return;
            case 5:
                track(new FormLinkSelected(new m01.Event(null, null, null, null, "chatGPT.home.message.reportProblem", 15, null), new m01.Experience(this.pageNameHome, "Report a Problem Tapped"), null, null, 12, null), this.serverPayloadCommonInteraction);
                return;
            case 6:
                Event event2 = new Event(null, null, null, null, "chatGPT.error.pageLoad", 15, null);
                Experience experience2 = new Experience("chatGPT.error", "Error Screen Shown");
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                track(new FormPresented(event2, experience2, new Form("chatGPT", string2), null, 8, null), this.serverPayloadCommonPageView);
                return;
            case 7:
                track(new FormLinkSelected(new m01.Event(null, null, null, null, "chatGPT.error.close", 15, null), new m01.Experience("chatGPT.error", "Error Screen Closed"), null, null, 12, null), this.serverPayloadCommonInteraction);
                return;
            case 8:
                track(new FormLinkSelected(new m01.Event(null, null, null, null, "chatGPT.home.entryPrompt", 15, null), new m01.Experience("chatGPT.home", pageNameDetailed), null, null, 12, null), this.serverPayloadCommonInteraction);
                return;
            case 9:
                track(new FormLinkSelected(new m01.Event(null, null, null, null, "chatGPT.home.coachmark.cancel", 15, null), new m01.Experience("chatGPT.home", "ChatGPT Home Trip coach mark cancelled"), null, null, 12, null), this.serverPayloadCommonInteraction);
                return;
            case 10:
                track(new FormLinkSelected(new m01.Event(null, null, null, null, "chatGPT.home.trip", 15, null), new m01.Experience("chatGPT.home", "ChatGPT Home Trip Button Tapped"), null, null, 12, null), this.serverPayloadCommonInteraction);
                return;
            case 11:
                track(new FormLinkSelected(new m01.Event(null, null, null, null, "chatGPT.home.noTrip", 15, null), new m01.Experience("chatGPT.home", "ChatGPT Home Trip not created"), null, null, 12, null), this.serverPayloadCommonInteraction);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // ix2.InterfaceC35731n
    /* renamed from: j */
    public void mo98848j(@NotNull Map<EnumC35725h, ? extends AbstractC35734q> serverPayloadMap) {
        String string;
        Object payload;
        String string2;
        Object payload2;
        Intrinsics.checkNotNullParameter(serverPayloadMap, "serverPayloadMap");
        AbstractC35734q abstractC35734q = serverPayloadMap.get(EnumC35725h.f136777f);
        String str = "";
        if (abstractC35734q == null || (payload2 = abstractC35734q.getPayload()) == null || (string = payload2.toString()) == null) {
            string = "";
        }
        this.serverPayloadCommonPageView = string;
        AbstractC35734q abstractC35734q2 = serverPayloadMap.get(EnumC35725h.f136775d);
        if (abstractC35734q2 != null && (payload = abstractC35734q2.getPayload()) != null && (string2 = payload.toString()) != null) {
            str = string2;
        }
        this.serverPayloadCommonInteraction = str;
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
