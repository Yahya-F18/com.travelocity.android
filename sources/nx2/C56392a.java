package nx2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import ix2.AbstractC35734q;
import ix2.C35726i;
import ix2.ClientSideAttributes;
import ix2.EnumC35725h;
import ix2.EnumC35727j;
import ix2.InterfaceC35721d;
import ix2.InterfaceC35731n;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ConversationContextInput;
import org.jetbrains.annotations.NotNull;
import re.VacAnalyticsFragment;
import tz2.InterfaceC74590v;

/* compiled from: ChatWrapperTracking.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJA\u0010#\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\"\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b#\u0010$J5\u0010%\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010\"\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010-¨\u0006."}, m122960d2 = {"Lnx2/a;", "Lix2/n;", "Ltz2/v;", "srcProvider", "<init>", "(Ltz2/v;)V", "Lix2/j;", "srcLocation", "", "pageNameDetailed", "", "h", "(Lix2/j;Ljava/lang/String;)V", "", "Lix2/h;", "Lix2/q;", "serverPayloadMap", "j", "(Ljava/util/Map;)V", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "i", "(Ljava/lang/String;)V", "Lmd0/x40;", "conversationContextInput", PhoneLaunchActivity.TAG, "(Lmd0/x40;)V", "e", "()Lmd0/x40;", "Lre/pf0;", "vacAnalyticFragment", "Lix2/b;", "clientSideAttributes", "Lix2/d;", "eventMapper", "pageName", "g", "(Lre/pf0;Lix2/b;Lix2/d;Ltz2/v;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lix2/b;Lix2/d;Ltz2/v;Ljava/lang/String;)V", "d", "Ltz2/v;", "Ljava/lang/String;", "getPageName", "()Ljava/lang/String;", "b", "Lmd0/x40;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nx2.a */
/* loaded from: classes2.dex */
public final class C56392a implements InterfaceC35731n {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v srcProvider;

    /* renamed from: e, reason: from kotlin metadata */
    public String pageName;

    /* renamed from: f, reason: from kotlin metadata */
    public ConversationContextInput conversationContextInput;

    public C56392a(@NotNull InterfaceC74590v srcProvider) {
        Intrinsics.checkNotNullParameter(srcProvider, "srcProvider");
        this.srcProvider = srcProvider;
        this.pageName = "Home";
    }

    /* renamed from: a */
    public final void m175686a(ClientSideAttributes clientSideAttributes, InterfaceC35721d eventMapper, InterfaceC74590v srcProvider, String pageName) {
        Event eventMo106873b;
        if (eventMapper == null || (eventMo106873b = eventMapper.mo106873b(clientSideAttributes, pageName)) == null || srcProvider == null) {
            return;
        }
        InterfaceC74590v.a.m234668b(srcProvider, eventMo106873b, null, 2, null);
    }

    /* renamed from: b */
    public final void m175687b(String str) {
        this.pageName = str;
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
        C35726i c35726i = new C35726i(this.conversationContextInput);
        if (vacAnalyticFragment != null) {
            InterfaceC35731n.a.m106907b(this, vacAnalyticFragment, clientSideAttributes, c35726i, this.srcProvider, this.pageName);
            return;
        }
        InterfaceC74590v interfaceC74590v = this.srcProvider;
        String str = this.pageName;
        if (str == null) {
            str = "";
        }
        m175686a(clientSideAttributes, c35726i, interfaceC74590v, str);
    }

    @Override // ix2.InterfaceC35731n
    /* renamed from: h */
    public void mo98846h(@NotNull EnumC35727j srcLocation, @NotNull String pageNameDetailed) {
        Intrinsics.checkNotNullParameter(srcLocation, "srcLocation");
        Intrinsics.checkNotNullParameter(pageNameDetailed, "pageNameDetailed");
    }

    @Override // ix2.InterfaceC35731n
    /* renamed from: j */
    public void mo98848j(@NotNull Map<EnumC35725h, ? extends AbstractC35734q> serverPayloadMap) {
        Intrinsics.checkNotNullParameter(serverPayloadMap, "serverPayloadMap");
    }

    @Override // tz2.InterfaceC74590v
    public void track(@NotNull com.p063eg.clickstream.Event event, String str) {
        InterfaceC35731n.a.m106909d(this, event, str);
    }

    @Override // tz2.InterfaceC74590v
    @Deprecated
    public void trackEvent(@NotNull Event event, String str, String str2) {
        InterfaceC35731n.a.m106910e(this, event, str, str2);
    }

    @Override // tz2.InterfaceC74590v
    public void trackEvent(@NotNull String str, String str2, String str3, @NotNull Map<String, String> map) {
        InterfaceC35731n.a.m106911f(this, str, str2, str3, map);
    }

    @Override // ix2.InterfaceC35731n
    /* renamed from: i */
    public void mo98847i(String conversationId) {
    }
}
