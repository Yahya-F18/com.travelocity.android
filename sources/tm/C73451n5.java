package tm;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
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
import tm.UniversalProfileDashboard;

/* compiled from: UniversalProfileDashboardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltm/n5;", "Lma/a;", "Ltm/a5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltm/a5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltm/a5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.n5 */
/* loaded from: classes14.dex */
public final class C73451n5 implements InterfaceC46460a<UniversalProfileDashboard> {

    /* renamed from: a */
    @NotNull
    public static final C73451n5 f296712a = new C73451n5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("accountUpgradeStatus", "heading", "footer", UrlParamsAndKeys.optionsParam, "impression", "signOutLauncher", "signInButton");

    /* renamed from: c */
    public static final int f296714c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileDashboard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        UniversalProfileDashboard.Heading heading = null;
        UniversalProfileDashboard.Footer footer = null;
        List listFromJson = null;
        List listFromJson2 = null;
        UniversalProfileDashboard.SignOutLauncher signOutLauncher = null;
        UniversalProfileDashboard.SignInButton signInButton = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    heading = (UniversalProfileDashboard.Heading) C46463b.m146339c(C73371i5.f296419a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    footer = (UniversalProfileDashboard.Footer) C46463b.m146338b(C46463b.m146339c(C73355h5.f296336a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C73403k5.f296547a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C73387j5.f296486a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    signOutLauncher = (UniversalProfileDashboard.SignOutLauncher) C46463b.m146338b(C46463b.m146339c(C73435m5.f296649a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    signInButton = (UniversalProfileDashboard.SignInButton) C46463b.m146338b(C46463b.m146339c(C73419l5.f296599a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (heading == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, UrlParamsAndKeys.optionsParam);
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 != null) {
                        return new UniversalProfileDashboard(strFromJson, heading, footer, listFromJson, listFromJson2, signOutLauncher, signInButton);
                    }
                    C46471f.m146418a(reader, "impression");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileDashboard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("accountUpgradeStatus");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccountUpgradeStatus());
        writer.mo193593r0("heading");
        C46463b.m146339c(C73371i5.f296419a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("footer");
        C46463b.m146338b(C46463b.m146339c(C73355h5.f296336a, true)).toJson(writer, customScalarAdapters, value.getFooter());
        writer.mo193593r0(UrlParamsAndKeys.optionsParam);
        C46463b.m146337a(C46463b.m146339c(C73403k5.f296547a, true)).toJson(writer, customScalarAdapters, value.m230890e());
        writer.mo193593r0("impression");
        C46463b.m146337a(C46463b.m146339c(C73387j5.f296486a, true)).toJson(writer, customScalarAdapters, value.m230889d());
        writer.mo193593r0("signOutLauncher");
        C46463b.m146338b(C46463b.m146339c(C73435m5.f296649a, true)).toJson(writer, customScalarAdapters, value.getSignOutLauncher());
        writer.mo193593r0("signInButton");
        C46463b.m146338b(C46463b.m146339c(C73419l5.f296599a, true)).toJson(writer, customScalarAdapters, value.getSignInButton());
    }
}
