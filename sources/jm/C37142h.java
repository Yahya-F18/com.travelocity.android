package jm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import jm.CommunicationPreferencesBrandComponent;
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

/* compiled from: CommunicationPreferencesBrandComponentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljm/h;", "Lma/a;", "Ljm/d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljm/d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljm/d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm.h */
/* loaded from: classes14.dex */
public final class C37142h implements InterfaceC46460a<CommunicationPreferencesBrandComponent> {

    /* renamed from: a */
    @NotNull
    public static final C37142h f142707a = new C37142h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "title", "bookings", "shoppings", "commPrefsPrivacyStatement", "manageEmailPreferences", "messageBanner", "analytics");

    /* renamed from: c */
    public static final int f142709c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommunicationPreferencesBrandComponent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        CommunicationPreferencesBrandComponent.Bookings bookings = null;
        CommunicationPreferencesBrandComponent.Shoppings shoppings = null;
        CommunicationPreferencesBrandComponent.CommPrefsPrivacyStatement commPrefsPrivacyStatement = null;
        CommunicationPreferencesBrandComponent.ManageEmailPreferences manageEmailPreferences = null;
        CommunicationPreferencesBrandComponent.MessageBanner messageBanner = null;
        List listFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    bookings = (CommunicationPreferencesBrandComponent.Bookings) C46463b.m146338b(C46463b.m146339c(C37134f.f142676a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    shoppings = (CommunicationPreferencesBrandComponent.Shoppings) C46463b.m146338b(C46463b.m146339c(C37152k.f142742a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    commPrefsPrivacyStatement = (CommunicationPreferencesBrandComponent.CommPrefsPrivacyStatement) C46463b.m146338b(C46463b.m146339c(C37138g.f142688a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    manageEmailPreferences = (CommunicationPreferencesBrandComponent.ManageEmailPreferences) C46463b.m146338b(C46463b.m146339c(C37146i.f142719a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    messageBanner = (CommunicationPreferencesBrandComponent.MessageBanner) C46463b.m146338b(C46463b.m146339c(C37149j.f142733a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C37130e.f142657a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new CommunicationPreferencesBrandComponent(strFromJson, strFromJson2, bookings, shoppings, commPrefsPrivacyStatement, manageEmailPreferences, messageBanner, listFromJson);
                    }
                    C46471f.m146418a(reader, "analytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CommunicationPreferencesBrandComponent value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("title");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("bookings");
        C46463b.m146338b(C46463b.m146339c(C37134f.f142676a, true)).toJson(writer, customScalarAdapters, value.getBookings());
        writer.mo193593r0("shoppings");
        C46463b.m146338b(C46463b.m146339c(C37152k.f142742a, true)).toJson(writer, customScalarAdapters, value.getShoppings());
        writer.mo193593r0("commPrefsPrivacyStatement");
        C46463b.m146338b(C46463b.m146339c(C37138g.f142688a, true)).toJson(writer, customScalarAdapters, value.getCommPrefsPrivacyStatement());
        writer.mo193593r0("manageEmailPreferences");
        C46463b.m146338b(C46463b.m146339c(C37146i.f142719a, true)).toJson(writer, customScalarAdapters, value.getManageEmailPreferences());
        writer.mo193593r0("messageBanner");
        C46463b.m146338b(C46463b.m146339c(C37149j.f142733a, true)).toJson(writer, customScalarAdapters, value.getMessageBanner());
        writer.mo193593r0("analytics");
        C46463b.m146337a(C46463b.m146339c(C37130e.f142657a, true)).toJson(writer, customScalarAdapters, value.m111070a());
    }
}
