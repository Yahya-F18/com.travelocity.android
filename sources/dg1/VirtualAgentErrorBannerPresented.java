package dg1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: VirtualAgentErrorBannerPresented.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000212B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00063"}, m122960d2 = {"Ldg1/e;", "Lcom/eg/clickstream/schema_v5/Event;", "Ldg1/b;", "event", "Ldg1/c;", "experience", "", "Ldg1/a;", "errorList", "Ldg1/d;", "virtualAgent", "<init>", "(Ldg1/b;Ldg1/c;[Ldg1/a;Ldg1/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ldg1/b;", "getEvent", "()Ldg1/b;", "setEvent", "(Ldg1/b;)V", "e", "Ldg1/c;", "getExperience", "()Ldg1/c;", "setExperience", "(Ldg1/c;)V", PhoneLaunchActivity.TAG, "[Ldg1/a;", "getErrorList", "()[Ldg1/a;", "setErrorList", "([Ldg1/a;)V", "g", "Ldg1/d;", "getVirtualAgent", "()Ldg1/d;", "setVirtualAgent", "(Ldg1/d;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dg1.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class VirtualAgentErrorBannerPresented implements Event {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f75284i = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("error_list")
    public ErrorListItem[] errorList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("virtual_agent")
    public VirtualAgent virtualAgent;

    /* compiled from: VirtualAgentErrorBannerPresented.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00002\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ldg1/e$a;", "", "Ldg1/b;", "event", "Ldg1/c;", "experience", "<init>", "(Ldg1/b;Ldg1/c;)V", "", "Ldg1/a;", "errorList", "b", "([Ldg1/a;)Ldg1/e$a;", "Ldg1/d;", "virtualAgent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ldg1/d;)Ldg1/e$a;", "Ldg1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldg1/e;", "Ldg1/b;", "Ldg1/c;", "[Ldg1/a;", "d", "Ldg1/d;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dg1.e$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Event event;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Experience experience;

        /* renamed from: c, reason: from kotlin metadata */
        public ErrorListItem[] errorList;

        /* renamed from: d, reason: from kotlin metadata */
        public VirtualAgent virtualAgent;

        public a(@NotNull Event event, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            this.event = event;
            this.experience = experience;
        }

        @NotNull
        /* renamed from: a */
        public final VirtualAgentErrorBannerPresented m63865a() {
            return new VirtualAgentErrorBannerPresented(this.event, this.experience, this.errorList, this.virtualAgent);
        }

        @NotNull
        /* renamed from: b */
        public final a m63866b(ErrorListItem[] errorList) {
            this.errorList = errorList;
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m63867c(VirtualAgent virtualAgent) {
            this.virtualAgent = virtualAgent;
            return this;
        }
    }

    /* compiled from: VirtualAgentErrorBannerPresented.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ldg1/e$b;", "", "<init>", "()V", "Ldg1/b;", "event", "Ldg1/c;", "experience", "Ldg1/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldg1/b;Ldg1/c;)Ldg1/e$a;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dg1.e$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m63868a(@NotNull Event event, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            return new a(event, experience);
        }

        public Companion() {
        }
    }

    public VirtualAgentErrorBannerPresented(@NotNull Event event, @NotNull Experience experience, ErrorListItem[] errorListItemArr, VirtualAgent virtualAgent) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.experience = experience;
        this.errorList = errorListItemArr;
        this.virtualAgent = virtualAgent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualAgentErrorBannerPresented)) {
            return false;
        }
        VirtualAgentErrorBannerPresented virtualAgentErrorBannerPresented = (VirtualAgentErrorBannerPresented) other;
        return Intrinsics.m123810e(this.event, virtualAgentErrorBannerPresented.event) && Intrinsics.m123810e(this.experience, virtualAgentErrorBannerPresented.experience) && Intrinsics.m123810e(this.errorList, virtualAgentErrorBannerPresented.errorList) && Intrinsics.m123810e(this.virtualAgent, virtualAgentErrorBannerPresented.virtualAgent);
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.experience.hashCode()) * 31;
        ErrorListItem[] errorListItemArr = this.errorList;
        int iHashCode2 = (iHashCode + (errorListItemArr == null ? 0 : Arrays.hashCode(errorListItemArr))) * 31;
        VirtualAgent virtualAgent = this.virtualAgent;
        return iHashCode2 + (virtualAgent != null ? virtualAgent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VirtualAgentErrorBannerPresented(event=" + this.event + ", experience=" + this.experience + ", errorList=" + Arrays.toString(this.errorList) + ", virtualAgent=" + this.virtualAgent + ")";
    }
}
