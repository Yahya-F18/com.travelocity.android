package wb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSBannerAction.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lwb3/a;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb3/a$a;", "Lwb3/a$b;", "Lwb3/a$c;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wb3.a */
/* loaded from: classes7.dex */
public abstract class AbstractC79138a {

    /* compiled from: EGDSBannerAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lwb3/a$a;", "Lwb3/a;", "Lwb3/c;", "leading", "trailing", "<init>", "(Lwb3/c;Lwb3/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb3/c;", "()Lwb3/c;", "b", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wb3.a$a, reason: from toString */
    public static final /* data */ class HorizontalLinks extends AbstractC79138a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSBannerLink leading;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSBannerLink trailing;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HorizontalLinks(@NotNull EGDSBannerLink leading, @NotNull EGDSBannerLink trailing) {
            super(null);
            Intrinsics.checkNotNullParameter(leading, "leading");
            Intrinsics.checkNotNullParameter(trailing, "trailing");
            this.leading = leading;
            this.trailing = trailing;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSBannerLink getLeading() {
            return this.leading;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EGDSBannerLink getTrailing() {
            return this.trailing;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HorizontalLinks)) {
                return false;
            }
            HorizontalLinks horizontalLinks = (HorizontalLinks) other;
            return Intrinsics.m123810e(this.leading, horizontalLinks.leading) && Intrinsics.m123810e(this.trailing, horizontalLinks.trailing);
        }

        public int hashCode() {
            return (this.leading.hashCode() * 31) + this.trailing.hashCode();
        }

        @NotNull
        public String toString() {
            return "HorizontalLinks(leading=" + this.leading + ", trailing=" + this.trailing + ")";
        }
    }

    /* compiled from: EGDSBannerAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lwb3/a$b;", "Lwb3/a;", "Lwb3/c;", "link", "<init>", "(Lwb3/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb3/c;", "()Lwb3/c;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wb3.a$b, reason: from toString */
    public static final /* data */ class Link extends AbstractC79138a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSBannerLink link;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Link(@NotNull EGDSBannerLink link) {
            super(null);
            Intrinsics.checkNotNullParameter(link, "link");
            this.link = link;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSBannerLink getLink() {
            return this.link;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Link) && Intrinsics.m123810e(this.link, ((Link) other).link);
        }

        public int hashCode() {
            return this.link.hashCode();
        }

        @NotNull
        public String toString() {
            return "Link(link=" + this.link + ")";
        }
    }

    /* compiled from: EGDSBannerAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb3/a$c;", "Lwb3/a;", "Lwb3/c;", "top", "bottom", "<init>", "(Lwb3/c;Lwb3/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb3/c;", "b", "()Lwb3/c;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wb3.a$c, reason: from toString */
    public static final /* data */ class StackedLinks extends AbstractC79138a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSBannerLink top;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSBannerLink bottom;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StackedLinks(@NotNull EGDSBannerLink top, @NotNull EGDSBannerLink bottom) {
            super(null);
            Intrinsics.checkNotNullParameter(top, "top");
            Intrinsics.checkNotNullParameter(bottom, "bottom");
            this.top = top;
            this.bottom = bottom;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSBannerLink getBottom() {
            return this.bottom;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EGDSBannerLink getTop() {
            return this.top;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StackedLinks)) {
                return false;
            }
            StackedLinks stackedLinks = (StackedLinks) other;
            return Intrinsics.m123810e(this.top, stackedLinks.top) && Intrinsics.m123810e(this.bottom, stackedLinks.bottom);
        }

        public int hashCode() {
            return (this.top.hashCode() * 31) + this.bottom.hashCode();
        }

        @NotNull
        public String toString() {
            return "StackedLinks(top=" + this.top + ", bottom=" + this.bottom + ")";
        }
    }

    public /* synthetic */ AbstractC79138a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC79138a() {
    }
}
