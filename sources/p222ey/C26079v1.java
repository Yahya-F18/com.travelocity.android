package p222ey;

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
import p222ey.UniversalProfileChangeAvatarFormFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UniversalProfileChangeAvatarFormFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ley/v1;", "Lma/a;", "Ley/r1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ley/r1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ley/r1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ey.v1 */
/* loaded from: classes15.dex */
public final class C26079v1 implements InterfaceC46460a<UniversalProfileChangeAvatarFormFragment> {

    /* renamed from: a */
    @NotNull
    public static final C26079v1 f94498a = new C26079v1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("navigationBar", "changeSection", "cropSection");

    /* renamed from: c */
    public static final int f94500c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileChangeAvatarFormFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        UniversalProfileChangeAvatarFormFragment.NavigationBar navigationBar = null;
        UniversalProfileChangeAvatarFormFragment.ChangeSection changeSection = null;
        UniversalProfileChangeAvatarFormFragment.CropSection cropSection = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                navigationBar = (UniversalProfileChangeAvatarFormFragment.NavigationBar) C46463b.m146339c(C26074u1.f94471a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                changeSection = (UniversalProfileChangeAvatarFormFragment.ChangeSection) C46463b.m146339c(C26064s1.f94441a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                cropSection = (UniversalProfileChangeAvatarFormFragment.CropSection) C46463b.m146339c(C26069t1.f94456a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (navigationBar == null) {
            C46471f.m146418a(reader, "navigationBar");
            throw new KotlinNothingValueException();
        }
        if (changeSection == null) {
            C46471f.m146418a(reader, "changeSection");
            throw new KotlinNothingValueException();
        }
        if (cropSection != null) {
            return new UniversalProfileChangeAvatarFormFragment(navigationBar, changeSection, cropSection);
        }
        C46471f.m146418a(reader, "cropSection");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileChangeAvatarFormFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("navigationBar");
        C46463b.m146339c(C26074u1.f94471a, true).toJson(writer, customScalarAdapters, value.getNavigationBar());
        writer.mo193593r0("changeSection");
        C46463b.m146339c(C26064s1.f94441a, true).toJson(writer, customScalarAdapters, value.getChangeSection());
        writer.mo193593r0("cropSection");
        C46463b.m146339c(C26069t1.f94456a, true).toJson(writer, customScalarAdapters, value.getCropSection());
    }
}
