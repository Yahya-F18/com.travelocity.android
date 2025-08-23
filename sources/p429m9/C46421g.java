package p429m9;

import android.net.Uri;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p469o9.C57182m;

/* compiled from: StringMapper.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lm9/g;", "Lm9/d;", "", "Landroid/net/Uri;", "<init>", "()V", "data", "Lo9/m;", UrlParamsAndKeys.optionsParam, "b", "(Ljava/lang/String;Lo9/m;)Landroid/net/Uri;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m9.g */
/* loaded from: classes12.dex */
public final class C46421g implements InterfaceC46418d<String, Uri> {
    @Override // p429m9.InterfaceC46418d
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Uri mo146226a(@NotNull String data, @NotNull C57182m options) {
        Uri uri = Uri.parse(data);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        return uri;
    }
}
