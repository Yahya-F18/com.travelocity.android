package p222ey;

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
import p222ey.UniversalProfileAvatarUploadConfirmationComponentFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UniversalProfileAvatarUploadConfirmationComponentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ley/l1;", "Lma/a;", "Ley/g1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ley/g1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ley/g1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ey.l1 */
/* loaded from: classes15.dex */
public final class C26029l1 implements InterfaceC46460a<UniversalProfileAvatarUploadConfirmationComponentFragment> {

    /* renamed from: a */
    @NotNull
    public static final C26029l1 f94275a = new C26029l1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "analytics", "confirmButton", "heading", "navigationBar");

    /* renamed from: c */
    public static final int f94277c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileAvatarUploadConfirmationComponentFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        UniversalProfileAvatarUploadConfirmationComponentFragment.ConfirmButton confirmButton = null;
        UniversalProfileAvatarUploadConfirmationComponentFragment.Heading heading = null;
        UniversalProfileAvatarUploadConfirmationComponentFragment.NavigationBar navigationBar = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C26009h1.f94166a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                confirmButton = (UniversalProfileAvatarUploadConfirmationComponentFragment.ConfirmButton) C46463b.m146339c(C26014i1.f94193a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                heading = (UniversalProfileAvatarUploadConfirmationComponentFragment.Heading) C46463b.m146339c(C26019j1.f94209a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                navigationBar = (UniversalProfileAvatarUploadConfirmationComponentFragment.NavigationBar) C46463b.m146339c(C26024k1.f94260a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (confirmButton == null) {
            C46471f.m146418a(reader, "confirmButton");
            throw new KotlinNothingValueException();
        }
        if (heading == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (navigationBar != null) {
            return new UniversalProfileAvatarUploadConfirmationComponentFragment(strFromJson, listFromJson, confirmButton, heading, navigationBar);
        }
        C46471f.m146418a(reader, "navigationBar");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileAvatarUploadConfirmationComponentFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("analytics");
        C46463b.m146337a(C46463b.m146339c(C26009h1.f94166a, true)).toJson(writer, customScalarAdapters, value.m77029a());
        writer.mo193593r0("confirmButton");
        C46463b.m146339c(C26014i1.f94193a, true).toJson(writer, customScalarAdapters, value.getConfirmButton());
        writer.mo193593r0("heading");
        C46463b.m146339c(C26019j1.f94209a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("navigationBar");
        C46463b.m146339c(C26024k1.f94260a, true).toJson(writer, customScalarAdapters, value.getNavigationBar());
    }
}
