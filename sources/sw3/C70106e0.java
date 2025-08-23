package sw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JsonElementBuilders.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000b\u0010\fR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lsw3/e0;", "", "<init>", "()V", "", Element.JSON_PROPERTY_KEY, "Lsw3/i;", ModuleResponse.JSON_PROPERTY_ELEMENT, "b", "(Ljava/lang/String;Lsw3/i;)Lsw3/i;", "Lsw3/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsw3/d0;", "", "Ljava/util/Map;", "content", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sw3.e0 */
/* loaded from: classes11.dex */
public final class C70106e0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, AbstractC70113i> content = new LinkedHashMap();

    @PublishedApi
    public C70106e0() {
    }

    @PublishedApi
    @NotNull
    /* renamed from: a */
    public final C70104d0 m218769a() {
        return new C70104d0(this.content);
    }

    /* renamed from: b */
    public final AbstractC70113i m218770b(@NotNull String key, @NotNull AbstractC70113i element) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        return this.content.put(key, element);
    }
}
