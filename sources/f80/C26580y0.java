package f80;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e80.SharedUIAndroid_UpdateTripItemDatesMutation;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_UpdateTripItemDatesMutation_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lf80/y0;", "Lma/a;", "Le80/o$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Le80/o$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Le80/o$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f80.y0 */
/* loaded from: classes16.dex */
public final class C26580y0 implements InterfaceC46460a<SharedUIAndroid_UpdateTripItemDatesMutation.Data> {

    /* renamed from: a */
    @NotNull
    public static final C26580y0 f96948a = new C26580y0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("updateTripItemDates");

    /* renamed from: c */
    public static final int f96950c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SharedUIAndroid_UpdateTripItemDatesMutation.Data fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        SharedUIAndroid_UpdateTripItemDatesMutation.UpdateTripItemDates eVar = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            eVar = (SharedUIAndroid_UpdateTripItemDatesMutation.UpdateTripItemDates) C46463b.m146340d(C26516a1.f96790a, false, 1, null).fromJson(reader, customScalarAdapters);
        }
        if (eVar != null) {
            return new SharedUIAndroid_UpdateTripItemDatesMutation.Data(eVar);
        }
        C46471f.m146418a(reader, "updateTripItemDates");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SharedUIAndroid_UpdateTripItemDatesMutation.Data value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("updateTripItemDates");
        C46463b.m146340d(C26516a1.f96790a, false, 1, null).toJson(writer, customScalarAdapters, value.getUpdateTripItemDates());
    }
}
