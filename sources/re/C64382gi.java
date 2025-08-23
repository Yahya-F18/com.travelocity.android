package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import re.CompareMediaRowFragment;

/* compiled from: CompareMediaRowFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/gi;", "Lma/a;", "Lre/di;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/di;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/di;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.gi */
/* loaded from: classes13.dex */
public final class C64382gi implements InterfaceC46460a<CompareMediaRowFragment> {

    /* renamed from: a */
    @NotNull
    public static final C64382gi f257081a = new C64382gi();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("badges", OTUXParamsKeys.OT_UX_BUTTONS, "gallery", "saveItem", "saveTripItem");

    /* renamed from: c */
    public static final int f257083c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CompareMediaRowFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CompareMediaRowFragment.Badges badges = null;
        CompareMediaRowFragment.Buttons buttons = null;
        CompareMediaRowFragment.Gallery gallery = null;
        CompareMediaRowFragment.SaveItem saveItem = null;
        CompareMediaRowFragment.SaveTripItem saveTripItem = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                badges = (CompareMediaRowFragment.Badges) C46463b.m146338b(C46463b.m146340d(C64289ei.f256626a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                buttons = (CompareMediaRowFragment.Buttons) C46463b.m146338b(C46463b.m146340d(C64336fi.f256827a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                gallery = (CompareMediaRowFragment.Gallery) C46463b.m146338b(C46463b.m146339c(C64433hi.f257340a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                saveItem = (CompareMediaRowFragment.SaveItem) C46463b.m146338b(C46463b.m146339c(C64516ji.f257755a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new CompareMediaRowFragment(badges, buttons, gallery, saveItem, saveTripItem);
                }
                saveTripItem = (CompareMediaRowFragment.SaveTripItem) C46463b.m146338b(C46463b.m146339c(C64578ki.f258011a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CompareMediaRowFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146340d(C64289ei.f256626a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBadges());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_BUTTONS);
        C46463b.m146338b(C46463b.m146340d(C64336fi.f256827a, false, 1, null)).toJson(writer, customScalarAdapters, value.getButtons());
        writer.mo193593r0("gallery");
        C46463b.m146338b(C46463b.m146339c(C64433hi.f257340a, true)).toJson(writer, customScalarAdapters, value.getGallery());
        writer.mo193593r0("saveItem");
        C46463b.m146338b(C46463b.m146339c(C64516ji.f257755a, true)).toJson(writer, customScalarAdapters, value.getSaveItem());
        writer.mo193593r0("saveTripItem");
        C46463b.m146338b(C46463b.m146339c(C64578ki.f258011a, true)).toJson(writer, customScalarAdapters, value.getSaveTripItem());
    }
}
