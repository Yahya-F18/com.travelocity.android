package uq3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56356q;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;

/* compiled from: SerializationStrategyConverter.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002B%\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Luq3/d;", "T", "Lretrofit2/Converter;", "Lokhttp3/RequestBody;", "Lokhttp3/MediaType;", "contentType", "Lnw3/q;", "saver", "Luq3/e;", "serializer", "<init>", "(Lokhttp3/MediaType;Lnw3/q;Luq3/e;)V", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Lokhttp3/RequestBody;", "Lokhttp3/MediaType;", "b", "Lnw3/q;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Luq3/e;", "retrofit2-kotlinx-serialization-converter"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: uq3.d */
/* loaded from: classes11.dex */
public final class C76245d<T> implements Converter<T, RequestBody> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final MediaType contentType;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC56356q<T> saver;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC76246e serializer;

    /* JADX WARN: Multi-variable type inference failed */
    public C76245d(@NotNull MediaType contentType, @NotNull InterfaceC56356q<? super T> saver, @NotNull AbstractC76246e serializer) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(saver, "saver");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.contentType = contentType;
        this.saver = saver;
        this.serializer = serializer;
    }

    @Override // retrofit2.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody convert(T value) {
        return this.serializer.mo238857d(this.contentType, this.saver, value);
    }
}
