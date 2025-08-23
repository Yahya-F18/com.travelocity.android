package nh0;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import eh0.ResourceTiming;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import org.jetbrains.annotations.NotNull;
import wh0.C79469a;
import zg0.EnumC87226e;
import zg0.EnumC87230i;
import zg0.EnumC87231j;
import zg0.InterfaceC87227f;

/* compiled from: AdvancedNetworkRumMonitor.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H'¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0012H'¢\u0006\u0004\b\u0014\u0010\u0015JI\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0012H'¢\u0006\u0004\b\u001c\u0010\u001dJQ\u0010#\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0012H'¢\u0006\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lnh0/a;", "Lzg0/f;", "", Element.JSON_PROPERTY_KEY, "", "t", "(Ljava/lang/Object;)V", "Leh0/a;", "timing", "A", "(Ljava/lang/Object;Leh0/a;)V", "h", "()V", "Lwh0/a;", "Lzg0/j;", "method", "", "url", "", C20314k.a.f69536h, "e", "(Lwh0/a;Lzg0/j;Ljava/lang/String;Ljava/util/Map;)V", "", "statusCode", "", "size", "Lzg0/i;", "kind", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwh0/a;Ljava/lang/Integer;Ljava/lang/Long;Lzg0/i;Ljava/util/Map;)V", GrowthMobileProviderImpl.MESSAGE, "Lzg0/e;", "source", "", "throwable", "o", "(Lwh0/a;Ljava/lang/Integer;Ljava/lang/String;Lzg0/e;Ljava/lang/Throwable;Ljava/util/Map;)V", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: nh0.a */
/* loaded from: classes17.dex */
public interface InterfaceC55127a extends InterfaceC87227f {

    /* compiled from: AdvancedNetworkRumMonitor.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: nh0.a$a */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static /* synthetic */ void m171535a(InterfaceC55127a interfaceC55127a, C79469a c79469a, EnumC87231j enumC87231j, String str, Map map, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startResource");
            }
            if ((i14 & 8) != 0) {
                map = C41077t.m123590j();
            }
            interfaceC55127a.mo171531e(c79469a, enumC87231j, str, map);
        }
    }

    /* renamed from: A */
    void mo171529A(@NotNull Object key, @NotNull ResourceTiming timing);

    /* renamed from: c */
    void mo171530c(@NotNull C79469a key, Integer statusCode, Long size, @NotNull EnumC87230i kind, @NotNull Map<String, ? extends Object> attributes);

    /* renamed from: e */
    void mo171531e(@NotNull C79469a key, @NotNull EnumC87231j method, @NotNull String url, @NotNull Map<String, ? extends Object> attributes);

    /* renamed from: h */
    void mo171532h();

    /* renamed from: o */
    void mo171533o(@NotNull C79469a key, Integer statusCode, @NotNull String message, @NotNull EnumC87226e source, @NotNull Throwable throwable, @NotNull Map<String, ? extends Object> attributes);

    /* renamed from: t */
    void mo171534t(@NotNull Object key);
}
