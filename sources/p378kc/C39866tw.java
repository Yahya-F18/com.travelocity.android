package p378kc;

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
import p378kc.AffiliatesVideoUploadingScreenFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesVideoUploadingScreenFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/tw;", "Lma/a;", "Lkc/sw;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/sw;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/sw;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.tw */
/* loaded from: classes12.dex */
public final class C39866tw implements InterfaceC46460a<AffiliatesVideoUploadingScreenFragment> {

    /* renamed from: a */
    @NotNull
    public static final C39866tw f154890a = new C39866tw();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("navigationBar", "heading", "description", "cancelUploadDialog");

    /* renamed from: c */
    public static final int f154892c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesVideoUploadingScreenFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesVideoUploadingScreenFragment.NavigationBar navigationBar = null;
        AffiliatesVideoUploadingScreenFragment.Heading heading = null;
        List listFromJson = null;
        AffiliatesVideoUploadingScreenFragment.CancelUploadDialog cancelUploadDialog = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                navigationBar = (AffiliatesVideoUploadingScreenFragment.NavigationBar) C46463b.m146339c(C40014xw.f155602a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                heading = (AffiliatesVideoUploadingScreenFragment.Heading) C46463b.m146339c(C39977ww.f155390a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C39940vw.f155194a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                cancelUploadDialog = (AffiliatesVideoUploadingScreenFragment.CancelUploadDialog) C46463b.m146339c(C39903uw.f155013a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (navigationBar == null) {
            C46471f.m146418a(reader, "navigationBar");
            throw new KotlinNothingValueException();
        }
        if (heading == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "description");
            throw new KotlinNothingValueException();
        }
        if (cancelUploadDialog != null) {
            return new AffiliatesVideoUploadingScreenFragment(navigationBar, heading, listFromJson, cancelUploadDialog);
        }
        C46471f.m146418a(reader, "cancelUploadDialog");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesVideoUploadingScreenFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("navigationBar");
        C46463b.m146339c(C40014xw.f155602a, true).toJson(writer, customScalarAdapters, value.getNavigationBar());
        writer.mo193593r0("heading");
        C46463b.m146339c(C39977ww.f155390a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("description");
        C46463b.m146337a(C46463b.m146339c(C39940vw.f155194a, true)).toJson(writer, customScalarAdapters, value.m119341b());
        writer.mo193593r0("cancelUploadDialog");
        C46463b.m146339c(C39903uw.f155013a, true).toJson(writer, customScalarAdapters, value.getCancelUploadDialog());
    }
}
