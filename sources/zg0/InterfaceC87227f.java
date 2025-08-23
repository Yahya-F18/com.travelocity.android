package zg0;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import io.ably.lib.transport.Defaults;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import org.jetbrains.annotations.NotNull;

/* compiled from: RumMonitor.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J7\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H&¢\u0006\u0004\b\b\u0010\tJ/\u0010\n\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H&¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H&¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H&¢\u0006\u0004\b\u0010\u0010\u000fJ7\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H&¢\u0006\u0004\b\u0011\u0010\u000fJ?\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H&¢\u0006\u0004\b\u0015\u0010\u0016JI\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H&¢\u0006\u0004\b\u001d\u0010\u001eJQ\u0010$\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H&¢\u0006\u0004\b$\u0010%J?\u0010&\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H&¢\u0006\u0004\b&\u0010'J?\u0010)\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010!\u001a\u00020 2\b\u0010(\u001a\u0004\u0018\u00010\u00032\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H&¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b+\u0010,J#\u0010.\u001a\u00020\u00072\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005H&¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\b\u00100\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0003H&¢\u0006\u0004\b3\u0010,J\u001d\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H&¢\u0006\u0004\b4\u00105J\u0011\u00107\u001a\u0004\u0018\u000106H&¢\u0006\u0004\b7\u00108¨\u00069"}, m122960d2 = {"Lzg0/f;", "", Element.JSON_PROPERTY_KEY, "", "name", "", C20314k.a.f69536h, "", "w", "(Ljava/lang/Object;Ljava/lang/String;Ljava/util/Map;)V", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;Ljava/util/Map;)V", "Lzg0/c;", "type", "y", "(Lzg0/c;Ljava/lang/String;Ljava/util/Map;)V", "q", Defaults.ABLY_VERSION_PARAM, "Lzg0/j;", "method", "url", "r", "(Ljava/lang/String;Lzg0/j;Ljava/lang/String;Ljava/util/Map;)V", "", "statusCode", "", "size", "Lzg0/i;", "kind", "d", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Lzg0/i;Ljava/util/Map;)V", GrowthMobileProviderImpl.MESSAGE, "Lzg0/e;", "source", "", "throwable", "s", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lzg0/e;Ljava/lang/Throwable;Ljava/util/Map;)V", "b", "(Ljava/lang/String;Lzg0/e;Ljava/lang/Throwable;Ljava/util/Map;)V", "stacktrace", "n", "(Ljava/lang/String;Lzg0/e;Ljava/lang/String;Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)V", "featureFlags", "p", "(Ljava/util/Map;)V", "value", "addAttribute", "(Ljava/lang/String;Ljava/lang/Object;)V", "removeAttribute", "getAttributes", "()Ljava/util/Map;", "Lzg0/l;", "m", "()Lzg0/l;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: zg0.f */
/* loaded from: classes17.dex */
public interface InterfaceC87227f {

    /* compiled from: RumMonitor.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: zg0.f$a */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static /* synthetic */ void m274036a(InterfaceC87227f interfaceC87227f, Object obj, Map map, int i14, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopView");
            }
            if ((i14 & 2) != 0) {
                map = C41077t.m123590j();
            }
            interfaceC87227f.mo171564f(obj, map);
        }
    }

    /* renamed from: a */
    void mo171561a(@NotNull String name);

    void addAttribute(@NotNull String key, Object value);

    /* renamed from: b */
    void mo171562b(@NotNull String message, @NotNull EnumC87226e source, Throwable throwable, @NotNull Map<String, ? extends Object> attributes);

    /* renamed from: d */
    void mo171563d(@NotNull String key, Integer statusCode, Long size, @NotNull EnumC87230i kind, @NotNull Map<String, ? extends Object> attributes);

    /* renamed from: f */
    void mo171564f(@NotNull Object key, @NotNull Map<String, ? extends Object> attributes);

    @NotNull
    Map<String, Object> getAttributes();

    /* renamed from: m */
    /* synthetic */ C87233l mo171565m();

    /* renamed from: n */
    void mo171566n(@NotNull String message, @NotNull EnumC87226e source, String stacktrace, @NotNull Map<String, ? extends Object> attributes);

    /* renamed from: p */
    void mo171567p(@NotNull Map<String, ? extends Object> featureFlags);

    /* renamed from: q */
    void mo171568q(@NotNull EnumC87224c type, @NotNull String name, @NotNull Map<String, ? extends Object> attributes);

    /* renamed from: r */
    void mo171569r(@NotNull String key, @NotNull EnumC87231j method, @NotNull String url, @NotNull Map<String, ? extends Object> attributes);

    void removeAttribute(@NotNull String key);

    /* renamed from: s */
    void mo171570s(@NotNull String key, Integer statusCode, @NotNull String message, @NotNull EnumC87226e source, @NotNull Throwable throwable, @NotNull Map<String, ? extends Object> attributes);

    /* renamed from: v */
    void mo171571v(@NotNull EnumC87224c type, @NotNull String name, @NotNull Map<String, ? extends Object> attributes);

    /* renamed from: w */
    void mo171572w(@NotNull Object key, @NotNull String name, @NotNull Map<String, ? extends Object> attributes);

    /* renamed from: y */
    void mo171573y(@NotNull EnumC87224c type, @NotNull String name, @NotNull Map<String, ? extends Object> attributes);
}
