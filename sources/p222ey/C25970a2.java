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
import p222ey.UniversalProfileChoosePhotoSheetFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UniversalProfileChoosePhotoSheetFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ley/a2;", "Lma/a;", "Ley/w1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ley/w1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ley/w1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ey.a2 */
/* loaded from: classes15.dex */
public final class C25970a2 implements InterfaceC46460a<UniversalProfileChoosePhotoSheetFragment> {

    /* renamed from: a */
    @NotNull
    public static final C25970a2 f94015a = new C25970a2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("cancelButton", "description", "selectImageButton", "takePhotoButton", "title");

    /* renamed from: c */
    public static final int f94017c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileChoosePhotoSheetFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        UniversalProfileChoosePhotoSheetFragment.CancelButton cancelButton = null;
        String strFromJson = null;
        UniversalProfileChoosePhotoSheetFragment.SelectImageButton selectImageButton = null;
        UniversalProfileChoosePhotoSheetFragment.TakePhotoButton takePhotoButton = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                cancelButton = (UniversalProfileChoosePhotoSheetFragment.CancelButton) C46463b.m146338b(C46463b.m146339c(C26089x1.f94539a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                selectImageButton = (UniversalProfileChoosePhotoSheetFragment.SelectImageButton) C46463b.m146339c(C26094y1.f94554a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                takePhotoButton = (UniversalProfileChoosePhotoSheetFragment.TakePhotoButton) C46463b.m146339c(C26099z1.f94569a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "description");
            throw new KotlinNothingValueException();
        }
        if (selectImageButton == null) {
            C46471f.m146418a(reader, "selectImageButton");
            throw new KotlinNothingValueException();
        }
        if (takePhotoButton == null) {
            C46471f.m146418a(reader, "takePhotoButton");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new UniversalProfileChoosePhotoSheetFragment(cancelButton, strFromJson, selectImageButton, takePhotoButton, strFromJson2);
        }
        C46471f.m146418a(reader, "title");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileChoosePhotoSheetFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("cancelButton");
        C46463b.m146338b(C46463b.m146339c(C26089x1.f94539a, true)).toJson(writer, customScalarAdapters, value.getCancelButton());
        writer.mo193593r0("description");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("selectImageButton");
        C46463b.m146339c(C26094y1.f94554a, true).toJson(writer, customScalarAdapters, value.getSelectImageButton());
        writer.mo193593r0("takePhotoButton");
        C46463b.m146339c(C26099z1.f94569a, true).toJson(writer, customScalarAdapters, value.getTakePhotoButton());
        writer.mo193593r0("title");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
    }
}
