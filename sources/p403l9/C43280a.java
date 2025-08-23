package p403l9;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p469o9.C57182m;

/* compiled from: FileKeyer.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ll9/a;", "Ll9/b;", "Ljava/io/File;", "", "addLastModifiedToFileCacheKey", "<init>", "(Z)V", "data", "Lo9/m;", UrlParamsAndKeys.optionsParam, "", "b", "(Ljava/io/File;Lo9/m;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l9.a */
/* loaded from: classes12.dex */
public final class C43280a implements InterfaceC43281b<File> {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean addLastModifiedToFileCacheKey;

    public C43280a(boolean z14) {
        this.addLastModifiedToFileCacheKey = z14;
    }

    @Override // p403l9.InterfaceC43281b
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String mo136568a(@NotNull File data, @NotNull C57182m options) {
        if (!this.addLastModifiedToFileCacheKey) {
            return data.getPath();
        }
        return data.getPath() + ':' + data.lastModified();
    }
}
