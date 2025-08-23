package p340j9;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29139e;
import p283h9.C31552c;
import p283h9.C31568s;
import p283h9.EnumC31553d;
import p340j9.InterfaceC36277h;
import p469o9.C57182m;
import p509p9.AbstractC59710c;

/* compiled from: ContentUriFetcher.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000e\u0010\rJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, m122960d2 = {"Lj9/d;", "Lj9/h;", "Landroid/net/Uri;", "data", "Lo9/m;", UrlParamsAndKeys.optionsParam, "<init>", "(Landroid/net/Uri;Lo9/m;)V", "Lj9/g;", "fetch", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/net/Uri;)Z", "b", "Landroid/os/Bundle;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroid/os/Bundle;", "Landroid/net/Uri;", "Lo9/m;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j9.d */
/* loaded from: classes12.dex */
public final class C36273d implements InterfaceC36277h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Uri data;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C57182m options;

    /* compiled from: ContentUriFetcher.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lj9/d$a;", "Lj9/h$a;", "Landroid/net/Uri;", "<init>", "()V", "data", "Lo9/m;", UrlParamsAndKeys.optionsParam, "Lg9/e;", "imageLoader", "Lj9/h;", "b", "(Landroid/net/Uri;Lo9/m;Lg9/e;)Lj9/h;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/net/Uri;)Z", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: j9.d$a */
    public static final class a implements InterfaceC36277h.a<Uri> {
        @Override // p340j9.InterfaceC36277h.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC36277h mo108466a(@NotNull Uri data, @NotNull C57182m options, @NotNull InterfaceC29139e imageLoader) {
            if (m108474c(data)) {
                return new C36273d(data, options);
            }
            return null;
        }

        /* renamed from: c */
        public final boolean m108474c(Uri data) {
            return Intrinsics.m123810e(data.getScheme(), "content");
        }
    }

    public C36273d(@NotNull Uri uri, @NotNull C57182m c57182m) {
        this.data = uri;
        this.options = c57182m;
    }

    /* renamed from: a */
    public final boolean m108470a(@NotNull Uri data) {
        return Intrinsics.m123810e(data.getAuthority(), "com.android.contacts") && Intrinsics.m123810e(data.getLastPathSegment(), "display_photo");
    }

    /* renamed from: b */
    public final boolean m108471b(@NotNull Uri data) {
        List<String> pathSegments;
        int size;
        return Intrinsics.m123810e(data.getAuthority(), "media") && (size = (pathSegments = data.getPathSegments()).size()) >= 3 && Intrinsics.m123810e(pathSegments.get(size + (-3)), "audio") && Intrinsics.m123810e(pathSegments.get(size + (-2)), "albums");
    }

    /* renamed from: c */
    public final Bundle m108472c() {
        AbstractC59710c abstractC59710cM186681d = this.options.getSize().m186681d();
        AbstractC59710c.a aVar = abstractC59710cM186681d instanceof AbstractC59710c.a ? (AbstractC59710c.a) abstractC59710cM186681d : null;
        if (aVar != null) {
            int i14 = aVar.px;
            AbstractC59710c abstractC59710cM186680c = this.options.getSize().m186680c();
            AbstractC59710c.a aVar2 = abstractC59710cM186680c instanceof AbstractC59710c.a ? (AbstractC59710c.a) abstractC59710cM186680c : null;
            if (aVar2 != null) {
                int i15 = aVar2.px;
                Bundle bundle = new Bundle(1);
                bundle.putParcelable("android.content.extra.SIZE", new Point(i14, i15));
                return bundle;
            }
        }
        return null;
    }

    @Override // p340j9.InterfaceC36277h
    public Object fetch(@NotNull Continuation<? super AbstractC36276g> continuation) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream;
        ContentResolver contentResolver = this.options.getContext().getContentResolver();
        if (m108470a(this.data)) {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(this.data, "r");
            inputStreamOpenInputStream = assetFileDescriptorOpenAssetFileDescriptor != null ? assetFileDescriptorOpenAssetFileDescriptor.createInputStream() : null;
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to find a contact photo associated with '" + this.data + "'.").toString());
            }
        } else if (m108471b(this.data)) {
            AssetFileDescriptor assetFileDescriptorOpenTypedAssetFile = contentResolver.openTypedAssetFile(this.data, "image/*", m108472c(), null);
            inputStreamOpenInputStream = assetFileDescriptorOpenTypedAssetFile != null ? assetFileDescriptorOpenTypedAssetFile.createInputStream() : null;
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to find a music thumbnail associated with '" + this.data + "'.").toString());
            }
        } else {
            inputStreamOpenInputStream = contentResolver.openInputStream(this.data);
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to open '" + this.data + "'.").toString());
            }
        }
        return new C36281l(C31568s.m93788b(Okio.buffer(Okio.source(inputStreamOpenInputStream)), this.options.getContext(), new C31552c(this.data)), contentResolver.getType(this.data), EnumC31553d.DISK);
    }
}
