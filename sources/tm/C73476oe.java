package tm;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tm.UniversalProfileTravelerSettings;

/* compiled from: UniversalProfileTravelerSettingsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltm/oe;", "Lma/a;", "Ltm/he;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltm/he;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltm/he;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.oe */
/* loaded from: classes14.dex */
public final class C73476oe implements InterfaceC46460a<UniversalProfileTravelerSettings> {

    /* renamed from: a */
    @NotNull
    public static final C73476oe f296819a = new C73476oe();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "loginInformation", "preferences", "legal", "accountManagement", "analytics");

    /* renamed from: c */
    public static final int f296821c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileTravelerSettings fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        UniversalProfileTravelerSettings.Heading heading = null;
        UniversalProfileTravelerSettings.LoginInformation loginInformation = null;
        UniversalProfileTravelerSettings.Preferences preferences = null;
        UniversalProfileTravelerSettings.Legal legal = null;
        UniversalProfileTravelerSettings.AccountManagement accountManagement = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                heading = (UniversalProfileTravelerSettings.Heading) C46463b.m146339c(C73412ke.f296578a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                loginInformation = (UniversalProfileTravelerSettings.LoginInformation) C46463b.m146339c(C73444me.f296686a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                preferences = (UniversalProfileTravelerSettings.Preferences) C46463b.m146339c(C73460ne.f296739a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                legal = (UniversalProfileTravelerSettings.Legal) C46463b.m146338b(C46463b.m146339c(C73428le.f296629a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                accountManagement = (UniversalProfileTravelerSettings.AccountManagement) C46463b.m146339c(C73380ie.f296446a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C73396je.f296520a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (heading == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (loginInformation == null) {
            C46471f.m146418a(reader, "loginInformation");
            throw new KotlinNothingValueException();
        }
        if (preferences == null) {
            C46471f.m146418a(reader, "preferences");
            throw new KotlinNothingValueException();
        }
        if (accountManagement == null) {
            C46471f.m146418a(reader, "accountManagement");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new UniversalProfileTravelerSettings(heading, loginInformation, preferences, legal, accountManagement, listFromJson);
        }
        C46471f.m146418a(reader, "analytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileTravelerSettings value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146339c(C73412ke.f296578a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("loginInformation");
        C46463b.m146339c(C73444me.f296686a, true).toJson(writer, customScalarAdapters, value.getLoginInformation());
        writer.mo193593r0("preferences");
        C46463b.m146339c(C73460ne.f296739a, true).toJson(writer, customScalarAdapters, value.getPreferences());
        writer.mo193593r0("legal");
        C46463b.m146338b(C46463b.m146339c(C73428le.f296629a, true)).toJson(writer, customScalarAdapters, value.getLegal());
        writer.mo193593r0("accountManagement");
        C46463b.m146339c(C73380ie.f296446a, true).toJson(writer, customScalarAdapters, value.getAccountManagement());
        writer.mo193593r0("analytics");
        C46463b.m146337a(C46463b.m146339c(C73396je.f296520a, true)).toJson(writer, customScalarAdapters, value.m231306b());
    }
}
