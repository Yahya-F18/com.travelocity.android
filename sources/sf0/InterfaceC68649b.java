package sf0;

import bi0.EnumC6596d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Set;
import kotlin.Metadata;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: FirstPartyHostHeaderTypeResolver.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lsf0/b;", "", "Lokhttp3/HttpUrl;", "url", "", "d", "(Lokhttp3/HttpUrl;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Z", "", "Lbi0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lokhttp3/HttpUrl;)Ljava/util/Set;", "b", "()Ljava/util/Set;", "isEmpty", "()Z", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: sf0.b */
/* loaded from: classes17.dex */
public interface InterfaceC68649b {
    @NotNull
    /* renamed from: a */
    Set<EnumC6596d> mo214613a(@NotNull HttpUrl url);

    @NotNull
    /* renamed from: b */
    Set<EnumC6596d> mo214614b();

    /* renamed from: c */
    boolean mo214615c(@NotNull String url);

    /* renamed from: d */
    boolean mo214616d(@NotNull HttpUrl url);

    boolean isEmpty();
}
