package sy;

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
import sy.PropertyRatesDateSelectorData;

/* compiled from: PropertyRatesDateSelectorDataImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/in;", "Lma/a;", "Lsy/fn$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/fn$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/fn$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.in */
/* loaded from: classes15.dex */
public final class C70557in implements InterfaceC46460a<PropertyRatesDateSelectorData.Configuration> {

    /* renamed from: a */
    @NotNull
    public static final C70557in f282679a = new C70557in();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("currentDate", "beginDate", "endDate", "stayConstraints");

    /* renamed from: c */
    public static final int f282681c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyRatesDateSelectorData.Configuration fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PropertyRatesDateSelectorData.CurrentDate currentDate = null;
        PropertyRatesDateSelectorData.BeginDate beginDate = null;
        PropertyRatesDateSelectorData.EndDate endDate = null;
        PropertyRatesDateSelectorData.StayConstraints stayConstraints = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                currentDate = (PropertyRatesDateSelectorData.CurrentDate) C46463b.m146340d(C70593jn.f282783a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                beginDate = (PropertyRatesDateSelectorData.BeginDate) C46463b.m146340d(C70521hn.f282494a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                endDate = (PropertyRatesDateSelectorData.EndDate) C46463b.m146340d(C70704mn.f283269a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                stayConstraints = (PropertyRatesDateSelectorData.StayConstraints) C46463b.m146340d(C70778on.f283745a, false, 1, null).fromJson(reader, customScalarAdapters);
            }
        }
        if (currentDate == null) {
            C46471f.m146418a(reader, "currentDate");
            throw new KotlinNothingValueException();
        }
        if (beginDate == null) {
            C46471f.m146418a(reader, "beginDate");
            throw new KotlinNothingValueException();
        }
        if (endDate == null) {
            C46471f.m146418a(reader, "endDate");
            throw new KotlinNothingValueException();
        }
        if (stayConstraints != null) {
            return new PropertyRatesDateSelectorData.Configuration(currentDate, beginDate, endDate, stayConstraints);
        }
        C46471f.m146418a(reader, "stayConstraints");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyRatesDateSelectorData.Configuration value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("currentDate");
        C46463b.m146340d(C70593jn.f282783a, false, 1, null).toJson(writer, customScalarAdapters, value.getCurrentDate());
        writer.mo193593r0("beginDate");
        C46463b.m146340d(C70521hn.f282494a, false, 1, null).toJson(writer, customScalarAdapters, value.getBeginDate());
        writer.mo193593r0("endDate");
        C46463b.m146340d(C70704mn.f283269a, false, 1, null).toJson(writer, customScalarAdapters, value.getEndDate());
        writer.mo193593r0("stayConstraints");
        C46463b.m146340d(C70778on.f283745a, false, 1, null).toJson(writer, customScalarAdapters, value.getStayConstraints());
    }
}
