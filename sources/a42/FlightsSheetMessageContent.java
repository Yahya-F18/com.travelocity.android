package a42;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w32.JourneyPill;

/* compiled from: BagsSizeAndWeightRowData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"La42/f;", "", "", "Lw32/n;", "flightPills", "La42/g;", "content", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a42.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsSheetMessageContent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<JourneyPill> flightPills;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AbstractC0237g> content;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsSheetMessageContent(@NotNull List<JourneyPill> flightPills, @NotNull List<? extends AbstractC0237g> content) {
        Intrinsics.checkNotNullParameter(flightPills, "flightPills");
        Intrinsics.checkNotNullParameter(content, "content");
        this.flightPills = flightPills;
        this.content = content;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC0237g> m697a() {
        return this.content;
    }

    @NotNull
    /* renamed from: b */
    public final List<JourneyPill> m698b() {
        return this.flightPills;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSheetMessageContent)) {
            return false;
        }
        FlightsSheetMessageContent flightsSheetMessageContent = (FlightsSheetMessageContent) other;
        return Intrinsics.m123810e(this.flightPills, flightsSheetMessageContent.flightPills) && Intrinsics.m123810e(this.content, flightsSheetMessageContent.content);
    }

    public int hashCode() {
        return (this.flightPills.hashCode() * 31) + this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsSheetMessageContent(flightPills=" + this.flightPills + ", content=" + this.content + ")";
    }
}
