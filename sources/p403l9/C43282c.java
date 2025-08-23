package p403l9;

import android.net.Uri;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p469o9.C57182m;
import p615t9.C71915m;

/* compiled from: UriKeyer.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ll9/c;", "Ll9/b;", "Landroid/net/Uri;", "<init>", "()V", "data", "Lo9/m;", UrlParamsAndKeys.optionsParam, "", "b", "(Landroid/net/Uri;Lo9/m;)Ljava/lang/String;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l9.c */
/* loaded from: classes12.dex */
public final class C43282c implements InterfaceC43281b<Uri> {
    @Override // p403l9.InterfaceC43281b
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String mo136568a(@NotNull Uri data, @NotNull C57182m options) {
        if (!Intrinsics.m123810e(data.getScheme(), "android.resource")) {
            return data.toString();
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(data);
        sb4.append('-');
        sb4.append(C71915m.m224469k(options.getContext().getResources().getConfiguration()));
        return sb4.toString();
    }
}
