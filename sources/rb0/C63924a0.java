package rb0;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.kl0;
import md0.of4;
import nd0.C54541p9;
import nd0.C54601qw;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import rb0.ManageExternalItemsCheckboxCard;

/* compiled from: ManageExternalItemsCheckboxCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrb0/a0;", "Lma/a;", "Lrb0/x;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrb0/x;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrb0/x;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rb0.a0 */
/* loaded from: classes16.dex */
public final class C63924a0 implements InterfaceC46460a<ManageExternalItemsCheckboxCard> {

    /* renamed from: a */
    @NotNull
    public static final C63924a0 f254917a = new C63924a0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "actionType", "analytics", "card", "itemId", "state");

    /* renamed from: c */
    public static final int f254919c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ManageExternalItemsCheckboxCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        of4 of4VarFromJson = null;
        ManageExternalItemsCheckboxCard.Analytics analytics = null;
        ManageExternalItemsCheckboxCard.Card card = null;
        String strFromJson2 = null;
        kl0 kl0VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                of4VarFromJson = C54601qw.f217001a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                analytics = (ManageExternalItemsCheckboxCard.Analytics) C46463b.m146339c(C64019y.f255317a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                card = (ManageExternalItemsCheckboxCard.Card) C46463b.m146339c(C64023z.f255329a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                kl0VarFromJson = C54541p9.f216941a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, Constants.HOTEL_FILTER_ACCESSIBILITY);
            throw new KotlinNothingValueException();
        }
        if (of4VarFromJson == null) {
            C46471f.m146418a(reader, "actionType");
            throw new KotlinNothingValueException();
        }
        if (analytics == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (card == null) {
            C46471f.m146418a(reader, "card");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "itemId");
            throw new KotlinNothingValueException();
        }
        if (kl0VarFromJson != null) {
            return new ManageExternalItemsCheckboxCard(strFromJson, of4VarFromJson, analytics, card, strFromJson2, kl0VarFromJson);
        }
        C46471f.m146418a(reader, "state");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ManageExternalItemsCheckboxCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("actionType");
        C54601qw.f217001a.toJson(writer, customScalarAdapters, value.getActionType());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C64019y.f255317a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("card");
        C46463b.m146339c(C64023z.f255329a, true).toJson(writer, customScalarAdapters, value.getCard());
        writer.mo193593r0("itemId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getItemId());
        writer.mo193593r0("state");
        C54541p9.f216941a.toJson(writer, customScalarAdapters, value.getState());
    }
}
