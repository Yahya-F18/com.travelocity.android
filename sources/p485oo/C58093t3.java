package p485oo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.hl3;
import nd0.C54193ft;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ExperimentalPaddingImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loo/t3;", "Lma/a;", "Loo/s3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loo/s3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loo/s3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.t3 */
/* loaded from: classes14.dex */
public final class C58093t3 implements InterfaceC46460a<ExperimentalPadding> {

    /* renamed from: a */
    @NotNull
    public static final C58093t3 f231063a = new C58093t3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("bottom", "end", "start", "top");

    /* renamed from: c */
    public static final int f231065c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ExperimentalPadding fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        hl3 hl3VarFromJson = null;
        hl3 hl3VarFromJson2 = null;
        hl3 hl3VarFromJson3 = null;
        hl3 hl3VarFromJson4 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                hl3VarFromJson = C54193ft.f216585a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                hl3VarFromJson2 = C54193ft.f216585a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                hl3VarFromJson3 = C54193ft.f216585a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                hl3VarFromJson4 = C54193ft.f216585a.fromJson(reader, customScalarAdapters);
            }
        }
        if (hl3VarFromJson == null) {
            C46471f.m146418a(reader, "bottom");
            throw new KotlinNothingValueException();
        }
        if (hl3VarFromJson2 == null) {
            C46471f.m146418a(reader, "end");
            throw new KotlinNothingValueException();
        }
        if (hl3VarFromJson3 == null) {
            C46471f.m146418a(reader, "start");
            throw new KotlinNothingValueException();
        }
        if (hl3VarFromJson4 != null) {
            return new ExperimentalPadding(hl3VarFromJson, hl3VarFromJson2, hl3VarFromJson3, hl3VarFromJson4);
        }
        C46471f.m146418a(reader, "top");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ExperimentalPadding value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("bottom");
        C54193ft c54193ft = C54193ft.f216585a;
        c54193ft.toJson(writer, customScalarAdapters, value.getBottom());
        writer.mo193593r0("end");
        c54193ft.toJson(writer, customScalarAdapters, value.getEnd());
        writer.mo193593r0("start");
        c54193ft.toJson(writer, customScalarAdapters, value.getStart());
        writer.mo193593r0("top");
        c54193ft.toJson(writer, customScalarAdapters, value.getTop());
    }
}
