package uq3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56342c0;
import okhttp3.MediaType;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;
import uq3.AbstractC76246e;

/* compiled from: Factory.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lnw3/c0;", "Lokhttp3/MediaType;", "contentType", "Lretrofit2/Converter$Factory;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnw3/c0;Lokhttp3/MediaType;)Lretrofit2/Converter$Factory;", "retrofit2-kotlinx-serialization-converter"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
/* renamed from: uq3.c */
/* loaded from: classes11.dex */
public final class C76244c {
    @JvmName
    @NotNull
    /* renamed from: a */
    public static final Converter.Factory m238852a(@NotNull InterfaceC56342c0 interfaceC56342c0, @NotNull MediaType contentType) {
        Intrinsics.checkNotNullParameter(interfaceC56342c0, "<this>");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        return new C76243b(contentType, new AbstractC76246e.a(interfaceC56342c0));
    }
}
