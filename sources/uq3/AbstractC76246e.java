package uq3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.C56364y;
import nw3.InterfaceC56341c;
import nw3.InterfaceC56342c0;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56353n;
import nw3.InterfaceC56356q;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* compiled from: Serializer.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0011\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u00042\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u000f\u001a\u00028\u0000H&¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u0082\u0001\u0001\u001c¨\u0006\u001d"}, m122960d2 = {"Luq3/e;", "", "<init>", "()V", "T", "Lnw3/c;", "loader", "Lokhttp3/ResponseBody;", "body", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnw3/c;Lokhttp3/ResponseBody;)Ljava/lang/Object;", "Lokhttp3/MediaType;", "contentType", "Lnw3/q;", "saver", "value", "Lokhttp3/RequestBody;", "d", "(Lokhttp3/MediaType;Lnw3/q;Ljava/lang/Object;)Lokhttp3/RequestBody;", "Ljava/lang/reflect/Type;", "type", "Lnw3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/reflect/Type;)Lnw3/d;", "Lnw3/n;", "b", "()Lnw3/n;", "format", "Luq3/e$a;", "retrofit2-kotlinx-serialization-converter"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: uq3.e */
/* loaded from: classes11.dex */
public abstract class AbstractC76246e {

    /* compiled from: Serializer.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0013\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Luq3/e$a;", "Luq3/e;", "Lnw3/c0;", "format", "<init>", "(Lnw3/c0;)V", "T", "Lnw3/c;", "loader", "Lokhttp3/ResponseBody;", "body", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnw3/c;Lokhttp3/ResponseBody;)Ljava/lang/Object;", "Lokhttp3/MediaType;", "contentType", "Lnw3/q;", "saver", "value", "Lokhttp3/RequestBody;", "d", "(Lokhttp3/MediaType;Lnw3/q;Ljava/lang/Object;)Lokhttp3/RequestBody;", "Lnw3/c0;", "e", "()Lnw3/c0;", "retrofit2-kotlinx-serialization-converter"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: uq3.e$a */
    public static final class a extends AbstractC76246e {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC56342c0 format;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull InterfaceC56342c0 format) {
            super(null);
            Intrinsics.checkNotNullParameter(format, "format");
            this.format = format;
        }

        @Override // uq3.AbstractC76246e
        /* renamed from: a */
        public <T> T mo238854a(@NotNull InterfaceC56341c<? extends T> loader, @NotNull ResponseBody body) throws IOException {
            Intrinsics.checkNotNullParameter(loader, "loader");
            Intrinsics.checkNotNullParameter(body, "body");
            String strString = body.string();
            Intrinsics.checkNotNullExpressionValue(strString, "body.string()");
            return (T) mo238855b().mo175548b(loader, strString);
        }

        @Override // uq3.AbstractC76246e
        @NotNull
        /* renamed from: d */
        public <T> RequestBody mo238857d(@NotNull MediaType contentType, @NotNull InterfaceC56356q<? super T> saver, T value) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            Intrinsics.checkNotNullParameter(saver, "saver");
            RequestBody requestBodyCreate = RequestBody.create(contentType, mo238855b().mo175549c(saver, value));
            Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(contentType, string)");
            return requestBodyCreate;
        }

        @Override // uq3.AbstractC76246e
        @NotNull
        /* renamed from: e, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC56342c0 mo238855b() {
            return this.format;
        }
    }

    public /* synthetic */ AbstractC76246e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a */
    public abstract <T> T mo238854a(@NotNull InterfaceC56341c<? extends T> loader, @NotNull ResponseBody body);

    @NotNull
    /* renamed from: b */
    public abstract InterfaceC56353n mo238855b();

    @NotNull
    /* renamed from: c */
    public final InterfaceC56343d<Object> m238856c(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return C56364y.m175581b(mo238855b().getSerializersModule(), type);
    }

    @NotNull
    /* renamed from: d */
    public abstract <T> RequestBody mo238857d(@NotNull MediaType contentType, @NotNull InterfaceC56356q<? super T> saver, T value);

    public AbstractC76246e() {
    }
}
