package p485oo;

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

/* compiled from: BreakpointConfigImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loo/b;", "Lma/a;", "Loo/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loo/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loo/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.b */
/* loaded from: classes14.dex */
public final class C57984b implements InterfaceC46460a<BreakpointConfig> {

    /* renamed from: a */
    @NotNull
    public static final C57984b f230588a = new C57984b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("lg", "md", "sm", "xl");

    /* renamed from: c */
    public static final int f230590c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BreakpointConfig fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        Integer numFromJson3 = null;
        Integer numFromJson4 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                numFromJson2 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                numFromJson3 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                numFromJson4 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            }
        }
        if (numFromJson == null) {
            C46471f.m146418a(reader, "lg");
            throw new KotlinNothingValueException();
        }
        int iIntValue = numFromJson.intValue();
        if (numFromJson2 == null) {
            C46471f.m146418a(reader, "md");
            throw new KotlinNothingValueException();
        }
        int iIntValue2 = numFromJson2.intValue();
        if (numFromJson3 == null) {
            C46471f.m146418a(reader, "sm");
            throw new KotlinNothingValueException();
        }
        int iIntValue3 = numFromJson3.intValue();
        if (numFromJson4 != null) {
            return new BreakpointConfig(iIntValue, iIntValue2, iIntValue3, numFromJson4.intValue());
        }
        C46471f.m146418a(reader, "xl");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BreakpointConfig value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("lg");
        InterfaceC46460a<Integer> interfaceC46460a = C46463b.f186408b;
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getLg()));
        writer.mo193593r0("md");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMd()));
        writer.mo193593r0("sm");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getSm()));
        writer.mo193593r0("xl");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getXl()));
    }
}
