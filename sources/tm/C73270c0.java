package tm;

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
import md0.xr4;
import nd0.C54750ux;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tm.UniversalProfileAccountManagementMessagingCard;

/* compiled from: UniversalProfileAccountManagementMessagingCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltm/c0;", "Lma/a;", "Ltm/z;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltm/z;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltm/z;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.c0 */
/* loaded from: classes14.dex */
public final class C73270c0 implements InterfaceC46460a<UniversalProfileAccountManagementMessagingCard> {

    /* renamed from: a */
    @NotNull
    public static final C73270c0 f296000a = new C73270c0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("type", "card", "action");

    /* renamed from: c */
    public static final int f296002c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileAccountManagementMessagingCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        xr4 xr4VarFromJson = null;
        UniversalProfileAccountManagementMessagingCard.Card card = null;
        UniversalProfileAccountManagementMessagingCard.Action action = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                xr4VarFromJson = C54750ux.f217150a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                card = (UniversalProfileAccountManagementMessagingCard.Card) C46463b.m146339c(C73254b0.f295922a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                action = (UniversalProfileAccountManagementMessagingCard.Action) C46463b.m146338b(C46463b.m146339c(C73238a0.f295846a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (xr4VarFromJson == null) {
            C46471f.m146418a(reader, "type");
            throw new KotlinNothingValueException();
        }
        if (card != null) {
            return new UniversalProfileAccountManagementMessagingCard(xr4VarFromJson, card, action);
        }
        C46471f.m146418a(reader, "card");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileAccountManagementMessagingCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("type");
        C54750ux.f217150a.toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0("card");
        C46463b.m146339c(C73254b0.f295922a, true).toJson(writer, customScalarAdapters, value.getCard());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C73238a0.f295846a, true)).toJson(writer, customScalarAdapters, value.getAction());
    }
}
