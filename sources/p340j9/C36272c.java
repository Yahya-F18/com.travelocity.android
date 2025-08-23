package p340j9;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29139e;
import p283h9.C31568s;
import p283h9.EnumC31553d;
import p340j9.InterfaceC36277h;
import p469o9.C57182m;

/* compiled from: ByteBufferFetcher.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m122960d2 = {"Lj9/c;", "Lj9/h;", "Ljava/nio/ByteBuffer;", "data", "Lo9/m;", UrlParamsAndKeys.optionsParam, "<init>", "(Ljava/nio/ByteBuffer;Lo9/m;)V", "Lj9/g;", "fetch", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/nio/ByteBuffer;", "b", "Lo9/m;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j9.c */
/* loaded from: classes12.dex */
public final class C36272c implements InterfaceC36277h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ByteBuffer data;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C57182m options;

    /* compiled from: ByteBufferFetcher.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lj9/c$a;", "Lj9/h$a;", "Ljava/nio/ByteBuffer;", "<init>", "()V", "data", "Lo9/m;", UrlParamsAndKeys.optionsParam, "Lg9/e;", "imageLoader", "Lj9/h;", "b", "(Ljava/nio/ByteBuffer;Lo9/m;Lg9/e;)Lj9/h;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: j9.c$a */
    public static final class a implements InterfaceC36277h.a<ByteBuffer> {
        @Override // p340j9.InterfaceC36277h.a
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC36277h mo108466a(@NotNull ByteBuffer data, @NotNull C57182m options, @NotNull InterfaceC29139e imageLoader) {
            return new C36272c(data, options);
        }
    }

    public C36272c(@NotNull ByteBuffer byteBuffer, @NotNull C57182m c57182m) {
        this.data = byteBuffer;
        this.options = c57182m;
    }

    @Override // p340j9.InterfaceC36277h
    public Object fetch(@NotNull Continuation<? super AbstractC36276g> continuation) {
        try {
            Buffer buffer = new Buffer();
            buffer.write(this.data);
            this.data.position(0);
            return new C36281l(C31568s.m93787a(buffer, this.options.getContext()), null, EnumC31553d.MEMORY);
        } catch (Throwable th4) {
            this.data.position(0);
            throw th4;
        }
    }
}
