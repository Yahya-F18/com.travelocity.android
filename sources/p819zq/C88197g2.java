package p819zq;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.jc0;
import md0.k10;
import nd0.C54169f5;
import nd0.C54909z7;
import org.jetbrains.annotations.NotNull;
import p819zq.PropertySearchCriteriaFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertySearchCriteriaFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzq/g2;", "Lma/a;", "Lzq/d2$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzq/d2$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzq/d2$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zq.g2 */
/* loaded from: classes14.dex */
public final class C88197g2 implements InterfaceC46460a<PropertySearchCriteriaFragment.OnDatePeriod> {

    /* renamed from: a */
    @NotNull
    public static final C88197g2 f364927a = new C88197g2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("bound", "length", "unit");

    /* renamed from: c */
    public static final int f364929c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertySearchCriteriaFragment.OnDatePeriod fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        k10 k10Var = null;
        Integer numFromJson = null;
        jc0 jc0VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                k10Var = (k10) C46463b.m146338b(C54169f5.f216561a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                jc0VarFromJson = C54909z7.f217309a.fromJson(reader, customScalarAdapters);
            }
        }
        if (numFromJson == null) {
            C46471f.m146418a(reader, "length");
            throw new KotlinNothingValueException();
        }
        int iIntValue = numFromJson.intValue();
        if (jc0VarFromJson != null) {
            return new PropertySearchCriteriaFragment.OnDatePeriod(k10Var, iIntValue, jc0VarFromJson);
        }
        C46471f.m146418a(reader, "unit");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchCriteriaFragment.OnDatePeriod value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("bound");
        C46463b.m146338b(C54169f5.f216561a).toJson(writer, customScalarAdapters, value.getBound());
        writer.mo193593r0("length");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getLength()));
        writer.mo193593r0("unit");
        C54909z7.f217309a.toJson(writer, customScalarAdapters, value.getUnit());
    }
}
