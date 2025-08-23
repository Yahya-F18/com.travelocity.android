package p737xe;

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
import p737xe.PaymentCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PaymentCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxe/e0;", "Lma/a;", "Lxe/y;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lxe/y;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lxe/y;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xe.e0 */
/* loaded from: classes13.dex */
public final class C82494e0 implements InterfaceC46460a<PaymentCard> {

    /* renamed from: a */
    @NotNull
    public static final C82494e0 f340523a = new C82494e0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("card", "leftIcon", "cardContent", "cardActionLinks", "clickAction");

    /* renamed from: c */
    public static final int f340525c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PaymentCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PaymentCard.Card card = null;
        PaymentCard.LeftIcon leftIcon = null;
        List list = null;
        List list2 = null;
        PaymentCard.ClickAction clickAction = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                card = (PaymentCard.Card) C46463b.m146339c(C82574z.f340847a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                leftIcon = (PaymentCard.LeftIcon) C46463b.m146338b(C46463b.m146339c(C82490d0.f340511a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82482b0.f340470a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82478a0.f340458a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                clickAction = (PaymentCard.ClickAction) C46463b.m146338b(C46463b.m146339c(C82486c0.f340499a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (card != null) {
            return new PaymentCard(card, leftIcon, list, list2, clickAction);
        }
        C46471f.m146418a(reader, "card");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PaymentCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("card");
        C46463b.m146339c(C82574z.f340847a, true).toJson(writer, customScalarAdapters, value.getCard());
        writer.mo193593r0("leftIcon");
        C46463b.m146338b(C46463b.m146339c(C82490d0.f340511a, true)).toJson(writer, customScalarAdapters, value.getLeftIcon());
        writer.mo193593r0("cardContent");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82482b0.f340470a, true))).toJson(writer, customScalarAdapters, value.m260814c());
        writer.mo193593r0("cardActionLinks");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82478a0.f340458a, true))).toJson(writer, customScalarAdapters, value.m260813b());
        writer.mo193593r0("clickAction");
        C46463b.m146338b(C46463b.m146339c(C82486c0.f340499a, true)).toJson(writer, customScalarAdapters, value.getClickAction());
    }
}
