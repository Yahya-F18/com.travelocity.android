package qc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSImageAttributes.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lqc3/h;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lqc3/h$a;", "Lqc3/h$b;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: qc3.h */
/* loaded from: classes7.dex */
public abstract class AbstractC62206h {

    /* compiled from: EGDSImageAttributes.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqc3/h$a;", "Lqc3/h;", "", "resId", "", "showPattern", "<init>", "(IZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Z", "()Z", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qc3.h$a, reason: from toString */
    public static final /* data */ class Local extends AbstractC62206h {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int resId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean showPattern;

        public /* synthetic */ Local(int i14, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(i14, (i15 & 2) != 0 ? true : z14);
        }

        /* renamed from: a, reason: from getter */
        public final int getResId() {
            return this.resId;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getShowPattern() {
            return this.showPattern;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Local)) {
                return false;
            }
            Local local = (Local) other;
            return this.resId == local.resId && this.showPattern == local.showPattern;
        }

        public int hashCode() {
            return (Integer.hashCode(this.resId) * 31) + Boolean.hashCode(this.showPattern);
        }

        @NotNull
        public String toString() {
            return "Local(resId=" + this.resId + ", showPattern=" + this.showPattern + ")";
        }

        public Local(int i14, boolean z14) {
            super(null);
            this.resId = i14;
            this.showPattern = z14;
        }
    }

    /* compiled from: EGDSImageAttributes.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lqc3/h$b;", "Lqc3/h;", "", "url", "", "displayPlaceholder", "placeholderUrl", "showPattern", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Z", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qc3.h$b, reason: from toString */
    public static final /* data */ class Remote extends AbstractC62206h {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean displayPlaceholder;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String placeholderUrl;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean showPattern;

        public /* synthetic */ Remote(String str, boolean z14, String str2, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? true : z14, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? true : z15);
        }

        /* renamed from: a, reason: from getter */
        public final boolean getDisplayPlaceholder() {
            return this.displayPlaceholder;
        }

        /* renamed from: b, reason: from getter */
        public final String getPlaceholderUrl() {
            return this.placeholderUrl;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getShowPattern() {
            return this.showPattern;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Remote)) {
                return false;
            }
            Remote remote = (Remote) other;
            return Intrinsics.m123810e(this.url, remote.url) && this.displayPlaceholder == remote.displayPlaceholder && Intrinsics.m123810e(this.placeholderUrl, remote.placeholderUrl) && this.showPattern == remote.showPattern;
        }

        public int hashCode() {
            int iHashCode = ((this.url.hashCode() * 31) + Boolean.hashCode(this.displayPlaceholder)) * 31;
            String str = this.placeholderUrl;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.showPattern);
        }

        @NotNull
        public String toString() {
            return "Remote(url=" + this.url + ", displayPlaceholder=" + this.displayPlaceholder + ", placeholderUrl=" + this.placeholderUrl + ", showPattern=" + this.showPattern + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Remote(@NotNull String url, boolean z14, String str, boolean z15) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.displayPlaceholder = z14;
            this.placeholderUrl = str;
            this.showPattern = z15;
        }
    }

    public /* synthetic */ AbstractC62206h(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC62206h() {
    }
}
