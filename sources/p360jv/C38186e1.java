package p360jv;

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
import p325iv.PropertySearchQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertySearchQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljv/e1;", "Lma/a;", "Liv/b$q0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Liv/b$q0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Liv/b$q0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jv.e1 */
/* loaded from: classes15.dex */
public final class C38186e1 implements InterfaceC46460a<PropertySearchQuery.Summary> {

    /* renamed from: a */
    @NotNull
    public static final C38186e1 f147684a = new C38186e1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("loyaltyInfo", "resultMessages", "shoppingInvokeFunctionParams", "shoppingJoinListContainer", "contents", "header", "region", "messagingModule");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertySearchQuery.Summary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PropertySearchQuery.LoyaltyInfo loyaltyInfo = null;
        List listFromJson = null;
        List list = null;
        PropertySearchQuery.ShoppingJoinListContainer shoppingJoinListContainer = null;
        List list2 = null;
        PropertySearchQuery.Header header = null;
        PropertySearchQuery.Region region = null;
        PropertySearchQuery.MessagingModule messagingModule = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    loyaltyInfo = (PropertySearchQuery.LoyaltyInfo) C46463b.m146340d(C38235v.f147787a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C38236v0.f147789a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C38174a1.f147656a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    shoppingJoinListContainer = (PropertySearchQuery.ShoppingJoinListContainer) C46463b.m146338b(C46463b.m146339c(C38177b1.f147663a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C38223r.f147764a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    header = (PropertySearchQuery.Header) C46463b.m146338b(C46463b.m146339c(C38232u.f147781a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    region = (PropertySearchQuery.Region) C46463b.m146338b(C46463b.m146340d(C38233u0.f147783a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    messagingModule = (PropertySearchQuery.MessagingModule) C46463b.m146338b(C46463b.m146339c(C38238w.f147793a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (loyaltyInfo == null) {
                        C46471f.m146418a(reader, "loyaltyInfo");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new PropertySearchQuery.Summary(loyaltyInfo, listFromJson, list, shoppingJoinListContainer, list2, header, region, messagingModule);
                    }
                    C46471f.m146418a(reader, "resultMessages");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchQuery.Summary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("loyaltyInfo");
        C46463b.m146340d(C38235v.f147787a, false, 1, null).toJson(writer, customScalarAdapters, value.getLoyaltyInfo());
        writer.mo193593r0("resultMessages");
        C46463b.m146337a(C46463b.m146339c(C38236v0.f147789a, true)).toJson(writer, customScalarAdapters, value.m106605f());
        writer.mo193593r0("shoppingInvokeFunctionParams");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C38174a1.f147656a, true))).toJson(writer, customScalarAdapters, value.m106606g());
        writer.mo193593r0("shoppingJoinListContainer");
        C46463b.m146338b(C46463b.m146339c(C38177b1.f147663a, true)).toJson(writer, customScalarAdapters, value.getShoppingJoinListContainer());
        writer.mo193593r0("contents");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C38223r.f147764a, true))).toJson(writer, customScalarAdapters, value.m106600a());
        writer.mo193593r0("header");
        C46463b.m146338b(C46463b.m146339c(C38232u.f147781a, true)).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("region");
        C46463b.m146338b(C46463b.m146340d(C38233u0.f147783a, false, 1, null)).toJson(writer, customScalarAdapters, value.getRegion());
        writer.mo193593r0("messagingModule");
        C46463b.m146338b(C46463b.m146339c(C38238w.f147793a, true)).toJson(writer, customScalarAdapters, value.getMessagingModule());
    }
}
