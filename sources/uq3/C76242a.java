package uq3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56341c;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;

/* compiled from: DeserializationStrategyConverter.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Luq3/a;", "T", "Lretrofit2/Converter;", "Lokhttp3/ResponseBody;", "Lnw3/c;", "loader", "Luq3/e;", "serializer", "<init>", "(Lnw3/c;Luq3/e;)V", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lokhttp3/ResponseBody;)Ljava/lang/Object;", "Lnw3/c;", "b", "Luq3/e;", "retrofit2-kotlinx-serialization-converter"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: uq3.a */
/* loaded from: classes11.dex */
public final class C76242a<T> implements Converter<ResponseBody, T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC56341c<T> loader;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC76246e serializer;

    /* JADX WARN: Multi-variable type inference failed */
    public C76242a(@NotNull InterfaceC56341c<? extends T> loader, @NotNull AbstractC76246e serializer) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.loader = loader;
        this.serializer = serializer;
    }

    @Override // retrofit2.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public T convert(@NotNull ResponseBody value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (T) this.serializer.mo238854a(this.loader, value);
    }
}
