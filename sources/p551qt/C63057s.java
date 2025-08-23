package p551qt;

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
import md0.xf1;
import nd0.C54143eg;
import org.jetbrains.annotations.NotNull;
import p551qt.UniversalProfileHelpAndFeedbackHelpCenterMessagingCardFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UniversalProfileHelpAndFeedbackHelpCenterMessagingCardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lqt/s;", "Lma/a;", "Lqt/p;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lqt/p;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lqt/p;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qt.s */
/* loaded from: classes14.dex */
public final class C63057s implements InterfaceC46460a<UniversalProfileHelpAndFeedbackHelpCenterMessagingCardFragment> {

    /* renamed from: a */
    @NotNull
    public static final C63057s f251592a = new C63057s();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("type", "card", "action");

    /* renamed from: c */
    public static final int f251594c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileHelpAndFeedbackHelpCenterMessagingCardFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        xf1 xf1VarFromJson = null;
        UniversalProfileHelpAndFeedbackHelpCenterMessagingCardFragment.Card card = null;
        UniversalProfileHelpAndFeedbackHelpCenterMessagingCardFragment.Action action = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                xf1VarFromJson = C54143eg.f216534a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                card = (UniversalProfileHelpAndFeedbackHelpCenterMessagingCardFragment.Card) C46463b.m146339c(C63056r.f251589a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                action = (UniversalProfileHelpAndFeedbackHelpCenterMessagingCardFragment.Action) C46463b.m146339c(C63055q.f251586a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (xf1VarFromJson == null) {
            C46471f.m146418a(reader, "type");
            throw new KotlinNothingValueException();
        }
        if (card == null) {
            C46471f.m146418a(reader, "card");
            throw new KotlinNothingValueException();
        }
        if (action != null) {
            return new UniversalProfileHelpAndFeedbackHelpCenterMessagingCardFragment(xf1VarFromJson, card, action);
        }
        C46471f.m146418a(reader, "action");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileHelpAndFeedbackHelpCenterMessagingCardFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("type");
        C54143eg.f216534a.toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0("card");
        C46463b.m146339c(C63056r.f251589a, true).toJson(writer, customScalarAdapters, value.getCard());
        writer.mo193593r0("action");
        C46463b.m146339c(C63055q.f251586a, true).toJson(writer, customScalarAdapters, value.getAction());
    }
}
