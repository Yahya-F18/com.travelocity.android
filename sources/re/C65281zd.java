package re;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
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
import md0.EnumC47236cr;
import md0.EnumC48067gs;
import md0.EnumC50544sr;
import nd0.C54241h3;
import nd0.C54313j3;
import nd0.C54498o3;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: BookingServicingStrategyTypeImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/zd;", "Lma/a;", "Lre/yd;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/yd;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/yd;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.zd */
/* loaded from: classes13.dex */
public final class C65281zd implements InterfaceC46460a<BookingServicingStrategyType> {

    /* renamed from: a */
    @NotNull
    public static final C65281zd f261529a = new C65281zd();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(CancelUrlParams.flow, "path", CancelUrlParams.intent);

    /* renamed from: c */
    public static final int f261531c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingServicingStrategyType fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EnumC47236cr enumC47236crFromJson = null;
        EnumC48067gs enumC48067gsFromJson = null;
        EnumC50544sr enumC50544sr = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                enumC47236crFromJson = C54241h3.f216635a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                enumC48067gsFromJson = C54498o3.f216898a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                enumC50544sr = (EnumC50544sr) C46463b.m146338b(C54313j3.f216709a).fromJson(reader, customScalarAdapters);
            }
        }
        if (enumC47236crFromJson == null) {
            C46471f.m146418a(reader, CancelUrlParams.flow);
            throw new KotlinNothingValueException();
        }
        if (enumC48067gsFromJson != null) {
            return new BookingServicingStrategyType(enumC47236crFromJson, enumC48067gsFromJson, enumC50544sr);
        }
        C46471f.m146418a(reader, "path");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingServicingStrategyType value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(CancelUrlParams.flow);
        C54241h3.f216635a.toJson(writer, customScalarAdapters, value.getFlow());
        writer.mo193593r0("path");
        C54498o3.f216898a.toJson(writer, customScalarAdapters, value.getPath());
        writer.mo193593r0(CancelUrlParams.intent);
        C46463b.m146338b(C54313j3.f216709a).toJson(writer, customScalarAdapters, value.getIntent());
    }
}
