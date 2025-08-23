package tm;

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
import tm.UniversalProfileDateOfBirthField;

/* compiled from: UniversalProfileDateOfBirthFieldImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltm/w5;", "Lma/a;", "Ltm/s5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltm/s5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltm/s5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.w5 */
/* loaded from: classes14.dex */
public final class C73595w5 implements InterfaceC46460a<UniversalProfileDateOfBirthField> {

    /* renamed from: a */
    @NotNull
    public static final C73595w5 f297298a = new C73595w5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "day", "month", "year", "validation");

    /* renamed from: c */
    public static final int f297300c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileDateOfBirthField fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        UniversalProfileDateOfBirthField.Heading heading = null;
        UniversalProfileDateOfBirthField.Day day = null;
        UniversalProfileDateOfBirthField.Month month = null;
        UniversalProfileDateOfBirthField.Year year = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                heading = (UniversalProfileDateOfBirthField.Heading) C46463b.m146339c(C73563u5.f297175a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                day = (UniversalProfileDateOfBirthField.Day) C46463b.m146339c(C73547t5.f297115a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                month = (UniversalProfileDateOfBirthField.Month) C46463b.m146339c(C73579v5.f297241a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                year = (UniversalProfileDateOfBirthField.Year) C46463b.m146339c(C73627y5.f297402a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C73611x5.f297351a, true))).fromJson(reader, customScalarAdapters);
            }
        }
        if (heading == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (day == null) {
            C46471f.m146418a(reader, "day");
            throw new KotlinNothingValueException();
        }
        if (month == null) {
            C46471f.m146418a(reader, "month");
            throw new KotlinNothingValueException();
        }
        if (year != null) {
            return new UniversalProfileDateOfBirthField(heading, day, month, year, list);
        }
        C46471f.m146418a(reader, "year");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileDateOfBirthField value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146339c(C73563u5.f297175a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("day");
        C46463b.m146339c(C73547t5.f297115a, true).toJson(writer, customScalarAdapters, value.getDay());
        writer.mo193593r0("month");
        C46463b.m146339c(C73579v5.f297241a, true).toJson(writer, customScalarAdapters, value.getMonth());
        writer.mo193593r0("year");
        C46463b.m146339c(C73627y5.f297402a, true).toJson(writer, customScalarAdapters, value.getYear());
        writer.mo193593r0("validation");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C73611x5.f297351a, true))).toJson(writer, customScalarAdapters, value.m231840d());
    }
}
