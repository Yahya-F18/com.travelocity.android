package qr2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UisPrimeData.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m122960d2 = {"Lqr2/f;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lqr2/f$a;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qr2.f */
/* loaded from: classes2.dex */
public abstract class AbstractC62980f {

    /* compiled from: UisPrimeData.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lqr2/f$a;", "Lqr2/f;", "", "videoExpanded", "Lqr2/a;", "videoType", "<init>", "(Ljava/lang/Boolean;Lqr2/a;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getVideoExpanded", "()Ljava/lang/Boolean;", "b", "Lqr2/a;", "getVideoType", "()Lqr2/a;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qr2.f$a, reason: from toString */
    public static final /* data */ class Video extends AbstractC62980f {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Boolean videoExpanded;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EnumC62975a videoType;

        /* JADX WARN: Multi-variable type inference failed */
        public Video() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a */
        public String m196016a() {
            return "video";
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Video)) {
                return false;
            }
            Video video = (Video) other;
            return Intrinsics.m123810e(this.videoExpanded, video.videoExpanded) && this.videoType == video.videoType;
        }

        public int hashCode() {
            Boolean bool = this.videoExpanded;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            EnumC62975a enumC62975a = this.videoType;
            return iHashCode + (enumC62975a != null ? enumC62975a.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Video(videoExpanded=" + this.videoExpanded + ", videoType=" + this.videoType + ")";
        }

        public /* synthetic */ Video(Boolean bool, EnumC62975a enumC62975a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : bool, (i14 & 2) != 0 ? null : enumC62975a);
        }

        public Video(Boolean bool, EnumC62975a enumC62975a) {
            super(null);
            this.videoExpanded = bool;
            this.videoType = enumC62975a;
        }
    }

    public /* synthetic */ AbstractC62980f(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC62980f() {
    }
}
