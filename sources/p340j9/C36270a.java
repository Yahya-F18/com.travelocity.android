package p340j9;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.util.AgentHeaderCreator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29139e;
import p283h9.C31550a;
import p283h9.C31568s;
import p283h9.EnumC31553d;
import p340j9.InterfaceC36277h;
import p469o9.C57182m;
import p615t9.C71915m;

/* compiled from: AssetUriFetcher.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m122960d2 = {"Lj9/a;", "Lj9/h;", "Landroid/net/Uri;", "data", "Lo9/m;", UrlParamsAndKeys.optionsParam, "<init>", "(Landroid/net/Uri;Lo9/m;)V", "Lj9/g;", "fetch", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/net/Uri;", "b", "Lo9/m;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: j9.a */
/* loaded from: classes12.dex */
public final class C36270a implements InterfaceC36277h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Uri data;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C57182m options;

    /* compiled from: AssetUriFetcher.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lj9/a$a;", "Lj9/h$a;", "Landroid/net/Uri;", "<init>", "()V", "data", "Lo9/m;", UrlParamsAndKeys.optionsParam, "Lg9/e;", "imageLoader", "Lj9/h;", "b", "(Landroid/net/Uri;Lo9/m;Lg9/e;)Lj9/h;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: j9.a$a */
    public static final class a implements InterfaceC36277h.a<Uri> {
        @Override // p340j9.InterfaceC36277h.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC36277h mo108466a(@NotNull Uri data, @NotNull C57182m options, @NotNull InterfaceC29139e imageLoader) {
            if (C71915m.m224475q(data)) {
                return new C36270a(data, options);
            }
            return null;
        }
    }

    public C36270a(@NotNull Uri uri, @NotNull C57182m c57182m) {
        this.data = uri;
        this.options = c57182m;
    }

    @Override // p340j9.InterfaceC36277h
    public Object fetch(@NotNull Continuation<? super AbstractC36276g> continuation) {
        String strE0 = CollectionsKt.m123302E0(CollectionsKt.m123343m0(this.data.getPathSegments(), 1), AgentHeaderCreator.AGENT_DIVIDER, null, null, 0, null, null, 62, null);
        return new C36281l(C31568s.m93788b(Okio.buffer(Okio.source(this.options.getContext().getAssets().open(strE0))), this.options.getContext(), new C31550a(strE0)), C71915m.m224468j(MimeTypeMap.getSingleton(), strE0), EnumC31553d.DISK);
    }
}
