package p813zj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingRangeTextCharacteristicsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/n6;", "Lma/a;", "Lzj/l6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/l6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/l6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.n6 */
/* loaded from: classes13.dex */
public final class C87698n6 implements InterfaceC46460a<ShoppingRangeTextCharacteristics> {

    /* renamed from: a */
    @NotNull
    public static final C87698n6 f363150a = new C87698n6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("labels", "max", "maxLabel", "min", "minLabel", "step");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingRangeTextCharacteristics fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Integer num;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        List list = null;
        Integer numFromJson2 = null;
        String strFromJson = null;
        Integer numFromJson3 = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                num = numFromJson;
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C87683m6.f363030a, false, 1, null))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                num = numFromJson;
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                num = numFromJson;
                numFromJson2 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                num = numFromJson;
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                num = numFromJson;
                numFromJson3 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            }
            numFromJson = num;
        }
        Integer num2 = numFromJson;
        if (num2 == null) {
            C46471f.m146418a(reader, "max");
            throw new KotlinNothingValueException();
        }
        Integer num3 = numFromJson2;
        int iIntValue = num2.intValue();
        if (strFromJson == null) {
            C46471f.m146418a(reader, "maxLabel");
            throw new KotlinNothingValueException();
        }
        if (num3 == null) {
            C46471f.m146418a(reader, "min");
            throw new KotlinNothingValueException();
        }
        Integer num4 = numFromJson3;
        int iIntValue2 = num3.intValue();
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "minLabel");
            throw new KotlinNothingValueException();
        }
        if (num4 != null) {
            return new ShoppingRangeTextCharacteristics(list, iIntValue, strFromJson, iIntValue2, strFromJson2, num4.intValue());
        }
        C46471f.m146418a(reader, "step");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingRangeTextCharacteristics value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("labels");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C87683m6.f363030a, false, 1, null))).toJson(writer, customScalarAdapters, value.m275601a());
        writer.mo193593r0("max");
        InterfaceC46460a<Integer> interfaceC46460a = C46463b.f186408b;
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMax()));
        writer.mo193593r0("maxLabel");
        InterfaceC46460a<String> interfaceC46460a2 = C46463b.f186407a;
        interfaceC46460a2.toJson(writer, customScalarAdapters, value.getMaxLabel());
        writer.mo193593r0("min");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMin()));
        writer.mo193593r0("minLabel");
        interfaceC46460a2.toJson(writer, customScalarAdapters, value.getMinLabel());
        writer.mo193593r0("step");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getStep()));
    }
}
