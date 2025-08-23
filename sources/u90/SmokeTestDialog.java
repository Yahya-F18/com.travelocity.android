package u90;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SmokeTestDialog.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001aJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0004R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lu90/t;", "Lma/m0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "d", "Ljava/util/List;", "getContent", "()Ljava/util/List;", "content", "e", "Ljava/lang/String;", "getHeading", "heading", "Lu90/t$a;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "Lu90/t$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lu90/t$a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.t, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SmokeTestDialog implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> content;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* compiled from: SmokeTestDialog.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"Lu90/t$a;", "", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.t$a */
    public static final /* data */ class a {
    }

    @NotNull
    /* renamed from: a */
    public final a m235889a() {
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmokeTestDialog)) {
            return false;
        }
        SmokeTestDialog smokeTestDialog = (SmokeTestDialog) other;
        smokeTestDialog.getClass();
        return Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.content, smokeTestDialog.content) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.heading, smokeTestDialog.heading);
    }

    public int hashCode() {
        throw null;
    }

    @NotNull
    public String toString() {
        return "SmokeTestDialog(closeButton=" + ((Object) null) + ", content=" + this.content + ", dialog=" + ((Object) null) + ", heading=" + this.heading + ")";
    }
}
