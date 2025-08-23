package gg1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: VirtualAgentQuickReplyPresented.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u000201B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00062"}, m122960d2 = {"Lgg1/f;", "Lcom/eg/clickstream/schema_v5/Event;", "Lgg1/b;", "event", "Lgg1/c;", "experience", "Lgg1/e;", "virtualAgent", "Lgg1/a;", "additionalContext", "<init>", "(Lgg1/b;Lgg1/c;Lgg1/e;Lgg1/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lgg1/b;", "getEvent", "()Lgg1/b;", "setEvent", "(Lgg1/b;)V", "e", "Lgg1/c;", "getExperience", "()Lgg1/c;", "setExperience", "(Lgg1/c;)V", PhoneLaunchActivity.TAG, "Lgg1/e;", "getVirtualAgent", "()Lgg1/e;", "setVirtualAgent", "(Lgg1/e;)V", "g", "Lgg1/a;", "getAdditionalContext", "()Lgg1/a;", "setAdditionalContext", "(Lgg1/a;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gg1.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class VirtualAgentQuickReplyPresented implements Event {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f111700i = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("virtual_agent")
    public VirtualAgent virtualAgent;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    public AdditionalContext additionalContext;

    /* compiled from: VirtualAgentQuickReplyPresented.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0015R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lgg1/f$a;", "", "Lgg1/b;", "event", "Lgg1/c;", "experience", "<init>", "(Lgg1/b;Lgg1/c;)V", "Lgg1/e;", "virtualAgent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lgg1/e;)Lgg1/f$a;", "Lgg1/a;", "additionalContext", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lgg1/a;)Lgg1/f$a;", "Lgg1/f;", "b", "()Lgg1/f;", "Lgg1/b;", "Lgg1/c;", "Lgg1/e;", "d", "Lgg1/a;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg1.f$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Event event;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Experience experience;

        /* renamed from: c, reason: from kotlin metadata */
        public VirtualAgent virtualAgent;

        /* renamed from: d, reason: from kotlin metadata */
        public AdditionalContext additionalContext;

        public a(@NotNull Event event, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            this.event = event;
            this.experience = experience;
        }

        @NotNull
        /* renamed from: a */
        public final a m89327a(AdditionalContext additionalContext) {
            this.additionalContext = additionalContext;
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final VirtualAgentQuickReplyPresented m89328b() {
            return new VirtualAgentQuickReplyPresented(this.event, this.experience, this.virtualAgent, this.additionalContext);
        }

        @NotNull
        /* renamed from: c */
        public final a m89329c(VirtualAgent virtualAgent) {
            this.virtualAgent = virtualAgent;
            return this;
        }
    }

    /* compiled from: VirtualAgentQuickReplyPresented.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lgg1/f$b;", "", "<init>", "()V", "Lgg1/b;", "event", "Lgg1/c;", "experience", "Lgg1/f$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lgg1/b;Lgg1/c;)Lgg1/f$a;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg1.f$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m89330a(@NotNull Event event, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            return new a(event, experience);
        }

        public Companion() {
        }
    }

    public VirtualAgentQuickReplyPresented(@NotNull Event event, @NotNull Experience experience, VirtualAgent virtualAgent, AdditionalContext additionalContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.experience = experience;
        this.virtualAgent = virtualAgent;
        this.additionalContext = additionalContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualAgentQuickReplyPresented)) {
            return false;
        }
        VirtualAgentQuickReplyPresented virtualAgentQuickReplyPresented = (VirtualAgentQuickReplyPresented) other;
        return Intrinsics.m123810e(this.event, virtualAgentQuickReplyPresented.event) && Intrinsics.m123810e(this.experience, virtualAgentQuickReplyPresented.experience) && Intrinsics.m123810e(this.virtualAgent, virtualAgentQuickReplyPresented.virtualAgent) && Intrinsics.m123810e(this.additionalContext, virtualAgentQuickReplyPresented.additionalContext);
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.experience.hashCode()) * 31;
        VirtualAgent virtualAgent = this.virtualAgent;
        int iHashCode2 = (iHashCode + (virtualAgent == null ? 0 : virtualAgent.hashCode())) * 31;
        AdditionalContext additionalContext = this.additionalContext;
        return iHashCode2 + (additionalContext != null ? additionalContext.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VirtualAgentQuickReplyPresented(event=" + this.event + ", experience=" + this.experience + ", virtualAgent=" + this.virtualAgent + ", additionalContext=" + this.additionalContext + ")";
    }
}
