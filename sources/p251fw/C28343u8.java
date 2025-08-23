package p251fw;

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
import p251fw.LoginNumberInputField;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LoginNumberInputFieldImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfw/u8;", "Lma/a;", "Lfw/q8;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfw/q8;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfw/q8;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fw.u8 */
/* loaded from: classes15.dex */
public final class C28343u8 implements InterfaceC46460a<LoginNumberInputField> {

    /* renamed from: a */
    @NotNull
    public static final C28343u8 f105123a = new C28343u8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("input", "validations", "customValidations", "analytics");

    /* renamed from: c */
    public static final int f105125c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LoginNumberInputField fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LoginNumberInputField.Input input = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                input = (LoginNumberInputField.Input) C46463b.m146339c(C28332t8.f105083a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C28354v8.f105167a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C28321s8.f105050a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C28310r8.f105006a, true))).fromJson(reader, customScalarAdapters);
            }
        }
        if (input != null) {
            return new LoginNumberInputField(input, list, list2, list3);
        }
        C46471f.m146418a(reader, "input");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LoginNumberInputField value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("input");
        C46463b.m146339c(C28332t8.f105083a, true).toJson(writer, customScalarAdapters, value.getInput());
        writer.mo193593r0("validations");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C28354v8.f105167a, true))).toJson(writer, customScalarAdapters, value.m84267d());
        writer.mo193593r0("customValidations");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C28321s8.f105050a, true))).toJson(writer, customScalarAdapters, value.m84265b());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C28310r8.f105006a, true))).toJson(writer, customScalarAdapters, value.m84264a());
    }
}
