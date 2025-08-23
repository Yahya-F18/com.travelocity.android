package ki;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import ki.OneKeyCheckoutPartialBurnToggleFragment;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: OneKeyCheckoutPartialBurnToggleFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lki/o;", "Lma/a;", "Lki/l;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lki/l;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lki/l;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ki.o */
/* loaded from: classes13.dex */
public final class C40506o implements InterfaceC46460a<OneKeyCheckoutPartialBurnToggleFragment> {

    /* renamed from: a */
    @NotNull
    public static final C40506o f157604a = new C40506o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("checked", "checkedAccessibilityLabel", "checkedDescription", "checkedTitle", "inputField", "uncheckedAccessibilityLabel", "uncheckedDescription", "uncheckedTitle");

    /* renamed from: c */
    public static final int f157606c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public OneKeyCheckoutPartialBurnToggleFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        OneKeyCheckoutPartialBurnToggleFragment.CheckedTitle checkedTitle = null;
        OneKeyCheckoutPartialBurnToggleFragment.InputField inputField = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        OneKeyCheckoutPartialBurnToggleFragment.UncheckedTitle uncheckedTitle = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    checkedTitle = (OneKeyCheckoutPartialBurnToggleFragment.CheckedTitle) C46463b.m146339c(C40504m.f157598a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    inputField = (OneKeyCheckoutPartialBurnToggleFragment.InputField) C46463b.m146338b(C46463b.m146339c(C40505n.f157601a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    uncheckedTitle = (OneKeyCheckoutPartialBurnToggleFragment.UncheckedTitle) C46463b.m146339c(C40507p.f157607a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "checked");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (checkedTitle == null) {
                        C46471f.m146418a(reader, "checkedTitle");
                        throw new KotlinNothingValueException();
                    }
                    if (uncheckedTitle != null) {
                        return new OneKeyCheckoutPartialBurnToggleFragment(zBooleanValue, strFromJson, strFromJson2, checkedTitle, inputField, strFromJson3, strFromJson4, uncheckedTitle);
                    }
                    C46471f.m146418a(reader, "uncheckedTitle");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull OneKeyCheckoutPartialBurnToggleFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("checked");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getChecked()));
        writer.mo193593r0("checkedAccessibilityLabel");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getCheckedAccessibilityLabel());
        writer.mo193593r0("checkedDescription");
        c46496r0.toJson(writer, customScalarAdapters, value.getCheckedDescription());
        writer.mo193593r0("checkedTitle");
        C46463b.m146339c(C40504m.f157598a, true).toJson(writer, customScalarAdapters, value.getCheckedTitle());
        writer.mo193593r0("inputField");
        C46463b.m146338b(C46463b.m146339c(C40505n.f157601a, true)).toJson(writer, customScalarAdapters, value.getInputField());
        writer.mo193593r0("uncheckedAccessibilityLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getUncheckedAccessibilityLabel());
        writer.mo193593r0("uncheckedDescription");
        c46496r0.toJson(writer, customScalarAdapters, value.getUncheckedDescription());
        writer.mo193593r0("uncheckedTitle");
        C46463b.m146339c(C40507p.f157607a, true).toJson(writer, customScalarAdapters, value.getUncheckedTitle());
    }
}
