package s30;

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

/* compiled from: DateTimeFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/t;", "Lma/a;", "Ls30/s;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/s;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/s;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.t */
/* loaded from: classes16.dex */
public final class C67694t implements InterfaceC46460a<DateTimeFragment> {

    /* renamed from: a */
    @NotNull
    public static final C67694t f270715a = new C67694t();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("day", "hour", "minute", "month", "second", "year");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DateTimeFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        Integer numFromJson3 = null;
        Integer numFromJson4 = null;
        Integer numFromJson5 = null;
        Integer numFromJson6 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                numFromJson2 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                numFromJson3 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                numFromJson4 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                numFromJson5 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                numFromJson6 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            }
        }
        if (numFromJson == null) {
            C46471f.m146418a(reader, "day");
            throw new KotlinNothingValueException();
        }
        int iIntValue = numFromJson.intValue();
        if (numFromJson2 == null) {
            C46471f.m146418a(reader, "hour");
            throw new KotlinNothingValueException();
        }
        int iIntValue2 = numFromJson2.intValue();
        if (numFromJson3 == null) {
            C46471f.m146418a(reader, "minute");
            throw new KotlinNothingValueException();
        }
        int iIntValue3 = numFromJson3.intValue();
        if (numFromJson4 == null) {
            C46471f.m146418a(reader, "month");
            throw new KotlinNothingValueException();
        }
        int iIntValue4 = numFromJson4.intValue();
        if (numFromJson5 == null) {
            C46471f.m146418a(reader, "second");
            throw new KotlinNothingValueException();
        }
        int iIntValue5 = numFromJson5.intValue();
        if (numFromJson6 != null) {
            return new DateTimeFragment(iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, numFromJson6.intValue());
        }
        C46471f.m146418a(reader, "year");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DateTimeFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("day");
        InterfaceC46460a<Integer> interfaceC46460a = C46463b.f186408b;
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getDay()));
        writer.mo193593r0("hour");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getHour()));
        writer.mo193593r0("minute");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMinute()));
        writer.mo193593r0("month");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMonth()));
        writer.mo193593r0("second");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getSecond()));
        writer.mo193593r0("year");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getYear()));
    }
}
