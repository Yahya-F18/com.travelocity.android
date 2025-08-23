package h10;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import h10.EGDSDatePickerFlexibilityContentFragment;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EGDSDatePickerFlexibilityContentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lh10/h;", "Lma/a;", "Lh10/e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lh10/e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lh10/e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h10.h */
/* loaded from: classes15.dex */
public final class C31166h implements InterfaceC46460a<EGDSDatePickerFlexibilityContentFragment> {

    /* renamed from: a */
    @NotNull
    public static final C31166h f116781a = new C31166h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("calendarContent", "contentSelector", "flexibleDatesContent", "flexibilityLabel");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EGDSDatePickerFlexibilityContentFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EGDSDatePickerFlexibilityContentFragment.CalendarContent calendarContent = null;
        EGDSDatePickerFlexibilityContentFragment.ContentSelector contentSelector = null;
        EGDSDatePickerFlexibilityContentFragment.FlexibleDatesContent flexibleDatesContent = null;
        EGDSDatePickerFlexibilityContentFragment.FlexibilityLabel flexibilityLabel = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                calendarContent = (EGDSDatePickerFlexibilityContentFragment.CalendarContent) C46463b.m146338b(C46463b.m146339c(C31164f.f116777a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                contentSelector = (EGDSDatePickerFlexibilityContentFragment.ContentSelector) C46463b.m146338b(C46463b.m146339c(C31165g.f116779a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                flexibleDatesContent = (EGDSDatePickerFlexibilityContentFragment.FlexibleDatesContent) C46463b.m146338b(C46463b.m146339c(C31168j.f116785a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    return new EGDSDatePickerFlexibilityContentFragment(calendarContent, contentSelector, flexibleDatesContent, flexibilityLabel);
                }
                flexibilityLabel = (EGDSDatePickerFlexibilityContentFragment.FlexibilityLabel) C46463b.m146338b(C46463b.m146339c(C31167i.f116783a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EGDSDatePickerFlexibilityContentFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("calendarContent");
        C46463b.m146338b(C46463b.m146339c(C31164f.f116777a, true)).toJson(writer, customScalarAdapters, value.getCalendarContent());
        writer.mo193593r0("contentSelector");
        C46463b.m146338b(C46463b.m146339c(C31165g.f116779a, true)).toJson(writer, customScalarAdapters, value.getContentSelector());
        writer.mo193593r0("flexibleDatesContent");
        C46463b.m146338b(C46463b.m146339c(C31168j.f116785a, true)).toJson(writer, customScalarAdapters, value.getFlexibleDatesContent());
        writer.mo193593r0("flexibilityLabel");
        C46463b.m146338b(C46463b.m146339c(C31167i.f116783a, true)).toJson(writer, customScalarAdapters, value.getFlexibilityLabel());
    }
}
