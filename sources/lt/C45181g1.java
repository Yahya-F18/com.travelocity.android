package lt;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import lt.ContactUsOption;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.j40;
import nd0.C54833x5;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ContactUsOptionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llt/g1;", "Lma/a;", "Llt/f1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llt/f1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llt/f1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt.g1 */
/* loaded from: classes14.dex */
public final class C45181g1 implements InterfaceC46460a<ContactUsOption> {

    /* renamed from: a */
    @NotNull
    public static final C45181g1 f181548a = new C45181g1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("optionLabel", "leftIcon", "rightIcon", "waitTime", "option");

    /* renamed from: c */
    public static final int f181550c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ContactUsOption fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ContactUsOption.LeftIcon leftIcon = null;
        ContactUsOption.RightIcon rightIcon = null;
        String strFromJson2 = null;
        j40 j40VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                leftIcon = (ContactUsOption.LeftIcon) C46463b.m146339c(C45186h1.f181572a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                rightIcon = (ContactUsOption.RightIcon) C46463b.m146339c(C45191i1.f181608a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                j40VarFromJson = C54833x5.f217233a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "optionLabel");
            throw new KotlinNothingValueException();
        }
        if (leftIcon == null) {
            C46471f.m146418a(reader, "leftIcon");
            throw new KotlinNothingValueException();
        }
        if (rightIcon == null) {
            C46471f.m146418a(reader, "rightIcon");
            throw new KotlinNothingValueException();
        }
        if (j40VarFromJson != null) {
            return new ContactUsOption(strFromJson, leftIcon, rightIcon, strFromJson2, j40VarFromJson);
        }
        C46471f.m146418a(reader, "option");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ContactUsOption value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("optionLabel");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getOptionLabel());
        writer.mo193593r0("leftIcon");
        C46463b.m146339c(C45186h1.f181572a, true).toJson(writer, customScalarAdapters, value.getLeftIcon());
        writer.mo193593r0("rightIcon");
        C46463b.m146339c(C45191i1.f181608a, true).toJson(writer, customScalarAdapters, value.getRightIcon());
        writer.mo193593r0("waitTime");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getWaitTime());
        writer.mo193593r0("option");
        C54833x5.f217233a.toJson(writer, customScalarAdapters, value.getOption());
    }
}
