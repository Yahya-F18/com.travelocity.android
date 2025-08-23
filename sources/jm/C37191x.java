package jm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import jm.CommunicationPreferencesMessagingCard;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.ey4;
import md0.u30;
import nd0.C54308iz;
import nd0.C54685t5;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CommunicationPreferencesMessagingCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljm/x;", "Lma/a;", "Ljm/u;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljm/u;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljm/u;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm.x */
/* loaded from: classes14.dex */
public final class C37191x implements InterfaceC46460a<CommunicationPreferencesMessagingCard> {

    /* renamed from: a */
    @NotNull
    public static final C37191x f142918a = new C37191x();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "type", "card", "commPrefsBrandExperienceType", "action");

    /* renamed from: c */
    public static final int f142920c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommunicationPreferencesMessagingCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        u30 u30Var = null;
        CommunicationPreferencesMessagingCard.Card card = null;
        ey4 ey4Var = null;
        CommunicationPreferencesMessagingCard.Action action = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                u30Var = (u30) C46463b.m146338b(C54685t5.f217085a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                card = (CommunicationPreferencesMessagingCard.Card) C46463b.m146339c(C37188w.f142896a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                ey4Var = (ey4) C46463b.m146338b(C54308iz.f216703a).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                action = (CommunicationPreferencesMessagingCard.Action) C46463b.m146338b(C46463b.m146339c(C37185v.f142887a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (card != null) {
            return new CommunicationPreferencesMessagingCard(strFromJson, u30Var, card, ey4Var, action);
        }
        C46471f.m146418a(reader, "card");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CommunicationPreferencesMessagingCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("type");
        C46463b.m146338b(C54685t5.f217085a).toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0("card");
        C46463b.m146339c(C37188w.f142896a, true).toJson(writer, customScalarAdapters, value.getCard());
        writer.mo193593r0("commPrefsBrandExperienceType");
        C46463b.m146338b(C54308iz.f216703a).toJson(writer, customScalarAdapters, value.getCommPrefsBrandExperienceType());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C37185v.f142887a, true)).toJson(writer, customScalarAdapters, value.getAction());
    }
}
