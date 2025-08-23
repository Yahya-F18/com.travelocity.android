package ke;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import ke.EGDSDateRangeResultFragment;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.zl0;
import nd0.C54578q9;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EGDSDateRangeResultFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lke/m0;", "Lma/a;", "Lke/j0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lke/j0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lke/j0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke.m0 */
/* loaded from: classes12.dex */
public final class C40198m0 implements InterfaceC46460a<EGDSDateRangeResultFragment> {

    /* renamed from: a */
    @NotNull
    public static final C40198m0 f156419a = new C40198m0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "date", PillElement.JSON_PROPERTY_LABEL, "theme", "selected", "analytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EGDSDateRangeResultFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        EGDSDateRangeResultFragment.Date date = null;
        String strFromJson2 = null;
        zl0 zl0Var = null;
        Boolean boolFromJson = null;
        EGDSDateRangeResultFragment.Analytics analytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                date = (EGDSDateRangeResultFragment.Date) C46463b.m146339c(C40192l0.f156406a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                zl0Var = (zl0) C46463b.m146338b(C54578q9.f216978a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                analytics = (EGDSDateRangeResultFragment.Analytics) C46463b.m146338b(C46463b.m146339c(C40186k0.f156388a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (date == null) {
            C46471f.m146418a(reader, "date");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new EGDSDateRangeResultFragment(strFromJson, date, strFromJson2, zl0Var, boolFromJson, analytics);
        }
        C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EGDSDateRangeResultFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("date");
        C46463b.m146339c(C40192l0.f156406a, true).toJson(writer, customScalarAdapters, value.getDate());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("theme");
        C46463b.m146338b(C54578q9.f216978a).toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0("selected");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getSelected());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C40186k0.f156388a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
    }
}
