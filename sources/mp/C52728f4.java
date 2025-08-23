package mp;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import mp.FlightsBagsCriticalErrorMessagingFragment;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsBagsCriticalErrorMessagingFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmp/f4;", "Lma/a;", "Lmp/c4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmp/c4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmp/c4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.f4 */
/* loaded from: classes14.dex */
public final class C52728f4 implements InterfaceC46460a<FlightsBagsCriticalErrorMessagingFragment> {

    /* renamed from: a */
    @NotNull
    public static final C52728f4 f211166a = new C52728f4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(IconElement.JSON_PROPERTY_ICON, "displayAnalytics", "egcsDisplayAnalytics", GrowthMobileProviderImpl.MESSAGE, "primaryAction", "secondaryAction", "title");

    /* renamed from: c */
    public static final int f211168c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsBagsCriticalErrorMessagingFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsBagsCriticalErrorMessagingFragment.Icon icon = null;
        List listFromJson = null;
        List listFromJson2 = null;
        String strFromJson = null;
        FlightsBagsCriticalErrorMessagingFragment.PrimaryAction primaryAction = null;
        FlightsBagsCriticalErrorMessagingFragment.SecondaryAction secondaryAction = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    icon = (FlightsBagsCriticalErrorMessagingFragment.Icon) C46463b.m146339c(C52736g4.f211190a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C52712d4.f211110a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C52720e4.f211138a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    primaryAction = (FlightsBagsCriticalErrorMessagingFragment.PrimaryAction) C46463b.m146339c(C52744h4.f211225a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    secondaryAction = (FlightsBagsCriticalErrorMessagingFragment.SecondaryAction) C46463b.m146338b(C46463b.m146339c(C52752i4.f211261a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (icon == null) {
                        C46471f.m146418a(reader, IconElement.JSON_PROPERTY_ICON);
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "displayAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "egcsDisplayAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
                        throw new KotlinNothingValueException();
                    }
                    if (primaryAction == null) {
                        C46471f.m146418a(reader, "primaryAction");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 != null) {
                        return new FlightsBagsCriticalErrorMessagingFragment(icon, listFromJson, listFromJson2, strFromJson, primaryAction, secondaryAction, strFromJson2);
                    }
                    C46471f.m146418a(reader, "title");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsBagsCriticalErrorMessagingFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146339c(C52736g4.f211190a, true).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146337a(C46463b.m146339c(C52712d4.f211110a, true)).toJson(writer, customScalarAdapters, value.m165695a());
        writer.mo193593r0("egcsDisplayAnalytics");
        C46463b.m146337a(C46463b.m146339c(C52720e4.f211138a, true)).toJson(writer, customScalarAdapters, value.m165696b());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("primaryAction");
        C46463b.m146339c(C52744h4.f211225a, true).toJson(writer, customScalarAdapters, value.getPrimaryAction());
        writer.mo193593r0("secondaryAction");
        C46463b.m146338b(C46463b.m146339c(C52752i4.f211261a, true)).toJson(writer, customScalarAdapters, value.getSecondaryAction());
        writer.mo193593r0("title");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
    }
}
