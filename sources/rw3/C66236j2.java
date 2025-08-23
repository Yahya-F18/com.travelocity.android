package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61524m;
import pw3.C61521j;
import pw3.InterfaceC61517f;

/* compiled from: PluginGeneratedSerialDescriptor.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lpw3/f;", "", "typeParams", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpw3/f;[Lpw3/f;)I", "kotlinx-serialization-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw3.j2 */
/* loaded from: classes11.dex */
public final class C66236j2 {
    /* renamed from: a */
    public static final int m207748a(@NotNull InterfaceC61517f interfaceC61517f, @NotNull InterfaceC61517f[] typeParams) {
        Intrinsics.checkNotNullParameter(interfaceC61517f, "<this>");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        int iHashCode = (interfaceC61517f.getSerialName().hashCode() * 31) + Arrays.hashCode(typeParams);
        Iterable<InterfaceC61517f> iterableM192125a = C61521j.m192125a(interfaceC61517f);
        Iterator<InterfaceC61517f> it = iterableM192125a.iterator();
        int iHashCode2 = 1;
        int i14 = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i15 = i14 * 31;
            String serialName = it.next().getSerialName();
            if (serialName != null) {
                iHashCode3 = serialName.hashCode();
            }
            i14 = i15 + iHashCode3;
        }
        Iterator<InterfaceC61517f> it4 = iterableM192125a.iterator();
        while (it4.hasNext()) {
            int i16 = iHashCode2 * 31;
            AbstractC61524m abstractC61524mMo192113h = it4.next().mo192113h();
            iHashCode2 = i16 + (abstractC61524mMo192113h != null ? abstractC61524mMo192113h.hashCode() : 0);
        }
        return (((iHashCode * 31) + i14) * 31) + iHashCode2;
    }
}
