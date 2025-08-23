package tw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56341c;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;
import sw3.C70104d0;

/* compiled from: TreeJsonDecoder.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"T", "Lsw3/b;", "", "discriminator", "Lsw3/d0;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lnw3/c;", "deserializer", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsw3/b;Ljava/lang/String;Lsw3/d0;Lnw3/c;)Ljava/lang/Object;", "kotlinx-serialization-json"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.r0 */
/* loaded from: classes11.dex */
public final class C74354r0 {
    /* renamed from: a */
    public static final <T> T m234282a(@NotNull AbstractC70099b abstractC70099b, @NotNull String discriminator, @NotNull C70104d0 element, @NotNull InterfaceC56341c<? extends T> deserializer) {
        Intrinsics.checkNotNullParameter(abstractC70099b, "<this>");
        Intrinsics.checkNotNullParameter(discriminator, "discriminator");
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) new C74322b0(abstractC70099b, element, discriminator, deserializer.getDescriptor()).mo196944o(deserializer);
    }
}
