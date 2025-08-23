package hy2;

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
import kotlin.text.StringsKt;
import m01.FormLinkSelected;
import md0.ConversationContextInput;
import org.jetbrains.annotations.NotNull;
import re.VacAnalyticsFragment;
import t01.Event;
import t01.Experience;
import t01.Form;
import t01.FormPresented;
import tz2.InterfaceC74590v;

/* compiled from: RomieTracking.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 JA\u0010(\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010'\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b(\u0010)J5\u00100\u001a\u00020\n2\u0006\u0010+\u001a\u00020*2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010.\u001a\u00020-2\b\b\u0002\u0010/\u001a\u00020-¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\n¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00106R\u0016\u00108\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00106R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u00106R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00109¨\u0006:"}, m122960d2 = {"Lhy2/v2;", "Lix2/n;", "Ltz2/v;", "srcProvider", "<init>", "(Ltz2/v;)V", "Lcom/eg/clickstream/Event;", "event", "", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "", "track", "(Lcom/eg/clickstream/Event;Ljava/lang/String;)V", "", "Lix2/h;", "Lix2/q;", "serverPayloadMap", "j", "(Ljava/util/Map;)V", "Lix2/j;", "srcLocation", "pageNameDetailed", "h", "(Lix2/j;Ljava/lang/String;)V", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "i", "(Ljava/lang/String;)V", "Lmd0/x40;", "conversationContextInput", PhoneLaunchActivity.TAG, "(Lmd0/x40;)V", "e", "()Lmd0/x40;", "Lre/pf0;", "vacAnalyticFragment", "Lix2/b;", "clientSideAttributes", "Lix2/d;", "eventMapper", "pageName", "g", "(Lre/pf0;Lix2/b;Lix2/d;Ltz2/v;Ljava/lang/String;)V", "Lhy2/q2;", "location", "feedbackInput", "", "isPositiveFeedback", "isAiAgent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lhy2/q2;Ljava/lang/String;ZZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "d", "Ltz2/v;", "Ljava/lang/String;", "serverPayloadCommonPageView", "serverPayloadCommonInteraction", "Lmd0/x40;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hy2.v2 */
/* loaded from: classes2.dex */
public final class C33375v2 implements InterfaceC35731n {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v srcProvider;

    /* renamed from: e, reason: from kotlin metadata */
    public String serverPayloadCommonPageView;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public String serverPayloadCommonInteraction;

    /* renamed from: g, reason: from kotlin metadata */
    public String conversationId;

    /* renamed from: h, reason: from kotlin metadata */
    public ConversationContextInput conversationContextInput;

    /* compiled from: RomieTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.v2$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f125850a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f125851b;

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
            f125850a = iArr;
            int[] iArr2 = new int[EnumC33355q2.values().length];
            try {
                iArr2[EnumC33355q2.f125704d.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC33355q2.f125705e.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC33355q2.f125706f.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC33355q2.f125707g.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC33355q2.f125708h.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC33355q2.f125709i.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            f125851b = iArr2;
        }
    }

    public C33375v2(@NotNull InterfaceC74590v srcProvider) {
        Intrinsics.checkNotNullParameter(srcProvider, "srcProvider");
        this.srcProvider = srcProvider;
        this.serverPayloadCommonInteraction = "";
    }

    /* renamed from: b */
    public static /* synthetic */ void m98840b(C33375v2 c33375v2, EnumC33355q2 enumC33355q2, String str, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        if ((i14 & 8) != 0) {
            z15 = false;
        }
        c33375v2.m98841a(enumC33355q2, str, z14, z15);
    }

    /* renamed from: a */
    public final void m98841a(@NotNull EnumC33355q2 location, String feedbackInput, boolean isPositiveFeedback, boolean isAiAgent) {
        Intrinsics.checkNotNullParameter(location, "location");
        String str = isAiAgent ? "aiagent" : "romie";
        String str2 = isPositiveFeedback ? "yes" : "no";
        String str3 = isPositiveFeedback ? "Survey Feedback Helpful clicked without comment" : "Survey Feedback Not Helpful clicked without comment";
        switch (a.f125851b[location.ordinal()]) {
            case 1:
                Event event = new Event(null, str, null, null, str + ".surveyFeedback.shown", 13, null);
                Experience experience = new Experience(str + ".surveyFeedback", "Survey Feedback Card Shown");
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                track(new FormPresented(event, experience, new Form(str, string), null, 8, null), this.serverPayloadCommonPageView);
                return;
            case 2:
                track(new FormLinkSelected(new m01.Event(null, str, null, null, str + ".surveyFeedback.dismissed", 13, null), new m01.Experience(str + ".surveyFeedback", "Survey Feedback dismissed"), null, null, 12, null), this.serverPayloadCommonInteraction);
                return;
            case 3:
                track(new FormLinkSelected(new m01.Event(null, str, null, null, str + ".surveyFeedback.yes", 13, null), new m01.Experience(str + ".surveyFeedback", "Survey Feedback Helpful clicked"), null, null, 12, null), this.serverPayloadCommonInteraction);
                return;
            case 4:
                track(new FormLinkSelected(new m01.Event(null, str, null, null, str + ".surveyFeedback.no", 13, null), new m01.Experience(str + ".surveyFeedback", "Survey Feedback Not Helpful clicked"), null, null, 12, null), this.serverPayloadCommonInteraction);
                return;
            case 5:
                m01.Event event2 = new m01.Event(null, str, null, null, str + ".surveyFeedback." + str2 + ".submitted", 13, null);
                StringBuilder sb4 = new StringBuilder();
                sb4.append(str);
                sb4.append(".surveyFeedback");
                String string2 = sb4.toString();
                if (feedbackInput != null && !StringsKt.m130339n0(feedbackInput)) {
                    str3 = feedbackInput;
                }
                track(new FormLinkSelected(event2, new m01.Experience(string2, str3), null, null, 12, null), this.serverPayloadCommonInteraction);
                return;
            case 6:
                track(new FormLinkSelected(new m01.Event(null, str, null, null, str + ".tripsToast.click", 13, null), new m01.Experience(str + ".tripsToast", "Trips Toast is clicked"), null, null, 12, null), this.serverPayloadCommonInteraction);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: c */
    public final void m98842c() {
        track(new FormPresented(new Event(null, "aiagent", null, null, "aiagent.signIn.pageLoad", 13, null), new Experience("aiagent.signIn", "AI Agent SignIn Modal Shown"), new Form("aiagent", String.valueOf(UUID.randomUUID())), null, 8, null), "");
    }

    @Override // ix2.InterfaceC35731n
    /* renamed from: e, reason: from getter */
    public ConversationContextInput getConversationContextInput() {
        return this.conversationContextInput;
    }

    @Override // ix2.InterfaceC35731n
    /* renamed from: f */
    public void mo98844f(ConversationContextInput conversationContextInput) {
        this.conversationContextInput = conversationContextInput;
    }

    @Override // ix2.InterfaceC35731n
    /* renamed from: g */
    public void mo98845g(VacAnalyticsFragment vacAnalyticFragment, ClientSideAttributes clientSideAttributes, InterfaceC35721d eventMapper, InterfaceC74590v srcProvider, String pageName) {
        InterfaceC35731n.a.m106907b(this, vacAnalyticFragment, clientSideAttributes, eventMapper, this.srcProvider, pageName);
    }

    @Override // ix2.InterfaceC35731n
    /* renamed from: h */
    public void mo98846h(@NotNull EnumC35727j srcLocation, @NotNull String pageNameDetailed) {
        Intrinsics.checkNotNullParameter(srcLocation, "srcLocation");
        Intrinsics.checkNotNullParameter(pageNameDetailed, "pageNameDetailed");
        int i14 = a.f125850a[srcLocation.ordinal()];
    }

    @Override // ix2.InterfaceC35731n
    /* renamed from: i */
    public void mo98847i(String conversationId) {
        this.conversationId = conversationId;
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
}
