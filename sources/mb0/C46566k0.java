package mb0;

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
import mb0.TripsUIItemCardThirdPartyConsentContextualContent;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUIItemCardThirdPartyConsentContextualContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmb0/k0;", "Lma/a;", "Lmb0/f0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmb0/f0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmb0/f0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mb0.k0 */
/* loaded from: classes16.dex */
public final class C46566k0 implements InterfaceC46460a<TripsUIItemCardThirdPartyConsentContextualContent> {

    /* renamed from: a */
    @NotNull
    public static final C46566k0 f187126a = new C46566k0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("clickStreamAnalytics", "contentAction", "leadingIcon", "primary", "trailingIcon");

    /* renamed from: c */
    public static final int f187128c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIItemCardThirdPartyConsentContextualContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIItemCardThirdPartyConsentContextualContent.ClickStreamAnalytics clickStreamAnalytics = null;
        TripsUIItemCardThirdPartyConsentContextualContent.ContentAction contentAction = null;
        TripsUIItemCardThirdPartyConsentContextualContent.LeadingIcon leadingIcon = null;
        String strFromJson = null;
        TripsUIItemCardThirdPartyConsentContextualContent.TrailingIcon trailingIcon = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                clickStreamAnalytics = (TripsUIItemCardThirdPartyConsentContextualContent.ClickStreamAnalytics) C46463b.m146338b(C46463b.m146339c(C46558g0.f187085a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                contentAction = (TripsUIItemCardThirdPartyConsentContextualContent.ContentAction) C46463b.m146339c(C46560h0.f187094a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                leadingIcon = (TripsUIItemCardThirdPartyConsentContextualContent.LeadingIcon) C46463b.m146338b(C46463b.m146339c(C46562i0.f187100a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                trailingIcon = (TripsUIItemCardThirdPartyConsentContextualContent.TrailingIcon) C46463b.m146338b(C46463b.m146339c(C46564j0.f187119a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (contentAction == null) {
            C46471f.m146418a(reader, "contentAction");
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new TripsUIItemCardThirdPartyConsentContextualContent(clickStreamAnalytics, contentAction, leadingIcon, strFromJson, trailingIcon);
        }
        C46471f.m146418a(reader, "primary");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIItemCardThirdPartyConsentContextualContent value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("clickStreamAnalytics");
        C46463b.m146338b(C46463b.m146339c(C46558g0.f187085a, true)).toJson(writer, customScalarAdapters, value.getClickStreamAnalytics());
        writer.mo193593r0("contentAction");
        C46463b.m146339c(C46560h0.f187094a, true).toJson(writer, customScalarAdapters, value.getContentAction());
        writer.mo193593r0("leadingIcon");
        C46463b.m146338b(C46463b.m146339c(C46562i0.f187100a, true)).toJson(writer, customScalarAdapters, value.getLeadingIcon());
        writer.mo193593r0("primary");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("trailingIcon");
        C46463b.m146338b(C46463b.m146339c(C46564j0.f187119a, true)).toJson(writer, customScalarAdapters, value.getTrailingIcon());
    }
}
