package kotlin.p385io.path;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.nio.file.FileVisitOption;
import java.nio.file.LinkOption;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import org.jetbrains.annotations.NotNull;

/* compiled from: PathTreeWalk.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, m122960d2 = {"Lkotlin/io/path/LinkFollowing;", "", "<init>", "()V", "", "followLinks", "", "Ljava/nio/file/LinkOption;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)[Ljava/nio/file/LinkOption;", "", "Ljava/nio/file/FileVisitOption;", "b", "(Z)Ljava/util/Set;", "[Ljava/nio/file/LinkOption;", "nofollowLinkOption", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "followLinkOption", "d", "Ljava/util/Set;", "nofollowVisitOption", "e", "followVisitOption", "kotlin-stdlib-jdk7"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class LinkFollowing {

    /* renamed from: a */
    @NotNull
    public static final LinkFollowing f160265a = new LinkFollowing();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final LinkOption[] nofollowLinkOption = {LinkOption.NOFOLLOW_LINKS};

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final LinkOption[] followLinkOption = new LinkOption[0];

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Set<FileVisitOption> nofollowVisitOption = C41081x.m123629e();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Set<FileVisitOption> followVisitOption = C41080w.m123628d(FileVisitOption.FOLLOW_LINKS);

    private LinkFollowing() {
    }

    @NotNull
    /* renamed from: a */
    public final LinkOption[] m123741a(boolean followLinks) {
        return followLinks ? followLinkOption : nofollowLinkOption;
    }

    @NotNull
    /* renamed from: b */
    public final Set<FileVisitOption> m123742b(boolean followLinks) {
        return followLinks ? followVisitOption : nofollowVisitOption;
    }
}
