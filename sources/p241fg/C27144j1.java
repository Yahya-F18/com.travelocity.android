package p241fg;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eg.AndroidPackagesShoppingPathPrimersQuery;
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

/* compiled from: AndroidPackagesShoppingPathPrimersQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfg/j1;", "Lma/a;", "Leg/b$p0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Leg/b$p0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Leg/b$p0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fg.j1 */
/* loaded from: classes13.dex */
public final class C27144j1 implements InterfaceC46460a<AndroidPackagesShoppingPathPrimersQuery.OnMishopUIPropertyContentPrimer> {

    /* renamed from: a */
    @NotNull
    public static final C27144j1 f99473a = new C27144j1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("propertyContentHeader", "changePropertyAction", "changeRoomAction", "naturalKey", "fallbackErrorCard", "relativeChangePropertyLink", "relativeChangeRoomLink");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidPackagesShoppingPathPrimersQuery.OnMishopUIPropertyContentPrimer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AndroidPackagesShoppingPathPrimersQuery.PropertyContentHeader propertyContentHeader = null;
        AndroidPackagesShoppingPathPrimersQuery.ChangePropertyAction changePropertyAction = null;
        AndroidPackagesShoppingPathPrimersQuery.ChangeRoomAction changeRoomAction = null;
        AndroidPackagesShoppingPathPrimersQuery.NaturalKey1 naturalKey1 = null;
        AndroidPackagesShoppingPathPrimersQuery.FallbackErrorCard fallbackErrorCard = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    propertyContentHeader = (AndroidPackagesShoppingPathPrimersQuery.PropertyContentHeader) C46463b.m146340d(C27211x1.f99601a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    changePropertyAction = (AndroidPackagesShoppingPathPrimersQuery.ChangePropertyAction) C46463b.m146340d(C27108c0.f99401a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    changeRoomAction = (AndroidPackagesShoppingPathPrimersQuery.ChangeRoomAction) C46463b.m146340d(C27113d0.f99411a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    naturalKey1 = (AndroidPackagesShoppingPathPrimersQuery.NaturalKey1) C46463b.m146339c(C27218z0.f99614a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    fallbackErrorCard = (AndroidPackagesShoppingPathPrimersQuery.FallbackErrorCard) C46463b.m146339c(C27188s0.f99557a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (propertyContentHeader == null) {
                        C46471f.m146418a(reader, "propertyContentHeader");
                        throw new KotlinNothingValueException();
                    }
                    if (changePropertyAction == null) {
                        C46471f.m146418a(reader, "changePropertyAction");
                        throw new KotlinNothingValueException();
                    }
                    if (changeRoomAction == null) {
                        C46471f.m146418a(reader, "changeRoomAction");
                        throw new KotlinNothingValueException();
                    }
                    if (naturalKey1 == null) {
                        C46471f.m146418a(reader, "naturalKey");
                        throw new KotlinNothingValueException();
                    }
                    if (fallbackErrorCard == null) {
                        C46471f.m146418a(reader, "fallbackErrorCard");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "relativeChangePropertyLink");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 != null) {
                        return new AndroidPackagesShoppingPathPrimersQuery.OnMishopUIPropertyContentPrimer(propertyContentHeader, changePropertyAction, changeRoomAction, naturalKey1, fallbackErrorCard, strFromJson, strFromJson2);
                    }
                    C46471f.m146418a(reader, "relativeChangeRoomLink");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidPackagesShoppingPathPrimersQuery.OnMishopUIPropertyContentPrimer value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("propertyContentHeader");
        C46463b.m146340d(C27211x1.f99601a, false, 1, null).toJson(writer, customScalarAdapters, value.getPropertyContentHeader());
        writer.mo193593r0("changePropertyAction");
        C46463b.m146340d(C27108c0.f99401a, false, 1, null).toJson(writer, customScalarAdapters, value.getChangePropertyAction());
        writer.mo193593r0("changeRoomAction");
        C46463b.m146340d(C27113d0.f99411a, false, 1, null).toJson(writer, customScalarAdapters, value.getChangeRoomAction());
        writer.mo193593r0("naturalKey");
        C46463b.m146339c(C27218z0.f99614a, true).toJson(writer, customScalarAdapters, value.getNaturalKey());
        writer.mo193593r0("fallbackErrorCard");
        C46463b.m146339c(C27188s0.f99557a, true).toJson(writer, customScalarAdapters, value.getFallbackErrorCard());
        writer.mo193593r0("relativeChangePropertyLink");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getRelativeChangePropertyLink());
        writer.mo193593r0("relativeChangeRoomLink");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getRelativeChangeRoomLink());
    }
}
