package w62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.q33;
import org.jetbrains.annotations.NotNull;

/* compiled from: NextClickExperienceAction.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lw62/j;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "Lw62/j$a;", "Lw62/j$b;", "Lw62/j$c;", "Lw62/j$d;", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w62.j */
/* loaded from: classes19.dex */
public abstract class AbstractC78922j {

    /* compiled from: NextClickExperienceAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lw62/j$a;", "Lw62/j;", "Lke/l;", "clickedAnalytics", "<init>", "(Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/l;", "getClickedAnalytics", "()Lke/l;", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w62.j$a, reason: from toString */
    public static final /* data */ class Close extends AbstractC78922j {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ClientSideAnalytics clickedAnalytics;

        public Close(ClientSideAnalytics clientSideAnalytics) {
            super(null);
            this.clickedAnalytics = clientSideAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Close) && Intrinsics.m123810e(this.clickedAnalytics, ((Close) other).clickedAnalytics);
        }

        public int hashCode() {
            ClientSideAnalytics clientSideAnalytics = this.clickedAnalytics;
            if (clientSideAnalytics == null) {
                return 0;
            }
            return clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Close(clickedAnalytics=" + this.clickedAnalytics + ")";
        }
    }

    /* compiled from: NextClickExperienceAction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lw62/j$b;", "Lw62/j;", "", "url", "Lke/l;", "clickedAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w62.j$b, reason: from toString */
    public static final /* data */ class MoreProperties extends AbstractC78922j {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ClientSideAnalytics clickedAnalytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MoreProperties(@NotNull String url, ClientSideAnalytics clientSideAnalytics) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.clickedAnalytics = clientSideAnalytics;
        }

        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClickedAnalytics() {
            return this.clickedAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MoreProperties)) {
                return false;
            }
            MoreProperties moreProperties = (MoreProperties) other;
            return Intrinsics.m123810e(this.url, moreProperties.url) && Intrinsics.m123810e(this.clickedAnalytics, moreProperties.clickedAnalytics);
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            ClientSideAnalytics clientSideAnalytics = this.clickedAnalytics;
            return iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode());
        }

        @NotNull
        public String toString() {
            return "MoreProperties(url=" + this.url + ", clickedAnalytics=" + this.clickedAnalytics + ")";
        }
    }

    /* compiled from: NextClickExperienceAction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lw62/j$c;", "Lw62/j;", "", "url", "Lke/l;", "clickedAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w62.j$c, reason: from toString */
    public static final /* data */ class PropertyDetails extends AbstractC78922j {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ClientSideAnalytics clickedAnalytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PropertyDetails(@NotNull String url, ClientSideAnalytics clientSideAnalytics) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.clickedAnalytics = clientSideAnalytics;
        }

        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClickedAnalytics() {
            return this.clickedAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PropertyDetails)) {
                return false;
            }
            PropertyDetails propertyDetails = (PropertyDetails) other;
            return Intrinsics.m123810e(this.url, propertyDetails.url) && Intrinsics.m123810e(this.clickedAnalytics, propertyDetails.clickedAnalytics);
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            ClientSideAnalytics clientSideAnalytics = this.clickedAnalytics;
            return iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode());
        }

        @NotNull
        public String toString() {
            return "PropertyDetails(url=" + this.url + ", clickedAnalytics=" + this.clickedAnalytics + ")";
        }
    }

    /* compiled from: NextClickExperienceAction.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lw62/j$d;", "Lw62/j;", "", "url", "Lke/l;", "clickedAnalytics", "type", "Lmd0/q33;", "view", "<init>", "(Ljava/lang/String;Lke/l;Ljava/lang/String;Lmd0/q33;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lke/l;", "()Lke/l;", "d", "Lmd0/q33;", "getView", "()Lmd0/q33;", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w62.j$d, reason: from toString */
    public static final /* data */ class Theme extends AbstractC78922j {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ClientSideAnalytics clickedAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String type;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final q33 view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Theme(@NotNull String url, ClientSideAnalytics clientSideAnalytics, String str, q33 q33Var) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.clickedAnalytics = clientSideAnalytics;
            this.type = str;
            this.view = q33Var;
        }

        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClickedAnalytics() {
            return this.clickedAnalytics;
        }

        /* renamed from: b, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Theme)) {
                return false;
            }
            Theme theme = (Theme) other;
            return Intrinsics.m123810e(this.url, theme.url) && Intrinsics.m123810e(this.clickedAnalytics, theme.clickedAnalytics) && Intrinsics.m123810e(this.type, theme.type) && this.view == theme.view;
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            ClientSideAnalytics clientSideAnalytics = this.clickedAnalytics;
            int iHashCode2 = (iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
            String str = this.type;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            q33 q33Var = this.view;
            return iHashCode3 + (q33Var != null ? q33Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Theme(url=" + this.url + ", clickedAnalytics=" + this.clickedAnalytics + ", type=" + this.type + ", view=" + this.view + ")";
        }
    }

    public /* synthetic */ AbstractC78922j(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC78922j() {
    }
}
