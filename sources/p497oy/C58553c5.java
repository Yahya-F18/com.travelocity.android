package p497oy;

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
import p497oy.LodgingCardMediaSection;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LodgingCardMediaSectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loy/c5;", "Lma/a;", "Loy/x4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loy/x4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loy/x4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.c5 */
/* loaded from: classes15.dex */
public final class C58553c5 implements InterfaceC46460a<LodgingCardMediaSection> {

    /* renamed from: a */
    @NotNull
    public static final C58553c5 f232969a = new C58553c5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("badges", "gallery", "saveItem", "saveTripItem", OTUXParamsKeys.OT_UX_BUTTONS, "experimentalVideo");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingCardMediaSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LodgingCardMediaSection.Badges badges = null;
        LodgingCardMediaSection.Gallery gallery = null;
        LodgingCardMediaSection.SaveItem saveItem = null;
        LodgingCardMediaSection.SaveTripItem saveTripItem = null;
        LodgingCardMediaSection.Buttons buttons = null;
        LodgingCardMediaSection.ExperimentalVideo experimentalVideo = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                badges = (LodgingCardMediaSection.Badges) C46463b.m146338b(C46463b.m146340d(C58941y4.f234253a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                gallery = (LodgingCardMediaSection.Gallery) C46463b.m146338b(C46463b.m146339c(C58535b5.f232754a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                saveItem = (LodgingCardMediaSection.SaveItem) C46463b.m146338b(C46463b.m146339c(C58607f5.f233127a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                saveTripItem = (LodgingCardMediaSection.SaveTripItem) C46463b.m146338b(C46463b.m146339c(C58625g5.f233191a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                buttons = (LodgingCardMediaSection.Buttons) C46463b.m146338b(C46463b.m146340d(C58958z4.f234347a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new LodgingCardMediaSection(badges, gallery, saveItem, saveTripItem, buttons, experimentalVideo);
                }
                experimentalVideo = (LodgingCardMediaSection.ExperimentalVideo) C46463b.m146338b(C46463b.m146339c(C58517a5.f232706a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingCardMediaSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146340d(C58941y4.f234253a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBadges());
        writer.mo193593r0("gallery");
        C46463b.m146338b(C46463b.m146339c(C58535b5.f232754a, true)).toJson(writer, customScalarAdapters, value.getGallery());
        writer.mo193593r0("saveItem");
        C46463b.m146338b(C46463b.m146339c(C58607f5.f233127a, true)).toJson(writer, customScalarAdapters, value.getSaveItem());
        writer.mo193593r0("saveTripItem");
        C46463b.m146338b(C46463b.m146339c(C58625g5.f233191a, true)).toJson(writer, customScalarAdapters, value.getSaveTripItem());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_BUTTONS);
        C46463b.m146338b(C46463b.m146340d(C58958z4.f234347a, false, 1, null)).toJson(writer, customScalarAdapters, value.getButtons());
        writer.mo193593r0("experimentalVideo");
        C46463b.m146338b(C46463b.m146339c(C58517a5.f232706a, true)).toJson(writer, customScalarAdapters, value.getExperimentalVideo());
    }
}
