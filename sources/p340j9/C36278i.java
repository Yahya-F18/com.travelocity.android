package p340j9;

import android.webkit.MimeTypeMap;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gu3.C30752e;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okio.Path;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29139e;
import p283h9.C31568s;
import p283h9.EnumC31553d;
import p340j9.InterfaceC36277h;
import p469o9.C57182m;

/* compiled from: FileFetcher.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m122960d2 = {"Lj9/i;", "Lj9/h;", "Ljava/io/File;", "data", "<init>", "(Ljava/io/File;)V", "Lj9/g;", "fetch", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/io/File;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: j9.i */
/* loaded from: classes12.dex */
public final class C36278i implements InterfaceC36277h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final File data;

    /* compiled from: FileFetcher.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lj9/i$a;", "Lj9/h$a;", "Ljava/io/File;", "<init>", "()V", "data", "Lo9/m;", UrlParamsAndKeys.optionsParam, "Lg9/e;", "imageLoader", "Lj9/h;", "b", "(Ljava/io/File;Lo9/m;Lg9/e;)Lj9/h;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: j9.i$a */
    public static final class a implements InterfaceC36277h.a<File> {
        @Override // p340j9.InterfaceC36277h.a
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC36277h mo108466a(@NotNull File data, @NotNull C57182m options, @NotNull InterfaceC29139e imageLoader) {
            return new C36278i(data);
        }
    }

    public C36278i(@NotNull File file) {
        this.data = file;
    }

    @Override // p340j9.InterfaceC36277h
    public Object fetch(@NotNull Continuation<? super AbstractC36276g> continuation) {
        return new C36281l(C31568s.m93790d(Path.Companion.get$default(Path.INSTANCE, this.data, false, 1, (Object) null), null, null, null, 14, null), MimeTypeMap.getSingleton().getMimeTypeFromExtension(C30752e.m91804p(this.data)), EnumC31553d.DISK);
    }
}
