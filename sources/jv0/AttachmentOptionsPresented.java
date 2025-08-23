package jv0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: AttachmentOptionsPresented.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u000201B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00062"}, m122960d2 = {"Ljv0/b;", "Lcom/eg/clickstream/schema_v5/Event;", "Ljv0/c;", "event", "Ljv0/d;", "experience", "Ljv0/f;", "virtualAgent", "Ljv0/a;", "additionalContext", "<init>", "(Ljv0/c;Ljv0/d;Ljv0/f;Ljv0/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljv0/c;", "getEvent", "()Ljv0/c;", "setEvent", "(Ljv0/c;)V", "e", "Ljv0/d;", "getExperience", "()Ljv0/d;", "setExperience", "(Ljv0/d;)V", PhoneLaunchActivity.TAG, "Ljv0/f;", "getVirtualAgent", "()Ljv0/f;", "setVirtualAgent", "(Ljv0/f;)V", "g", "Ljv0/a;", "getAdditionalContext", "()Ljv0/a;", "setAdditionalContext", "(Ljv0/a;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jv0.b, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class AttachmentOptionsPresented implements Event {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f147815i = 8;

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

    /* compiled from: AttachmentOptionsPresented.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0015R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ljv0/b$a;", "", "Ljv0/c;", "event", "Ljv0/d;", "experience", "<init>", "(Ljv0/c;Ljv0/d;)V", "Ljv0/f;", "virtualAgent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljv0/f;)Ljv0/b$a;", "Ljv0/a;", "additionalContext", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljv0/a;)Ljv0/b$a;", "Ljv0/b;", "b", "()Ljv0/b;", "Ljv0/c;", "Ljv0/d;", "Ljv0/f;", "d", "Ljv0/a;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jv0.b$a */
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
        public final a m114506a(AdditionalContext additionalContext) {
            this.additionalContext = additionalContext;
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final AttachmentOptionsPresented m114507b() {
            return new AttachmentOptionsPresented(this.event, this.experience, this.virtualAgent, this.additionalContext);
        }

        @NotNull
        /* renamed from: c */
        public final a m114508c(VirtualAgent virtualAgent) {
            this.virtualAgent = virtualAgent;
            return this;
        }
    }

    /* compiled from: AttachmentOptionsPresented.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ljv0/b$b;", "", "<init>", "()V", "Ljv0/c;", "event", "Ljv0/d;", "experience", "Ljv0/b$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljv0/c;Ljv0/d;)Ljv0/b$a;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jv0.b$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m114509a(@NotNull Event event, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            return new a(event, experience);
        }

        public Companion() {
        }
    }

    public AttachmentOptionsPresented(@NotNull Event event, @NotNull Experience experience, VirtualAgent virtualAgent, AdditionalContext additionalContext) {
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
        if (!(other instanceof AttachmentOptionsPresented)) {
            return false;
        }
        AttachmentOptionsPresented attachmentOptionsPresented = (AttachmentOptionsPresented) other;
        return Intrinsics.m123810e(this.event, attachmentOptionsPresented.event) && Intrinsics.m123810e(this.experience, attachmentOptionsPresented.experience) && Intrinsics.m123810e(this.virtualAgent, attachmentOptionsPresented.virtualAgent) && Intrinsics.m123810e(this.additionalContext, attachmentOptionsPresented.additionalContext);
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
        return "AttachmentOptionsPresented(event=" + this.event + ", experience=" + this.experience + ", virtualAgent=" + this.virtualAgent + ", additionalContext=" + this.additionalContext + ")";
    }
}
