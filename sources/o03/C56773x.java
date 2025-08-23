package o03;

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
import o03.ConsentNestedCheckBox;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ConsentNestedCheckBoxImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lo03/x;", "Lma/a;", "Lo03/w;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo03/w;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo03/w;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.x */
/* loaded from: classes3.dex */
public final class C56773x implements InterfaceC46460a<ConsentNestedCheckBox> {

    /* renamed from: a */
    @NotNull
    public static final C56773x f224895a = new C56773x();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "selectAllCheckbox", "subCheckboxes", "validationRules");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ConsentNestedCheckBox fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ConsentNestedCheckBox.SelectAllCheckbox selectAllCheckbox = null;
        List listFromJson = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                selectAllCheckbox = (ConsentNestedCheckBox.SelectAllCheckbox) C46463b.m146339c(C56785y.f224942a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C56797z.f224979a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C56491a0.f223891a, true))).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (selectAllCheckbox == null) {
            C46471f.m146418a(reader, "selectAllCheckbox");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new ConsentNestedCheckBox(strFromJson, selectAllCheckbox, listFromJson, list);
        }
        C46471f.m146418a(reader, "subCheckboxes");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ConsentNestedCheckBox value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("selectAllCheckbox");
        C46463b.m146339c(C56785y.f224942a, true).toJson(writer, customScalarAdapters, value.getSelectAllCheckbox());
        writer.mo193593r0("subCheckboxes");
        C46463b.m146337a(C46463b.m146339c(C56797z.f224979a, true)).toJson(writer, customScalarAdapters, value.m177014b());
        writer.mo193593r0("validationRules");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C56491a0.f223891a, true))).toJson(writer, customScalarAdapters, value.m177015c());
    }
}
