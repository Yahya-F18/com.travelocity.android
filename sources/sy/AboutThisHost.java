package sy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AboutThisHost.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0015\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lsy/q0;", "Lma/m0;", "Lsy/q0$b;", "propertyContentSectionGroups", "<init>", "(Lsy/q0$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lsy/q0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsy/q0$b;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.q0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class AboutThisHost implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final PropertyContentSectionGroups propertyContentSectionGroups;

    /* compiled from: AboutThisHost.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/q0$a;", "", "", "__typename", "Lsy/hh;", "propertyContentSectionGroup", "<init>", "(Ljava/lang/String;Lsy/hh;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/hh;", "()Lsy/hh;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.q0$a, reason: from toString */
    public static final /* data */ class AboutThisHost {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyContentSectionGroup propertyContentSectionGroup;

        public AboutThisHost(@NotNull String __typename, @NotNull PropertyContentSectionGroup propertyContentSectionGroup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyContentSectionGroup, "propertyContentSectionGroup");
            this.__typename = __typename;
            this.propertyContentSectionGroup = propertyContentSectionGroup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyContentSectionGroup getPropertyContentSectionGroup() {
            return this.propertyContentSectionGroup;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AboutThisHost)) {
                return false;
            }
            AboutThisHost aboutThisHost = (AboutThisHost) other;
            return Intrinsics.m123810e(this.__typename, aboutThisHost.__typename) && Intrinsics.m123810e(this.propertyContentSectionGroup, aboutThisHost.propertyContentSectionGroup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyContentSectionGroup.hashCode();
        }

        @NotNull
        public String toString() {
            return "AboutThisHost(__typename=" + this.__typename + ", propertyContentSectionGroup=" + this.propertyContentSectionGroup + ")";
        }
    }

    /* compiled from: AboutThisHost.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsy/q0$b;", "", "Lsy/q0$a;", "aboutThisHost", "<init>", "(Lsy/q0$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/q0$a;", "()Lsy/q0$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.q0$b, reason: from toString */
    public static final /* data */ class PropertyContentSectionGroups {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final AboutThisHost aboutThisHost;

        public PropertyContentSectionGroups(AboutThisHost aboutThisHost) {
            this.aboutThisHost = aboutThisHost;
        }

        /* renamed from: a, reason: from getter */
        public final AboutThisHost getAboutThisHost() {
            return this.aboutThisHost;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PropertyContentSectionGroups) && Intrinsics.m123810e(this.aboutThisHost, ((PropertyContentSectionGroups) other).aboutThisHost);
        }

        public int hashCode() {
            AboutThisHost aboutThisHost = this.aboutThisHost;
            if (aboutThisHost == null) {
                return 0;
            }
            return aboutThisHost.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyContentSectionGroups(aboutThisHost=" + this.aboutThisHost + ")";
        }
    }

    public AboutThisHost(@NotNull PropertyContentSectionGroups propertyContentSectionGroups) {
        Intrinsics.checkNotNullParameter(propertyContentSectionGroups, "propertyContentSectionGroups");
        this.propertyContentSectionGroups = propertyContentSectionGroups;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final PropertyContentSectionGroups getPropertyContentSectionGroups() {
        return this.propertyContentSectionGroups;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AboutThisHost) && Intrinsics.m123810e(this.propertyContentSectionGroups, ((AboutThisHost) other).propertyContentSectionGroups);
    }

    public int hashCode() {
        return this.propertyContentSectionGroups.hashCode();
    }

    @NotNull
    public String toString() {
        return "AboutThisHost(propertyContentSectionGroups=" + this.propertyContentSectionGroups + ")";
    }
}
