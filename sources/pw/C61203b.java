package pw;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.Scopes;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import pw.IdentityMarkJourneyCompleteResponseFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IdentityMarkJourneyCompleteResponseFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpw/b;", "Lma/a;", "Lpw/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpw/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpw/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pw.b */
/* loaded from: classes15.dex */
public final class C61203b implements InterfaceC46460a<IdentityMarkJourneyCompleteResponseFragment> {

    /* renamed from: a */
    @NotNull
    public static final C61203b f243419a = new C61203b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "redirectURL", "success", "outcomeAnalytics", "migrationContext", "migrationStepIdentifier", "loyaltyMembershipInfo", Scopes.PROFILE, "redirectionContext");

    /* renamed from: c */
    public static final int f243421c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentityMarkJourneyCompleteResponseFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String str = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        IdentityMarkJourneyCompleteResponseFragment.LoyaltyMembershipInfo loyaltyMembershipInfo = null;
        IdentityMarkJourneyCompleteResponseFragment.Profile profile = null;
        IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    loyaltyMembershipInfo = (IdentityMarkJourneyCompleteResponseFragment.LoyaltyMembershipInfo) C46463b.m146338b(C46463b.m146339c(C61204c.f243422a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    profile = (IdentityMarkJourneyCompleteResponseFragment.Profile) C46463b.m146338b(C46463b.m146339c(C61205d.f243425a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    redirectionContext = (IdentityMarkJourneyCompleteResponseFragment.RedirectionContext) C46463b.m146338b(C46463b.m146339c(C61206e.f243428a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (boolFromJson != null) {
                        return new IdentityMarkJourneyCompleteResponseFragment(strFromJson, strFromJson2, boolFromJson.booleanValue(), str, strFromJson3, strFromJson4, loyaltyMembershipInfo, profile, redirectionContext);
                    }
                    C46471f.m146418a(reader, "success");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentityMarkJourneyCompleteResponseFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("redirectURL");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getRedirectURL());
        writer.mo193593r0("success");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getSuccess()));
        writer.mo193593r0("outcomeAnalytics");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getOutcomeAnalytics());
        writer.mo193593r0("migrationContext");
        c46496r0.toJson(writer, customScalarAdapters, value.getMigrationContext());
        writer.mo193593r0("migrationStepIdentifier");
        c46496r0.toJson(writer, customScalarAdapters, value.getMigrationStepIdentifier());
        writer.mo193593r0("loyaltyMembershipInfo");
        C46463b.m146338b(C46463b.m146339c(C61204c.f243422a, true)).toJson(writer, customScalarAdapters, value.getLoyaltyMembershipInfo());
        writer.mo193593r0(Scopes.PROFILE);
        C46463b.m146338b(C46463b.m146339c(C61205d.f243425a, true)).toJson(writer, customScalarAdapters, value.getProfile());
        writer.mo193593r0("redirectionContext");
        C46463b.m146338b(C46463b.m146339c(C61206e.f243428a, true)).toJson(writer, customScalarAdapters, value.getRedirectionContext());
    }
}
