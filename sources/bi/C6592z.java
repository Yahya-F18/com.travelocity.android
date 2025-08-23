package bi;

import ai.TripCollaborationChatEntryPointQuery;
import com.expedia.bookings.utils.Constants;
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

/* compiled from: TripCollaborationChatEntryPointQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lbi/z;", "Lma/a;", "Lai/b$m;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lai/b$m;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lai/b$m;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bi.z */
/* loaded from: classes13.dex */
public final class C6592z implements InterfaceC46460a<TripCollaborationChatEntryPointQuery.TripCollaborationChatEntryPointCard> {

    /* renamed from: a */
    @NotNull
    public static final C6592z f34668a = new C6592z();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "analytics", "primary", "secondary", "primaryIcon", "trailingIcon", "vacInitializationParams");

    /* renamed from: c */
    public static final int f34670c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripCollaborationChatEntryPointQuery.TripCollaborationChatEntryPointCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        TripCollaborationChatEntryPointQuery.Analytics analytics = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        TripCollaborationChatEntryPointQuery.PrimaryIcon primaryIcon = null;
        TripCollaborationChatEntryPointQuery.TrailingIcon trailingIcon = null;
        TripCollaborationChatEntryPointQuery.VacInitializationParams vacInitializationParams = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    analytics = (TripCollaborationChatEntryPointQuery.Analytics) C46463b.m146339c(C6581o.f34635a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    primaryIcon = (TripCollaborationChatEntryPointQuery.PrimaryIcon) C46463b.m146340d(C6589w.f34659a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    trailingIcon = (TripCollaborationChatEntryPointQuery.TrailingIcon) C46463b.m146340d(C6590x.f34662a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    vacInitializationParams = (TripCollaborationChatEntryPointQuery.VacInitializationParams) C46463b.m146340d(C6555a0.f34563a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, Constants.HOTEL_FILTER_ACCESSIBILITY);
                        throw new KotlinNothingValueException();
                    }
                    if (analytics == null) {
                        C46471f.m146418a(reader, "analytics");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (primaryIcon == null) {
                        C46471f.m146418a(reader, "primaryIcon");
                        throw new KotlinNothingValueException();
                    }
                    if (trailingIcon == null) {
                        C46471f.m146418a(reader, "trailingIcon");
                        throw new KotlinNothingValueException();
                    }
                    if (vacInitializationParams != null) {
                        return new TripCollaborationChatEntryPointQuery.TripCollaborationChatEntryPointCard(strFromJson, analytics, strFromJson2, strFromJson3, primaryIcon, trailingIcon, vacInitializationParams);
                    }
                    C46471f.m146418a(reader, "vacInitializationParams");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripCollaborationChatEntryPointQuery.TripCollaborationChatEntryPointCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C6581o.f34635a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("primary");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondary");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getSecondary());
        writer.mo193593r0("primaryIcon");
        C46463b.m146340d(C6589w.f34659a, false, 1, null).toJson(writer, customScalarAdapters, value.getPrimaryIcon());
        writer.mo193593r0("trailingIcon");
        C46463b.m146340d(C6590x.f34662a, false, 1, null).toJson(writer, customScalarAdapters, value.getTrailingIcon());
        writer.mo193593r0("vacInitializationParams");
        C46463b.m146340d(C6555a0.f34563a, false, 1, null).toJson(writer, customScalarAdapters, value.getVacInitializationParams());
    }
}
