package ix2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ConversationContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacAnalyticsEventMapper.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lix2/i;", "Lix2/d;", "Lmd0/x40;", "conversationContextInput", "<init>", "(Lmd0/x40;)V", "Lix2/l;", "vacClickStreamEventData", "Lix2/b;", "clientSideAttributes", "Lcom/eg/clickstream/schema_v5/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lix2/l;Lix2/b;)Lcom/eg/clickstream/schema_v5/Event;", "", "pageName", "b", "(Lix2/b;Ljava/lang/String;)Lcom/eg/clickstream/schema_v5/Event;", "Lmd0/x40;", "getConversationContextInput", "()Lmd0/x40;", "Lix2/k;", "Lix2/k;", "getVacClickstream", "()Lix2/k;", "vacClickstream", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ix2.i */
/* loaded from: classes2.dex */
public final class C35726i implements InterfaceC35721d {

    /* renamed from: a, reason: from kotlin metadata */
    public final ConversationContextInput conversationContextInput;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C35728k vacClickstream;

    public C35726i(ConversationContextInput conversationContextInput) {
        this.conversationContextInput = conversationContextInput;
        this.vacClickstream = new C35728k(conversationContextInput);
    }

    @Override // ix2.InterfaceC35721d
    /* renamed from: a */
    public Event mo106872a(@NotNull C35729l vacClickStreamEventData, ClientSideAttributes clientSideAttributes) {
        Intrinsics.checkNotNullParameter(vacClickStreamEventData, "vacClickStreamEventData");
        vacClickStreamEventData.m106904a();
        throw null;
    }

    @Override // ix2.InterfaceC35721d
    /* renamed from: b */
    public Event mo106873b(ClientSideAttributes clientSideAttributes, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        String eventType = clientSideAttributes != null ? clientSideAttributes.getEventType() : null;
        if (Intrinsics.m123810e(eventType, jv0.Event.INSTANCE.m114512a().m114511a().getEventName())) {
            return this.vacClickstream.m106891a(clientSideAttributes, pageName);
        }
        if (Intrinsics.m123810e(eventType, iv0.Event.INSTANCE.m106693a().m106692a().getEventName())) {
            return this.vacClickstream.m106899i(clientSideAttributes, pageName);
        }
        if (Intrinsics.m123810e(eventType, hv0.Event.INSTANCE.m98224a().m98223a().getEventName())) {
            return this.vacClickstream.m106898h(clientSideAttributes, pageName);
        }
        if (Intrinsics.m123810e(eventType, ig1.Event.INSTANCE.m101940a().m101939a().getEventName())) {
            return this.vacClickstream.m106903m(pageName);
        }
        if (Intrinsics.m123810e(eventType, dg1.Event.INSTANCE.m63858a().m63857a().getEventName())) {
            return this.vacClickstream.m106893c(clientSideAttributes, pageName);
        }
        if (Intrinsics.m123810e(eventType, ev0.Event.INSTANCE.m76453a().m76452a().getEventName())) {
            return this.vacClickstream.m106895e(clientSideAttributes, pageName);
        }
        if (Intrinsics.m123810e(eventType, fv0.Event.INSTANCE.m83544a().m83543a().getEventName())) {
            return this.vacClickstream.m106896f(clientSideAttributes, pageName);
        }
        if (Intrinsics.m123810e(eventType, dv0.Event.INSTANCE.m68209a().m68208a().getEventName())) {
            return this.vacClickstream.m106894d(clientSideAttributes, pageName);
        }
        if (Intrinsics.m123810e(eventType, eg1.Event.INSTANCE.m73377a().m73376a().getEventName())) {
            return this.vacClickstream.m106900j(clientSideAttributes, pageName);
        }
        if (Intrinsics.m123810e(eventType, gv0.Event.INSTANCE.m91830a().m91829a().getEventName())) {
            return this.vacClickstream.m106897g(clientSideAttributes, pageName);
        }
        if (Intrinsics.m123810e(eventType, gg1.Event.INSTANCE.m89315a().m89313a().getEventName())) {
            return this.vacClickstream.m106901k(clientSideAttributes, pageName);
        }
        if (Intrinsics.m123810e(eventType, hg1.Event.INSTANCE.m94961a().m94959a().getEventName())) {
            return this.vacClickstream.m106902l(clientSideAttributes, pageName);
        }
        if (Intrinsics.m123810e(eventType, cg1.Event.INSTANCE.m33478a().m33477a().getEventName())) {
            return this.vacClickstream.m106892b(clientSideAttributes, pageName);
        }
        return null;
    }
}
