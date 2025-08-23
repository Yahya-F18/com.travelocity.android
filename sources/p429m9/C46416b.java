package p429m9;

import android.net.Uri;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p469o9.C57182m;
import p615t9.C71915m;

/* compiled from: FileUriMapper.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lm9/b;", "Lm9/d;", "Landroid/net/Uri;", "Ljava/io/File;", "<init>", "()V", "data", "Lo9/m;", UrlParamsAndKeys.optionsParam, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/net/Uri;Lo9/m;)Ljava/io/File;", "", "b", "(Landroid/net/Uri;)Z", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m9.b */
/* loaded from: classes12.dex */
public final class C46416b implements InterfaceC46418d<Uri, File> {
    /* renamed from: b */
    public final boolean m146228b(Uri data) {
        String scheme;
        if (!C71915m.m224475q(data) && ((scheme = data.getScheme()) == null || Intrinsics.m123810e(scheme, "file"))) {
            String path = data.getPath();
            if (path == null) {
                path = "";
            }
            if (StringsKt.m130308X0(path, '/', false, 2, null) && C71915m.m224466h(data) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // p429m9.InterfaceC46418d
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public File mo146226a(@NotNull Uri data, @NotNull C57182m options) {
        if (!m146228b(data)) {
            return null;
        }
        if (!Intrinsics.m123810e(data.getScheme(), "file")) {
            return new File(data.toString());
        }
        String path = data.getPath();
        if (path != null) {
            return new File(path);
        }
        return null;
    }
}
