package tm;

import com.expedia.bookings.apollographql.SearchHistoryQuery;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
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
import tm.UniversalProfileAccountManagementSettings;

/* compiled from: UniversalProfileAccountManagementSettingsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltm/l0;", "Lma/a;", "Ltm/d0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltm/d0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltm/d0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.l0 */
/* loaded from: classes14.dex */
public final class C73414l0 implements InterfaceC46460a<UniversalProfileAccountManagementSettings> {

    /* renamed from: a */
    @NotNull
    public static final C73414l0 f296584a = new C73414l0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", UrlParamsAndKeys.optionsParam, SearchHistoryQuery.OPERATION_NAME, "copyDUAID", "deleteAccount");

    /* renamed from: c */
    public static final int f296586c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileAccountManagementSettings fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        UniversalProfileAccountManagementSettings.Heading heading = null;
        List listFromJson = null;
        UniversalProfileAccountManagementSettings.SearchHistory searchHistory = null;
        UniversalProfileAccountManagementSettings.CopyDUAID copyDUAID = null;
        UniversalProfileAccountManagementSettings.DeleteAccount deleteAccount = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                heading = (UniversalProfileAccountManagementSettings.Heading) C46463b.m146339c(C73366i0.f296404a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C73382j0.f296452a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                searchHistory = (UniversalProfileAccountManagementSettings.SearchHistory) C46463b.m146338b(C46463b.m146340d(C73398k0.f296526a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                copyDUAID = (UniversalProfileAccountManagementSettings.CopyDUAID) C46463b.m146338b(C46463b.m146339c(C73334g0.f296251a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                deleteAccount = (UniversalProfileAccountManagementSettings.DeleteAccount) C46463b.m146338b(C46463b.m146339c(C73350h0.f296321a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (heading == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new UniversalProfileAccountManagementSettings(heading, listFromJson, searchHistory, copyDUAID, deleteAccount);
        }
        C46471f.m146418a(reader, UrlParamsAndKeys.optionsParam);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileAccountManagementSettings value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146339c(C73366i0.f296404a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0(UrlParamsAndKeys.optionsParam);
        C46463b.m146337a(C46463b.m146339c(C73382j0.f296452a, true)).toJson(writer, customScalarAdapters, value.m231032d());
        writer.mo193593r0(SearchHistoryQuery.OPERATION_NAME);
        C46463b.m146338b(C46463b.m146340d(C73398k0.f296526a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSearchHistory());
        writer.mo193593r0("copyDUAID");
        C46463b.m146338b(C46463b.m146339c(C73334g0.f296251a, true)).toJson(writer, customScalarAdapters, value.getCopyDUAID());
        writer.mo193593r0("deleteAccount");
        C46463b.m146338b(C46463b.m146339c(C73350h0.f296321a, true)).toJson(writer, customScalarAdapters, value.getDeleteAccount());
    }
}
