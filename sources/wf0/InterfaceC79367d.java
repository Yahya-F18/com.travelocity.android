package wf0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FileOrchestrator.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH'¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0004H'¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwf0/d;", "", "", "forceNewFile", "Ljava/io/File;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)Ljava/io/File;", "", "excludeFiles", "g", "(Ljava/util/Set;)Ljava/io/File;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/io/File;", "file", "b", "(Ljava/io/File;)Ljava/io/File;", "", "d", "()I", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: wf0.d */
/* loaded from: classes17.dex */
public interface InterfaceC79367d {

    /* compiled from: FileOrchestrator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: wf0.d$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ File m250212a(InterfaceC79367d interfaceC79367d, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWritableFile");
            }
            if ((i14 & 1) != 0) {
                z14 = false;
            }
            return interfaceC79367d.mo250208c(z14);
        }
    }

    @NotNull
    /* renamed from: a */
    List<File> mo250206a();

    /* renamed from: b */
    File mo250207b(@NotNull File file);

    /* renamed from: c */
    File mo250208c(boolean forceNewFile);

    /* renamed from: d */
    int mo250209d();

    /* renamed from: f */
    File mo250210f();

    /* renamed from: g */
    File mo250211g(@NotNull Set<? extends File> excludeFiles);
}
