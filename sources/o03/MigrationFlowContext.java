package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import x03.EnumC81273b3;
import x03.EnumC81323l3;

/* compiled from: MigrationFlowContext.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lo03/p7;", "Lma/m0;", "", "email", "Lx03/b3;", "flowIdentifier", "Lx03/l3;", "flowScenario", "<init>", "(Ljava/lang/String;Lx03/b3;Lx03/l3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lx03/b3;", "b", "()Lx03/b3;", PhoneLaunchActivity.TAG, "Lx03/l3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lx03/l3;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.p7, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class MigrationFlowContext implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String email;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC81273b3 flowIdentifier;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EnumC81323l3 flowScenario;

    public MigrationFlowContext(String str, @NotNull EnumC81273b3 flowIdentifier, EnumC81323l3 enumC81323l3) {
        Intrinsics.checkNotNullParameter(flowIdentifier, "flowIdentifier");
        this.email = str;
        this.flowIdentifier = flowIdentifier;
        this.flowScenario = enumC81323l3;
    }

    /* renamed from: a, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC81273b3 getFlowIdentifier() {
        return this.flowIdentifier;
    }

    /* renamed from: c, reason: from getter */
    public final EnumC81323l3 getFlowScenario() {
        return this.flowScenario;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MigrationFlowContext)) {
            return false;
        }
        MigrationFlowContext migrationFlowContext = (MigrationFlowContext) other;
        return Intrinsics.m123810e(this.email, migrationFlowContext.email) && this.flowIdentifier == migrationFlowContext.flowIdentifier && this.flowScenario == migrationFlowContext.flowScenario;
    }

    public int hashCode() {
        String str = this.email;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.flowIdentifier.hashCode()) * 31;
        EnumC81323l3 enumC81323l3 = this.flowScenario;
        return iHashCode + (enumC81323l3 != null ? enumC81323l3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MigrationFlowContext(email=" + this.email + ", flowIdentifier=" + this.flowIdentifier + ", flowScenario=" + this.flowScenario + ")";
    }
}
