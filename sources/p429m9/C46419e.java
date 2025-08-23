package p429m9;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p469o9.C57182m;

/* compiled from: ResourceIntMapper.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u0006\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lm9/e;", "Lm9/d;", "", "Landroid/net/Uri;", "<init>", "()V", "data", "Lo9/m;", UrlParamsAndKeys.optionsParam, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILo9/m;)Landroid/net/Uri;", "Landroid/content/Context;", "context", "", "b", "(ILandroid/content/Context;)Z", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m9.e */
/* loaded from: classes12.dex */
public final class C46419e implements InterfaceC46418d<Integer, Uri> {
    @Override // p429m9.InterfaceC46418d
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Uri mo146226a(Integer num, C57182m c57182m) {
        return m146232c(num.intValue(), c57182m);
    }

    /* renamed from: b */
    public final boolean m146231b(int data, Context context) {
        try {
            return context.getResources().getResourceEntryName(data) != null;
        } catch (Resources.NotFoundException unused) {
            return false;
        }
    }

    /* renamed from: c */
    public Uri m146232c(int data, @NotNull C57182m options) {
        if (!m146231b(data, options.getContext())) {
            return null;
        }
        Uri uri = Uri.parse("android.resource://" + options.getContext().getPackageName() + '/' + data);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        return uri;
    }
}
