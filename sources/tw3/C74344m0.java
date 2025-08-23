package tw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import pw3.InterfaceC61517f;
import sw3.C70116k;

/* compiled from: StreamingJsonEncoder.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u0018\u0010\b\u001a\u00020\u0005*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0018\u0010\t\u001a\u00020\u0005*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0007¨\u0006\n"}, m122960d2 = {"", "Lpw3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Set;", "unsignedNumberDescriptors", "", "b", "(Lpw3/f;)Z", "isUnsignedNumber", "isUnquotedLiteral", "kotlinx-serialization-json"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.m0 */
/* loaded from: classes11.dex */
public final class C74344m0 {

    /* renamed from: a */
    @NotNull
    public static final Set<InterfaceC61517f> f300345a = C41081x.m123634j(C58471a.m182810w(UInt.INSTANCE).getDescriptor(), C58471a.m182811x(ULong.INSTANCE).getDescriptor(), C58471a.m182809v(UByte.INSTANCE).getDescriptor(), C58471a.m182812y(UShort.INSTANCE).getDescriptor());

    /* renamed from: a */
    public static final boolean m234268a(@NotNull InterfaceC61517f interfaceC61517f) {
        Intrinsics.checkNotNullParameter(interfaceC61517f, "<this>");
        return interfaceC61517f.getIsInline() && Intrinsics.m123810e(interfaceC61517f, C70116k.m218808l());
    }

    /* renamed from: b */
    public static final boolean m234269b(@NotNull InterfaceC61517f interfaceC61517f) {
        Intrinsics.checkNotNullParameter(interfaceC61517f, "<this>");
        return interfaceC61517f.getIsInline() && f300345a.contains(interfaceC61517f);
    }
}
