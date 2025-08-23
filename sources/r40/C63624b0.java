package r40;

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
import r40.TripsUIAttachSavingsSheetContentSection;

/* compiled from: TripsUIAttachSavingsSheetContentSectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lr40/b0;", "Lma/a;", "Lr40/v;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lr40/v;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lr40/v;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r40.b0 */
/* loaded from: classes16.dex */
public final class C63624b0 implements InterfaceC46460a<TripsUIAttachSavingsSheetContentSection> {

    /* renamed from: a */
    @NotNull
    public static final C63624b0 f253853a = new C63624b0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", "graphic", "primary", "rightIcon", "secondaries", "clickAnalytics");

    /* renamed from: c */
    public static final int f253855c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIAttachSavingsSheetContentSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIAttachSavingsSheetContentSection.Action action = null;
        TripsUIAttachSavingsSheetContentSection.Graphic graphic = null;
        String strFromJson = null;
        TripsUIAttachSavingsSheetContentSection.RightIcon rightIcon = null;
        List listFromJson = null;
        TripsUIAttachSavingsSheetContentSection.ClickAnalytics clickAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                action = (TripsUIAttachSavingsSheetContentSection.Action) C46463b.m146338b(C46463b.m146339c(C63653w.f253983a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                graphic = (TripsUIAttachSavingsSheetContentSection.Graphic) C46463b.m146338b(C46463b.m146339c(C63655y.f253989a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                rightIcon = (TripsUIAttachSavingsSheetContentSection.RightIcon) C46463b.m146338b(C46463b.m146339c(C63656z.f253992a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C63622a0.f253847a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                clickAnalytics = (TripsUIAttachSavingsSheetContentSection.ClickAnalytics) C46463b.m146338b(C46463b.m146339c(C63654x.f253986a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson != null) {
            return new TripsUIAttachSavingsSheetContentSection(action, graphic, strFromJson, rightIcon, listFromJson, clickAnalytics);
        }
        C46471f.m146418a(reader, "secondaries");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIAttachSavingsSheetContentSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C63653w.f253983a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C63655y.f253989a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("primary");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("rightIcon");
        C46463b.m146338b(C46463b.m146339c(C63656z.f253992a, true)).toJson(writer, customScalarAdapters, value.getRightIcon());
        writer.mo193593r0("secondaries");
        C46463b.m146337a(C46463b.m146339c(C63622a0.f253847a, true)).toJson(writer, customScalarAdapters, value.m198186f());
        writer.mo193593r0("clickAnalytics");
        C46463b.m146338b(C46463b.m146339c(C63654x.f253986a, true)).toJson(writer, customScalarAdapters, value.getClickAnalytics());
    }
}
