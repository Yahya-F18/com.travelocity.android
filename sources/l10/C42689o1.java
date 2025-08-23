package l10;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSTravelersInputValidationFragment;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.nr0;
import nd0.C54285ia;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EGDSTravelersInputValidationFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ll10/o1;", "Lma/a;", "Ll10/n1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ll10/n1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ll10/n1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l10.o1 */
/* loaded from: classes15.dex */
public final class C42689o1 implements InterfaceC46460a<EGDSTravelersInputValidationFragment> {

    /* renamed from: a */
    @NotNull
    public static final C42689o1 f170168a = new C42689o1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("type", "maxCount", "errorMessage", "errorSummary", "infantsInSeatPerAdult", "minAgeToHoldInfant");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EGDSTravelersInputValidationFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        nr0 nr0VarFromJson = null;
        Integer numFromJson = null;
        String strFromJson = null;
        EGDSTravelersInputValidationFragment.ErrorSummary errorSummary = null;
        Integer numFromJson2 = null;
        Integer numFromJson3 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                nr0VarFromJson = C54285ia.f216680a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                errorSummary = (EGDSTravelersInputValidationFragment.ErrorSummary) C46463b.m146338b(C46463b.m146339c(C42693p1.f170176a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                numFromJson2 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                numFromJson3 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
            }
        }
        if (nr0VarFromJson == null) {
            C46471f.m146418a(reader, "type");
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new EGDSTravelersInputValidationFragment(nr0VarFromJson, numFromJson, strFromJson, errorSummary, numFromJson2, numFromJson3);
        }
        C46471f.m146418a(reader, "errorMessage");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EGDSTravelersInputValidationFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("type");
        C54285ia.f216680a.toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0("maxCount");
        C46496r0<Integer> c46496r0 = C46463b.f186417k;
        c46496r0.toJson(writer, customScalarAdapters, value.getMaxCount());
        writer.mo193593r0("errorMessage");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getErrorMessage());
        writer.mo193593r0("errorSummary");
        C46463b.m146338b(C46463b.m146339c(C42693p1.f170176a, true)).toJson(writer, customScalarAdapters, value.getErrorSummary());
        writer.mo193593r0("infantsInSeatPerAdult");
        c46496r0.toJson(writer, customScalarAdapters, value.getInfantsInSeatPerAdult());
        writer.mo193593r0("minAgeToHoldInfant");
        c46496r0.toJson(writer, customScalarAdapters, value.getMinAgeToHoldInfant());
    }
}
