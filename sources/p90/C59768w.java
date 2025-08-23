package p90;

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
import org.jetbrains.annotations.NotNull;
import p90.TripsItemEnrichedPrice;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsItemEnrichedPriceImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lp90/w;", "Lma/a;", "Lp90/q;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lp90/q;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lp90/q;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p90.w */
/* loaded from: classes16.dex */
public final class C59768w implements InterfaceC46460a<TripsItemEnrichedPrice> {

    /* renamed from: a */
    @NotNull
    public static final C59768w f237434a = new C59768w();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", "lead", "leadPrice", "strikethrough", "secondaries", "availability");

    /* renamed from: c */
    public static final int f237436c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsItemEnrichedPrice fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsItemEnrichedPrice.Action action = null;
        String strFromJson = null;
        TripsItemEnrichedPrice.LeadPrice leadPrice = null;
        TripsItemEnrichedPrice.Strikethrough strikethrough = null;
        List listFromJson = null;
        TripsItemEnrichedPrice.Availability availability = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                action = (TripsItemEnrichedPrice.Action) C46463b.m146338b(C46463b.m146339c(C59758r.f237392a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                leadPrice = (TripsItemEnrichedPrice.LeadPrice) C46463b.m146339c(C59762t.f237404a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strikethrough = (TripsItemEnrichedPrice.Strikethrough) C46463b.m146338b(C46463b.m146339c(C59766v.f237428a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                availability = (TripsItemEnrichedPrice.Availability) C46463b.m146338b(C46463b.m146339c(C59760s.f237398a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "lead");
            throw new KotlinNothingValueException();
        }
        if (leadPrice == null) {
            C46471f.m146418a(reader, "leadPrice");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new TripsItemEnrichedPrice(action, strFromJson, leadPrice, strikethrough, listFromJson, availability);
        }
        C46471f.m146418a(reader, "secondaries");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsItemEnrichedPrice value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C59758r.f237392a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("lead");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getLead());
        writer.mo193593r0("leadPrice");
        C46463b.m146339c(C59762t.f237404a, true).toJson(writer, customScalarAdapters, value.getLeadPrice());
        writer.mo193593r0("strikethrough");
        C46463b.m146338b(C46463b.m146339c(C59766v.f237428a, true)).toJson(writer, customScalarAdapters, value.getStrikethrough());
        writer.mo193593r0("secondaries");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m186798e());
        writer.mo193593r0("availability");
        C46463b.m146338b(C46463b.m146339c(C59760s.f237398a, true)).toJson(writer, customScalarAdapters, value.getAvailability());
    }
}
