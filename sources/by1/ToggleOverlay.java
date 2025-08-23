package by1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wx1.DealsClickStreamEvent;

/* compiled from: ToggleOverlay.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lby1/e;", "", "", "header", "body", "", "Lby1/e$a;", "footers", "Lwx1/f;", "displayAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lwx1/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "Lwx1/f;", "()Lwx1/f;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: by1.e, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ToggleOverlay {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String header;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String body;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Footer> footers;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final DealsClickStreamEvent displayAnalytics;

    /* compiled from: ToggleOverlay.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0014\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u0017\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lby1/e$a;", "", "", "primary", "", "isPrimary", "Lby1/d;", "actionId", "Lwx1/f;", "clickAnalytics", "<init>", "(Ljava/lang/String;ZLby1/d;Lwx1/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Z", "d", "()Z", "Lby1/d;", "()Lby1/d;", "Lwx1/f;", "()Lwx1/f;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: by1.e$a, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isPrimary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EnumC7207d actionId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final DealsClickStreamEvent clickAnalytics;

        public Footer(@NotNull String primary, boolean z14, EnumC7207d enumC7207d, DealsClickStreamEvent dealsClickStreamEvent) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            this.primary = primary;
            this.isPrimary = z14;
            this.actionId = enumC7207d;
            this.clickAnalytics = dealsClickStreamEvent;
        }

        /* renamed from: a, reason: from getter */
        public final EnumC7207d getActionId() {
            return this.actionId;
        }

        /* renamed from: b, reason: from getter */
        public final DealsClickStreamEvent getClickAnalytics() {
            return this.clickAnalytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getIsPrimary() {
            return this.isPrimary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.primary, footer.primary) && this.isPrimary == footer.isPrimary && this.actionId == footer.actionId && Intrinsics.m123810e(this.clickAnalytics, footer.clickAnalytics);
        }

        public int hashCode() {
            int iHashCode = ((this.primary.hashCode() * 31) + Boolean.hashCode(this.isPrimary)) * 31;
            EnumC7207d enumC7207d = this.actionId;
            int iHashCode2 = (iHashCode + (enumC7207d == null ? 0 : enumC7207d.hashCode())) * 31;
            DealsClickStreamEvent dealsClickStreamEvent = this.clickAnalytics;
            return iHashCode2 + (dealsClickStreamEvent != null ? dealsClickStreamEvent.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Footer(primary=" + this.primary + ", isPrimary=" + this.isPrimary + ", actionId=" + this.actionId + ", clickAnalytics=" + this.clickAnalytics + ")";
        }
    }

    public ToggleOverlay(@NotNull String header, @NotNull String body, @NotNull List<Footer> footers, @NotNull DealsClickStreamEvent displayAnalytics) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(footers, "footers");
        Intrinsics.checkNotNullParameter(displayAnalytics, "displayAnalytics");
        this.header = header;
        this.body = body;
        this.footers = footers;
        this.displayAnalytics = displayAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DealsClickStreamEvent getDisplayAnalytics() {
        return this.displayAnalytics;
    }

    @NotNull
    /* renamed from: c */
    public final List<Footer> m30510c() {
        return this.footers;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToggleOverlay)) {
            return false;
        }
        ToggleOverlay toggleOverlay = (ToggleOverlay) other;
        return Intrinsics.m123810e(this.header, toggleOverlay.header) && Intrinsics.m123810e(this.body, toggleOverlay.body) && Intrinsics.m123810e(this.footers, toggleOverlay.footers) && Intrinsics.m123810e(this.displayAnalytics, toggleOverlay.displayAnalytics);
    }

    public int hashCode() {
        return (((((this.header.hashCode() * 31) + this.body.hashCode()) * 31) + this.footers.hashCode()) * 31) + this.displayAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "ToggleOverlay(header=" + this.header + ", body=" + this.body + ", footers=" + this.footers + ", displayAnalytics=" + this.displayAnalytics + ")";
    }
}
