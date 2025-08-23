package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import re.BookingServicingChangePresentation;

/* compiled from: BookingServicingChangePresentationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/m2;", "Lma/a;", "Lre/l2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/l2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/l2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.m2 */
/* loaded from: classes13.dex */
public final class C64641m2 implements InterfaceC46460a<BookingServicingChangePresentation> {

    /* renamed from: a */
    @NotNull
    public static final C64641m2 f258334a = new C64641m2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "subText", "sections", "immediateSheetAction", "primaryButton", "secondaryButton", "displayAnalytics", "toolbar");

    /* renamed from: c */
    public static final int f258336c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingServicingChangePresentation fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List list = null;
        List list2 = null;
        BookingServicingChangePresentation.ImmediateSheetAction immediateSheetAction = null;
        BookingServicingChangePresentation.PrimaryButton primaryButton = null;
        BookingServicingChangePresentation.SecondaryButton secondaryButton = null;
        List list3 = null;
        BookingServicingChangePresentation.Toolbar toolbar = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64933s2.f259760a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64890r2.f259560a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    immediateSheetAction = (BookingServicingChangePresentation.ImmediateSheetAction) C46463b.m146338b(C46463b.m146339c(C64746o2.f258820a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    primaryButton = (BookingServicingChangePresentation.PrimaryButton) C46463b.m146338b(C46463b.m146339c(C64800p2.f259099a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    secondaryButton = (BookingServicingChangePresentation.SecondaryButton) C46463b.m146338b(C46463b.m146339c(C64851q2.f259352a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64684n2.f258566a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    toolbar = (BookingServicingChangePresentation.Toolbar) C46463b.m146338b(C46463b.m146339c(C64983t2.f260008a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new BookingServicingChangePresentation(strFromJson, list, list2, immediateSheetAction, primaryButton, secondaryButton, list3, toolbar);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingServicingChangePresentation value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("subText");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64933s2.f259760a, true))).toJson(writer, customScalarAdapters, value.m201398g());
        writer.mo193593r0("sections");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64890r2.f259560a, true))).toJson(writer, customScalarAdapters, value.m201397f());
        writer.mo193593r0("immediateSheetAction");
        C46463b.m146338b(C46463b.m146339c(C64746o2.f258820a, true)).toJson(writer, customScalarAdapters, value.getImmediateSheetAction());
        writer.mo193593r0("primaryButton");
        C46463b.m146338b(C46463b.m146339c(C64800p2.f259099a, true)).toJson(writer, customScalarAdapters, value.getPrimaryButton());
        writer.mo193593r0("secondaryButton");
        C46463b.m146338b(C46463b.m146339c(C64851q2.f259352a, true)).toJson(writer, customScalarAdapters, value.getSecondaryButton());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64684n2.f258566a, true))).toJson(writer, customScalarAdapters, value.m201392a());
        writer.mo193593r0("toolbar");
        C46463b.m146338b(C46463b.m146339c(C64983t2.f260008a, true)).toJson(writer, customScalarAdapters, value.getToolbar());
    }
}
