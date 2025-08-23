package ac;

import ac.AffiliatesNavigationBarFragments;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesNavigationBarFragmentsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lac/u4;", "Lma/a;", "Lac/s4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lac/s4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lac/s4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ac.u4 */
/* loaded from: classes12.dex */
public final class C0600u4 implements InterfaceC46460a<AffiliatesNavigationBarFragments> {

    /* renamed from: a */
    @NotNull
    public static final C0600u4 f2915a = new C0600u4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "leadingButton", "navigationTitle", "trailingButtons", "navigationLogo", "navigationAvatar");

    /* renamed from: c */
    public static final int f2917c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesNavigationBarFragments fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        AffiliatesNavigationBarFragments.LeadingButton leadingButton = null;
        String strFromJson2 = null;
        List listFromJson = null;
        AffiliatesNavigationBarFragments.NavigationLogo navigationLogo = null;
        AffiliatesNavigationBarFragments.NavigationAvatar navigationAvatar = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                leadingButton = (AffiliatesNavigationBarFragments.LeadingButton) C46463b.m146338b(C46463b.m146339c(C0614w4.f3014a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C0635z4.f3100a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                navigationLogo = (AffiliatesNavigationBarFragments.NavigationLogo) C46463b.m146338b(C46463b.m146339c(C0628y4.f3056a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                navigationAvatar = (AffiliatesNavigationBarFragments.NavigationAvatar) C46463b.m146338b(C46463b.m146339c(C0621x4.f3034a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new AffiliatesNavigationBarFragments(strFromJson, leadingButton, strFromJson2, listFromJson, navigationLogo, navigationAvatar);
        }
        C46471f.m146418a(reader, "trailingButtons");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesNavigationBarFragments value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("leadingButton");
        C46463b.m146338b(C46463b.m146339c(C0614w4.f3014a, true)).toJson(writer, customScalarAdapters, value.getLeadingButton());
        writer.mo193593r0("navigationTitle");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getNavigationTitle());
        writer.mo193593r0("trailingButtons");
        C46463b.m146337a(C46463b.m146340d(C0635z4.f3100a, false, 1, null)).toJson(writer, customScalarAdapters, value.m1826e());
        writer.mo193593r0("navigationLogo");
        C46463b.m146338b(C46463b.m146339c(C0628y4.f3056a, true)).toJson(writer, customScalarAdapters, value.getNavigationLogo());
        writer.mo193593r0("navigationAvatar");
        C46463b.m146338b(C46463b.m146339c(C0621x4.f3034a, true)).toJson(writer, customScalarAdapters, value.getNavigationAvatar());
    }
}
